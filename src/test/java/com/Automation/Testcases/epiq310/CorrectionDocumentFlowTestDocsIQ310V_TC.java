package com.Automation.Testcases.epiq310;

import java.awt.AWTException;
import java.util.HashMap;

import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class CorrectionDocumentFlowTestDocsIQ310V_TC extends ActionEngine {

	/**
	 * Document Correction flow it includes Document Return,Re-initiation, Approve
	 * and Audit Trails with Training Task.
	 */

	Document_Initial_New_Flow_310V initialFlow;
	String ExcelPath2 = "./TestData310/CorrectionDocumentFlowTestDocsIQ310V_TC.xlsx";

	public CorrectionDocumentFlowTestDocsIQ310V_TC() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
		initialFlow = new Document_Initial_New_Flow_310V();
	}

	// .....................Initial Flow Pre-Requisite Execution (Test Methods 1-8)

	@Test(priority = 1, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void PreparationRequest_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
		initialFlow.PreparationRequest_Registration_Initaition_310(testData);

	}

	@Test(priority = 2, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void PreparationRequest_Registration_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {
		initialFlow.PreparationRequest_Registration_Approve_AuditTrails_310(testData);
	}

	@Test(priority = 3, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void Preparation_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
		initialFlow.Preparation_Registration_Initaition_310(testData);
	}

	@Test(priority = 4, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void Preparation_Registration_Reviwer1_Approve_310(HashMap<String, String> testData) throws Throwable {

		initialFlow.Preparation_Registration_Reviwer1_Approve_310(testData);

	}

	@Test(priority = 5, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void Preparation_Registration_Reviwer2_Approve2_310(HashMap<String, String> testData) throws Throwable {

		initialFlow.Preparation_Registration_Reviwer2_Approve2_310(testData);
	}

	@Test(priority = 6, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void Preparation_Registration_Approver_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {
		initialFlow.Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
	}

	@DataProvider(name = "Training Task Flow")
	public Object[][] getTrainingTask() throws Exception {
		ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath2, "TrainingTask");
		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Training Task Initiation
	@Test(priority = 7, dataProvider = "Training Task Flow", enabled = true)
	public void trainingTaskInitiation_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Training Task Initiation").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Approver_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		trainingTaskInitiation310V.trainingTaskInititaion(testData, Constants.AdcrFlow_NO);
		Docsloginpage.docsiqlogout();
	}

	// Training Task Approval
	@Test(priority = 8, dataProvider = "Training Task Flow", enabled = true)
	public void trainingTaskApproval_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Training Task Approval and Audit Trails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Training Task Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		trainingTaskInitiation310V.trainingTask_Approval(testData, Constants.AdcrFlow_NO);
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 9, dataProvider = "Publish_Flow", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void Publish_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
		initialFlow.Publish_Registration_Initaition(testData);

	}

	@Test(priority = 10, dataProvider = "Publish_Flow", dataProviderClass = Document_Initial_New_Flow_310V.class, enabled = true)
	public void Publish_Registration_Approve_310(HashMap<String, String> testData) throws Throwable {

		initialFlow.Publish_Registration_Approve(testData);

	}

	// ................................Correction Flow - Actual Test................

	// Preparation Request Flow

	@DataProvider(name = "DocumentPreparationRequest_CorrectionFlow")
	public Object[][] getCorrectionDocumentPreparationRequestFlow() throws Exception {
		ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath2, "PreparationRequest_RegApp_Audit");
		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Preparation Request Initiation

	@Test(priority = 11, dataProvider = "DocumentPreparationRequest_CorrectionFlow", enabled = true)
	public void PreparationRequest_Registration_Initaition_Correction_310(HashMap<String, String> testData)
			throws Exception {

		test = extent.createTest("RevisinFlow_Document_Preparation_Request_Registration_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("RevisinFlow_Document_Preparation_Request_Registration_Initiation.");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.CORRECTION_FLOW);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();

	}
	// Preparation Request Registration Initiation Return

	@Test(priority = 12, dataProvider = "DocumentPreparationRequest_CorrectionFlow", enabled = true)
	public void PreparationRequest_Registration_Return_310(HashMap<String, String> testData) throws AWTException {
		test = extent.createTest("CorrectionFlow_Document_PreparationRequest_Registration_Return")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "CorrectionFlow_Document_PreparationRequest_Registration_Return");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version.Document_PreparationRequest_Registration_Return_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();

	}

	// Preparation Request Registration Re-Initiation

	@Test(priority = 13, dataProvider = "DocumentPreparationRequest_CorrectionFlow", enabled = true)
	public void PreparationRequest_Registration_Reinitaition_310(HashMap<String, String> testData) throws Exception {
		test = extent.createTest("Correction Flow Document PreparationRequest Registration Re-Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "CorrectionFlow_Document_PreparationRequest_Registration_Re-Initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Reinitaition_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// Preparation Request Registration Approval

	@Test(priority = 14, dataProvider = "DocumentPreparationRequest_CorrectionFlow", enabled = true)
	public void PreparationRequest_Registration_Approve_Correction_AuditTrails_310(HashMap<String, String> testData)
			throws AWTException {

		test = extent.createTest("CorrectionFlow Document PreparationRequest Registration Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "CorrectionFlow_Document_PreparationRequest_Registration_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// ...........................Preparation Flow........................
	@DataProvider(name = "DocumentPreparationFlow_CorrectionFlow")
	public Object[][] getDocumentPreparation_Correction() throws Exception {
		ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath2, "Preparation_Reg_App");
		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Preparation Registration Initiation

	@Test(priority = 15, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_Initaition_310_Correction(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Correction Document Preparation Registration Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_YES);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// Preparation Registration Initiation Return Review-1

	@Test(priority = 16, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_Reviewer1_Return_310_Correction(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Correction_DocumentPreparation_Registration_Reviwer1_Return")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Reviwer1_Return");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer1_Return_310(testData,
				Constants.CFT_TASK_NO);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// Preparation Registration Re-initiation

	@Test(priority = 17, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_ReInitaition_310_Correction(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Correction_DocumentPreparation_Registration_Re-initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Re-initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_ReInitaition_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// Preparation Registration Reviewer-1_Approval

	@Test(priority = 18, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve_310_Correction(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Correction_DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Reviewer1_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// Preparation Registration Initiation Reviewer-2 Return

	@Test(priority = 19, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_Reviewer2_Return_310_Correction(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Correction_DocumentPreparation_Registration_Reviewer2_Return")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Reviewer2_Return");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer2_Return_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// Preparation Registration Re-initiation

	@Test(priority = 20, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_Reviewer2_ReInitaition_310_Correction(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Correction_DocumentPreparation_Registration_Re-initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Re-initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_ReInitaition_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// ................Preparation Registration
	// Reviewer-1_Approval....................//

	@Test(priority = 21, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve2_310_Correction(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Correction_DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Reviewer1_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// ..................Preparation Registration
	// Reviewer-2_Approval.................//

	@Test(priority = 22, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_Reviwer2_Approve2_310_Correction(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Correction_DocumentPreparation_Registration_Reviewer2_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Reviewer2_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// ........................Preparation Registration
	// Approver_Approve....................//

	@Test(priority = 23, dataProvider = "DocumentPreparationFlow_CorrectionFlow", enabled = true)
	public void Preparation_Registration_Approver_Approve_AuditTrails_310_Correction(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Correction_DocumentPreparation_Registration_Approver_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Correction_DocumentPreparation_Registration_Approver_Approval_AuditTrails");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();

	}

	// Training Task Initiation
	@Test(priority = 24, dataProvider = "Training Task Flow", enabled = true)
	public void trainingTaskInitiation_310_CorrectionFlow(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Training Task Initiation").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Approver_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		trainingTaskInitiation310V.trainingTaskInititaion(testData, Constants.AdcrFlow_NO);
		Docsloginpage.docsiqlogout();
	}

	// Training Task Approval
	@Test(priority = 25, dataProvider = "Training Task Flow", enabled = true)
	public void trainingTaskApproval_310_CorrectionFlow(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Training Task Approval and Audit Trails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Training Task Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		trainingTaskInitiation310V.trainingTask_Approval(testData, Constants.AdcrFlow_NO);
		Docsloginpage.docsiqlogout();
	}// ----------------Publish_Flow--------------

	@DataProvider(name = "DocumentPublishFlow_CorrectionFlow")
	public Object[][] getPublish_Flow_Correction() throws Exception {
		ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath2, "Publish_Flow");
		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Publish Registration Registration
	@Test(priority = 26, dataProvider = "DocumentPublishFlow_CorrectionFlow", enabled = true)
	public void Publish_Registration_Initaition(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document Publish Registration Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document Publish Registration Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	// Publish Return Flow
	@Test(priority = 27, dataProvider = "DocumentPublishFlow_CorrectionFlow", enabled = true)
	public void Publish_Registration_Return(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document Publish Registration Return")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document Publish Registration Return");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Return(testData);
		Docsloginpage.docsiqlogout();
	}

	// Publish Re-Initiation Flow
	@Test(priority = 28, dataProvider = "DocumentPublishFlow_CorrectionFlow", enabled = true)
	public void Publish_Registration_ReInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document Publish Registration Re-initiation")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document Publish Registration Re-initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_ReInitiation(testData);
		Docsloginpage.docsiqlogout();
	}

	// Publish Registration Approval
	@Test(priority = 29, dataProvider = "DocumentPublishFlow_CorrectionFlow", enabled = true)
	public void Publish_Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document Publish Registration Approve")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document Publish Registration Approve");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Approve(testData);

		Docsloginpage.docsiqlogout();
	}

	// ...................Print Request Flow..............
	// Print Request Registration initiation

	@DataProvider(name = "DocumentPrintFlow_Correction")
	public Object[][] getPrintFlow_Correction() throws Exception {
		ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath2, "Print_Request_Flow");
		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 30, dataProvider = "DocumentPrintFlow_Correction", enabled = true)
	public void print_Request_Registration(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_Print_Request_0R1A_310Version.PrintRequest_Registration_Initiation_withprinttype(testData);
		Docsloginpage.docsiqlogout();
	}

	// Print Request Registration initiation Return
	@Test(priority = 31, dataProvider = "DocumentPrintFlow_Correction", enabled = true)
	public void print_Request_Registration_Return(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_Print_Request_0R1A_310Version.print_Request_Approval_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Print Request Registration Re-initiation
	@Test(priority = 32, dataProvider = "DocumentPrintFlow_Correction", enabled = true)
	public void print_Request_Registration_Reinitiation(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_Print_Request_0R1A_310Version.PrintRequest_Registration_ReInitiation_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Print Request Registration Re-initiation Approval
	@Test(priority = 33, dataProvider = "DocumentPrintFlow_Correction", enabled = true)
	public void print_Request_Registration_Approve(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_Print_Request_0R1A_310Version.print_Request_Approval_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Print flow
	@Test(priority = 34, dataProvider = "DocumentPrintFlow_Correction", enabled = true)
	public void print_(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Print");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_Print_Request_0R1A_310Version.printFlow(testData);
		Docsloginpage.docsiqlogout();
	}

	// ..........Re-Print Request Flow..............

	@DataProvider(name = "ReprinReqestFlow_Correction")
	public Object[][] getReprintRequestFlow_Correction() throws Exception {
		ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath2, "reprintRequestAuditTrails");
		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Re-Print Request Registration Initiation

	@Test(priority = 35, dataProvider = "ReprinReqestFlow_Correction", enabled = true)
	public void documentReprintRequestWithAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Initiation").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Reprint_Request_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID").trim(), ConfigsReader.getPropValue("InitiatorPWD").trim());
		plantSelection.plant1();
		
		reprintRequest.document_Reprint_Req_Registration(testData);
		Docsloginpage.docsiqlogout();

	}

	// Re-Print Request Registration Return

	@Test(priority = 36, dataProvider = "ReprinReqestFlow_Correction", enabled = true)
	public void Reprint_Request_Return(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Return").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Reprint_Approval_With_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		reprintRequest.documentReprintReq_ReturnAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

	// Re-Print Request Registration Re-Initiation

	@Test(priority = 37, dataProvider = "ReprinReqestFlow_Correction", enabled = true)
	public void documentReprintRequest_ReInit(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Re Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory("Reprint_Request_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID").trim(), ConfigsReader.getPropValue("InitiatorPWD").trim());
		plantSelection.plant1();
		reprintRequest.RePrintRequest_Registration_Re_Initiation_Main_310(testData);
		Docsloginpage.docsiqlogout();

	}

	// Re-Print Request Registration Approval and AuditTrails
	@Test(priority = 38, dataProvider = "ReprinReqestFlow_Correction", enabled = true)
	public void reprinApprovalAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Reprint_Approval_With_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		reprintRequest.documentReprintReq_ApprovalAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}