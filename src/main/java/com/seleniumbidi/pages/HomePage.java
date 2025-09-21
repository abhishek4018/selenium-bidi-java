package com.seleniumbidi.pages;

import com.seleniumbidi.config.TestConfig;
import org.openqa.selenium.By;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Home page object model
 */
public class HomePage extends BasePage {
    
    private static final Logger logger = LoggerFactory.getLogger(HomePage.class);
    
    // Locators
    private static final By SEARCH_BOX = By.name("q");
    private static final By SEARCH_BUTTON = By.name("btnK");
    private static final By SEARCH_RESULTS = By.id("search");
    private static final By LOGO = By.cssSelector("img[alt='Google']");
    private static final By FEELING_LUCKY_BUTTON = By.name("btnI");
    private static final By SEARCH_SUGGESTIONS = By.cssSelector(".aajZCb .sbct");
    
    public HomePage() {
        super();
    }
    
    /**
     * Navigate to home page
     */
    public HomePage navigateToHome() {
        navigateTo(TestConfig.GOOGLE_URL);
        return this;
    }
    
    /**
     * Navigate to home page with custom URL
     */
    public HomePage navigateToHome(String url) {
        navigateTo(url);
        return this;
    }
    
    /**
     * Perform search
     */
    public HomePage search(String query) {
        sendKeys(SEARCH_BOX, query);
        clickElement(SEARCH_BUTTON);
        waitForPageLoad();
        logger.info("Searched for: {}", query);
        return this;
    }
    
    /**
     * Click 'I'm Feeling Lucky' button
     */
    public HomePage clickFeelingLucky() {
        clickElement(FEELING_LUCKY_BUTTON);
        waitForPageLoad();
        logger.info("Clicked 'I'm Feeling Lucky' button");
        return this;
    }
    
    /**
     * Get number of search results
     */
    public int getSearchResultsCount() {
        List<org.openqa.selenium.WebElement> results = findElements(By.cssSelector("h3"));
        int count = results.size();
        logger.info("Found {} search results", count);
        return count;
    }
    
    /**
     * Check if Google logo is visible
     */
    public boolean isLogoVisible() {
        boolean visible = isElementVisible(LOGO);
        logger.info("Logo visible: {}", visible);
        return visible;
    }
    
    /**
     * Get search suggestions
     */
    public List<String> getSearchSuggestions() {
        List<org.openqa.selenium.WebElement> suggestions = findElements(SEARCH_SUGGESTIONS);
        List<String> suggestionTexts = suggestions.stream()
            .map(org.openqa.selenium.WebElement::getText)
            .collect(Collectors.toList());
        logger.info("Found {} search suggestions", suggestionTexts.size());
        return suggestionTexts;
    }
    
    /**
     * Clear search box
     */
    public HomePage clearSearch() {
        findElement(SEARCH_BOX).clear();
        logger.info("Cleared search box");
        return this;
    }
    
    /**
     * Get search box text
     */
    public String getSearchBoxText() {
        String text = findElement(SEARCH_BOX).getAttribute("value");
        logger.info("Search box text: {}", text);
        return text;
    }
    
    /**
     * Check if search button is enabled
     */
    public boolean isSearchButtonEnabled() {
        boolean enabled = findElement(SEARCH_BUTTON).isEnabled();
        logger.info("Search button enabled: {}", enabled);
        return enabled;
    }
    
    /**
     * Check if feeling lucky button is enabled
     */
    public boolean isFeelingLuckyButtonEnabled() {
        boolean enabled = findElement(FEELING_LUCKY_BUTTON).isEnabled();
        logger.info("Feeling lucky button enabled: {}", enabled);
        return enabled;
    }
    
    /**
     * Get page title
     */
    public String getPageTitle() {
        String title = super.getPageTitle();
        logger.info("Page title: {}", title);
        return title;
    }
    
    /**
     * Wait for search results to load
     */
    public HomePage waitForSearchResults() {
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions
                .presenceOfElementLocated(SEARCH_RESULTS));
            logger.info("Search results loaded");
        } catch (Exception e) {
            logger.warn("Search results not found or timeout");
        }
        return this;
    }
}
