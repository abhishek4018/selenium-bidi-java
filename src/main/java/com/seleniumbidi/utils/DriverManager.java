package com.seleniumbidi.utils;

import com.seleniumbidi.config.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/**
 * Driver management utilities for Selenium BiDi
 */
public class DriverManager {
    
    private static final Logger logger = LoggerFactory.getLogger(DriverManager.class);
    private static WebDriver driver;
    private static WebDriverWait wait;
    private static RemoteWebDriver remoteDriver;
    
    /**
     * Create and configure WebDriver instance
     */
    public static WebDriver createDriver() {
        try {
            String browser = TestConfig.BROWSER.toLowerCase();
            logger.info("Creating {} driver", browser);
            
            switch (browser) {
                case "chrome":
                    driver = createChromeDriver();
                    break;
                case "firefox":
                    driver = createFirefoxDriver();
                    break;
                case "edge":
                    driver = createEdgeDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported browser: " + browser);
            }
            
            // Configure timeouts
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestConfig.IMPLICIT_WAIT));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestConfig.PAGE_LOAD_TIMEOUT));
            
            // Set window size
            driver.manage().window().setSize(new org.openqa.selenium.Dimension(
                TestConfig.WINDOW_WIDTH, TestConfig.WINDOW_HEIGHT));
            
            // Create WebDriverWait
            wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.EXPLICIT_WAIT));
            
            // Cast to RemoteWebDriver for BiDi support
            if (driver instanceof RemoteWebDriver) {
                remoteDriver = (RemoteWebDriver) driver;
            }
            
            logger.info("Driver created successfully");
            return driver;
            
        } catch (Exception e) {
            logger.error("Failed to create driver: {}", e.getMessage());
            throw new RuntimeException("Failed to create driver", e);
        }
    }
    
    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        
        if (TestConfig.HEADLESS) {
            options.addArguments("--headless");
        }
        
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--window-size=" + TestConfig.WINDOW_WIDTH + "," + TestConfig.WINDOW_HEIGHT);
        
        // Enable BiDi
        options.setExperimentalOption("useAutomationExtension", false);
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        
        return new ChromeDriver(options);
    }
    
    private static WebDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        
        if (TestConfig.HEADLESS) {
            options.addArguments("--headless");
        }
        
        options.addArguments("--width=" + TestConfig.WINDOW_WIDTH);
        options.addArguments("--height=" + TestConfig.WINDOW_HEIGHT);
        
        return new FirefoxDriver(options);
    }
    
    private static WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        
        if (TestConfig.HEADLESS) {
            options.addArguments("--headless");
        }
        
        options.addArguments("--window-size=" + TestConfig.WINDOW_WIDTH + "," + TestConfig.WINDOW_HEIGHT);
        
        return new EdgeDriver(options);
    }
    
    /**
     * Get current driver instance
     */
    public static WebDriver getDriver() {
        if (driver == null) {
            createDriver();
        }
        return driver;
    }
    
    /**
     * Get WebDriverWait instance
     */
    public static WebDriverWait getWait() {
        if (wait == null) {
            wait = new WebDriverWait(getDriver(), Duration.ofSeconds(TestConfig.EXPLICIT_WAIT));
        }
        return wait;
    }
    
    /**
     * Get RemoteWebDriver for BiDi operations
     */
    public static RemoteWebDriver getRemoteDriver() {
        if (remoteDriver == null && driver instanceof RemoteWebDriver) {
            remoteDriver = (RemoteWebDriver) driver;
        }
        return remoteDriver;
    }
    
    /**
     * Check if BiDi is supported
     */
    public static boolean isBiDiSupported() {
        return getRemoteDriver() != null && TestConfig.ENABLE_BIDI;
    }
    
    /**
     * Quit driver and cleanup
     */
    public static void quitDriver() {
        if (driver != null) {
            logger.info("Quitting driver");
            driver.quit();
            driver = null;
            wait = null;
            remoteDriver = null;
        }
    }
    
    /**
     * Navigate to URL
     */
    public static void navigateTo(String url) {
        getDriver().get(url);
        logger.info("Navigated to: {}", url);
    }
    
    /**
     * Get current page title
     */
    public static String getPageTitle() {
        return getDriver().getTitle();
    }
    
    /**
     * Get current URL
     */
    public static String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
}
