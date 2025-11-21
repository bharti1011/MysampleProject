package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookHotel extends BaseClass {
	
	public BookHotel() {
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(name= "first_name")
	private WebElement fname;
	
	@FindBy(name= "last_name")
	private WebElement lname;
	
	@FindBy(name= "address")
	private WebElement address;
	
	@FindBy(name="cc_num")
	private WebElement ccnum;
	
	@FindBy(name= "cc_type")
	private WebElement cctype;
	
	@FindBy(name= "cc_exp_month")
	private WebElement expmonth;
	
	@FindBy(name= "cc_exp_year")
	private WebElement expyear;
	
	@FindBy(name= "cc_cvv")
	private WebElement cvv;
	
	@FindBy(name= "book_now")
	private WebElement bookbtn;
	
	//Action methods
	
	public WebElement firstName() {
		return fname;
	}
	public WebElement lastName() {
		return lname;
	}
	public WebElement address() {
		return address;
	}
	public WebElement creditNum() {
		return ccnum;
	}
	public WebElement ccType() {
		return cctype;
	}
	public WebElement expMonth() {
		return expmonth;
	}
	public WebElement expYear() {
		return expyear;
	}
	public WebElement cvv() {
		return cvv;
	}
	public WebElement bookBtn() {
		return bookbtn;
	}
	
}
