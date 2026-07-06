package com.omr.mobiletesting;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class MobileTesting {
	public static void main(String[] args) throws MalformedURLException {
		UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
		uiAutomator2Options.setUdid("10BDC51UJH000MG");
		uiAutomator2Options.setPlatformName("Android");
		uiAutomator2Options.setPlatformVersion("15");
		uiAutomator2Options.setAppPackage("com.omr_branch");
		uiAutomator2Options.setAppActivity("com.omr_branch.MainActivity");
		uiAutomator2Options.setAutomationName("UIAutomator2");

		URI uri = URI.create("http://127.0.0.1:4723/");
		URL url = uri.toURL();
		AndroidDriver driver = new AndroidDriver(url, uiAutomator2Options);
		driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Email Address']")).sendKeys("spartanvetri80@gmail.com");
		driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Password']")).sendKeys("Vetri183113@");
		driver.findElement(By.xpath("//android.widget.TextView[@text='Login']")).click();
	}

}
