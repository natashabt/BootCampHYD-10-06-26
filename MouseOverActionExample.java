package com.ActionCommanmdsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseOverActionExample {

	int linkCount;


	@Test
	public void mouseover() throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.nopcommerce.com/en");

		WebElement ele = driver.findElement(By.xpath("//*[@id=\"en-page\"]/body/div[7]/header/nav/div[3]/div/ul[1]/li[3]/span"));
		Actions a = new Actions(driver);
		a.moveToElement(ele).build().perform();

		List<WebElement> list = driver.findElements(By.tagName("a"));
		System.out.println("Links: " + list.size());

		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getText());
		}
		

		List<WebElement> img = driver.findElements(By.tagName("img"));
		System.out.println("Images: " + img.size());

		for (int i = 0; i < img.size(); i++) {
			System.out.println(img.get(i).getAttribute("src"));
		}


		Thread.sleep(5000);
		
		WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"training-page\"]/body/header/nav/div[3]/div/ul[1]/li[3]/ul/li[1]/a/span"));
		ele1.click();
		
		
		System.out.println(driver.getCurrentUrl());
		driver.quit();
	}

	}

