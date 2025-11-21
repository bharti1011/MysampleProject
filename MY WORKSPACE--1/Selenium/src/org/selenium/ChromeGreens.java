package org.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeGreens {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "Users/bharathi/MY WORKSPACE--1/Selenium");
		WebDriver driver = new ChromeDriver();
		//URL Launch
		driver.get("ttp://www.greenstechnologys.com/");
	}

}
