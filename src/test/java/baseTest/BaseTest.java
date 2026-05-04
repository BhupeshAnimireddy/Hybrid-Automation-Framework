package baseTest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import base.DriverFactory;

public class BaseTest {
	private static final Logger log = LogManager.getLogger(DriverFactory.class);
	@BeforeMethod
	public void setUp() {
		//System.out.println("Launching browser...");
		log.info("Launching browser...");
		DriverFactory.initDriver();
	}
	
	@AfterMethod
	public void tearDown() {
		//System.out.println("Closing browser...");
		log.info("Closing browser...");

		DriverFactory.quitDriver();
	}

}
