package com.cucumber.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import com.cucumber.utilities.PropertiesFile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	static WebDriver driver;
	PropertiesFile prop = new PropertiesFile();
	
	public WebDriver launchApplication() {
		if(driver==null) {
//			WebDriverManager.chromedriver().setup();
//			ChromeOptions options = new ChromeOptions();
//			options.addArguments("--incognito");
//			driver=new ChromeDriver(options);
			//Open Chrome Driver
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			driver.get(prop.getProperty("url"));
		}
		//open salesforce website
		//driver.get(prop.getProperty("url"));
		return driver;
		
	}
	
	public void closeApplication() {
		driver.close();
		driver=null;
	}
}
