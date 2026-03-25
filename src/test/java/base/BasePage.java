package base;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import configReader.ConfigLoader;

import java.time.Duration;

public class BasePage {

	protected WebDriver driver;
	protected WebDriverWait wait;

	//Constructor
	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(ConfigLoader.get("explicitWait"))));
	}
	/* ================= COMMON UTILITIES ================= */

	// =============================
	// Wait for Page Load
	// =============================
	public void waitForPageToLoad() {
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
	}

	//Proper Page Load Wait
	protected void waitForFullPageLoad() {

	    wait.until(driver -> 
	        ((JavascriptExecutor) driver)
	        .executeScript("return document.readyState")
	        .equals("complete"));

	    waitForJQueryToLoad();
	}
	protected void waitForJQueryToLoad() {
	    try {
	        wait.until(driver ->
	            (Boolean) ((JavascriptExecutor) driver)
	            .executeScript("return jQuery.active == 0"));
	    } catch (Exception ignored) {}
	}
	// =============================
	// Wait for Loader to Disappear
	// =============================
	public void waitForLoaderToDisappear() {
		try {
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".spinner")));
		} catch (Exception e) {
			System.out.println("Loader not present or already disappeared");
		}
	}

	// =============================
	// Wait for Visibility
	// =============================
	public WebElement waitForVisibility(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// =============================
	// Wait for Clickable
	// =============================
	public WebElement waitForClickable(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	// =============================
	// Safe Click
	// =============================
	public void click(WebElement element) {

		waitForPageToLoad();
		waitForLoaderToDisappear();

		try {
			waitForClickable(element).click();
		} catch (ElementClickInterceptedException e) {
			System.out.println("Normal click failed, using JS click");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", element);
		}
	}

	// =============================
	// Send Keys
	// =============================
	public void sendKeys(WebElement element, String text) {

		waitForPageToLoad();
		waitForLoaderToDisappear();

		WebElement el = waitForVisibility(element);
		el.clear();
		el.sendKeys(text);
	}

	// =============================
	// Get Text
	// =============================
	public String getText(WebElement element) {

		waitForPageToLoad();
		waitForLoaderToDisappear();

		return waitForVisibility(element).getText();
	}

	// =============================
	// Scroll To Element
	// =============================
	public void scrollToElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	// =============================
	// Wait for Invisibility
	// =============================
	public void waitForInvisibility(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	// =============================
	// Check Clickable
	// =============================
	public boolean isClickable(WebElement element) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// =============================
	// Select By Visible Text
	// =============================
	protected void selectByVisibleText(WebElement element, String text) {

		waitForVisibility(element);

		Select select = new Select(element);
		select.selectByVisibleText(text);
	}
	//Fluent Wait for Slow Network
	
	protected WebElement waitWithPolling(By locator) {

	    Wait<WebDriver> fluentWait = new FluentWait<>(driver)
	            .withTimeout(Duration.ofSeconds(90))
	            .pollingEvery(Duration.ofSeconds(2))
	            .ignoring(NoSuchElementException.class)
	            .ignoring(StaleElementReferenceException.class);

	    return fluentWait.until(
	            ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	//Safe Click
	protected void safeClick(WebElement element) {

	    try {
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	        element.click();
	    } catch (Exception e) {
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].click();", element);
	    }
	}
	//Handle Stale Element (Common in Slow Network)
	protected void sendKeysWithRetry(WebElement element, String value) {

	    int attempts = 0;

	    while (attempts < 3) {
	        try {
	            element.clear();
	            element.sendKeys(value);
	            break;
	        } catch (StaleElementReferenceException e) {
	            attempts++;
	        }
	    }
	}

}
