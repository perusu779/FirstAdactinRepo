package com.base;

import java.io.*;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseMethods {
    public static WebDriver driver;

    public static WebDriver launchBrowser (String browser) {
         if(browser.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
         } else if(browser.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
         } else if(browser.equals("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
         }
        return driver;
    }

    public static void maximizeWindow() {
        driver.manage().window().maximize();
    }
    public static void goToUrl(String url) {
        driver.get(url);
    }
    public static void closeBrowser() {
        driver.quit();
    }
    public static void clickMethod(WebElement element) {
        element.click();
    }
    public static void sendKeysMethod(WebElement element, String value) {
        element.sendKeys(value);
    }
    public static String getTitleMathod() {
        return driver.getTitle();
    }
    public static void refreshMethod() {
        driver.navigate().refresh();
    }

    public static String readPropertiesFileMethod(String getPropertyKey){
        try {
			FileInputStream readFileInput = new FileInputStream(System.getProperty("user.dir")+ "\\src\\main\\resources\\testData.properties");
			Properties propertyfile = new Properties();
			try {
				propertyfile.load(readFileInput);
			} catch (IOException e) {	
			}
			 return propertyfile.getProperty(getPropertyKey);
			
		} catch (FileNotFoundException e) {
			
		}
		return null;
    }
    public static String readpositivePropertiesFileMethod(String getPropertyKey){
        try {
			FileInputStream readFileInput1 = new FileInputStream(System.getProperty("user.dir")+ "\\src\\main\\resources\\positivetest.properties");
			Properties propertyfile1 = new Properties();
			try {
				propertyfile1.load(readFileInput1);
			} catch (IOException e) {	
			}
			 return propertyfile1.getProperty(getPropertyKey);
			
		} catch (FileNotFoundException e) {
			
		}
		return null;
    }

  
    public static void takesScreenShotMethod(String name) throws Exception {
		try {
	        File originScreenShotFile =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	        FileUtils.copyFile(originScreenShotFile, new File(System.getProperty("user.dir") +"//ScreenShots//ScreenShot_"+name+".png"));
	    }catch(Exception e) {}
	}

    public static boolean isDisplayMethod(WebElement element) {
        return element.isDisplayed();
    }

    public static String getTextMethod(WebElement element){
        return element.getText();
    }

}
