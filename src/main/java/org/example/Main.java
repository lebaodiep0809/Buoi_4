package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static Object millis;

    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://saucelabs.com/request-demo");
        // Tìm locators
        WebElement eleDropdownList = driver.findElement(By.id("Solution_Interest__c"));
        // Sử dụn Select để tương tác với dropdown
        Select drown = new Select(eleDropdownList);
        // Chọn 1 tuỳ chọn bằng chỉ số
      // drown.selectByIndex(2);
        // Chọn 1 tuỳ chọn bằng văn bản hiển thị
        drown.selectByValue("Emulator/Simulator Testing");

       // drown.selectByVisibleText("Emulator/Simulator Testing");
        System.out.println("Inserest selected");


       // Thread.sleep(10);
      //  driver.quit();
    }
}
