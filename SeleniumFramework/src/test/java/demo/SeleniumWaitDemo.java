package demo;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumWaitDemo {
	
	public static void main(String[] args) {
		seleniumWaits();
	}
	public static void seleniumWaits() {
	 WebDriverManager.chromedriver().setup();
	 WebDriver driver = new ChromeDriver();
	// driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
	 //By default implicity waits for 250 MS
	 
	 driver.get("https://google.com");
	 driver.findElement(By.name("q")).sendKeys("Automation Step by Step");
	 driver.findElement(By.name("btnK")).sendKeys(Keys.RETURN);
	 
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
     WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.name("abcd")));
	 driver.findElement(By.name("abcd")).click();
	 
	 
	 driver.close();
	 driver.quit();
	
		
	}
	

}
