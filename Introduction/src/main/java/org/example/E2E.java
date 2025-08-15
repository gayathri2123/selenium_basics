package org.example;

import org.checkerframework.checker.units.qual.C;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class E2E {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.findElement(By.id("autosuggest")).sendKeys("ind");
        List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase("India")) {
                option.click();
                break;
            }
        }
        driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
        By blr = By.cssSelector("a[value='BLR']");
        wait.until(ExpectedConditions.elementToBeClickable(blr)).click();
        driver.findElement(By.cssSelector("div[id='glsctl00_mainContent_ddl_destinationStation1_CTNR']  a[value='MAA']")).click();
        driver.findElement(By.id("ctl00_mainContent_view_date1")).click();
        driver.findElement(By.cssSelector(".ui-state-active")).click();
        WebElement dropDown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        Select dropDownEle = new Select(dropDown);//only if we have select tag in html we can use select class
        dropDownEle.selectByIndex(3);
        System.out.println(dropDownEle.getFirstSelectedOption().getText());
        dropDownEle.selectByVisibleText("AED");
        System.out.println(dropDownEle.getFirstSelectedOption().getText());
        dropDownEle.selectByValue("INR");
        System.out.println(dropDownEle.getFirstSelectedOption().getText());
        driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
    }
}
