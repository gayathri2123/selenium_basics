package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.beans.Visibility;
import java.time.Duration;

public class DynamicDropDown{
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
        try {
            driver.manage().window().maximize();
            driver.get("https://www.spicejet.com/");

            By fromField = By.xpath("//div[@data-testid='to-testID-origin']");
            wait.until(ExpectedConditions.elementToBeClickable(fromField)).click();
//            By from = By.xpath("//div[text()='BLR']");
            driver.findElement(By.xpath("//div[text()='BLR']")).click();
//            wait.until(ExpectedConditions.elementToBeClickable(from)).click();
            By toField = By.xpath("//div[@data-testid='to-testID-destination']");
            wait.until(ExpectedConditions.elementToBeClickable(toField)).click();
//            By to = By.xpath("//div[text()='MAA']");
            driver.findElement(By.xpath("//div[text()='MAA']")).click();
            driver.findElement(By.cssSelector("div[class='css-76zvg2 r-jwli3a r-ubezar r-16dba41']")).click();

//            wait.until(ExpectedConditions.elementToBeClickable(to)).click();//click by itself scroll to view by defsult
        }
        finally {
            driver.quit();
        }
        }
    }