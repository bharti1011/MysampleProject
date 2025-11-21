package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Adact_reg extends BaseClass {
	
	
	public Adact_reg() {
		PageFactory.initElements(driver, this);
	}
	//Locators
	@FindBy(xpath= "//a[text()='New User Register Here']")
	private WebElement regbtn;
	
	@FindBy(name= "username")
	private WebElement username;
	
	@FindBy(name= "password")
	private WebElement pass;
	
	@FindBy(name= "re_password")
	private WebElement confirmpass;
	
	@FindBy(name= "full_name")
	private WebElement name;
	
	@FindBy(name= "email_add")
	private WebElement email;
	
	@FindBy(xpath= "//input[@type='checkbox']")
	private WebElement terms;
	
	@FindBy(name= "Submit")
	private WebElement submitbtn;
	
	@FindBy(xpath= "/a[text()='Click here to login']")
	private WebElement loginbtn;
	
	//Action methods
	public WebElement RegBtn() {
		return regbtn;
	}
	public WebElement UserName() {
		return username;
	}
	public WebElement Password() {
		return pass;
	}
	public WebElement ConfirmPassword() {
		return confirmpass;
	}
	public WebElement FullName() {
		return name;
	}
	public WebElement Email() {
		return email;
	}
	public WebElement Terms() {
		return terms;
	}
	public WebElement SubmitBtn() {
		return submitbtn;
	}
	public WebElement LoginBtn() {
		return loginbtn;
	}

}
