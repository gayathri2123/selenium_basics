package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class WindowHandle{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        driver.findElement(By.cssSelector("body>a")).click();
        Set<String> windows = driver.getWindowHandles();
        Iterator<String> it = windows.iterator();
        String parentId = it.next();
        String childId = it.next();
        driver.switchTo().window(childId);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //Please email us at mentor@rahulshettyacademy.com with below template to receive response
        String email = driver.findElement(By.cssSelector("p.red")).getText().split("at")[1].split("with")[0].trim();
        System.out.println(driver.findElement(By.cssSelector("p.red")).getText());
        System.out.println(email);
//        String[] splitEmail = email.split("at");
//        String[] splittEmail=splitEmail[1].split("with");
//        String formatted=splittEmail[0].trim();
//        System.out.println(formatted);
        driver.switchTo().window(parentId);
        driver.findElement(By.id("username")).sendKeys(email);

    }

}
