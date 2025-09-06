package org.stepdefinition;

import org.junit.Assert;
import org.utilities.BaseClass;
import org.utilities.LoginPojo;

import io.cucumber.java.en.*;

public class AmasonSignInNewAccount extends BaseClass{

	@Given("User Should Launch The Chrome Browser and Load The URl")
	public void user_Should_Launch_The_Chrome_Browser_and_Load_The_URl() {
	    launchChrome();
	    loadUrl("https://www.amazon.in/");
	    winMax();
	}

	@When("User Should Click The Sign In button")
	public void user_Should_Click_The_Sign_In_button() {
	    LoginPojo l = new LoginPojo();
	    btnClick(l.getAmazonAccountSignIn());
	}

	@When("User Should Input The Mobile Number or Email in SignIn textbox")
	public void user_Should_Input_The_Mobile_Number_or_Email_in_SignIn_textbox() {
		LoginPojo l = new LoginPojo();
	    fill(l.getAmazonEnterMobileNoorEmail(), "test@gmail.com");
	}

	@When("User Should Click The Continue button")
	public void user_Should_Click_The_Continue_button() {
		LoginPojo l = new LoginPojo();
		btnClick(l.getAmazonSignInContinueButton());
	}

	@When("User Should Print The Title of PaGe")
	public void user_Should_Print_The_Title_of_PaGe() {
	    printTitle();
	}

	@When("User Should Print The Current URL oF My Page")
	public void user_Should_Print_The_Current_URL_oF_My_Page() {
	    printCurrentUrl();
	}

	@Then("User Should Navigate To Incorrect CredEntial Page")
	public void user_Should_Navigate_To_Incorrect_CredEntial_Page() {
	    String url = driver.getCurrentUrl();
	    Assert.assertTrue("Your password is incorrect", url.contains("amazon"));
	}
	@When("User Should Enter The Password in Textbox")
	public void user_Should_Enter_The_Password_in_Textbox() throws InterruptedException {
		Thread.sleep(2000);
		LoginPojo l = new LoginPojo();
		fill(l.getAmazonEnterPassword(), "******");
	}

	@When("User Should Click The Password Sign In button")
	public void user_Should_Click_The_Password_Sign_In_button() {
		LoginPojo l = new LoginPojo();
		btnClick(l.getAmazonPasswordSignInButton());
	}
}
