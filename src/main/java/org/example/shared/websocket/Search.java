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

// Assuming MyJson and MyEncoder are correctly defined in this package or imported
// import org.example.shared.websocket.MyJson; // Already in the same package
// import org.example.shared.websocket.MyEncoder; // Already in the same package
import static org.example.shared.MySQL_Connect.getConnection; // Keep this if MySQL_Connect is in this package or a subpackage. Otherwise, use full path.

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
// import java.time.Instant; // Not currently used, can be removed
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

// No duplicate import for getConnection needed.

// Register your custom encoder.
@ServerEndpoint(value = "/language_search", encoders = {MyEncoder.class})
public class Search {

    private static final Logger LOGGER = Logger.getLogger(Search.class.getName());
    // dataCache stores items loaded from the database.
    private static List<CachedDataItem> dataCache = Collections.synchronizedList(new ArrayList<>());

    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
        Thread t = Executors.defaultThreadFactory().newThread(r);
        t.setDaemon(true); // Allow JVM to exit if only daemon threads like this scheduler are running
        return t;
    });

    static {
        try {
            LOGGER.info("Performing initial data load...");
            loadDataFromDatabase(); // Initial load
            // Schedule periodic refresh. The loadDataFromDatabase method handles its own exceptions.
            scheduler.scheduleAtFixedRate(Search::loadDataFromDatabase, 1, 1, TimeUnit.HOURS);
            LOGGER.info("Data loading task scheduled to run every 1 hour.");
        } catch (Exception e) { // Catching a broader exception for initial setup issues
            LOGGER.log(Level.SEVERE, "Critical error during static initialization or initial data load: " + e.getMessage(), e);
            // Depending on the application, you might want to re-throw as a RuntimeException
            // to prevent the application from starting in a bad state.
            // throw new RuntimeException("Failed to initialize Search endpoint", e);
        }
    }

    /**
     * Loads or refreshes data from the database into the in-memory cache.
     * This method is synchronized to prevent concurrent refresh attempts.
     * It handles its own SQLExceptions, logging them and preventing them
     * from disrupting the scheduler.
     * The cache is only updated if the database retrieval is successful.
     */
    private static synchronized void loadDataFromDatabase() {
        LOGGER.info("Attempting to load/refresh data from database...");
        List<CachedDataItem> tempData = new ArrayList<>();
        Connection connection = null;
        boolean loadSuccessful = false;

        try {
            connection = getConnection(); // Method from MySQL_Connect

            if (connection == null) {
                LOGGER.severe("Failed to get database connection. Cache will not be updated.");
                return; // Exit if no connection, cache remains stale
            }

            try (CallableStatement statement = connection.prepareCall("{CALL sp_get_search_details()}");
                 ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {
                    tempData.add(new CachedDataItem(
                            rs.getInt("language_id"),
                            rs.getString("language_name")));
                }
                loadSuccessful = true;
                LOGGER.info("Successfully fetched " + tempData.size() + " items from database query.");

            } catch (SQLException ex) {
                LOGGER.log(Level.WARNING, "SQLException during stored procedure call or data processing: " + ex.getMessage(), ex);
            }

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "SQLException while trying to establish connection or during other setup: " + e.getMessage(), e);
        } catch (IllegalStateException e) {
            LOGGER.log(Level.SEVERE, "Configuration error for database connection: " + e.getMessage(), e);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    LOGGER.log(Level.WARNING, "Error closing database connection: " + e.getMessage(), e);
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
        LOGGER.info("WebSocket connection opened: " + session.getId() + ". Current cache size: " + dataCache.size());
    }

    @OnMessage
    public void onMessage(String searchQuery, Session session) {
        String trimmedQuery = (searchQuery != null) ? searchQuery.trim().toLowerCase() : "";
        LOGGER.info("Search query received from " + session.getId() + ": '" + trimmedQuery + "'");

        if (trimmedQuery.isEmpty()) {
            LOGGER.info("Empty search query received from " + session.getId() + ". Sending empty results.");
        }

        List<SearchResult> searchResultsData = performSearch(trimmedQuery);
        MyJson responseJson = convertResultsToMyJson(searchResultsData);

        try {
            session.getBasicRemote().sendObject(responseJson); // Assumes MyEncoder handles MyJson
            for(CachedDataItem item : dataCache) {
                LOGGER.log(Level.SEVERE, item.getId() + ": " + item.getName());
            }
            LOGGER.info("Sent " + searchResultsData.size() + " search results to " + session.getId() + " for query '" + trimmedQuery + "'");
        } catch (IOException | jakarta.websocket.EncodeException e) {
            LOGGER.log(Level.SEVERE, "Error sending search results to client " + session.getId(), e);
        }
    }

    @OnClose
    public void onClose(Session session) {
        LOGGER.info("WebSocket connection closed: " + session.getId());
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        LOGGER.log(Level.WARNING, "WebSocket error for session " + session.getId() + ": " + throwable.getMessage(), throwable);
    }

    /**
     * Performs a search on the cached data.
     *
     * @param query The search query string (expected to be trimmed and lowercased).
     * @return A list of SearchResult objects.
     */
    private List<SearchResult> performSearch(String query) {
        if (query == null || query.isEmpty()) {
            return Collections.emptyList();
        }

        List<SearchResult> results;
        synchronized (dataCache) {
            results = dataCache.stream()
                    .filter(item -> item.getName() != null && item.getName().toLowerCase().contains(query))
                    .map(item -> new SearchResult(item.getName(), item.getId())) // Map CachedDataItem to SearchResult.
                    .limit(10) // Limit results
                    .collect(Collectors.toList());
        }
        return results;
    }

    /**
     * Converts a list of SearchResult objects into a MyJson object for the WebSocket response.
     *
     * @param searchResults The list of search results.
     * @return A MyJson object.
     */
    private MyJson convertResultsToMyJson(List<SearchResult> searchResults) {
        JsonArrayBuilder arrayBuilder = Json.createArrayBuilder();
        for (SearchResult result : searchResults) {
            JsonObjectBuilder objectBuilder = Json.createObjectBuilder();
            objectBuilder.add("text", result.getText() != null ? result.getText() : "");
            if (result.getId() != null && !result.getId().isEmpty()) {
                objectBuilder.add("id", result.getId());
            }
            // Add other fields from SearchResult as needed
            arrayBuilder.add(objectBuilder.build());
        }
        JsonArray resultArray = arrayBuilder.build();

        JsonObject finalJsonObject = Json.createObjectBuilder()
                .add("searchResults", resultArray)
                .build();

        return new MyJson(finalJsonObject); // Assuming MyJson constructor takes a JsonObject
    }

    /**
     * Represents an item loaded from the database and stored in the cache.
     */
    private static class CachedDataItem {
        private final int id; // Making fields final if they don't change after construction
        private final String name;

        public CachedDataItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }

    /**
     * Represents a search result item to be sent to the client.
     */
    private static class SearchResult {
        private final String text;
        private final int id;

        public SearchResult(String text, int id) {
            this.text = text;
            this.id = id;
        }

        public String getText() {
            return text;
        }
        public String getId() {
            return "" + id;
        }
    }

    /**
     * HAD TO USE AI FOR THIS PART
     * Call this method when the application is shutting down to gracefully
     * terminate the scheduled data loading task.
     * In a web application, this should typically be called from
     * {@code jakarta.servlet.ServletContextListener#contextDestroyed}.
     */
    public static void shutdownScheduler() {
        LOGGER.info("Shutting down the data loading scheduler...");
        scheduler.shutdown();
        try {
            // Wait a reasonable amount of time for existing tasks to complete
            if (!scheduler.awaitTermination(30, TimeUnit.SECONDS)) {
                scheduler.shutdownNow(); // Cancel currently executing tasks
                // Wait again for tasks to respond to being cancelled
                if (!scheduler.awaitTermination(30, TimeUnit.SECONDS)) {
                    LOGGER.severe("Scheduler did not terminate cleanly.");
                }
            }
        } catch (InterruptedException ie) {
            // (Re-)Cancel if current thread also interrupted
            scheduler.shutdownNow();
            // Preserve interrupt status
            Thread.currentThread().interrupt();
        }
        LOGGER.info("Data loading scheduler shut down.");
    }
}
