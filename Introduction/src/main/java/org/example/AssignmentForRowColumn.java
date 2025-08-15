package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentForRowColumn {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        //table[@class='table-display']//tbody/tr/th
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,600)");
        System.out.println("columns: "+driver.findElements(By.xpath("//table[@class='table-display']//tbody/tr/th")).size());
        System.out.println("rows:"+driver.findElements(By.cssSelector(".table-display tbody>tr")).size());
        System.out.println(driver.findElement(By.cssSelector(".table-display tbody>tr:nth-child(3)")).getText());

    }
}
