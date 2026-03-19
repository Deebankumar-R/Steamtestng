package org.seleniumtestng.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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

    // TC002: Verify navigation menu
    @Test
    public void TC002_verifyNavigationMenu() {
        // Store menu
        WebElement storeMenu = driver.findElement(By.xpath("//a[contains(text(),'STORE')]"));
        click(storeMenu);
     // Locate the store banner element (replace with the correct id or class)
        WebElement storeBanner = driver.findElement(By.id("home_featured_and_recommended"));

        // Get the text/content of that element
        String bannerText = storeBanner.getText();

        // Verify that it contains "Store"
        Assert.assertTrue(bannerText.contains("home_featured_and_recommended"), "Store banner does not contain 'Store'");
        // Navigate back and test Community menu
        driver.navigate().back();
        WebElement communityMenu = driver.findElement(By.xpath("//a[contains(text(),'COMMUNITY')]"));
        click(communityMenu);
        Assert.assertTrue(driver.getTitle().contains("Community"), "Community page did not open");
    }

    // TC003: Verify banner display
    @Test
    public void TC003_verifyBannerDisplay() {
        WebElement banner = driver.findElement(By.cssSelector(".home_page_content .large_banner"));
        Assert.assertTrue(banner.isDisplayed(), "Homepage banner is not displayed");
    }
}