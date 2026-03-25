package base;

import java.time.Duration;

import org.openqa.selenium.*;
import org.testng.annotations.*;

import configReader.ConfigLoader;
import driver.DriverFactory;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void setup() {

		String browser = ConfigLoader.get("browser");
		String url = ConfigLoader.get("url");

		if (browser == null || url == null) {
			throw new RuntimeException("Browser or URL missing in config file");
		}

		DriverFactory.initDriver(browser);

		driver = DriverFactory.getDriver();
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		
		driver.get(ConfigLoader.get("url"));
	}

	@AfterMethod(enabled = false)
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}
