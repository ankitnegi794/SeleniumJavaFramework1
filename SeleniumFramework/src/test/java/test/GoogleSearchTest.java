package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.GoogleSearchPage;

public class GoogleSearchTest {
    public static void main(String[] args) {
    	
    	DesiredCapabilities caps = new DesiredCapabilities();
    	caps.setCapability("ignoreProtectedModeSettings", true);
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(caps);

        driver.get("https://google.com");

        driver.findElement(By.name("q")).sendKeys("ABCD");
        driver.findElement(By.name("q")).sendKeys(Keys.RETURN);
        
        

        
    }
}
