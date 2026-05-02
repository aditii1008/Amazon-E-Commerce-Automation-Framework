package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DriverFactory {
    public static WebDriver driver;

    public static WebDriver getDriver(){
        if(driver == null) {
            ChromeOptions co = new ChromeOptions();
            co.addArguments("--start-maximized");
            co.addArguments("--inPrivate");
            driver = new ChromeDriver(co);
        }
        return driver;
    }

    public static void quitDriver(){
        if(driver!=null){
            driver.quit();
        }
    }



}
