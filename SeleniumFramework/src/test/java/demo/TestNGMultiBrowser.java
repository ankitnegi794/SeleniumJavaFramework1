package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGMultiBrowser {
    WebDriver driver = null;

    @Parameters("browserName")
    @BeforeTest
    public void setup(String browserName) {
        System.out.println("Browser name is: " + browserName);
        System.out.println("Thread id:"+Thread.currentThread().threadId());

        if (browserName.equalsIgnoreCase("Chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        } else if (browserName.equalsIgnoreCase("Firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();

        } else if (browserName.equalsIgnoreCase("Edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();

        } else {
            throw new IllegalArgumentException("Invalid browser name! Please pass Chrome, Firefox, or Edge.");
        }

        driver.manage().window().maximize();
    }

    @Test
    public void test1() throws Exception {
        driver.get("https://www.google.com"); // fixed missing :
        Thread.sleep(4000);
    }

    @AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
        System.out.println("Test Completed Successfully");
    }
}
