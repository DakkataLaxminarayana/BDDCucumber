Feature: Register functionality

@registerUser 
Scenario Outline: verify register functionality

Given user is on login page of paraBank 
When user click on register link 
Then user should signing up section get appear 
And user validate that register the user without providing user data 
Then user provide the details of user
When user click on Register button new user gets created

