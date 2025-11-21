package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage extends BaseClass {
	
	public RegistrationPage() {
		PageFactory.initElements(driver, this);
	}
	
	//Locators for registration page
	@CacheLookup
	@FindBy(xpath= "(//a[@role='button'])[2]")
	private WebElement createbtn;
	
	@FindBy(name="firstname")
	private WebElement fname;
	
	@FindBy(name="lastname")
	private WebElement lname;
	
	@FindBy(name="reg_email__")
	private WebElement mobile;
	
	@FindBy(name= "reg_passwd__")
	private WebElement pass;
	
	//DOB
	@FindBy(id="day")
	private WebElement day;
	
	@FindBy(id="month")
	private WebElement month;
	
	@FindBy(id="year")
	private WebElement year;
	
	//Gender	
	@FindBy(id="sex")
	private WebElement gender;
	
	
	@FindBy(name="websubmit")
	private WebElement submitbtn;
	
	//Action methods
	public WebElement createButton() {
		return createbtn;
	}
	public WebElement getFname() {
		return fname;
	}
	public WebElement getLname() {
		return lname;
	}
	public WebElement getEmail() {
		return mobile;
	}
	public WebElement getPass() {
		return pass;
	}
	public WebElement getDay() {
		return day;
	}
	public WebElement getMonth() {
		return month;
	}
	public WebElement getYear() {
		return year;
	}
	public WebElement getGender() {
		return gender;
	}
	public WebElement getSubmitbtn() {
		return submitbtn;
	}	

}
