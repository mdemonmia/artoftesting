package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Java_Tutorial {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public Java_Tutorial(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;
	}
	
	public void select_automation_Java() {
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
		
		WebElement Javaclick=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-2771']//a[normalize-space()='Java']")));
		try {
			Javaclick.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", Javaclick);
		}
	}
	
	
	
	public void click_Java_Intro() {
		WebElement java=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Introduction to Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java);
		js.executeScript("arguments[0].click();", java);
	}

	//24 content of java introduction
	public void click_Java() {
		WebElement java=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is Java?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java);
		js.executeScript("arguments[0].click();", java);
	}
	
	public void click_Java_His() {
		WebElement java_his=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='History of Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_his);
		js.executeScript("arguments[0].click();", java_his);
	}
	
	public void click_Java_Feature() {
		WebElement java_fis=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Features of Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_fis);
		js.executeScript("arguments[0].click();", java_fis);
	}
	
	public void click_Java_Platform() {
		WebElement java_plat=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Platform independent']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_plat);
		js.executeScript("arguments[0].click();", java_plat);
	}
	
	public void click_Java_Object() {
		WebElement java_obj=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Object-oriented']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_obj);
		js.executeScript("arguments[0].click();", java_obj);
	}
	
	public void click_Java_Simple() {
		WebElement java_sim=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Simple']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_sim);
		js.executeScript("arguments[0].click();", java_sim);
	}
	
	public void click_Java_Secure() {
		WebElement java_sec=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Secure']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_sec);
		js.executeScript("arguments[0].click();", java_sec);
	}
	
	public void click_Java_Portable() {
		WebElement java_port=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Portable']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_port);
		js.executeScript("arguments[0].click();", java_port);
	}
	
	public void click_Java_Robust() {
		WebElement java_rob=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Robust']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_rob);
		js.executeScript("arguments[0].click();", java_rob);
	}
	
	public void click_Java_Hperformance() {
		WebElement java_hperf=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='High-performance']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_hperf);
		js.executeScript("arguments[0].click();", java_hperf);
	}
	
	public void click_Java_Dynamic() {
		WebElement java_dyna=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Dynamic']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_dyna);
		js.executeScript("arguments[0].click();", java_dyna);
	}
	
	public void click_Java_Multifunc() {
		WebElement java_mfunc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Multi-functional']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_mfunc);
		js.executeScript("arguments[0].click();", java_mfunc);
	}
	
	public void click_Java_Multifuncthred() {
		WebElement java_mthred=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Multi-threading']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_mthred);
		js.executeScript("arguments[0].click();", java_mthred);
	}
	
	public void click_Java_AMM() {
		WebElement java_amm=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Automatic Memory Management']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_amm);
		js.executeScript("arguments[0].click();", java_amm);
	}
	
	public void click_Java_ICI() {
		WebElement java_ici=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Interpreted and compiled language']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_ici);
		js.executeScript("arguments[0].click();", java_ici);
	}
	
	public void click_Java_Distributed() {
		WebElement java_dist=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Distributed']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_dist);
		js.executeScript("arguments[0].click();", java_dist);
	}
	
	public void click_Java_OpenSource() {
		WebElement java_osf=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Open-source and free']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_osf);
		js.executeScript("arguments[0].click();", java_osf);
	}
	
	public void click_Java_Community_Support() {
		WebElement java_cs=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[@title=' Community support']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_cs);
		js.executeScript("arguments[0].click();", java_cs);
	}
	
	public void click_Java_DoesitWork() {
		WebElement java_diw=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='How does it work?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_diw);
		js.executeScript("arguments[0].click();", java_diw);
	}
	
	public void click_Java_JVM() {
		WebElement java_jvm=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JVM']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_jvm);
		js.executeScript("arguments[0].click();", java_jvm);
	}
	public void click_Java_JRE() {
		WebElement java_jre=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JRE']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_jre);
		js.executeScript("arguments[0].click();", java_jre);
	}
	
	public void click_Java_JDK() {
		WebElement java_jdk=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JDK']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_jdk);
		js.executeScript("arguments[0].click();", java_jdk);
	}
	
	public void click_Java_Applicationjava() {
		WebElement java_aj=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Applications of Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_aj);
		js.executeScript("arguments[0].click();", java_aj);
	}
	public void click_Java_Conclusion() {
		WebElement java_conclu=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Conclusion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_conclu);
		js.executeScript("arguments[0].click();", java_conclu);
	}
	
	// content of java download and install
	public void click_Java_Download_Install() {
		WebElement java=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Java download and installation']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java);
		js.executeScript("arguments[0].click();", java);
	}
	
	public void click_Java_Install() {
		WebElement java_ins=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Java Installation for Windows PC']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_ins);
		js.executeScript("arguments[0].click();", java_ins);
	}
	public void click_Java_Install_Linux() {
		WebElement java_ins_lx=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Java Installation for Linux']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_ins_lx);
		js.executeScript("arguments[0].click();", java_ins_lx);
	}
	
	public void click_Java_Install_Mac() {
		WebElement java_ins_mac=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Java Installation for macOS']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_ins_mac);
		js.executeScript("arguments[0].click();", java_ins_mac);
	}
	
	public void click_Java_IDE() {
		WebElement java_ide=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='IDE']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_ide);
		js.executeScript("arguments[0].click();", java_ide);
	}
	
	public void click_Java_HWProgramm() {
		WebElement java_hwp=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Hello World Program']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_hwp);
		js.executeScript("arguments[0].click();", java_hwp);
	}
	
	//content basics of java programming 
	
	public void click_Java_Basic_Program() {
		WebElement java_basic=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Basics of Java programming']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_basic);
		js.executeScript("arguments[0].click();", java_basic);
	}
	
	public void click_Java_Hellow_World() {
		WebElement java_hw=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Understanding the HelloWorld Program']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_hw);
		js.executeScript("arguments[0].click();", java_hw);
	}
	
	public void click_Java_Simple_Program() {
		WebElement java_simple=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Understanding the HelloWorld Program']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_simple);
		js.executeScript("arguments[0].click();", java_simple);
	}
	
	public void click_Java_Variables() {
		WebElement java_variable=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Variables']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_variable);
		js.executeScript("arguments[0].click();", java_variable);
	}
	
	public void click_Java_Keywords() {
		WebElement java_keyword=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Keywords']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_keyword);
		js.executeScript("arguments[0].click();", java_keyword);
	}
	
	public void click_Java_Data_Types() {
		WebElement java_datatype=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Datatypes']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_datatype);
		js.executeScript("arguments[0].click();", java_datatype);
	}
	
	public void click_Java_Operators() {
		WebElement java_operator=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Operators']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_operator);
		js.executeScript("arguments[0].click();", java_operator);
	}
	
	public void click_Java_Conditional_Statement() {
		WebElement java_condition=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Operators']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_condition);
		js.executeScript("arguments[0].click();", java_condition);
	}
	
	public void click_Java_IfElse_Statement() {
		WebElement java_ifelse=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='1. if else']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_ifelse);
		js.executeScript("arguments[0].click();", java_ifelse);
	}
	public void click_Java_Switch_Statement() {
		WebElement java_switch=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[@class='ez-toc-link ez-toc-heading-9']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_switch);
		js.executeScript("arguments[0].click();", java_switch);
	}
	public void click_Java_Loop_Statement() {
		WebElement java_loop=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Loops']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_loop);
		js.executeScript("arguments[0].click();", java_loop);
	}
	
	public void click_Java_For_Loop_Statement() {
		WebElement java_for=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='For loop']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_for);
		js.executeScript("arguments[0].click();", java_for);
	}
	
	public void click_Java_While_Loop_Statement() {
		WebElement java_for=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='While loop']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_for);
		js.executeScript("arguments[0].click();", java_for);
	}
	public void click_Java_DO_While_Loop_Statement() {
		WebElement java_dowhile=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Do while']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_dowhile);
		js.executeScript("arguments[0].click();", java_dowhile);
	}
	
	public void click_Java_Jump_Statement() {
		WebElement java_jump=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Jump Statements']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_jump);
		js.executeScript("arguments[0].click();", java_jump);
	}
	
	public void click_Java_Methods_Statement() {
		WebElement java_methods=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Methods']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_methods);
		js.executeScript("arguments[0].click();", java_methods);
	}
	
	public void click_Java_Function_Declare_Statement() {
		WebElement java_funcdec=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='1. Function declaration']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_funcdec);
		js.executeScript("arguments[0].click();", java_funcdec);
	}
	
	public void click_Java_Function_Definition_Statement() {
		WebElement java_funcdef=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='2. Function definition']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_funcdef);
		js.executeScript("arguments[0].click();", java_funcdef);
	}
	
	public void click_Java_Function_Definition_Call() {
		WebElement java_funccall=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='3. Function call']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_funccall);
		js.executeScript("arguments[0].click();", java_funccall);
	}
	
	public void click_Java_Method_Working() {
		WebElement java_mtdwrk=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Working of a method']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_mtdwrk);
		js.executeScript("arguments[0].click();", java_mtdwrk);
	}
	
	public void click_Java_Arrays() {
		WebElement java_array=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Arrays']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_array);
		js.executeScript("arguments[0].click();", java_array);
	}
	
	public void click_Java_For_Each_Loop() {
		WebElement java_foreach=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='For each loop']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_foreach);
		js.executeScript("arguments[0].click();", java_foreach);
	}
	
	public void click_Java_Class() {
		WebElement java_class=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Class']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_class);
		js.executeScript("arguments[0].click();", java_class);
	}
	
	public void click_Java_Object1() {
		WebElement java_object=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Object']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_object);
		js.executeScript("arguments[0].click();", java_object);
	}
	
	public void click_Java_Comment() {
		WebElement java_comment=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Comments in Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_comment);
		js.executeScript("arguments[0].click();", java_comment);
	}
	public void click_Java_Rules() {
		WebElement java_rules=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Rules for writing a Java program']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_rules);
		js.executeScript("arguments[0].click();", java_rules);
	}
	
	public void click_Java_Conclusion1() {
		WebElement java_conclu=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Conclusion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_conclu);
		js.executeScript("arguments[0].click();", java_conclu);
	}
	
	//object oriented programming content
	public void click_Java_Object_Oriented_Program() {
		WebElement java_oop=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='OOPS concepts']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_oop);
		js.executeScript("arguments[0].click();", java_oop);
	}
	public void click_Java_Constructor_Program() {
		WebElement java_constructor=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Constructors in Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_constructor);
		js.executeScript("arguments[0].click();", java_constructor);
	}
	
	public void click_Java_Data_Encapsulation_Program() {
		WebElement java_data=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Data Encapsulation']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_data);
		js.executeScript("arguments[0].click();", java_data);
	}
	
	public void click_Java_Inheritence_Program() {
		WebElement java_inherit=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Inheritance']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_inherit);
		js.executeScript("arguments[0].click();", java_inherit);
	}
	
	
	public void click_Java_Polymorphism_Program() {
		WebElement java_polymorphism=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Polymorphism']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_polymorphism);
		js.executeScript("arguments[0].click();", java_polymorphism);
	}
	
	public void click_Java_Abstruct_Program() {
		WebElement java_abstruct=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Abstraction']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_abstruct);
		js.executeScript("arguments[0].click();", java_abstruct);
	}
	
	public void click_Java_Interface_Program() {
		WebElement java_interface=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Interfaces']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_interface);
		js.executeScript("arguments[0].click();", java_interface);
	}
	
	//Java String handling program
	
	public void click_Java_String_Handling_Program() {
		WebElement java_string=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='String handling in Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_string);
		js.executeScript("arguments[0].click();", java_string);
	}
	
	public void click_Java_String_Literal_Program() {
		WebElement java_literal=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h3[normalize-space()='1. Using String Literal']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_literal);
		js.executeScript("arguments[0].click();", java_literal);
	}
	
	public void click_Java_String_Keyword_Program() {
		WebElement java_keyword=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//article[@id='post-2835']//h3[1]")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_keyword);
		js.executeScript("arguments[0].click();", java_keyword);
	}
	
	public void click_Java_Int_Length_Program() {
		WebElement java_length=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='int length()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_length);
		js.executeScript("arguments[0].click();", java_length);
	}
	
	public void click_Java_String_Int_CompareTo() {
		WebElement java_compare=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='int compareTo(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_compare);
		js.executeScript("arguments[0].click();", java_compare);
	}
	
	public void click_Java_String_Int_CompareTo_Ignorecase() {
		WebElement java_ignore=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='int compareToIgnoreCase(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_ignore);
		js.executeScript("arguments[0].click();", java_ignore);
	}
	
	public void click_Java_String_boolean_Equal() {
		WebElement java_boolean=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='boolean equals(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_boolean);
		js.executeScript("arguments[0].click();", java_boolean);
	}
	
	public void click_Java_String_boolean_Equal_Ignorecase() {
		WebElement java_boolean_ignore=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='boolean equalsIgnoreCase(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_boolean_ignore);
		js.executeScript("arguments[0].click();", java_boolean_ignore);
	}
	
	public void click_Java_String_Concate() {
		WebElement java_concate=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String concat(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_concate);
		js.executeScript("arguments[0].click();", java_concate);
	}
	
	public void click_Java_String_Uppercase() {
		WebElement java_upper=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String toUpperCase()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_upper);
		js.executeScript("arguments[0].click();", java_upper);
	}
	
	public void click_Java_String_Lowercase() {
		WebElement java_lower=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String toLowerCase()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_lower);
		js.executeScript("arguments[0].click();", java_lower);
	}
	
	public void click_Java_String_CharAt() {
		WebElement java_char=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='char charAt(int)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_char);
		js.executeScript("arguments[0].click();", java_char);
	}
	
	public void click_Java_String_Format() {
		WebElement java_format=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String format()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_format);
		js.executeScript("arguments[0].click();", java_format);
	}
	
	public void click_Java_String_Sub_String() {
		WebElement java_subs=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String substring()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_subs);
		js.executeScript("arguments[0].click();", java_subs);
	}
	
	public void click_Java_String_boolean_Contains() {
		WebElement java_contain=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='boolean contains(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_contain);
		js.executeScript("arguments[0].click();", java_contain);
	}
	
	public void click_Java_String_replace() {
		WebElement java_replace=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String replace(String1, String2)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_replace);
		js.executeScript("arguments[0].click();", java_replace);
	}
	
	public void click_Java_String_replace_First() {
		WebElement java_replace1=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String replaceFirst(string1, string2)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_replace1);
		js.executeScript("arguments[0].click();", java_replace1);
	}
	
	public void click_Java_String_replace_All() {
		WebElement java_replaceall=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String replaceAll()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_replaceall);
		js.executeScript("arguments[0].click();", java_replaceall);
	}
	
	public void click_Java_String_Int_Index() {
		WebElement java_index=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='int indexOf(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_index);
		js.executeScript("arguments[0].click();", java_index);
	}
	
	public void click_Java_String_trim() {
		WebElement java_trim=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String trim()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_trim);
		js.executeScript("arguments[0].click();", java_trim);
	}
	
	public void click_Java_String_Valueof() {
		WebElement java_value=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String valueOf()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_value);
		js.executeScript("arguments[0].click();", java_value);
	}
	
	public void click_Java_Boolean_Start_With() {
		WebElement java_start=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='boolean startsWith(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_start);
		js.executeScript("arguments[0].click();", java_start);
	}
	
	public void click_Java_Boolean_Ends_With() {
		WebElement java_end=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='boolean endsWith(String)']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_end);
		js.executeScript("arguments[0].click();", java_end);
	}
	
	public void click_Java_Int_Indexof() {
		WebElement java_intindex=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='int lastIndexOf()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_intindex);
		js.executeScript("arguments[0].click();", java_intindex);
	}
	
	public void click_Java_Int_Isempty() {
		WebElement java_intindex=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='boolean isEmpty()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_intindex);
		js.executeScript("arguments[0].click();", java_intindex);
	}
	
	public void click_Java_Int_Hashcode() {
		WebElement java_inthash=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='int hashCode()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_inthash);
		js.executeScript("arguments[0].click();", java_inthash);
	}
	
	public void click_Java_String_Split() {
		WebElement java_splite=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String[] split()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_splite);
		js.executeScript("arguments[0].click();", java_splite);
	}
	
	public void click_Java_String_Char_Array() {
		WebElement java_chararray=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='char[] toCharArray()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_chararray);
		js.executeScript("arguments[0].click();", java_chararray);
	}
	
	public void click_Java_String_To_String() {
		WebElement java_tostring=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String toString()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_tostring);
		js.executeScript("arguments[0].click();", java_tostring);
	}
	
	public void click_Java_String_Join() {
		WebElement java_join=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='String join()']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_join);
		js.executeScript("arguments[0].click();", java_join);
	}
	
	//java exception handling
	
	public void click_Java_Exception_Handle() {
		WebElement java_join=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Exception Handling in Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_join);
		js.executeScript("arguments[0].click();", java_join);
	}
	
	public void click_Java_Exception() {
		WebElement java_exception=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is an Exception in Java?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception);
		js.executeScript("arguments[0].click();", java_exception);
	}
	
	public void click_Java_Exception_Difference() {
		WebElement java_exception_diff=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Difference between Error and Exception']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_diff);
		js.executeScript("arguments[0].click();", java_exception_diff);
	}
	
	public void click_Java_Exception_Handling() {
		WebElement java_exception_handle=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is Exception handling in Java?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_handle);
		js.executeScript("arguments[0].click();", java_exception_handle);
	}
	
	public void click_Java_Exception_Types() {
		WebElement java_exception_types=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Types of Exceptions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_types);
		js.executeScript("arguments[0].click();", java_exception_types);
	}
	
	public void click_Java_Exception_Keywords() {
		WebElement java_exception_keyword=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Keywords']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_keyword);
		js.executeScript("arguments[0].click();", java_exception_keyword);
	}
	
	public void click_Java_Exception_Try_Block() {
		WebElement java_exception_try=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='The Try Block']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_try);
		js.executeScript("arguments[0].click();", java_exception_try);
	}
	
	public void click_Java_Exception_Catch_Block() {
		WebElement java_exception_catch=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='The Catch Block']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_catch);
		js.executeScript("arguments[0].click();", java_exception_catch);
	}
	
	public void click_Java_Exception_Finally_Block() {
		WebElement java_exception_finally=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Finally block']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_finally);
		js.executeScript("arguments[0].click();", java_exception_finally);
	}
	
	public void click_Java_Exception_Throw() {
		WebElement java_exception_throw=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Throw']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_throw);
		js.executeScript("arguments[0].click();", java_exception_throw);
	}
	
	public void click_Java_Exception_Throws() {
		WebElement java_exception_throws=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Throws']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_throws);
		js.executeScript("arguments[0].click();", java_exception_throws);
	}
	
	public void click_Java_Exception_User_Defined() {
		WebElement java_exception_used=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='User-defined Exceptions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_used);
		js.executeScript("arguments[0].click();", java_exception_used);
	}
	public void click_Java_Exception_Common() {
		WebElement java_exception_common=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Common Exceptions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_common);
		js.executeScript("arguments[0].click();", java_exception_common);
	}
	
	public void click_Java_Exception_Conclusion() {
		WebElement java_exception_conclusion=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Conclusion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_exception_conclusion);
		js.executeScript("arguments[0].click();", java_exception_conclusion);
	}
	
	//Java collection 
	public void click_Java_Collection() {
		WebElement java_collection=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Java Collection']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_collection);
		js.executeScript("arguments[0].click();", java_collection);
	}
	
	public void click_Java_Collection_Framework() {
		WebElement java_collection_frame=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is a collection and collection framework?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_collection_frame);
		js.executeScript("arguments[0].click();", java_collection_frame);
	}
	
	public void click_Java_Collection_Framework_Need() {
		WebElement java_collection_frame_need=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Why do we need a collection framework?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_collection_frame_need);
		js.executeScript("arguments[0].click();", java_collection_frame_need);
	}
	
	public void click_Java_Collection_Framework_Hierarchy() {
		WebElement java_collection_frame_hierarchy=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Java Collections Framework Hierarchy']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_collection_frame_hierarchy);
		js.executeScript("arguments[0].click();", java_collection_frame_hierarchy);
	}
	
	public void click_Java_Collection_Java() {
		WebElement java_collection_java=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Collections in Java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_collection_java);
		js.executeScript("arguments[0].click();", java_collection_java);
	}
	
	public void click_Java_Array_List() {
		WebElement java_array=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='ArrayList']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_array);
		js.executeScript("arguments[0].click();", java_array);
	}

	
	public void click_Java_Array_List_Print() {
		WebElement java_array_print=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Printing the ArrayList']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_array_print);
		js.executeScript("arguments[0].click();", java_array_print);
	}
	
	public void click_Java_Array_List_Hashmap() {
		WebElement java_array_hash=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HashMap']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_array_hash);
		js.executeScript("arguments[0].click();", java_array_hash);
	}
	
	public void click_Java_Array_List_Hashmap_Constructor() {
		WebElement java_array_hash_const=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Constructors of HashMap']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_array_hash_const);
		js.executeScript("arguments[0].click();", java_array_hash_const);
	}
	public void click_Java_Array_List_Hashmap_Constructor_Object() {
		WebElement java_array_hash_const_obj=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Creation of HashMap object']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_array_hash_const_obj);
		js.executeScript("arguments[0].click();", java_array_hash_const_obj);
	}
	
	public void click_Java_Array_List_Hashmap_Print_Iterate() {
		WebElement java_array_hash_prirate=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Printing and Iterating']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_array_hash_prirate);
		js.executeScript("arguments[0].click();", java_array_hash_prirate);
	}
	
	public void click_Java_Array_List_Conclusion() {
		WebElement java_array_conclu=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Conclusion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", java_array_conclu);
		js.executeScript("arguments[0].click();", java_array_conclu);
	}
	
}
