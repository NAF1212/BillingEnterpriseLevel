package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import java.io.FileInputStream;

public class ExcelReader {

	@DataProvider(name = "billingData")
	public static Object[][] getData() throws Exception {

		String path= System.getProperty("user.dir")+"/src/test/java/utils/BillingData.xlsx";
	    FileInputStream fis = new FileInputStream(path);
	           
	    Workbook workbook = new XSSFWorkbook(fis);
	    Sheet sheet = workbook.getSheet("Sheet1");

	    int rows = sheet.getLastRowNum();   // safer

	    int TOTAL_COLUMNS = 14;   // 👈 FIXED COUNT

	    Object[][] data = new Object[rows][TOTAL_COLUMNS];

	    DataFormatter formatter = new DataFormatter();

	    for (int i = 1; i <= rows; i++) {

	        Row row = sheet.getRow(i);

	        for (int j = 0; j < TOTAL_COLUMNS; j++) {

	            if (row == null || row.getCell(j) == null) {
	                data[i - 1][j] = "";
	            } else {
	                data[i - 1][j] =
	                        formatter.formatCellValue(row.getCell(j));
	            }
	        }
	    }

	    workbook.close();
	    return data;
	}
	
}