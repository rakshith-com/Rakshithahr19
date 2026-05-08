package com.AutomationExcercise.Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfigFile {
	Properties prop;
	 public ReadConfigFile() throws IOException {
		 FileInputStream fis=new FileInputStream("./src/test/resources/Testdata.properties");
		prop=new Properties();
		 prop.load(fis);
		 
	 }
	 public String readproperty(String key) {
		 return prop.getProperty(key);
	 }

}
