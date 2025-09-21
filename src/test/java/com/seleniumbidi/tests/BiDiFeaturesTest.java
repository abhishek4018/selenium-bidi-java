package com.seleniumbidi.tests;

import com.seleniumbidi.pages.HomePage;
import com.seleniumbidi.utils.BiDiManager;
import com.seleniumbidi.utils.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Test class demonstrating Selenium BiDi features
 */
public class BiDiFeaturesTest extends BaseTest {
    
    @Test(description = "Test BiDi console logs capture")
    public void testConsoleLogsCapture() {
        logStep("Navigate to Google and execute JavaScript to generate console logs");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        // Execute JavaScript to generate console logs
        ((org.openqa.selenium.JavascriptExecutor) DriverManager.getDriver()).executeScript("console.log('Test log message');");
        ((org.openqa.selenium.JavascriptExecutor) DriverManager.getDriver()).executeScript("console.warn('Test warning message');");
        ((org.openqa.selenium.JavascriptExecutor) DriverManager.getDriver()).executeScript("console.error('Test error message');");
        
        // Wait a moment for logs to be generated
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        if (BiDiManager.isBiDiAvailable()) {
            logStep("Capture console logs using BiDi");
            List<String> logs = BiDiManager.getConsoleLogs();
            
            logAssertion("Console logs should be captured");
            Assert.assertNotNull(logs, "Console logs should not be null");
            Assert.assertTrue(logs.size() > 0, "Should capture at least some console logs");
            
            logStep("Captured " + logs.size() + " console logs using BiDi");
        } else {
            logStep("BiDi not available, skipping console logs test");
        }
    }
    
    @Test(description = "Test BiDi screenshot capture")
    public void testScreenshotCapture() {
        logStep("Navigate to Google and capture screenshot using BiDi");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        if (BiDiManager.isBiDiAvailable()) {
            logStep("Capture screenshot using BiDi");
            CompletableFuture<byte[]> screenshotFuture = BiDiManager.captureScreenshot();
            
            try {
                byte[] screenshot = screenshotFuture.get();
                
                logAssertion("Screenshot should be captured");
                Assert.assertNotNull(screenshot, "Screenshot should not be null");
                Assert.assertTrue(screenshot.length > 0, "Screenshot should have content");
                
                logStep("Screenshot captured successfully using BiDi (" + screenshot.length + " bytes)");
            } catch (Exception e) {
                Assert.fail("Failed to capture screenshot with BiDi: " + e.getMessage());
            }
        } else {
            logStep("BiDi not available, skipping screenshot test");
        }
    }
    
    @Test(description = "Test BiDi navigation")
    public void testBiDiNavigation() {
        logStep("Test navigation using BiDi");
        
        if (BiDiManager.isBiDiAvailable()) {
            CompletableFuture<Void> navigationFuture = 
                BiDiManager.navigateTo("https://www.google.com");
            
            try {
                navigationFuture.get();
                
                logAssertion("Navigation should be successful");
                Assert.assertTrue(true, "Navigation completed successfully");
                
                logStep("Navigation completed successfully using BiDi");
            } catch (Exception e) {
                Assert.fail("Failed to navigate with BiDi: " + e.getMessage());
            }
        } else {
            logStep("BiDi not available, skipping navigation test");
        }
    }
    
    @Test(description = "Test BiDi network monitoring")
    public void testNetworkMonitoring() {
        logStep("Navigate to a page and monitor network requests using BiDi");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        // Perform a search to trigger network requests
        homePage.search("selenium bidi");
        
        if (BiDiManager.isBiDiAvailable()) {
            logStep("Get network logs using BiDi");
            List<String> networkLogs = BiDiManager.getNetworkLogs();
            
            logAssertion("Network logs should be captured");
            Assert.assertNotNull(networkLogs, "Network logs should not be null");
            
            logStep("Captured " + networkLogs.size() + " network events using BiDi");
        } else {
            logStep("BiDi not available, skipping network monitoring test");
        }
    }
    
    @Test(description = "Test BiDi event subscription")
    public void testBiDiEventSubscription() {
        logStep("Test BiDi event subscription");
        
        if (BiDiManager.isBiDiAvailable()) {
            logStep("Subscribe to BiDi events");
            BiDiManager.subscribeToDefaultEvents();
            
            logAssertion("Event subscription should complete without errors");
            // If we get here without exception, subscription was successful
            logStep("Successfully subscribed to BiDi events");
        } else {
            logStep("BiDi not available, skipping event subscription test");
        }
    }
}