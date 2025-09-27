package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class upload_LessThan_50mb_for_pdf_And_50mb_Word_For_Source_Document_At_Import_And_Revise_The_Document
		extends ActionEngine {

	String ExcelPath = "./TestData310/upload_LessThan_50mb_for_pdf_And_50mb_Word_For_Source_Document_At_Import_And_Revise_The_Document.xlsx";

	public upload_LessThan_50mb_for_pdf_And_50mb_Word_For_Source_Document_At_Import_And_Revise_The_Document() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	// Import Registration Initiation

	String Importsheet = "Import_Registration_App_Audit";
	ExcelUtilUpdated ImportExcel = new ExcelUtilUpdated(ExcelPath, Importsheet);

	@DataProvider(name = "Import_Registration_Approve_AuditTrails")

	public Object[][] getImportRegistration() throws Exception {

		Object[][] obj = new Object[ImportExcel.getRowCount()][1];
		for (int i = 1; i <= ImportExcel.getRowCount(); i++) {
			HashMap<String, String> testData = ImportExcel.getTestDataInMap(i);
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

		newImportRegistration_Apprval_AuditTrails.ImportRegistration_Initiation_310V(testData);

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

	String PreparationRequestSheet = "PreparationRequest_Init_Approve";
	ExcelUtilUpdated PreparationRequestExcel = new ExcelUtilUpdated(ExcelPath, PreparationRequestSheet);

	@DataProvider(name = "PreparationRequest_Registration_Inititiation_Approve")

	public Object[][] getDocument_PreparationRequest_Registraion_Initiation() throws Exception {

		Object[][] obj = new Object[PreparationRequestExcel.getRowCount()][1];
		for (int i = 1; i <= PreparationRequestExcel.getRowCount(); i++) {
			HashMap<String, String> testData = PreparationRequestExcel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Request Registration Revision
	// .................................................................//
	@Test(priority = 3, dataProvider = "PreparationRequest_Registration_Inititiation_Approve", enabled = true)
	public void Document_PreparationRequest_Registration_Initiation(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("DocumentRevision_PreparationRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PreparationRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		RevisionFlow_PreparationRequest.PreparationRequest_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

//................................... Preparation Request Registration Approval ..................................................................................	

	@Test(priority = 4, dataProvider = "PreparationRequest_Registration_Inititiation_Approve", enabled = true)
	public void Document_PreparationRequestRegistraionInitiationApproval(HashMap<String, String> testData) {

		test = extent.createTest("DocumentRevision_PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PreparationRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		RevisionFlow_PreparationRequest.PreparationRequest_Registration_Approve(testData);

		Docsloginpage.docsiqlogout();
	}

	String PreparationSheet = "Preparation_Init_Approve";
	ExcelUtilUpdated PreparationExcel = new ExcelUtilUpdated(ExcelPath, PreparationSheet);

	@DataProvider(name = "Preparation_Registration_Inititiation_Approve")

	public Object[][] getdocumentrevision_Preparation_Registration() throws Exception {

		Object[][] obj = new Object[PreparationExcel.getRowCount()][1];
		for (int i = 1; i <= PreparationExcel.getRowCount(); i++) {
			HashMap<String, String> testData = PreparationExcel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "Preparation_Registration_Inititiation_Approve", enabled = true)
	public void documentrevision_Preparation_Registraion_Initiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_Preparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_Preparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		RevisionFlow_Preparation.Preparation_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 6, dataProvider = "Preparation_Registration_Inititiation_Approve", enabled = true)
	public void documentrevision_Preparation_Registraion_Approval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_Preparation_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_Preparation_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		RevisionFlow_Preparation.Preparation_Registration_Approve(testData);

		Docsloginpage.docsiqlogout();
	}

	String PublishSheet = "Publish_Init_Approve";
	ExcelUtilUpdated PublishExcel = new ExcelUtilUpdated(ExcelPath, PublishSheet);

	@DataProvider(name = "Publish_Registration_Inititiation_Approve")

	public Object[][] getdocumentrevision_PublishRegistraionInitiation() throws Exception {

		Object[][] obj = new Object[PublishExcel.getRowCount()][1];
		for (int i = 1; i <= PublishExcel.getRowCount(); i++) {
			HashMap<String, String> testData = PublishExcel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "Publish_Registration_Inititiation_Approve", enabled = true)
	public void documentrevision_PublishRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_Publish_Registration_Initiaton")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_Publish_Registration_Initiaton");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		RevisionFlow_Publish.Revision_documentPublishInitiation(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 8, dataProvider = "Publish_Registration_Inititiation_Approve", enabled = true)
	public void documentrevision_Preparation_Approval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_Publish_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_Publish_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		RevisionFlow_Publish.RevisionDocument_publishApproval(testData);

		Docsloginpage.docsiqlogout();
	}

	String PrintRequestSheet = "PrintRequest_Init_Approve";
	ExcelUtilUpdated PrintRequestExcel = new ExcelUtilUpdated(ExcelPath, PrintRequestSheet);

	@DataProvider(name = "PrintRequest_Initiation_Approve")

	public Object[][] getPrintRequest_Initiation_Approval() throws Exception {

		Object[][] obj = new Object[PrintRequestExcel.getRowCount()][1];
		for (int i = 1; i <= PrintRequestExcel.getRowCount(); i++) {
			HashMap<String, String> testData = PrintRequestExcel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "PrintRequest_Initiation_Approve", enabled = true)
	public void PrintRequest_Registration_Initiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("PrintRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "PrintRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		revisionFlow_PrintRequest.PrintRequest_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 10, dataProvider = "PrintRequest_Initiation_Approve", enabled = true)
	public void PrintRequest_Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("PrintRequest_Registration_Approve")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "PrintRequest_Registration_Approve");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		revisionFlow_PrintRequest.PrintRequest_Registration_Approve(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 11, dataProvider = "PrintRequest_Initiation_Approve", enabled = true)
	public void Print(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document Print")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document Print");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		revisionFlow_PrintRequest.Print(testData);

		Docsloginpage.docsiqlogout();
	}

}
