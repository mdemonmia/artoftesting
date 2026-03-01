package com.example.new_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Jmeter_Tutorial {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	
	public Jmeter_Tutorial(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.js=(JavascriptExecutor) driver;	
	}
	
	public void click_perform() {
		WebElement click_perf=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//li[@id='menu-item-99']//a[@href='#'][normalize-space()='Performance']//span[@role='presentation']//span[@class='gp-icon icon-arrow']//*[name()='svg']")));
		try {
			new Actions(driver).moveToElement(click_perf).perform();
		} catch (Exception e) {
			// TODO: handle exception
		}
		try {
			click_perf.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", click_perf);
		}
		
		WebElement jmeter=wait.until(ExpectedConditions.visibilityOfElementLocated(By
				.xpath("//li[@id='menu-item-605']//a[normalize-space()='JMeter Tutorial']")));
		try {
			jmeter.click();
		} catch (Exception e) {
			js.executeScript("arguments[0].click();", jmeter);
		}
	}
	
	//What is JMeter? 
	public void click_wiJmeter() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is JMeter?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	
	public void click_Jmeter() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is JMeter?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	
	public void click_Jmeterwi() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='What is JMeter?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	
	public void click_Jmeter_type() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Types of applications that can be tested by JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	
	public void click_Jmeter_type1() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='Types of applications that can be tested by JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	
	public void click_Jmeter_advantage() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Advantages of JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	public void click_Jmeter_advantage1() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='Advantages of JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	
	public void click_Jmeter_Limitations() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Limitations of JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}
	public void click_Jmeter_Limitations1() {
		WebElement jmeter=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='Limitations of JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter);
		js.executeScript("arguments[0].click();", jmeter);
	}

	
	//JMeter Download and Installation 
	
	public void click_Jmeter_Down_Install() {
		WebElement jmeter_down_inst=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JMeter Download and Installation']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_down_inst);
		js.executeScript("arguments[0].click();", jmeter_down_inst);
	}
	
	public void click_Jmeter_Down_Win() {
		WebElement jmeter_down_win=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Install JMeter on Windows']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_down_win);
		js.executeScript("arguments[0].click();", jmeter_down_win);
	}
	
	public void click_Jmeter_Down_Lin() {
		WebElement jmeter_down_lin=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Install JMeter on Linux machines']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_down_lin);
		js.executeScript("arguments[0].click();", jmeter_down_lin);
	}
	
	public void click_Jmeter_Down_Mac() {
		WebElement jmeter_down_mac=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Install JMeter on Mac']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_down_mac);
		js.executeScript("arguments[0].click();", jmeter_down_mac);
	}
	
	public void click_Jmeter_Down_Tutorial() {
		WebElement jmeter_down_tuto=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'That’s all we have in this post, please share it w')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_down_tuto);
		js.executeScript("arguments[0].click();", jmeter_down_tuto);
	}
	
	//Test Plan in JMeter 
	public void click_Jmeter_Test_Plan() {
		WebElement jmeter_test_plan=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Test Plan in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_plan);
		js.executeScript("arguments[0].click();", jmeter_test_plan);
	}
	
	public void click_Jmeter_Test_Planwi() {
		WebElement jmeter_test_plan=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is a Test Plan?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_plan);
		js.executeScript("arguments[0].click();", jmeter_test_plan);
	}
	
	public void click_Jmeter_Test_Plan_Elements() {
		WebElement jmeter_test_plan=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Some of the commonly used Test Plan Elements-']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_plan);
		js.executeScript("arguments[0].click();", jmeter_test_plan);
	}
	
	//Thread Group
	public void click_Jmeter_Thread_Group() {
		WebElement jmeter_thread=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Thread Group']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_thread);
		js.executeScript("arguments[0].click();", jmeter_thread);
	}
	
	public void click_Jmeter_Thread_Group_test() {
		WebElement jmeter_thread_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Thread Group']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_thread_test);
		js.executeScript("arguments[0].click();", jmeter_thread_test);
	}
	
	public void click_Jmeter_Thread_Group_properties() {
		WebElement jmeter_thread_prop=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Thread Group Properties']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_thread_prop);
		js.executeScript("arguments[0].click();", jmeter_thread_prop);
	}
	
	public void click_Jmeter_Thread_Group_Tutorial() {
		WebElement jmeter_thread_tutorial=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[@title='Complete JMeter tutorial ']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_thread_tutorial);
		js.executeScript("arguments[0].click();", jmeter_thread_tutorial);
	}
	
	//Samplers
	public void click_Jmeter_Sampler() {
		WebElement jmeter_sampler=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Samplers']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_sampler);
		js.executeScript("arguments[0].click();", jmeter_sampler);
	}
	
	public void click_Jmeter_Sampler1() {
		WebElement jmeter_sampler=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='Samplers']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_sampler);
		js.executeScript("arguments[0].click();", jmeter_sampler);
	}
	
	
	//Logic Controllers
	public void click_Jmeter_Logic_Controller() {
		WebElement jmeter_lc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Logic Controllers']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_lc);
		js.executeScript("arguments[0].click();", jmeter_lc);
	}
	
	public void click_Jmeter_Logic_Controller_test() {
		WebElement jmeter_lc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Logic Controllers']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_lc);
		js.executeScript("arguments[0].click();", jmeter_lc);
	}
	public void click_Jmeter_Logic_Controller_need() {
		WebElement jmeter_need=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Why do we need Logic Controllers?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_need);
		js.executeScript("arguments[0].click();", jmeter_need);
	}
	
	public void click_Jmeter_Critical_Section_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Critical Section Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Foreach_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='ForEach Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	
	public void click_Jmeter_If_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='If Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Include_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Include Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	public void click_Jmeter_Interleave_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Interleave Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Loop_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Loop Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}

	public void click_Jmeter_Module_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Module Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Once_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Once Only Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	public void click_Jmeter_Random_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Random Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Random_order_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Random Order Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	public void click_Jmeter_Recording_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Recording Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Runtime_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Runtime Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Simple_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Simple Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Switch_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Switch Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Throughput_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Throughput Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_Transaction_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Transaction Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	public void click_Jmeter_While_Controller() {
		WebElement jmeter_csc=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='While Controller']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_csc);
		js.executeScript("arguments[0].click();", jmeter_csc);
	}
	
	//Listeners
	public void click_Jmeter_Listeners() {
		WebElement jmeter_listeners=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Listeners']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_listeners);
		js.executeScript("arguments[0].click();", jmeter_listeners);
	}
	
	public void click_Jmeter_Listeners_test() {
		WebElement jmeter_listeners=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What are Listeners in JMeter?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_listeners);
		js.executeScript("arguments[0].click();", jmeter_listeners);
	}
	
	public void click_Jmeter_Listeners_Different() {
		WebElement jmeter_diff=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Different Listeners Provided by JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_diff);
		js.executeScript("arguments[0].click();", jmeter_diff);
	}
	public void click_Jmeter_Aggregate_Different() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Aggregate Graph']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Aggregate_Report() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Aggregate Report']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Assertion_Result() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Assertion Results']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_BackEnd_Listeners() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Backend Listener']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_BeanShell_Listeners() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='BeanShell Listener']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_BSF_Listeners() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='BSF Listener']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Comparison_Assertion() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Comparison Assertion Visualizer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Generate_Summary_Results() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Generate Summary Results']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Graph_Results() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Graph Results']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_JSR223_Results() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JSR223 Listener']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Mailer_Visualizer() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Mailer Visualizer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Monitor_Results() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Monitor Results']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Response_Time_Graph() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Response Time Graph']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Save_Response() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Save Response to a file']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Sample_Data_Writer() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Simple Data Writer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_Summary_Report() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Summary Report']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_View_Results_Tree() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='View Results Tree']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	public void click_Jmeter_View_Results_Table() {
		WebElement jmeter_agg=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='View Results in Table']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_agg);
		js.executeScript("arguments[0].click();", jmeter_agg);
	}
	
	//Timers
	public void click_Jmeter_Timers() {
		WebElement jmeter_timers=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Timers']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers);
		js.executeScript("arguments[0].click();", jmeter_timers);
	}
	
	public void click_Jmeter_Timers_test() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What are Timers?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_Provide() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Timers provided in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_Const() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Constant Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_Uniform_Random() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Uniform Random Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_Constant_Throughput() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Constant Throughput Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_Beanshell() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='BeanShell Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_BSF() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='BSF Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_Gaussian() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Gaussian Random Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	
	public void click_Jmeter_Timers_Synchronizing() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Synchronizing Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_Poisson_Random() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Poisson Random Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	public void click_Jmeter_Timers_JSR223() {
		WebElement jmeter_timers_test=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JSR223 Timer']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_timers_test);
		js.executeScript("arguments[0].click();", jmeter_timers_test);
	}
	
	//Assertion
	public void click_Jmeter_Assertions() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Assertions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_test() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What are Assertions?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_Need() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Why do we need assertions?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_Provided() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Assertions provided in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_Response() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Response Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_HTML() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HTML Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_Size() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Size Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_Compare() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Compare Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_BSF() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='BSF Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_Duration() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Duration Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_XML() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='XML Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_XML_Schema() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='XML Schema Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_XPath() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='XPath Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_MD5HEX() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='MD5Hex Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	public void click_Jmeter_Assertions_Simme() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='SMIME Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	
	public void click_Jmeter_Assertions_JSR223() {
		WebElement jmeter_asser=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JSR223 Assertion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_asser);
		js.executeScript("arguments[0].click();", jmeter_asser);
	}
	
	//Config Element
	public void click_Jmeter_Config_Element() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Config Element']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_test() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What are Config Elements in JMeter?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	
	public void click_Jmeter_Config_Element_Provided() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Config Elements provided in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_CSV() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='CSV Data Set Config']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_HTTP_Cache_Manager() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HTTP Cache Manager']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_HTTP_Cookie_Manager() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HTTP Cookie Manager']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_User_Defined() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='User Defined Variables']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_Random() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Random Variable']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_Counter() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Counter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_JDBC() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JDBC Connection Configuration']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_FTP() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='FTP Request Defaults']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	public void click_Jmeter_Config_Element_DNS() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='DNS Cache Manager']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_HTTP_Authorization() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HTTP Authorization Manager']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_HTTP_Request() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HTTP Request Defaults']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_HTTP_Header_Manager() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HTTP Header Manager']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	public void click_Jmeter_Config_Element_Java_Request() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Java Request Defaults']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_Keystore_Configuration() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Keystore Configuration']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	
	public void click_Jmeter_Config_Element_Login_Config() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Login Config Element']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	public void click_Jmeter_Config_Element_LDAP_Request() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='LDAP Request Defaults']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_LDAP_Extended_Request() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='LDAP Extended Request Defaults']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_TCP_Sampler_Config() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='TCP Sampler Config']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Config_Element_Simple_Config_Element() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Simple Config Element']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	//Pre Processor
	
	public void click_Jmeter_Pre_Processor() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Pre Processors']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Pre_Processor_test() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What are Pre Processors in JMeter?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Pre_Processor_Provided() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Pre Processors provided in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	public void click_Jmeter_Pre_Processor_Beanshell() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='BeanShell PreProcessor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Pre_Processor_HTML_Link_Parser() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HTML Link Parser']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Pre_Processor_HTTP_Url() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='HTTP URL Re-writing Modifier']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Pre_Processor_JSR223() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JSR223 PreProcessor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Pre_Processor_JDBC() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JDBC PreProcessor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Pre_Processor_RegEX_User() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='RegEx User Parameters']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	public void click_Jmeter_Pre_Processor_User_Parameter() {
		WebElement jmeter_config=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='User Parameters']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_config);
		js.executeScript("arguments[0].click();", jmeter_config);
	}
	
	//Post Processors
	public void click_Jmeter_Post_Processor() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Post Processors']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_test() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What are Post Processors in JMeter?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_Types() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Different Types of Post Processors in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_Regular_Expression() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Regular Expression Extractor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_Beanshell() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='BeanShell PostProcessor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_CSS_JQuery_Extractor() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='CSS/JQuery Extractor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_XPath_Extractor() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='XPath Extractor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_Debug() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Debug PostProcessor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_JSR223() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JSR223 PostProcessor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_JDBC() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JDBC PostProcessor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	
	public void click_Jmeter_Post_Processor_Json_Path() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JSON Path PostProcessor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	public void click_Jmeter_Post_Processor_Result_Status() {
		WebElement jmeter_post=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Result Status Action Handler']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_post);
		js.executeScript("arguments[0].click();", jmeter_post);
	}
	
	//Performance Testing of Web Applications using JMeter
	
	public void Perf_Test_Website() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Performance Testing of Websites']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Pre_Requisite() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Pre-requisites for a Performance Tests']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Step() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'Steps involved in creating a Performance Tests Scr')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Create_Script() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Creation of a Test Script Skeleton']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Create_HTTP_Request() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Creation or recording of HTTP Requests']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Adding_Timers() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Adding Timers']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Adding_Listeners() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Adding Listeners']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Dry_Run() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Dry run the test']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Config_Schedule() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Configure and schedule the load test']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Run_Analyse() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Run and analyze the test']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	public void Perf_Test_Website_Conclusion() {
		WebElement jmeter_test_website=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Conclusion']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_website);
		js.executeScript("arguments[0].click();", jmeter_test_website);
	}
	
	//Record and Playback jmeter
	public void Perf_Test_Website_record() {
		WebElement jmeter_test_record=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Record and Playback in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_record);
		js.executeScript("arguments[0].click();", jmeter_test_record);
	}
	
	public void Perf_Test_Website_record_test() {
		WebElement jmeter_test_record=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h2[normalize-space()='Recording in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_record);
		js.executeScript("arguments[0].click();", jmeter_test_record);
	}
	
	//Parameterization in JMeter
	public void Perf_Test_Website_Parameterize() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Parameterization in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	public void Perf_Test_Website_Parameterize_Required() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is Parameterization and why it is required?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	
	public void Perf_Test_Website_Parameterize_Example() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Parameterization example using JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	
	//CoRelation in Jmeter
	public void Perf_Test_Website_Corelation() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Correlation in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	public void Perf_Test_Website_Corelation_required() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is correlation and why it is required?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	
	public void Perf_Test_Website_Corelation_Regular_Expression() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='A brief insight to regular expressions']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	
	public void Perf_Test_Website_Corelation_Regular_Expression_Extractor() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Regular Expression Extractor']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	
	
	//Rest API Testing using JMeter 
	public void Perf_Test_Website_Rest_API_Testing() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Rest API Testing using JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	
	public void Perf_Test_Website_Rest_API_Testing_test() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h1[normalize-space()='API Testing using JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	
	public void Perf_Test_Website_Rest_API_Testing_steps() {
		WebElement jmeter_test_param=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h3[normalize-space()='Steps for Scripting a Rest API in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_param);
		js.executeScript("arguments[0].click();", jmeter_test_param);
	}
	
	//SOAP Web Service testing using JMeter 
	public void Perf_Test_Website_SOAP_Web() {
		WebElement jmeter_test_soap=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='SOAP Web Service testing using JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_soap);
		js.executeScript("arguments[0].click();", jmeter_test_soap);
	}
	public void Perf_Test_Website_RPC_Request() {
		WebElement jmeter_test_soap=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='SOAP/XML-RPC Request']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_soap);
		js.executeScript("arguments[0].click();", jmeter_test_soap);
	}
	
	public void Perf_Test_Website_SOAP_Step() {
		WebElement jmeter_test_soap=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Steps to test a SOAP Web service using JMeter-']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_soap);
		js.executeScript("arguments[0].click();", jmeter_test_soap);
	}
	
	//Database Performance testing using JMeter 
	public void Perf_Test_Website_Database_Performance() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Database Performance testing using JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_Database_Performance_Server() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'Pre-requisites for a Database Server Performance T')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_Database_Performance_Step() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Steps to Load Test a Database']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_Database_Performance_Thread_Group() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='1. Add Thread Group and configure']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_Database_Performance_Element_Add() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'2. Add Element – JDBC Connection Configuration')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_Database_Performance_Sampler_Add() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'3. Add Sampler – JDBC Request')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	public void Perf_Test_Website_Database_Performance_Listener_Add() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='4. Add Listeners']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_Database_Performance_Run_Analyze() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='5. Run and analyze the test']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	//FTP Server Performance testing using JMeter 
	
	public void Perf_Test_Website_FTP_Server_Performance() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='FTP Server Performance testing using JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_FTP_Server_Performance_Step() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Steps to Load Test an FTP Server']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	public void Perf_Test_Website_FTP_Server_Performance_Thread_Group() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='1. Add Thread Group and configure']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_FTP_Server_Performance_Config_Element() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'2. Add the Config Element – FTP Request Defaults')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_FTP_Server_Performance_Add_Element() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'3. Add the Sampler – FTP Requests')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_FTP_Server_Performance_Add_Listeners() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='4. Add Listeners']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Website_FTP_Server_Performance_Run_Analyze() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='5. Run and analyze the test']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	//JMeter Result Analysis 
	public void Perf_Test_Jmeter_Result_Analysis() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='JMeter Result Analysis']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	public void Perf_Test_Jmeter_Result_Analysis_test() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h1[normalize-space()='JMeter Result Analysis']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Jmeter_Result_Analysis_Label() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Label']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	
	public void Perf_Test_Jmeter_Result_Analysis_Sample() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='# Samples']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Jmeter_Result_Analysis_Average() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Average']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Jmeter_Result_Analysis_Median() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Median']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Jmeter_Result_Analysis_Line() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='90% Line']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Jmeter_Result_Analysis_Min() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Min']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	public void Perf_Test_Jmeter_Result_Analysis_Max() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Max']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Jmeter_Result_Analysis_Error() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Error %']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	public void Perf_Test_Jmeter_Result_Analysis_Throughput() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Throughput']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	public void Perf_Test_Jmeter_Result_Analysis_KB() {
		WebElement jmeter_test_db=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='KB/sec']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_db);
		js.executeScript("arguments[0].click();", jmeter_test_db);
	}
	
	//Distributed load testing in jmeter
	public void Perf_Test_Distributed_Load_Testing() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Distributed load testing in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	public void Perf_Test_Distributed_Testing() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What is distributed testing?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	public void Perf_Test_Distributed_Testing_Required() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Why it is required?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	public void Perf_Test_Distributed_Testing_Option() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='What other options do we have?']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	public void Perf_Test_Distributed_Testing_Jmeter() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Distributed Load Testing using JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	//BeanShell Scripting in JMeter
	public void Perf_Test_Beanshell_Scripting() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='BeanShell Scripting in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	public void Perf_Test_Beanshell_Scripting_Example() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h3[normalize-space()='BeanShell Scripting in JMeter example']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	//Handling File Upload in Jmeter
	public void Perf_Test_Handling_File_Upload() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Handling File Upload in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	public void Perf_Test_Handling_File_Upload_test() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//h3[normalize-space()='Handling File Upload in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	//Running JUnit Tests in JMeter
	public void Perf_Test_Running_Junit_Test() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Running JUnit Tests in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	public void Perf_Test_Running_Junit_Steps() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Steps to integrate JMeter with JUnit']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	public void Perf_Test_Running_Junit_Create() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Creating a JUnit Test Project']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	public void Perf_Test_Running_Junit_Sample() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='SampleJUnitTest.java']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	public void Perf_Test_Running_Junit_Creating_Jar() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Creating Jar for the JUnit Project']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	public void Perf_Test_Running_Junit_Putting_Jar() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[contains(text(),'Putting Jar in JMeter’s lib/junit directory')]")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	public void Perf_Test_Running_Junit_Test_Jmeter() {
		WebElement jmeter_test_dl=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Running JUnit tests in JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_dl);
		js.executeScript("arguments[0].click();", jmeter_test_dl);
	}
	
	//Open-source Performance testing tools
	
	public void Perf_Test_Open_Source_Performance_Tools() {
		WebElement jmeter_test_tools=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//strong[normalize-space()='Open-source Performance testing tools']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_tools);
		js.executeScript("arguments[0].click();", jmeter_test_tools);
	}
	
	public void Perf_Test_Open_Source_Performance_Tools_Jmeter() {
		WebElement jmeter_test_tools=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JMeter']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_tools);
		js.executeScript("arguments[0].click();", jmeter_test_tools);
	}
	
	public void Perf_Test_Open_Source_Performance_Tools_Grinder() {
		WebElement jmeter_test_tools=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='The Grinder']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_tools);
		js.executeScript("arguments[0].click();", jmeter_test_tools);
	}
	
	public void Perf_Test_Open_Source_Performance_Tools_Gatling() {
		WebElement jmeter_test_tools=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='Gatling']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_tools);
		js.executeScript("arguments[0].click();", jmeter_test_tools);
	}
	
	public void Perf_Test_Open_Source_Performance_Tools_JCrawler() {
		WebElement jmeter_test_tools=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='JCrawler']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_tools);
		js.executeScript("arguments[0].click();", jmeter_test_tools);
	}
	
	public void Perf_Test_Open_Source_Performance_Tools_OpenWebLoad() {
		WebElement jmeter_test_tools=wait.until(ExpectedConditions.elementToBeClickable(By
				.xpath("//a[normalize-space()='OpenWebLoad']")));
		js.executeScript("arguments[0].scrollIntoView(true);", jmeter_test_tools);
		js.executeScript("arguments[0].click();", jmeter_test_tools);
	}
	
	
}
