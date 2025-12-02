package org.dwsapps.genericlibrary;

import org.dwsapps.pagerepository.BookPage;
import org.dwsapps.pagerepository.ComputerAccessories;
import org.dwsapps.pagerepository.ComputerDesktop;
import org.dwsapps.pagerepository.ComputerNotebook;
import org.dwsapps.pagerepository.LoginPage;
import org.dwsapps.pagerepository.WelcomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BasicConfig extends WebDriverLibrary{
	
	public WelcomePage wpobj;
	public LoginPage lpobj;
	public PropertiesLibrary plib;
	public ExcelLibrary excellib;
	public ExtentReports report;
	public ExtentSparkReporter spark;
	public ExtentTest test;
	public BookPage bpobj;
	public ComputerDesktop cdobj;
	public ComputerNotebook cnobj;
	public ComputerAccessories caobj;
	public SoftAssert assertobj;
	
		@Parameters({"url", "browser"})
		@BeforeClass
		public void browserSetup(String url, String browser) 
		{
			
			//open the browser
			openBrowser(browser);
			
			
			maximizeBrowser();
			waitStatement();
			navigateToApp(url);
			
			Reporter.log("Browser Setup Success", true);
		
		}
		
		@BeforeMethod
		public void login() {
			
			excellib=new ExcelLibrary(); 
			
			plib = new PropertiesLibrary();
			
			waitStatement();
			
			wpobj = new WelcomePage(driver);
			clickOnElement(wpobj.getloginlink());
			
			
			lpobj = new LoginPage(driver);
			
			enterDataOnElement(lpobj.getEmailTextField(), plib.readData("email"));
			enterDataOnElement(lpobj.getPasswordTextField(), plib.readData("Password"));
			clickOnElement(lpobj.getLoginButton());
			
			
			Reporter.log("Login success", true);
			
			bpobj=new BookPage(driver);
			cdobj =new ComputerDesktop(driver);
			cnobj=new ComputerNotebook(driver);
			caobj=new ComputerAccessories(driver);
			assertobj=new SoftAssert();
		}
		
		@BeforeTest
		public void ReportSetup() {
			
			//create the spark report
			spark=new ExtentSparkReporter("./AdvanceReport/index.html");
			
			//configure the spark report information
			spark.config().setDocumentTitle("regression Testing for the swag labs");
			spark.config().setReportName("regression suite");
			spark.config().setTheme(Theme.STANDARD);
			
			//create the extent report
			report=new ExtentReports();
			
			//attach the spark report and extent report
			
			report.attachReporter(spark);
			
			//configure the system information in extent report
			report.setSystemInfo("DeviceName", "huju");
			report.setSystemInfo("OperatingSystem", "windows 11");
		    report.setSystemInfo("Browser", "Chrome");
		    report.setSystemInfo("DrowserVersion", "chrome-138.8");
		}
		
		
		@AfterTest
		public void ReportTerminate() {
			//flush the report information
			report.flush();
		}
		
		@AfterMethod
		public void logout() {
			
			waitStatement();
			
			wpobj = new WelcomePage(driver);
			clickOnElement(wpobj.getlogoutlink());
			
			Reporter.log("Logout success", true);
		}
		
		@AfterClass
		public void browserTerminate() {
			closeBrowser();
			Reporter.log("Browser Terminate Success", true);
		}
		
		
	

	}
