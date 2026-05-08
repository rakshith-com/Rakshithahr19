package com.Automationexercise.Testcase;

import org.testng.Assert;
import org.testng.Reporter;

import com.AutomationExcercise.Utilities.ReadConfigFile;
import com.Automationexercise.Base.BaseTest;

public class Testcase1 extends BaseTest{
public void validateTestcasepage() {
	String expectedhomepageTitle = readConfig.readproperty("expectedhomepagetitle");
	String actualtitle=homepage.validationHomepageTitle();
	Assert.assertEquals(actualtitle,expectedhomepageTitle);
	Reporter.log("testcase1 validation with homepage displayed",true);
	testcasepage=homepage.clickOnTestcasebtn();
	Boolean Actualtestcaseheading=testcasepage.ValidateTestcaseheading();
	Assert.assertTrue(Actualtestcaseheading);
	Reporter.log("testcase validation with testcasepage displayed",true);
}
}
