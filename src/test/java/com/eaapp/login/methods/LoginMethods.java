package com.eaapp.login.methods;
import com.eaapp.locators.LoginLocators;
import org.openqa.selenium.WebDriver;

public class LoginMethods {

	
	WebDriver driver;

    public LoginMethods(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLoginLink() {
        driver.findElement(LoginLocators.loginLink).click();
    }

    public void enterUserName(String username) {
        driver.findElement(LoginLocators.userName).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(LoginLocators.password).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(LoginLocators.loginButton).click();
    }
    
    public boolean verifyLoginSuccess() {
        return driver.findElement(LoginLocators.logOffLink).isDisplayed();
    }
}
