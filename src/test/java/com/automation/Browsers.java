package com.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.*;

public class Browsers{

//    WebDriver driver;
//
//    @BeforeTest
//    public void startBrowser() {
//        String browserName = "chrome";
//        if (browserName.equalsIgnoreCase("chrome")) {
//            WebDriverManager.chromedriver().setup();
//            driver = new ChromeDriver();
//            driver.manage().window().maximize();
//        } else if (browserName.equalsIgnoreCase("firefox")) {
//            WebDriverManager.firefoxdriver().setup();
//            driver = new FirefoxDriver();
//            driver.manage().window().maximize();
//        } else if (browserName.equalsIgnoreCase("ie")) {
//            WebDriverManager.iedriver().setup();
//            driver = new InternetExplorerDriver();
//            driver.manage().window().maximize();
//        } else if (browserName.equalsIgnoreCase("safari")) {
//            WebDriverManager.safaridriver().setup();
//            driver = new SafariDriver();
//            driver.manage().window().maximize();
//        } else {
//            System.out.println("Browser is not supported");
//        }
//    }
//
//
//
//    //test
//    @Test
//    public void openURL() {
//        driver.get("https://www.daraz.com.bd/");
//        System.out.println("link opened");
//    }
//
//
//    // Driver close
//    @AfterTest
//    public void stopBrowser() {
//        driver.close();
//    }
}

//    public static void main(String[] args){
//        ConversaAI browser = new ConversaAI();
//        browser.startBrowser();
//        browser.openURL();
//        browser.stopBrowser();
//    }


