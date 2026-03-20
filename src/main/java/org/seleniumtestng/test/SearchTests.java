package org.seleniumtestng.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SearchTests extends BaseClass {

    @BeforeMethod
    public void setUp() {
        browserLaunch();
        url("https://store.steampowered.com");
        implicitWait(10);
    }

    @AfterMethod
    public void tearDown() {
        closeBrowser();
    }

    // TC004: Search valid game
    @Test
    public void TC007_searchValidGame() {

        WebElement searchBox = driver.findElement(By.xpath("//input[@role='combobox']"));
        sendKeys(searchBox, "Counter-Strike 2");

        WebElement searchBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        click(searchBtn);

        WebElement results = driver.findElement(By.cssSelector(".search_results"));
        Assert.assertTrue(results.isDisplayed(), "Search results not displayed");
    }

    // TC005: Search invalid game
    @Test
    public void TC005_searchInvalidGame() {

        WebElement searchBox = driver.findElement(By.xpath("//input[@role='combobox']"));
        sendKeys(searchBox, "randomtext123xyz");

        WebElement searchBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        click(searchBtn);

        WebElement noResults = driver.findElement(By.cssSelector(".search_results"));
        Assert.assertTrue(noResults.isDisplayed(), "No results page not displayed");
    }

    // TC006: Search with special characters
    @Test
    public void TC006_searchSpecialCharacters() {

        WebElement searchBox = driver.findElement(By.xpath("//input[@role='combobox']"));
        sendKeys(searchBox, "@#$%");

        WebElement searchBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        click(searchBtn);

        WebElement resultsContainer = driver.findElement(By.cssSelector(".search_results"));
        Assert.assertTrue(resultsContainer.isDisplayed(), "System failed to handle special characters");
    }
    @Test
    public void TC008_search() {

        WebElement searchBox = driver.findElement(By.xpath("//input[@role='combobox']"));
        sendKeys(searchBox, "");

        WebElement searchBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        click(searchBtn);

        WebElement resultsContainer = driver.findElement(By.cssSelector(".search_results"));
        Assert.assertTrue(resultsContainer.isDisplayed(), "System failed to handle empty characters");
    }
    
}