package utils;

import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;

public final class ScreenshotUtil {

    public static String capture(String testName) throws IOException {
    	
    	TakesScreenshot tScreenshot = (TakesScreenshot)driver.DriverFactory.getDriver();
    	File srcFile = tScreenshot.getScreenshotAs(OutputType.FILE);
    	
    	String path= "screenshots/" + testName + ".png";
    	File destFile = new File(path);
    	FileUtils.copyFile(srcFile, destFile);
    	
		return path;
    	
		
	}

	public static String captureScreenshot(WebDriver driver, String methodName) {
		// TODO Auto-generated method stub
		return null;
	}

}
