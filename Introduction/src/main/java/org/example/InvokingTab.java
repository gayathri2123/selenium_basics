package org.example;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

public class InvokingTab {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/angularpractice/");
        driver.switchTo().newWindow(WindowType.TAB);
        Set<String>tab=driver.getWindowHandles();
        Iterator<String>it=tab.iterator();
        String parent=it.next();
        String child=it.next();
        driver.switchTo().window(child);
        driver.get("https://rahulshettyacademy.com/");
        String courseName=driver.findElements(By.cssSelector("[href*='https://courses.rahulshettyacademy.com/p'")).get(1).getText();
        driver.switchTo().window(parent);
        WebElement name=driver.findElement(By.cssSelector("[name='name']"));
        name.sendKeys(courseName);
        File file=name.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file,new File("logo.png"));
        System.out.println(name.getRect().getDimension().getHeight());
        System.out.println(name.getRect().getDimension().getWidth());

    }
}
