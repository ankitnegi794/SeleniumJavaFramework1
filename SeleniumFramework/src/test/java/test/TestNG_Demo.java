package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNG_Demo {

    WebDriver driver;

    @BeforeTest
    public void setUp() {
        // WebDriverManager will download & set up the correct driver automatically
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testGoogleSearch() {
        driver.get("https://www.google.com");

        // Find search box and type "ABCD"
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("ABCD");

        // Submit the form
        searchBox.submit();
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Test completed successfully");
        }
    }
}
