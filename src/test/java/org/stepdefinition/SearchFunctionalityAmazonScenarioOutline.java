package org.stepdefinition;

import org.utilities.BaseClass;
import org.utilities.LoginPojo;

import io.cucumber.java.en.*;

public class SearchFunctionalityAmazonScenarioOutline extends BaseClass {

	@Given("User Should LAunch The Chrome Browser and Load The Url")
	public void user_Should_LAunch_The_Chrome_Browser_and_Load_The_Url() {
	    launchChrome();
	    loadUrl("https://www.amazon.in/");
	    winMax();
	}

	@When("User Should Input The {string} in Search textbox")
	public void user_Should_Input_The_in_Search_textbox(String s) {
	    LoginPojo l = new LoginPojo();
	    fill(l.getAmazonsearchbox(), s);
	}

	@When("User Should Click THe Search Icon button")
	public void user_Should_Click_THe_Search_Icon_button() {
		LoginPojo l = new LoginPojo();
		btnClick(l.getAmazonsearchclick());
	}

	@When("User Should Print ThE Title of Page")
	public void user_Should_Print_ThE_Title_of_Page() {
	   printTitle();
	}

	@When("User Should Print The CuRrent URL of My Page")
	public void user_Should_Print_The_CuRrent_URL_of_My_Page() {
	    printCurrentUrl();;
	}

	@Then("User Should Navigate To IncoRrect Credential Page")
	public void user_Should_Navigate_To_IncoRrect_Credential_Page() {
	    String url = driver.getCurrentUrl();
	    if (url.contains("amazon")) {
			System.out.println("URL is Fetched Successfully");
		}
	    else {
	    	System.out.println("URL is Fetched Failed");
		}
	}


}
