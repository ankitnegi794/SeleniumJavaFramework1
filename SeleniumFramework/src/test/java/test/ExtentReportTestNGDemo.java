package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExtentReportTestNGDemo {
	ExtentSparkReporter spark;
	ExtentReports extent;
	WebDriver driver;

	@BeforeSuite
	public void setUp() {
		spark  = new ExtentSparkReporter("extent-report.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);
		
		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
	}

	@Test
	public void test1() {
		ExtentTest test = extent.createTest("Google Search Test").assignAuthor("Ankit").assignCategory("Regression").assignDevice("Chrome");
		test.log(Status.INFO, "This step shows usage of log");
		test.info("This step shows usage of info(details)");
		test.fail("details");
	}

	@AfterSuite
	public void tearDown() {
		extent.flush();
	}

}
