package com.example.new_project.testcase;

import org.testng.annotations.Test;

import com.example.new_project.API_tutorial;
import com.example.new_project.BaseTest;

public class APItutorialTestcase extends BaseTest{
  @Test(priority=1)
  public void clickAPIBasics() {
	  driver.get("https://artoftesting.com/rest-api-testing-tutorial");
	  API_tutorial AT=new API_tutorial(driver);
	  AT.selectManual();
	  AT.Clickbasic();
//	  AT.clickSeleniumtute();
//	  AT.clickJmeter();
//	  AT.clickManual();
//	  AT.clickJavaTest();
//	  AT.clickSQLTest();
//	  AT.clickTestiNTER();
//	  AT.clickSeleniumInter();
//	  AT.clickCoreJavaInter();
//	  AT.clickTestNGInter();
//	  AT.clickManualTestInter();
//	  AT.clicksqlQueryInter();
//	  AT.clicksqlJoinInter();
//	  AT.clickDBMSInter();
//	  AT.clickjMETERInter();
//	  AT.clickapiInter();
//	  AT.clickAGILEInter();
//	  AT.clickLinuxInter();
  }
  
  @Test(priority=2)
  public void clickRestAPI() {
	  driver.get("https://artoftesting.com/rest-api-testing-tutorial");
	  API_tutorial AT=new API_tutorial(driver);
	  AT.selectManual();
	  AT.clickRest();
//	  AT.clickSeleniumtute();
//	  AT.clickJmeter();
//	  AT.clickManual();
//	  AT.clickJavaTest();
//	  AT.clickSQLTest();
//	  AT.clickTestiNTER();
//	  AT.clickSeleniumInter();
//	  AT.clickCoreJavaInter();
//	  AT.clickTestNGInter();
//	  AT.clickManualTestInter();
//	  AT.clicksqlQueryInter();
//	  AT.clicksqlJoinInter();
//	  AT.clickDBMSInter();
//	  AT.clickjMETERInter();
//	  AT.clickapiInter();
//	  AT.clickAGILEInter();
//	  AT.clickLinuxInter();
  }
  
  @Test(priority=3)
  public void clickAPIInterview() {
	  driver.get("https://artoftesting.com/rest-api-testing-tutorial");
	  API_tutorial AT=new API_tutorial(driver);
	  AT.selectManual();
	  AT.clickAPIinterview();
//	  AT.clickSeleniumtute();
//	  AT.clickJmeter();
//	  AT.clickManual();
//	  AT.clickJavaTest();
//	  AT.clickSQLTest();
//	  AT.clickTestiNTER();
//	  AT.clickSeleniumInter();
//	  AT.clickCoreJavaInter();
//	  AT.clickTestNGInter();
//	  AT.clickManualTestInter();
//	  AT.clicksqlQueryInter();
//	  AT.clicksqlJoinInter();
//	  AT.clickDBMSInter();
//	  AT.clickjMETERInter();
//	  AT.clickapiInter();
//	  AT.clickAGILEInter();
//	  AT.clickLinuxInter();
  }
  
}
