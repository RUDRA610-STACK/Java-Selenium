Feature: Validate login page
Scenario: Validate login button with valid credentials
Given user navigate to loginpage
When  user enter credentials
And press login button
Then user is on homepage
