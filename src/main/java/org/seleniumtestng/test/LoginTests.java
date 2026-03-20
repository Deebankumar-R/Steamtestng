package org.seleniumtestng.test;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTests extends BaseClass {

    @BeforeMethod
    public void setUp() {
        browserLaunch();
        url("https://store.steampowered.com/login/");
        implicitWait(10);
    }

    @AfterMethod
    public void tearDown() {
        closeBrowser();
    }

    // TC010: Login with valid credentials
@Test(priority = 4)
    public void TC010_loginValid() {

        WebElement username = driver.findElement(By.xpath("(//input[contains(@class,'_2GBWeup5cttgbTw8FM3tfx')])[1]"));
        WebElement password = driver.findElement(By.xpath("(//input[contains(@class,'_2GBWeup5cttgbTw8FM3tfx')])[2]"));

        sendKeys(username, "deebankumar3");
        sendKeys(password, "Steam@12309");

        WebElement loginBtn = driver.findElement(By.xpath("//button[contains(text(),'Sign in')]"));
        click(loginBtn);
        

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter OTP: ");
        String otp = sc.nextLine();

        List<WebElement> otpBoxes = driver.findElements(By.xpath("//input[@maxlength='1']"));

        for (int i = 0; i < otp.length(); i++) {
        	otpBoxes.get(i).sendKeys(String.valueOf(otp.charAt(i)));
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement accountBtn = wait.until(
        	    ExpectedConditions.visibilityOfElementLocated(By.id("account_pulldown"))
        	);

        	Assert.assertEquals(accountBtn.getText().trim(), "kumardeeban21", 
        	    "Login failed - Username not matching");
    }

    // TC011: Login with invalid password
    @Test(priority = 2)
    public void TC011_loginInvalidPassword() {

        WebElement username = driver.findElement(By.xpath("(//input[contains(@class,'_2GBWeup5cttgbTw8FM3tfx')])[1]"));
        WebElement password = driver.findElement(By.xpath("(//input[contains(@class,'_2GBWeup5cttgbTw8FM3tfx')])[2]"));

        sendKeys(username, "valid_username");
        sendKeys(password, "wrong_password");

        WebElement loginBtn = driver.findElement(By.xpath("//button[contains(text(),'Sign in')]"));
        click(loginBtn);

        // Error message validation
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement errorMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Please check your password')]")
            )
        );

        Assert.assertTrue(errorMsg.isDisplayed(), 
            "Error message not displayed for invalid login");
    }

    // TC012: Login with empty fields
    @Test(priority = 1)
    public void TC012_loginEmptyFields() {

    	 String initialUrl = driver.getCurrentUrl();

    	    driver.findElement(By.xpath("//button[contains(text(),'Sign in')]")).click();

    	    // Small wait
    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

    	    // Check page URL did not change
    	    String afterUrl = driver.getCurrentUrl();
    	    Assert.assertEquals(afterUrl, initialUrl, "Login should not succeed with empty fields");
    }
    
    @Test(priority = 3)
    public void TC009_loginemptyPassword() {
    	 String initialUrl = driver.getCurrentUrl();
        WebElement username = driver.findElement(By.xpath("(//input[contains(@class,'_2GBWeup5cttgbTw8FM3tfx')])[1]"));
        WebElement password = driver.findElement(By.xpath("(//input[contains(@class,'_2GBWeup5cttgbTw8FM3tfx')])[2]"));

        sendKeys(username, "cyphertest3");
        sendKeys(password, "");

        WebElement loginBtn = driver.findElement(By.xpath("//button[contains(text(),'Sign in')]"));
        click(loginBtn);

        // Error message validation
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Check page URL did not change
	    String afterUrl = driver.getCurrentUrl();
	    Assert.assertEquals(afterUrl, initialUrl, "Login should not succeed with empty fields");

       
    }
}