package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Doc50MB_Upload_Completeaudittrails extends ActionEngine {

	String ExcelPath = "./TestData310/Doc50MB_Upload_Completeaudittrails.xlsx";

	public Doc50MB_Upload_Completeaudittrails() {

		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	String sheet1 = "50MB_CompleteAudit";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Documentcorrection_CompleteAuditTrails")

	public Object[][] getDocumentcorrection_CompleteAuditTrails() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Correction Complete Audit Trails

	@Test(priority = 1, dataProvider = "Documentcorrection_CompleteAuditTrails", enabled = true)
	public void completeAuditTrails(HashMap<String, String> testData) throws Throwable {

		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("CompleteAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "CompleteAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		Upload50MBdocument_CompleteAuditTrails_310Version.Upload50MB_CompleteAuditTrails(testData);

		Docsloginpage.docsiqlogout();
	}

}
