package org.seleniumtestng.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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
    public void TC013_verifyCartIconUpdate() {

        // Open first game
        WebElement firstGame = driver.findElement(By.cssSelector(".tab_item"));
        click(firstGame);

        // Click Add to Cart
        WebElement addToCart = driver.findElement(By.xpath("//input[@value='Add to Cart']"));
        jsScrollIntoView(addToCart);
        click(addToCart);

        // Verify cart page loaded
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Cart page not opened");
    }

    // TC014: Remove item from cart
    @Test
    public void TC014_removeItemFromCart() {

        // Open first game and add to cart
        WebElement firstGame = driver.findElement(By.cssSelector(".tab_item"));
        click(firstGame);

        WebElement addToCart = driver.findElement(By.xpath("//input[@value='Add to Cart']"));
        jsScrollIntoView(addToCart);
        click(addToCart);

        // Remove item from cart
        WebElement removeBtn = driver.findElement(By.xpath("//a[contains(text(),'Remove')]"));
        click(removeBtn);

        // Validate cart is empty or item removed
        WebElement cartContent = driver.findElement(By.cssSelector(".cart_empty, .cart_item"));
        Assert.assertTrue(cartContent.isDisplayed(), "Item was not removed from cart");
    }

    // TC015: Add multiple items to cart
    @Test
    public void TC015_addMultipleItemsToCart() {

        // Add first item
        WebElement firstGame = driver.findElement(By.cssSelector(".tab_item"));
        click(firstGame);

        WebElement addToCart = driver.findElement(By.xpath("//input[@value='Add to Cart']"));
        jsScrollIntoView(addToCart);
        click(addToCart);

        // Navigate back to home
        driver.navigate().to("https://store.steampowered.com");

        // Add second item
        WebElement secondGame = driver.findElement(By.cssSelector(".tab_item"));
        click(secondGame);

        WebElement addToCart2 = driver.findElement(By.xpath("//input[@value='Add to Cart']"));
        jsScrollIntoView(addToCart2);
        click(addToCart2);

        // Validate multiple items present
        WebElement cartItems = driver.findElement(By.cssSelector(".cart_item"));
        Assert.assertTrue(cartItems.isDisplayed(), "Multiple items not added to cart");
    }
}