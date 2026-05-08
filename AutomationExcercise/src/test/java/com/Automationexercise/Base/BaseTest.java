package com.Automationexercise.Base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.internal.ReporterConfig;

import com.AutomationExcercise.Browserfactory.DriverFactory;
import com.AutomationExcercise.Pageobject.Homepage;
import com.AutomationExcercise.Pageobject.Testcasepage;
import com.AutomationExcercise.Utilities.BrowserActions;
import com.AutomationExcercise.Utilities.ReadConfigFile;

public class BaseTest {
	private WebDriver raks;
	private DriverFactory driverFactory;
	protected BrowserActions browserActions;
	protected ReadConfigFile readConfig;
	protected Homepage homepage;
	protected Testcasepage testcasepage;

	//@Beforemethod
	
	public void launchbrowser() throws IOException {
		driverFactory=new DriverFactory();
		readConfig=new ReadConfigFile();
		raks=driverFactory.initDrive("chrome");
	browserActions= new BrowserActions(raks);
	browserActions.enterUrl(readConfig.readproperty("testurl"));
	homepage=new Homepage(raks);
	}
	
	//@Aftermethod
	
	public void terminatebrowser() {
		BrowserActions.closebrowser();
	

}
}