package com.AutomationExcercise.Pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage extends Basepage{
	final private By testCaseelement=By.xpath("(//a[@href='/test_cases'])[1]");
	
	public Homepage(WebDriver raks) {
		super(raks);
	}
	
	public String validationHomepageTitle() {
		return raks.getTitle();
		
	}
	public Testcasepage clickOnTestcasebtn() {
		raks.findElement(testCaseelement).click();
        return new Testcasepage(raks);
        
	}

	
		
		
		
		
	}


