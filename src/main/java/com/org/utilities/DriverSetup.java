package com.org.utilities;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class DriverSetup {
	static Logger log = LoggerFactory.getLogger(DriverSetup.class);

	public static ThreadLocal<WebDriver> TLdriver = new ThreadLocal<WebDriver>();
   
	public static void intializeDriver(String drivernm) throws Exception {
        setWebDriver(drivernm);
    }
	public static void setWebDriver(String drivernm) throws Exception {
  
        String driverName = drivernm.toUpperCase();

        WebDriver driver = null;
        
        switch (driverName) {
            case "CHROME":
            	ChromeOptions options = new ChromeOptions();
            	 List<String> arguments = CommonFunctions.getChromeArgumentsFromConfig();
                 for (String arg : arguments) {
                     options.addArguments(arg);
                 }
              
                driver = new ChromeDriver(options);
                break;
            case "FIREFOX":

                driver = new FirefoxDriver();
                break;
            case "EDGE":
                driver = new EdgeDriver();
                break;
            case "SAFARI":
            	driver = new SafariDriver();
            	break;
     
            default:
                throw new IllegalArgumentException("Unsupported browser: " + drivernm);
        }

        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(CommonFunctions.getimplicitWait()));
        } catch (Exception e) {
            log.info("Failed to configure WebDriver: " + e.getMessage(), e);
        }

        TLdriver.set(driver);
    }



    public static WebDriver getDriver() {
        return TLdriver.get();
    }

    public static void quitDriver() {
        if (TLdriver.get() != null) {
            try {
               log.info("Quitting WebDriver for thread: " + Thread.currentThread());
                TLdriver.get().quit();
            } catch (Exception e) {
                log.info("Error while quitting WebDriver: " + e.getMessage());
            } finally {
                TLdriver.remove();
            }
        }
    }
   
 }
