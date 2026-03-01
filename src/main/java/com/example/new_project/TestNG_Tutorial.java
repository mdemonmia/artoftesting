package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestNG_Tutorial {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public TestNG_Tutorial(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
				
	}
	
	public void TestNG_click() {
		WebElement Automation=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//li[@id='menu-item-98']//a[@href='#'][normalize-space()='Automation']//span[@role='presentation']//span[@class='gp-icon icon-arrow']//*[name()='svg']")));
		try {
			new Actions(driver).moveToElement(Automation).perform();
		} catch (Exception e) {
			
		}
		
		try {
			Automation.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", Automation);
		}
		
		WebElement test=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-1006']//a[normalize-space()='TestNG Tutorial']")));
		try {
			test.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", test);
		}
		
	}
	
	//content of test ng
	public void select_testNG() {
		WebElement ngtest=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='TestNG With Selenium Tutorial']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest);
		js.executeScript("arguments[0].click();", ngtest);
		
	}
	
	public void select_testNG_Intro() {
		WebElement ngtest_intro=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//ul[@class='wp-block-list']//a[normalize-space()='TestNG Introduction']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_intro);
		js.executeScript("arguments[0].click();", ngtest_intro);
		
	}
	
	public void select_testNG_Script() {
		WebElement ngtest_intro=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium Webdriver with TestNG Sample Script']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_intro);
		js.executeScript("arguments[0].click();", ngtest_intro);
		
	}
	
	public void select_testNG_Annotations() {
		WebElement ngtest_anno=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='TestNG Annotations']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_anno);
		js.executeScript("arguments[0].click();", ngtest_anno);
		
	}
	
	public void select_testNG_Data_Driven() {
		WebElement ngtest_data=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='TestNG Annotations']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_data);
		js.executeScript("arguments[0].click();", ngtest_data);
		
	}
	
	public void select_testNG_Rerun() {
		WebElement ngtest_run=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Rerun failed test in TestNG']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_run);
		js.executeScript("arguments[0].click();", ngtest_run);
		
	}
	
	public void select_testNG_Parallel() {
		WebElement ngtest_para=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Running Selenium Tests in Parallel using TestNG']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_para);
		js.executeScript("arguments[0].click();", ngtest_para);
		
	}
	
	public void select_testNG_Multi_browser() {
		WebElement ngtest_multi=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Multi-browser testing in Selenium using TestNG']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_multi);
		js.executeScript("arguments[0].click();", ngtest_multi);
		
	}
	
	public void select_testNG_priority() {
		WebElement ngtest_prio=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Set Test priority in TestNG']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_prio);
		js.executeScript("arguments[0].click();", ngtest_prio);
		
	}
	
	public void select_testNG_Dependency() {
		WebElement ngtest_denpen=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Dependency in Tests']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_denpen);
		js.executeScript("arguments[0].click();", ngtest_denpen);
		
	}
	
	public void select_testNG_Assertion() {
		WebElement ngtest_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Soft Assertion in TestNG']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_asser);
		js.executeScript("arguments[0].click();", ngtest_asser);
		
	}
	
	public void select_testNG_Wait() {
		WebElement ngtest_wait=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Timeouts in TestNG']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_wait);
		js.executeScript("arguments[0].click();", ngtest_wait);
		
	}
	
	
	public void select_testNG_Inter() {
		WebElement ngtest_inter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[@title='TestNG Interview Questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_inter);
		js.executeScript("arguments[0].click();", ngtest_inter);
		
	}
	
	public void select_testNG_Inter_Ques() {
		WebElement ngtest_ques=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[@title='TestNG Interview Questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ngtest_ques);
		js.executeScript("arguments[0].click();", ngtest_ques);
		
	}

}
