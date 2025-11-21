package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmPage extends BaseClass {

	public ConfirmPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name= "order_no")
	private WebElement orderno;
	
	public WebElement orderPrint() {
		return orderno;
	}

}
