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
    private WebElement passWordTextBox; 
    public WebElement getpassWordTextBox() {
        return passWordTextBox;
    }
    @FindBy(xpath = "//a[contains(text(),'New User Register')]")
    private WebElement newUserRegister;
    public WebElement getnewUserRegister() {
        return newUserRegister;
    }

    @FindBy(xpath = "//input[@id='re_password']")
    private WebElement ConfirmPassWordTextBox; 
    public WebElement getConfirmPassWordTextBox() {
        return ConfirmPassWordTextBox;
    }
    @FindBy(xpath = "//input[@id='full_name']")
    private WebElement FullNameTextBox; 
    public WebElement getFullNameTextBox() {
        return FullNameTextBox;
    }
    @FindBy(xpath = "//input[@id='email_add']")
    private WebElement EmailAddress; 
    public WebElement getEmailAddress() {
        return EmailAddress;
    }
    

   
    @FindBy(xpath = "//label[@id='username_span']")
    private WebElement userNameTextBoxErrorMessage;
    public WebElement getUserNameTextBoxErrorMessage() {
        return userNameTextBoxErrorMessage;
    }
    @FindBy(xpath = "//label[@id='password_span']")
    private WebElement passWordErrorMessage;
    public WebElement getpassWordErrorMessage() {
        return  passWordErrorMessage;
    }

    @FindBy(xpath = "//label[@id='re_password_span']")
    private WebElement ConfirmPasswordErrorMessage;
    public WebElement getConfirmPasswordErrorMessage() {
        return  ConfirmPasswordErrorMessage;
    }
    @FindBy(xpath = "//label[@id='full_name_span']")
    private WebElement getFullNameErrorTextBoxMessage; 
    public WebElement getFullNameErrorTextBoxMessage() {
        return getFullNameErrorTextBoxMessage;
    }
    @FindBy(xpath ="//label[@id='email_add_span']")
    private WebElement getEmailAddressErrorMessage; 
    public WebElement getEmailAddressErrorMessage() {
        return getEmailAddressErrorMessage;
    }
    
    
    @FindBy(xpath = "//input[@id='Submit']")
    private WebElement registerButton;
    public WebElement getRegisterButton() {
        return registerButton;
    }
}