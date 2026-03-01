package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumTutorial {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public SeleniumTutorial(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(60));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void selectSelenium_Automation() {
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
	
	
	//beginners tutorial chapter
	
	public void TuteBigiClick() {
		WebElement bigiTute=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium Tutorial for Beginners']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiTute);
		js.executeScript("arguments[0].click();", bigiTute);
	}
	
	public void ClickSelenium_Intro() {
		WebElement bigiIntro=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//strong[contains(text(),'Chapter#1 –')]//a[normalize-space()='Selenium Introduction']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiIntro);
		js.executeScript("arguments[0].click();", bigiIntro);
	}
	
	//6 content of selenium Introduction
	public void ClickSelenium_selenium() {
		WebElement bigiIntro_selenium=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is Selenium?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiIntro_selenium);
		js.executeScript("arguments[0].click();", bigiIntro_selenium);
	}
	
	public void ClickSelenium_suite() {
		WebElement bigiIntro_suite=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Components of Selenium Suite']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiIntro_suite);
		js.executeScript("arguments[0].click();", bigiIntro_suite);
	}
	
	public void ClickSelenium_advantage() {
		WebElement bigiIntro_advtg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Advantages of Selenium']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiIntro_advtg);
		js.executeScript("arguments[0].click();", bigiIntro_advtg);
	}
	
	public void ClickSelenium_Limitations() {
		WebElement bigiIntro_limit=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Advantages of Selenium']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiIntro_limit);
		js.executeScript("arguments[0].click();", bigiIntro_limit);
	}
	public void ClickSelenium_WebDriver() {
		WebElement bigiIntro_driver=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is Selenium WebDriver?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiIntro_driver);
		js.executeScript("arguments[0].click();", bigiIntro_driver);
	}
	
	public void ClickSelenium_conclusion() {
		
		try {
			WebElement bigiIntro_conclu=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//a[normalize-space()='Conclusion']")));
			wait.until(ExpectedConditions.elementToBeClickable(bigiIntro_conclu));
			js.executeScript("arguments[0].scrollIntoView(true);", bigiIntro_conclu);
			js.executeScript("arguments[0].click();", bigiIntro_conclu);
		} catch (Exception e) {
			System.out.println("Element not clickable" +e.getMessage());
		}
		
	}
	
	//6 content of selenium architechture
	public void ClickSelenium_driver_Archi() {
		
		
			WebElement bigiArchi=wait.until(ExpectedConditions.visibilityOfElementLocated(By
					.xpath("//strong[normalize-space()='Selenium WebDriver Architecture Explained']")));
			wait.until(ExpectedConditions.elementToBeClickable(bigiArchi));
			js.executeScript("arguments[0].scrollIntoView(true);", bigiArchi);
			js.executeScript("arguments[0].click();", bigiArchi);
		
		
	}
	
	public void ClickSelenium_Webdriver_Archi() {
		
		
			WebElement bigiArchi=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//a[contains(text(), 'Selenium WebDriver Architecture')]")));
			js.executeScript("arguments[0].scrollIntoView(true);", bigiArchi);
			js.executeScript("arguments[0].click();", bigiArchi);
		
		
	}
	
	public void ClickSelenium_archi_Library() {
		
		
			WebElement bigiArchi_library=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//a[normalize-space()='Selenium Client Library']")));
			js.executeScript("arguments[0].scrollIntoView(true);", bigiArchi_library);
			js.executeScript("arguments[0].click();", bigiArchi_library);
		
		
	}
	public void ClickSelenium_archi_driver_browser() {
		
		
			WebElement bigiArchi_browser=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//a[normalize-space()='Selenium Client Library']")));
			js.executeScript("arguments[0].scrollIntoView(true);", bigiArchi_browser);
			js.executeScript("arguments[0].click();", bigiArchi_browser);
		
		
	}
	
	public void ClickSelenium_archi_driver_protocol() {
		
		
			WebElement bigiArchi_protocol=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//a[normalize-space()='JSON Wire Protocol over HTTP']")));
			js.executeScript("arguments[0].scrollIntoView(true);", bigiArchi_protocol);
			js.executeScript("arguments[0].click();", bigiArchi_protocol);
		
		
	}
	
	public void ClickSelenium_archi_browsers() {
		
			WebElement bigiArchi_browsers=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//a[normalize-space()='Browsers']")));
			js.executeScript("arguments[0].scrollIntoView(true);", bigiArchi_browsers);
			js.executeScript("arguments[0].click();", bigiArchi_browsers);
		
		
	}
	public void ClickSelenium_archi_driver_explained() {
	
			WebElement bigiArchi_explained=wait.until(ExpectedConditions.elementToBeClickable(By
					.xpath("//a[normalize-space()='Automation using Selenium WebDriver Explained']")));
			js.executeScript("arguments[0].scrollIntoView(true);", bigiArchi_explained);
			js.executeScript("arguments[0].click();", bigiArchi_explained);
		
		
	}
	
	
	//2 content of set selenium
	
	public void ClickSelenium_driver_Set() {
		WebElement bigiSet=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//a[normalize-space()='Selenium WebDriver Setup']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiSet);
		js.executeScript("arguments[0].click();", bigiSet);
	}
	public void ClickSelenium_driver_Step() {
		WebElement bigiSet=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Selenium Webdriver Installation Steps']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiSet);
		js.executeScript("arguments[0].click();", bigiSet);
	}
	
	public void ClickSelenium_driver_snippet() {
		WebElement bigiSnippet=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Code snippet to launch the Firefox browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiSnippet);
		js.executeScript("arguments[0].click();", bigiSnippet);
	}
	
	//5 content of browser
	public void ClickSelenium_driver_browser() {
		WebElement bigiBrowser=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//a[normalize-space()='Launching Browsers in Selenium']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiBrowser);
		js.executeScript("arguments[0].click();", bigiBrowser);
	}
	
	public void ClickSelenium_driver_command() {
		WebElement bigiBrowser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Understanding the browser launching command']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiBrowser);
		js.executeScript("arguments[0].click();", bigiBrowser);
	}
	
	public void ClickSelenium_driver_Fbrowser() {
		WebElement bigiBrowser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Launching Firefox Browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiBrowser);
		js.executeScript("arguments[0].click();", bigiBrowser);
	}
	
	public void ClickSelenium_driver_Cbrowser() {
		WebElement bigiBrowser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Launching Chrome Browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiBrowser);
		js.executeScript("arguments[0].click();", bigiBrowser);
	}
	
	public void ClickSelenium_driver_IEbrowser() {
		WebElement bigiBrowser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Launching Internet Explorer Browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiBrowser);
		js.executeScript("arguments[0].click();", bigiBrowser);
	}
	
	public void ClickSelenium_driver_Safaribrowser() {
		WebElement bigiBrowser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Launching Safari Browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiBrowser);
		js.executeScript("arguments[0].click();", bigiBrowser);
	}
	
	
	
	//3 content of find elements
	
	public void ClickSelenium_driver_Felement() {
		WebElement bigiElement=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//a[normalize-space()='Finding web elements in Selenium']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiElement);
		js.executeScript("arguments[0].click();", bigiElement);
	}
	
	public void ClickSelenium_driver_Locators() {
		WebElement bigiElement=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Sample Code for Locators in Selenium WebDriver']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiElement);
		js.executeScript("arguments[0].click();", bigiElement);
	}
	
	public void ClickSelenium_driver_Devtools() {
		WebElement bigiElement=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Using Developer Tool']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiElement);
		js.executeScript("arguments[0].click();", bigiElement);
	}
	
	public void ClickSelenium_driver_Slocator() {
		WebElement bigiElement=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Locators in Selenium']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiElement);
		js.executeScript("arguments[0].click();", bigiElement);
	}
	
	
	
	//12 content of WebDriver Command
	public void ClickSelenium_driver_Bcommand() {
		WebElement bigiCommand=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//a[normalize-space()='Selenium WebDriver Basic Commands']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	public void ClickSelenium_openUrl() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Opening a URL']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	public void ClickSelenium_usingGet() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Using Get method-']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	
	public void ClickSelenium_Navigate() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Using Navigate method-']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	
	public void ClickSelenium_Webelement() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Clicking on WebElements']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	public void ClickSelenium_textbox() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Writing in a Textbox']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	public void ClickSelenium_Ctextbox() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Clearing text in a Textbox']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	
	public void ClickSelenium_Fetchtext() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Fetching text written over any web element']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	
	public void ClickSelenium_Bnavigate() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Navigating backward in a browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	
	public void ClickSelenium_Fnavigate() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Navigating forward in a browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	public void ClickSelenium_Brefresh() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Refreshing the browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	public void ClickSelenium_Cbrowser() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Closing browser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	
	public void ClickSelenium_SScript() {
		WebElement bigiCommand=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Sample Script']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiCommand);
		js.executeScript("arguments[0].click();", bigiCommand);
	}
	
	//3content of selenium waits
	public void ClickSelenium_driver_Waits() {
		WebElement bigiWait=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//a[normalize-space()='Waits in Selenium']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiWait);
		js.executeScript("arguments[0].click();", bigiWait);
	}
	
	public void ClickSelenium_driver_RWaits() {
		WebElement bigiWait=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Why are waits required in Selenium?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiWait);
		js.executeScript("arguments[0].click();", bigiWait);
	}
	public void ClickSelenium_driver_IWaits() {
		WebElement bigiWait=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Implicit Waits']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiWait);
		js.executeScript("arguments[0].click();", bigiWait);
	}
	
	public void ClickSelenium_driver_EWaits() {
		WebElement bigiWait=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Explicit Waits']")));
		js.executeScript("arguments[0].scrollIntoView(true);", bigiWait);
		js.executeScript("arguments[0].click();", bigiWait);
	}
	
}
