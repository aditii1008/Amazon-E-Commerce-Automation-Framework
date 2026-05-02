package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.util.List;

public class AddToCart {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//button[@aria-label='Expand Account and Lists']")
    private WebElement dropdown;

    @FindBy(xpath = "//span[text()='Your Wish List']/ancestor::a")
    private WebElement wishlist;

    @FindBy(xpath = "//a[@class='a-button-text a-text-center']")
    private List<WebElement> wishlistItems;

    @FindBy(xpath = "//span[text()='View Cart']")
    private WebElement viewCart;


    public AddToCart(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void addToCart(){
        dropdown.click();
        wishlist.click();

        Assert.assertTrue(wishlistItems.size() >= 2, "Wishlist should contain at least 2 items");
        wishlistItems.get(0).click();

        viewCart.click();
    }

}
