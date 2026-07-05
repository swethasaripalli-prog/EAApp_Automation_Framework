package com.eaapp.testsuite;
import com.eaapp.base.BaseTest;
import com.eaapp.login.methods.LoginMethods;
import com.eaapp.login.methods.EmployeeMethods;
import com.eaapp.utilities.ConfigReader;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_CreateEmployee_Valid extends BaseTest {
	 @Test
	    public void verifyCreateEmployee() {

	        LoginMethods login = new LoginMethods(driver);
	        login.clickLoginLink();
	        login.enterUserName(ConfigReader.getProperty("username"));
	        login.enterPassword(ConfigReader.getProperty("password"));
	        login.clickLoginButton();
	        Assert.assertTrue(login.verifyLoginSuccess(), "Login failed");
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	        EmployeeMethods emp = new EmployeeMethods(driver);
	        emp.navigateToEmployeeList();
	        emp.clickCreateNew();
	        emp.enterEmployeeDetails("John paul", "20", "6000", "13", "Junior", "john.paul@test.com");
	        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	        driver.manage().window().fullscreen();
	        WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
	        emp.clickCreateButton();
	       
	        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
	       // Assert.assertTrue(emp.verifyEmployeeCreated(), "Employee creation failed");
	    }
	 
}
