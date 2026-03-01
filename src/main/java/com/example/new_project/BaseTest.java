package com.example.new_project;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
	
	protected static WebDriver driver;
	
	
	 @BeforeSuite
	public void setup() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	
	 @AfterSuite
	public void teardown() {
		if(driver !=null) {
			driver.quit();
			driver=null;
		}
	}

}
