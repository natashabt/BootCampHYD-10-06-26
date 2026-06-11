package com.ActionCommanmdsDemo;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollUpandDownTestDemo {
	WebDriver driver;
	String URL = "https://www.amazon.in/";
	String URL1 = "http://www.demoblaze.com/index.html";
	String URL2 = "https://demo.opencart.com/";
	String URL3 = "https://testautomationpractice.blogspot.com/";
	String URL4 = "https://www.nopcommerce.com/en";
			
	@Test
	public void Test() throws Exception {
		driver = new ChromeDriver();
		driver.navigate().to(URL);
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6600);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4200)", " ");
		
		driver.navigate().to(URL1);
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6600);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4200)", " ");
		
		driver.navigate().to(URL2);
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6600);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4200)", " ");
		
		driver.navigate().to(URL3);
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6600);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4200)", " ");
		
		driver.navigate().to(URL4);
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6600);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-4200)", " ");
		
		driver.quit();
		
	}
	}
