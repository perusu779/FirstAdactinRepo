
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BaseMethods;
import com.pom.RegisterPage;

public class RegisterTestCase extends BaseMethods {
    public static WebDriver driver;
    public RegisterPage registerPage;
    @BeforeMethod
    public void launchBrowser() {
        driver = BaseMethods.launchBrowser(readPropertiesFileMethod("Browser"));
        registerPage = new RegisterPage(driver);
        goToUrl(readPropertiesFileMethod("Url"));
        maximizeWindow();
    }
    @AfterMethod
    public void quitBrowser() {
        closeBrowser();
    }
    @Test
    public void ApplicationTitleValidation(){
        String actualTitle = getTitleMathod();
        Assert.assertEquals(actualTitle, readPropertiesFileMethod("ActualTitle"),"Title Mismatched");
    }
    @Test
    public void UserNameTextBoxErrorMessageValidation() throws Exception {
        clickMethod(registerPage.getnewUserRegister());
        sendKeysMethod(registerPage.getUsernameTextBox(),readPropertiesFileMethod("InvalidUsername"));
        clickMethod(registerPage.getRegisterButton());
        Assert.assertTrue(isDisplayMethod(registerPage.getUserNameTextBoxErrorMessage()));
        Assert.assertEquals(getTextMethod(registerPage.getUserNameTextBoxErrorMessage()), readPropertiesFileMethod("UsernameTextBoxErrorMessage"));
    }
    @Test
    void passwordErrorMessageValidation() throws Exception {
        clickMethod(registerPage.getnewUserRegister());  
        sendKeysMethod(registerPage.getpassWordTextBox(),readPropertiesFileMethod("password"));
        clickMethod(registerPage.getRegisterButton());
        Assert.assertTrue(isDisplayMethod(registerPage.getpassWordErrorMessage()));
        Assert.assertEquals(getTextMethod(registerPage.getpassWordErrorMessage()), readPropertiesFileMethod("passWordErrorMessage"));
    }
    @Test
    void ConfirmPasswordErrorMessageValidation() throws Exception {
        clickMethod(registerPage.getnewUserRegister());  
        sendKeysMethod(registerPage.getpassWordTextBox(),readPropertiesFileMethod("password"));
        sendKeysMethod(registerPage. getConfirmPassWordTextBox(),readPropertiesFileMethod("ConfirmPassword"));
        clickMethod(registerPage.getRegisterButton());
        Assert.assertTrue(isDisplayMethod(registerPage.getConfirmPasswordErrorMessage()));
        Assert.assertEquals(getTextMethod(registerPage.getConfirmPasswordErrorMessage()), readPropertiesFileMethod("ConfirmPasswordErrorMessage"));

    }
    @Test
    void FullNameErrorMessageValidation() throws Exception {
        clickMethod(registerPage.getnewUserRegister());
        sendKeysMethod(registerPage.getFullNameTextBox(),readPropertiesFileMethod("FullName"));
        clickMethod(registerPage.getRegisterButton());
        Assert.assertTrue(isDisplayMethod(registerPage.getFullNameErrorTextBoxMessage()));
        Assert.assertEquals(getTextMethod(registerPage.getFullNameErrorTextBoxMessage()), readPropertiesFileMethod("FullNameErrorTextBoxMessage"));
    }
    
    @Test
    void EmailAddressErrorMessageValidation() throws Exception {
        clickMethod(registerPage.getnewUserRegister());
        sendKeysMethod(registerPage.getEmailAddress(),readPropertiesFileMethod("EmailAddress"));
        clickMethod(registerPage.getRegisterButton());
        Assert.assertTrue(isDisplayMethod(registerPage.getEmailAddressErrorMessage()));
        Assert.assertEquals(getTextMethod(registerPage.getEmailAddressErrorMessage()), readPropertiesFileMethod("EmailAddressErrorMessage"));
    }   
}


