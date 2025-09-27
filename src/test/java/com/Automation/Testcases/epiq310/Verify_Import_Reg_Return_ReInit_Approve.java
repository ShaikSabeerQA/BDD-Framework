package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Verify_Import_Reg_Return_ReInit_Approve extends ActionEngine {
	String ExcelPath = "./TestData310/ImportReg_Return_ReInit_Approval.xlsx";

	public Verify_Import_Reg_Return_ReInit_Approve() {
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
		n = 0;
		screenshotCounter = 0;
		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.ImportRegistration_Initiation_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Registration Return

	@Test(priority = 2, dataProvider = "Import_Registration_Approve_AuditTrails", enabled = true)
	public void import_Registration_return(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Return")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Approve");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		newImportRegistration_Apprval_AuditTrails.import_Registation_Return_310V(testData);

		Docsloginpage.docsiqlogout();
	}

//Import Registration Re Initiaiton

	@Test(priority = 3, dataProvider = "Import_Registration_Approve_AuditTrails", enabled = true)
	public void import_Registration_Re_Initiation(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Import_Registration_Re_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		newImportRegistration_Apprval_AuditTrails.ImportRegistration_ReInitiation_310V(testData);
		Docsloginpage.docsiqlogout();
	}

	//// Import Registration Re Initiation Approval

	@Test(priority = 4, dataProvider = "Import_Registration_Approve_AuditTrails", enabled = true)
	public void import_Registration_ReIntiation_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Approve")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Approve");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.import_Approval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Registration Audit trails

	@Test(priority = 5, dataProvider = "Import_Registration_Approve_AuditTrails", enabled = true)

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
