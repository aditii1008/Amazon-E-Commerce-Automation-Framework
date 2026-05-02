package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;

public class Filter1 {
    private WebDriver driver;
    private WebDriverWait wait;

    // Correct locators — use ID for input sliders
    @FindBy(id = "p_36/range-slider_slider-item_lower-bound-slider")
    private WebElement minSliderInput;

    @FindBy(id = "p_36/range-slider_slider-item_upper-bound-slider")
    private WebElement maxSliderInput;

    // Go button
    @FindBy(xpath = "//input[@aria-label='Go - Submit price range']")
    private WebElement goButton;

    // Brand checkbox
    @FindBy(xpath = "//span[text()='Sony']/ancestor::a//i[@class='a-icon a-icon-checkbox']")
    private WebElement sonyBrand;

    // Review filter
    @FindBy(xpath = "//a[@aria-label='Apply the filter 4 Stars & Up to narrow results']")
    private WebElement reviewFilter;

    public Filter1(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    // --- Apply price range first ---
    public void price() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        wait.until(ExpectedConditions.visibilityOf(minSliderInput));

        // Get slider attributes dynamically
        int sliderMin = Integer.parseInt(minSliderInput.getAttribute("min"));
        int sliderMax = Integer.parseInt(maxSliderInput.getAttribute("max"));

        int desiredMinPrice = 5000;
        int desiredMaxPrice = 15000;

        // Map values proportionally
        int sliderRange = sliderMax - sliderMin;
        int minValue = (int) ((desiredMinPrice / 25000.0) * sliderRange);
        int maxValue = (int) ((desiredMaxPrice / 25000.0) * sliderRange);

        // Update slider inputs directly (Amazon listens to 'change' event)
        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input')); arguments[0].dispatchEvent(new Event('change'));",
                minSliderInput, String.valueOf(minValue)
        );
        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input')); arguments[0].dispatchEvent(new Event('change'));",
                maxSliderInput, String.valueOf(maxValue)
        );

        // Click 'Go' button
        js.executeScript("arguments[0].scrollIntoView(true);", goButton);
        goButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'results for')]")));
        System.out.println("Applied price range filter successfully (₹" + desiredMinPrice + "–₹" + desiredMaxPrice + ").");
    }

    // --- Apply brand ---
    public void brand() {
        wait.until(ExpectedConditions.elementToBeClickable(sonyBrand));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", sonyBrand);
        sonyBrand.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'results for')]")));
        System.out.println("Sony brand filter applied successfully.");
    }

    // --- Apply review ---
    public void review() {
        wait.until(ExpectedConditions.elementToBeClickable(reviewFilter));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", reviewFilter);
        reviewFilter.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'results for')]")));
        System.out.println("4 stars & up filter applied successfully.");
    }

    // --- Realistic scrolling for lazy load ---
    public void scrollThroughResults() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");

        while (true) {
            js.executeScript("window.scrollBy({ top: 800, behavior: 'smooth' });");
            Thread.sleep(1000);

            long newHeight = (long) js.executeScript("return document.body.scrollHeight");
            if (newHeight == lastHeight) break;
            lastHeight = newHeight;
        }
        System.out.println("Scrolled through all results successfully.");
    }
}
