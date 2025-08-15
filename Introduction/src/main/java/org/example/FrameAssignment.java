package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class FrameAssignment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/nested_frames");
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.switchTo().frame(driver.findElement(By.tagName("frameset")));
//        WebElement frame=driver.findElement(By.name("frameset-middle"));
//        WebElement middle=driver.findElement(By.cssSelector("frameset frame[src='/frame_middle']"));
//
//        Actions a=new Actions(driver);
//        a.moveToElement(middle).build().perform();
//        System.out.println(middle.getText());
//        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com");
        driver.findElement(By.linkText("Nested Frames")).click();


// 1️⃣ parent frame
        driver.switchTo().frame("frame-top");

// 2️⃣ child frame
        driver.switchTo().frame("frame-middle");

// 3️⃣ read the text
        String middleText = driver.findElement(By.id("content")).getText();
        System.out.println(middleText);      // prints: MIDDLE

        driver.quit();

    }
}
