package com.Automation.Testcases.epiq310;

import java.util.HashMap;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Verify_The_Preview_Existing_Document_Field_At_Complete_AuditTrails_310V extends ActionEngine {

	String ExcelPath = "./TestData310/100MB_CompleteAuditTrails.xlsx";

	public Verify_The_Preview_Existing_Document_Field_At_Complete_AuditTrails_310V() {

		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));

	}

	String sheet1 = "100MB_CompleteAudit";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Documentcorrection_CompleteAuditTrails")

	public Object[][] getCompleteaudittrails() throws Exception {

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

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentCorrection_CompleteAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		Complete_Audit_trails_310Version.CompleteAuditTrails_310(testData);
		Docsloginpage.docsiqlogout();

	}

}
