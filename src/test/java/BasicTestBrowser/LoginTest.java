package BasicTestBrowser;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
    WebDriver driver;

    @BeforeMethod
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

    }

    @Test

    public void testSuccessfulLogin(){
        WebElement usernameField =driver.findElement(By.id("user-name"));
        WebElement passwordField =driver.findElement(By.id("password"));
        WebElement loginButton= driver.findElement(By.id("login-button"));

        usernameField.sendKeys("Standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();


        WebElement inventoryHeader =driver.findElement(By.cssSelector(".title"));
        Assert.assertEquals(inventoryHeader.getText(),"PRODUCTS" , "Login failed : Product page not loaded.");
       // System.out.println("Login successful! URL:"+  currentUrl);
    }

    @AfterMethod
    public void teardown(){
        driver.quit();
    }
}
