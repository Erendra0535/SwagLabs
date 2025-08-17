package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String filePath = "./testData/LoginData.xlsx";
        return ExcelUtils.getData(filePath, "Sheet1");
    }

}


