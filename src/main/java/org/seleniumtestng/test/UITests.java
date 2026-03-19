package org.seleniumtestng.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UITests extends BaseClass {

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

    // TC025: Verify button alignment
    @Test
    public void TC025_verifyButtonAlignment() {

    	// Locate buttons
    	WebElement installBtn = driver.findElement(By.xpath("//a[contains(text(),'Install Steam')]"));
    	WebElement loginBtn = driver.findElement(By.xpath("//a[contains(text(),'Sign In') or contains(text(),'login')]"));

    	// Scroll both buttons into view (optional but safer)
    	jsScrollIntoView(installBtn);
    	jsScrollIntoView(loginBtn);

    	// Get Y coordinates
    	int installY = installBtn.getLocation().getY();
    	int loginY = loginBtn.getLocation().getY();

    	// Print for debugging
    	System.out.println("Install button Y: " + installY);
    	System.out.println("Login button Y: " + loginY);

    	// Assert horizontal alignment
    	Assert.assertEquals(installY, loginY, "Buttons are not properly aligned horizontally");
    }

    // TC026: Verify fonts consistency
    @Test
    public void TC026_verifyFontConsistency() {
    	// Locate elements
    	WebElement header = driver.findElement(By.cssSelector("div.logo"));
    	WebElement body = driver.findElement(By.tagName("body"));

    	// Get font-family
    	String headerFont = header.getCssValue("font-family").split(",")[0].trim();
    	String bodyFont = body.getCssValue("font-family").split(",")[0].trim();

    	// Validate consistency
    	Assert.assertEquals(headerFont, bodyFont, "Header and body main fonts do not match");
    	System.out.println("Header font: " + headerFont + ", Body font: " + bodyFont);
    }
}