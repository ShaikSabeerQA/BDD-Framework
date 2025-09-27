package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Doc100MBUpload_Completeaudittrails extends ActionEngine {

	String ExcelPath = "./TestData320/100MB_CompleteAuditTrails.xlsx";

	public Doc100MBUpload_Completeaudittrails() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	
	
	String sheet1 = "100MB_CompleteAudit";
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
	public void documentcorrection_CompleteAudit(HashMap<String, String> testData) throws Throwable {
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("DocumentCorrection_CompleteAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentCorrection_CompleteAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		Dc_CompleteAuditTrails.CompleteAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}


}
