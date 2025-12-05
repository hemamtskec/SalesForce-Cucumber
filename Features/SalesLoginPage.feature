Feature: SalesForce Login Page Test Cases

@Smoke
Scenario: Login without password
Given User Launch the application
Given User is on "LoginPage"
When User enter into textbox "userName""userName"  
Then User click on Button "login"
Then User should see a message "errorId""expectedPwdError"
@Smoke
Scenario: Login with invalid username and password
Given User Launch the application
Given User is on "LoginPage"
When User enter into textbox "userName""invalidUserName"  
When User enter into textbox "password""invalidPassword"
Then User click on Button "login"
Then User should see a message "errorId""expectedInvalidLoginError"
@Smoke
Scenario: Test forgot password option
Given User Launch the application
Given User is on "LoginPage"
When User click on Link "forgotPassword"
When User enter into textbox "userEmail""userName"
Then User click on Button "continueButton"
Then User should see a message "forgotPwdMsg""expectedForgotPwdMsg"
@Smoke
Scenario: Login with valid username and password
Given User Launch the application
Given User is on "LoginPage"
When User enter into textbox "userName""userName"  
When User enter into textbox "password""password"
Then User click on Button "login"
And User click on verify Button "verify"
Then User is on "HomePage"
Then User should see Home Page "homeTab"

Scenario: Test Remember me checkbox 
Given User Launch the application
Given User is on "LoginPage"
When User enter into textbox "userName""userName"  
When User enter into textbox "password""password"
Then User click on checkbox "rememberMe"
Then User click on Button "login"
And User click on verify Button "verify"
Then User is on "HomePage"
Then User click on Dropdown "userMenu"
And User click on Link "logoutOption"
Then User is on "LoginPage"
Then User should verify value in textbox "email""userName"
And User should verify checkbox "rememberMe"





