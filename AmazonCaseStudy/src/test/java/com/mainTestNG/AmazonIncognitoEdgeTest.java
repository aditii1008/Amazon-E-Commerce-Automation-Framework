package com.mainTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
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
import java.util.Set;
import java.util.concurrent.TimeoutException;

public class AmazonIncognitoEdgeTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions action;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        // Set Chrome options for incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");

        // Initialize driver
        driver = new ChromeDriver(options);
        driver.get("https://www.amazon.in/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        Actions action = new Actions(driver);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void Login() {

        WebElement signInHover = driver.findElement(By.xpath("//span[text()='Hello, sign in']"));
        Actions action = new Actions(driver);
        action.moveToElement(signInHover).perform();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement signInButton = driver.findElement(By.xpath("//span[text()='Sign in']"));
        signInButton.click();



        WebElement phoneNo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email' and @aria-label='Enter your mobile number or email']")));
        phoneNo.clear();
        phoneNo.sendKeys("9696978669");

        WebElement NextClick = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='submit']")));
        NextClick.click();

        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
        password.clear();
        password.sendKeys("Kanpur@12345");

        WebElement Submit = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='submit']")));
        Submit.click();
        System.out.println("Sign In Successfully");





    }
    @Test(priority = 2)
    public void search() throws InterruptedException {
        // Wait before starting search to ensure login and MFA are done
        Thread.sleep(800);
 
        // Search input (original locator)
        driver.findElement(By.xpath("//input[@class='nav-input nav-progressive-attribute']")).sendKeys("Noise Cancelling Headphones");
 
        // Search button (original locator)
        driver.findElement(By.xpath("//span[@class='nav-search-submit-text nav-sprite nav-progressive-attribute']")).click();
 
        System.out.println("Search executed successfully.");
    }
    
    @Test(priority = 3)
    public void filters() throws InterruptedException {
        WebElement getItTomorrow = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(), 'Get It')]")));
        getItTomorrow.click();

//        List<WebElement> deliveryOptions = wait.until(
//                ExpectedConditions.visibilityOfAllElementsLocatedBy(
//                        By.xpath("//span[contains(text(),'Get It')]")
//                )
//        );
    //
//        if (!deliveryOptions.isEmpty()) {
//            WebElement clickableParent = deliveryOptions.get(0)
//                    .findElement(By.xpath("./ancestor::div[contains(@class,'clickable-class')]"));
//            clickableParent.click();
//        } else {
//            System.out.println("No delivery options available");
//        }

        WebElement minSlider = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("p_36/range-slider_slider-item_lower-bound-slider")));

        WebElement maxSlider = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("p_36/range-slider_slider-item_upper-bound-slider")));

        int sliderMax = Integer.parseInt(maxSlider.getAttribute("max"));
        int sliderMin = Integer.parseInt(minSlider.getAttribute("min"));

        int desiredMinPrice = 5000;
        int desiredMaxPrice = 8000;

        int pageMaxPrice = 44000;

        int targetMinValue = (int) ((desiredMinPrice * sliderMax * 4.0) / pageMaxPrice);
        int targetMaxValue = (int) ((desiredMaxPrice * sliderMax * 3.0) / pageMaxPrice);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input'));",
                minSlider, targetMinValue);

        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input'));",
                maxSlider, targetMaxValue);

        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@aria-label='Go - Submit price range']")).click();

//        WebElement applySonyFilter = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//a[@aria-label='Apply the filter boAt to narrow results']")));
//        applySonyFilter.click();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> brandFilters = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//ul[@id='filter-p_123']//a[contains(@class,'s-navigation-item')]")
                )
        );

        for (WebElement brand : brandFilters) {
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", brand);
                wait.until(ExpectedConditions.elementToBeClickable(brand));
                brand.click();
                break;
            } catch (Exception e) {
                continue;
            }
        }

//        WebElement fourStars = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//span[contains(text(), '& Up')]")));
//        fourStars.click();
    //
//        WebElement wirelessFilter = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//a[@aria-label='Apply the filter Wireless to narrow results']")));
//        wirelessFilter.click();
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @Test(priority = 4)
    
    public void addTwoProductsToWishlist() throws InterruptedException {
    	Thread.sleep(1500);
        String parentWindow = driver.getWindowHandle();
        
        // First item
        WebElement res1 = driver.findElement(By.xpath("(//a[@target='_blank'])[1]"));
        res1.click();
        
        // Switch to new tab
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@id='add-to-wishlist-button-submit']")).click();
        Thread.sleep(1500);
        
        WebElement wishListClose = driver.findElement(By.xpath("//button[@data-action='a-popover-close']"));
        wishListClose.click();
        
        driver.close(); // Close first product tab
        driver.switchTo().window(parentWindow); // Back to main tab
        Thread.sleep(1500);
        
        // Second item
        WebElement res2 = driver.findElement(By.xpath("(//a[@target='_blank'])[9]")); // keep same locator
        res2.click();
        
        // Switch to new tab
        allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        
        Thread.sleep(1500);
        driver.findElement(By.xpath("//input[@id='add-to-wishlist-button-submit']")).click();
        Thread.sleep(1500);
        
        WebElement wishListClose2 = driver.findElement(By.xpath("//button[@data-action='a-popover-close']"));
        wishListClose2.click();
        
        driver.close(); // Close second product tab
        driver.switchTo().window(parentWindow); // Back to main tab
        Thread.sleep(2000);
    }
    	
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//
//        // Store main window
//        String mainWindow = driver.getWindowHandle();
//        WebElement productOne=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@data-cy='title-recipe'])[2]")));
//        productOne.click();
//      
//      
//        for (String tab : driver.getWindowHandles()) {
//            driver.switchTo().window(tab);
//        }
//      
//      
//        js.executeScript("window.scrollBy(0, 1000);");
//      
//      
//        WebElement wishlistBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-wishlist-button-submit")));
//        wishlistBtn.click();
//      
//        WebElement continueShopping= driver.findElement(By.xpath("//input[@aria-label='Continue shopping']"));
//        continueShopping.click();
//      
//        driver.close();
//      
//      
//     driver.switchTo().window(mainWindow);
//      
//     WebElement productTwo= driver.findElement(By.xpath("(//div[@data-cy='title-recipe'])[1]"));
//     productTwo.click();
//      
//     for (String tab : driver.getWindowHandles()) {
//         driver.switchTo().window(tab);
//     }
//      
//      
//     js.executeScript("window.scrollBy(0, 1000);");
//      
//      
//     wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//     try {
//         // Wait for popup to appear
//         wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='Add to Wish List']")));
//         System.out.println("✅ Wishlist popup appeared successfully!");
//
//         // Now wait for and click "View Your List"
//         WebElement viewListBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='View Your List']")));
//         viewListBtn.click();
//
//     } catch (StaleElementReferenceException e) {
//         System.out.println("Stale element encountered, retrying...");
//
//         // Re-locate the element after the DOM refresh
//         WebElement viewListBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='View Your List']")));
//         viewListBtn.click();
//     }
//     catch (TimeoutException e) {
//    	    System.out.println("⚠️ Wishlist popup not visible in time, refreshing and retrying...");
//
//    	    // Retry after refresh (optional safeguard)
//    	    driver.navigate().refresh();
//    	    wait.until(ExpectedConditions.visibilityOfElementLocated(
//    	        By.xpath("//a[normalize-space()='View Your List']")
//    	    )).click();
//    	}
     

    

//    public void addtowishlist() throws InterruptedException {
//    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//        //Click the product to open its details page
//        WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//span[contains(text(),'Womens W Run Defy Running')]")));
//        productLink.click();
//        
//     // Step 1: Click on Add to Wish List dropdown button
//        WebElement addToWishlistBtn = wait.until(
//            ExpectedConditions.elementToBeClickable(
//                By.xpath("//input[@id='add-to-wishlist-button-submit']")
//            )
//        );
//        addToWishlistBtn.click();
//        System.out.println("Clicked Add to Wish List button");
//        // Step 2: Click on "Shopping List"
//        WebElement shoppingListOption = wait.until(ExpectedConditions
//                .elementToBeClickable(By.xpath("//span[text()='Shopping List']")));
//        shoppingListOption.click();
//        System.out.println("Clicked Shopping List option");
//
//        // Step 3: Wait for confirmation popup (Amazon shows "Added to Shopping List")
//        WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//span[contains(text(),'One item added to')]")
//        ));
//        System.out.println("Confirmation: " + confirmation.getText());
    @Test(priority = 5)
    public void addProductFromWishlistToCart() throws InterruptedException {
    	WebElement dropdown = driver.findElement(By.xpath("//button[@aria-label='Expand Account and Lists']"));
       	dropdown.click();
       		WebElement wishlist = driver.findElement(By.xpath("//span[text()='Your Wish List']/ancestor::a"));
       	wishlist.click();
       	
       	Thread.sleep(2500);
    	    WebElement addToCartBtn = wait.until(
    	        ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text() , 'Add to Cart')]"))
    	    );
    	    addToCartBtn.click();
     
    	    System.out.println("Item moved from wishlist to cart");
    	    WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='nav-cart-count nav-progressive-attribute nav-progressive-content nav-cart-1']")));
              ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cartIcon);        
              cartIcon.click();
//    	WebElement dropdown = driver.findElement(By.xpath("//button[@aria-label='Expand Account and Lists']"));
//    	dropdown.click();
//    	
//    	
//
//    	WebElement wishlist = driver.findElement(By.xpath("//span[text()='Your Wish List']/ancestor::a"));
//    	wishlist.click();
//    	
//    	Thread.sleep(5000);
//        List<WebElement> wishlistItems = driver.findElements(By.xpath("//a[@class='a-button-text a-text-center']"));
//        Assert.assertTrue(wishlistItems.size() >= 2, "Wishlist should contain at least 2 items");
//        wishlistItems.get(0).click();
//        Thread.sleep(1000);
//
//        //Ye wali line pta nhi work kr rhii h ya nhii
//        WebElement viewCart = driver.findElement(By.xpath("//span[text()='View Cart']"));
//        viewCart.click();

//    	Thread.sleep(2000);
//    	
//    	// Click on "Add to Cart" button for the first product in Wishlist
//    	WebElement addToCartBtn = wait.until(
//    	        ExpectedConditions.elementToBeClickable(
//    	                By.xpath("(//input[@name='submit.addToCart'])[1]") 
//    	        )
//    	);
//    	addToCartBtn.click();
//
//    	
//
//    	// Go to cart
//    	WebElement cartBtn = wait.until(
//    	        ExpectedConditions.elementToBeClickable(By.id("nav-cart-count-container"))
//    	);
//    	cartBtn.click();
//
//    	// Verify Cart page
//    	wait.until(ExpectedConditions.titleContains("Shopping Cart"));
//
//    	// Simple assertion: ensure at least 1 active item is present in cart
//    	Assert.assertTrue(
//    	        driver.findElements(By.xpath("//div[@data-name='Active Items']")).size() > 0,
//    	        "Product not found in cart!"
//    	);
//
//    	System.out.println("Product successfully added from Wishlist to Cart");


        
    	
    }
    @Test(priority = 6)
    public void proceedToBuy() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Click the Cart button
        WebElement cartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("nav-cart"))
        );
        cartBtn.click();

        // Wait until Shopping Cart page loads
        wait.until(ExpectedConditions.titleContains("Shopping Cart"));

        // Click on "Proceed to Buy" button
        WebElement proceedToBuyBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.name("proceedToRetailCheckout"))
        );
        proceedToBuyBtn.click();

        System.out.println("Proceeded to Buy successfully");
    }
    @Test(priority=7)
    public void DelivertoThisAddress() {
    	WebElement deliverButton = driver.findElement(By.xpath("//input[@data-testid='secondary-continue-button']"));
        deliverButton.click();



    }

    

    
       
        
    

        
        

        
        

        

        






    


    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
