package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class TableSortStreams {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
        driver.findElement(By.cssSelector("th .sort-descending")).click();
        List<WebElement>vegies=driver.findElements(By.xpath("//td[1]"));
        List<String> vegetable=vegies.stream().map(s->s.getText()).collect(Collectors.toList());
        List<String>actual=vegetable.stream().sorted().collect(Collectors.toList());
        Assert.assertTrue(vegetable.equals(actual));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        List <String>priceText;
        do {
            List<WebElement>vege=driver.findElements(By.xpath("//td[1]"));
            priceText=vege.stream().filter(s -> s.getText().contains("Rice")).map(s -> getPrice(s)).collect(Collectors.toList());
                    priceText.forEach(System.out::println);
                    if(priceText.size()<1){
                        driver.findElement(By.cssSelector("[aria-label='Next']")).click();
                    }
        }while(priceText.size()<1);

    }
    public static String getPrice(WebElement s)
    {
        String price=s.findElement(By.xpath("following-sibling::td[1]")).getText();
        return price;
    }
}
