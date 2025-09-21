package com.seleniumbidi.config;

import java.util.Arrays;
import java.util.List;

/**
 * Configuration class for Selenium BiDi project
 */
public class TestConfig {
    
    // Base URLs
    public static final String BASE_URL = "https://example.com";
    public static final String TEST_URL = "https://httpbin.org";
    public static final String GOOGLE_URL = "https://www.google.com";
    
    // Browser settings
    public static final String BROWSER = System.getProperty("browser", "chrome");
    public static final boolean HEADLESS = Boolean.parseBoolean(System.getProperty("headless", "false"));
    public static final int WINDOW_WIDTH = 1920;
    public static final int WINDOW_HEIGHT = 1080;
    
    // Timeouts
    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 20;
    public static final int PAGE_LOAD_TIMEOUT = 30;
    
    // BiDi specific settings
    public static final boolean ENABLE_BIDI = true;
    public static final List<String> BIDI_EVENTS = Arrays.asList(
        "browsingContext.domContentLoaded",
        "browsingContext.load",
        "network.beforeRequestSent",
        "network.responseCompleted",
        "log.entryAdded"
    );
    
    // Test data
    public static class TestData {
        public static final String VALID_USERNAME = "testuser";
        public static final String VALID_PASSWORD = "testpass123";
        public static final String INVALID_USERNAME = "invalid";
        public static final String INVALID_PASSWORD = "wrong";
    }
    
    // Report settings
    public static final String REPORTS_DIR = "target/reports";
    public static final String SCREENSHOTS_DIR = "target/screenshots";
    public static final String ALLURE_RESULTS_DIR = "target/allure-results";
    
    // Logging
    public static final String LOG_LEVEL = System.getProperty("log.level", "INFO");
    public static final String LOG_FILE = "target/logs/selenium.log";
}
