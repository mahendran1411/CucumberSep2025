package org.stepdefinition;

import org.junit.Assert;
import org.utilities.BaseClass;
import org.utilities.LoginPojo;

import io.cucumber.java.en.*;

public class SearchOptionAmazon extends BaseClass {
	@Given("User Should Launch The Chrome Browser and Load The Url")
	public void user_Should_Launch_The_Chrome_Browser_and_Load_The_Url() {
	launchChrome();
	loadUrl("https://www.amazon.in/");
	winMax();
	}

	@When("User Should Input The Product Name in Search textbox")
	public void user_Should_Input_The_Product_Name_in_Search_textbox() {
	   LoginPojo l = new LoginPojo();
	   fill(l.getAmazonsearchbox(), "Sony Led Tv");
	}

	@When("User Should Click The Search Icon button")
	public void user_Should_Click_The_Search_Icon_button() {
		LoginPojo l = new LoginPojo();
		btnClick(l.getAmazonsearchclick());
	}

	@When("User Should Print The Title of Page")
	public void user_Should_Print_The_Title_of_Page() {
	    printTitle();
	}

	@When("User Should Print The Current URL of My Page")
	public void user_Should_Print_The_Current_URL_of_My_Page() {
	   printCurrentUrl();
	}

	@Then("User Should Navigate To Incorrect Credential Page")
	public void user_Should_Navigate_To_Incorrect_Credential_Page() {
		String url = driver.getCurrentUrl();
	  Assert.assertTrue("Search Fuction Successfully", url.contains("amazon"));
	}
	
	@When("User Should Click The Search ICon button")
	public void user_Should_Click_The_Search_ICon_button() {
		LoginPojo l = new LoginPojo();
		btnClick(l.getAmazonsearchclick());
	}
	
	@Then("User Should Navigate To INcorrect Credential Page")
	public void user_Should_Navigate_To_INcorrect_Credential_Page() {
	    String url = driver.getCurrentUrl();
	    if (url.contains("https://www.amazon.in/")) {
			System.out.println("Url Fetched Successfully");
		} else {
			System.out.println("Url Fetched Failed");
		}
	}

}
