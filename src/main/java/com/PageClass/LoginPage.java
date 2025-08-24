package com.PageClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	@FindBy(xpath="//input[@name=\"username\"]")
	WebElement uname;
	@FindBy(xpath="//input[@name=\"password\"]")
	WebElement pass;
	@FindBy(xpath="//button[@type=\"submi\"]")
	WebElement loginb;

	public void eneterusename(String username) {
		uname.sendKeys(username);
	}
	public void eneterpass(String passw) {
		pass.sendKeys(passw);
	}
	public void clicklogin() {
		loginb.click();
	}
	
}
