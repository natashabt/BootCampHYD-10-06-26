//Write a program using selenium web driver count number of items from list box in test automation practice application and print items listed in dropdown box

package com.ListBoxTestDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ListBoxTestDemo {
	
	WebDriver driver;
	String url = "https://testautomationpractice.blogspot.com/";
	
	@BeforeTest
	public void SetUp() {
		driver = new ChromeDriver();
		driver.navigate().to(url);
		driver.manage().window().maximize();
	}
	
	@Test
	public void DropDownList() throws InterruptedException {
		WebElement CountryDropdown = driver.findElement(By.id("country"));
		Select country_list = new Select(CountryDropdown);
		
		country_list.selectByIndex(3);
		Thread.sleep(10000);
		
		country_list.selectByVisibleText("India");
		Thread.sleep(10000);
		
		WebElement option = country_list.getFirstSelectedOption();
		String countryIndex = option.getText();
		System.out.println(countryIndex);
		
		List<WebElement> c_list = country_list.getOptions();
		int total_month = c_list.size();
		System.out.println("Total month count in list: " + total_month);
		
		for(WebElement ele : c_list) {
			String coun_name = ele.getText();
			System.out.println("Country Names in list: " + coun_name);
		}
		
	}

}
