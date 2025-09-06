@Car
Feature: To Chech The SignIn and Create New Account Functionality

@Tata
Scenario: To Check With SignIn and Create New Account in Amazon

Given User Should Launch The Chrome Browser and Load The URl
When User Should Click The Sign In button
And  User Should Input The Mobile Number or Email in SignIn textbox
And User Should Click The Continue button
And User Should Enter The Password in Textbox
And User Should Click The Password Sign In button
And User Should Print The Title of PaGe
And User Should Print The Current URL oF My Page
Then User Should Navigate To Incorrect CredEntial Page
