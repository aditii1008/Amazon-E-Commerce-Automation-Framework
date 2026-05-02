package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	private WebDriver driver;
	private WebDriverWait wait;
	
	@FindBy(xpath = "(//a[@data-nav-role='signin'])[1]")
    private WebElement signIn;

    @FindBy(xpath = "//input[@type='email']")
    private WebElement mobile;

    @FindBy(xpath = "//input[@aria-labelledby='continue-announce']")
    private WebElement continueBtn;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement pass;

    @FindBy(xpath = "//input[@id='signInSubmit']")
    private WebElement signInBtn;

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void signIn() {
        signIn.click();
    }

    public void login() {
        mobile.sendKeys("9696978669");
        continueBtn.click();
        pass = driver.findElement(By.xpath("//input[@type='password']"));
        pass.sendKeys("Kanpur@12345");
        signInBtn.click();
    }
	

}
