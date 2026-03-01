package com.example.new_project;

import java.time.Duration;

import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument.List;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class sample_Site {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public sample_Site(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	

	public void click_Link() {
		
		WebElement link=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='This is a link']")));
		js.executeScript("arguments[0].click();", link);
	}
	
	public void textbox(String text) {
		WebElement txtbox=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='fname']")));
		txtbox.sendKeys(text);
	}
	
	public void submitBtn() {
		WebElement btn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='idOfButton']")));
		js.executeScript("arguments[0].click();", btn);
	}

	public void doubleclickAlert() {
		WebElement doublealert=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='dblClkBtn']")));
		Actions action=new Actions(driver);
		action.doubleClick(doublealert).perform();
		
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alert= driver.switchTo().alert();
		alert.accept();	
	}
	
	public void radioBtn() {
		js.executeScript("window.scrollTo(0,1000);");
		WebElement radio=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='female']")));
		js.executeScript("arguments[0].click();", radio);
		
		assert radio.isSelected() : "Radio button is not selected!.";
	}
	
	public void selectMultipleCheckbox(String checkboxes) {
		if(checkboxes==null || checkboxes.isEmpty()) {
			return;
		}
		
		for(String checkbox:checkboxes.split(",")) {
			String ckbox=checkbox.trim();
			WebElement clickbox=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='checkbox' and @value='" + ckbox + "']")));
			if(clickbox!=null) {
				js.executeScript("arguments[0].click();", clickbox);
				assert clickbox.isSelected() : "Checkbox with value '" + ckbox + "' is not selected!";
			}
			
		}
		
	}
	
	public void clickDropdown() {
		WebElement dropdown=wait.until(ExpectedConditions.elementToBeClickable(By.id("testingDropdown")));
		Select select = new Select(dropdown);
		select.selectByVisibleText("Manual Testing");
		WebElement option=select.getFirstSelectedOption();
		assert option.getText().equals("Manual Testing") : "Manual Testing is not selected!";
				
	}
	
	public void clickAlert() {
		WebElement alert=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Generate Alert Box']")));
		js.executeScript("arguments[0].click();", alert);
		Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
		String alertText=alert1.getText();
		System.out.println("Alerttext is: "+alertText);
		assert alertText.equals("Hi! Art Of Testing, Here!") : "Art testing is not clicked.";
		alert1.accept();
	}
	
	public void clickConfirm(boolean PressOK) {
		WebElement confirmBtn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Generate Confirm Box']")));
		js.executeScript("arguments[0].click();", confirmBtn);
		
		Alert alert=wait.until(ExpectedConditions.alertIsPresent());
		String alertText=alert.getText();
		System.out.println("confirm button text is: " +alertText);
		
		if(PressOK) {
			alert.accept();
			System.out.println("You clicked OK.");
		}else {
			alert.dismiss();
			System.out.println("You clicked Cancel.");
		}
		
		WebElement result=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[@id='demo']")));
		String resultText=result.getText();
		System.out.println("Result text is: " +resultText);
		if(PressOK) {
			assert resultText.contains("You pressed OK!") : "ok button not clicked.";
		}else {
			assert resultText.contains("You pressed Cancel!") : "cancel button not clicked.";
		}
	}
	
	public void draganddropClick() {
		WebElement source=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@id='myImage']")));
		WebElement target=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='targetDiv']")));
		
		Actions action=new Actions(driver);
		action.dragAndDrop(source, target).perform();
		
		System.out.println("drag and drop perform successfull.");
		
	}
}
