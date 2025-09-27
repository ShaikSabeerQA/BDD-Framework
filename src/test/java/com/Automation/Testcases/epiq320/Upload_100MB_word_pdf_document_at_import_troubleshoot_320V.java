package com.Automation.Testcases.epiq320;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Upload_100MB_word_pdf_document_at_import_troubleshoot_320V extends ActionEngine {
	
	String ExcelPath = "./TestData320/ImportTroubleshootApprovalandAudittrailsTestData.xlsx";

	public Upload_100MB_word_pdf_document_at_import_troubleshoot_320V() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}
	
	String sheet1 = "Import_Registration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Import_Registartion_Initiation")

	public Object[][] getImportRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}	
	
		
	String sheet2 = "Import_Approval";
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

	// Import Registration Initiation

		@Test(priority = 1, dataProvider = "Import_Registartion_Initiation", enabled = true)
		public void importRegistraion(HashMap<String, String> testData) throws IOException {
			n = 0;
			 
			screenshotCounter = 0;

			test = extent.createTest("Import_Registration_Initiation")

					.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

					.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

			plantSelection.plant1_320();

//			test.createNode("ImportRegistartioninitiation").pass("ImportRegistartioninitiation Pass Test");

			ImportRegistration.RegistrationImport(testData);
			Docsloginpage.docsiqlogout();
			
		}

		// Import Registration Initiation Approval

			@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
		public void Importapproval(HashMap<String, String> testData)
				throws Throwable {

			test = extent.createTest("Import_Registration_Approval")

					.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

					.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

			plantSelection.plant1_320();

//			test.createNode("ImportRegistartionApproval").pass("ImportRegistartionApproval Pass Test");

			ImportRegistrationApproval.import_Approval(testData);

			Docsloginpage.docsiqlogout();
		}
	
	
String sheet3 = "ImportTroubleshoot_Registration";
ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

@DataProvider(name = "ImportTroublesootRegistartioninitiationMain")

public Object[][] getImportTroublesootRegistartioninitiationMain() throws Exception {

	Object[][] obj = new Object[excel3.getRowCount()][1];
	for (int i = 1; i <= excel3.getRowCount(); i++) {
		HashMap<String, String> testData = excel3.getTestDataInMap(i);
		obj[i - 1][0] = testData;
	}
	return obj;
}	


	String sheet4 = "ImportTroubleshoot_MainApproval";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "ImportTroublesootRegistartioninitiationApprovalMain")

	public Object[][] getImportTroublesootRegistartioninitiationApprovalMain() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}	


	String sheet5 = "ImportTroubleshoot_AssReg";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "ImportTroublesoot_Associate_Registartioninitiation")

	public Object[][] getImportTroublesoot_Associate_Registartioninitiation() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}	

	String sheet6 = "ImportTroubleshoot_AssApproval";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "ImportTroublesoot_Associate_Registartion_Approval")

	public Object[][] getImportTroublesoot_Associate_Registartion_Approval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}	


	String sheet7 = "ImportTroubleshoot_AuditTrails";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "ImportTroubleshoot_AuditTrails")

	public Object[][] getImportTroubleshoot_AuditTrails() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}	


	// Import Troubleshoot Registration Initiation Main

	@Test(priority = 3, dataProvider = "ImportTroublesootRegistartioninitiationMain", enabled = true)
	public void import_Troubleshoot_RegistraionMain(HashMap<String, String>testData) throws Throwable {

		test = extent.createTest("Import_Troubleshhot_MainDocument_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshhot_MainDocument_Registration_Initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		ImportTroubleshootRegApprovalAudit.ImportTroubleshoot_RegistrationMain(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Registration Approval Main

	@Test(priority = 4, dataProvider = "ImportTroublesootRegistartioninitiationApprovalMain", enabled = true)
	public void ImportTroubleshoot_ApprovalMain(HashMap<String, String>testData) throws Throwable {

		test = extent.createTest("Import_Troubleshhot_MainDocument_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshhot_MainDocument_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		ImportTroubleshootRegApprovalAudit.ImportTroubleshoot_RegistrationApprovalMain(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Registration Initiation Associate

	@Test(priority = 5, dataProvider = "ImportTroublesoot_Associate_Registartioninitiation", enabled = true)
	public void import_Troubleshoot_RegistraionAssociate(HashMap<String, String>testData) throws Throwable {

			test = extent.createTest("Import_Troubleshhot_Associate Document _Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshhot_Associate Document _Registration_Initiation");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

			plantSelection.plant1_320();


		ImportTroubleshootRegApprovalAudit.ImportTroubleshoot_RegistrationAssociate(testData);
		Docsloginpage.docsiqlogout();
	}

	// Import Troubleshoot Registration Approval Associate

	@Test(priority = 6, dataProvider = "ImportTroublesoot_Associate_Registartion_Approval", enabled = true)
	public void ImportTroubleshoot_ApprovalAssociate(HashMap<String, String>testData) throws Throwable {

		test = extent.createTest("Import_Troubleshhot_AssociateDocument_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshhot_AssociateDocument_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

			ImportTroubleshootRegApprovalAudit.ImportTroubleshoot_RegistrationApprovalAssociate(testData);

		Docsloginpage.docsiqlogout();
	}



	// Import Troubleshoot  Audit Trails

		@Test(priority = 7, dataProvider = "ImportTroubleshoot_AuditTrails", enabled = true)
		public void ImportTroubleshoot_AuditTrails(HashMap<String, String>testData) throws Throwable {

			test = extent.createTest("Import_Troubleshoot_AuditTrails")

					.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

					.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Troubleshoot_AuditTrails");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

			plantSelection.plant1_320();
			ImportTroubleshootAuditTrails.Throubleshoot_AuditTrails(testData);

			Docsloginpage.docsiqlogout();
		}

}
