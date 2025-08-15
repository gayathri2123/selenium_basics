package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class GreenKart {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        String[] vegetables = {"Brocolli", "Tomato", "Mushroom", "Onion"};
        addToCart(driver,vegetables);

    }
    public static void addToCart(WebDriver driver,String[] vegetables){
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        List <WebElement> productName=driver.findElements(By.cssSelector("h4.product-name"));//Brocolli - 1 Kg
        List<WebElement>addToCartBtn=driver.findElements(By.xpath("//div[@class='product-action']/button"));//in xpath
        List<WebElement>addToCart=driver.findElements(By.cssSelector("div.product-action > button"));//in css sector
        int count=0;
        for(int i=0;i<productName.size();i++){
          List  vegetablesList= Arrays.asList(vegetables);
          String []productNam=productName.get(i).getText().split("-");
          String formattedName=productNam[0].trim();//Brocolli
          if(vegetablesList.contains(formattedName)){
            addToCart.get(i).click();
            count++;
            if(count==vegetablesList.size()){
                break;
            }

          }
        }
        driver.findElement(By.cssSelector("img[alt='Cart']")).click();
        driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoCode")));
        driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");
        driver.findElement(By.className("promoBtn")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
        System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());

    }
}
