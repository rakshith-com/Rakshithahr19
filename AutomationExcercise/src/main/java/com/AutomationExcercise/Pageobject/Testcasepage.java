package com.AutomationExcercise.Pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Testcasepage extends Basepage{
	final private By pageHeading=By.xpath("//h2[@class='title text-center']");
	
	public Testcasepage(WebDriver raks) {
		super(raks);
	}
	
public boolean ValidateTestcaseheading() {
	return raks.findElement(pageHeading).isDisplayed();
}
}
