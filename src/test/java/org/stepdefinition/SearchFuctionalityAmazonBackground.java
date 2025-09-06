package org.stepdefinition;

import org.junit.Assert;
import org.utilities.BaseClass;
import org.utilities.LoginPojo;

import io.cucumber.java.en.*;

public class SearchFuctionalityAmazonBackground extends BaseClass{

	@Given("User Should Launch The Chrome Browser and Load The UrL")
	public void user_Should_Launch_The_Chrome_Browser_and_Load_The_UrL() {
		launchChrome();
		loadUrl("https://www.amazon.in/");
		winMax();
	}

	@When("User Should Input The Product Name in Search textboX")
	public void user_Should_Input_The_Product_Name_in_Search_textboX() {
		   LoginPojo l = new LoginPojo();
		   fill(l.getAmazonsearchbox(), "Sony Led Tv");
	}

	@When("User Should Click The Search Icon buttoN")
	public void user_Should_Click_The_Search_Icon_buttoN() {
		LoginPojo l = new LoginPojo();
		btnClick(l.getAmazonsearchclick());
	}

	@When("User Should Print The Title of PagE")
	public void user_Should_Print_The_Title_of_PagE() {
		printTitle();
	}

	@When("User Should Print The Current URL of My PagE")
	public void user_Should_Print_The_Current_URL_of_My_PagE() {
		printCurrentUrl();
	}

	@Then("User Should Navigate To Incorrect Credential PagE")
	public void user_Should_Navigate_To_Incorrect_Credential_PagE() {
		  String url = driver.getCurrentUrl();
		  Assert.assertTrue("Search Fuction Successfully", url.contains("amazon"));
	}
	
	@When("User Should Click The Search ICon buttoN")
	public void user_Should_Click_The_Search_ICon_buttoN() {
		LoginPojo l = new LoginPojo();
		btnClick(l.getAmazonsearchclick());
	}

	@Then("User Should Navigate To INcorrect Credential PagE")
	public void user_Should_Navigate_To_INcorrect_Credential_PagE() {
		String url = driver.getCurrentUrl();
	    if (url.contains("https://www.amazon.in/")) {
			System.out.println("Url Fetched Successfully");
		} else {
			System.out.println("Url Fetched Failed");
		}
	}

	@Given("User Should The Implement in ImplicitlyWait The Page")
	public void user_Should_The_Implement_in_ImplicitlyWait_The_Page() {
		waitToLoadAllLocators(10);
	}


}
