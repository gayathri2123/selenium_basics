package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;


import java.time.Duration;

public class SpiceJet {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.spicejet.com/");
        /*try{
            Thread.sleep(10000);
        }
        catch(Exception e)
        {
            System.out.println("caught exeception");
        }*/
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); //implicit
        //explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='1 Adult']")));
        System.out.println(driver.findElement(By.xpath("//div[text()='1 Adult']")).getText());
        driver.findElement(By.xpath("//div[text()='1 Adult']")).click();
        for (int i = 1; i < 5; i++) {
            driver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']")).click();
        }

        WebElement scrollEle = driver.findElement(By.xpath("//div[@data-testid='home-page-travellers-done-cta']"));
        Actions actions = new Actions(driver);
        actions.scrollToElement(scrollEle).click().perform();
//        driver.findElement(By.xpath("//div[@data-testid='home-page-travellers-done-cta']")).click();
        System.out.println(driver.findElement(By.xpath("//div[contains(text(),'Adults')]")).getText());
        Assert.assertEquals(driver.findElement(By.xpath("//div[contains(text(),'Adults')]")).getText(), "5 Adults");

    }
}
