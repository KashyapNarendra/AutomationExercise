package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkreporter; // UI of the report
	public ExtentReports extent; // Populate common infomation into report
	public ExtentTest test; // Create test cases enntried in to the reports
	
	String repName;
 
	public void onStart(ITestContext testContext) {
		/*
		SimpleDateFormat dateFormate = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date date = new Date();
		String CurrentDateStamp = dateFormate.format(date);
		*/
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); // time stamp
		repName = "Test-Report-" + timeStamp + ".html"; // report name
		
		System.out.println("Test execution is started"); // print on console
		sparkreporter = new ExtentSparkReporter(".\\reports\\" + repName); // specify location of the report

		sparkreporter.config().setDocumentTitle("Automation Test Report");   // Title of the report
		sparkreporter.config().setReportName("Funntional Testinng");  // name of the report
		sparkreporter.config().setTheme(Theme.DARK);// set theme of the report

		extent = new ExtentReports();				// create object of ExtentReports
		extent.attachReporter(sparkreporter);		// attach the report to ExtentReports object
		
		extent.setSystemInfo("Application", "AutomationExcercise");
		extent.setSystemInfo("Commpute Name", "Windows Host");
		extent.setSystemInfo("Environment", "User Exceptance Test");
		extent.setSystemInfo("Module", "Login Module");
		extent.setSystemInfo("Tester Name", System.getProperty("user.name"));
		extent.setSystemInfo("QA", "QA Team");
		extent.setSystemInfo("os", "Windows 10");
		extent.setSystemInfo("Browser", "Chrome");
		
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operation System", os);
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser Name", browser);
		
		
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if (!includedGroups.isEmpty()) {
			extent.setSystemInfo("Included Groups", includedGroups.toString());
		}
	}
	

	public void onTestStart(ITestResult result) {
		System.out.println("Execution of testing is started ");

	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("Test is passed");
	
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getName() + "Test is passed:  " );

	}
	
	public void onTestFailure(ITestResult result) {
			
		System.out.println("Test execution is failed");
		
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		

		test.log(Status.FAIL, result.getName() + "Test is failed:  " );
		test.log(Status.INFO, result.getThrowable().getMessage() + "Test is failed because:  " );
		
		try {
			String imgPath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		} catch (IOException e1){
			
			e1.printStackTrace();
			
		}

	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("Test execution is skiped");
		
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());

		test.log(Status.SKIP, "Test is Skipped:  " + result.getName()   );
		test.log(Status.INFO, "Test is Skiped because:  " + result.getThrowable().getMessage()   );
	}

	
	public void onFinish(ITestContext context) {
		System.out.println("Test execution is finnished");
		extent.flush();
		
		String pathOfExtentReport = System.getProperty("user.dir")+ "\\reports\\" + repName;
		File extentReport = new File(pathOfExtentReport);

		try {
		Desktop.getDesktop().browse(extentReport.toURI());
		} catch(IOException e) {
		e.printStackTrace();
		}
		
		/*
		try {
			URL url = new URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);
			

			// Create the email message
			ImageHtmlEmail email = new ImageHtmlEmail();
			email.setDataSourceResolver(new DataSourceUrlResolver(url));
			email.setHostName("smtp.googlemail.com");
			email.setSmtpPort(465);
			email.setAuthenticator(new DefaultAuthenticator("pavanoltraining@gmail.com", "password"));
			email.setSSLOnConnect(true);
			email.setFrom("pavanoltraining@gmail.com"); //Sender
			email.setSubject("Test Results");
			email.setMsg("Please find Attached Report .... ");
			email.addTo("pavankumar.busyqa@gmail.com"); //Receiver
			email.attach(url, "extent report", "please check report ... ");
			email.send(); // send the email
		}
			catch(Exception e) {

			e.printStackTrace();
	}
	
	*/
	
	
	}

}
