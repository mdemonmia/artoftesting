package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Performance_Testing {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public Performance_Testing(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void select_Performance_Testing() {
		WebElement click_perform=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//li[@id='menu-item-99']//a[@href='#'][normalize-space()='Performance']//span[@role='presentation']//span[@class='gp-icon icon-arrow']//*[name()='svg']")));
		try {
			new Actions(driver).moveToElement(click_perform).perform();
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		try {
			click_perform.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", click_perform);
		}
		
		WebElement click_Perf_testing=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-313']//a[normalize-space()='Performance Testing']")));
		try {
			click_Perf_testing.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", click_Perf_testing);
		}
	}
	
	
	//what is performance testing
	public void click_performance_Testing() {
		WebElement click_wiperf=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is Performance Testing?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", click_wiperf);
		js.executeScript("arguments[0].click();", click_wiperf);
	}
	public void click_performance_Testing1() {
		WebElement click_wiperf=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='What is Performance Testing?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", click_wiperf);
		js.executeScript("arguments[0].click();", click_wiperf);
	}
	
	//Types of performance testing
	
	public void click_performance_Types() {
		WebElement click_perftype=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Types of Performance Testing']")));
		js.executeScript("arguments[0].scrollIntoView(true);", click_perftype);
		js.executeScript("arguments[0].click();", click_perftype);
	}
	
	public void click_performance_Types1() {
		WebElement click_perftype=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='Types of Performance Testing']")));
		js.executeScript("arguments[0].scrollIntoView(true);", click_perftype);
		js.executeScript("arguments[0].click();", click_perftype);
	}
	
	//Why is Performance Testing required?
	
	public void click_performance_Required() {
		WebElement click_perfrequired=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Why is Performance Testing required?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", click_perfrequired);
		js.executeScript("arguments[0].click();", click_perfrequired);
	}
	
	public void click_performance_Required1() {
		WebElement click_perfrequired=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='Why is Performance Testing required?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", click_perfrequired);
		js.executeScript("arguments[0].click();", click_perfrequired);
	}

	//Performance Testing Process
	
	public void click_performance_Process() {
		WebElement click_perfprocess=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Performance Testing Process']")));
		js.executeScript("arguments[0].scrollIntoView(true);", click_perfprocess);
		js.executeScript("arguments[0].click();", click_perfprocess);
	}
	
	public void click_performance_Process1() {
		WebElement click_perfprocess=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Performance Testing Process']")));
		js.executeScript("arguments[0].scrollIntoView(true);", click_perfprocess);
		js.executeScript("arguments[0].click();", click_perfprocess);
	}
	
	
	//How to Select a Performance Testing Tool?
	
		public void click_performance_tools() {
			WebElement click_perftool=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//a[normalize-space()='How to Select a Performance Testing Tool?']")));
			js.executeScript("arguments[0].scrollIntoView(true);", click_perftool);
			js.executeScript("arguments[0].click();", click_perftool);
		}
		
		public void click_performance_tools1() {
			WebElement click_perftool=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//h2[normalize-space()='How to Select a Performance Testing Tool?']")));
			js.executeScript("arguments[0].scrollIntoView(true);", click_perftool);
			js.executeScript("arguments[0].click();", click_perftool);
		}
		
		//Performance Testing Tools
		
			public void click_performance_testing_tools() {
				WebElement click_perftools=wait.until(ExpectedConditions.elementToBeClickable(By
						.xpath("//a[@title='Performance Testing Tools']")));
				js.executeScript("arguments[0].scrollIntoView(true);", click_perftools);
				js.executeScript("arguments[0].click();", click_perftools);
			}
			
			public void click_performance_testing_tools1() {
				WebElement click_perftools=wait.until(ExpectedConditions.elementToBeClickable(By
						.xpath("//h2[normalize-space()='Performance Testing Tools']")));
				js.executeScript("arguments[0].scrollIntoView(true);", click_perftools);
				js.executeScript("arguments[0].click();", click_perftools);
			}
	
}
