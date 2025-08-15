package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import java.time.Duration;

public class locators2 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        String user="gayathri";
        String password=getPassword(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//        driver.findElement(By.id("inputUsername")).sendKeys("gayathri");
        driver.findElement(By.cssSelector("div button[class='go-to-login-btn']")).click();
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(user);
        System.out.println(password);
        driver.findElement(By.name("inputPassword")).sendKeys(password);
        driver.findElement(By.className("signInBtn")).click();
        try{
            Thread.sleep(2000);
        }
        catch (Exception e){
            System.out.println("exeception caught");
        }
        WebElement message = driver.findElement(By.xpath("//h1/following-sibling::p"));
        String actualMessage = message.getText();

        Assert.assertEquals(actualMessage, "You are successfully logged in.");
        System.out.println(actualMessage);
        WebElement greeting=driver.findElement(By.cssSelector("div[class='login-container'] h2"));
        String name=greeting.getText();
        Assert.assertEquals(name,"Hello "+user+",");
        driver.findElement(By.xpath("//*[text()='Log Out']")).click();

    }
    public static String getPassword(WebDriver driver){
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.findElement(By.linkText("Forgot your password?")).click();
        try{
            Thread.sleep(2000);
        }
        catch (Exception e){
            System.out.println("exeception caught");
        }
        driver.findElement((By.cssSelector(".reset-pwd-btn"))).click();
        String passwordText=driver.findElement(By.cssSelector(".infoMsg")).getText();
        //Please use temporary password 'rahulshettyacademy' to Login.
        String []password=passwordText.split("'");
        String []pass=password[1].split("'");
        System.out.println(passwordText);
        return pass[0];
    }
}
