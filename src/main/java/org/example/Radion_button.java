package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class Radion_button {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/radio.html");
        //Tifm 1 Radio Button
        WebElement checkBox = driver.findElement(By.id("vfb-7-1"));
        //Click vafo radion da chon
        checkBox.click();
        Thread.sleep(100);
        // Layas gias tri Radio
        String value  = checkBox.getAttribute("value");
        boolean isSelect = checkBox.isSelected();
        Thread.sleep(10);
        driver.quit();
    }
}
