package org.seleniumtestng.test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class FilterSortingTests extends BaseClass {

    @BeforeMethod
    public void setUp() {
        browserLaunch();
        url("https://store.steampowered.com/search/");
        implicitWait(10);
    }

    @AfterMethod
    public void tearDown() {
        closeBrowser();
    }

    // TC021: Filter by price
    @Test
    public void TC022_filterByPrice() {

    	 WebElement slider = driver.findElement(By.id("price_range"));
    	    
    	    int width = slider.getSize().width;
    	    int currentValue = Integer.parseInt(slider.getAttribute("value"));
    	    int targetValue = 0; // Free
    	    double offset = ((double)(targetValue - currentValue) / 13) * width;

    	    Actions move = new Actions(driver);
    	    move.clickAndHold(slider).moveByOffset((int)offset, 0).release().perform();

    	    // Wait for results to refresh
    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	    WebElement results = wait.until(
    	        ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search_results"))
    	    );

    	    Assert.assertTrue(results.isDisplayed(), "Filtered results not displayed");

    	    // Optional: verify all games are free
    	    List<WebElement> prices = results.findElements(By.cssSelector(".search_price"));
    	    for (WebElement price : prices) {
    	        Assert.assertTrue(price.getText().trim().equals("Free"), "Non-free game found in results");
    }
    	    
    }
    // TC022: Filter by genre
    @Test
    public void TC023_filterByGenre() {

    	// Locate the clickable span
    	WebElement actionFilter = driver.findElement(
    	    By.xpath("//span[@data-loc='Action' and contains(@class,'tab_filter_control_include')]")
    	);

    	// Scroll into view
    	jsScrollIntoView(actionFilter);

    	// Click using JS
    	jsClick(actionFilter);

    	// Wait for search results
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement results = wait.until(
    	    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search_results"))
    	);

    	Assert.assertTrue(results.isDisplayed(), "Action filter not applied");
    }

    // TC023: Sort by popularity
    @Test
    public void TC024_sortByUserreviews() {

        // Click sort dropdown
    	
    	WebElement sortDropdown = driver.findElement(By.id("sort_by_trigger"));

    	// Scroll and click using JS
    	jsScrollIntoView(sortDropdown);
    	jsClick(sortDropdown);
    	
    	WebElement userReviews = driver.findElement(By.id("Reviews_DESC"));

    	// Scroll into view and JS click
    	jsScrollIntoView(userReviews);
    	jsClick(userReviews);

    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement firstResult = wait.until(
    	    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search_result_row"))
    	);

    	Assert.assertTrue(firstResult.isDisplayed(), "Search results not displayed after sorting by User Reviews");
    }

    // TC024: Sort by release date
    @Test
    public void TC025_sortByReleaseDate() {

        // Click sort dropdown
    	WebElement sortDropdown = driver.findElement(By.id("sort_by_trigger"));

    	// Scroll and click using JS
    	jsScrollIntoView(sortDropdown);
    	jsClick(sortDropdown);
    	
    	WebElement userReviews = driver.findElement(By.id("Released_DESC"));

    	// Scroll into view and JS click
    	jsScrollIntoView(userReviews);
    	jsClick(userReviews);

    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement firstResult = wait.until(
    	    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search_result_row"))
    	);

    	Assert.assertTrue(firstResult.isDisplayed(), "Search results not displayed after sorting by User Reviews");
   

       
    }
    // TC024: Sort by Highest Price
    @Test
    public void TC026_sortByHighestPrice() {

    	WebElement sortBtn = driver.findElement(By.id("sort_by_trigger"));
    	sortBtn.click();

    	// Select "Highest Price"
    	WebElement highestPrice = driver.findElement(By.xpath("//a[contains(text(),'Highest Price')]"));
    	highestPrice.click();

    	// Get all prices
    	List<WebElement> prices = driver.findElements(By.className("search_price"));

    	List<Double> priceList = new ArrayList<>();

    	for(WebElement price : prices){
    	    String text = price.getText().replaceAll("[^0-9.]", "");
    	    if(!text.isEmpty()){
    	        priceList.add(Double.parseDouble(text));
    	    }
    	}

    	// Verify descending order
    	for(int i=0; i<priceList.size()-1; i++){
    	    Assert.assertTrue(priceList.get(i) >= priceList.get(i+1),
    	        "Prices are not sorted in descending order");
    	}
       
    }
    
    @Test
    public void TC027_filterByOS() {

    	// Locate the clickable span
    	WebElement OSFilter = driver.findElement(
    	    By.xpath("//span[@data-loc='Windows' and @role='button']")
    	);

    	// Scroll into view
    	jsScrollIntoView(OSFilter);

    	// Click using JS
    	jsClick(OSFilter);

    	// Wait for search results
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement results = wait.until(
    	    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search_results"))
    	);

    	Assert.assertTrue(results.isDisplayed(), "OS filter not applied");
    }
    
    @Test
    public void TC028_filterByLanguage() {

    	// Locate the clickable span
    	WebElement langFilter = driver.findElement(
    	    By.xpath("//span[@data-loc='Japanese' and @role='button']")
    	);

    	// Scroll into view
    	jsScrollIntoView(langFilter);

    	// Click using JS
    	jsClick(langFilter);

    	// Wait for search results
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	WebElement results = wait.until(
    	    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search_results"))
    	);

    	Assert.assertTrue(results.isDisplayed(), "language filter not applied");
    }
 
}