package com.example.new_project.testcase;

import org.testng.annotations.Test;

import com.example.new_project.BaseTest;
import com.example.new_project.Performance_Testing;

public class Performance_Testing_Testcase extends BaseTest{
  @Test(priority=1)
  public void click_performance_testing() {
	  driver.get("https://artoftesting.com/performance-testing");
	  Performance_Testing PT=new Performance_Testing(driver);
	  PT.select_Performance_Testing();
	  PT.click_performance_Testing();
	  PT.click_performance_Testing1();
  }
  
  @Test(priority=2)
  public void click_performance_types() {
	  driver.get("https://artoftesting.com/performance-testing");
	  Performance_Testing PT=new Performance_Testing(driver);
	  PT.select_Performance_Testing();
	  PT.click_performance_Types();
	  PT.click_performance_Types1();
  }
  
  @Test(priority=3)
  public void click_performance_required() {
	  driver.get("https://artoftesting.com/performance-testing");
	  Performance_Testing PT=new Performance_Testing(driver);
	  PT.select_Performance_Testing();
	  PT.click_performance_Required();
	  PT.click_performance_Required1();
  }
  
  @Test(priority=4)
  public void click_performance_process() {
	  driver.get("https://artoftesting.com/performance-testing");
	  Performance_Testing PT=new Performance_Testing(driver);
	  PT.select_Performance_Testing();
	  PT.click_performance_Process();
	  PT.click_performance_Process1();
  }
  
  @Test(priority=5)
  public void click_performance_tools() {
	  driver.get("https://artoftesting.com/performance-testing");
	  Performance_Testing PT=new Performance_Testing(driver);
	  PT.select_Performance_Testing();
	  PT.click_performance_tools();
	  PT.click_performance_tools1();
  }
  
  @Test(priority=6)
  public void click_performance_testing_tools() {
	  driver.get("https://artoftesting.com/performance-testing");
	  Performance_Testing PT=new Performance_Testing(driver);
	  PT.select_Performance_Testing();
	  PT.click_performance_testing_tools();
	  PT.click_performance_testing_tools1();
  }
  
}
