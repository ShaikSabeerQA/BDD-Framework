package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class WorkTransfer extends ActionEngine {

	String ExcelPath = "./TestData310/MaintenanceWorkTransferFlow.xlsx";

	String ExcelPath2 = "./TestData310/DocumentInitialFlow_310.xlsx";

	Document_Initial_New_Flow_310V initialFlow;

	public WorkTransfer() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
		initialFlow = new Document_Initial_New_Flow_310V();
	}

	@Test(priority = 1, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void PreparationRequest_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
		initialFlow.PreparationRequest_Registration_Initaition_310(testData);

	}

	@Test(priority = 2, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void PreparationRequest_Registration_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {
		initialFlow.PreparationRequest_Registration_Approve_AuditTrails_310(testData);
	}

	// =======Preparation Flow======//

	String sheet2 = "Preparation_Reg_App_Audit";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath2, sheet2);

	@DataProvider(name = "Preparation_Registration_Initiation_Approval_AuditTrails")
	public Object[][] Preparation_Registration_Initiation_Approval_AuditTrails() throws Exception {
		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ======Preparation Registration Initiation=========//

	@Test(priority = 3, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);

		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();

	}

	// -----WorkTransfer Reg Initiation for Preparation Req Approval User----- //

	String workTransfer = "WorkTranferPreReqApproverUser";
	ExcelUtilUpdated excelWT = new ExcelUtilUpdated(ExcelPath, workTransfer);

	@DataProvider(name = "workTranferPreReqApproverUser")
	public Object[][] getWorkTransferRegForPreparationReqApproverUser() {

		Object[][] obj = new Object[excelWT.getRowCount()][1];
		for (int i = 1; i <= excelWT.getRowCount(); i++) {
			HashMap<String, String> testData = excelWT.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "workTranferPreReqApproverUser", enabled = true)
	public void workTransferRegForPreparationReqApproverUser(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("WorkTransfer_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 5, dataProvider = "workTranferPreReqApproverUser", enabled = true)
	public void approvalOfWorkTransferRegForPreparationReqApproverUser(HashMap<String, String> testData) {

		test = extent.createTest("WorkTransfer_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// ==========Preparation Registration Approver_Approve===============//

	@Test(priority = 6, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviewr_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Approver_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("workTransferInitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentPreparation_Registration_Approver_Approval_AuditTrails");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("workTransferInitiatorID"),
				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();

	}

	// =======Preparation Registration Reviewer-2_Approval=================//

	@Test(priority = 7, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer2_Approve2_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Reviewer2_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer2_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();

	}

	// ==========Preparation Registration Approver_Approve===============//

	@Test(priority = 8, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Approver_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Approver_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentPreparation_Registration_Approver_Approval_AuditTrails");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();

	}

	// ====================Publish_Flow===================//

	String sheet3 = "Publish_Flow";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath2, sheet3);

	@DataProvider(name = "Publish_Flow")
	public Object[][] getPublish_Flow() throws Exception {
		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Initaition(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		publishFlow.Document_Publish_Registration_Initiation(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();

	}

	// ==================Publish Registration Approval==================//
	@Test(priority = 10, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Approve")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Approve");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		publishFlow.Document_Publish_Registration_Approve(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();

	}

//	// -----Preparation Request Registration Initiation----- //
//
//	String sheet1 = "PreparationRequest_RegApp_Audit";
//	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);
//
//	@DataProvider(name = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails")
//	public Object[][] getdocument_preparation_RequestFlow() {
//
//		Object[][] obj = new Object[excel1.getRowCount()][1];
//		for (int i = 1; i <= excel1.getRowCount(); i++) {
//			HashMap<String, String> testData = excel1.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}

//
//	@Test(priority = 1, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
//	public void preparation_Request_Registration_Initaition_310(HashMap<String, String> testData) throws Exception {
//
//		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Initial_flow"));
//
//		n = 0;
//
//		screenshotCounter = 0;
//
//		test = extent.createTest("Document_Preparation_Request_Registration_Initiation.")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory("Document_Preparation_Request_Registration_Initiation.");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationRequestFlow_0R1A_310version
//				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----WorkTransfer Reg Initiation for Preparation Req Approval User----- //
//
//	String sheet2 = "WorkTranferPreReqApproverUser";
//	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);
//
//	@DataProvider(name = "workTranferPreReqApproverUser")
//	public Object[][] getWorkTransferRegForPreparationReqApproverUser() {
//
//		Object[][] obj = new Object[excel2.getRowCount()][1];
//		for (int i = 1; i <= excel2.getRowCount(); i++) {
//			HashMap<String, String> testData = excel2.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 2, dataProvider = "workTranferPreReqApproverUser", enabled = true)
//	public void workTransferRegForPreparationReqApproverUser(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("WorkTransfer_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 3, dataProvider = "workTranferPreReqApproverUser", enabled = true)
//	public void approvalOfWorkTransferRegForPreparationReqApproverUser(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTransfer_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");
//
////		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
////		} else {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
////		}
//
//		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		}
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
////	@Test(priority = 4, dataProvider = "workTranferPreReqApproverUser", enabled = true)
////	public void workTrasferAuditTrailPreReqApproverUser(HashMap<String, String> testData) {
////
////		test = extent.createTest("WorkTrnasfer_AuditTrails").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
////				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTrnasfer_AuditTrails");
////
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
////
////		plantSelection.plant1();
////
////		WorkTransfer_Reg_APP_Audit_310Version.Worktransfer_AuditTrails_310V(testData);
////
////		Docsloginpage.docsiqlogout();
////	}
//
//	// -----Preparation Request Registration Approval Return----- //
//
//	@Test(priority = 4, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
//	public void preparation_Request_Registration_Return_310(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("Document_PreparationRequest_Registration_Return")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Return");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationRequestFlow_0R1A_310version.Document_PreparationRequest_Registration_Return_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----WorkTransfer Reg Initiation for Preparation Req Initiator User----- //
//
//	String sheet3 = "WorkTranferPreReqInitiatorUser";
//	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);
//
//	@DataProvider(name = "workTranferPreReqInitiatorUser")
//	public Object[][] getWorkTransferRegForPreparationReqInitiatorUser() {
//
//		Object[][] obj = new Object[excel3.getRowCount()][1];
//		for (int i = 1; i <= excel3.getRowCount(); i++) {
//			HashMap<String, String> testData = excel3.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 5, dataProvider = "workTranferPreReqInitiatorUser", enabled = true)
//	public void workTransferRegForPreparationReqInitiatorUser(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("WorkTransfer_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 6, dataProvider = "workTranferPreReqInitiatorUser", enabled = true)
//	public void approvalOfWorkTransferRegForPreparationReqInitiatorUser(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTransfer_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");
//
////		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
////		} else {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
////		}
//
//		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		}
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
////	@Test(priority = 8, dataProvider = "workTranferPreReqInitiatorUser", enabled = true)
////	public void workTrasferAuditTrailPreReqInitiatorUser(HashMap<String, String> testData) {
////
////		test = extent.createTest("WorkTrnasfer_AuditTrails").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
////				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTrnasfer_AuditTrails");
////
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
////
////		plantSelection.plant1();
////
////		WorkTransfer_Reg_APP_Audit_310Version.Worktransfer_AuditTrails_310V(testData);
////
////		Docsloginpage.docsiqlogout();
////	}
//
//	// -----Preparation Request Registration ReInitiation----- //
//
//	@Test(priority = 7, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
//	public void PreparationRequest_Registration_Reinitaition_310(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("Document_PreparationRequest_Registration_Re-Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("workTransferInitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue()
//						+ "Document_PreparationRequest_Registration_Re-Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("workTransferInitiatorID"),
////				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("workTransferInitiatorID"),
//				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationRequestFlow_0R1A_310version
//				.Document_PreparationRequest_Registration_Reinitaition_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----Preparation Request Registration Approval----- //
//
//	@Test(priority = 8, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
//	public void PreparationRequest_Registration_Approve_AuditTrails_310(HashMap<String, String> testData)
//			throws Exception {
//
//		test = extent.createTest("Document_PreparationRequest_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Approval");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationRequestFlow_0R1A_310version
//				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// ======Preparation Registration Initiation=========//
//
//	String sheet4 = "Preparation_Reg_App_Audit";
//	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);
//
//	@DataProvider(name = "Preparation_Registration_Initiation_Approval_AuditTrails")
//	public Object[][] Preparation_Registration_Initiation_Approval_AuditTrails() throws Exception {
//		Object[][] obj = new Object[excel4.getRowCount()][1];
//		for (int i = 1; i <= excel4.getRowCount(); i++) {
//			HashMap<String, String> testData = excel4.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 9, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("workTransferInitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("workTransferInitiatorID"),
////				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("workTransferInitiatorID"),
//				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
//				Constants.TRAINING_TASK_NO);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----WorkTransfer Reg Initiation for Preparation Reviewer1 User----- //
//
//	String sheet5 = "WorkTranferPreReviewer1User";
//	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);
//
//	@DataProvider(name = "WorkTranferPreReviewer1User")
//	public Object[][] getWorkTransferRegForPreparationReviewer1User() {
//
//		Object[][] obj = new Object[excel5.getRowCount()][1];
//		for (int i = 1; i <= excel5.getRowCount(); i++) {
//			HashMap<String, String> testData = excel5.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 10, dataProvider = "WorkTranferPreReviewer1User", enabled = true)
//	public void workTransferRegForPreparationReviewer1User(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("WorkTransfer_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("workTransferInitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("workTransferInitiatorID"),
////				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("workTransferInitiatorID"),
//				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 11, dataProvider = "WorkTranferPreReviewer1User", enabled = true)
//	public void approvalOfWorkTransferRegForPreparationReviewer1User(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTransfer_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");
//
////		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
////		} else {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
////		}
//
//		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		}
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 12, dataProvider = "workTranferPreReqApproverUser", enabled = true)
//	public void workTrasferAuditTrailPreReviewer1User(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTrnasfer_AuditTrails").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTrnasfer_AuditTrails");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransfer_AuditTrails_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// ======Preparation Registration Initiation Return===========//
//
//	@Test(priority = 13, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_Reviewer1_Return_310(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Reviwer1_Return")
//				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviwer1_Return");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer1_Return_310(testData,
//				Constants.CFT_TASK_NO);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----WorkTransfer Reg Initiation for Preparation Req Initiator User----- //
//
//	String sheet6 = "WorkTranferPreparationInitiator";
//	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);
//
//	@DataProvider(name = "workTranferPreparationInitiatorUser")
//	public Object[][] getWorkTransferRegForPreparationInitiatorUser() {
//
//		Object[][] obj = new Object[excel6.getRowCount()][1];
//		for (int i = 1; i <= excel6.getRowCount(); i++) {
//			HashMap<String, String> testData = excel6.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 14, dataProvider = "workTranferPreparationInitiatorUser", enabled = true)
//	public void workTransferRegForPreparationInitiatorUser(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("WorkTransfer_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 15, dataProvider = "workTranferPreparationInitiatorUser", enabled = true)
//	public void approvalOfWorkTransferRegForPreparationInitiatorUser(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTransfer_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");
//
////		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
////		} else {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
////		}
//
//		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		}
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// =====Preparation Registration Re-initiation=============//
//
//	@Test(priority = 16, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_ReInitaition_310(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Re-initiation")
//				.assignAuthor(ConfigsReader.getPropValue("preparationInitiatorID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Re-initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("preparationInitiatorID"),
////				ConfigsReader.getPropValue("preparationInitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("preparationInitiatorID"),
//				ConfigsReader.getPropValue("preparationInitiatorPWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_ReInitaition_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// ============Preparation Registration Reviewer-1_Approval==================//
//
//	@Test(priority = 17, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_Reviwer1_Approve_310(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----WorkTransfer Reg Initiation for Preparation Reviewer2 User----- //
//
//	String sheet7 = "WorkTranferPreReviewer2User";
//	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);
//
//	@DataProvider(name = "workTranferPreReviewer2User")
//	public Object[][] getWorkTransferRegForPreparationReviewer2User() {
//
//		Object[][] obj = new Object[excel7.getRowCount()][1];
//		for (int i = 1; i <= excel7.getRowCount(); i++) {
//			HashMap<String, String> testData = excel7.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 18, dataProvider = "workTranferPreReviewer2User", enabled = true)
//	public void workTransferRegForPreparationReviewer2User(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("WorkTransfer_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 19, dataProvider = "workTranferPreReviewer2User", enabled = true)
//	public void approvalOfWorkTransferRegForPreparationReviewer2User(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTransfer_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");
//
////		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
////		} else {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
////		}
//
//		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		}
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// =========Preparation Registration Initiation Reviewer-2 Return============//
//
//	@Test(priority = 20, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_Reviewer2_Return_310(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Reviewer2_Return")
//				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer2_Return");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer2_Return_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// ============Preparation Registration Re-initiation===============//
//
//	@Test(priority = 21, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_Reviewer2_ReInitaition_310(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Re-initiation")
//				.assignAuthor(ConfigsReader.getPropValue("preparationInitiatorID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Re-initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("preparationInitiatorID"),
////				ConfigsReader.getPropValue("preparationInitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("preparationInitiatorID"),
//				ConfigsReader.getPropValue("preparationInitiatorPWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_ReInitaition_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// ============Preparation Registration Reviewer-1_Approval==================//
//
//	@Test(priority = 22, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_Reviwer1_Approve2_310(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// =======Preparation Registration Reviewer-2_Approval=================//
//
//	@Test(priority = 23, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_Reviwer2_Approve2_310(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Reviewer2_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer2_Approval");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----WorkTransfer Reg Initiation for Preparation Approver User----- //
//
//	String sheet8 = "WorkTranferPreApproverUser";
//	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);
//
//	@DataProvider(name = "workTranferPreparationApproverUser")
//	public Object[][] getWorkTransferRegForPreparationApproverUser() {
//
//		Object[][] obj = new Object[excel8.getRowCount()][1];
//		for (int i = 1; i <= excel8.getRowCount(); i++) {
//			HashMap<String, String> testData = excel8.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 24, dataProvider = "workTranferPreparationApproverUser", enabled = true)
//	public void workTransferRegForPreparationApproverUser(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("WorkTransfer_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 25, dataProvider = "workTranferPreparationApproverUser", enabled = true)
//	public void approvalOfWorkTransferRegForPreparationApproverUser(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTransfer_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");
//
////		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
////		} else {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
////		}
//
//		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		}
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// ==========Preparation Registration Approver_Approve===============//
//
//	@Test(priority = 26, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
//	public void Preparation_Registration_Approver_Approve_AuditTrails_310(HashMap<String, String> testData)
//			throws Throwable {
//
//		test = extent.createTest("DocumentPreparation_Registration_Approver_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Approver_Approval");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		plantSelection.plant1();
//
//		Document_PreparationFlow_2R1A_310Version
//				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// ==========Publish Initiation===============//
//
//	String sheet9 = "PublishFlow";
//	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);
//
//	@DataProvider(name = "publishFlow")
//	public Object[][] getPublish_Flow() throws Exception {
//		Object[][] obj = new Object[excel9.getRowCount()][1];
//		for (int i = 1; i <= excel9.getRowCount(); i++) {
//			HashMap<String, String> testData = excel9.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 27, dataProvider = "publishFlow", enabled = true)
//	public void Publish_Registration_Initaition(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("Document_Publish_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("preparationInitiatorID"),
////				ConfigsReader.getPropValue("preparationInitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("preparationInitiatorID"),
//				ConfigsReader.getPropValue("preparationInitiatorPWD"));
//
//		plantSelection.plant1();
//
//		publishFlow.Document_Publish_Registration_Initiation(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----WorkTransfer Reg Initiation for Publish Approver User----- //
//
//	String sheet10 = "WorkTranferPublishApproverUser";
//	ExcelUtilUpdated excel10 = new ExcelUtilUpdated(ExcelPath, sheet10);
//
//	@DataProvider(name = "workTranferPublishApproverUser")
//	public Object[][] getWorkTranferPublishApproverUser() {
//
//		Object[][] obj = new Object[excel10.getRowCount()][1];
//		for (int i = 1; i <= excel10.getRowCount(); i++) {
//			HashMap<String, String> testData = excel10.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 28, dataProvider = "workTranferPublishApproverUser", enabled = true)
//	public void workTranferPublishApproverUser(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("WorkTransfer_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("workTransferInitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("workTransferInitiatorID"),
////				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("workTransferInitiatorID"),
//				ConfigsReader.getPropValue("workTransferInitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 29, dataProvider = "workTranferPublishApproverUser", enabled = true)
//	public void approvalOfWorkTranferPublishApproverUser(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTransfer_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");
//
////		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
////		} else {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
////		}
//
//		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		}
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 30, dataProvider = "publishFlow", enabled = true)
//	public void Publish_Registration_Return(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("Document_Publish_Registration_Return")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Return");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		plantSelection.plant1();
//
//		publishFlow.Document_Publish_Registration_Return(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----WorkTransfer Reg Initiation for Publish Initiator User----- //
//
//	String sheet11 = "WorkTranferPublishInitiatorUser";
//	ExcelUtilUpdated excel11 = new ExcelUtilUpdated(ExcelPath, sheet11);
//
//	@DataProvider(name = "workTranferPublishInitiatorUser")
//	public Object[][] getWorkTranferPublishInitiatorUser() {
//
//		Object[][] obj = new Object[excel11.getRowCount()][1];
//		for (int i = 1; i <= excel11.getRowCount(); i++) {
//			HashMap<String, String> testData = excel11.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 31, dataProvider = "workTranferPublishInitiatorUser", enabled = true)
//	public void workTranferPublishInitiatorUser(HashMap<String, String> testData) throws Exception {
//
//		test = extent.createTest("WorkTransfer_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer Registration Initiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.worktransferregistration_310v(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 32, dataProvider = "workTranferPublishInitiatorUser", enabled = true)
//	public void approvalOfWorkTranferPublishInitiatorUser(HashMap<String, String> testData) {
//
//		test = extent.createTest("WorkTransfer_Registration_Approval")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "WorkTransfer_Registration_Approval");
//
////		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
////		} else {
////			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
////		}
//
//		if (testData.get("workTransferApproverUser") != null && testData.get("workTransferApproverPWD") != null) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					testData.get("workTransferApproverUser"), testData.get("workTransferApproverPWD"));
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		}
//
//		plantSelection.plant1();
//
//		WorkTransfer_Reg_APP_Audit_310Version.Worktransferapproval_310V(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 33, dataProvider = "publishFlow", enabled = true)
//	public void Publish_Registration_ReInitiation(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("Document_Publish_Registration_ReInitiation")
//				.assignAuthor(ConfigsReader.getPropValue("publishInitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_ReInitiation");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("publishInitiatorID"), ConfigsReader.getPropValue("publishInitiatorPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("publishInitiatorID"), ConfigsReader.getPropValue("publishInitiatorPWD"));
//
//		plantSelection.plant1();
//
//		publishFlow.Document_Publish_Registration_ReInitiation(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	@Test(priority = 34, dataProvider = "publishFlow", enabled = true)
//	public void Publish_Registration_Approve(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("Document_Publish_Registration_Approve")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Approve");
//
////		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
////				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("maintenanceCompany"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		plantSelection.plant1();
//
//		publishFlow.Document_Publish_Registration_Approve(testData);
//
//		Docsloginpage.docsiqlogout();
//	}

}
