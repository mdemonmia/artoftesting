package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class manual_what_Testing {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public manual_what_Testing(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void manualClick() {
		WebElement manual=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-97']//a[@href='#'][normalize-space()='Manual']//span[@role='presentation']//span[@class='gp-icon icon-arrow']//*[name()='svg']")));
		try {
			new Actions(driver).moveToElement(manual).perform();
		} catch (Exception e) {
			
		}
		
		try {
			manual.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", manual);
		}
		
		
		WebElement clickManual=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@id='menu-item-310']//a[normalize-space()='What is Manual Testing?']")));
		try {
			clickManual.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", clickManual);
		}
		
	}
	
	public void selectTestingDefinition() {
		WebElement clickDefinition=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Manual Testing Definition']")));
		js.executeScript("arguments[0].click();", clickDefinition);
	}
	
	public void selectTestingProcess() {
		WebElement clickProgress=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Manual Testing Process']")));
		js.executeScript("arguments[0].click();", clickProgress);
	}
	
	public void selectTestingAdvantage() {
		WebElement clickadvantage=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Advantages of Manual Testing']")));
		js.executeScript("arguments[0].click();", clickadvantage);
	}

	
	public void selectTestingDisadvantage() {
		WebElement clickdiadvantage=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Disadvantages of Manual Testing']")));
		js.executeScript("arguments[0].click();", clickdiadvantage);
	}
	
	
	public void selectTestingBetter() {
		WebElement clickbetter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Tips for better Manual Testing']")));
		js.executeScript("arguments[0].click();", clickbetter);
	}
	
	public void selectTestingMyths() {
		WebElement clickMyths=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Manual Testing Myths']")));
		js.executeScript("arguments[0].click();", clickMyths);
	}
	
	public void selectTestingConclusion() {
		WebElement clickConclusion=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Conclusion']")));
		js.executeScript("arguments[0].click();", clickConclusion);
	}
	
	public void selectTestingRecommendent() {
		WebElement clickRecommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Recommended Tutorials']")));
		js.executeScript("arguments[0].click();", clickRecommand);
	}
	
}
