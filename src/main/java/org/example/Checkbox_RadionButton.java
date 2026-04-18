package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;

public class Checkbox_RadionButton {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/radio.html");

        //Tifm danh sahc
        List<WebElement> checkboxes = new ArrayList<>();

        checkboxes.add(driver.findElement(By.id("vfb-6-0")));
        checkboxes.add(driver.findElement(By.id("vfb-6-1")));
        for (WebElement check : checkboxes) {
            check.click();
            System.out.println("Check value select" + check.getAttribute("value"));
            System.out.println("Is select? "+ check.isSelected());
        }

    }
}
