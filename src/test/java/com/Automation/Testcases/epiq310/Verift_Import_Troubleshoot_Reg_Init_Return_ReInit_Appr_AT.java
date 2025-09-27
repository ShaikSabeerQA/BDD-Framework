package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class Verift_Import_Troubleshoot_Reg_Init_Return_ReInit_Appr_AT extends ActionEngine {
	String ExcelPath = "./TestData310/ImportTroubleshootReg_ReInit_Approval_AuditTrails.xlsx";

	public Verift_Import_Troubleshoot_Reg_Init_Return_ReInit_Appr_AT() {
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

	// Import Troubleshoot Registration Return Transaction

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
				.ImportTroubleshoot_Registration_Return_Main_310(testData);
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// Import Troubleshoot Registration Re Initiaiton Main

	@Test(priority = 5, dataProvider = "Import_Troubleshoot_Registartion_initiation", enabled = true)
	public void import_Troubleshoot_Registraion_ReInitiaiton_Main(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Troubleshoot_Registartion_Initiation_MainDocument")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshoot_Registartion_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version
				.ImportTroubleshoot_Registration_Re_Initiation_Main_310(testData);
		Docsloginpage.docsiqlogout();

	}

	// Import Troubleshoot Registration Re Initiaiton Approve Main

	@Test(priority = 6, dataProvider = "ImportTroublesootRegistartioninitiationApprovalMain", enabled = true)
	public void ImportTroubleshoot_ReInitiation_ApprovalMain(HashMap<String, String> testData) throws Throwable {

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

	// Import Troubleshoot Registration Asscociate Doc

	@DataProvider(name = "ImportTroublesoot_Associate_Registartioninitiation")

	public Object[][] getImportTroublesootRegistartioninitiationAssociate() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "ImportTroublesoot_Associate_Registartioninitiation", enabled = true)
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

	// Import Troubleshoot Registration Return Associate

	@DataProvider(name = "ImportTroubleshoot_Associate_Registartion_Approval")

	public Object[][] getImportTroublesootRegistartionapprovalAssociate() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "ImportTroubleshoot_Associate_Registartion_Approval", enabled = true)
	public void ImportTroubleshoot_Return_Associate(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Troubleshoot_AssociateDocument_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Import_Troubleshoot_AssociateDocument_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version
				.ImportTroubleshoot_Registration_Return_Associate_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Registration Re Inititation Associate

	@Test(priority = 9, dataProvider = "ImportTroublesoot_Associate_Registartioninitiation", enabled = true)
	public void import_Troubleshoot_Registration_ReIntiaiton_Associate(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Import_Troubleshhot_Associate Document _Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Import_Troubleshhot_Associate Document _Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version
				.ImportTroubleshoot_Registration_ReInitiation_Associate_310(testData);
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// Import Troubleshoot Re Initiation Approve Associate

	@Test(priority = 10, dataProvider = "ImportTroubleshoot_Associate_Registartion_Approval", enabled = true)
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

	String[] sheets = { "Import_Registration_App_Audit", "ImportTroubleshoot_Reg_App_Audi" }; // Add more sheet names as
																								// needed
	ExcelUtilUpdated[] excelUtils = new ExcelUtilUpdated[sheets.length];

	{
		for (int i = 0; i < sheets.length; i++) {
			excelUtils[i] = new ExcelUtilUpdated(ExcelPath, sheets[i]);
		}
	}

	@DataProvider(name = "ImportTroubleshoot_AuditTrails")
	public Object[][] getdocument_preparation_Request() throws Exception {
		Object[][] obj = new Object[excelUtils[0].getRowCount()][1];
		for (int i = 1; i <= excelUtils[0].getRowCount(); i++) {
			HashMap<String, String> testData = new HashMap<>();
			for (ExcelUtilUpdated excelUtil : excelUtils) {
				testData.putAll(excelUtil.getTestDataInMap(i));
			}
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 11, dataProvider = "ImportTroubleshoot_AuditTrails", enabled = true)
	public void ImportTroubleshoot_AuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Troubleshoot_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshoot_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImport_Throubleshoot_Approval_AudiTrails_TestCase_310Version
				.ImportThroubleshoot_AuditTrails_310_WithValidations(testData);

		Docsloginpage.docsiqlogout();
	}

}
