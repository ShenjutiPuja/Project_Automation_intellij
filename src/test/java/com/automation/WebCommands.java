package com.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WebCommands {

    WebDriver driver;
    @BeforeClass
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    //@Test
    public void fetchUrl() throws InterruptedException {
        driver.get("https://conversa-ai-user-dashboard-developm.vercel.app/login");
        Thread.sleep(5000);
        WebElement home = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
        home.click();
        Thread.sleep(5000);

        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current Url :" + currentUrl );
    }

    //@Test
    public void fetchTitle() throws InterruptedException {
        driver.get("https://conversa-ai-user-dashboard-developm.vercel.app/login");
        Thread.sleep(5000);
        WebElement home = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
        home.click();
        Thread.sleep(5000);

        String title = driver.getTitle();
        System.out.println("Title :" +title);
    }

    @Test
    public void sendValues() throws InterruptedException {
        driver.get("https://conversa-ai-user-dashboard-developm.vercel.app/login");
        Thread.sleep(2000);
        WebElement name = driver.findElement(By.xpath("//input[@placeholder='Name']"));
        name.sendKeys("Automation Test");
        Thread.sleep(2000);
        name.clear();
        name.sendKeys("Talent Pro");
        Thread.sleep(2000);

        String attributeVale = name.getAttribute("placeholder");
        System.out.println("Attribute Name :" +attributeVale);

        String cssValue = name.getCssValue("color");
        System.out.println("Css Value :" +cssValue);

        WebElement title = driver.findElement(By.xpath("//h2[normalize-space()='Get started for free']"));
        System.out.println("Title :" +title.getText());


    }



    @AfterClass
    public void quit(){
        driver.quit();
    }
}
