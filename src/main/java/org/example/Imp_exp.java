package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Imp {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://saucelabs.com/request-demo");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement firstNameFile = wait.until(ExpectedConditions.elementToBeClickable(By.id("Email1")));

            firstNameFile.sendKeys("a@gmail.com");

            WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.className("mktoButton")));
            submit.click();
        } catch (TimeoutException e) {
            System.out.println("Khoong tim ythau phan tu trong thoi gian cho phep: " + e.getMessage());
        }
        finally {
            driver.quit();
        }

    }
}
