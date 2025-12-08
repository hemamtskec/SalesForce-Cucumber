package com.cucumber.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)

@CucumberOptions(
		features= {"C:\\Workspace\\CucumberFramework\\Features\\SalesContactPage.feature"},
		glue= {"com.cucumber.steps"},
		tags="@Smoke",
		plugin= {"pretty","html:target/cucumber-reports/cucumber.html",
				"json:target/cucumber-reports/cucumber.json"}
		)
public class Runner {

}
