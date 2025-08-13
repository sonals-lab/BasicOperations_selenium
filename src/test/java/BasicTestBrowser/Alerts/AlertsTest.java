package BasicTestBrowser.Alerts;


import BasicTestBrowser.Base.BaseTest;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AlertsTest extends BaseTest {
    @Test(priority = 1)

    public void testSimpleAlert(){
        driver.get("https://demoqa.com/alerts");
        driver.findElement(By.id("alertButton")).click();
        Alert simpleAlert =driver.switchTo().alert();
        String alertText =simpleAlert.getText();
        Assert.assertEquals(alertText, "You clicked a button");
        simpleAlert.accept();
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Test(priority = 2)

    public void testTimerAlert(){
        driver.get("https://demoqa.com/alerts");

    }
}