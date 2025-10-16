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
        clickMethod(registerPage.getNewUserRegister());
        sendKeysMethod(registerPage.getUsernameTextBox(),readPropertiesFileMethod("InvalidUsername"));
        clickMethod(registerPage.getRegisterButton());
        Assert.assertTrue(isDisplayMethod(registerPage.getUserNameTextBoxErrorMessage()));
        Assert.assertEquals(getTextMethod(registerPage.getUserNameTextBoxErrorMessage()), readPropertiesFileMethod("UsernameTextBoxErrorMessage"));
    }
}
