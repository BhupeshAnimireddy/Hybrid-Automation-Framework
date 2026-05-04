package testcases;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import base.DriverFactory;
import baseTest.BaseTest;
import pages.LoginPage;
import utils.ConfigReader;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class LoginTest extends BaseTest {

    ExtentReports extent = ExtentManager.getInstance();
    ExtentTest test;

    @Test
    public void verifyLogin() {

        test = extent.createTest("Login Test");

        ConfigReader config = new ConfigReader();

        DriverFactory.getDriver().get(config.getUrl());
        test.info("Opened application");

        LoginPage lp = new LoginPage();
        lp.login(config.getUsername(), config.getPassword());
        test.info("Entered credentials");

        String title = DriverFactory.getDriver().getTitle();

        if (title.equals("Swag Labs")) {
            test.pass("Login successful");
        } else {
            test.fail("Login failed");
        }

        Assert.assertEquals(title, "Swag Labs");
        
    }

   
    
    @AfterMethod
    public void tearDownReport(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            String path = ScreenshotUtil.captureScreenshot(result.getName());

            test.fail("Test Failed. Screenshot attached: " + path);
        }

        extent.flush();
    }
}