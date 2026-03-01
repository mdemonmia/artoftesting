package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class manual_test_Scenario {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public manual_test_Scenario(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void selectScenario() {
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
			js.executeScript("arguments[0].click();", clickManual);
		}
		
		WebElement clickScenario=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-1000']//a[normalize-space()='Test Scenario Examples']")));
		try {
			clickScenario.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", clickScenario);
		}
		
	}
	
	public void clickScenarioatm() {
		WebElement clickatm=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of ATM Machine']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickatm);		
		js.executeScript("arguments[0].click();", clickatm);
	}
	
	public void clickScenariobike() {
		WebElement clickbike=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Bike']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickbike);		
		js.executeScript("arguments[0].click();", clickbike);
	}

	public void clickScenariocalculator() {
		WebElement clickcalculator=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Calculator']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickcalculator);		
		js.executeScript("arguments[0].click();", clickcalculator);
	}
	
	public void clickScenariocar() {
		WebElement clickcar=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Car']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickcar);		
		js.executeScript("arguments[0].click();", clickcar);
	}
	
	public void clickScenariochair() {
		WebElement clickchair=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Chair']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickchair);		
		js.executeScript("arguments[0].click();", clickchair);
	}
	
	public void clickScenariocoffee() {
		WebElement clickcoffee=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Coffee Vending Machine']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickcoffee);		
		js.executeScript("arguments[0].click();", clickcoffee);
	}
	
	public void clickScenarioDate() {
		WebElement clickdate=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of DateField']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickdate);		
		js.executeScript("arguments[0].click();", clickdate);
	}
	
	public void clickScenarioDoor() {
		WebElement clickdoor=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Door']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickdoor);		
		js.executeScript("arguments[0].click();", clickdoor);
	}
	
	public void clickScenarioEcommerce() {
		WebElement clickcommerce=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of E-commerce Website']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickcommerce);		
		js.executeScript("arguments[0].click();", clickcommerce);
	}
	
	public void clickScenariofacebook() {
		WebElement clickfacebok=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Facebook']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickfacebok);		
		js.executeScript("arguments[0].click();", clickfacebok);
	}
	
	public void clickScenariofan() {
		WebElement clickfan=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Fan']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickfan);		
		js.executeScript("arguments[0].click();", clickfan);
	}
	
	
	public void clickScenariofrs() {
		WebElement clickfrs=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='est Scenarios of Flight Reservation System']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickfrs);		
		js.executeScript("arguments[0].click();", clickfrs);
	}
	
	public void clickScenariogmail() {
		WebElement clickgmail=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Gmail']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickgmail);		
		js.executeScript("arguments[0].click();", clickgmail);
	}
	
	public void clickScenariogs() {
		WebElement clickgs=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Google Search']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickgs);		
		js.executeScript("arguments[0].click();", clickgs);
	}
	
	public void clickScenariohms() {
		WebElement clickhms=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Hospital Management System']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickhms);		
		js.executeScript("arguments[0].click();", clickhms);
	}
	
	public void clickScenariokeyboard() {
		WebElement clickkb=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Keyboard']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickkb);		
		js.executeScript("arguments[0].click();", clickkb);
	}
	
	public void clickScenarioKindle() {
		WebElement clickkindle=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Keyboard']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickkindle);		
		js.executeScript("arguments[0].click();", clickkindle);
	}
	
	public void clickScenarioLift() {
		WebElement clicklift=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Lift']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clicklift);		
		js.executeScript("arguments[0].click();", clicklift);
	}
	
	public void clickScenarioLIG() {
		WebElement clicklig=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Login Page']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clicklig);		
		js.executeScript("arguments[0].click();", clicklig);
	}
	
	public void clickScenarioMP() {
		WebElement clickmp=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Mobile Phone']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickmp);		
		js.executeScript("arguments[0].click();", clickmp);
	}
	
	public void clickScenarioMouse() {
		WebElement clickmouse=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Mouse']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickmouse);		
		js.executeScript("arguments[0].click();", clickmouse);
	}
	
	public void clickScenarioMoven() {
		WebElement clickmoven=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Microwave Oven']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickmoven);		
		js.executeScript("arguments[0].click();", clickmoven);
	}
	
	public void clickScenarioNotepad() {
		WebElement clicknopad=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Notepad']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clicknopad);		
		js.executeScript("arguments[0].click();", clicknopad);
	}
	
	public void clickScenarioOES() {
		WebElement clickOES=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Online Examination System']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickOES);		
		js.executeScript("arguments[0].click();", clickOES);
	}
	
	public void clickScenarioPen() {
		WebElement clickpen=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Pen']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickpen);		
		js.executeScript("arguments[0].click();", clickpen);
	}
	
	public void clickScenarioPencil() {
		WebElement clickpencil=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Pencil']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickpencil);		
		js.executeScript("arguments[0].click();", clickpencil);
	}
	
	public void clickScenarioRP() {
		WebElement clickrp=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Registration Page']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickrp);		
		js.executeScript("arguments[0].click();", clickrp);
	}
	
	public void clickScenarioRC() {
		WebElement clickrc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Remote Control']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickrc);		
		js.executeScript("arguments[0].click();", clickrc);
	}
	
	
	public void clickScenarioStapler() {
		WebElement clickstp=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Stapler']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickstp);		
		js.executeScript("arguments[0].click();", clickstp);
	}
	
	public void clickScenarioTable() {
		WebElement clicktable=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Table']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clicktable);		
		js.executeScript("arguments[0].click();", clicktable);
	}
	
	public void clickScenarioTra() {
		WebElement clicktra=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Triangle']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clicktra);		
		js.executeScript("arguments[0].click();", clicktra);
	}
	
	public void clickScenarioTV() {
		WebElement clicktV=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of TV']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clicktV);		
		js.executeScript("arguments[0].click();", clicktV);
	}
	
	
	public void clickScenarioWW() {
		WebElement clickww=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Wrist Watch']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickww);		
		js.executeScript("arguments[0].click();", clickww);
	}
	
	public void clickScenarioWB() {
		WebElement clickwB=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Water Bottle']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickwB);		
		js.executeScript("arguments[0].click();", clickwB);
	}
	
	public void clickScenarioWhatsapp() {
		WebElement clickwa=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Whatsapp']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickwa);		
		js.executeScript("arguments[0].click();", clickwa);
	}
	
	public void clickScenarioWBt() {
		WebElement clickwbt=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Whatsapp']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickwbt);		
		js.executeScript("arguments[0].click();", clickwbt);
	}
	
	public void clickScenarioWBM() {
		WebElement clickwbtm=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of White Board Marker']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickwbtm);		
		js.executeScript("arguments[0].click();", clickwbtm);
	}
	
	public void clickScenarioYoutube() {
		WebElement clickytb=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Test Scenarios of Youtube']")));
		js.executeScript("arguments[0].scrollIntoView(true)", clickytb);		
		js.executeScript("arguments[0].click();", clickytb);
	}
	
}
