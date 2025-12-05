package com.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.base.BasePage;

public class LeadPage extends BasePage{

	public LeadPage(WebDriver driver) {
		super(driver);
		
		addObject("leadPage",By.xpath("//h1[contains(text(),'Leads')]"));
		addObject("leadViewDropDown",By.id("fcf"));
		addObject("goButton",By.name("go"));
		addObject("leadDropDown",By.id("00BgL00000KOMwm_listSelect"));
		addObject("newButton",By.name("new"));
		addObject("lastName",By.id("name_lastlea2"));
		addObject("companyName",By.id("lea3"));
		addObject("saveButton",By.name("save"));
		addObject("leadName",By.xpath("//h2[@class='pageDescription']"));
	}

}
