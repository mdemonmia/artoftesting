package com.example.new_project.testcase;

import org.testng.annotations.Test;

import com.example.new_project.BaseTest;
import com.example.new_project.TestNG_Tutorial;

public class TestNG_TutorialTestcase extends BaseTest{
  @Test(priority=1)
  public void click_testngTutorial() {
	  driver.get("https://artoftesting.com/testng-tutorial");
	  TestNG_Tutorial TT=new TestNG_Tutorial(driver);
	  TT.TestNG_click();
	  TT.select_testNG();
	  TT.select_testNG_Intro();
	  driver.navigate().back();
	  TT.select_testNG_Script();
	  driver.navigate().back();
	  TT.select_testNG_Annotations();
	  driver.navigate().back();
	  TT.select_testNG_Data_Driven();
	  driver.navigate().back();
	  TT.select_testNG_Rerun();
	  driver.navigate().back();
	  TT.select_testNG_Parallel();
	  driver.navigate().back();
	  TT.select_testNG_Multi_browser();
	  driver.navigate().back();
	  TT.select_testNG_priority();
	  driver.navigate().back();
	  TT.select_testNG_Dependency();
	  driver.navigate().back();
	  TT.select_testNG_Assertion();
	  driver.navigate().back();
	  TT.select_testNG_Wait();
  }
  
  @Test(priority=2)
  public void click_testngInterview() {
	  driver.get("https://artoftesting.com/testng-tutorial");
	  TestNG_Tutorial TT=new TestNG_Tutorial(driver);
	  TT.TestNG_click();
	  TT.select_testNG_Inter();
	  TT.select_testNG_Inter_Ques();
  }
}
