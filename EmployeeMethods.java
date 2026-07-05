package com.eaapp.login.methods;
import com.eaapp.locators.EmployeeLocators;
import org.openqa.selenium.WebDriver;

public class EmployeeMethods {
	WebDriver driver;

    public EmployeeMethods(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToEmployeeList() {
        driver.findElement(EmployeeLocators.employeeListLink).click();
    }

    public void clickCreateNew() {
        driver.findElement(EmployeeLocators.createNewButton).click();
    }

    public void enterEmployeeDetails(String name, String age, String salary,
                                     String durationWorked, String grade, String email) {
        driver.findElement(EmployeeLocators.nameField).sendKeys(name);
        driver.findElement(EmployeeLocators.ageField).sendKeys(age);
        driver.findElement(EmployeeLocators.salaryField).sendKeys(salary);
        driver.findElement(EmployeeLocators.durationWorkedField).sendKeys(durationWorked);
        driver.findElement(EmployeeLocators.gradeField).sendKeys(grade);
        driver.findElement(EmployeeLocators.emailField).sendKeys(email);
    }
    
    
    public void clickCreateButton() {
        driver.findElement(EmployeeLocators.createButton).click();
    }

   // public boolean verifyEmployeeCreated() {
      //  try {
        //    return driver.findElement(EmployeeLocators.successMessage).isDisplayed();
      //  } catch (Exception e) {
        //    return false;
     //  }
   // }
}
