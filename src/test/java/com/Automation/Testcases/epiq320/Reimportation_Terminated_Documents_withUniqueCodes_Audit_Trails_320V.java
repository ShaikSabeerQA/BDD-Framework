package com.Automation.Testcases.epiq320;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Reimportation_Terminated_Documents_withUniqueCodes_Audit_Trails_320V extends ActionEngine {

	String ExcelPath = "./TestData320/Reimportation_TerminatedDocuments_UniqueCodes _Audit Trails_320.xlsx";

	public Reimportation_Terminated_Documents_withUniqueCodes_Audit_Trails_320V() {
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

//		test.createNode("ImportRegistartioninitiation").pass("ImportRegistartioninitiation Pass Test");

		ImportRegistration.RegistrationImport(testData);
		Docsloginpage.docsiqlogout();

	}

	// Import Registration Initiation Approval

	@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
	public void Importapproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		// test.createNode("ImportRegistartionApproval").pass("ImportRegistartionApproval
		// Pass Test");

		ImportRegistrationApproval.import_Approval(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Termination Registration Initiation

	String sheet3 = "ImportTermination_Reg";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "Import_Termination_Registartion_initiation")

	public Object[][] getTerminationRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Import Termination Registration Initiation

	@Test(priority = 3, dataProvider = "Import_Termination_Registartion_initiation", enabled = true)
	public void Import_Termination_Registration(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Termination_Registartion_initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Termination_Registartion_initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		ReImportation_Terminated_Documents_withUniqueCodes_320Version.Import_TerminationRegistration_320(testData);
		Docsloginpage.docsiqlogout();
	}

	// Import Termination Registration Approval

	String sheet4 = "ImportTermination_Approval";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "Import_Termination_Registartion_Approval")

	public Object[][] getTerminationRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Import Termination Registration Approval

	@Test(priority = 4, dataProvider = "Import_Termination_Registartion_Approval", enabled = true)
	public void Import_Termination_RegistrationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Termination_Registartion_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Termination_Registartion_initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		ReImportation_Terminated_Documents_withUniqueCodes_320Version.Import_TerminationApproval_320(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Termination AuditTrails

	String sheet5 = "ImportTermination_AuditTrails";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "Import_Termination_AuditTrails")

	public Object[][] getTerminationAuditTrails() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Import Termination Audit Trails

	@Test(priority = 5, dataProvider = "Import_Termination_AuditTrails", enabled = true)
	public void Import_TerminationAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("Import_Termination_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Termination_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

//		.createNode("Import_Termination_AuditTrails").pass("Import_Termination_AuditTrails Pass Test");

		ReImportation_Terminated_Documents_withUniqueCodes_320Version.ImportTerminationAuditTrials_320(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet6 = "Import_Registration";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "Terminated_Uniquecode_ImportRegistartioninitiation")

	public Object[][] getImportRegistartioninitiationwithterminateddoc() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	
	
	
	@Test(priority = 6, dataProvider = "Terminated_Uniquecode_ImportRegistartioninitiation", enabled = true)
	public void TerminatedUniquecode_Re_importRegistraion(String mainDocumentType, String description,
			String maindocumenttype, String documentrepositiory, String repotitle, String findRepositorySection,
			String findRepositorySectionTitle, String documentuniquecode, String documenttitle,
			String previousdocumentnumber, String revisionchangedetails, String changecontrolnumber,
			String documentcode, String assdocumentucode, String associateddocumenttype, String anndoctitle,
			String Annexure) throws IOException {

		test = extent.createTest("Terminated_Uniquecode_Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Terminated_Uniquecode_Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

//		test.createNode("ImportRegistartioninitiation").pass("ImportRegistartioninitiation Pass Test");

		ImportRegistration.ImportRegistrationwith_TerminatedUniquecode(mainDocumentType, description, maindocumenttype,
				documentrepositiory, repotitle, findRepositorySection, findRepositorySectionTitle, documentuniquecode,
				documenttitle, previousdocumentnumber, revisionchangedetails, changecontrolnumber, documentcode,
				assdocumentucode, associateddocumenttype, anndoctitle, Annexure);
		Docsloginpage.docsiqlogout();

	}

}
