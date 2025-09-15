package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleSearchPage {

    // 1. Create WebDriver instance
    WebDriver driver;

    // 2. Constructor (initialize driver)
    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    // 3. Locators (using By class)
    By searchBox = By.name("q");
    By searchButton = By.name("btnK");

    // 4. Page actions
    public void enterSearchText(String text) {
        driver.findElement(searchBox).sendKeys(text);
    }

    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }
}
