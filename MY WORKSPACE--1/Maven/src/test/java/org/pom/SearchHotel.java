package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchHotel  extends BaseClass {

	public SearchHotel() {
		PageFactory.initElements(driver,this);
	}
	
	//Locators
	@FindBy(name="location")
	private WebElement location;
	
	@FindBy(name= "hotels")
	private WebElement hotelsearch;
	
	@FindBy(name= "room_type")
	private WebElement roomtype;
	
	@FindBy(name= "room_nos")
	private WebElement room;
	
	@FindBy(name= "datepick_in")
	private WebElement checkin;
	
	@FindBy(name="datepick_out")
	private WebElement checkout;
	
	@FindBy(name= "adult_room")
	private WebElement adult;
	
	@FindBy(name= "child_room")
	private WebElement child;
	
	@FindBy(name= "Submit")
	private WebElement searchbtn;
	
	//Action methods
	
	public WebElement searchLocation() {
		return location;
	}
	public WebElement searchHotel() {
		return hotelsearch;
	}
	public WebElement roomType() {
		return roomtype;
	}
	public WebElement noofRooms() {
		return room;
	}
	public WebElement checkIn() {
		return checkin;
	}
	public WebElement checkOut() {
		return checkout;
	}
	public WebElement adult() {
		return adult;
	}
	public WebElement child() {
		return child;
	}
	public WebElement submitBtn() {
		return searchbtn;
	}
}
