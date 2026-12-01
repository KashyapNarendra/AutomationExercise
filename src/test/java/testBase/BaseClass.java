package testBase;


import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	
	public static WebDriver driver;
	public Logger logger;
	public Properties prop;

	
	
	@BeforeClass (groups = {"Regression", "Sanity", "Master"})
	@Parameters({"os", "browser"})
	
	public void setup(String os, String br) throws IOException {
		
		logger = LogManager.getLogger(this.getClass());
		
		//loading config.properties file
		FileReader reader = new FileReader("./src/test/resources/config.properties");
		prop = new Properties();
		prop.load(reader); 
		
		switch (br.toLowerCase()) {
		case "chrome": driver = new ChromeDriver();	break;
		case "firefox": driver = new FirefoxDriver(); break;
		case "edge": driver = new EdgeDriver(); break;
		default:
			//throw new IllegalArgumentException("Browser not supported: " + br);
			System.out.println("Browser not supported: " + br); return;
			
	}
		
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(prop.getProperty("appURL"));
		logger.info("Navigated to Automation Exercise Website");
	}
	 
	public String randomString() {
		String randomstrings = RandomStringUtils.randomAlphabetic(5);	
		
		return randomstrings;

	}

	public String randomNumbers() {
		String randomNumber = RandomStringUtils.randomNumeric(10);
		return randomNumber;

	}
	
	
	
	@AfterClass (groups = {"Regression", "Sanity", "Master"})
	public void tearDown() {

		driver.close();
		logger.info("Browser Closed");
	
	
	
	}
	
	
	public String captureScreen(String tname) throws IOException {

String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname +"_"
		+ timeStamp + ".png"; 

		File targetFile=new File(targetFilePath);
 
		sourceFile.renameTo(targetFile);

		return targetFilePath;
		
	}
	

	}