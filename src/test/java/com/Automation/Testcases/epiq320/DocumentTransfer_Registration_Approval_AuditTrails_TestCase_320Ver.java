package com.Automation.Testcases.epiq320;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class DocumentTransfer_Registration_Approval_AuditTrails_TestCase_320Ver extends ActionEngine {

	String ExcelPath = "./TestData320/Document_Transfer_SourceToDestination_320V.xlsx";

	public DocumentTransfer_Registration_Approval_AuditTrails_TestCase_320Ver() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));

	}
	
	String sheet1 = "Import_Registration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "ImportRegistartioninitiation")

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

	@DataProvider(name = "ImportRegistartionApproval")

	public Object[][] getImportRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}	
	
	
	// Import Registration Initiation

		@Test(priority = 1, dataProvider = "ImportRegistartioninitiation", enabled = true)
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

		@Test(priority = 2, dataProvider = "ImportRegistartionApproval", enabled = true)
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

	
	String sheet3 = "DocTransfer_Reg_App_Audit";
	ExcelUtilUpdated exce13 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "DocumentTransfer_Registration_Approval_AuditTrails")

	public Object[][] Document_Transfer_Registration() throws Exception {

		Object[][] obj = new Object[exce13.getRowCount()][1];
		for (int i = 1; i <= exce13.getRowCount(); i++) {
			HashMap<String, String> testData = exce13.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Document Transfer Registration Initiation

	@Test(priority = 3, dataProvider = "DocumentTransfer_Registration_Approval_AuditTrails", enabled = true)
	public void DocumentTransfer_Registration(HashMap<String, String> testData) throws Throwable {


		n = 0;

		screenshotCounter = 0;
		test = extent.createTest("Document_Transfer_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

//		test.createNode("Document_Trasfer_Registartion_initiation")
//				.pass("Document_Trasfer_Registartion_initiation Pass Test");
		DocumentTransferRegistration_Approve.DocumentTransfer_Registration(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Transfer Registration Approval

	@Test(priority = 4, dataProvider = "DocumentTransfer_Registration_Approval_AuditTrails", enabled = true)
	public void DocumentTransfer_Registration_Approval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentTransfer_Registartion_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registartion_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		DocumentTransferRegistration_Approve.DocumentTransfer_Registration_Approval(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Transfer AuditTrails

	@Test(priority = 5, dataProvider = "DocumentTransfer_Registration_Approval_AuditTrails", enabled = true)
	public void DocumentTransfer_AuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentTransfer_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

//		test.createNode("Document_Trasfer_AuditTrails").pass("Document_Trasfer_AuditTrails Pass Test");

		DocumentTransferRegistration_Approve.Document_Transfer_AuditTarils(testData);

		Docsloginpage.docsiqlogout();
	}

	// ...............Publish
	// Registration.........................................................................
//	@DataProvider(name = "Publish_Registration_Initiation")
//	public Object[][] Publish__Registration_Initiation() {
//		Object Publish__Registration_Initiation[][] = Excelutil.getTestData(ExcelPath, "TransferDoc_PublishInitiation");
//		return Publish__Registration_Initiation;
//	}
	
	
	String sheet4 = "TransferDoc_PublishInitiation";
	ExcelUtilUpdated exce14 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "Publish_Registration_Initiation")

	public Object[][] TransferDoc_PublishInitiation() throws Exception {

		Object[][] obj = new Object[exce14.getRowCount()][1];
		for (int i = 1; i <= exce14.getRowCount(); i++) {
			HashMap<String, String> testData = exce14.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	

	// Transfer Document Publish Registration Initiation

	@Test(priority = 6, dataProvider = "Publish_Registration_Initiation", enabled = true)
	public void Publish_RegistrationInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Publish_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Publish_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant2_320();

		PublishRegistrationApprovalAuditTrals.Publish_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	
	
	// ...............Publish
		// Approval.........................................................................

//		@DataProvider(name = "Publish_Registration_Approval")
//		public Object[][] transferdocument_Publish_Approval() {
//			Object transferdocument_Publish_Approval[][] = Excelutil.getTestData(ExcelPath, "TransferDoc_PublishInitiation");
//			return transferdocument_Publish_Approval;
//		}
	
		
		
		String sheet5 = "TransferDoc_PublishApproval";
		ExcelUtilUpdated exce15 = new ExcelUtilUpdated(ExcelPath, sheet5);

		@DataProvider(name = "TransferDoc_PublishInitiation_Approval")

		public Object[][] TransferDoc_PublishInitiation_Approval() throws Exception {

			Object[][] obj = new Object[exce15.getRowCount()][1];
			for (int i = 1; i <= exce15.getRowCount(); i++) {
				HashMap<String, String> testData = exce15.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}
		
		
	
	// Transfer Document Publish Registration Approval

	@Test(priority = 7, dataProvider = "TransferDoc_PublishInitiation_Approval", enabled = true)
	public void TramsferDocument_Publish_RegistrationApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Publish_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Publish_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant2_320();

//			test.createNode("Publish_Registration_Approval").pass("Publish_Registration_Approval Pass Test");

		PublishRegistrationApprovalAuditTrals.Publish_Registration_Approval(testData);

		Docsloginpage.docsiqlogout();
	}

	// ...............Print Request
	// Registration......................................................................

		
	String sheet6 = "TransferDoc_PRReq_Reg";
	ExcelUtilUpdated exce16 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "Transferdocument_PrintRequest_Registration")

	public Object[][] Transferdocument_PrintRequest_Registration() throws Exception {

		Object[][] obj = new Object[exce16.getRowCount()][1];
		for (int i = 1; i <= exce16.getRowCount(); i++) {
			HashMap<String, String> testData = exce16.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	

	// Transfer TransferDocument Print Request
	// Registration......................................................................

	@Test(priority = 8, dataProvider = "Transferdocument_PrintRequest_Registration", enabled = true)
	public void TramsferDocument_PrintRequest_Registration(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("PrintRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "PrintRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant2_320();


//		test.createNode("transferdocument_PrintRequest_Registration")
//				.pass("transferdocument_PrintRequest_Registration Pass Test");

		TransferDocumentPrintRequestInitiationApprovalPrintPlant2.printRequestInitiation2(testData);
		Logout.signOutPage();
	}

	
	
	// ...............Print Request
		// Registration_Approval......................................................................

//		@DataProvider(name = "transferdocument_PrintRequest_Registration_Approval")
//		public Object[][] transferdocument_PrintRequest_Registration_Approval() {
//			Object transferdocument_PrintRequest_Registration_Approval[][] = Excelutil.getTestData(ExcelPath,
//					"TransferDoc_PRReq_App");
//			return transferdocument_PrintRequest_Registration_Approval;
//		}
	
	
	
	String sheet7 = "TransferDoc_PRReq_App";
	ExcelUtilUpdated exce17 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "Transferdocument_PrintRequest_Registration_Approval")

	public Object[][] Transferdocument_PrintRequest_Registration_Approval() throws Exception {

		Object[][] obj = new Object[exce17.getRowCount()][1];
		for (int i = 1; i <= exce17.getRowCount(); i++) {
			HashMap<String, String> testData = exce17.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	
	
	/*
	 * Method for Document for Print flow Request Approval Flow for the print
	 * request
	 */

	@Test(priority = 9, dataProvider = "Transferdocument_PrintRequest_Registration_Approval", enabled = true)
	public void TransferDocument_Print_Request_Approval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("PrintRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "PrintRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant2_320();
		
		TransferDocumentPrintRequestInitiationApprovalPrintPlant2.PrintRequestApproval(testData);
		Logout.signOutPage();
	}
	
	//.............print.....................
	String sheet8 = "Print";
	ExcelUtilUpdated exce18 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "Transferdocument_Print")

	public Object[][] Transferdocument_Print() throws Exception {

		Object[][] obj = new Object[exce18.getRowCount()][1];
		for (int i = 1; i <= exce18.getRowCount(); i++) {
			HashMap<String, String> testData = exce18.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	/*
	 * Method for Document for Print 
	 */

	@Test(priority = 10, dataProvider = "Transferdocument_Print", enabled = true)
	public void TransferDocument_Print(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Print")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Print");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant2_320();
		
		TransferDocumentPrintRequestInitiationApprovalPrintPlant2.Transferdoc_print(testData);
		Logout.signOutPage();
	}
	
	

}
