package com.seleniumbidi.pages;

import com.seleniumbidi.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

/**
 * Base page class with common functionality
 */
public class BasePage {
    
    protected static final Logger logger = LoggerFactory.getLogger(BasePage.class);
    protected WebDriver driver;
    protected WebDriverWait wait;
    
    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = DriverManager.getWait();
    }
    
    /**
     * Find element with explicit wait
     */
    protected WebElement findElement(By locator) {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (Exception e) {
            logger.error("Element not found: {}", locator);
            throw new RuntimeException("Element not found: " + locator, e);
        }
    }
    
    /**
     * Find multiple elements with explicit wait
     */
    protected List<WebElement> findElements(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return driver.findElements(locator);
        } catch (Exception e) {
            logger.warn("Elements not found: {}", locator);
            return List.of();
        }
    }
    
    /**
     * Click element with explicit wait
     */
    protected WebElement clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
        logger.info("Clicked element: {}", locator);
        return element;
    }
    
    /**
     * Send keys to element with explicit wait
     */
    protected WebElement sendKeys(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
        logger.info("Sent keys to element: {} with text: {}", locator, text);
        return element;
    }
    
    /**
     * Get text from element with explicit wait
     */
    protected String getText(By locator) {
        WebElement element = findElement(locator);
        return element.getText();
    }
    
    /**
     * Check if element is present
     */
    protected boolean isElementPresent(By locator) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if element is visible
     */
    protected boolean isElementVisible(By locator) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Wait for page to load completely
     */
    protected void waitForPageLoad() {
        WebDriverWait pageWait = new WebDriverWait(driver, Duration.ofSeconds(30));
        pageWait.until(webDriver -> 
            ((org.openqa.selenium.JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
        logger.info("Page loaded completely");
    }
    
    /**
     * Scroll to element
     */
    protected WebElement scrollToElement(By locator) {
        WebElement element = findElement(locator);
        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView(true);", element);
        logger.info("Scrolled to element: {}", locator);
        return element;
    }
    
    /**
     * Execute JavaScript
     */
    public Object executeJavaScript(String script, Object... args) {
        return ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(script, args);
    }
    
    /**
     * Get page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Navigate to URL
     */
    public void navigateTo(String url) {
        driver.get(url);
        waitForPageLoad();
        logger.info("Navigated to: {}", url);
    }
    
    /**
     * Refresh page
     */
    public void refreshPage() {
        driver.navigate().refresh();
        waitForPageLoad();
        logger.info("Page refreshed");
    }
    
    /**
     * Go back
     */
    public void goBack() {
        driver.navigate().back();
        waitForPageLoad();
        logger.info("Navigated back");
    }
    
    /**
     * Go forward
     */
    public void goForward() {
        driver.navigate().forward();
        waitForPageLoad();
        logger.info("Navigated forward");
    }
}
