package org.example.shared.websocket;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import jakarta.websocket.EncodeException;

import org.example.shared.websocket.MyJson;
import org.example.shared.websocket.MyDecoder;
import org.example.shared.websocket.MyEncoder;
import static org.example.shared.MySQL_Connect.getConnection;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@ServerEndpoint(value = "/language_search", encoders = {MyEncoder.class}, decoders = {MyDecoder.class})
public class Search {

    private static final Logger LOGGER = Logger.getLogger(Search.class.getName());
    private static List<CachedDataItem> dataCache = Collections.synchronizedList(new ArrayList<>());
    private static final Set<Session> subscribers = Collections.synchronizedSet(new HashSet<>());

    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread t = Executors.defaultThreadFactory().newThread(r);
        t.setDaemon(true);
        return t;
    });

    static {
        try {
            LOGGER.info("Performing initial data load...");
            loadDataFromDatabase();
            scheduler.scheduleAtFixedRate(Search::loadDataFromDatabase, 1, 1, TimeUnit.HOURS);
            LOGGER.info("Data loading task scheduled to run every 1 hour.");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Critical error during static initialization: " + e.getMessage(), e);
        }
    }

    private static synchronized void loadDataFromDatabase() {
        LOGGER.info("Attempting to load/refresh data from database...");
        List<CachedDataItem> tempData = new ArrayList<>();
        Connection connection = null;
        boolean loadSuccessful = false;

        try {
            connection = getConnection();
            if (connection == null) {
                LOGGER.severe("Failed to get database connection. Cache will not be updated.");
                return;
            }

            try (CallableStatement statement = connection.prepareCall("{CALL sp_get_search_details()}");
                 ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    tempData.add(new CachedDataItem(
                            rs.getInt("language_id"),
                            rs.getString("language_name")));
                }
                loadSuccessful = true;
                LOGGER.info("Successfully fetched " + tempData.size() + " items from database.");
            } catch (SQLException ex) {
                LOGGER.log(Level.WARNING, "SQLException during DB operation: " + ex.getMessage(), ex);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "SQLException establishing connection: " + e.getMessage(), e);
        } catch (IllegalStateException e) {
            LOGGER.log(Level.SEVERE, "Configuration error for DB connection: " + e.getMessage(), e);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    LOGGER.log(Level.WARNING, "Error closing DB connection: " + e.getMessage(), e);
                }
            }
        }
        if (loadSuccessful) {
            synchronized (dataCache) {
                dataCache.clear();
                dataCache.addAll(tempData);
            }
            LOGGER.info("Cache updated successfully with " + dataCache.size() + " items.");
        } else {
            LOGGER.warning("Data load from database was not successful. Cache remains unchanged.");
        }
    }

    @OnOpen
    public void onOpen(Session session) {
        subscribers.add(session);
        LOGGER.info("WebSocket connection opened: " + session.getId() + ". Total subscribers: " + subscribers.size());
    }

    @OnMessage
    public void onMessage(MyJson incomingJson, Session session) {
        String searchQuery = "";
        if (incomingJson != null && incomingJson.getJson() != null) {
            JsonObject jsonObject = incomingJson.getJson();
            if (jsonObject.containsKey("searchQuery") && !jsonObject.isNull("searchQuery")) {
                searchQuery = jsonObject.getString("searchQuery", "").trim().toLowerCase();
            } else {
                LOGGER.warning("Received MyJson message without 'searchQuery' field or it was null from " + session.getId());
            }
        } else {
            LOGGER.warning("Received null or invalid MyJson message from " + session.getId());
            // Optionally send an error back to the client
            sendErrorToClient(session, "Invalid or null message received.");
            return;
        }

        LOGGER.info("Search query '" + searchQuery + "' received from " + session.getId());

        List<SearchResult> searchResultsData = performSearch(searchQuery);
        MyJson responseJson = convertResultsToMyJson(searchResultsData);

        try {
            if (session.isOpen()) {
                session.getBasicRemote().sendObject(responseJson);
                LOGGER.info("Sent " + searchResultsData.size() + " search results to " + session.getId() + " for query '" + searchQuery + "'");
            } else {
                LOGGER.warning("Session " + session.getId() + " was closed before sending search results.");
            }
        } catch (IOException | EncodeException e) {
            LOGGER.log(Level.SEVERE, "Error sending search results to client " + session.getId(), e);
        }
    }

    private void sendErrorToClient(Session session, String errorMessage) {
        try {
            if (session.isOpen()) {
                JsonObject errorObject = Json.createObjectBuilder()
                        .add("error", errorMessage)
                        .build();
                session.getBasicRemote().sendObject(new MyJson(errorObject)); // Assuming MyEncoder handles this
            }
        } catch (IOException | EncodeException e) {
            LOGGER.log(Level.WARNING, "Failed to send error message to client " + session.getId(), e);
        }
    }


    @OnClose
    public void onClose(Session session) {
        subscribers.remove(session);
        LOGGER.info("WebSocket connection closed: " + session.getId() + ". Total subscribers: " + subscribers.size());
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        LOGGER.log(Level.WARNING, "WebSocket error for session " + session.getId() + ": " + throwable.getMessage(), throwable);
        // Optionally close session and remove from subscribers if not already handled by onClose
        // subscribers.remove(session);
    }

    private List<SearchResult> performSearch(String query) {
        if (query == null || query.isEmpty()) {
            return Collections.emptyList();
        }
        String lowerCaseQuery = query.toLowerCase(); // Ensure query is lowercased for case-insensitive search

        List<SearchResult> results;
        synchronized (dataCache) {
            results = dataCache.stream()
                    .filter(item -> item.getName() != null && item.getName().toLowerCase().contains(lowerCaseQuery))
                    .map(item -> new SearchResult(item.getName(), item.getId()))
                    .limit(10)
                    .collect(Collectors.toList());
        }
        return results;
    }

    private MyJson convertResultsToMyJson(List<SearchResult> searchResults) {
        JsonArrayBuilder arrayBuilder = Json.createArrayBuilder();
        if (searchResults != null) {
            for (SearchResult result : searchResults) {
                JsonObjectBuilder objectBuilder = Json.createObjectBuilder();
                objectBuilder.add("text", result.getText() != null ? result.getText() : "");
                if (result.getId() != null && !result.getId().isEmpty()) {
                    objectBuilder.add("id", result.getId());
                }
                arrayBuilder.add(objectBuilder.build());
            }
        }
        JsonArray resultArray = arrayBuilder.build();
        JsonObject finalJsonObject = Json.createObjectBuilder()
                .add("searchResults", resultArray)
                .build();
        return new MyJson(finalJsonObject);
    }

    private static class CachedDataItem {
        private final int id;
        private final String name;
        public CachedDataItem(int id, String name) { this.id = id; this.name = name; }
        public int getId() { return id; }
        public String getName() { return name; }
    }

    private static class SearchResult {
        private final String text;
        private final int id;
        public SearchResult(String text, int id) { this.text = text; this.id = id; }
        public String getText() { return text; }
        public String getId() { return String.valueOf(id); }
    }

    // Call this from your ServletContextListener's contextDestroyed method
    public static void shutdownScheduler() {
        LOGGER.info("Shutting down the data loading scheduler...");
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdown();
            try {
                if (!scheduler.awaitTermination(30, TimeUnit.SECONDS)) {
                    scheduler.shutdownNow();
                    if (!scheduler.awaitTermination(30, TimeUnit.SECONDS)) {
                        LOGGER.severe("Scheduler did not terminate cleanly.");
                    }
                }
            } catch (InterruptedException ie) {
                scheduler.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
        LOGGER.info("Data loading scheduler shut down.");
    }
}