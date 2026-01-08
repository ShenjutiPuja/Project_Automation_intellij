package com.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ConversaAI {

    WebDriver driver;

    // driver setup & browser configuration
    @BeforeSuite
    public void startBrowser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Driver close
    @AfterSuite
    public void stopBrowser() {
        driver.close();
    }

    //test
    @Test
    public void openURL(){
        driver.get("https://www.daraz.com.bd/");
    }

//    public static void main(String[] args){
//        ConversaAI browser = new ConversaAI();
//        browser.startBrowser();
//        browser.openURL();
//        browser.stopBrowser();
//    }
}
