package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
//        FirefoxDriver driver=new FirefoxDriver();
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//        driver.findElement(By.id("inputUsername")).sendKeys("gayathri");
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("gayathri");
        driver.findElement(By.name("inputPassword")).sendKeys("admin123");
        driver.findElement(By.className("signInBtn")).click();
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());

//        System.out.println(driver.findElement(By.className("error")).getText());
        driver.findElement(By.linkText("Forgot your password?")).click();
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("gayathri");
        driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("dhfvd@.com");
        driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
        driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("john@gmail.com");
        driver.findElement((By.xpath("//form/input[3]"))).sendKeys("3534556544");
        driver.findElement((By.cssSelector(".reset-pwd-btn"))).click();
        System.out.println(driver.findElement(By.cssSelector("form p")).getText());
        driver.findElement(By.cssSelector("div button[class='go-to-login-btn']")).click();
//        driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();

        driver.findElement(By.cssSelector("#inputUsername")).sendKeys("gayathri");
        driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
        try{
            Thread.sleep(2000);
        }
        catch (Exception e){
            System.out.println("exeception caught");
        }
        driver.findElement(By.id("chkboxOne")).click();
        driver.findElement(By.id("chkboxTwo")).click();
        driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
        }
    }
