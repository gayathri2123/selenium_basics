package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class ExplicitWaitAssignment {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.findElement(By.name("username")).sendKeys("rahulshettyacademy");
        driver.findElement(By.name("password")).sendKeys("learning");
        driver.findElement(By.cssSelector("input[value='user']+span.checkmark")).click();
//        driver.findElement(By.xpath("//input[@value='user']/following-sibling::span")).click();
//        driver.switchTo().alert().accept();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("okayBtn")));
        driver.findElement(By.id("okayBtn")).click();
        WebElement consultant=driver.findElement(By.cssSelector("select.form-control"));
        Select dropDown=new Select(consultant);
        dropDown.selectByValue("consult");
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("signInBtn")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("my-4")));

        String [] productNames={"iphone","Samsung","Nokia","Blackberry"};
        List<WebElement> products=driver.findElements(By.cssSelector("h4.card-title"));
        List<WebElement> addToCartBtn=driver.findElements(By.cssSelector("button.btn"));
        int count=0;
        for(int i=0;i<products.size();i++){
            String []prodNam=products.get(i).getText().split(" ");
            String formatted=prodNam[0];
            List prod= Arrays.asList(productNames);
            if(prod.contains(formatted)){
                addToCartBtn.get(i).click();
                count++;
                if(count==products.size()){
                    break;
                }
            }
        }
//        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a.btn-primary"))).click();
        driver.findElement(By.cssSelector("a.btn-primary")).click();

    }

}
