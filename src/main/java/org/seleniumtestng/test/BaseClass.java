package org.seleniumtestng.test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

@SuppressWarnings("unused")
public class BaseClass {

    public static WebDriver driver;

    // ================= Browser ===================
    public static void browserLaunch() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    public static void url(String site) {
        driver.get(site);
    }

    public static void closeBrowser() {
        driver.quit();
    }

    // ================= Actions ===================
    public static void actionClick(WebElement w) {
        Actions a = new Actions(driver);
        a.click(w).perform();
    }

    public static void moveMouse(WebElement w) {
        Actions a = new Actions(driver);
        a.moveToElement(w).perform();
    }

    public static void dragAndDrop(WebElement source, WebElement target) {
        Actions a = new Actions(driver);
        a.dragAndDrop(source, target).perform();
    }

    public static void doubleClick(WebElement w) {
        Actions a = new Actions(driver);
        a.doubleClick(w).perform();
    }

    // ================= Element ===================
    public static void click(WebElement w) {
        w.click();
    }

    public static void sendKeys(WebElement w, String value) {
        w.sendKeys(value);
    }

    public static void clear(WebElement w) {
        w.clear();
    }

    // ================= Dropdown ===================
    public static void selectByVisibleText(WebElement w, String text) {
        Select s = new Select(w);
        s.selectByVisibleText(text);
    }

    public static void selectByValue(WebElement w, String value) {
        Select s = new Select(w);
        s.selectByValue(value);
    }

    public static void selectByIndex(WebElement w, int index) {
        Select s = new Select(w);
        s.selectByIndex(index);
    }

    // ================= Alert ===================
    public static void acceptAlert() {
        Alert a = driver.switchTo().alert();
        a.accept();
    }

    public static void dismissAlert() {
        Alert a = driver.switchTo().alert();
        a.dismiss();
    }

    public static String getAlertText() {
        Alert a = driver.switchTo().alert();
        return a.getText();
    }

    public static void sendAlertText(String value) {
        Alert a = driver.switchTo().alert();
        a.sendKeys(value);
    }

    // ================= Frames ===================
    public static void switchToFrameByIndex(int index) {
        driver.switchTo().frame(index);
    }

    public static void switchToFrameByName(String name) {
        driver.switchTo().frame(name);
    }

    public static void switchToFrameByWebElement(WebElement w) {
        driver.switchTo().frame(w);
    }

    public static void switchToDefaultFrame() {
        driver.switchTo().defaultContent();
    }

    // ================= Windows ===================
    public static void goToWindow(int window) {
        Set<String> windows = driver.getWindowHandles();
        List<String> list = new ArrayList<>(windows);
        driver.switchTo().window(list.get(window));
    }

    // ================= Screenshot ===================
    public static void takeScreenshot(String name) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "/screenshots/" + name + ".png");
        FileUtils.copyFile(src, dest);
    }

    // ================= Waits ===================
    public static void implicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public static WebElement explicitWaitVisible(WebElement w, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.visibilityOf(w));
    }

    public static WebElement explicitWaitClickable(WebElement w, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.elementToBeClickable(w));
    }

    // ================= JavaScript ===================
    public static void jsClick(WebElement w) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", w);
    }

    public static void jsScrollIntoView(WebElement w) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", w);
    }
    
    
    public static void applySortBy(String optionId) {
        // Open dropdown
        WebElement dropdown = driver.findElement(By.id("sort_by_trigger"));
        jsScrollIntoView(dropdown);
        jsClick(dropdown);

        // Click desired option
        WebElement option = driver.findElement(By.id(optionId));
        jsScrollIntoView(option);
        jsClick(option);

        // Wait for results
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".search_result_row")));
    }

}