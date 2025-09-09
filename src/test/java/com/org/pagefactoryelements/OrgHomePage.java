package com.org.pagefactoryelements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.org.utilities.CommonFunctions;

public class OrgHomePage extends CommonFunctions{


public WebDriver driver;
	
	public OrgHomePage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}
	
	
	//====================================================================//
	
	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginBtn;

	//================================================================//
	
	
	public void titleofPage() {
		getimplicitWait();

	 System.out.println("CommonFunctions.getCurrentTitle()");
	}
	
	
	public void enterNameAndPassword(String name,String pword) {
		
		username.sendKeys(name);
		password.sendKeys(pword);
		
		
	}
	
	public void clickOnLoginBtn() {
		
		clickBySelenium(loginBtn);
	}
	
	
     public void pageScroll() {
    	 
    	    CommonFunctions.pageScroll(0,250);
    	   
     }


   
}
