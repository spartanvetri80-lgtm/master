package com.omrbranch.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.omrbranch.report.Reporting;

import io.cucumber.core.snippets.SnippetType;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(plugin= {"json:C:\\Users\\USER\\eclipse-workspace\\CucumberClass\\target\\jsonFile.json"},glue = "com.omrbranch.stepdefinition", features="src\\test\\resources")
public class TestRunnerClass {
	@AfterClass
	public static void afterClass() {
	 
		Reporting.genarateJvmReport("C:\\Users\\USER\\eclipse-workspace\\CucumberClass\\target\\jsonFile.json");
}
}
