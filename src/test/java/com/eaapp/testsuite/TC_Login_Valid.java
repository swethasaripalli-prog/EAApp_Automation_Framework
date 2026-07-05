package com.eaapp.testsuite;


import com.eaapp.base.BaseTest;
import com.eaapp.login.methods.LoginMethods;
import com.eaapp.utilities.ConfigReader;
import com.eaapp.utilities.ExcelReader;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TC_Login_Valid extends BaseTest {

    @Test
    public void verifyValidLogin() {

        LoginMethods login = new LoginMethods(driver);

        login.clickLoginLink();
        login.enterUserName(ConfigReader.getProperty("username"));
        login.enterPassword(ConfigReader.getProperty("password"));
        login.clickLoginButton();

        Assert.assertTrue(login.verifyLoginSuccess(), "Login failed");
    }
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
    	return ExcelReader.getLoginData().toArray(new Object[0][]);
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String username, String password) {
        LoginMethods login = new LoginMethods(driver);
        login.clickLoginLink();
        login.enterUserName(username);
        login.enterPassword(password);
        login.clickLoginButton();
        Assert.assertTrue(login.verifyLoginSuccess(), "Login failed");
    }
}
