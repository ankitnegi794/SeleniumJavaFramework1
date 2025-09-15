package demo;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FluentWaitDemo {
    
    private WebDriver driver;

    @Test
    public void test() {
        // Setup ChromeDriver automatically using WebDriverManager
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Navigate to the OrangeHRM login page
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Create FluentWait instance
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))       // Maximum time to wait
                .pollingEvery(Duration.ofSeconds(2))       // How frequently to check
                .ignoring(NoSuchElementException.class);   // Ignore this exception during polling

        // Wait until the username field is visible
        WebElement usernameField = wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .visibilityOfElementLocated(By.name("username"))
        );

        // Enter username
        usernameField.sendKeys("Admin");

        // Enter password
        driver.findElement(By.name("password")).sendKeys("admin123");

        // Click on login button (using relative XPath for better reliability)
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Close the browser
        driver.quit();

        System.out.println("Test Completed Successfully!");
    }
}
