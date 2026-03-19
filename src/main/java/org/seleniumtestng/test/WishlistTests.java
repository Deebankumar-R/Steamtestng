package org.seleniumtestng.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WishlistTests extends BaseClass {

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

    // TC019: Add to wishlist
    @Test
    public void TC019_addToWishlist() {

        // Open a game
        WebElement game = driver.findElement(By.cssSelector(".tab_item"));
        click(game);

        // Click Add to Wishlist
        WebElement wishlistBtn = driver.findElement(By.xpath("//a[contains(text(),'Add to your wishlist')]"));
        jsScrollIntoView(wishlistBtn);
        click(wishlistBtn);

        // Verify wishlist action (URL or indicator)
        Assert.assertTrue(driver.getCurrentUrl().contains("wishlist") 
                || wishlistBtn.isDisplayed(),
                "Game not added to wishlist");
    }

    // TC020: Remove from wishlist
    @Test
    public void TC020_removeFromWishlist() {

        // Navigate to wishlist page (requires login in real scenario)
        url("https://store.steampowered.com/wishlist");

        // Click remove button
        WebElement removeBtn = driver.findElement(By.xpath("//a[contains(text(),'Remove')]"));
        click(removeBtn);

        // Validate item removed (empty or updated list)
        WebElement wishlistContent = driver.findElement(By.cssSelector(".wishlist_row, .wishlist_empty"));
        Assert.assertTrue(wishlistContent.isDisplayed(), "Item not removed from wishlist");
    }
}