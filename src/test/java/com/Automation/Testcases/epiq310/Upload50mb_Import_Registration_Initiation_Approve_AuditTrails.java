package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Upload50mb_Import_Registration_Initiation_Approve_AuditTrails extends ActionEngine {

	String ExcelPath = "./TestData310/ImportRegistrationApprovalandAuditTrails.xlsx";

	public Upload50mb_Import_Registration_Initiation_Approve_AuditTrails() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));

	}

	// Import Registration Initiation

	String sheet1 = "Import_Registration_App_Audit";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Import_Registration_Approve_AuditTrails")

	public Object[][] getImportRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "Import_Registration_Approve_AuditTrails", enabled = true)
	public void import_Registration_Initiation(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.upload50MB_ImportRegistration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 2, dataProvider = "Import_Registration_Approve_AuditTrails", enabled = true)
	public void import_Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Approve")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Approve");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.import_Approval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 3, dataProvider = "Import_Registration_Approve_AuditTrails", enabled = true)

	public void import_Registration_AuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.import_audittrials_310V(testData);

		Docsloginpage.docsiqlogout();
	}

}
