package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class CheckBox {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Assert.assertFalse(driver.findElement(By.cssSelector("input[name*='chk_SeniorCitizenDiscount']")).isSelected());
        driver.findElement(By.cssSelector("input[name*='chk_SeniorCitizenDiscount']")).click();
//        System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
        Assert.assertEquals(driver.findElements(By.xpath("//input[@type='checkbox']")).size(),6);
        Assert.assertTrue(driver.findElement(By.cssSelector("input[name*='chk_SeniorCitizenDiscount']")).isSelected());
        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
        if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1")){
            System.out.println("its enabled");
            Assert.assertTrue(true);
        }
        else {
            Assert.assertTrue(false);
        }
    }
}
