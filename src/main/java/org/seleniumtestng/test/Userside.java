package org.seleniumtestng.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

public class Userside extends BaseClass{

    static WebDriver driver;

    // ================================
    // Setup & Teardown
    // ================================
    @BeforeSuite
    public void setUpSuite() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginToSteam("cyphertest3", "Steamtest@123"); // login with OTP
    }

    @AfterSuite
    public void tearDownSuite() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ================================
    // Utility Methods
    // ================================
    public void loginToSteam(String usernameStr, String passwordStr) {
        driver.get("https://store.steampowered.com/login/");

        WebElement username = driver.findElement(By.xpath("(//input[contains(@class,'_2GBWeup5cttgbTw8FM3tfx')])[1]"));
        WebElement password = driver.findElement(By.xpath("(//input[contains(@class,'_2GBWeup5cttgbTw8FM3tfx')])[2]"));

        username.sendKeys(usernameStr);
        password.sendKeys(passwordStr);

        WebElement loginBtn = driver.findElement(By.xpath("//button[contains(text(),'Sign in')]"));
        loginBtn.click();

        // Wait for OTP input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter OTP: ");
        String otp = sc.nextLine();

        List<WebElement> otpBoxes = driver.findElements(By.xpath("//input[@maxlength='1']"));
        for (int i = 0; i < otp.length(); i++) {
            otpBoxes.get(i).sendKeys(String.valueOf(otp.charAt(i)));
        }

        // Wait for account button to confirm login
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement accountBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("account_pulldown")));

        Assert.assertEquals(accountBtn.getText().trim(), "deebankumar413",
                "Login failed - Username not matching");
        System.out.println("Login successful!");
    }




    public void openUrl(String url) {
        driver.get(url);
    }

   
    // ================================
    // Wishlist Tests
    // ================================
   @Test(priority = 1)
    public void TC019_addToWishlist() throws InterruptedException {
    	openUrl("https://store.steampowered.com");

    	WebElement searchBox = driver.findElement(By.xpath("//input[@role='combobox']"));
    	sendKeys(searchBox, "counterstrike");

    	WebElement searchBtn = driver.findElement(By.xpath("//button[@type='submit']"));
    	click(searchBtn);

    	// Click the 3-dot options menu (first result)
    	WebElement optionsBtn = driver.findElement(By.xpath("(//div[contains(@class,'ds_options')])[1]"));
    	click(optionsBtn);

    	// Click "Add to your wishlist"
    	WebElement wishlistBtn = driver.findElement(
    	        By.xpath("//div[text()='Add to your wishlist' and contains(@class,'option')]")
    	);
    	click(wishlistBtn);

    	// Click Wishlist navigation
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	 WebElement viewwishlistBtn = wait.until(
                 ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'https://store.steampowered.com/wishlist') and contains(text(),'Wishlist')][1]"))
         );
         click(viewwishlistBtn);
         
         

         boolean isEmpty;

         try {
             WebElement emptyMsg = wait.until(
                 ExpectedConditions.visibilityOfElementLocated(
                     By.xpath("//*[contains(text(),'Your wishlist is empty')]")
                 )
             );
             isEmpty = emptyMsg.isDisplayed();
         } catch (Exception e) {
             isEmpty = false; // message not found → wishlist NOT empty
         }

         // Assertion
         Assert.assertFalse(isEmpty, "Wishlist is empty");
         System.out.println(" Wishlist has items");


    	
    }

@Test(priority = 2)
    public void TC020_removeFromWishlist() {
        
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    
    // Click first remove button
    WebElement removeBtn = wait.until(
        ExpectedConditions.elementToBeClickable(
            By.xpath("//button[text()='remove']")
        )
    );
    removeBtn.click();
 // Check if the "Your wishlist is empty." message is displayed
    WebElement emptyMsg = driver.findElement(By.xpath("//h3[text()='Your wishlist is empty.']"));

    if (emptyMsg.isDisplayed()) {
        System.out.println("Test Passed: Wishlist is empty");
    } else {
        System.out.println("Test Failed: Wishlist still has items");
    }

    }

    // ================================
    // Payment Tests
    // ================================
   // @Test(priority = 3)
    public void TC_openPaymentPage() {
        openUrl("https://store.steampowered.com");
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
        
        
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("(//button[text()='Continue to payment'])[1]")
        ));
        Actions actions = new Actions(driver);
        actions.doubleClick(btn).perform();
        WebElement paymentHeader = driver.findElement(By.xpath("//div[text()='Payment Methods' and contains(@class,'block_header')]"));
        if(paymentHeader.isDisplayed()) {
            System.out.println("Test Case Passed: Payment Methods section is visible.");
        } else {
            System.out.println("Test Case Failed: Payment Methods section is not visible.");
        }
    }
    
    @Test(priority=3)
    public void TC017_verifyProfilePageOpens() throws InterruptedException {
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	    // Step 1: Click account pulldown button
    	    WebElement accountBtn = wait.until(ExpectedConditions.elementToBeClickable(
    	        By.xpath("//button[@id='account_pulldown']")
    	    ));
    	    accountBtn.click();
    	    System.out.println("✅ Clicked account dropdown button");

    	    // Step 2: Wait for dropdown to be visible
    	    wait.until(ExpectedConditions.visibilityOfElementLocated(
    	        By.xpath("//div[@id='account_dropdown']")
    	    ));
    	    System.out.println("✅ Dropdown opened");

    	    // Step 3: Small pause for dropdown animation
    	    Thread.sleep(1000);

    	    // Step 4: Find Account Details link
    	    WebElement accountDetailsLink = wait.until(ExpectedConditions.presenceOfElementLocated(
    	        By.xpath("//a[contains(@class,'popup_menu_item') and contains(@href,'/account/')]")
    	    ));

    	    // Step 5: JS click
    	    JavascriptExecutor js = (JavascriptExecutor) driver;
    	    js.executeScript("arguments[0].click();", accountDetailsLink);
    	    System.out.println("✅ Clicked Account Details link");

    	    // Step 6: Wait for account page to load
    	    wait.until(ExpectedConditions.urlContains("steampowered.com/account"));

    	    // Step 7: Verify URL
    	    String currentUrl = driver.getCurrentUrl();
    	    Assert.assertTrue(
    	        currentUrl.contains("steampowered.com/account"),
    	        "Account page did not open! URL: " + currentUrl
    	    );
    	    System.out.println("✅ Account page opened! URL: " + currentUrl);
    }
    @Test(priority=4)
    public void TC016_viewmyprofile() throws InterruptedException {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Click account pulldown button
        WebElement accountBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@id='account_pulldown']")
        ));
        accountBtn.click();
        System.out.println("✅ Clicked account dropdown button");

        // Step 2: Wait for dropdown to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@id='account_dropdown']")
        ));
        System.out.println("✅ Dropdown opened");

        // Step 3: Small pause for dropdown animation
        Thread.sleep(1000);

        // Step 4: Find View my profile link
        WebElement viewProfileLink = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//a[@class='popup_menu_item' and contains(text(),'View my profile')]")
        ));

        // Step 5: JS click
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", viewProfileLink);
        System.out.println("✅ Clicked View my profile link");

        // Step 6: Wait for profile page to load
        wait.until(ExpectedConditions.urlContains("steamcommunity.com/profiles/"));

        // Step 7: Verify URL contains profile ID
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("steamcommunity.com/profiles/"),
            "Profile page did not open! URL: " + currentUrl
        );
        System.out.println("✅ Profile page opened! URL: " + currentUrl);

           }
    @Test(priority=5)
    public void TC018_storepreferencess() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Click account pulldown button
        WebElement accountBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@id='account_pulldown']")
        ));
        accountBtn.click();
        System.out.println("✅ Clicked account dropdown button");

        // Step 2: Wait for dropdown to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@id='account_dropdown']")
        ));
        System.out.println("✅ Dropdown opened");

        // Step 3: Small pause for dropdown animation
        Thread.sleep(1000);

        // Step 4: Find Store preferences link
        WebElement storePrefsLink = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//a[@class='popup_menu_item' and contains(text(),'Store preferences')]")
        ));

        // Step 5: JS click
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", storePrefsLink);
        System.out.println("✅ Clicked Store preferences link");

        // Step 6: Wait for preferences page to load
        wait.until(ExpectedConditions.urlContains("/account/preferences/"));

        // Step 7: Verify URL
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("/account/preferences/"),
            "Store preferences page did not open! URL: " + currentUrl
        );
        System.out.println("✅ Store preferences page opened! URL: " + currentUrl);
   }
    
    @Test(priority=6)
    public void TC021_verifySignOut() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Click account pulldown button
        WebElement accountBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[@id='account_pulldown']")
        ));
        accountBtn.click();
        System.out.println("✅ Clicked account dropdown button");

        // Step 2: Wait for dropdown to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@id='account_dropdown']")
        ));
        System.out.println("✅ Dropdown opened");

        // Step 3: Small pause for dropdown animation
        Thread.sleep(1000);

        // Step 4: Find Sign out link
        WebElement signOutLink = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//a[@class='popup_menu_item' and contains(text(),'Sign out of account')]")
        ));

        // Step 5: JS click
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", signOutLink);
        System.out.println("✅ Clicked Sign out link");

        // Step 6: Wait for page to load after sign out
        wait.until(ExpectedConditions.urlContains("steampowered.com"));

        // Step 7: Verify user is signed out - login button visible
        WebElement loginBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//a[contains(text(),'sign in')]")
        ));
        Assert.assertTrue(
            loginBtn.isDisplayed(),
            "User is still logged in! Login button not found!"
        );
        System.out.println("✅ User signed out successfully!");

        
    }
    
}

 
