package org.playground.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class PlaygroundBase {

	public static final Logger logs = LoggerFactory.getLogger(PlaygroundBase.class);
	public static Properties properties;
	public static WebDriver driver;
	public static File file;
	public static FileInputStream fileInputStream;
	public static Properties getProperties(String name) {
		properties = new Properties();
		file = new File(System.getProperty("user.dir")+"\\src\\main\\java\\org\\playground\\props\\"+name+".properties");
		try {
			fileInputStream = new FileInputStream(file);
			properties.load(fileInputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return properties;
	}
	public static WebDriver optBrowser(String propertiesFileName) {
		if (getProperties(propertiesFileName).getProperty("browser").equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(getProperties(propertiesFileName).getProperty("browser").equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} 
		else if(getProperties(propertiesFileName).getProperty("browser").equalsIgnoreCase("msedge")) {
			driver = new EdgeDriver();
		} 
		driver.get(getProperties(propertiesFileName).getProperty("url"));
		driver.manage().window().maximize();
		return driver;
	}
	@Test
	public void testName() throws Exception {
		logs.info("welcome");
//		System.out.println(getProperties("fileOne").getProperty("url"));
		optBrowser("fileOne");
	}
}
