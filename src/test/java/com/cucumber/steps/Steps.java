package com.cucumber.steps;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.cucumber.base.BasePage;
import com.cucumber.base.BaseTest;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps extends BaseTest{
		
		WebDriver driver;
		BasePage page;
	
	@Given("User Launch the application")
	public void user_launch_the_application() {
	    driver=launchApplication();
	}
	
	@Given("User is on {string}")
	public void user_is_on(String pageName) {
	    
		String packageName="com.cucumber.pages";
		String fullPath=packageName+"."+pageName;
			try {
				page=(BasePage)Class.forName(fullPath).getDeclaredConstructor(WebDriver.class).newInstance(driver);
			} catch (Exception e) {
				
				e.printStackTrace();
			} 
	}
	
	
	@When("User enter into textbox {string}{string}")
	public void user_enter_into_textbox(String elementName, String inputValue) {
	   //enter user name in login page
		page.enterintoTextBox(elementName, inputValue);
	}
	
	@Then("User click on Button {string}")
	public void user_click_on_button(String elementName) {
	    page.clickonButton(elementName);
	}
	
	
	@Then("User should see a message {string}{string}")
	public void user_should_see_a_message(String elementName, String expectedValue) {
		 page.verifyMessage(elementName,expectedValue);
	}
	
	@When("User click on Link {string}")
	public void user_click_on_link(String elementName) {
		page.clickonButton(elementName);
	}
	
	
	@Then("User click on verify Button {string}")
	public void user_click_on_verify_button(String elementName) {
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		page.clickonButton(elementName);
	}
	
	@Then("User should see Home Page {string}")
	public void user_should_see_home_page(String elementName) {
	    page.verifyHomePage(elementName);
	}
	
	@Then("User click on checkbox {string}")
	public void user_click_on_checkbox(String elementName) {
	    
		page.clickonButton(elementName);
	}
	
	@Then("User click on Dropdown {string}")
	public void user_click_on_dropdown(String elementName) {
		page.clickonButton(elementName);
		
	}
	
	@Then("User should verify value in textbox {string}{string}")
	public void user_should_verify_value_in_textbox(String elementName, String expectedValue) {
	    page.verifyMessage(elementName,expectedValue);
	}
	
	@Then("User should verify checkbox {string}")
	public void user_should_verify_checkbox(String elementName) {
	    page.verifyCheckbox(elementName);
	}
	

	@Then("User should see page {string}")
	public void user_should_see_page(String elementName) {
		page.verifyHomePage(elementName);
	}
	
	@Then("User should see all dropdown options {string}{string}")
	public void user_should_see_all_dropdown_options(String elementName,String dropdownOptions) {
	    page.verifyDropdownOptions(elementName, dropdownOptions);
	}
	
	@Then("User click on Dropdown and Select Option {string}{string}")
	public void user_click_on_dropdown_and_select_option(String elementName, String selectOption) {
	    
		page.selectDDOptionByText(elementName,selectOption);
	}
	
	@Then("User validate based on dropdown value {string}{string}")
	public void user_validate_based_on_dropdown_value(String elementName, String expectedResult) {
	    page.validateDropDown(elementName,expectedResult);
	}
	
	@Then("User should see new page {string}{string}")
	public void user_should_see_new_page(String elementName, String expectedText) {
	    page.verifyMessage(elementName, expectedText);
	}
	
	@Then("User click on Lookup Icon {string}{string}")
	public void user_click_on_lookup_icon(String elementName, String optionName) {
	    page.selectLookUpOption(elementName,optionName);
	}

	
	@After
	public void tearDown(Scenario scenario) {
		byte[] screenShot=null;
		screenShot= ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		scenario.attach(screenShot, "image/png", scenario.getName());
		closeApplication();
	}
	
}
