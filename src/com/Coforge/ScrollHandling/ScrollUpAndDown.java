/* 1. Write Selenium java program using javascript execiuter use browser chrome ,firefox and edge browser
   2. Take ScreenShot as scroll down and scroll up
   3. Don't forget to use testNG framework
*/

package com.Coforge.ScrollHandling;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import Library.Reusability;

public class ScrollUpAndDown{
	WebDriver driver;
	String url = "https://www.easemytrip.com/";
	
	@Test
	public void easemytripdemo() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		((JavascriptExecutor)driver).executeScript("scroll(0,1200)");
		Reusability.capturedScreenShot(driver, "1. Scroll Down");
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0, -1000)", " ");
		Reusability.capturedScreenShot(driver, "1. Scroll Up");
		
		driver.quit();
		
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		((JavascriptExecutor)driver).executeScript("scroll(0,1200)");
		Reusability.capturedScreenShot(driver, "1. Scroll Down");
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0, -1000)", " ");
		Reusability.capturedScreenShot(driver, "1. Scroll Up");
		
		driver.quit();
		
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get(url);
		((JavascriptExecutor)driver).executeScript("scroll(0,1200)");
		Reusability.capturedScreenShot(driver, "1. Scroll Down");
		((JavascriptExecutor)driver).executeScript("window.scrollBy(0, -1000)", " ");
		Reusability.capturedScreenShot(driver, "1. Scroll Up");
		
		driver.quit();
	}
}