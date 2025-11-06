import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.base.BaseMethods;
import com.pom.RegisterPage1;

public class PositiveRegisterTestcase extends BaseMethods {
	
	    public static WebDriver driver;
	    public RegisterPage1 registerPage1;
	    @BeforeMethod
	    public void launchBrowser() {
	        driver = BaseMethods.launchBrowser(readPropertiesFileMethod("Browser"));
	        registerPage1 = new RegisterPage1(driver);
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
    Assert.assertEquals(actualTitle, readpositivePropertiesFileMethod("ActualTitle"),"Title Mismatched");
}
	    @Test
	    
		public void NewUserValidation() throws InterruptedException {
	    	        clickMethod(registerPage1.getNewuserRegister());
	        sendKeysMethod(registerPage1.getUsernameTextBox(),readpositivePropertiesFileMethod("Username"));
	        sendKeysMethod(registerPage1.getpassWordTextBox(),readpositivePropertiesFileMethod("password"));
	        sendKeysMethod(registerPage1. getConfirmPassWordTextBox(),readpositivePropertiesFileMethod("ConfirmPassword"));
	        sendKeysMethod(registerPage1.getFullNameTextBox(),readpositivePropertiesFileMethod("FullName"));
	        sendKeysMethod(registerPage1.getEmailAddress(),readpositivePropertiesFileMethod("EmailAddress"));
            Thread.sleep(8000);
            clickMethod(registerPage1.getCheckBox());
            clickMethod(registerPage1.getNewUser());

	}
	    } 

