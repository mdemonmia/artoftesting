package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Katalon_Studio_Tutorial {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public Katalon_Studio_Tutorial(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void katalon_Studio_click() {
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
		
		WebElement katalon=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-1008']//a[normalize-space()='Katalon Studio Tutorial']")));
		try {
			katalon.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", katalon);
		}
		
	}
	
	public void select_Introduction() {
		WebElement intro=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Introduction']")));
		js.executeScript("arguments[0].click();", intro);
		
	}
	
	public void select_Wautomation() {
		WebElement automationW=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Web application automation using Katalon']")));
		js.executeScript("arguments[0].click();", automationW);
		
	}
	
	public void select_Mautomation() {
		WebElement automationM=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Mobile application automation using Katalon']")));
		js.executeScript("arguments[0].click();", automationM);
		
	}
	public void select_APIautomation() {
		WebElement automationAPI=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='API automation using Katalon Studio']")));
		js.executeScript("arguments[0].click();", automationAPI);
		
	}
	
	public void select_oTHERautomation() {
		WebElement automationOther=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Other Katalon Studio Tutorial']")));
		js.executeScript("arguments[0].click();", automationOther);
		
	}
	
	public void select_Katalon_Studio() {
		WebElement automationKatalon=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'What is Katalon Studio? What are its advantages an')]")));
		js.executeScript("arguments[0].click();", automationKatalon);
		
	}
	
	public void select_Katalon_Studio_Set() {
		WebElement automationKatalonSet=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Katalon Studio setup and installation']")));
		js.executeScript("arguments[0].click();", automationKatalonSet);
		
	}
	public void select_Katalon_Studio_IDE() {
		WebElement automationKatalonIDE=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Katalon vs Selenium IDE']")));
		js.executeScript("arguments[0].click();", automationKatalonIDE);
		
	}
	
	public void select_Katalon_Studio_Record() {
		WebElement automationKatalonRecord=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Record and Playback in Katalon Studio']")));
		js.executeScript("arguments[0].click();", automationKatalonRecord);
		
	}
	
	public void select_Katalon_Studio_Test_Manual() {
		WebElement automationKatalonTest=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Create test case in Manual mode']")));
		js.executeScript("arguments[0].click();", automationKatalonTest);
		
	}
	
	public void select_Katalon_Studio_Test_Script() {
		WebElement automationKatalonTest1=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Create test case in Script mode']")));
		js.executeScript("arguments[0].click();", automationKatalonTest1);
		
	}
	
	public void select_Katalon_Studio_RestApi() {
		WebElement automationKatalonRest=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Rest API testing using Katalon Studio']")));
		js.executeScript("arguments[0].click();", automationKatalonRest);
		
	}
	
	
	
	public void clickSeleniumtute() {
		WebElement selenium=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium tutorial']")));
		js.executeScript("arguments[0].scrollIntoView(true);", selenium);
		js.executeScript("arguments[0].click();", selenium);
	}
	
	public void clickJmeter() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JMeter tutorial']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	
	public void clickManual() {
		WebElement manual=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Manual testing tutorial']")));
		js.executeScript("arguments[0].scrollIntoView(true);", manual);
		js.executeScript("arguments[0].click();", manual);
	}
	
	public void clickJavaTest() {
		WebElement java=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Java for testers']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java);
		js.executeScript("arguments[0].click();", java);
	}
	
	public void clickSQLTest() {
		WebElement SQL=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='SQL for testers']")));
		js.executeScript("arguments[0].scrollIntoView(true);", SQL);
		js.executeScript("arguments[0].click();", SQL);
	}
	
	public void clickTestiNTER() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test cases asked in Interviews']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickSeleniumInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickCoreJavaInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Core java interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickTestNGInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='TestNG interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickManualTestInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Manual testing interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clicksqlQueryInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='SQL queries asked in interviews']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clicksqlJoinInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='SQL Joins interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickDBMSInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='DBMS interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickjMETERInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JMeter interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickapiInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='API Testing interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickAGILEInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Agile interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}
	
	public void clickLinuxInter() {
		WebElement INTER=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Linux interview questions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", INTER);
		js.executeScript("arguments[0].click();", INTER);
	}

}
