package com.org.testrunner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features= {"src/test/resources/appFeature"},
                     glue= {"com.org.stepdefinition","com.org.teardown"},
                    tags = "@Smoke",
                  plugin = {"pretty","html:target/Cucumberreports/HtmlReport/HTMLreport.html",
                		    "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                		    "rerun:target/failed.Scenario.txt"},
                  monochrome=true)

public class OrgTestRunner extends AbstractTestNGCucumberTests{
		
	  @Override
	    @DataProvider(parallel = true)
	    public Object[][] scenarios() {
	        return super.scenarios();
	    }
	    @AfterClass(alwaysRun = true)
	    public void afterClass() {
	        System.out.println("Execution is completed");
	    
	    }
	
}
