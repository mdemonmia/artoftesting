package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WIAutomation {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public WIAutomation(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void selectwiAutomation() {
		WebElement automation=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//li[@id='menu-item-98']//a[@href='#'][normalize-space()='Automation']//span[@role='presentation']//span[@class='gp-icon icon-arrow']//*[name()='svg']")));
		try {
			new Actions(driver).moveToElement(automation).perform();
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			automation.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", automation);
		}
		
		WebElement WIautomation=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-309']//a[normalize-space()='What is Automation Testing?']")));
		try {
			WIautomation.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", WIautomation);
		}
		
	}

	public void automationClick() {
		WebElement automation=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is Automation?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", automation);
		js.executeScript("arguments[0].click();", automation);
	}
	
	public void automationTestingClick() {
		WebElement automation=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[@title='What is Automation Testing?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", automation);
		js.executeScript("arguments[0].click();", automation);
	}	
	
	
	public void automateClick() {
		WebElement automation=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What to Automate?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", automation);
		js.executeScript("arguments[0].click();", automation);
	}
	
	public void NotautomateClick() {
		WebElement Notautomation=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What not to Automate?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", Notautomation);
		js.executeScript("arguments[0].click();", Notautomation);
	}
	
	public void WeautomateClick() {
		WebElement Weautomation=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='When should we Automate?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", Weautomation);
		js.executeScript("arguments[0].click();", Weautomation);
	}
	
	public void automatedClick() {
		WebElement automated=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Why Automated Testing?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", automated);
		js.executeScript("arguments[0].click();", automated);
	}
	
	public void NotautomatedClick() {
		WebElement Notautomated=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='When not to Automate?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", Notautomated);
		js.executeScript("arguments[0].click();", Notautomated);
	}
	
	public void AutoProcessClick() {
		WebElement process=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Automation Process']")));
		js.executeScript("arguments[0].scrollIntoView(true);", process);
		js.executeScript("arguments[0].click();", process);
	}
	
	public void AutoFrameClick() {
		WebElement frame=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Automation Framework']")));
		js.executeScript("arguments[0].scrollIntoView(true);", frame);
		js.executeScript("arguments[0].click();", frame);
	}
	
	public void AutoMythsClick() {
		WebElement frame=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Myths about Automated Testing']")));
		js.executeScript("arguments[0].scrollIntoView(true);", frame);
		js.executeScript("arguments[0].click();", frame);
	}
	
	public void AutopopuClick() {
		WebElement popular=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Popular Test Automation Testing Tools']")));
		js.executeScript("arguments[0].scrollIntoView(true);", popular);
		js.executeScript("arguments[0].click();", popular);
	}
	
	public void AutoourtuteClick() {
		WebElement ourtute=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Our Tutorials on Automation Testing Tools']")));
		js.executeScript("arguments[0].scrollIntoView(true);", ourtute);
		js.executeScript("arguments[0].click();", ourtute);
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
