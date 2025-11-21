package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass {
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	//with page factory
	@CacheLookup
	@FindBys({@FindBy(id="email"),@FindBy(xpath="//input[@type='text']")}) //AND
	private WebElement txtuser;
	
	@CacheLookup
	@FindAll({@FindBy(id="pass"),@FindBy(xpath="//input[@type='pass']")}) //OR
	private WebElement txtpass;
	
	@CacheLookup
	@FindBy(name="login")
	private WebElement loginBtn;
	
	
	public WebElement getTxtuser() {
		return txtuser;
	}
	public WebElement getTextpass() {
		return txtpass;
	}
	public WebElement getLoginBtn() {
		return loginBtn;
	}

}
