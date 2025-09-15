package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.GoogleSearchPageObject;

public class GoogleSearchPageTest {
private static WebDriver driver = null;
	public static void main(String[] args) {
		
		googleSearchTest();
		


	}
	public static void googleSearchTest() {
		 WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();
	        GoogleSearchPageObject searchObj = new GoogleSearchPageObject(driver);
	        driver.get("https://www.google.com/");
	        searchObj.setTextInSearchBox("Foam roller Cobblestone Design");
	        searchObj.clickSearchButton();
	       
	}

}
