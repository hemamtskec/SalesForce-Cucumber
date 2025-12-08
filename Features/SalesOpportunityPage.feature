Feature: SalesForce Opportunity Page Test Cases 

Scenario: Opportunity Dropdown verification
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "opportunitiesLink"
Then User is on "OppPage"
And User click on Dropdown "opportunityDropDown"
Then User should see all dropdown options "opportunityDropDown""opportunityDDOptions"

Scenario: Create a new Opportunity
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "opportunitiesLink"
Then User is on "OppPage"
When User click on Button "newOpp"
Then User enter into textbox "oppName""newOpportunityName"
Then User click on Lookup Icon "accNameLookUp""accNameTable"
Then User click on Dropdown and Select Option "leadSourceDD""leadSourceDDOption"
Then User click on Dropdown and Select Option "stageDD""stageDDOption"
Then User enter into textbox "probability""probabilityValue"
Then User click on Lookup Icon "primarySource""source"
Then User click on Link "closeDate"
And User click on Button "saveOpp"
And User should see new page "newOpportunity""newOpportunityValue"


Scenario:Test Opportunity Pipeline Report
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "opportunitiesLink"
Then User is on "OppPage"
Then User click on Link "pipeLineLink"
And User should see new page "oppPipelinePage""oppPipelinePageValue"

@Smoke
Scenario:Test Stuck Opportunities Report
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "opportunitiesLink"
Then User is on "OppPage"
Then User click on Link "stuckOppLink"
And User should see new page "stuckOppLinkPage""stuckOppLinkValue"

@Smoke
Scenario:Test Test Quarterly Summary Report
Given User Launch the application
Given User is on "HomePage"
When User click on Link "allTabSign"
Then User click on Link "opportunitiesLink"
Then User is on "OppPage"
Then User click on Dropdown and Select Option "intervalDD""intervalDDOption"
Then User click on Dropdown and Select Option "includeDD""includeDDOption"
Then User click on Button "runReport"
And User should see new page "quaterlyReportPage""quaterlyReportText"



