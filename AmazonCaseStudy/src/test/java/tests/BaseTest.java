package tests;

import core.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions action;


    @BeforeClass
    public void setUp() {
        driver = DriverFactory.getDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        action = new Actions(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    }

    @AfterClass
    public void tearDown() {
        
    }


}
