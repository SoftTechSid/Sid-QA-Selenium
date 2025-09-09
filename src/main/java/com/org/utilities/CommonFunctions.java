package com.org.utilities;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class CommonFunctions extends DriverSetup {
	
	public static WebDriverWait drvWait;
	public static Actions actions;
	public static JavascriptExecutor javascript;
	public static Properties ppty;
	public static Properties dataSourcePpty;
	public static int explicitWait; 
	public static int implicitWait;
	
	
	/**
	 * it is used for the logs*
	 */
	static Logger log = LoggerFactory.getLogger(CommonFunctions.class);
	
	
	/**
	 * it is used to load config files*
	 */
	public static  synchronized Properties getObjDetails() throws IOException {
		ppty = new Properties();
		ppty.load(loadFileAsStream("/config.properties"));
		return ppty;
	}
	
	/**
	 * it is used to load dataSource ConfigFiles*
	 */
	public static InputStream loadFileAsStream(String file) {
		return CommonFunctions.class.getResourceAsStream(file);
		
	}

	
	/**
	 * This method is use to select enviorment from config file*
	 */
	public static void loadBaseURL()  {
		String env = ppty.getProperty("env");
		switch (env.toUpperCase()) {
		case "QA":
			getDriver().get(ppty.getProperty("QA_url"));
			break;

		case "DEV":
			getDriver().get(ppty.getProperty("DEV_url"));
			break;

		case "STG":
			getDriver().get(ppty.getProperty("STG_url"));
			break;
		
		case "MyREQ":
			getDriver().get(ppty.getProperty("QA_MyReq_URL"));
			break;
			
		default:
			  log.error("Environment '{}' is not defined in the configuration file.", env);
              throw new IllegalArgumentException("Environment '" + env + "' is not defined.");
		}
		
	}
	
	
	/**
	 * This method is used to implicit wait from Config File*
	 */
	public static int  getimplicitWait() {
	      
		 implicitWait = Integer.parseInt(ppty.getProperty("implicit.wait"));
		 return implicitWait;
		    }
	
	
	/**
	 * This method is used to explicit wait from Config File*
	 */
	public static int getexplicitWait() {
	      
		 explicitWait = Integer.parseInt(ppty.getProperty("commonFunction.explicit.wait"));
		 return explicitWait;
     }
	
	/**
	 * This method is use to Read ChromeArguments from Config File*
	 */
	public static List<String> getChromeArgumentsFromConfig() {
      
        String arguments = ppty.getProperty("chrome.arguments");
        return Arrays.asList(arguments.split(","));
    }

	
	
	
	/**
	 * This method is used to page up with Robot class
	 */
	public static void pageup() throws AWTException {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_HOME);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_HOME);
	}
	
	/**
	 * This method is used to apply explicit wait
	 */
	 public static void waitVisibilityofElement(WebElement element) {
		     implicitWait =getimplicitWait();
		 drvWait = new WebDriverWait(getDriver(),Duration.ofSeconds(implicitWait));
		 drvWait.until(ExpectedConditions.visibilityOf(element));
		 
	 }
	
	 public static void elementToBeSelected(WebElement element) {
		 implicitWait =getimplicitWait();
		 drvWait = new WebDriverWait(getDriver(),Duration.ofSeconds(implicitWait));
		 drvWait.until(ExpectedConditions.elementToBeSelected(element));
		 
	 }
	 
	 public static void visibilityOfAllElements(List<WebElement> selectionBox) {
		 implicitWait =getimplicitWait();
		 drvWait = new WebDriverWait(getDriver(),Duration.ofSeconds(implicitWait));
		 drvWait.until(ExpectedConditions.visibilityOfAllElements(selectionBox));
		 
	 }
	 /**
		 * This method is used to click on radio button
		 */
	 public static void clickRadioBTN(WebElement btn) {
		 
		 btn.click();
	 }
	 

		/**
		 * This method is used apply wait
		 */
		
		public static void implicitlyWait()
		{
			implicitWait =getimplicitWait();
			getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
		}
		
	
		/**
		 * This method is used for javascriptExecutor
		 */
	    public static void javascriptInit() {
		javascript = ((JavascriptExecutor) getDriver());
	    }

	    public static void actionInit() {
		actions = new Actions(getDriver());
	    }

	    public static void webDriverWaitInit() {
	    	explicitWait =getexplicitWait();
		drvWait = new WebDriverWait(getDriver(),Duration.ofSeconds(explicitWait));
	    }
	
	
	    /**
		 * This method is used for switch to  Window
		 */
	public static void switchToWindow() {
		String parentHandle = getDriver().getWindowHandle();
		Set<String> windowHandles = getDriver().getWindowHandles();
		if (windowHandles.size() > 1)
		for (String windowHandle : windowHandles) {
			if (!(windowHandle.equals(parentHandle))) {
				getDriver().switchTo().window(windowHandle);
				break;
			}
		}

	}
	

	/**
	 * This method is used for switch to Parent Window
	 */
	public static WebDriver switchToWindowwithParent() {
		String parentHandle = getDriver().getWindowHandle();
		Set<String> windowHandles = getDriver().getWindowHandles();
		WebDriver alertDialog = null;
		if (windowHandles.size() > 1)
			for (String windowHandle : windowHandles) {
				if (!(windowHandle.equals(parentHandle))) {
					getDriver().switchTo().window(windowHandle);
					alertDialog = getDriver().switchTo().window(windowHandle);
					break;
				}
			}
		
		return alertDialog;
	}
	/**
	 * This method is used for switch to  Window   //====DONE
	 */
	public static void switchBtwWindow(boolean newWdw) {
		String parentHandle = "";
		Set<String> windowHandles = new HashSet<>();
		if (newWdw) {
			parentHandle = getDriver().getWindowHandle();
			windowHandles = getDriver().getWindowHandles();
			for (String windowHandle : windowHandles) {
				if (!(windowHandle.equals(parentHandle))) {
					getDriver().switchTo().window(windowHandle);
					break;
				}
			}
		} else {
			for (String windowHandle : windowHandles) {
				if (!(windowHandle.equals(parentHandle))) {
					getDriver().close();
					break;
				}
			}
			getDriver().switchTo().window(parentHandle);
		}
	}
	
	/**
	 * This method is used Switch back to parent Window
	 */
	public static void switchBackToParentWindow()
	{
		String parentHandle = getDriver().getWindowHandle();
		Set<String> windowHandles = getDriver().getWindowHandles();
		for (String windowHandle : windowHandles) {
			if (!(windowHandle.equals(parentHandle))) {
				//getDriver().close();
				getDriver().switchTo().window(windowHandle);
				break;
			}
		}		
	}

	/**
	 * This method is used to handle dropdown with visible Text Method
	 */
	public static void selectDropDown(WebElement dropdownElement, String optionText) {
	    new Select(dropdownElement).selectByVisibleText(optionText);
	}


	public static void moveToEle(WebElement to) {
		actions.moveToElement(to).click().perform();
	}
	
	public static void mouseHover(WebElement ele) {
		actions.moveToElement(ele).perform();
	}
	public static void draganddrop(WebElement from, WebElement to) {
		actions.dragAndDrop(from, to).perform();
	
	}

	/**
	 * This method is used drag and drop
	 */
	public static void draganddropBy(WebElement from, int dropxaxis, int dropyaxis) {
		actions.dragAndDropBy(from, dropxaxis, dropyaxis).perform();
	
	}

	/**
	 * This method is used double click
	 */
	public static void doubleClick(WebElement dblClkEle) {
		actions.doubleClick(dblClkEle).perform();
	
	}

	public static void scrollToElement(WebElement element) {
		javascript.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	/**
	 * This method is used for pageLoad
	 *
	 */
	public static void waitForPageLoad(){
	       ExpectedConditions.jsReturnsValue("return document.readyState==\"complete\";");
	    }
	
	public static void waitForLoad() {
		new WebDriverWait(getDriver(),Duration.ofSeconds(50)).until((ExpectedCondition<Boolean>) wd -> ((JavascriptExecutor) wd)
				.executeScript("return document.readyState").equals("complete"));
	}

	/**
	 * This method is used Single click with JavaScript Executor
	 *
	 */
	public static void javascriptClick(WebElement ele) {
		javascript.executeScript("arguments[0].click();", ele);
	}

	public static void expWaitElementToBeClickable(WebElement ele) {
		int count = 0;
	    while (count < 3) {
	        try {
	            waitForLoad(); // Ensure the page has loaded
	            drvWait.until(ExpectedConditions.elementToBeClickable(ele));
	            ele.click(); // Try clicking the element
	            return; // Exit if successful
	        } catch (ElementClickInterceptedException e) {
	            count++;
	            if (count < 3) {
	            	javascript.executeScript("arguments[0].scrollIntoView(true);", ele);
	            }
	        } catch (TimeoutException e) {
	            log.info("Element not clickable, retrying...");
	            count++;
	        }
	    }
	   
	}

	public static void expWaitElementToBePresent(By path) {
		drvWait.until(ExpectedConditions.presenceOfElementLocated(path));
	}

	public static void expWaitAllElementToBePresent(By path) {
		drvWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(path));
	}

	public static void expWaitTextToBePresent(By path, String text) {
		drvWait.until(ExpectedConditions.textToBePresentInElementLocated(path, text));
	}

	
	/**
	 * This method is used  Scroll into view for Web Element
	 *
	 */
	public static void scrollIntoView(WebElement ele) {
		((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView();", ele);
	}

	/**
	 * This method is used  Scroll down page 
	 *
	 */
	public static void pageScroll(int x, int y) {
	    javascript.executeScript("window.scrollBy(" + x + ", " + y + ")");
	}
	
	
	
	/**
	 * This method is used concatenate current date time at the end of a string
	 *
	 */
	public static String generateNameWithCurrentDateTime(String nameProvided) {
	    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
	    LocalDateTime now = LocalDateTime.now();
	    return nameProvided.concat(dtf.format(now));
	}

	
	/**
	 * function is used to wait until a specified web element is both visible and enabled
	 */
	public static void elementToBeClickable(String str) {
		explicitWait =getexplicitWait();
		WebDriverWait wait = new WebDriverWait(getDriver(),Duration.ofSeconds(explicitWait));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(str)));
	}


	
	/**
	 * This method is used to wait until a specified web element is present
	 *
	 */
	public static void elementToBePresent(By path) {
		explicitWait =getexplicitWait();
		WebDriverWait wait = new WebDriverWait(getDriver(),Duration.ofSeconds(explicitWait));
		wait.until(ExpectedConditions.presenceOfElementLocated(path));
	}

		
	/**
	 * This method is used perform single click on element
	 *
	 */

	public static void clickBySelenium(WebElement ele) {
		int count =0;
		try {
			drvWait.until(ExpectedConditions.elementToBeClickable(ele));
			ele.click();
		

		} catch (ElementClickInterceptedException e) {
			if (count < 4) {
				expWaitElementToBeClickable(ele);
		
				count++;
				clickBySelenium(ele);
			}
		} 
	}	
	
	public static void waitPresenceOfElementIsLocated(String str) {
		explicitWait =getexplicitWait();
		try {
			WebDriverWait wait = new WebDriverWait(getDriver(),Duration.ofSeconds(explicitWait));
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(str)));
	
		} catch (Exception ex) {
			log.info(" wait presence of elemenet is located failed");
		}
	}
	
	public void waitPresenceOfElementIsinVisibility(String str) {
		explicitWait =getexplicitWait();
		try {
			WebDriverWait wait = new WebDriverWait(getDriver(),Duration.ofSeconds(explicitWait));
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(str)));
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(str)));			
		} catch (Exception ex) {
			log.info("+str+ not presentin the page");
		}
	}
	

	/**
	 * This method is used capture current URL
	 *
	 */
	public static String getCurrentUrl() {
		return getDriver().getCurrentUrl();
	}
	
	
	/**
	 * This method is used capture Current title
	 *
	 */
	public static String getCurrentTitle() {
		return getDriver().getTitle();
	}
	
	/**
	 * This method is used capture WebElement Text
	 *
	 */
	public static String getText(WebElement element) {
		return null;
		
	}
	/**
	 * This method is used to get element value
	 *
	 */
	public String getDrpDownElementValue(WebElement targetEle) {
		return  getSelectedOptions(targetEle).getText();
	}

	public static WebElement getSelectedOptions(WebElement element) {
		return new Select(element).getAllSelectedOptions().get(0);
	}
	
	/**
	 * This method is used 
	 *
	 */
	public static void expWaitAttributeToBeNotEmpty(WebElement ele, String attribute) {
		drvWait.until(ExpectedConditions.attributeToBeNotEmpty(ele, attribute));
	}


	/**
	 * This method is used to accept Pop-Upscr  
	 *
	 */
	public static boolean handleAlert(boolean acceptAlert) {
	    boolean flag = false;
	    try {
	        Alert alert = getDriver().switchTo().alert();
	        // Capturing alert message.
	        String alertMessage = alert.getText();
	        log.info(alertMessage);

	        if (acceptAlert) {
	            alert.accept(); // Accept the alert
	        } else {
	            alert.dismiss(); // Dismiss the alert
	        }
	        flag = true;
	    } catch (Exception ex) {
	        log.info("No Alert is present");
	    }
	    return flag;
	}


	/**
	 * This method is used to Handle Switched to Specific Window
	 */
	public static void switchToSpecificWindow(String windowId) {
		Set<String> allWindow = getDriver().getWindowHandles();
		 Iterator<String> iterator =allWindow.iterator();
		String firstWindow=iterator.next();	
		String secondWindow=iterator.next();
		String thirdWindow=iterator.next();		
		
		if("first".equals(windowId)) 
			getDriver().switchTo().window(firstWindow);
		if("second".equals(windowId))
			getDriver().switchTo().window(secondWindow);	
		if("third".equals(windowId))
			getDriver().switchTo().window(thirdWindow);

	}		
	
	/**
	 * This method is used to switch to pop up Window  
	 */
	public static void switchToPopupWindow(String WindowID) {
	    try {
	        // Switch to the window using the provided WindowID
	        getDriver().switchTo().window(WindowID);
	        log.info("Switched to popup window with title: " + getDriver().getTitle());
	    } catch (Exception e) {
	        log.error("Failed to switch to popup window with ID: " + WindowID, e);
	    }
	}		
	
	/**
	 * This method retrieves the current window ID (handle). //====DONE
	 *
	 * @return The current window handle as a String.
	 */
	public static String getCurrentWindowID() {
	    try {
	        String windowHandle = getDriver().getWindowHandle();
	        log.info("Current Window Handle: " + windowHandle);
	        return windowHandle;
	    } catch (Exception e) {
	        log.error("Failed to retrieve the current window handle. Ensure WebDriver is initialized and the browser is open.", e);
	        return null;
	    }
	 }		
	

	
	/**
	 * This method is used to get Random Number
	 */
	public static String getRandomNumberString() {
		// It will generate 6 digit random Number.
		// from 0 to 999999
		int number = ThreadLocalRandom.current().nextInt(0, 1000000);
	    // This will convert any number sequence into a 6-character string
	    return String.format("%06d", number);
		}
	
	
	/**
	 * This method is used to take screenShots
	 *
	 */
	public static void takeScreenshot() throws IOException 
	{
		String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		File sourcepath = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
		String destination = System.getProperty("user.dir") + "/screenshots/" +  dateName+ ".png";
	    File finalDestination = new File(destination);
	    FileHandler.copy(sourcepath, finalDestination);
		
	}

	/**
	 * This method is used to explicit wait for alert present
	 */
	public static void expWaitAlertToBePresent() {
		drvWait.until(ExpectedConditions.alertIsPresent());
	}
	
	public static byte[] embedScreenshot() {
		byte[] srcBytes = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.BYTES);
		return srcBytes;
	}
	
}