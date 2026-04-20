package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class BTVN {
    public static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");

        // Step 1: Login
        WebElement userName = driver.findElement(By.id("user-name"));
        userName.sendKeys("standard_user");
        WebElement passWord = driver.findElement(By.id("password"));
        passWord.sendKeys("secret_sauce");
        WebElement btnLogin = driver.findElement(By.id("login-button"));
        btnLogin.click();

        String url = driver.getCurrentUrl();
        String url1 ="https://www.saucedemo.com/inventory.html";
        if (url.equals(url1)){
            System.out.println("Đăng nhập thành công");
        }else {
            System.out.println("Vui lòng kiểm tra lại");
        }

        //Step 2: Chọn tìm kiếm droplisy Price (low to high)
        WebElement sapXep = driver.findElement(By.className("product_sort_container"));
        Select giaTri = new Select(sapXep);
        giaTri.selectByValue("lohi");

        if (driver.getPageSource().contains("Price (low to high)"))
        {
            System.out.println("Sắp xếp thành coong");
        }else {
            System.out.println("Sắp xếp không thành công");
        }
        Thread.sleep(2000);
        //Step 3: Add to cart 2 sản phẩm bất kì
        WebElement sanPham1 = driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light']"));
        sanPham1.click();

        WebElement sanPham2 = driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']"));
        sanPham2.click();
        Thread.sleep(3000);

        WebElement badge = driver.findElement(By.className("shopping_cart_badge"));
        String text = badge.getText();

        if (text.equals("2")) {
            System.out.println("có 2 sản phẩm");
        } else {
            System.out.println("Có lỗi xảy ra: " + text);
        }

        Thread.sleep(1000);

        //Step 4: Click vào giỏ hàng

        WebElement gioHang = driver.findElement(By.xpath("//a[@class='shopping_cart_link']"));
        gioHang.click();

        WebElement yourCart = driver.findElement(By.xpath("//span[text()='Your Cart']"));
        if (yourCart.getText().equals("Your Cart")){
            System.out.println("Vào màn Your Cart thành công");
        }else {
            System.out.println("Có lỗi xảy ra");
        }

        Thread.sleep(1000);

        // System.out.println 1: Thông tin Your Cart hiển thị đúng 2 sản phẩm với tên và giá tiền đúng
        WebElement tensp1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']"));
        System.out.println("Tên sản phẩm 1: "+ tensp1.getText());
        WebElement giaTien1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']/ancestor::div[@class='cart_item']/descendant::div[@class='inventory_item_price']"));
        System.out.println("Giá tiền sp 1: "+giaTien1.getText());

        WebElement tensp2 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']"));
        System.out.println("Tên sản phẩm 2: "+ tensp2.getText());
        WebElement giaTien2 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']/ancestor::div[@class='cart_item']/descendant::div[@class='inventory_item_price']"));
        System.out.println("Giá tiền sp 2: "+giaTien2.getText());

        // System.out.println 2: Màn hình có hiển thị 2 button Remove
        List<WebElement> button = driver.findElements(By.xpath("//button[text()='Remove']"));
        int soLuong = button.size();
        System.out.println("Sô lượng Remove: " + soLuong);

        //Step 5: Click continute và nhập các thông tin Firts name, Last name, Zip code
        WebElement checkOut = driver.findElement(By.id("checkout"));
        checkOut.click();

        WebElement txtCheckOut = driver.findElement(By.xpath("//span[text()='Checkout: Your Information']"));
        if (txtCheckOut.getText().equals("Checkout: Your Information")){
            System.out.println("Vào màn Checkout: Your Information thành công");
        }else {
            System.out.println("Có lỗi xảy ra");
        }

        WebElement firstName = driver.findElement(By.id("first-name"));
        firstName.sendKeys("Hoa");

        WebElement lastName = driver.findElement(By.id("last-name"));
        lastName.sendKeys("Nguyen");

        WebElement postalCode = driver.findElement(By.id("postal-code"));
        postalCode.sendKeys("12312ABC");

        Thread.sleep(1000);
        //Step 6: Click continute
        WebElement btnContinue = driver.findElement(By.id("continue"));
        btnContinue.click();

        WebElement txtOverview = driver.findElement(By.xpath("//span[text()='Checkout: Overview']"));
        if(txtOverview.getText().equals("Checkout: Overview")){
            System.out.println("Vào màn Checkout: Overview thành công");
        }else {
            System.out.println("Có lỗi xảy ra");
        }

        //System.out.println 1 : Thông tin Description hiển thị đúng 2 sản phẩm với số lượng, tên và giá tiền đúng
        WebElement ovTenSp1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']"));
        System.out.println("Tên sản phẩm 1: "+ ovTenSp1.getText());
        WebElement ovgiaTien1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']/ancestor::div[@class='cart_item']/descendant::div[@class='inventory_item_price']"));
        System.out.println("Giá tiền sp 1: "+ovgiaTien1.getText());
        WebElement ovSoLuong1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']/ancestor::div[@class='cart_item']/descendant::div[@class='cart_quantity']"));
        System.out.println("Số lượng sp 1: "+ ovSoLuong1.getText());

        WebElement ovTenSp2 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']"));
        System.out.println("Tên sản phẩm 2: "+ ovTenSp2.getText());
        WebElement ovGiaTien2 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']/ancestor::div[@class='cart_item']/descendant::div[@class='inventory_item_price']"));
        System.out.println("Giá tiền sp 2: "+ovGiaTien2.getText());
        WebElement ovSoLuong2 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']/ancestor::div[@class='cart_item']/descendant::div[@class='cart_quantity']"));
        System.out.println("Số lượng sp 2: "+ ovSoLuong2.getText());

        //System.out.println 2: Shipping Information hiển thị đúng "Free Pony Express Delivery!"

        WebElement free = driver.findElement(By.xpath("//div[text()='Free Pony Express Delivery!']"));
        if (free.getText().equals("Free Pony Express Delivery!")){
            System.out.println("Shipping Information: Free Pony Express Delivery!");
        }else {
            System.out.println("Thông tin sai");
        }

        //System.out.println 3: Price Total hiển thị đúng tổng tiền 2 sản phẩm
        WebElement gia1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bike Light']/ancestor::div[@class='cart_item_label']/descendant::div[@class='inventory_item_price']"));
        WebElement gia2 = driver.findElement(By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']/ancestor::div[@class='cart_item_label']/descendant::div[@class='inventory_item_price']"));
        //Xoá ký tự
        String price1 = gia1.getText().replace("$", "");
        String price2 = gia2.getText().replace("$", "");
        // Đổi từ String -> Double
        double p1 = Double.parseDouble(price1);
        double p2 = Double.parseDouble(price2);
        // Tình tổng sản phẩm
        double tong = p1 + p2;

        WebElement chuan = driver.findElement(By.xpath("//div[@class='summary_subtotal_label']"));
        String chuan1 = chuan.getText().replace("Item total: $","");
        double giaChuan = Double.parseDouble(chuan1);
        if (tong==giaChuan){
            System.out.println("Item total: $" + tong);
        }else {
            System.out.println("Tính sai tiền");
        }

        //System.out.println 4: Total hiển thị đúng tổng tiền của Item total + Tax
        WebElement tax = driver.findElement(By.xpath("//div[@class='summary_tax_label']"));
        String tax1 = tax.getText().replace("Tax: $","").trim();
        double tax2 = Double.parseDouble(tax1);

        // tính đúng
        double taxTotal = tong + tax2;
        //cắt số sau 2 dấu chấm
        String taxTotalStr = String.format("%.2f", taxTotal);

        double taxTotalDou = Double.parseDouble(taxTotalStr);

        WebElement total = driver.findElement(By.xpath("//div[@class='summary_total_label']"));
        String total1 = total.getText().replace("Total: $","").trim();
        double total2 = Double.parseDouble(total1);
        if(taxTotalDou==total2){
            System.out.println("Total: $" + taxTotalDou);
        }else {
            System.out.println("Tính sai tiền");
        }

        // System.out.println 5: Button Finish hiển thị

        WebElement btnFin = driver.findElement(By.id("finish"));
        System.out.println("Hiển thị button "+ btnFin.getText());

        btnFin.click();

        // System.out.println 1 : hiển thị "Checkout: Complete!"
         WebElement complete = driver.findElement(By.xpath("//span[text()='Checkout: Complete!']"));
         if (complete.getText().equals("Checkout: Complete!")){
             System.out.println("Hiển thị "+complete.getText());
         }else {
             System.out.println("Không hiêển thị đúng");
         }

         //System.out.println 2 : hiển thị "Thank you for your order!"
        WebElement thankYou = driver.findElement(By.xpath("//h2[text()='Thank you for your order!']"));
        System.out.println("Hiển thị: "+ thankYou.getText());

        // System.out.println 3 : hiển thị "Your order has been dispatched, and will arrive just as fast as the pony can get there!"
        WebElement yourOrder = driver.findElement(By.xpath("//div[@class='complete-text']"));
        System.out.println("Hiển thị: "+ yourOrder.getText());

        //System.out.println 3 : hiển thị button Back Home
        WebElement backHome = driver.findElement(By.xpath("//button[@id='back-to-products']"));
        System.out.println("Hiển thị: "+ backHome.getText());

        Thread.sleep(2000);
        driver.quit();
    }
}
