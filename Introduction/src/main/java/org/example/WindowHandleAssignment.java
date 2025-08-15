package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class WindowHandleAssignment {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//li/a[text()='Multiple Windows']")).click();
//        driver.get("https://the-internet.herokuapp.com/windows");

//       String currentId= it.next();

        driver.findElement(By.cssSelector("h3+a")).click();
        Set<String>windows= driver.getWindowHandles();
        Iterator<String>it=windows.iterator();
        String parentId=it.next();
       String childId=it.next();


       driver.switchTo().window(childId);
        System.out.println(driver.findElement(By.tagName("h3")).getText());
        driver.switchTo().window(parentId);
        System.out.println(driver.findElement(By.cssSelector("div>h3")).getText());
    }
}
