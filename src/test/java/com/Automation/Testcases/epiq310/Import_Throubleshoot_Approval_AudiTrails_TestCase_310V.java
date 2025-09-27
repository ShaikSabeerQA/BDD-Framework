package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Import_Throubleshoot_Approval_AudiTrails_TestCase_310V extends ActionEngine {

	String ExcelPath = "./TestData310/ImportTroubleshootApprovalandAudittrailsTestData.xlsx";

	public Import_Throubleshoot_Approval_AudiTrails_TestCase_310V() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));

	}

	// Import Registration Initiation

	String sheet1 = "Import_Registration_App_Audit";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Import_Registartion_initiation")

	public Object[][] getImportRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "Import_Registartion_initiation", enabled = true)
	public void importRegistraion(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.ImportRegistration_Initiation_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Registration Initiation Approval

	String sheet2 = "Import_Registration_App_Audit";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "Import_Registartion_Approval")

	public Object[][] getImportRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
	public void Importapproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.import_Approval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Registration Initiation Main

	String sheet3 = "ImportTroubleshoot_Reg_App_Audi";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "Import_Troubleshoot_Registartion_initiation")

	public Object[][] getImporttroubleshootRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "Import_Troubleshoot_Registartion_initiation", enabled = true)
	public void import_Troubleshoot_RegistraionMain(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Troubleshoot_Registartion_Initiation_MainDocument")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshoot_Registartion_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version
				.ImportTroubleshoot_RegistrationMain_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Registration Approval Main

	String sheet4 = "ImportTroubleshoot_Reg_App_Audi";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "ImportTroublesootRegistartioninitiationApprovalMain")

	public Object[][] getImporttroubleshootRegistrationApprovalmain() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "ImportTroublesootRegistartioninitiationApprovalMain", enabled = true)
	public void ImportTroubleshoot_ApprovalMain(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Troubleshhot_MainDocument_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Import_Troubleshhot_MainDocument_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version
				.ImportTroubleshoot_RegistrationApprovalMain_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Registration Initiation Associate

	String sheet5 = "ImportTroubleshoot_Reg_App_Audi";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "ImportTroublesoot_Associate_Registartioninitiation")

	public Object[][] getImportTroublesootRegistartioninitiationAssociate() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "ImportTroublesoot_Associate_Registartioninitiation", enabled = true)
	public void import_Troubleshoot_RegistraionAssociate(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Troubleshhot_Associate Document _Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Import_Troubleshhot_Associate Document _Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version
				.ImportTroubleshoot_RegistrationAssociate_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Registration Approval Associate

	String sheet6 = "ImportTroubleshoot_Reg_App_Audi";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "ImportTroubleshoot_Associate_Registartion_Approval")

	public Object[][] getImportTroublesootRegistartionapprovalAssociate() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "ImportTroubleshoot_Associate_Registartion_Approval", enabled = true)
	public void ImportTroubleshoot_ApprovalAssociate(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Troubleshoot_AssociateDocument_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Import_Troubleshoot_AssociateDocument_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version
				.ImportTroubleshoot_RegistrationApprovalAssociate_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Audit Trails

	String sheet7 = "ImportTroubleshoot_Reg_App_Audi";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "ImportTroubleshoot_AuditTrails")

	public Object[][] getImportTroubleshootAuditTrails() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "ImportTroubleshoot_AuditTrails", enabled = true)
	public void ImportTroubleshoot_AuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Troubleshoot_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshoot_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version.ImportThroubleshoot_AuditTrails_310(testData);

		Docsloginpage.docsiqlogout();
	}
}
