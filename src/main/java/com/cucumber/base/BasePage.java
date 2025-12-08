package com.cucumber.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.cucumber.utilities.PropertiesFile;

public class BasePage {
	WebDriver driver;
	PropertiesFile prop = new PropertiesFile();
	HashMap<String,By> objectRepo = new HashMap<String,By>();
	
	public BasePage(WebDriver driver) {
		
		this.driver=driver;
	}
	
	public void waitforWebElement(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver,20);
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void addObject(String elementName,By by) {
		objectRepo.put(elementName, by);
	}
	
	public WebElement getElement(String elementName) {
		By by=objectRepo.get(elementName);
		WebDriverWait wait = new WebDriverWait(driver,20);
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		WebElement element=driver.findElement(by);
		return element;
	}
	
	public void enterintoTextBox(String elementName,String inputData) {
		String inputValue= prop.getProperty(inputData);
		WebElement element = getElement(elementName);
		element.click();
		element.clear();
		element.sendKeys(inputValue);
	}
	
	public void clickonButton(String elementName) {
		WebElement element = getElement(elementName);
		waitforWebElement(element);
		element.click();
	}

	public void verifyMessage(String elementName, String expectedValue) {
		String expectedMsg= prop.getProperty(expectedValue);
		WebElement element = getElement(elementName);
		String actualMsg= element.getText();
		Assert.assertEquals(actualMsg,expectedMsg);
		
	}

	public void verifyHomePage(String elementName) {
				
		WebElement homeTab = getElement(elementName);
		waitforWebElement(homeTab);
		boolean resultHome = homeTab.isDisplayed();
		Assert.assertTrue(resultHome);
	}
	
//	public void verifyTextboxValue(String elementName, String expectedValue) {
//		String expectedResult= prop.getProperty(expectedValue);
//		WebElement element = getElement(elementName);
//		waitforWebElement(element);
//		String actualResult= element.getAttribute("value");
//		Assert.assertEquals(expectedResult,actualResult);
//	}
//	
	public void verifyCheckbox(String elementName) {
		
		WebElement element = getElement(elementName);
		waitforWebElement(element);
		boolean result = element.isSelected();
		Assert.assertTrue(result);
	}
	
	public void verifyDropdownOptions(String elementName,String dropdownOptions) {
		WebElement element = getElement(elementName);
		waitforWebElement(element);
		Select dropDown=new Select(element);
		 // Get actual options from drop down
       List<String> actualOptions = new ArrayList<>();
       for (WebElement option : dropDown.getOptions()) {
           actualOptions.add(option.getText().trim());
       }
       
       String options = prop.getProperty(dropdownOptions);
       List<String> expectedOptions= Arrays.asList(options.split(","));
    // Assert that options match exactly
       Assert.assertEquals(actualOptions, expectedOptions, "Dropdown options do not match expected list.");
       
	}

	public void selectDDOptionByText(String elementName, String selectOption) {
		String options = prop.getProperty(selectOption);
		WebElement element = getElement(elementName);
		waitforWebElement(element);
		Select dropDown=new Select(element);
		dropDown.selectByVisibleText(options);
		
	}

	public void validateDropDown(String elementName, String expectedResult) {
		
		String expectedOption = prop.getProperty(expectedResult);
		WebElement element = getElement(elementName);
		waitforWebElement(element);
		Select dropDown=new Select(element);
		String actualOption = dropDown.getFirstSelectedOption().getText();
		// Assert that option match exactly
        Assert.assertEquals(actualOption, expectedOption, "Actual option do not match expected Option.");
	}

	public void selectLookUpOption(String elementName, String optionName) {
		
				String parentWindow = driver.getWindowHandle();
				WebElement element = getElement(elementName);
				waitforWebElement(element);
				element.click();
				
				Set<String> allWindows = driver.getWindowHandles();

			    // Iterate through the handles
			        	for (String windowHandle : allWindows) {
			            if (!windowHandle.equals(parentWindow)) {
			                // Switch to the child window
			                driver.switchTo().window(windowHandle);
			                
			                try {
			        			Thread.sleep(5000);
			        		} catch (InterruptedException e) {
			        			// TODO Auto-generated catch block
			        			e.printStackTrace();
			        		}
			                
			                driver.switchTo().frame("resultsFrame");
			                
			                WebElement option = getElement(optionName);
							waitforWebElement(option);
							option.click();
			                
			            	}
					
			        	}
		        // Switch back to the parent window
		        driver.switchTo().window(parentWindow);
		
	}

}
