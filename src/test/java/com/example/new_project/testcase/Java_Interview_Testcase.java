package com.example.new_project.testcase;

import org.testng.annotations.Test;

import com.example.new_project.BaseTest;
import com.example.new_project.Java_Interview;

public class Java_Interview_Testcase extends BaseTest{
	
  @Test(priority=1)
  public void Click_Java_QA_Interview() {
	  driver.get("https://artoftesting.com/qa-interview-questions");
	  Java_Interview JI=new Java_Interview(driver);
	  JI.select_Interview();
	  JI.clickSeleniumtute();
	  JI.clickJmeter();
	  JI.clickManual();
	  JI.clickJavaTest();
	  JI.clickSQLTest();
	  JI.clickTestiNTER();
	  JI.clickSeleniumInter();
	  JI.clickCoreJavaInter();
	  JI.clickTestNGInter();
	  JI.clickManualTestInter();
	  JI.clicksqlQueryInter();
	  JI.clicksqlJoinInter();
	  JI.clickDBMSInter();
	  JI.clickjMETERInter();
	  JI.clickapiInter();
	  JI.clickAGILEInter();
	  JI.clickLinuxInter();
  }
}
