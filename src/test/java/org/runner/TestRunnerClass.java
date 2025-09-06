package org.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.utilities.JVMReport;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;

@RunWith(Cucumber.class)
@CucumberOptions(features="src\\test\\resources\\Feature Files\\Search Functionality Amazon Background.feature",glue="org.stepdefinition",
dryRun=false,strict=true,snippets=SnippetType.UNDERSCORE,monochrome=true,plugin= {"html:C:\\Users\\user\\eclipse-workspace\\CucumberRevision2025New\\All Reports\\HTML Report",
		"junit:C:\\Users\\user\\eclipse-workspace\\CucumberRevision2025New\\All Reports\\JUNIT Report\\AmazonJunit.xml",
		"json:C:\\Users\\user\\eclipse-workspace\\CucumberRevision2025New\\All Reports\\JSON Report\\AmazonJson.json"})
public class TestRunnerClass extends JVMReport {

	@AfterClass
	public static void smartSkillsTechnologies() {
		
		JVMReport.generateJVMReport(System.getProperty("user.dir")+"\\All Reports\\JSON Report\\AmazonJson.json");

	}
}
