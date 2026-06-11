//WAP in selenium webdriver perform operation using actions also count and print the no. of links present in download page
//do the same for nopcommerce-support &service-training, count links as well as images 

package com.ActionCommanmdsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseOverActionTestDemo {
	int linkCount;
	List<WebElement> list;

	@Test
	public void mouseover() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easycalculation.com/");

		WebElement ele = driver.findElement(By.xpath("/html/body/div[1]/div/nav/div/ul/li[9]/a"));
		Actions a = new Actions(driver);
		a.moveToElement(ele).build().perform();

		list = driver.findElements(By.tagName("a"));
		System.out.println("Links: " + list.size());

		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getText());
		}

		Thread.sleep(5000);
		
		WebElement ele1 = driver.findElement(By.xpath("/html/body/div[1]/div/nav/div/ul/li[9]/ul/li/ul/li[4]/a"));
		ele1.click();
		
		System.out.println(driver.getCurrentUrl());
		driver.quit();
	}

}
