Feature: SalesForce Login Test Case
Scenario: Login with valid username and password

Given User Launch the application
Given User is on "LoginPage"
When User enter into textbox "userName""userName"  
When User enter into textbox "password""password"
Then User click on Button "login"