package com.org.stepdefinition;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import com.org.constants.Constants;
import com.org.pagefactoryelements.OrgHomePage;
import com.org.utilities.CommonFunctions;
import com.org.utilities.DriverSetup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrgHomeStepDef extends DriverSetup {
	
	Logger log = LoggerFactory.getLogger(OrgHomeStepDef.class);

	OrgHomePage homePage = new OrgHomePage(DriverSetup.getDriver());


	@Given("User is on Home page")
	public void user_is_on_home_page() {
	  
		homePage.titleofPage();
		Assert.assertEquals(CommonFunctions.getCurrentTitle(),Constants.Title);
		log.info("{====-----------------User is at Orange Home Page-------------====}");
	}


     
     
	@When("user enter {string} and {string}")
     public void user_enter_name_and_password(String name,String password) {
     
    	 	 	homePage.enterNameAndPassword(name, password);
    	 log.info("{=====****** Name and Passwords are entered*******=====}");
     }

     @Then("user can click on LogIn Button")
     public void user_can_click_on_log_in_button() {
    	 
           homePage.clickOnLoginBtn();
		 log.info("{=====****** Login Button is clicked *******=====}");
     }

     @Then("user redirected to the Home Page of Orange HRM")
     public void user_redirected_to_the_home_page_of_orange_hrm() {
        
     }

}
