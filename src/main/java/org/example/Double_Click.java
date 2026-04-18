package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class Double_Click {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://demo.guru99.com/test/simple_context_menu.html");

       // Actions actions = new Actions(driver);
      //  WebElement doubclick = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
      //  actions.doubleClick(doubclick).perform();



        // Xu ly canh bao xuat hien sai click
        //String alter = driver.switchTo().alert().getText();
      //  System.out.println("Aler text : "+ alter);
        Thread.sleep(1000);
        WebElement button = driver.findElement(By.xpath("//span[text()='right click me']"));
        Actions action = new Actions(driver);

        action.contextClick(button).perform();
        Thread.sleep(1000);

        WebElement edit = driver.findElement(By.xpath("//span[text()='Edit']"));
        edit.click();
        Thread.sleep(1000);

        String thongBao = driver.switchTo().alert().getText();
        System.out.println("Alter text after righ click: " + thongBao);
        driver.quit();

    }
}
