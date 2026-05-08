package com.AutomationExcercise.Utilities;

import org.openqa.selenium.WebDriver;

public class BrowserActions {


		private static WebDriver raks;
		
		public BrowserActions(WebDriver raks) {
			this.raks=raks;
		}
		public void enterUrl(String url) {
			raks.get(url);
		
	}
		public static void closebrowser() {
			raks.quit();
		}
		public void maximizebrowser() {
			raks.manage().window().maximize();
		}
}
