package com.AutomationExcercise.Browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
	private WebDriver raks;
	public WebDriver initDrive(String browserName) {
		browserName=browserName.toLowerCase().trim();
		switch(browserName) {
		case "chrome":
		 raks = new ChromeDriver();
		 break;
		case "fire":
	    raks = new FirefoxDriver();
	    break;
		case "edge":
	    raks = new EdgeDriver();
	    break;
	    default:
	    	System.out.println("invalid browsername specified");
			System.out.println("supported browser are chrome/firefox/edge");
			break;
		
		}
		return raks;
		
		
	}

}
