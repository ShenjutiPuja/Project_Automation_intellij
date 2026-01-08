package com.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class Locators {
    WebDriver driver;

    @BeforeTest
    public void startBrowser() {
        String browserName = "chrome";
        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
        } else if (browserName.equalsIgnoreCase("ie")) {
            WebDriverManager.iedriver().setup();
            driver = new InternetExplorerDriver();
            driver.manage().window().maximize();
        } else if (browserName.equalsIgnoreCase("safari")) {
            WebDriverManager.safaridriver().setup();
            driver = new SafariDriver();
            driver.manage().window().maximize();
        } else {
            System.out.println("Browser is not supported");
        }
    }

    //test
    @Test(priority = 0)
    public void openURL() throws InterruptedException {
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
    }

    //@Test(priority = 1)
    public void locateById() throws InterruptedException {
        WebElement firstname = driver.findElement(By.id("name"));
        firstname.sendKeys("Tutorial");

        Thread.sleep(5000);
    }
    //@Test(priority = 2)
    public void locateByName() throws InterruptedException {
        WebElement email = driver.findElement(By.name("email"));
        email.sendKeys("test@gmail.com");

        Thread.sleep(5000);
        driver.findElement(By.name("email")).clear();
        Thread.sleep(5000);
    }

    //@Test(priority = 3)
    public void locateByLinkText() throws InterruptedException {
        driver.navigate().to("https://www.facebook.com/");
        WebElement forget_pass = driver.findElement(By.linkText("Forgotten password?"));
        forget_pass.click();

        Thread.sleep(5000);
    }

    //@Test(priority = 4)
    public void locateByPartialLinkText() throws InterruptedException {
        driver.navigate().to("https://www.facebook.com/");
        WebElement partial = driver.findElement(By.partialLinkText("Forgotten"));
        partial.click();

        Thread.sleep(5000);
    }

    @Test(priority = 5)
    public void locateByTagName() throws InterruptedException{
        driver.navigate().to("https://www.facebook.com/");
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println(links.size());
        for (WebElement link : links){
            System.out.println(link.getText());
        }
    }

    public void locateByxPath() throws InterruptedException {
        driver.navigate().to("https://www.facebook.com/");
        

    }

    // Driver close
    @AfterTest
    public void stopBrowser() {
        driver.close();
    }
}
