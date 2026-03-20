package org.seleniumtestng.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTests extends BaseClass {

    @BeforeMethod
    public void setUp() {
        // Launch browser and open Steam homepage
        browserLaunch();
        url("https://store.steampowered.com");
        implicitWait(10); // wait for elements to load
    }

    @AfterMethod
    public void tearDown() {
        // Close browser after each test
        closeBrowser();
    }

    // TC001: Verify homepage loads
    @Test
    public void TC001_verifyHomepageLoads() {
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Steam"), "Homepage did not load successfully");
    }

    // TC002: Verify navigation to community section
    @Test
    public void TC002_NavigatetoCommunitysection() {
      
        WebElement communityMenu = driver.findElement(By.xpath("//a[contains(text(),'COMMUNITY')]"));
        click(communityMenu);
        Assert.assertTrue(driver.getTitle().contains("Community"), "Community page did not open");
    }

    // TC003: Verify navigation to about section
    @Test
    public void TC003_NavigatetoAboutsection() throws InterruptedException {

    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    	    // Locate the About link by href containing /about
    	    WebElement aboutMenu = wait.until(
    	        ExpectedConditions.presenceOfElementLocated(
    	            By.cssSelector("a.menuitem[href*='/about']")
    	        )
    	    );

    	    // Scroll it into view (center of screen)
    	    ((JavascriptExecutor) driver).executeScript(
    	        "arguments[0].scrollIntoView({block: 'center'});", aboutMenu);

    	    // Small wait for JS animations
    	    Thread.sleep(500);

    	    // Click via JS (bypasses overlay/sticky header issues)
    	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", aboutMenu);

    	    // Wait for URL to contain /about/
    	    wait.until(ExpectedConditions.urlContains("/about/"));

    	    // Assertion
    	    Assert.assertTrue(driver.getCurrentUrl().contains("/about/"),
    	        "About page did not open. Actual URL: " + driver.getCurrentUrl());

    }
    
    // TC003: Verify navigation to about section
    @Test
    public void TC004_Navigatetosupportsection() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Locate SUPPORT menu link by href
        WebElement supportMenu = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("a.menuitem[href='https://help.steampowered.com/en/']")
            )
        );

        // Scroll into view (center)
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});", supportMenu);

        // Small wait for animations
        Thread.sleep(500);

        // Click via JS (bypasses sticky header/overlay issues)
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", supportMenu);

        // Wait for URL to contain /help/
        wait.until(ExpectedConditions.urlContains("help.steampowered.com"));

        // Assertion
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("help.steampowered.com"),
                "Support page did not open. Actual URL: " + currentURL);

    }
}