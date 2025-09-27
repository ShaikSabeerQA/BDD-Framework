package com.Automation.Testcases.epiq320;

import java.awt.AWTException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Preview_100MB_Uploaded_Parent_Reference_Documents_Different_Stages_320V extends ActionEngine {

	String ExcelPath = "./TestData320/Parent_Reference_Documents_Different Stages_320V.xlsx";

	public Preview_100MB_Uploaded_Parent_Reference_Documents_Different_Stages_320V() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	String sheet1 = "Doc_PR_Registration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "PreparationRequest_Registration_Initiation")

	public Object[][] getPreparationRequest_Registration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	String sheet2 = "Doc_PR_Registration";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "PreparationRequest_Registration_Approval")

	public Object[][] PreparationRequest_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Request Registration
	// .................................................................//
	@Test(priority = 1, dataProvider = "PreparationRequest_Registration_Initiation", enabled = true)
	public void PreparationRequestRegistraionInitiation_320(HashMap<String, String> testData) throws Exception {

//			String documentType,
//			String description, String product, String genricName, String chngControlNum, String uploadFileText,
//			String uploadText, String findRepositorySection, String findRepositorySectionTitle,
//			String findExistingVersionDocumentUCode, String findExistingVersionDocumenttitle
		n = 0;
		 
		screenshotCounter = 0;
		test = extent.createTest("PreparationRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "PreparationRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		DocumentPreparationRequestRegistration_Approval_320Version
				.DocumentPreparationRequestRegistration_320V(testData);
		;
		Docsloginpage.docsiqlogout();
	}
	// ................................... Preparation Request Registration Approval
	// ..................................................................................

	@Test(priority = 2, dataProvider = "PreparationRequest_Registration_Approval", enabled = true)
	public void PreparationRequestRegistraionApproval_320(HashMap<String, String> testData) throws AWTException {

		test = extent.createTest("PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "PreparationRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();
		DocumentPreparationRequestRegistration_Approval_320Version.DocumentPreparationRequest_Approval_320V(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet3 = "Doc_Preparation_Reg_App";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "Preparation_Registration_Initiation")

	public Object[][] Preparation_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Registration
	// .................................................................//
	@Test(priority = 3, dataProvider = "Preparation_Registration_Initiation", enabled = true)
	public void PreparationRegistraionInitiation_320(HashMap<String, String> testData) throws Throwable {

//			String documentType,
//			String description, String product, String genricName, String chngControlNum, String uploadFileText,
//			String uploadText, String findRepositorySection, String findRepositorySectionTitle,
//			String findExistingVersionDocumentUCode, String findExistingVersionDocumenttitle

		test = extent.createTest("DocumentPreparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		DocumentPreparationRegistration_Approval_320Version.documentPreparationRegistration_320(testData);
		Docsloginpage.docsiqlogout();
	}

	// Preparation Approval
	String sheet4 = "Doc_Preparation_Reg_App";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "Preparation_Registration_Approval")

	public Object[][] Preparation_Registration_ApprovalApp() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Registration Approval
	// .................................................................//
	@Test(priority = 4, dataProvider = "Preparation_Registration_Approval", enabled = true)
	public void PreparationRegistraionApproval_320(HashMap<String, String> testData) throws Throwable {

//				String documentType,
//				String description, String product, String genricName, String chngControlNum, String uploadFileText,
//				String uploadText, String findRepositorySection, String findRepositorySectionTitle,
//				String findExistingVersionDocumentUCode, String findExistingVersionDocumenttitle

		test = extent.createTest("DocumentPreparation_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		DocumentPreparationRegistration_Approval_320Version.DocumentPreparationApproval_320(testData);
		Docsloginpage.docsiqlogout();
	}

//..................Publish Registration Intiation //.........................................................
	String sheet5 = "Doc_Publish_Reg_App";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "Publish_Registration_Initiation")

	public Object[][] Publish_Registrationinitiation() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Publish Registration Initiation
	// .................................................................//
	@Test(priority = 5, dataProvider = "Publish_Registration_Initiation", enabled = true)
	public void PublishRegistraion_Initiation320(HashMap<String, String> testData) throws Throwable {

//					String documentType,
//					String description, String product, String genricName, String chngControlNum, String uploadFileText,
//					String uploadText, String findRepositorySection, String findRepositorySectionTitle,
//					String findExistingVersionDocumentUCode, String findExistingVersionDocumenttitle

		test = extent.createTest("DocumentPublish_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPublish_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		DocumentPublish_Registration_Approval_320version.Document_Publish_Registration_Initiation_320(testData);
		Docsloginpage.docsiqlogout();
	}

	// ..................Publish Registration Approval
	// //.........................................................
	String sheet6 = "Doc_Publish_Reg_App";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "Publish_Registration_Approval")

	public Object[][] Publish_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Publish Registration Approval;
	// .................................................................//
	@Test(priority = 6, dataProvider = "Publish_Registration_Approval", enabled = true)
	public void PublishRegistraion_Approval320(HashMap<String, String> testData) throws Throwable {

//						String documentType,
//						String description, String product, String genricName, String chngControlNum, String uploadFileText,
//						String uploadText, String findRepositorySection, String findRepositorySectionTitle,
//						String findExistingVersionDocumentUCode, String findExistingVersionDocumenttitle

		test = extent.createTest("DocumentPublish_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPublish_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		DocumentPublish_Registration_Approval_320version.Document_Publish_Registration_Approval_320(testData);
		Docsloginpage.docsiqlogout();
	}

	// ..................PrintRequest Registration Initiation
	// //.........................................................
	String sheet7 = "Doc_PrintRequest_Reg_App_Print";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "PrintRequest_Registration_Initiation")

	public Object[][] PrintRequest_Registration_Initiation() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... PrintRequest Registration Initiation
	// .................................................................//
	@Test(priority = 7, dataProvider = "PrintRequest_Registration_Initiation", enabled = true)
	public void PrintRequestRegistraion_Initiation320(HashMap<String, String> testData) throws Throwable {

//						
		test = extent.createTest("DocumentPrintRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPrintRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		Document_PrintRequest_Registration_Approval_Print_320Version
				.Document_PrintRequest_Registration_Initiation_320(testData);
		Docsloginpage.docsiqlogout();
	}

	// ..................PrintRequest Registration Approval
	// //.........................................................
	String sheet8 = "Doc_PrintRequest_Reg_App_Print";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "PrintRequest_Registration_Approval")

	public Object[][] PrintRequest_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Print Request Registration Approval
	// .................................................................//
	@Test(priority = 8, dataProvider = "PrintRequest_Registration_Approval", enabled = true)
	public void PrintRequestRegistraion_Approval320(HashMap<String, String> testData) throws Throwable {

//								String documentType,
//								String description, String product, String genricName, String chngControlNum, String uploadFileText,
//								String uploadText, String findRepositorySection, String findRepositorySectionTitle,
//								String findExistingVersionDocumentUCode, String findExistingVersionDocumenttitle

		test = extent.createTest("DocumentPrintRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPrintRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		Document_PrintRequest_Registration_Approval_Print_320Version
				.Document_PrintRequest_Registration_Approval_320(testData);
		Docsloginpage.docsiqlogout();
	}

	// ..................Document Print
	// //.........................................................
	String sheet9 = "Doc_PrintRequest_Reg_App_Print";
	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "DocumentPrint")

	public Object[][] Document_Print() throws Exception {

		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Print
	// .................................................................//
	@Test(priority = 9, dataProvider = "DocumentPrint", enabled = true)
	public void Document_Print320(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Print")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Print");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		Document_PrintRequest_Registration_Approval_Print_320Version.Document_Print_320(testData);
		Docsloginpage.docsiqlogout();
	}

}
