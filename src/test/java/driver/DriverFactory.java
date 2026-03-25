package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.epam.healenium.SelfHealingDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void initDriver(String browser) {

		WebDriver delegate;

		switch (browser.toLowerCase()) {

		case "chrome":
			WebDriverManager.chromedriver().setup();
			delegate = new ChromeDriver();
			break;

		case "edge":
			WebDriverManager.edgedriver().setup();
			delegate = new EdgeDriver();
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			delegate = new FirefoxDriver();
			break;

		default:
			throw new RuntimeException("Browser not supported: " + browser);
		}

		// Wrap WebDriver with SelfHealingDriver
		WebDriver healingDriver = SelfHealingDriver.create(delegate);

		driver.set(healingDriver);

		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void quitDriver() {

		if (driver.get() != null) {
			driver.get().quit();
			driver.remove();
		}
	}
}