package driver;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.ElementMeta;
import base.LocatorDB;

public class SelfHealingDriver {

	WebDriver driver;

    public SelfHealingDriver(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement findElement(By locator, String elementName) {

        try {

            return driver.findElement(locator);

        } catch (NoSuchElementException e) {

            System.out.println("Locator failed for: " + elementName);

            // Fetch stored metadata
            ElementMeta meta = LocatorDB.get(elementName);

            List<WebElement> elements = driver.findElements(By.tagName(meta.getTag()));

            for(WebElement el : elements) {

                if(el.getText().equals(meta.getText())) {

                    return el;
                }
            }

            throw new NoSuchElementException("Element not recovered");

        }
    }
}