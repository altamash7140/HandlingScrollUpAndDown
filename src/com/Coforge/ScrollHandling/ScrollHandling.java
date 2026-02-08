package com.Coforge.ScrollHandling;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test; // Import for @Test annotation

public class ScrollHandling {
    WebDriver driver;
    String url = "https://www.easemytrip.com/";
    
    @Test
    public void testScrollHandling() throws Exception {


        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        
        // Scroll down
        ((JavascriptExecutor) driver).executeScript("scroll(0, 3500)");
        Thread.sleep(5000); // Replace with WebDriverWait in real projects
        
        // Scroll up
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-3500)", "");
        Thread.sleep(5000);
        
        // Clean up
        driver.quit();
    }
}
