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

public class CartTests extends BaseClass {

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

    // TC013: Verify cart icon update after adding item
 @Test
    public void TC013_verifyCartIconUpdate() throws InterruptedException {


        WebElement searchBox = driver.findElement(By.xpath("//input[@role='combobox']"));
        sendKeys(searchBox, "Counter-Strike 2");

        WebElement searchBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        click(searchBtn);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement firstResult = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".search_result_row[data-ds-appid]"))
        );
        click(firstResult);
        
        WebElement addtocart = driver.findElement(By.xpath("//a[contains(@href,'addToCart')]"));
        click(addtocart);
     
        // Wait for popup and click "View Cart"
        WebElement viewCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'View My Cart')]"))
        );
        click(viewCartBtn);

        // Verify we are on the Cart page
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Cart page not opened after adding from search");
        
       
    }
    
@Test
    public void TC014_addmultiplegame() throws InterruptedException {
    	
    	
    	TC013_verifyCartIconUpdate();

        WebElement searchBox = driver.findElement(By.xpath("//input[@role='combobox']"));
        sendKeys(searchBox, "pokemon");

        WebElement searchBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        click(searchBtn);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement firstResult = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector(".search_result_row[data-ds-appid]"))
        );
        click(firstResult);
        
        WebElement addtocart = driver.findElement(By.xpath("//a[contains(@href,'addToCart')]"));
        click(addtocart);
     
        // Wait for popup and click "View Cart"
        WebElement viewCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'View My Cart')]"))
        );
        click(viewCartBtn);

     
        WebElement cartCountDiv = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div._17GFdSD2pc0BquZk5cejg8.Panel.Focusable"))
        );

        // Get the text and extract number
        String itemsText = cartCountDiv.getText(); // Example: "2 items"
        int itemsCount = Integer.parseInt(itemsText.replaceAll("[^0-9]", ""));

        // Assert if greater than 1
        if (itemsCount > 1) {
            System.out.println("Test Passed: Cart has " + itemsCount + " items.");
        } else {
            System.out.println("Test Failed: Cart has less than 2 items.");
        }
        //Thread.sleep(10000);
    }
    
    @Test
    public void TC015_removeItemFromCart() throws InterruptedException {
    	TC013_verifyCartIconUpdate();
    	// 1️⃣ Click the "Remove all items" button
    	WebElement removeAllBtn = driver.findElement(
    	    By.xpath("//div[contains(@class,'_12zYFuKO2U-1QfeVxlGfwF') and text()='Remove all items']")
    	);
    	removeAllBtn.click();

    	// 2️⃣ Wait for the cart to update (you can adjust the wait time)
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	// 3️⃣ Check if the cart is empty
    	try {
    	    WebElement emptyCartMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
    	        By.xpath("//div[contains(text(),'Your cart is empty')]")
    	    ));
    	    
    	    if (emptyCartMsg.isDisplayed()) {
    	        System.out.println("✅ Test Passed: Cart is empty");
    	    }
    	} catch (Exception e) {
    	    System.out.println("❌ Test Failed: Cart still has items");
    	}
    }


    
}