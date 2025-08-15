package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class CalendarUi {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        String year="2027";
        String month="6";
        String monthName= Month.of(Integer.parseInt(month)).getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        String date="15";
        String []Expected={month,date,year};
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
        driver.findElement(By.name("year")).click();
        WebElement yearBtn=driver.findElement(By.cssSelector("button span"));
        yearBtn.click();
        yearBtn.click();
        System.out.println(monthName);
        driver.findElement(By.xpath("//button[contains(text(),"+year+")]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//        driver.findElements(By.cssSelector("react-calendar__year-view__months__month")).get(Integer.parseInt(month) - 1).click();
        driver.findElement(By.xpath("//abbr[contains(text(),'"+monthName+"')]")).click();
        //abbr[contains(text(),'June')]
        driver.findElement(By.xpath("//abbr[text()="+date+"]")).click();
       List<WebElement>actualDate=driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
       for(int i=0;i<actualDate.size();i++){
           String actual=actualDate.get(i).getDomAttribute("value");
           System.out.println(actual);
           Assert.assertEquals(actual,Expected[i]);
       }
    }
}
