Feature: Login functionality

Scenario: user should be able to log in successfully

Given open browser
And Go to url
Then Click on login
When user enter data in loginmail and password
And click on login button
Then user should redirect on Home