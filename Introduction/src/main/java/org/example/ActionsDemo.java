package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class ActionsDemo {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.amazon.in/");
        Actions a=new Actions(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("helloworld").doubleClick().build().perform();
        a.moveToElement(driver.findElement(By.xpath("//a[@data-csa-c-slot-id='nav-link-accountList']"))).contextClick().build().perform();
    }
}
