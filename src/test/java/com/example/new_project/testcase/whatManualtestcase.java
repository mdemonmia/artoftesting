package com.example.new_project.testcase;

import org.testng.annotations.Test;

import com.example.new_project.BaseTest;
import com.example.new_project.manual_what_Testing;

public class whatManualtestcase extends BaseTest{
  @Test(priority=1)
  public void click_Manual(){
	  driver.get("https://artoftesting.com/manual-testing");
	  manual_what_Testing MT=new manual_what_Testing(driver);
	  MT.manualClick();
	  MT.selectTestingDefinition();
	  
  }
  
  @Test(priority=2)
  public void click_Manual_process() {
	  driver.get("https://artoftesting.com/manual-testing");
	  manual_what_Testing MT=new manual_what_Testing(driver);
	  MT.manualClick();
	  MT.selectTestingProcess();
	  
  }
  
  
  @Test(priority=3)
  public void click_Manual_advantage() {
	  driver.get("https://artoftesting.com/manual-testing");
	  manual_what_Testing MT=new manual_what_Testing(driver);
	  MT.manualClick();
	  MT.selectTestingAdvantage();
	  
  }
  
  @Test(priority=4)
  public void click_Manual_Disadvantage() {
	  driver.get("https://artoftesting.com/manual-testing");
	  manual_what_Testing MT=new manual_what_Testing(driver);
	  MT.manualClick();
	  MT.selectTestingDisadvantage();
	  
  }
  
  @Test(priority=5)
  public void click_Manual_Better() {
	  driver.get("https://artoftesting.com/manual-testing");
	  manual_what_Testing MT=new manual_what_Testing(driver);
	  MT.manualClick();
	  MT.selectTestingBetter();
	  
  }
  
  
  @Test(priority=6)
  public void click_Manual_Myths() {
	  driver.get("https://artoftesting.com/manual-testing");
	  manual_what_Testing MT=new manual_what_Testing(driver);
	  MT.manualClick();
	  MT.selectTestingMyths();
	  
  }
  
  @Test(priority=7)
  public void click_Manual_Conclusion() {
	  driver.get("https://artoftesting.com/manual-testing");
	  manual_what_Testing MT=new manual_what_Testing(driver);
	  MT.manualClick();
	  MT.selectTestingConclusion();
	  
  }
  
  @Test(priority=8)
  public void click_Manual_Recommand() {
	  driver.get("https://artoftesting.com/manual-testing");
	  manual_what_Testing MT=new manual_what_Testing(driver);
	  MT.manualClick();
	  MT.selectTestingRecommendent();
	  
  }
  
}
