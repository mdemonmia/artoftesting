package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class manualTestingTutorial {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public manualTestingTutorial(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void selectManualTutorial() {
		WebElement clickManual=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//li[@id='menu-item-97']//a[@href='#'][normalize-space()='Manual']//span[@role='presentation']//span[@class='gp-icon icon-arrow']//*[name()='svg']")));
		try {
			new Actions(driver).moveToElement(clickManual).perform();
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		try {
			clickManual.click();
		} catch (Exception e) {
			js.executeScript("arguments0].click();", clickManual);
		}
		
		WebElement manualTutorial=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-257']//a[normalize-space()='Manual Testing Tutorial']")));
		try {
			manualTutorial.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", manualTutorial);
		}
		
	}
	
	public void manualTurorial() {
		WebElement clickTutorial=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='Manual Testing Tutorial']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickTutorial);
		js.executeScript("arguments[0].click();", clickTutorial);
		
	}

	public void manualChecklist() {
		WebElement clickchecklist=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Software Testing Guide & Checklists']")));
		js.executeScript("arguments[0].click();", clickchecklist);
		
	}
	
	public void manualTypes() {
		WebElement clickTypes=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Different Types of Testing']")));
		js.executeScript("arguments[0].click();", clickTypes);
		
	}
	
	public void manualBwteen() {
		WebElement clickBetween=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Difference Between']")));
		js.executeScript("arguments[0].click();", clickBetween);
		
	}
	
	public void manualScnerio() {
		WebElement clickScnerio=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Commonly Asked Test Scenarios']")));
		js.executeScript("arguments[0].click();", clickScnerio);
		
	}
	
	public void manualExam() {
		WebElement clickExam=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='ISTQB Certification Exam']")));
		js.executeScript("arguments[0].click();", clickExam);
		
	}
	
	public void manualTools() {
		WebElement clickTools=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Software Testing Tools']")));
		js.executeScript("arguments[0].click();", clickTools);
		
	}
	
	public void manualIQuestions() {
		WebElement clickIQuestions=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Manual Testing Interview Questions']")));
		js.executeScript("arguments[0].click();", clickIQuestions);
		
	}
	
	public void manualAQuestions() {
		WebElement clickAQuestions=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Frequently Asked Questions']")));
		js.executeScript("arguments[0].click();", clickAQuestions);
		
	}
	
	public void manualAWIT() {
		WebElement clickwit=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='What is Software Testing?']")));
		js.executeScript("arguments[0].click();", clickwit);
		
	}
	
	public void manualAssurence() {
		WebElement clickAssurence=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Quality Assurance']")));
		js.executeScript("arguments[0].click();", clickAssurence);
		
	}
	
	public void manualSql() {
		WebElement clicksql=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='SQL queries asked in interviews']")));
		js.executeScript("arguments[0].click();", clicksql);
		
	}
	
	public void manualVV() {
		WebElement clickValid=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='https://artoftesting.com/verification-and-validation']")));
		js.executeScript("arguments[0].click();", clickValid);
		
	}
	
	public void manualSDLC() {
		WebElement clickSdlc=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'SDLC – Software Development Life Cycle')]")));
		js.executeScript("arguments[0].click();", clickSdlc);
		
	}
	
	public void manualSTLC() {
		WebElement clickStlc=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'STLC – Software Testing Life Cycle')]")));
		js.executeScript("arguments[0].click();", clickStlc);
		
	}
	
	public void manualLunit() {
		WebElement clickLunit=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Unit Testing']")));
		js.executeScript("arguments[0].click();", clickLunit);
		
	}
	
	public void manualLIT() {
		WebElement clickLIT=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Integration Testing']")));
		js.executeScript("arguments[0].click();", clickLIT);
		
	}
	
	public void manualLST() {
		WebElement clickLST=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='System Testing']")));
		js.executeScript("arguments[0].click();", clickLST);
		
	}
	
	public void manualLAT() {
		WebElement clickLAT=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Acceptance Testing']")));
		js.executeScript("arguments[0].click();", clickLAT);
		
	}
	
	public void manualDesign() {
		WebElement clickdesign=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Test Design Techniques']")));
		js.executeScript("arguments[0].click();", clickdesign);
		
	}
	
	public void manualTech() {
		WebElement clicktech=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[contains(text(),'Specification-based Test Design Techniques [Black-')])[1]")));
		js.executeScript("arguments[0].click();", clicktech);
		
	}
	
	
	public void manualPartition() {
		WebElement clickpart=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Equivalence Class Partitioning']")));
		js.executeScript("arguments[0].click();", clickpart);
		
	}
	
	public void manualBoundary() {
		WebElement clickbva=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Boundary Value Analysis']")));
		js.executeScript("arguments[0].click();", clickbva);
		
	}
	
	public void manualtestTech() {
		WebElement clicktech=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[normalize-space()='Structure-based Test Design Techniques [White-box]'])[1]")));
		js.executeScript("arguments[0].click();", clicktech);
		
	}
	
	public void manualtestTS() {
		WebElement clickTS=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='What is a Test Strategy?']")));
		js.executeScript("arguments[0].click();", clickTS);	
	}	
	
	public void manualtestPlan1() {
		WebElement clickplan=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='What is a Test Plan?']")));
		js.executeScript("arguments[0].click();", clickplan);	
	}
	
	public void manualtestScenarioDefination() {
		WebElement clickdefinition=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Test Scenario – Definition & Examples')]")));
		js.executeScript("arguments[0].click();", clickdefinition);	
	}
	
	public void manualtestTestCase() {
		WebElement clickcase=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='What is a Test Case?']")));
		js.executeScript("arguments[0].click();", clickcase);	
	}
	
	public void manualtestTemplate3() {
		WebElement clickcase=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Test case Template (Download Xls)']")));
		js.executeScript("arguments[0].click();", clickcase);	
	}
	
	public void manualEffctTestcase3() {
		WebElement clickeffect=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='How to write effective test cases?']")));
		js.executeScript("arguments[0].click();", clickeffect);	
	}	
	
	public void manualErrordefect() {
		WebElement clickdeffect=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[normalize-space()='Error, Defect, Fault, Failure, and Bug'])[1]")));
		js.executeScript("arguments[0].click();", clickdeffect);	
	}	
	
	public void manualErrordefectReport() {
		WebElement clickdeffect=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Defect and Defect Reporting Template']")));
		js.executeScript("arguments[0].click();", clickdeffect);	
	}
	
	public void manualDefectLifeCycle() {
		WebElement clickdeffectcycle=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Defect Life Cycle']")));
		js.executeScript("arguments[0].click();", clickdeffectcycle);	
	}
	
	public void manualPriority() {
		WebElement clickdeffectpriority=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Priority & Severity of Bugs']")));
		js.executeScript("arguments[0].click();", clickdeffectpriority);	
	}
	
	
	public void manualRTM() {
		WebElement clickMatrix=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Priority & Severity of Bugs']")));
		js.executeScript("arguments[0].click();", clickMatrix);	
	}
	
	
}
