package BasicTestBrowser;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BasicOperations {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver(). setup();
        driver = new ChromeDriver();
    }

    @Test
    public void testBrowserOperations(){
        driver.get("https://www.saucedemo.com/");
        String pageTitle =driver.getTitle();
        System.out.println("Page Title:  "+ pageTitle);

    }
    @AfterMethod
    public void tearDown(){
        driver.quit();
     }
}
