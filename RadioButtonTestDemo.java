package com.RadioButtonTestDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RadioButtonTestDemo {
	WebDriver driver;
	String url = ("https://www.spicejet.com/");
	
	@BeforeTest
	public void SetUp() {
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
	}
	
	@Test
	public void Setup() {
		
	}
	
	@AfterTest
	public void teardown() {
		//driver.quit();
	}

}
