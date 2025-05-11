package org.example.shared.websocket;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import static com.azure.core.implementation.http.rest.RestProxyUtils.LOGGER;

@WebListener
public class AppLifecycleListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        LOGGER.info("Application context initialized.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        LOGGER.info("Application context destroying. Shutting down Search scheduler.");
        Search.shutdownScheduler();
    }
}
