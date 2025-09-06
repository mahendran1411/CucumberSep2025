package org.stepdefinition;

import java.io.IOException;

import org.utilities.BaseClass;

import io.cucumber.core.api.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass extends BaseClass {

	@Before
	public void ExecutedChrome() {
		System.out.println("Before Scenario Executed");
//		launchChrome();
//		loadUrl("https://www.amazon.in/");
//		winMax();

	}
	@Before(order=-2)
	public void Beforeorder1() {
		System.out.println("Beforeorder 1");

	}
	@Before(order=-3)
	public void Beforeorder2() {
		System.out.println("Beforeorder 2");
	}
	
	@After
	public void CloseBrowser(Scenario s) throws IOException {
		System.out.println("After Scenario Executed");
		String name = s.getName();
		
		saveScreenShot(name);
		System.out.println("Feature File Executed Successfully");
	}
	@After(order=3)
	public void Beforeorder3() {
		System.out.println("Afterorder 3");

	}
	@After(order=2)
	public void Beforeorder4() {
		System.out.println("Afterorder 4");
	}
}
