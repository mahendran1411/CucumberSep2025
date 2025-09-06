@Moblie
Feature: To Chech The Search Functionality

@Samsung
Scenario: To Check With Search The Particular Product in Amazon

Given User Should Launch The Chrome Browser and Load The Url
When User Should Input The Product Name in Search textbox
And User Should Click The Search Icon button
And User Should Print The Title of Page
And User Should Print The Current URL of My Page
Then User Should Navigate To Incorrect Credential Page

@Lg
Scenario: To Check With Search The Empty Option in Amazon

Given User Should Launch The Chrome Browser and Load The Url

When  User Should Click The Search ICon button
And User Should Print The Title of Page
And User Should Print The Current URL of My Page
Then User Should Navigate To INcorrect Credential Page


