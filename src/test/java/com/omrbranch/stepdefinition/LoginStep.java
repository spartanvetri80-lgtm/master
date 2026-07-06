package com.omrbranch.stepdefinition;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStep {
	
	
	WebDriver driver;
	 
	@Given("user is on  the OMR branch page")
	public void user_is_on_the_omr_branch_page() {
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
	     
	}
	@When("users enters {string} and {string}")
	public void users_enters_and(String mail, String password) {
		WebElement loginId = driver.findElement(By.id("email"));
		loginId.sendKeys(mail);
		WebElement pass = driver.findElement(By.id("pass"));
		pass.sendKeys(password);
	   
	}
	@When("users clicks the login button")
	public void users_clicks_the_login_button() {
		WebElement btnLogin = driver.findElement(By.xpath("//button[@value='login']"));
		btnLogin.click();
	    
	}
	@Then("user should verify success message after login")
	public void user_should_verify_success_message_after_login() throws InterruptedException {
		Thread.sleep(2000);
		WebElement text = driver.findElement(By.xpath("//a[ contains(text(),'Welcome Vetriselvan')]"));
		String text1 = text.getText();
		System.out.println(text1);
		Assert.assertEquals("verify login message", "Welcome Vetriselvan", text1);
		driver.quit();
	    
	} 
}