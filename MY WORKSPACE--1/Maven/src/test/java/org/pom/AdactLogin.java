package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdactLogin extends BaseClass {

	public AdactLogin() {
		PageFactory.initElements(driver,this);
	}
	
	//Locators
	
	@FindBy(name= "username")
	private WebElement uname;
	
	@FindBy(name= "password")
	private WebElement pass;
	
	@FindBy(name= "login")
	private WebElement loginbtn;
	
	//Action methods
	public WebElement uName() {
		return uname;
	}
	public WebElement pass() {
		return pass;
	}
	public WebElement loginBtn() {
		return loginbtn;
	}
	
	

}
