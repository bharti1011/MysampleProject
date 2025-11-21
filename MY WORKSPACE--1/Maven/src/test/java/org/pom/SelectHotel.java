package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SelectHotel extends BaseClass {

	public SelectHotel() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name= "radiobutton_0")
	private WebElement select;
	
	@FindBy(name= "continue")
	private WebElement continuebtn;
	
	public WebElement selectHotel() {
		return select;
	}
	public WebElement continueBtn() {
		return continuebtn;
	}
	

}
