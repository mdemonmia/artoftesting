package com.example.new_project.testcase;

import org.testng.annotations.Test;

import com.example.new_project.BaseTest;
import com.example.new_project.sample_Site;

public class simpleSiteTestcase extends BaseTest{
	
  @Test
  public void simple_Site() {
	  driver.get("https://artoftesting.com/samplesiteforselenium");
	  sample_Site SS=new sample_Site(driver);
	  
	  SS.click_Link();
	  SS.textbox("Emon");
	  SS.submitBtn();
	  SS.doubleclickAlert();
	  SS.radioBtn();
	  SS.selectMultipleCheckbox("Automation, Performance");
	  SS.clickDropdown();
	  SS.clickAlert();
	  SS.clickConfirm(true);
	  SS.draganddropClick();
  }
  
}
