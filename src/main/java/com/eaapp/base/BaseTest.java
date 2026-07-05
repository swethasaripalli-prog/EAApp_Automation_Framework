package com.eaapp.base;
import com.eaapp.utilities.ConfigReader;
import com.eaapp.utilities.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	 public WebDriver driver;

	    @BeforeMethod
	    public void setUp() {
	        driver = DriverFactory.initDriver();
	        driver.get(ConfigReader.getProperty("url"));
	    }

	    @AfterMethod
	    public void tearDown() {
	        driver.quit();
	    }
}
