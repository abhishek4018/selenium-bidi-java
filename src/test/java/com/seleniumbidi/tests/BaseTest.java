package com.seleniumbidi.tests;

import com.seleniumbidi.utils.BiDiManager;
import com.seleniumbidi.utils.DriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base test class with common setup and teardown
 */
public class BaseTest {
    
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        logger.info("Setting up test: {}", this.getClass().getSimpleName());
        
        // Create driver
        DriverManager.createDriver();
        
        // Initialize BiDi if supported
        if (DriverManager.isBiDiSupported()) {
            try {
                BiDiManager.initializeBiDi();
                BiDiManager.subscribeToDefaultEvents();
                logger.info("BiDi initialized successfully");
            } catch (Exception e) {
                logger.warn("BiDi initialization failed: {}", e.getMessage());
            }
        } else {
            logger.info("BiDi not supported with current driver");
        }
    }
    
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        logger.info("Tearing down test: {}", this.getClass().getSimpleName());
        
        // Cleanup BiDi
        BiDiManager.cleanup();
        
        // Quit driver
        DriverManager.quitDriver();
    }
    
    /**
     * Get current test name
     */
    protected String getTestName() {
        return Thread.currentThread().getStackTrace()[2].getMethodName();
    }
    
    /**
     * Log test step
     */
    protected void logStep(String step) {
        logger.info("Test Step: {}", step);
    }
    
    /**
     * Log assertion
     */
    protected void logAssertion(String assertion) {
        logger.info("Assertion: {}", assertion);
    }
}
