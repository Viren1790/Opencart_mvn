package utilities;

import org.testng.annotations.DataProvider;

public class Data_provider {
	@DataProvider(name = "LoginData")
	public Object[][] getData() throws Exception {

	    String path = System.getProperty("user.dir") + "/testData/opencart_test_datafile.xlsx";

	    Excelutility xl = new Excelutility(path);

	    int rows = xl.getRowCount("Sheet1");
	    int cols = xl.getCellCount("Sheet1", 1);

	    Object[][] data = new Object[rows][cols];

	    for (int i = 1; i <= rows; i++) {
	        for (int j = 0; j < cols; j++) {
	            data[i - 1][j] = xl.getCellData("Sheet1", i, j);
	        }
	    }

	    return data;
	}
}