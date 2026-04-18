package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JavaSrcip
{
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://saucelabs.com/request-demo");

        WebElement inter = driver.findElement(By.id("Solution_Interest__c"));
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].value='Visual Testing';", inter);
        Thread.sleep(1000);
    }



}
