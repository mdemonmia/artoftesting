package com.example.new_project.testcase;

import org.testng.annotations.Test;

import com.example.new_project.BaseTest;
import com.example.new_project.SeleniumTutorial;

public class SeleniumTutorialTestcase extends BaseTest{
  @Test(priority=1)
  public void clickSelenium_Tutorial_driver_Intro() {
	  driver.get("https://artoftesting.com/selenium-tutorial");
	  SeleniumTutorial ST=new SeleniumTutorial(driver);
	  ST.selectSelenium_Automation();
	  ST.TuteBigiClick();
	  ST.ClickSelenium_Intro();
	  ST.ClickSelenium_selenium();
	  driver.navigate().back();
	  ST.ClickSelenium_suite();
	  driver.navigate().back();
	  ST.ClickSelenium_advantage();
	  driver.navigate().back();
	  ST.ClickSelenium_Limitations();
	  driver.navigate().back();
	  ST.ClickSelenium_WebDriver();
	  driver.navigate().back();
	  ST.ClickSelenium_conclusion();
	  
  }
  
  @Test(priority=2)
  public void clickSelenium_Tutorial_driver_Achitechture() {
	  driver.get("https://artoftesting.com/selenium-tutorial");
	  SeleniumTutorial ST=new SeleniumTutorial(driver);
	  ST.selectSelenium_Automation();
	  ST.ClickSelenium_driver_Archi();
	  
	  ST.ClickSelenium_Webdriver_Archi();
	  driver.navigate().back();
	  ST.ClickSelenium_archi_Library();
	  driver.navigate().back();
	  ST.ClickSelenium_archi_driver_browser();
	  driver.navigate().back();
	  ST.ClickSelenium_archi_driver_protocol();
	  driver.navigate().back();
	  ST.ClickSelenium_archi_browsers();
	  driver.navigate().back();
	  ST.ClickSelenium_archi_driver_explained();
	  
  }
  
  @Test(priority=3)
  public void clickSelenium_Tutorial_driver_Setup() {
	  driver.get("https://artoftesting.com/selenium-tutorial");
	  SeleniumTutorial ST=new SeleniumTutorial(driver);
	  ST.selectSelenium_Automation();
	
	  ST.ClickSelenium_driver_Set();
	  ST.ClickSelenium_driver_Step();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_snippet();

  }
  
  @Test(priority=4)
  public void clickSelenium_Tutorial_driver_BrowserSetup() {
	  driver.get("https://artoftesting.com/selenium-tutorial");
	  SeleniumTutorial ST=new SeleniumTutorial(driver);
	  ST.selectSelenium_Automation();

	  ST.ClickSelenium_driver_browser();
	  ST.ClickSelenium_driver_command();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_Fbrowser();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_Cbrowser();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_IEbrowser();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_Safaribrowser();

  }
  
  @Test(priority=5)
  public void clickSelenium_Tutorial_driver_Findelements() {
	  driver.get("https://artoftesting.com/selenium-tutorial");
	  SeleniumTutorial ST=new SeleniumTutorial(driver);
	  ST.selectSelenium_Automation();
	  
	  ST.ClickSelenium_driver_Felement();
	  ST.ClickSelenium_driver_Locators();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_Devtools();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_Slocator();

  }
  
  @Test(priority=6)
  public void clickSelenium_Tutorial_driver_BrowserCommand() {
	  driver.get("https://artoftesting.com/selenium-tutorial");
	  SeleniumTutorial ST=new SeleniumTutorial(driver);
	  ST.selectSelenium_Automation();
	  
	  
	  ST.ClickSelenium_driver_Bcommand();
	  ST.ClickSelenium_openUrl();
	  driver.navigate().back();
	  ST.ClickSelenium_usingGet();
	  driver.navigate().back();
	  ST.ClickSelenium_Navigate();
	  driver.navigate().back();
	  ST.ClickSelenium_Webelement();
	  driver.navigate().back();
	  ST.ClickSelenium_textbox();
	  driver.navigate().back();
	  ST.ClickSelenium_Ctextbox();
	  driver.navigate().back();
	  ST.ClickSelenium_Fetchtext();
	  driver.navigate().back();
	  ST.ClickSelenium_Bnavigate();
	  driver.navigate().back();
	  ST.ClickSelenium_Fnavigate();
	  driver.navigate().back();
	  ST.ClickSelenium_Brefresh();
	  driver.navigate().back();
	  ST.ClickSelenium_Cbrowser();
	  driver.navigate().back();
	  ST.ClickSelenium_SScript();
	  
  }
  
  @Test(priority=7)
  public void clickSelenium_Tutorial_driver_BrowserWaits() {
	  driver.get("https://artoftesting.com/selenium-tutorial");
	  SeleniumTutorial ST=new SeleniumTutorial(driver);
	  ST.selectSelenium_Automation();
	  
	  ST.ClickSelenium_driver_Waits();
	  ST.ClickSelenium_driver_RWaits();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_IWaits();
	  driver.navigate().back();
	  ST.ClickSelenium_driver_EWaits();
  }
  
}
