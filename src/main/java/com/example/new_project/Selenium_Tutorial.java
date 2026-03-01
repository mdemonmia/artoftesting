package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Selenium_Tutorial {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public Selenium_Tutorial(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void Select_Selenium() {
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
		
		WebElement selautomation=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-1005']//a[normalize-space()='Selenium Tutorial']")));
		try {
			selautomation.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", selautomation);
		}
	}
	
	public void Locator() {
		WebElement locator=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='CSS and XPath Locator Tutorial']")));
		js.executeScript("arguments[0].click();", locator);
	}
	
	public void WebDriver_tute() {
		WebElement tute=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium WebDriver with Java Tutorial']")));
		js.executeScript("arguments[0].click();", tute);
	}
	
	public void WebDriver_testNG() {
		WebElement testNG=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium With TestNG Tutorial']")));
		js.executeScript("arguments[0].click();", testNG);
	}
	
	public void WebDriver_Framework() {
		WebElement framework=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium Framework']")));
		js.executeScript("arguments[0].click();", framework);
	}
	
	public void WebDriver_Other_tute() {
		WebElement other_tute=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Other Selenium Tutorial']")));
		js.executeScript("arguments[0].click();", other_tute);
	}
	
	public void WebDriver_Inter_Ques() {
		WebElement ques=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium Interview Questions']")));
		js.executeScript("arguments[0].click();", ques);
	}
	
	public void WebDriver_DB_tute() {
		WebElement db_tute=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Database Automation Tutorials']")));
		js.executeScript("arguments[0].click();", db_tute);
	}
	
	public void WebDriver_FAQs() {
		WebElement faq=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='FAQs']")));
		js.executeScript("arguments[0].click();", faq);
	}
	
	public void WebDriver_Java_Training() {
		WebElement training=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium with Java Training']")));
		js.executeScript("arguments[0].click();", training);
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
