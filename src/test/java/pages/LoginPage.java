package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;
import base.DriverFactory;

public class LoginPage {
	
	//  Locators
	By username = By.id("user-name");
	By password = By.xpath("//input[@id='password']");
	By loginBtn  = By.id("login-button");
	
	//Actions
	public void enterUsername(String user) {
		
		 WebElement userField = DriverFactory.getDriver().findElement(username);

		    WaitUtils.waitForElementToBeVisible(userField)
		            .sendKeys(user);
	}
	
	public void enterPassword (String pass) {
		WebElement passField = DriverFactory.getDriver().findElement(password);
		
		WaitUtils.waitForElementToBeVisible(passField).sendKeys(pass);
	}
	public void clickLogin() {
        DriverFactory.getDriver().findElement(loginBtn).click();
    }
	
	
	public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

}
