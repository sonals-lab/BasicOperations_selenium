package BasicTestBrowser;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class DropdownHandlingTest {
    WebDriver driver;
    String url = "https://demoqa.com/select-menu";

    @BeforeMethod
    public void setUp() {
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    @Test
    public void testDropdownSelections() {
        // 1. Test Old Style Select Menu
        String selectedColor = selectFromOldStyleDropdown("Green");
        assertEquals(selectedColor, "Green", "Verify Green is selected");

        // 2. Test Standard Multi-Select
        selectFromMultiSelectDropdown("Volvo");
        boolean isVolvoSelected = isOptionSelectedInMultiSelect("Volvo");
        assertTrue(isVolvoSelected, "Verify Volvo is selected");
    }

    private String selectFromOldStyleDropdown(String optionText) {
        WebElement oldStyleDropdown = driver.findElement(By.id("oldSelectMenu"));
        Select select = new Select(oldStyleDropdown);
        select.selectByVisibleText(optionText);
        return select.getFirstSelectedOption().getText();
    }

    private void selectFromMultiSelectDropdown(String optionText) {
        WebElement multiSelectDropdown = driver.findElement(By.id("cars"));
        Select select = new Select(multiSelectDropdown);
        select.selectByVisibleText(optionText);
    }

    private boolean isOptionSelectedInMultiSelect(String optionText) {
        WebElement multiSelectDropdown = driver.findElement(By.id("cars"));
        Select select = new Select(multiSelectDropdown);
        return select.getAllSelectedOptions()
                .stream()
                .anyMatch(option -> option.getText().equals(optionText));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}