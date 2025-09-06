@LedTv
Feature: To Chech The Search Functionality

Background:  
Given User Should Launch The Chrome Browser and Load The UrL

@Sony
Scenario: To Check With Search The Particular Product in Amazon

Given User Should Launch The Chrome Browser and Load The UrL
When User Should Input The Product Name in Search textboX
And User Should Click The Search Icon buttoN
And User Should Print The Title of PagE
And User Should Print The Current URL of My PagE
Then User Should Navigate To Incorrect Credential PagE

@Tcl
Scenario: To Check With Search The Empty Option in Amazon

#Given User Should Launch The Chrome Browser and Load The UrL

Given User Should The Implement in ImplicitlyWait The Page
When  User Should Click The Search ICon buttoN
And User Should Print The Title of PagE
And User Should Print The Current URL of My PagE
Then User Should Navigate To INcorrect Credential PagE



