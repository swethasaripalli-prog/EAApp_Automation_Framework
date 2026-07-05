package com.eaapp.locators;

import org.openqa.selenium.By;
public class LoginLocators {
	public static By loginLink = By.linkText("Login");
    public static By userName = By.xpath("//input[@id='UserName']");
    public static By password = By.xpath("//input[@id='Password']");
    public static By loginButton = By.xpath("//button[@type='submit']");
    public static By logOffLink = By.xpath("//button[@type='submit']");

}
