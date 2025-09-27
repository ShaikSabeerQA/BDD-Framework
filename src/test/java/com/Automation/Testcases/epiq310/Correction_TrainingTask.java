package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.ExcelUtilUpdated;

public class Correction_TrainingTask extends ActionEngine {

	String ExcelPath = "./TestData310/MaintenanceTrainingTaskFlow.xlsx";

	public Correction_TrainingTask() {
		super(ConfigsReader.getPropValue("maintenanceURL"));
	}

//	// Import Registration Initiation
//	String sheet1 = "Import_Reg_App";
//	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);
//
//	@DataProvider(name = "Import_Registartion_Approval")
//	public Object[][] getImportRegistration() throws Exception {
//
//		Object[][] obj = new Object[excel1.getRowCount()][1];
//		for (int i = 1; i <= excel1.getRowCount(); i++) {
//			HashMap<String, String> testData = excel1.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 1, dataProvider = "Import_Registartion_Approval", enabled = true)
//	public void importRegistraion(HashMap<String, String> testData) throws IOException {
//
//		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Initial_flow"));
//
//		n = 0;
//
//		screenshotCounter = 0;
//
//		test = extent.createTest("Import_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plantSelection();
//
//		newImportRegistration_Apprval_AuditTrails.ImportRegistration_Initiation_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// Import Registration Initiation Approval
//	@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
//	public void Importapproval(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("Import_Registration_Approval").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		plantSelection.plantSelection();
//
//		newImportRegistration_Apprval_AuditTrails.import_Approval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}

	// -----Preparation Request - New Initiation----- //

	String sheet1 = "NewPreparationRequest";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "New_Document_Preparation_Request")
	public Object[][] getDocumentPreparationRequestInitiation() {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "New_Document_Preparation_Request", enabled = true)
	public void tcDocumentPreparationRequestInitiation(HashMap<String, String> testData) throws Exception {

		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Correction_Flow"));

		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Document_Preparation_Request_Registration_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Registration_Initiation.");

//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plantSelection();

		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);

		Docsloginpage.docsiqlogout();
	}

	// -----Preparation Request - New Approval----- //

	@Test(priority = 2, dataProvider = "New_Document_Preparation_Request", enabled = true)
	public void tcDocumentPreparationRequestApproval(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_PreparationRequest_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Approval");

//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plantSelection();

		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// ======Preparation Registration Initiation=========//

	String sheet2 = "NewPreparationInitiation";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "New_Document_Preparation_Registration")
	public Object[][] getDocumentPreparationInitiation() throws Exception {
		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "New_Document_Preparation_Registration", enabled = true)
	public void tcDocumentPreparationInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("workTransferInitiatorID"),
//					ConfigsReader.getPropValue("workTransferInitiatorPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plantSelection();

		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);

		Docsloginpage.docsiqlogout();
	}

	// ============Preparation Registration Reviewer-1_Approval==================//

	@Test(priority = 4, dataProvider = "New_Document_Preparation_Registration", enabled = true)
	public void tcDocumentPreparationReviwer1Approved(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");

//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));

		plantSelection.plantSelection();

		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// ============Preparation Registration Reviewer-2_Approval==================//

	@Test(priority = 5, dataProvider = "New_Document_Preparation_Registration", enabled = true)
	public void tcDocumentPreparationReviwer2Approved(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Reviewer2_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer2_Approval");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));

		plantSelection.plantSelection();

		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// ==========Preparation Registration Approver_Approve===============//

	@Test(priority = 6, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void tcDocumentPreparationApprovalApproved(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Approver_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Approver_Approval");

//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plantSelection();

		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// ==========Publish Initiation===============//

	String sheet3 = "PublishFlow";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "publishFlow")
	public Object[][] getPublish_Flow() throws Exception {
		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "publishFlow", enabled = true)
	public void Publish_Registration_Initaition(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Initiation");

//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("preparationInitiatorID"),
//					ConfigsReader.getPropValue("preparationInitiatorPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plantSelection();

		publishFlow.Document_Publish_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 8, dataProvider = "publishFlow", enabled = true)
	public void Publish_Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Approve")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Approve");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plantSelection();

		publishFlow.Document_Publish_Registration_Approve(testData);

		// publishFlow.Document_Publish_AuditTrails(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Preparation Request - Correction Initiation----- //

	String sheet4 = "CorrectionPreparationRequest";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "Correction_Document_Preparation_Req")
	public Object[][] getdocument_preparation_RequestFlow() {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "Correction_Document_Preparation_Req", enabled = true)
	public void preparation_Request_Registration_Initaition_310(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_Preparation_Request_Registration_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Registration_Initiation.");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plantSelection();

		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.CORRECTION_FLOW);

		Docsloginpage.docsiqlogout();
	}

	// -----Preparation Request Registration Approval----- //

	@Test(priority = 10, dataProvider = "Correction_Document_Preparation_Req", enabled = true)
	public void PreparationRequest_Registration_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Exception {

		test = extent.createTest("Document_PreparationRequest_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Approval");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plantSelection();

		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// ======Preparation Registration Initiation=========//

	String sheet5 = "Preparation_Reg_App_Audit";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "Preparation_Registration_Initiation_Approval_AuditTrails")
	public Object[][] Preparation_Registration_Initiation_Approval_AuditTrails() throws Exception {
		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 11, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plantSelection();

		Document_PreparationFlow_2R1A_310Version.documentPreparationInitiation_RevisionFlow(testData,
				Constants.TRAINING_TASK_YES);

		Docsloginpage.docsiqlogout();
	}

	// ============Preparation Registration Reviewer-1_Approval==============//

	@Test(priority = 12, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));

		plantSelection.plantSelection();

		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// =======Preparation Registration Reviewer-2_Approval=================//

	@Test(priority = 13, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer2_Approve2_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Reviewer2_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer2_Approval");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));

		plantSelection.plantSelection();

		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// Preparation Registration Approver_Approve

	@Test(priority = 14, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Approver_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Approver_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Approver_Approval");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plantSelection();

		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// Training Task

	String sheet6 = "TrainingTask";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "trainingTask")
	public Object[][] getTrainingTask() throws Exception {
		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 15, dataProvider = "trainingTask", enabled = true)
	public void trainingTaskInitiation_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Training Task Inititaion").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Training Task Initiation");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("ApproverPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plantSelection();

		trainingTaskInitiation310V.trainingTaskInititaion(testData,Constants.AdcrFlow_NO);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 16, dataProvider = "trainingTask", enabled = true)
	public void trainingTaskApproval_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Training Task Approval").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Training Task Approval");

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("ApproverPWD"));

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plantSelection();

		trainingTaskInitiation310V.trainingTask_Approval(testData,Constants.AdcrFlow_NO);

		Docsloginpage.docsiqlogout();
	}
}
