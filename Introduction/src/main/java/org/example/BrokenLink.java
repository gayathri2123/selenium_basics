package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

public class BrokenLink {
    public static void main(String[] args) throws MalformedURLException,IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        SoftAssert soft=new SoftAssert();
        WebElement Url=driver.findElement(By.cssSelector("a[href*='brokenlink']"));
        String link1=Url.getDomAttribute("href");
        List<WebElement> links=driver.findElements(By.cssSelector("li[class='gf-li'] a"));
        for (WebElement link : links) {
            String lin = link.getDomAttribute("href");

            if (lin == null || lin.isEmpty() || lin.equals("#")) {
                System.out.println("Skipping invalid href: " + lin);
                continue;
            }

//            System.out.println("Checking link: " + lin);

            HttpURLConnection conn = (HttpURLConnection) new URL(lin).openConnection();//for HTTP-specific operations (like .setRequestMethod("GET"), .getResponseCode()), we need the HttpURLConnection class.
            conn.setRequestMethod("HEAD");
            conn.connect();
            int code = conn.getResponseCode();

            System.out.println(code);

            soft.assertTrue(code >= 400, "Broken link: " + lin + " | Text: " + link.getText());

        }
        soft.assertAll();//Add soft.assertAll(); after the loop — without it, TestNG won’t report any soft assertion failures.



//        for(WebElement link:links){
//           String lin= link.getDomAttribute("href");
//            HttpURLConnection conn=(HttpURLConnection) new URL(lin).openConnection();
//            conn.setRequestMethod("HEAD");
//            conn.connect();
//            int code=conn.getResponseCode();
//            System.out.println(code);
//            Assert.assertFalse(code>400,"the broken link is identified with code"+code+"link named"+link.getText());
//        }
        //Typecast needed to use HTTP-specific methods.
        //"HEAD" is lighter than "GET" — ideal for checking status without downloading content



    }
}
