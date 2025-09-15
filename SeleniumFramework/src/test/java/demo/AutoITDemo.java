package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoITDemo {
    public static void main(String[] args) throws Exception {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://ps.uci.edu/~franklin/doc/file_upload.html");
        Thread.sleep(5000);

        // Locate the file input element (it's type="file")
        WebElement uploadButton = driver.findElement(By.name("userfile"));
        WebElement uploadButton2 = driver.findElement(By.xpath("//input[contains(@name,'userfile')]"));

        // Click on it – this should open the OS file chooser popup
        uploadButton.click();
        uploadButton2.click();
        System.out.println("Upload button clicked");

        // Keep browser open so you can see the popup
        Thread.sleep(10000);

        driver.quit();
    }
}
