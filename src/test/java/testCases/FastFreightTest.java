package testCases;

import base.BaseTest;
import configReader.*;
import driver.DriverFactory;
import pages.LoginPage;
import pages.AddBill;
import utils.ExcelReader;
import utils.ExtentManager;
import utils.ScreenshotUtil;
import com.aventstack.extentreports.*;

import org.testng.annotations.Test;


public class FastFreightTest extends BaseTest {
	

    @Test(dataProvider = "billingData",
          dataProviderClass = ExcelReader.class)
    public void createFreightBill(String trip,
                                  String billNo,
                                  String term,
                                  String sequence,
                                  String shipper,
                                  String consignee,
                                  String thirdParty,
                                  String stampCheck,
                                  String quantity,
                                  String pieces,
                                  String cuft,
                                  String description,
                                  String weight,
                                  String scaledWeight) throws Exception {

        ExtentReports extent = ExtentManager.getInstance();
        ExtentTest test = extent.createTest("Freight Bill: " + billNo);

        LoginPage login = new LoginPage(DriverFactory.getDriver());
        AddBill addBill = new AddBill(DriverFactory.getDriver());
        
        String parentWindow = driver.getWindowHandle();

        try {

            login.login(
                    ConfigLoader.get("inputEmail"),
                    ConfigLoader.get("inputPassword"));
            
            
            addBill.clickOnBillingModule();
     
            addBill.createBill(
                    trip,
                    billNo,
                    term,
                    sequence,
                    shipper,
                    consignee,
                    thirdParty,
                    quantity,
                    pieces,
                    cuft,
                    description,
                    weight
            );

            test.pass("Freight Bill Created Successfully");

        } catch (Exception e) {

            String path = ScreenshotUtil.capture(billNo);

            test.fail(e.getMessage())
                .addScreenCaptureFromPath(path);

            throw e;
        }

        driver.switchTo().window(parentWindow);
        extent.flush();
    }
      
    
}