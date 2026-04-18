package com.usermanagement.testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

public class LoginPage {
	private WebDriver driver;
	final private By usnTf=By.id("username");
	final private By pswTf=By.id("password");
	final private By loginBtn=By.id("button-login-submit");
	final private By createLink=By.id("link-login-to-register");
	final private By userManagementText=By.id("heading-home");
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	public void checkCreateLink() {
		if(driver.findElement(createLink).isDisplayed()) {
			Reporter.log("create account link is displayed",true);
		}else {
			Reporter.log("create account link is not displayed",true);
		}
	}
	public boolean checkUsnTf() {
		return driver.findElement(usnTf).isDisplayed();
	}
	public boolean checkPswTf() {
		return driver.findElement(pswTf).isDisplayed();
	}
	public boolean checkLoginBtn() {
		return driver.findElement(loginBtn).isDisplayed();
	}
}
