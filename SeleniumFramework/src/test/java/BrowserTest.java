import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserTest {

    public static void main(String[] args) {
        
    	//String projectPath = System.getProperty("user.dir");
    
        //System.setProperty("webdriver.gecko.driver", projectPath+"\\drivers\\geckodriver.exe");

       //WebDriver driver = new FirefoxDriver();
    	
       WebDriverManager.chromedriver().browserVersion("2.36").setup();
       WebDriver driver = new ChromeDriver();
       driver.get("https://www.selenium.dev/");
       //driver.close();
       //driver.quit();
    }
}
