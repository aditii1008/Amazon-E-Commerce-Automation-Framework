package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Wishlist {

    private String parentWindow;

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions action;

    @FindBy(xpath = "//input[@id='add-to-wishlist-button-submit']")
    private WebElement addWishlist;

    @FindBy(xpath = "//button[@data-action='a-popover-close']")
    private WebElement wishlistClose;

    @FindBy(xpath = "//div[@data-component-type='s-search-result']")
    private List<WebElement> results = new ArrayList<>();

    @FindBy(xpath = "(//a[@target='_blank'])[1]")
    private WebElement res1;

    @FindBy(xpath = "(//a[@target='_blank'])[5]")
    private WebElement res2;

    public Wishlist(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
        action = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    public void wishList() {

        parentWindow = driver.getWindowHandle();

        res1.click();
        addToWishList();

        res2.click();
        addToWishList();
    }

    private void addToWishList(){
        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        addWishlist.click();
        wishlistClose.click();
        driver.close();
        driver.switchTo().window(parentWindow);
    }

}