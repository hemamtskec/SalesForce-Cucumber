Feature: SalesForce Contact Page Test Cases


Scenario:Test Check recently created contact in the Contact Page
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "contactLink"
Then User is on "ContactPage"
Then User click on Dropdown and Select Option "recCreated""recCreatedValue"
And User validate based on dropdown value "recCreated""recCreatedValue"

@Smoke
Scenario:Test Check My contacts view in the Contact Page
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "contactLink"
And User is on "ContactPage"
Then User click on Dropdown and Select Option "contactDD""contactDDText"
And User validate based on dropdown value "contactDD""contactDDText"

@Smoke
Scenario:Test View a contact in the contact Page
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "contactLink"
And User is on "ContactPage"
Then User click on Link "recContactLink"
And User should see new page "conName""conNameText"


@Smoke
Scenario:Test Check the Error message if, the required information is not entered while creating a New view in Contacts
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "contactLink"
And User is on "ContactPage"
Then User click on Button "newView"
Then User enter into textbox "uniqueName""uniqueNameText"
Then User click on Button "saveViewButton"
And User should see a message "newViewError""newViewErrorMsg"


@Smoke
Scenario:Check the Cancel button works fine in Create New View
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "contactLink"
And User is on "ContactPage"
Then User click on Button "newView"
Then User enter into textbox "viewName""viewNameText"
Then User enter into textbox "uniqueName""uniqueNameText"
Then User click on Button "cancelButton"
And User should see new page "contactHeader""contactHeaderText"