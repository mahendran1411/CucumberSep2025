@AirBuds
Feature: To Chech The Search Functionality

@Redmi
Scenario Outline: To Check With Search The Multiple Product in Amazon

Given User Should LAunch The Chrome Browser and Load The Url
When User Should Input The "<Items>" in Search textbox
And User Should Click THe Search Icon button
And User Should Print ThE Title of Page
And User Should Print The CuRrent URL of My Page
Then User Should Navigate To IncoRrect Credential Page

Examples:
        |Items|
        |Lg Washing Machine|
        |Lenovo Tab|
        |Oppo Mobile|
        |Samsung Led Tv|
