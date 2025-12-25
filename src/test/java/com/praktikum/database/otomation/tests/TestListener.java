package com.praktikum.database.otomation.utils;

import com.praktikum.database.otomation.tests.ProductNavigationTest;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.*;

import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test FAILED: " + result.getName());

        try {
            Object testClass = result.getInstance();
            WebDriver driver = ((ProductNavigationTest) testClass).getDriver();
            takeScreenshot(driver, result.getName());
        } catch (Exception e) {
            System.out.println("Gagal ambil screenshot: " + e.getMessage());
        }
    }

    private void takeScreenshot(WebDriver driver, String testName) {
        try {
            File screenshotsDir = new File("test-output/screenshots");
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }

            File srcFile = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destFile = new File(
                    "test-output/screenshots/" +
                            testName + "_" + System.currentTimeMillis() + ".png"
            );

            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
