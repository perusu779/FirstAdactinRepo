package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class RegisterPage1 {
	public WebDriver d;

    public RegisterPage1(WebDriver driver) {
        this.d = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//a[@href='Register.php']")
    private WebElement NewuserRegister;
    public WebElement getNewuserRegister() {
        return NewuserRegister;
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
    @FindBy(xpath = "//input[@id='tnc_box']")
    private WebElement CheckBox; 
    public WebElement getCheckBox() {
        return CheckBox;
    }
    @FindBy(xpath = "//input[@id='Submit']")
    private WebElement NewUser;
    public WebElement getNewUser() {
        return NewUser;
    }


}
