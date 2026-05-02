package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Buy {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@name='proceedToRetailCheckout']")
    private WebElement proceedToBuy;

    @FindBy(xpath = "//input[@data-testid='secondary-continue-button']")
    private WebElement deliverToThisAddress;


    public Buy(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void buy(){
        proceedToBuy.click();

        deliverToThisAddress.click();
    }
}
