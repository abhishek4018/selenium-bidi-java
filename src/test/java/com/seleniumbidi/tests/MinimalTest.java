package com.seleniumbidi.tests;

import com.seleniumbidi.pages.HomePage;
import com.seleniumbidi.utils.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Minimal test class to verify basic Selenium setup
 */
public class MinimalTest extends BaseTest {
    
    @Test(description = "Test driver creation")
    public void testDriverCreation() {
        logStep("Verify driver is created successfully");
        
        Assert.assertNotNull(DriverManager.getDriver(), "Driver should not be null");
        logAssertion("Driver created successfully");
    }
    
    @Test(description = "Test navigation to Google")
    public void testNavigateToGoogle() {
        logStep("Navigate to Google");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        String title = homePage.getPageTitle();
        logStep("Page title: " + title);
        
        logAssertion("Page title should not be empty");
        Assert.assertFalse(title.isEmpty(), "Page title should not be empty");
        Assert.assertTrue(title.toLowerCase().contains("google"), 
            "Page title should contain 'Google'");
    }
    
    @Test(description = "Test current URL")
    public void testCurrentUrl() {
        logStep("Navigate to Google and verify URL");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        String url = homePage.getCurrentUrl();
        logStep("Current URL: " + url);
        
        logAssertion("URL should contain 'google'");
        Assert.assertTrue(url.toLowerCase().contains("google"), 
            "URL should contain 'google'");
    }
    
    @Test(description = "Test page source length")
    public void testPageSourceLength() {
        logStep("Navigate to Google and check page source");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        String pageSource = DriverManager.getDriver().getPageSource();
        int sourceLength = pageSource.length();
        logStep("Page source length: " + sourceLength + " characters");
        
        logAssertion("Page source should have substantial content");
        Assert.assertTrue(sourceLength > 100, 
            "Page source should have substantial content (more than 100 characters)");
    }
    
    @Test(description = "Test window size")
    public void testWindowSize() {
        logStep("Check window size");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        org.openqa.selenium.Dimension size = DriverManager.getDriver().manage().window().getSize();
        logStep("Window size: " + size.width + "x" + size.height);
        
        logAssertion("Window size should be greater than 0");
        Assert.assertTrue(size.width > 0, "Window width should be greater than 0");
        Assert.assertTrue(size.height > 0, "Window height should be greater than 0");
    }
    
    @Test(description = "Test basic search functionality")
    public void testBasicSearchFunctionality() {
        logStep("Navigate to Google and perform search");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        logStep("Verify page loaded");
        Assert.assertTrue(homePage.isLogoVisible(), "Google logo should be visible");
        
        logStep("Perform search");
        homePage.search("selenium webdriver");
        
        logStep("Verify search results");
        int resultCount = homePage.getSearchResultsCount();
        logStep("Search results count: " + resultCount);
        
        logAssertion("Should have search results");
        Assert.assertTrue(resultCount > 0, "Should have search results");
    }
    
    @Test(description = "Test multiple searches")
    public void testMultipleSearches() {
        logStep("Navigate to Google");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        String[] searchQueries = {"java", "selenium", "testng", "webdriver"};
        
        for (String query : searchQueries) {
            logStep("Search for: " + query);
            homePage.clearSearch();
            homePage.search(query);
            
            int resultCount = homePage.getSearchResultsCount();
            logStep("Search results for '" + query + "': " + resultCount);
            
            logAssertion("Should have search results for: " + query);
            Assert.assertTrue(resultCount > 0, 
                "Should have search results for: " + query);
        }
    }
    
    @Test(description = "Test JavaScript execution")
    public void testJavaScriptExecution() {
        logStep("Navigate to Google and execute JavaScript");
        
        HomePage homePage = new HomePage();
        homePage.navigateToHome();
        
        logStep("Execute JavaScript to get page title");
        String title = (String) homePage.executeJavaScript("return document.title;");
        logStep("JavaScript returned title: " + title);
        
        logAssertion("JavaScript should return page title");
        Assert.assertNotNull(title, "JavaScript should return page title");
        Assert.assertTrue(title.toLowerCase().contains("google"), 
            "Title should contain 'Google'");
        
        logStep("Execute JavaScript with parameters");
        Object result = homePage.executeJavaScript("return arguments[0] + arguments[1];", 5, 10);
        logStep("JavaScript calculation result: " + result);
        
        logAssertion("JavaScript calculation should work");
        Assert.assertEquals(result, 15, "JavaScript calculation should return 15");
    }
}