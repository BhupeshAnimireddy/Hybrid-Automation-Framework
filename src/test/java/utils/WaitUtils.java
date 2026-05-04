package utils;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverFactory;

public class WaitUtils {
	
	public static WebElement waitForElementToBeVisible(WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(),Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOf(element));
		
	}

}
