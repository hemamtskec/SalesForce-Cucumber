Feature: SalesForce Lead Page Test Cases
@Smoke
Scenario: Login and navigate to Lead Page
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "leadLink"
Then User is on "LeadPage"
And User should see page "leadPage"
@Smoke
Scenario: Click on Leads dropdown and verify options
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "leadLink"
And User is on "LeadPage"
Then User click on Dropdown "leadViewDropDown"
And User should see all dropdown options "leadViewDropDown""leadDropdownOptions"

Scenario: Select Today's Leads from view dropdown and click go button
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "leadLink"
And User is on "LeadPage"
Then User click on Dropdown and Select Option "leadViewDropDown""todayLeads"
And User click on Button "goButton"
Then User validate based on dropdown value "leadDropDown""todayLeads"

Scenario: Check New Button on Leads home page
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "leadLink"
Then User is on "LeadPage"
And User click on Button "newButton"
Then User enter into textbox "lastName""leadLastName"
Then User enter into textbox "companyName""leadCompanyName"
And User click on Button "saveButton"
Then User should see new page "leadName""leadLastName"

Scenario: Verify functionality of go button 
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "leadLink"
And User is on "LeadPage"
Then User click on Dropdown and Select Option "leadViewDropDown""todayLeads"
Then User is on "HomePage"
Then User click on Dropdown "userMenu"
And User click on Link "logoutOption"
Then User is on "LoginPage"
When User enter into textbox "userName""userName"  
When User enter into textbox "password""password"
Then User click on Button "login"
Then User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "leadLink"
Then User is on "LeadPage"
And User click on Button "goButton"
Then User validate based on dropdown value "leadDropDown""todayLeads"
