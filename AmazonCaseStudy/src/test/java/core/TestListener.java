package core;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private File screenshotDir;

    @Override
    public void onStart(ITestContext context) {
        screenshotDir = new File("target/screenshots");
        if(!screenshotDir.exists()) {
            screenshotDir.mkdirs();
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = core.DriverFactory.getDriver();
        if(driver==null) return;
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String ts = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
        File dest = new File(screenshotDir, result.getName() + "_" + ts + ".png");
        try {
            FileUtils.copyFile(src, dest);
            System.out.println("Saved screenshot: " + dest.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Test case failed : " + result.getStatus());
    }

    public void onTestSuccess(ITestResult result) {
        System.out.println("Test case passed : " + result.getStatus());
    }

    public void onTestSkipped(ITestResult result) {
        System.out.println("Test case skipped : " + result.getStatus());
    }

}
