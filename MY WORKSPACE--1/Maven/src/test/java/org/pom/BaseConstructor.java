package org.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BaseConstructor {
	WebDriver driver;
	public BaseConstructor(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}

}
