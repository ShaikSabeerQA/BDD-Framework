package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;


public class ExtensionofReviewDate_Test extends ActionEngine {
	String ExcelPath = "./TestData/ExtensionOfReviewDate.xlsx";

	public ExtensionofReviewDate_Test() {
		super(ConfigsReader.getPropValue("applicationUrl"));
	}

	ExcelUtilUpdated excel = new ExcelUtilUpdated(ExcelPath, "ExtensionInitiation");

	@DataProvider(name = "ExtensionOfReviewDate")
	public Object[][] testDataReviewApprovalRegistrationFlow() throws Exception {

		Object[][] obj = new Object[excel.getRowCount()][1];
		for (int i = 1; i <= excel.getRowCount(); i++) {
			HashMap<String, String> testData = excel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}

		return obj;

	}
	// This method is for Extension of review date(Initiation ,approval. and audit
	// trails)

	@Test(priority = 1, dataProvider = "ExtensionOfReviewDate", enabled = true)
	public void ExtensionOfReviewDate(HashMap<String, String> testData) {

		test = extent.createTest("Extension_Of_Review_Date").assignAuthor(ConfigsReader.getPropValue("InitiatorId"))
				.assignCategory("Extension_Of_Review_Date");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company"),
				ConfigsReader.getPropValue("InitiatorId"), ConfigsReader.getPropValue("Initiatorpwd"));
		plantSelection.plant1();
//			test.createNode("ExtensionOfReviewDate").pass("ExtensionOfReviewDate Pass Test");
		extensionOfReviewDate.extensionOfReviewDateInitiation(testData);
	}

}
