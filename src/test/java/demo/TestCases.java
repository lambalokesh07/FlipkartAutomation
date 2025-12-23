package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.testng.Assert;


import java.beans.Transient;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test(enabled=true)
    public void testCase01() throws InterruptedException {
        System.out.println("Begining of Test Case 1");
        driver.get("https://www.flipkart.com");
        Wrappers.searchProduct(driver, "Washing Machine");
        Thread.sleep(3000);
        // sort the Product with popularity
        WebElement popularity = driver.findElement(By.xpath("//div[text()='Popularity']"));
        Wrappers.clickOnElement(driver, popularity);
        Thread.sleep(3000);
        //Count of items with rating less than or equal to 4 stars.
        Boolean status = Wrappers.countWashingMachine(
            driver,
            By.xpath("//span[contains(@id,'productRating')]"),
            4.0);
        Assert.assertTrue(status);
        System.out.println("End of Test Case 1");
    }    
    @Test(enabled=true)
    public void testCase02() throws InterruptedException {
        System.out.println("Begining of Test Case 2");
        driver.get("https://www.flipkart.com");
        Wrappers.searchProduct(driver, "iPhone");
        Thread.sleep(3000);
        Boolean status = Wrappers.printTilteandDiscount(
            driver,
            By.xpath("//div[@class='HQe8jr']"),
            17);
        Assert.assertTrue(status);
        System.out.println("End of Test Case 2");

    }
    
    @Test(enabled=true)
    public void testCase03() throws InterruptedException {
    System.out.println("Begining of Test Case 3");
        driver.get("https://www.flipkart.com");
        Wrappers.searchProduct(driver, "Coffee Mug");
        Thread.sleep(3000);
        WebElement fourStarandAbove = driver.findElement(By.xpath("//div[contains(text(),'4') and contains(text(),'above')]"));
        Wrappers.clickOnElement(driver, fourStarandAbove);
        Thread.sleep(3000);
        Boolean status = Wrappers.printTitleandImageURLofMug(driver,By.xpath("//span[@class='PvbNMB']"));
        Assert.assertTrue(status);
        System.out.println("End of Test Case 3");
    }

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}