package com.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.cucumber.base.BasePage;

public class LoginPage extends BasePage{
	
	
	public LoginPage(WebDriver driver) {
		
		super(driver);
		addObject("userName",By.id("username"));
		addObject("password",By.id("password"));
		addObject("login",By.id("Login"));
		addObject("errorId",By.id("error"));
		addObject("forgotPassword",By.id("forgot_password_link"));
		addObject("userEmail",By.id("un"));
		addObject("continueButton",By.id("continue"));
		addObject("forgotPwdMsg",By.id("header"));
		addObject("verify",By.id("save"));
		addObject("rememberMe",By.name("rememberUn"));
		addObject("email",By.id("idcard-identity"));
	}

}
