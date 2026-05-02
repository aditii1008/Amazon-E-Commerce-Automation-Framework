package com.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class DemoTestNG {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions action;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.get("https://www.amazon.in/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        action = new Actions(driver);
    }

    @Test(priority = 1)
    public void Login() {
        WebElement signInHover = driver.findElement(By.xpath("//span[text()='Hello, sign in']"));
        action.moveToElement(signInHover).perform();

        WebElement signInButton = driver.findElement(By.xpath("//span[text()='Sign in']"));
        signInButton.click();

        WebElement phoneNo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='email' and @aria-label='Enter your mobile number or email']")));
        phoneNo.clear();
        phoneNo.sendKeys("9696978669");

        WebElement nextClick = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='submit']")));
        nextClick.click();

        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
        password.clear();
        password.sendKeys("Kanpur@12345");

        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='submit']")));
        submit.click();

        System.out.println("Sign In Successfully");
    }

    @Test(priority = 2)
    public void searchAndApplyFilters() {
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.sendKeys("Nike shoes for women");
        searchBox.submit();

        // Filter 1: Delivery (Get It in 2 Days)
        WebElement deliveryFilter = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Get It in 2 Days']")));
        deliveryFilter.click();

        // Filter 2: Brand = Nike
        WebElement nikeBrandFilter = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Nike']")));
        nikeBrandFilter.click();

        // Filter 3: Price Range Example
        WebElement priceFilter = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='₹1,000 – ₹5,000']")));
        priceFilter.click();

        // Validate filters applied
        List<WebElement> productTitles = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("span.a-text-normal")));
        Assert.assertTrue(productTitles.size() > 0, "No products found after filters!");

        for (WebElement title : productTitles) {
            Assert.assertTrue(title.getText().toLowerCase().contains("nike"),
                    "Non-Nike product found: " + title.getText());
        }

        System.out.println("Filters validated successfully");
    }

    @Test(priority = 3)
    public void addTwoProductsToWishlist() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String mainWindow = driver.getWindowHandle();

        // PRODUCT ONE
        WebElement productOne = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("(//img[@data-image-source-density='1'])[1]")));
        productOne.click();

        for (String tab : driver.getWindowHandles()) {
            if (!tab.equals(mainWindow)) {
                driver.switchTo().window(tab);
                break;
            }
        }

        WebElement wishlistBtn1 = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-wishlist-button-submit")));
        js.executeScript("arguments[0].scrollIntoView(true);", wishlistBtn1);
        wishlistBtn1.click();

        WebElement continueShopping = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-label='Continue shopping']")));
        continueShopping.click();

        driver.close();
        driver.switchTo().window(mainWindow);

        // PRODUCT TWO
        WebElement productTwo = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("(//img[@data-image-source-density='1'])[2]")));
        productTwo.click();

        for (String tab : driver.getWindowHandles()) {
            if (!tab.equals(mainWindow)) {
                driver.switchTo().window(tab);
                break;
            }
        }

        WebElement wishlistBtn2 = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-wishlist-button-submit")));
        js.executeScript("arguments[0].scrollIntoView(true);", wishlistBtn2);
        wishlistBtn2.click();

        WebElement viewList = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='View Your List']")));
        viewList.click();

        System.out.println("Both products added to wishlist");
    }

    @Test(priority = 4)
    public void wishlistIntegrityCheckAndMoveToCart() throws InterruptedException {
        List<WebElement> beforeItems = driver.findElements(By.xpath("//h2[@class='a-size-base']"));
        int beforeCount = beforeItems.size();
        Assert.assertTrue(beforeCount >= 2, "Wishlist should have at least 2 items");

        // Move first product to cart
        WebElement firstItemCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("(//input[@name='submit.add-to-cart'])[1]")));
        firstItemCartBtn.click();

        Thread.sleep(2000);

        List<WebElement> afterItems = driver.findElements(By.xpath("//h2[@class='a-size-base']"));
        int afterCount = afterItems.size();

        Assert.assertEquals(afterCount, beforeCount - 1, "Wishlist count mismatch after moving item to cart");
        System.out.println("Wishlist integrity maintained, one item moved to cart");
    }

    @Test(priority = 5)
    public void checkPincodeAvailability() {
        WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//img[@data-image-source-density='1'])[1]")));
        firstProduct.click();

        String mainWindow = driver.getWindowHandle();
        for (String tab : driver.getWindowHandles()) {
            if (!tab.equals(mainWindow)) {
                driver.switchTo().window(tab);
                break;
            }
        }

        WebElement pinInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("GLUXZipUpdateInput")));
        pinInput.clear();
        pinInput.sendKeys("110001"); // Example pincode

        WebElement applyBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-labelledby='GLUXZipUpdate-announce']")));
        applyBtn.click();

        WebElement pinLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("glow-ingress-line2")));
        Assert.assertTrue(pinLabel.getText().contains("122007"), "Pincode not applied properly!");

        System.out.println("Pincode availability validated");
    }

    @Test(priority = 6)
    public void proceedToCheckoutAndValidate() {
        WebElement cartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-cart-count-container")));
        cartBtn.click();

        wait.until(ExpectedConditions.titleContains("Shopping Cart"));

        List<WebElement> cartItems = driver.findElements(By.cssSelector(".sc-list-item-content"));
        Assert.assertTrue(cartItems.size() > 0, "Cart is empty, cannot proceed!");

        WebElement proceedToBuyBtn = wait.until(ExpectedConditions.elementToBeClickable(By.name("proceedToRetailCheckout")));
        proceedToBuyBtn.click();

        WebElement deliveryAddress = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Select a delivery address')]")));
        Assert.assertTrue(deliveryAddress.isDisplayed(), "Did not reach delivery address page.");

        System.out.println("Checkout details verified up to address page");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
