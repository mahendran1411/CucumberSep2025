package org.utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPojoNew extends BaseClass {
public void NewLoginPojo() {
	PageFactory.initElements(driver, this);
}
 // 1. Amazon Signin and create Account Button
@FindAll({
	@FindBy(xpath=("//span[text()='Hello, sign in']")),
	@FindBy(xpath=("//div[@class='nav-line-1-container']"))
})
private WebElement AmazonAccountSignIn;
public WebElement getAmazonAccountSignIn() {
	return AmazonAccountSignIn;
}
@FindAll({
	@FindBy(xpath=("//input[@class='a-button-input']")),
	@FindBy(xpath=("//input[@type='submit']"))
})
private WebElement AmazonSignInContinueButton;
public WebElement getAmazonSignInContinueButton() {
	return AmazonSignInContinueButton;
}

}



