package BasicTestBrowser;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LocatorStrategiesTest {
    WebDriver driver;

    @BeforeMethod
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.get("https://demoqa.com/text-box");
    }

    @Test


    public void testLocator(){
        //1. By ID
        WebElement fullName= driver.findElement(By.id("userName"));
        fullName.sendKeys("Test User");
        System.out.println("Located by ID");

        //2. By CSS

        WebElement email = driver.findElement(By.cssSelector("input#userEmail"));
        email.sendKeys("testuser@gmail.com");
        System.out.println("Locator by CSS Selector");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
