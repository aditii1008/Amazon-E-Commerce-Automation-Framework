package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class SearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")
    private WebElement searchTab;

    @FindBy(xpath = "//input[@id='nav-search-submit-button']")
    private WebElement searchBtn;

    @FindBy(xpath = "//div[@data-component-type='s-search-result']")
    private List<WebElement> results = new ArrayList<>();

    public SearchPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }


    public void search(){
        searchTab.sendKeys("Headphones");
        searchBtn.click();
        Assert.assertTrue(results.size() >= 2, "Atleast two items should be visible after search");
    }


}
