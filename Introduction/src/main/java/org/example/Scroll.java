package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;

public class Scroll {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
        List<WebElement>values= driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
//        List<WebElement>values=driver.findElements(By.xpath("//div[@class='tableFixHead']//tr/td[4]"));
        int sum=0;
        for(int i=0;i<values.size();i++){
            sum+=Integer.parseInt(values.get(i).getText());
        }
        String total=driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim();
        System.out.println(sum);
        System.out.println(total);
        Assert.assertEquals(Integer.parseInt(total),sum);
//       List<WebElement>tabValues= driver.findElements(By.cssSelector(".table-display td:nth-child(3)"));
       List<WebElement>tabValues=driver.findElements(By.xpath("//table[@class='table-display']//tr/td[3]"));
        int sum1=0;
        for(int i=0;i<tabValues.size();i++){
            sum1+=Integer.parseInt(tabValues.get(i).getText());
        }
        System.out.println(sum1);
    }
}
