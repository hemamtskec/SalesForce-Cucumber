package com.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.base.BasePage;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		addObject("homeTab",By.id("home_Tab"));
		addObject("userMenu",By.id("userNavButton"));
		addObject("logoutOption",By.xpath("//a[text()='Logout']"));
		addObject("allTabSign",By.xpath("//img[@title='All Tabs']"));
		addObject("leadLink",By.xpath("//img[@title='Leads']"));
		addObject("opportunitiesLink",By.xpath("//img[@title='Opportunities']"));
		addObject("contactLink",By.xpath("//img[@title='Contacts']"));
	}
	
	

}
