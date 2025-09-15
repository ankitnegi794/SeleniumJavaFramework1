package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExtentReportBasicDemo {
	
    private static WebDriver driver=null;
    

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExtentSparkReporter spark  = new ExtentSparkReporter("extent-report.html");
		ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);
        ExtentTest test = extent.createTest("Google Search Test").assignAuthor("Ankit").assignCategory("Regression").assignDevice("Chrome");
        
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        test.info("Browser launched successfully");
        
        driver.get("https://www.google.com");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("ABCD");
        test.pass("Entered text 'ABCD' into search box");

        searchBox.submit();
        test.pass("Submitted the search form");
        
        extent.flush();

	}

}
