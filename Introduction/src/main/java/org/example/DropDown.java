package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        WebElement dropDown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        Select dropDownEle = new Select(dropDown);//only if we have select tag in html we can use select class
        dropDownEle.selectByIndex(3);
        System.out.println(dropDownEle.getFirstSelectedOption().getText());
        dropDownEle.selectByVisibleText("AED");
        System.out.println(dropDownEle.getFirstSelectedOption().getText());
        dropDownEle.selectByValue("INR");
        System.out.println(dropDownEle.getFirstSelectedOption().getText());
    }
}
