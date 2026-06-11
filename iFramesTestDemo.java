package com.iFramesTestDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class iFramesTestDemo {
	
	WebDriver driver;
	String url = ("file:///D:/OneDrive%20-%20Coforge%20Limited/Desktop/index.html");
	
	@BeforeTest
	public void SetUp() {
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
	}
	
	@Test
	public void Setup() throws InterruptedException {
		
		Thread.sleep(10000);
		 int totalnoofframes = driver.findElements(By.tagName("iframe")).size();
		 System.out.println("Number of Frames: " + totalnoofframes);
		 
		 driver.switchTo().frame("easycalculation");
		 driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		 driver.findElement(By.id("log_email")).sendKeys("6209958774");
		 driver.findElement(By.id("log_password")).sendKeys("Getlost@69");
		 Thread.sleep(10000);
		 driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		 Thread.sleep(10000);
		 String title = driver.getTitle();
		 System.out.println(title);
		 
		 driver.navigate().to("file:///D:/OneDrive%20-%20Coforge%20Limited/Desktop/index.html");
		 Thread.sleep(10000);
		 driver.findElement(By.xpath("/html/body/a")).click();
		 driver.navigate().to("https://www.selenium.dev/");
		 driver.findElement(By.xpath("//a[@class='nav-link']//span[contains(text(),'Documentation')]")).click();
		 Thread.sleep(10000);
		 String title1 = driver.getTitle();
		 System.out.println(title1);
		 
		 driver.navigate().to("file:///D:/OneDrive%20-%20Coforge%20Limited/Desktop/index.html");
		 driver.switchTo().frame("My Store");
		 Thread.sleep(10000);
		 driver.navigate().to("https://practicetestautomation.com/practice-test-login/\r\n");
		 driver.findElement(By.id("username")).sendKeys("student");
		 driver.findElement(By.id("password")).sendKeys("Password123");
		 Thread.sleep(10000);
		 driver.findElement(By.xpath("//button[@id='submit']")).click();
		 
		 String title4 = driver.getTitle();
		 System.out.println(title4);
		 
		 
	}
	
	@AfterTest
	public void teardown() {
		//driver.quit();
	}

}
