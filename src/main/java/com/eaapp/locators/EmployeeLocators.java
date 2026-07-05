package com.eaapp.locators;

import org.openqa.selenium.By;

public class EmployeeLocators {
	 public static By employeeListLink = By.xpath("//a[contains(text(),'Employees')]");
	    public static By createNewButton = By.xpath("//a[contains(text(),'+ New Employee')]");

	    public static By nameField = By.id("Name");
	    public static By ageField = By.id("Age");
	    public static By salaryField = By.id("Salary");
	    public static By durationWorkedField = By.id("DurationWorked");
	    public static By gradeField = By.id("Grade");
	    public static By emailField = By.id("Email");

	    public static By createButton = By.xpath("(//button[@type='submit'])[2]");
	    public static By successMessage = By.cssSelector(".alert-success, .alert-info");

}
