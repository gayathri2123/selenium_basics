package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class AssignmentAutoSuggest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.cssSelector("#autocomplete")).sendKeys("ind");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        List<WebElement> options=driver.findElements(By.cssSelector(".ui-menu-item-wrapper"));
//        WebElement opt = null;
//        System.out.println(options.getText());
       for(int i=0;i<options.size();i++){
           System.out.println(options.get(i).getText());
           if(options.get(i).getText().equalsIgnoreCase("India")){
//               opt=options.get(i);
               options.get(i).click();
               break;
           }
       }
        System.out.println(driver.findElement(By.id("autocomplete")).getDomAttribute("value"));
//        Assert.assertEquals(opt.getText(),);
    }
}
