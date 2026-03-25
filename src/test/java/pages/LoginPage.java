package pages;

import org.openqa.selenium.WebDriver;
import base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    //@FindBy(id = "inputEmail")
    @FindBy(xpath = "//input[contains(@type,'email')]")
    private WebElement usernameField;

    //@FindBy(id = "inputPassword")
    @FindBy(xpath = "//input[contains(@type,'password')]")
    private WebElement passwordField;

    //@FindBy(id = "loginButton")
    @FindBy(xpath = "//div[contains(@role,'button')]/span")
    private WebElement loginButton;

    public void login(String inputEmail, String inputPassword) {

        sendKeys(usernameField, inputEmail);
        sendKeys(passwordField, inputPassword);
        click(loginButton);
    }
}