package pages;

import base.BasePage;
import utils.WindowManager;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AddBill extends BasePage {

	private WebDriverWait wait;

	public AddBill(WebDriver driver) {
		super(driver);
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		PageFactory.initElements(driver, this);
	}

	/* ================= LOCATORS ================= */
	@FindBy(id = "mainLoader")
	private WebElement loader;
	
	@FindBy(xpath = "//div[@class='title' and normalize-space()='Billing']")
	private WebElement billingModule;

	@FindBy(xpath = "//span[normalize-space()='Billings']")
	private WebElement billingsMenu;

	@FindBy(id = "billings")
	private WebElement billingsOption;

	@FindBy(id = "inputTripDetails")
	private WebElement tripInput;

	@FindBy(id = "inputBillNumber")
	private WebElement billNumberInput;

	@FindBy(xpath = "(//select[@id='term'])[2]")
	private WebElement termDropdown;

	@FindBy(id = "inputSequence")
	private WebElement sequenceInput;

	@FindBy(xpath = "//input[@name='S_input']")
	private WebElement shipperInput;

	@FindBy(xpath = "//input[@name='C_input']")
	private WebElement consigneeInput;

	@FindBy(xpath = "//input[@name='T_input']")
	private WebElement thirdPartyInput;

	@FindBy(xpath = "//input[contains(@id,'inputqty_')]")
	private List<WebElement> quantityInputs;

	@FindBy(xpath = "//div[@class='form-group labelWhiteBg']//input[@id='inputpiece_0']")
	private List<WebElement> piecesInputs;

	@FindBy(xpath = "//input[contains(@id,'inputcuft_')]")
	private List<WebElement> cuftInputs;

	@FindBy(xpath = "//input[contains(@id,'inputdescription_')]")
	private List<WebElement> descriptionInputs;

	@FindBy(id = "inputWeight")
	private WebElement weightInput;

	@FindBy(id = "calcButton")
	private WebElement calculateBtn;

	@FindBy(id = "btnPublish")
	private WebElement publishBtn;

	/* ================= COMMON METHODS ================= */

	private void selectSuggestion() {
		WebElement option = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(@class,'suggestion-item')]")));
		option.click();
	}

	/* ================= BUSINESS METHOD ================= */

	public void createBill(String trip, String billNo, String term, String sequence, String shipper, String consignee,
			String thirdParty, String quantity, String pieces, String cuft, String description, String weight) {

		openBillingSection();
		enterTrip(trip);
		enterBillNumber(billNo);
		selectTerm(term);
		enterSequence(sequence);

		selectShipperById(shipper);
		selectConsignee(consignee);
		enterThirdParty(thirdParty);

		enterLineItem(quantity, pieces, cuft, description);

		enterWeight(weight);

		calculate();
		publish();
	}

	/* ================= SMALL REUSABLE ACTIONS ================= */
	
	public void clickOnBillingModule() {
		waitForClickable(billingModule);
		isClickable(billingModule);
		click(billingModule);
		WindowManager.switchToNewTab(driver);

	    // Wait for page load
		waitForFullPageLoad();

	}
	public void switchToNewTab() {

	    String original = driver.getWindowHandle();

	    wait.until(driver -> driver.getWindowHandles().size() > 1);

	    for (String window : driver.getWindowHandles()) {
	        if (!window.equals(original)) {
	            driver.switchTo().window(window);
	        }
	    }
	}

	public void openBillingSection() {
		waitForLoaderToDisappear();
		waitForJQueryToLoad();
		click(billingsMenu);
		click(billingsOption);
		waitForFullPageLoad();
	}

	public void enterTrip(String trip) {
		waitForFullPageLoad();
		waitForJQueryToLoad();
		waitForVisibility(tripInput);
		sendKeys(tripInput, trip);
		tripInput.sendKeys(Keys.ENTER);
		waitForLoaderToDisappear(); // if trip triggers API call
	}

	public void enterBillNumber(String billNo) {
		sendKeys(billNumberInput, billNo);
		billNumberInput.sendKeys(Keys.TAB);
		waitForFullPageLoad();
		waitForJQueryToLoad();
		
	}

	public void selectTerm(String term) {
		waitForVisibility(termDropdown);
		new Select(termDropdown).selectByVisibleText(term);
	}

	public void enterSequence(String sequence) {
		sendKeys(sequenceInput, sequence);
	}

	public void selectShipperById(String shipper) {

		sendKeys(shipperInput, shipper);

		// Wait for ANY suggestion item globally
		WebElement firstOption = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(@class,'suggestion-item')]")));

		// Scroll to avoid interception
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", firstOption);

		// Use JS click (more stable for Angular)
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstOption);
	}

	
	public void selectConsignee(String consignee) {
		sendKeys(consigneeInput, consignee);
		selectSuggestion();
	}

	
	public void enterThirdParty(String thirdParty) {
		sendKeys(thirdPartyInput, thirdParty);
		selectSuggestion();
	}

	public void enterLineItem(String qty, String pieces, String cuft, String description) {

		sendKeys(quantityInputs.get(0), qty);
		sendKeys(piecesInputs.get(0), pieces);
		sendKeys(cuftInputs.get(0), cuft);
		sendKeys(descriptionInputs.get(0), description);
	}

	public void enterWeight(String weight) {
		sendKeys(weightInput, weight);
	}

	public void calculate() {
		click(calculateBtn);
	}

	public void publish() {
		click(publishBtn);
	}

}