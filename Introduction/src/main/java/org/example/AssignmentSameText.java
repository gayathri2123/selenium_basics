package org.example;

import com.google.j2objc.annotations.Weak;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class AssignmentSameText {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        driver.findElement(By.id("checkBoxOption2")).click();
        String option= driver.findElement(By.cssSelector("label[for='benz']")).getText();
        WebElement opt=driver.findElement(By.id("dropdown-class-example"));
        opt.click();
        Select s=new Select(opt);
        s.selectByVisibleText(option);
        driver.findElement(By.name("enter-name")).sendKeys(option);
        driver.findElement(By.id("alertbtn")).click();
       String alertText= driver.switchTo().alert().getText();
        Assert.assertTrue(alertText.contains(option));
    }
}
