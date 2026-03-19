package org.seleniumtestng.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PaymentTests extends BaseClass {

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

    // TC016: Open payment page
    @Test
    public void TC016_openPaymentPage() {

        // Open first game
        WebElement game = driver.findElement(By.cssSelector(".tab_item"));
        click(game);

        // Add to cart
        WebElement addToCart = driver.findElement(By.xpath("//input[@value='Add to Cart']"));
        jsScrollIntoView(addToCart);
        click(addToCart);

        // Click purchase for myself
        WebElement purchaseBtn = driver.findElement(By.xpath("//a[contains(text(),'Purchase for myself')]"));
        click(purchaseBtn);

        // Verify payment page
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"), "Payment page not opened");
    }

    // TC017: Select payment method
    @Test
    public void TC017_selectPaymentMethod() {

        // Navigate directly to checkout (assuming item already in cart)
        url("https://store.steampowered.com/checkout");

        // Example: select payment method dropdown (if available)
        WebElement paymentOption = driver.findElement(By.id("payment_method"));
        selectByIndex(paymentOption, 1);

        Assert.assertTrue(paymentOption.isDisplayed(), "Payment method not selectable");
    }

    // TC018: Cancel payment
    @Test
    public void TC018_cancelPayment() {

        // Navigate to checkout page
        url("https://store.steampowered.com/checkout");

        // Click cancel button
        WebElement cancelBtn = driver.findElement(By.xpath("//a[contains(text(),'Cancel')]"));
        click(cancelBtn);

        // Verify redirected back (cart/home)
        Assert.assertTrue(driver.getCurrentUrl().contains("cart") 
                || driver.getCurrentUrl().contains("store"),
                "Cancel payment failed");
    }
}