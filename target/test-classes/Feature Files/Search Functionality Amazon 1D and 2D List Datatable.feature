Feature: To Chech The Search Functionality

Scenario: To Check With Search The Particular Product in Amazon

Given User Should Launch The Chrome Browser and Load The URl
When User Should Input The Product Name in Search textbOx
      |Charger|inverter|Remote|PowerBank|DTH|Camera|
And User Should Click The Search Icon buttOn
And User Should Print The Title of PAge
And User Should Print The Current URL of My PAge
Then User Should Navigate To Incorrect Credential PAge

Scenario: To Check With Search The Empty Option in Amazon

Given User Should Launch The Chrome Browser and Load The URl

When  User Should Click The Search IcOn buttOn
And User Should Print The Title of PAge
And User Should Print The Current URL of My PAge
Then User Should Navigate To IncorrEct Credential PAge

