package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.epam.healenium.SelfHealingDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.Arrays;

public class DriverFactory {

    // ✅ Thread-safe Healenium driver
    private static ThreadLocal<SelfHealingDriver> driver = new ThreadLocal<>();

    public static void initDriver(String browser) {

        WebDriver delegate;

        switch (browser.toLowerCase()) {

            case "chrome":
                WebDriverManager.chromedriver().setup();

                ChromeOptions chromeOptions = new ChromeOptions();

                // 🔥 IMPORTANT FIXES for your loader issue
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                chromeOptions.addArguments("--disable-features=SameSiteByDefaultCookies");
                chromeOptions.addArguments("--disable-features=CookiesWithoutSameSiteMustBeSecure");
                chromeOptions.addArguments("--disable-infobars");

                // 🔐 Avoid detection
                chromeOptions.setExperimentalOption("excludeSwitches",
                        Arrays.asList("enable-automation"));
                chromeOptions.setExperimentalOption("useAutomationExtension", false);

                // 🔓 Handle insecure site (your "Not Secure" issue)
                chromeOptions.setAcceptInsecureCerts(true);

                delegate = new ChromeDriver(chromeOptions);
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();

                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--start-maximized");

                delegate = new EdgeDriver(edgeOptions);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();

                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--start-maximized");

                delegate = new FirefoxDriver(firefoxOptions);
                break;

            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        // 🔥 Wrap with Healenium
        SelfHealingDriver healingDriver = SelfHealingDriver.create(delegate);
        driver.set(healingDriver);

        // ✅ Basic setup
        getDriver().manage().deleteAllCookies();

        System.out.println("✅ Healenium Driver Initialized: " + getDriver().getClass());
    }

    public static SelfHealingDriver getDriver() {

        if (driver.get() == null) {
            throw new RuntimeException("Driver not initialized. Call initDriver() first.");
        }

        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
            System.out.println("🧹 Driver closed");
        }
    }
}