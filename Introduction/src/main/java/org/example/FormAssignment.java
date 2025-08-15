package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class FormAssignment {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/angularpractice/");
        driver.manage().window().maximize();
        driver.findElement(By.name("name")).sendKeys("gayathri");
        driver.findElement(By.name("email")).sendKeys("gayathri@gmail.com");
        driver.findElement(By.id("exampleInputPassword1")).sendKeys("12345");
        driver.findElement(By.id("exampleCheck1")).click();
        WebElement drop=driver.findElement(By.id("exampleFormControlSelect1"));
        Select dropEle=new Select(drop);
        dropEle.selectByVisibleText("Female");
        driver.findElement(By.id("inlineRadio2")).click();
        driver.findElement(By.cssSelector("input[type='date']")).sendKeys("15/11/2000");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        String sucess=driver.findElement(By.cssSelector("div[class*='alert-success']")).getText();
        System.out.println(sucess);
        Assert.assertEquals(sucess,"×\n" +
                "Success! The Form has been submitted successfully!.");

    }
}
