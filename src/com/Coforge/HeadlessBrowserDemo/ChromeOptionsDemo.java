package com.Coforge.HeadlessBrowserDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import library.Reusability;

public class ChromeOptionsDemo {

	public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "./BrowserDrivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
		options.addArguments("headless");
		options.addArguments("window-size = 1366x768");
		ChromeDriver driver = new ChromeDriver();
		driver.get("");
		Reusability.capturedScreenShot(driver, "Step 1. Launch Application ");
		
		System.out.println("Browser Title is:" + driver.getTitle());
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
				
		driver.findElement(By.id("log_email")).sendKeys("985572810");
         Reusability.capturedScreenShot(driver,"2. Enter Username");
		
		driver.findElement(By.id("log_password")).sendKeys("vanshu@123");
        Reusability.capturedScreenShot(driver,"3. Enter Password");
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));	
        
        driver.findElement(By.xpath("//input[@name='log_submit']")).click();
        Reusability.capturedScreenShot(driver,"4. Submit Application");

	}

}
