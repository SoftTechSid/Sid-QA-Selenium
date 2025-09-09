package com.org.teardown;



import java.util.Map.Entry;
import java.util.Properties;
import java.util.TreeMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.org.utilities.CommonFunctions;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;


public class TeardownSetup extends CommonFunctions {
	
	Logger log = LoggerFactory.getLogger(TeardownSetup.class);
	
	
	static TreeMap<String, String> map = null;
	static Entry<String, String> lastfile;
	public static Properties ppty;


	@Before
	public  void SetUp() throws Exception {

		ppty = CommonFunctions.getObjDetails();
		String driverName = ppty.getProperty("browser");
		intializeDriver(driverName);	//driverName
		javascriptInit();
		loadBaseURL();
		getChromeArgumentsFromConfig();
		actionInit();
		webDriverWaitInit();
		
	}

	
	@AfterStep
	public static void addScreenshot(Scenario scenario) {
	if (scenario.isFailed() && getDriver() != null) {
        try {
            // Maximize the browser window to ensure full visibility
            getDriver().manage().window().maximize();
            
            // Capture the screenshot as Base64
            byte[] base64Screenshot = embedScreenshot();
            
          
            scenario.attach(base64Screenshot, "image/png", "Screenshot");
        } catch (Exception e) {
            System.err.println("Error capturing screenshot: " + e.getMessage());
        }
    }
}

	
	
	@After
	public void afterScenario() throws Exception {
    
     getDriver().quit(); 
    
    }
}
