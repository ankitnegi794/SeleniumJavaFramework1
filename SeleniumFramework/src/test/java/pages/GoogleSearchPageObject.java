package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class GoogleSearchPageObject {
	WebDriver driver=null ;
	
	By textbox_Search = By.id("APjFqb");
	By button_Search = By.xpath("/html/body/div[2]/div[4]/form/div[1]/div[1]/div[3]/center/input[1]");
	
	public GoogleSearchPageObject(WebDriver driver) {
		this.driver=driver;
	}
	
	public void setTextInSearchBox(String text) {
		driver.findElement(textbox_Search).sendKeys(text);
		
	}
	
	public void clickSearchButton() {
		driver.findElement(button_Search).sendKeys(Keys.RETURN);
	}

}
