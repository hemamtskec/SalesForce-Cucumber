package com.cucumber.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.base.BasePage;

public class ContactPage extends BasePage{

	public ContactPage(WebDriver driver) {
		super(driver);
		
		addObject("recCreated",By.id("hotlist_mode"));
		addObject("contactDD",By.name("fcf"));
		addObject("recContactLink",By.xpath("//span[text()='Harry']"));
		addObject("conName",By.xpath("//h2[@class='pageDescription']"));
		
		addObject("newView",By.xpath("//a[contains(text(),'Create New View')]"));
		addObject("uniqueName",By.id("devname"));
		addObject("saveViewButton",By.name("save"));
		addObject("newViewError",By.xpath("//div[contains(text(),'You must enter a value')]"));
		
		addObject("viewName",By.id("fname"));
		addObject("cancelButton",By.name("cancel"));
		addObject("contactHeader",By.xpath("//h2[@class='pageDescription']"));
		
		
	}

}
