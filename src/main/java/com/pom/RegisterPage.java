package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
    public WebDriver d;

    public RegisterPage(WebDriver driver) {
        this.d = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//input[@id='username']")
    private WebElement userNameTextBox;
    public WebElement getUsernameTextBox() {
        return userNameTextBox;
    }

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordTextBox; 
    public WebElement getPasswordTextBox() {
        return passwordTextBox;
    }

    @FindBy(xpath = "//a[contains(text(),'New User Register')]")
    private WebElement newUserRegister;
    public WebElement getNewUserRegister() {
        return newUserRegister;
    }

    @FindBy(xpath = "//label[@id='username_span']")
    private WebElement userNameTextBoxErrorMessage;
    public WebElement getUserNameTextBoxErrorMessage() {
        return userNameTextBoxErrorMessage;
    }
    
    @FindBy(xpath = "//input[@id='Submit']")
    private WebElement registerButton;
    public WebElement getRegisterButton() {
        return registerButton;
    }
}