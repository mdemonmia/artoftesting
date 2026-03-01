package com.example.new_project.testcase;

import org.testng.annotations.Test;

import com.example.new_project.BaseTest;
import com.example.new_project.Jmeter_Tutorial;

public class Jmeter_Tutorial_Testcase extends BaseTest{
  @Test(priority=1)
  public void wiJmeter_click() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_wiJmeter();
	  JT.click_Jmeter();
	  JT.click_Jmeterwi();
	  JT.click_Jmeter_type();
	  JT.click_Jmeter_type1();
	  JT.click_Jmeter_advantage();
	  JT.click_Jmeter_advantage1();
	  JT.click_Jmeter_Limitations();
	  JT.click_Jmeter_Limitations1();
  }
  
  @Test(priority=2)
  public void Jmeter_Download_Install_click() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Down_Install();
	  JT.click_Jmeter_Down_Win();
	  JT.click_Jmeter_Down_Lin();
	  JT.click_Jmeter_Down_Mac();
	  JT.click_Jmeter_Down_Tutorial();
	 
  }
  
  @Test(priority=3)
  public void Jmeter_Test_Plan() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Test_Plan();
	  JT.click_Jmeter_Test_Planwi();
	  JT.click_Jmeter_Test_Plan_Elements();
	 
  }
  
  @Test(priority=4)
  public void Jmeter_Thread_Group() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Thread_Group();
	  JT.click_Jmeter_Thread_Group_test();
	  JT.click_Jmeter_Thread_Group_properties();
	  JT.click_Jmeter_Thread_Group_Tutorial();
	 
  }
  
  @Test(priority=5)
  public void Jmeter_Sampler() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Sampler();
	  JT.click_Jmeter_Sampler1();
  }
  
  @Test(priority=6)
  public void Jmeter_Logic_Controller() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Logic_Controller();
	  JT.click_Jmeter_Logic_Controller_test();
	  JT.click_Jmeter_Logic_Controller_need();
	  JT.click_Jmeter_Critical_Section_Controller();
	  JT.click_Jmeter_Foreach_Controller();
	  JT.click_Jmeter_If_Controller();
	  JT.click_Jmeter_Include_Controller();
	  JT.click_Jmeter_Interleave_Controller();
	  JT.click_Jmeter_Loop_Controller();
	  JT.click_Jmeter_Module_Controller();
	  JT.click_Jmeter_Once_Controller();
	  JT.click_Jmeter_Random_Controller();
	  JT.click_Jmeter_Random_order_Controller();
	  JT.click_Jmeter_Recording_Controller();
	  JT.click_Jmeter_Runtime_Controller();
	  JT.click_Jmeter_Simple_Controller();
	  JT.click_Jmeter_Switch_Controller();
	  JT.click_Jmeter_Throughput_Controller();
	  JT.click_Jmeter_Transaction_Controller();
	  JT.click_Jmeter_While_Controller();
  }
  
  @Test(priority=7)
  public void Jmeter_Listeners() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Listeners();
	  JT.click_Jmeter_Listeners_test();
	  JT.click_Jmeter_Listeners_Different();
	  JT.click_Jmeter_Aggregate_Different();
	  JT.click_Jmeter_Aggregate_Report();
	  JT.click_Jmeter_Assertion_Result();
	  JT.click_Jmeter_BackEnd_Listeners();
	  JT.click_Jmeter_BeanShell_Listeners();
	  JT.click_Jmeter_BSF_Listeners();
	  JT.click_Jmeter_Comparison_Assertion();
	  JT.click_Jmeter_Generate_Summary_Results();
	  JT.click_Jmeter_Graph_Results();
	  JT.click_Jmeter_JSR223_Results();
	  JT.click_Jmeter_Mailer_Visualizer();
	  JT.click_Jmeter_Monitor_Results();
	  JT.click_Jmeter_Response_Time_Graph();
	  JT.click_Jmeter_Save_Response();
	  JT.click_Jmeter_Sample_Data_Writer();
	  JT.click_Jmeter_Summary_Report();
	  JT.click_Jmeter_View_Results_Tree();
	  JT.click_Jmeter_View_Results_Table();
  }
  
  @Test(priority=8)
  public void Jmeter_Timers() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Timers();
	  JT.click_Jmeter_Timers_test();
	  JT.click_Jmeter_Timers_Provide();
	  JT.click_Jmeter_Timers_Const();
	  JT.click_Jmeter_Timers_Uniform_Random();
	  JT.click_Jmeter_Timers_Constant_Throughput();
	  JT.click_Jmeter_Timers_Beanshell();
	  JT.click_Jmeter_Timers_BSF();
	  JT.click_Jmeter_Timers_Gaussian();
	  JT.click_Jmeter_Timers_Synchronizing();
	  JT.click_Jmeter_Timers_Poisson_Random();
	  JT.click_Jmeter_Timers_JSR223();
	  
  }
  
  @Test(priority=9)
  public void Jmeter_Assertions() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Assertions();
	  JT.click_Jmeter_Assertions_test();
	  JT.click_Jmeter_Assertions_Need();
	  JT.click_Jmeter_Assertions_Provided();
	  JT.click_Jmeter_Assertions_Response();
	  JT.click_Jmeter_Assertions_Size();
	  JT.click_Jmeter_Assertions_Compare();
	  JT.click_Jmeter_Assertions_BSF();
	  JT.click_Jmeter_Assertions_Duration();
	  JT.click_Jmeter_Assertions_XML();
	  JT.click_Jmeter_Assertions_XML_Schema();
	  JT.click_Jmeter_Assertions_XPath();
	  JT.click_Jmeter_Assertions_MD5HEX();
	  JT.click_Jmeter_Assertions_Simme();
	  JT.click_Jmeter_Assertions_JSR223();
  }
  
  
  @Test(priority=10)
  public void Jmeter_Config_Element() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Config_Element();
	  JT.click_Jmeter_Config_Element_test();
	  JT.click_Jmeter_Config_Element_Provided();
	  JT.click_Jmeter_Config_Element_CSV();
	  JT.click_Jmeter_Config_Element_HTTP_Cache_Manager();
	  JT.click_Jmeter_Config_Element_HTTP_Cookie_Manager();
	  JT.click_Jmeter_Config_Element_User_Defined();
	  JT.click_Jmeter_Config_Element_Random();
	  JT.click_Jmeter_Config_Element_Counter();
	  JT.click_Jmeter_Config_Element_JDBC();
	  JT.click_Jmeter_Config_Element_FTP();
	  JT.click_Jmeter_Config_Element_DNS();
	  JT.click_Jmeter_Config_Element_HTTP_Authorization();
	  JT.click_Jmeter_Config_Element_HTTP_Request();
	  JT.click_Jmeter_Config_Element_HTTP_Header_Manager();
	  JT.click_Jmeter_Config_Element_Java_Request();
	  JT.click_Jmeter_Config_Element_Keystore_Configuration();
	  JT.click_Jmeter_Config_Element_Login_Config();
	  JT.click_Jmeter_Config_Element_LDAP_Request();
	  JT.click_Jmeter_Config_Element_LDAP_Extended_Request();
	  JT.click_Jmeter_Config_Element_TCP_Sampler_Config();
	  JT.click_Jmeter_Config_Element_Simple_Config_Element();
  }
  
  @Test(priority=11)
  public void Jmeter_Pre_Processor() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Pre_Processor();
	  JT.click_Jmeter_Pre_Processor_test();
	  JT.click_Jmeter_Pre_Processor_Provided();
	  JT.click_Jmeter_Pre_Processor_Beanshell();
	  JT.click_Jmeter_Pre_Processor_HTML_Link_Parser();
	  JT.click_Jmeter_Pre_Processor_HTTP_Url();
	  JT.click_Jmeter_Pre_Processor_JSR223();
	  JT.click_Jmeter_Pre_Processor_JDBC();
	  JT.click_Jmeter_Pre_Processor_RegEX_User();
	  JT.click_Jmeter_Pre_Processor_User_Parameter();
	  
  }
  
  @Test(priority=12)
  public void Jmeter_Post_Processor() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.click_Jmeter_Post_Processor();
	  JT.click_Jmeter_Post_Processor_test();
	  JT.click_Jmeter_Post_Processor_Types();
	  JT.click_Jmeter_Post_Processor_Regular_Expression();
	  JT.click_Jmeter_Post_Processor_Beanshell();
	  JT.click_Jmeter_Post_Processor_CSS_JQuery_Extractor();
	  JT.click_Jmeter_Post_Processor_XPath_Extractor();
	  JT.click_Jmeter_Post_Processor_Debug();
	  JT.click_Jmeter_Post_Processor_JSR223();
	  JT.click_Jmeter_Post_Processor_JDBC();
	  JT.click_Jmeter_Post_Processor_Json_Path();
	  JT.click_Jmeter_Post_Processor_Result_Status();
	  
  }
  
  
  @Test(priority=13)
  public void Jmeter_Performance_Test_Website() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Website();
	  JT.Perf_Test_Website_Pre_Requisite();
	  JT.Perf_Test_Website_Step();
	  JT.Perf_Test_Website_Create_Script();
	  JT.Perf_Test_Website_Create_HTTP_Request();
	  JT.Perf_Test_Website_Adding_Timers();
	  JT.Perf_Test_Website_Adding_Listeners();
	  JT.Perf_Test_Website_Dry_Run();
	  JT.Perf_Test_Website_Config_Schedule();
	  JT.Perf_Test_Website_Run_Analyse();
	  JT.Perf_Test_Website_Conclusion();
	  
  }
  
  @Test(priority=14)
  public void Jmeter_Performance_Test_Website_Record() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Website_record();
	  JT.Perf_Test_Website_record_test();
  }
  
  @Test(priority=15)
  public void Jmeter_Performance_Test_Website_Parameter() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Website_Parameterize();
	  JT.Perf_Test_Website_Parameterize_Required();
	  JT.Perf_Test_Website_Parameterize_Example();
  }
  
  @Test(priority=16)
  public void Jmeter_Performance_Test_Website_Corelation() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Website_Corelation();
	  JT.Perf_Test_Website_Corelation_required();
	  JT.Perf_Test_Website_Corelation_Regular_Expression();
	  JT.Perf_Test_Website_Corelation_Regular_Expression_Extractor();
  }
  
  @Test(priority=17)
  public void Jmeter_Performance_Test_Website_Rest_API() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Website_Rest_API_Testing();
	  JT.Perf_Test_Website_Rest_API_Testing_test();
	  JT.Perf_Test_Website_Rest_API_Testing_steps();
	 
  }
  
  @Test(priority=18)
  public void Jmeter_Performance_Test_Website_Soap_Web() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Website_SOAP_Web();
	  JT.Perf_Test_Website_RPC_Request();
	  JT.Perf_Test_Website_SOAP_Step();
	 
  }
  
  @Test(priority=19)
  public void Jmeter_Performance_Test_Website_Database_Performance() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Website_Database_Performance();
	  JT.Perf_Test_Website_Database_Performance_Server();
	  JT.Perf_Test_Website_Database_Performance_Step();
	  JT.Perf_Test_Website_Database_Performance_Thread_Group();
	  JT.Perf_Test_Website_Database_Performance_Element_Add();
	  JT.Perf_Test_Website_Database_Performance_Sampler_Add();
	  JT.Perf_Test_Website_Database_Performance_Listener_Add();
	  JT.Perf_Test_Website_Database_Performance_Run_Analyze();
	 
  }
  
  @Test(priority=20)
  public void Jmeter_Performance_Test_Website_FTP_Server_Performance() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Website_FTP_Server_Performance();
	  JT.Perf_Test_Website_FTP_Server_Performance_Step();
	  JT.Perf_Test_Website_FTP_Server_Performance_Thread_Group();
	  JT.Perf_Test_Website_FTP_Server_Performance_Config_Element();
	  JT.Perf_Test_Website_FTP_Server_Performance_Add_Element();
	  JT.Perf_Test_Website_FTP_Server_Performance_Add_Listeners();
	  JT.Perf_Test_Website_FTP_Server_Performance_Run_Analyze();
	 
  }
  
  @Test(priority=21)
  public void Jmeter_Performance_Test_Jmeter_Result_Analysis() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Jmeter_Result_Analysis();
	  JT.Perf_Test_Jmeter_Result_Analysis_test();
	  JT.Perf_Test_Jmeter_Result_Analysis_Label();
	  JT.Perf_Test_Jmeter_Result_Analysis_Sample();
	  JT.Perf_Test_Jmeter_Result_Analysis_Average();
	  JT.Perf_Test_Jmeter_Result_Analysis_Median();
	  JT.Perf_Test_Jmeter_Result_Analysis_Line();
	  JT.Perf_Test_Jmeter_Result_Analysis_Min();
	  JT.Perf_Test_Jmeter_Result_Analysis_Max();
	  JT.Perf_Test_Jmeter_Result_Analysis_Error();
	  JT.Perf_Test_Jmeter_Result_Analysis_Throughput();
	  JT.Perf_Test_Jmeter_Result_Analysis_KB();
	 
  }
  
  @Test(priority=22)
  public void Jmeter_Performance_Test_Distributed_Load_Testing() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Distributed_Load_Testing();
	  JT.Perf_Test_Distributed_Testing();
	  JT.Perf_Test_Distributed_Testing_Required();
	  JT.Perf_Test_Distributed_Testing_Option();
	  JT.Perf_Test_Distributed_Testing_Jmeter();
	 
  }
  
  @Test(priority=23)
  public void Jmeter_Performance_Test_Beanshell_Scripting() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Beanshell_Scripting();
	  JT.Perf_Test_Beanshell_Scripting_Example();
	 
  }
  
  @Test(priority=24)
  public void Jmeter_Performance_Test_Handling_File_Upload() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Handling_File_Upload();
	  JT.Perf_Test_Handling_File_Upload_test();
	 
  }
  
  @Test(priority=25)
  public void Jmeter_Performance_Test_Running_Junit_Test() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Running_Junit_Test();
	  JT.Perf_Test_Running_Junit_Steps();
	  JT.Perf_Test_Running_Junit_Create();
	  JT.Perf_Test_Running_Junit_Sample();
	  JT.Perf_Test_Running_Junit_Creating_Jar();
	  JT.Perf_Test_Running_Junit_Putting_Jar();
	  JT.Perf_Test_Running_Junit_Test_Jmeter();
	 
  }
  
  @Test(priority=26)
  public void Jmeter_Performance_Test_Open_Source() {
	  driver.get("https://artoftesting.com/jmeter-tutorial");
	  Jmeter_Tutorial JT=new Jmeter_Tutorial(driver);
	  JT.click_perform();
	  JT.Perf_Test_Open_Source_Performance_Tools();
	  JT.Perf_Test_Open_Source_Performance_Tools_Jmeter();
	  JT.Perf_Test_Open_Source_Performance_Tools_Grinder();
	  JT.Perf_Test_Open_Source_Performance_Tools_Gatling();
	  JT.Perf_Test_Open_Source_Performance_Tools_JCrawler();
	  JT.Perf_Test_Open_Source_Performance_Tools_OpenWebLoad();
	 
  }
  
  
}
