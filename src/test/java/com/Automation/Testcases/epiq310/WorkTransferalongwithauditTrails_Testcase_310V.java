package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class WorkTransferalongwithauditTrails_Testcase_310V extends ActionEngine {

	String ExcelPath = "./TestData310/WorkTransfer_Reg_App_Audit_310.xlsx";

	public WorkTransferalongwithauditTrails_Testcase_310V() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));

	}

	String sheet4 = "PR_Registration_Approval";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "document_preparation_Request_Approval")

	public Object[][] getdocument_preparation_Request() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// -----Preparation Request Registration Initiation----- //

	@Test(priority = 1, dataProvider = "document_preparation_Request_Approval", enabled = true)

	public void document_PreparationRequestRegistraionInitiation(HashMap<String, String> testData) throws Exception {

		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Document_Preparation_Request_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Initiation_Transaction");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		PR_Request_Uploaddocument_310Version.PrepRequestReg_310(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 2, dataProvider = "document_preparation_Request_Approval", enabled = true)
	public void documentcorrection_PreparationRequestRegistraionInitiationApproval(HashMap<String, String> testData)
			throws Exception {

		test = extent.createTest("Documentcorrection_PreparationRequest_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Documentcorrection_PreparationRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		PR_Request_Uploaddocument_310Version.Document_Preparation_Request_Approval_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// ----------Preparation Registration----------//

	String sheet5 = "Doc_Preparation_Reg_App";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "Preparation_Registration_Initiation_Approval")

	public Object[][] Preparation_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ----------Preparation Registration---------- //

	@Test(priority = 3, dataProvider = "Preparation_Registration_Initiation_Approval", enabled = true)
	public void PreparationRegistraionInitiation_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		Worktransfer_PreparationReg_Approval_310Version.Worktransfer_documentPreparationRegistration_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// ----------Preparation Registration Approval----------//

	@Test(priority = 4, dataProvider = "Preparation_Registration_Initiation_Approval", enabled = true)
	public void PreparationRegistraionApproval_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Worktransfer_PreparationReg_Approval_310Version.WorkTransfer_DocumentPreparationApproval_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ----------Work Transfer Registration Initiation----------//

	String sheet1 = "Worktransfer_Reg_app_Audit";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "WorktrasferRegistration")

	public Object[][] getWorktransfer_Registration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "WorktrasferRegistration", enabled = true)
	public void WorkTrasferRegistraion(HashMap<String, String> testData) {

		test = extent.createTest("WorkTransfer_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);

		Docsloginpage.docsiqlogout();
	}

	// ----------worktransfer Approval----------//

	String sheet2 = "Worktransfer_Reg_app_Audit";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "Worktranfer_Approval")
	public Object[][] getWorktransfer_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "Worktranfer_Approval", enabled = true)
	public void WorkTrasferapprovalandAuditrails(HashMap<String, String> testData) {

		test = extent.createTest("WorkTransfer_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 7, enabled = true)
	public void WorkTrasferapprovalandAuditrails_310V(HashMap<String, String> testData) {

		test = extent.createTest("WorkTrnasfer_AuditTrails").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTrnasfer_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		WorkTransfer_Reg_APP_Audit_310Version.Worktransfer_AuditTrails_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// ----------Publish Initiation----------//

	String sheet3 = "Worktransfer_PublishReg_App";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "Worktrasfer_Publish_RegistrationApproval")

	public Object[][] getWorktrasfer_Publish_Registration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "Worktrasfer_Publish_RegistrationApproval", enabled = true)
	public void WorkTrasferPublishRegistration(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Publish_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("WorkTransferID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Publish_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("WorkTransferID"), ConfigsReader.getPropValue("WorkTransferPWD"));

		plantSelection.plant1();

		Worktransfer_Publish_Reg_Approval_310Version.WorktransferPublish_Registration_Initiation_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// ----------Publish Approval----------//

	@Test(priority = 9, dataProvider = "Worktrasfer_Publish_RegistrationApproval", enabled = true)
	public void WorkTrasferPublishApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Publish_Registration_Approval").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Publish_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		Worktransfer_Publish_Reg_Approval_310Version.WorktransferPublish_Registration_Approval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// .....................Complete Audit
	// Trails....................................................................

	String sheet6 = "Worktransfer_CompleteAuditTrail";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "Worktrasfer_Completeaudittrails")

	public Object[][] getWorktrasfer_Completeaudittrails() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 10, dataProvider = "Worktrasfer_Completeaudittrails", enabled = true)
	public void WorkTrasfercompleteaudit(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("CompleteAuditTrails").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "CompleteAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		Worktransfer_CompleteAuditTrails_310version.WorkTransferCompleteAuditTrails_310V(testData);

		Docsloginpage.docsiqlogout();
	}

//...........................// If required Will call this methods as per Requirements	//.................................................

//	@DataProvider(name = "Worktrasfer_autoPrint")
//	public Object[][] Worktrasfer_autoPrint() {
//		Object Worktrasfer_autoPrint[][] = Excelutil.getTestData(ExcelPath, "Worktransfer_Print");
//		return Worktrasfer_autoPrint;
//	}
//	

//
//	// ...............Print Request
//		// Registration......................................................................
//
//		@DataProvider(name = "PrintRequest_Registration_Initiation")
//		public Object[][] transferdocument_PrintRequest_Registration() {
//			Object transferdocument_PrintRequest_Registration[][] = Excelutil.getTestData(ExcelPath,
//					"Worktransfer_PrintRequest_Reg");
//			return transferdocument_PrintRequest_Registration;
//		}
//
//		// Transfer TransferDocument Print Request
//		// Registration......................................................................
//
//		@Test(priority = 7, dataProvider = "PrintRequest_Registration_Initiation", enabled = false)
//		public void TramsferDocument_PrintRequest_Registration(String mainDocType, String description,String docUniqCode, 
//				String docTitle, String usergroup2, String txtBoxGlobalsearch, String txtFindbox1, String txtFindbox2,
//				String txtFindbox3, String txtFindbox4, String txtboxPages, String printReason, String txtFindbox5,
//				String txtFindbox6) throws Throwable {
//
//			test = extent.createTest("PrintRequest_Registration_Initiation")
//
//					.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))
//
//					.assignCategory(CommonStrings.TestCaseName.getValue() + "PrintRequest_Registration_Initiation");
//
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//					ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));
//
//			plantSelection.plant1();
//
//			Worktransfer_PrintRequest_Reg_App_Print.printRequestInitiation2(mainDocType, description, docUniqCode, docTitle,usergroup2, txtBoxGlobalsearch, txtFindbox1, txtFindbox2, txtFindbox3,
//					txtFindbox4, txtboxPages, printReason, txtFindbox5, txtFindbox6);
//			Logout.signOutPage();
//		}
//
//		
//		
//		// ...............Print Request
//			// Registration_Approval......................................................................
//
//			@DataProvider(name = "PrintRequest_Registration_Approval")
//			public Object[][] transferdocument_PrintRequest_Registration_Approval() {
//				Object transferdocument_PrintRequest_Registration_Approval[][] = Excelutil.getTestData(ExcelPath,
//						"WorkTransfer_PrintRequest_App");
//				return transferdocument_PrintRequest_Registration_Approval;
//			}
//		
//		
//		/*
//		 * Method for Document for Print flow Request Approval Flow for the print
//		 * request
//		 */
//
//		@Test(priority = 8, dataProvider = "PrintRequest_Registration_Approval", enabled = false)
//		public void TransferDocument_Print_Request_Approval(String docUniqCode, String docTitle, String approved) throws Throwable {
//
//			test = extent.createTest("PrintRequest_Registration_Approval")
//
//					.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))
//
//					.assignCategory(CommonStrings.TestCaseName.getValue() + "PrintRequest_Registration_Approval");
//
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//					ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));
//			
//			plantSelection.plant1();
//			
//			Worktransfer_PrintRequest_Reg_App_Print.PrintRequestApproval(docUniqCode, docTitle, approved);
//			Logout.signOutPage();
//		}
//	
//	
//	
////........................................Print..........................................................................
//
//	@Test(priority = 9, dataProvider = "Worktrasfer_autoPrint", enabled = false)
//	public void WorkTrasferAutoPrint(String printID, String printrquestUcode, String printdriver) throws Throwable {
//
//		test = extent.createTest("Print")
//
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))
//
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "Print");
//
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));
//
//		plantSelection.plant1();
////		test.createNode("Worktrasfer_Autoprint").pass("Worktrasfer_Autoprint Pass Test");
//
//		Worktransfer_PrintRequest_Reg_App_Print.WorkTransferdoc_print(printID, printrquestUcode, printdriver);
//
//		Logout.signOutPage();
//	}
}
