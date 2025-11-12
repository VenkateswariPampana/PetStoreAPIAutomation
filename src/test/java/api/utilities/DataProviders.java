package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "Data")
	public String[][] getAllData() throws IOException {
	    String path = System.getProperty("user.dir") + "//src//test//resources//Userdata.xlsx";
	    ExcelUtils utils = new ExcelUtils(path);
	    int rownum = utils.getRowCount("Sheet1");
	    int colcount = utils.getCellCount("Sheet1", 1);
	    
	    String[][] apiData = new String[rownum][colcount];
	    
	    for (int i = 1; i <= rownum; i++) { // assuming rows start from 1
	        for (int j = 0; j < colcount; j++) {
	            apiData[i - 1][j] = utils.getCellData("Sheet1", i, j);
	        }
	    }
	    return apiData;
	}

	@DataProvider(name = "Usernames")
	public String[] getUsernames() throws IOException {
	    String path = System.getProperty("user.dir") + "//src//test//resources//Userdata.xlsx";
	    ExcelUtils utils = new ExcelUtils(path);
	    int rownum = utils.getRowCount("Sheet1");
	    
	    String[] apiData = new String[rownum];
	    
	    for (int i = 1; i <= rownum; i++) { // match your row count logic
	        apiData[i - 1] = utils.getCellData("Sheet1", i, 1);
	    }
	    return apiData;
	}
}
