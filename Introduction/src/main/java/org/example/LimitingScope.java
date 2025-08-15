package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

public class LimitingScope {
    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"disable-popup-blocking"});
        WebDriver driver=new ChromeDriver(options);
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println(driver.findElements(By.tagName("a")).size());
        WebElement footerDriver=driver.findElement(By.id("gf-BIG"));
        System.out.println(footerDriver.findElements(By.tagName("a")).size());
        WebElement firstColumn=footerDriver.findElement(By.xpath("(//tbody/tr/td/ul)[1]"));
        System.out.println(firstColumn.findElements(By.tagName("a")).size());
        int len=firstColumn.findElements(By.tagName("a")).size();
        for(int i=1;i<len;i++){
            String openTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
            firstColumn.findElements(By.tagName("a")).get(i).sendKeys(openTab);
        }
        Set<String>windows=driver.getWindowHandles();
        Iterator<String>it=windows.iterator();
//        String parent=it.next();

        while(it.hasNext()){//hasNext verify whether there is next index
            String tab = it.next();//next used to switch
            System.out.println(driver.switchTo().window(tab).getTitle());
        }

    }

}
