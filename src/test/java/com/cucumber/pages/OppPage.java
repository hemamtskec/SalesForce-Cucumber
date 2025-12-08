package com.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.base.BasePage;

public class OppPage extends BasePage{

	public OppPage(WebDriver driver) {
		super(driver);
		addObject("opportunityDropDown",By.id("fcf"));
		addObject("leadSourceDD",By.id("opp6"));
		addObject("stageDD",By.id("opp11"));//
		addObject("oppName",By.id("opp3"));
		addObject("newOpp",By.name("new"));
		addObject("probability",By.id("opp12"));
		addObject("accNameLookUp",By.id("opp4_lkwgt")); 
		addObject("primarySource",By.id("opp17_lkwgt"));
		addObject("accNameTable",By.xpath("//a[contains(text(),'Selenium T')]"));
		addObject("source",By.xpath("//a[text()='User Conference - Jun 17-19, 2002']"));
		addObject("closeDate",By.xpath("//span[@class='dateFormat']//a"));
		addObject("saveOpp",By.name("save"));
		addObject("newOpportunity",By.xpath("//h2[@class='pageDescription']"));
		addObject("pipeLineLink",By.xpath("//a[contains(text(),'Opportunity Pipeline')]"));
		addObject("oppPipelinePage",By.xpath("//h1[@class='noSecondHeader pageType']"));// 
		addObject("stuckOppLink",By.xpath("//a[contains(text(),'Stuck Opportunities')]"));
		addObject("stuckOppLinkPage",By.xpath("//h1[@class='noSecondHeader pageType']"));
		addObject("intervalDD",By.id("quarter_q"));//
		addObject("includeDD",By.id("open"));
		addObject("runReport",By.xpath("//input[@title='Run Report']"));
		addObject("quaterlyReportPage",By.xpath("//h1[@class='noSecondHeader pageType']"));
	}

}
