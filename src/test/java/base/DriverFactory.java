package base;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;
public class DriverFactory {
	private static final Logger log = LogManager.getLogger(DriverFactory.class);
    static WebDriver driver;

    public static void initDriver() {

        if (driver == null) {

            ConfigReader config = new ConfigReader();
            String browser = config.getBrowser().trim();

            //System.out.println("Launching browser: " + browser);
            log.info("Launching browser "+ browser);

            if (browser.equalsIgnoreCase("chrome")) {

                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();

            } else if (browser.equalsIgnoreCase("edge")) {

                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();

            } else {
               // System.out.println("Invalid browser in config!");
                log.info("Invalid browser in config!");
            }

            driver.manage().window().maximize();
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}