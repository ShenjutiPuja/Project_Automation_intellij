package com.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionExamples {

    WebDriver driver;
    @BeforeClass
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void assertion() throws InterruptedException {
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        Thread.sleep(5000);
        String actualTitle = driver.getTitle();
        String expectedTitle = "Selenium Practice - Student Registration Form";
        SoftAssert softAssert =new SoftAssert();
        Assert.assertEquals(expectedTitle, actualTitle);
        System.out.println("Current Title :" +driver.getCurrentUrl());
        softAssert.assertAll();
    }

    @AfterClass
    public void quit(){
        driver.quit();
    }


}
