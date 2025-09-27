package com.Automation.Testcases.epiq310;

import java.awt.AWTException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class CorrectionDocumentFlowWithCFTDocsIQ310V_TC extends ActionEngine {
	// =======================// Document Revision flow it includes Document
	// Return,Re-initiation, Approve and Audit Trails with data Validations
	// //=============================
	InitialDocumentFlowDocsIQ310V_TC initialFlow;
	String ExcelPath1 = "./TestData310/DocumentInitialFlow_310.xlsx";
	String ExcelPath2 = "./TestData310/DocumentCorrectionFlowwithCFT_310.xlsx";
	

	public CorrectionDocumentFlowWithCFTDocsIQ310V_TC() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
		initialFlow = new InitialDocumentFlowDocsIQ310V_TC();
	}

	// ============Preparation Request Flow==================//
	@DataProvider(name = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails")
	public Object[][] getDocumentPreparationRequestFlow() throws Exception {
		ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath1, "PreparationRequest_RegApp_Audit");
		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ==============Preparation Flow=========================//
	String sheet2 = "Preparation_Reg_App_Audit";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath1, sheet2);

	@DataProvider(name = "Preparation_Registration_Initiation_Approval_AuditTrails")
	public Object[][] Preparation_Registration_Initiation_Approval_AuditTrails() throws Exception {
		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ===========publish Flow======================//
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath1, "Publish_Flow");

	@DataProvider(name = "Publish_Flow")
	public Object[][] getPublish_Flow() throws Exception {
		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
		
	}
//	// Training Task
//		String sheet3 = "TrainingTask";
//		ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath1, sheet3);
//
//		@DataProvider(name = "Training Task Flow")
//		public Object[][] getTrainingTask() throws Exception {
//			Object[][] obj = new Object[excel3.getRowCount()][1];
//			for (int i = 1; i <= excel3.getRowCount(); i++) {
//				HashMap<String, String> testData = excel3.getTestDataInMap(i);
//				obj[i - 1][0] = testData;
//			}
//			return obj;
//		}
	@Test(priority = 1, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", dataProviderClass = InitialDocumentFlowDocsIQ310V_TC.class, enabled = true)
	public void Prerequisite_1flow(HashMap<String, String> testData) throws Throwable {
		initialFlow.PreparationRequest_Registration_Initaition_310(testData);
		initialFlow.PreparationRequest_Registration_Approve_AuditTrails_310(testData);
	}

	@Test(priority = 2, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", dataProviderClass = InitialDocumentFlowDocsIQ310V_TC.class, enabled = true)
	public void Prerequisite_2flow(HashMap<String, String> testData) throws Throwable {
		initialFlow.Preparation_Registration_Initaition_310(testData);
		initialFlow.Preparation_Registration_Reviwer1_Approve_310(testData);
		initialFlow.Preparation_Registration_Reviwer2_Approve2_310(testData);
		initialFlow.Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
	}
	
	
	@Test(priority = 3, dataProvider = "Training Task Flow", dataProviderClass = InitialDocumentFlowDocsIQ310V_TC.class, enabled = false)
	public void prerequisite_Trainingtask(HashMap<String, String> testData) throws Throwable 
	{
		initialFlow.trainingTaskInitiation_310(testData);
		initialFlow.trainingTaskApproval_310(testData);
	}

	@Test(priority = 4, dataProvider = "Publish_Flow", dataProviderClass = InitialDocumentFlowDocsIQ310V_TC.class, enabled = true)
	public void Prerequisite_3flow(HashMap<String, String> testData) throws Throwable {
		initialFlow.Publish_Registration_Initaition(testData);
		initialFlow.Publish_Registration_Approve(testData);

	}

	// =====================CorrectionFlow//===================================

	// ============Preparation Request Flow==================//
	@DataProvider(name = "DocumentCorrection_Document_Preparation_Request_Reg_Return_Approval_AuditTrails")
	public Object[][] getCorrectionDocumentPreparationRequestFlow() throws Exception {
		ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath2, "CRPreparationRequestRegAppAudit");
		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ==============Preparation Flow=========================//
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath2, "Cor_Preparation_Reg_App_Audit");

	@DataProvider(name = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails")
	public Object[][] getCorrection_Preparation_Registration_Initiation_Approval_AuditTrails() throws Exception {
		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

//		 ===============Preparation Request Registration Initiation==================//
	@Test(priority = 5, dataProvider = "DocumentCorrection_Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Initaition_Revision_310(HashMap<String, String> testData)
			throws Exception {

		test = extent.createTest("Documentcorrection_Document_Preparation_Request_Registration_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("DocumentCorrection_Document_Preparation_Request_Registration_Initiation.");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.CORRECTION_FLOW);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();

	}
	// ==========Preparation Request Registration Initiation Return=============//

	@Test(priority = 6, dataProvider = "DocumentCorrection_Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Return_310(HashMap<String, String> testData) throws AWTException {
		test = extent.createTest("DocumentCorrection_Document_PreparationRequest_Registration_Return")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_Document_PreparationRequest_Registration_Return");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version.Document_PreparationRequest_Registration_Return_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
	}

	// =====Preparation Request Registration Re-Initiation==========//

	@Test(priority = 7, dataProvider = "DocumentCorrection_Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Reinitaition_310(HashMap<String, String> testData) throws Exception {
		test = extent.createTest("DocumentCorrection_Flow_Document_PreparationRequest_Registration_Re-Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_Document_PreparationRequest_Registration_Re-Initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Reinitaition_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
	}

	// ====Preparation Request Registration Approval==========//

	@Test(priority = 8, dataProvider = "DocumentCorrection_Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Approve_Revision_AuditTrails_310(HashMap<String, String> testData)
			throws AWTException {

		test = extent.createTest("DocumentCorrection_Document_PreparationRequest_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_Document_PreparationRequest_Registration_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
	}

	// =======Preparation Flow======//

	// ======Preparation Registration Initiation=========//

	@Test(priority = 9, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Initaition_310_Revision(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Revision_DocumentPreparation_Registration_Initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
	}

	// ======Preparation Registration Initiation Return===========//

	@Test(priority = 10, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviewer1_Return_310_Revision(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Reviwer1_Return")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_DocumentPreparation_Registration_Reviwer1_Return");
		TimeUtil.mediumWait();
		
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//	
		
//		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer1_Return_310(testData,
				Constants.CFT_TASK_YES);
		
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
	}
	// =================CFT WorkIteam Registration================//

	@Test(priority = 11, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void CFTTaskInitiation_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("CFT Task Inititaion").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document Preparation Registration Approver Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		CFTTaskInitiation310V.taskInitiation_CFT(testData,Constants.AdcrFlow_NO);
		Docsloginpage.docsiqlogout();
	}

	// =================CFT WorkIteam Approval================//

	@Test(priority = 12, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void CFTTaskApproval_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("CFT Task Approval and Audit Trails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "CFT Task Approval and AuditTrails");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		CFTTaskInitiation310V.taskApproval_CFT(testData,Constants.AdcrFlow_NO);
		Docsloginpage.docsiqlogout();
	}

	// =====Preparation Registration Re-initiation=============//

	@Test(priority = 13, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_ReInitaition_310_Revision(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Re-initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_DocumentPreparation_Registration_Re-initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_ReInitaition_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
	}

	// ============Preparation Registration Reviewer-1_Approval==============//

	@Test(priority = 14, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve_310_Revision(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_DocumentPreparation_Registration_Reviewer1_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// =========Preparation Registration Initiation Reviewer-2 Return============//

	@Test(priority = 15, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviewer2_Return_310_Revision(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Reviewer2_Return")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_DocumentPreparation_Registration_Reviewer2_Return");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer2_Return_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
	}
	

	// ============Preparation Registration Re-initiation===============//

	@Test(priority = 16, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviewer2_ReInitaition_310_Revision(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Re-initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_DocumentPreparation_Registration_Re-initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_ReInitaition_310(testData);
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// ============Preparation Registration Reviewer-1_Approval==================//

	@Test(priority = 17, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve2_310_Revision(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_DocumentPreparation_Registration_Reviewer1_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// =======Preparation Registration Reviewer-2_Approval=================//

	@Test(priority = 18, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer2_Approve2_310_Revision(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Reviewer2_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_DocumentPreparation_Registration_Reviewer2_Approval");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
	}

	// ==========Preparation Registration Approver_Approve===============//

	@Test(priority = 19, dataProvider = "DocumentCorrection_Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Approver_Approve_AuditTrails_310_Revision(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentCorrection_DocumentPreparation_Registration_Approver_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentCorrection_DocumentPreparation_Registration_Approver_Approval_AuditTrails");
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

//=====================Publish Flow//==========================
	@Test(priority = 20, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Initaition_For_RevisionFlow(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("RevisionFlow_Document_Publish_Registration_Initiation")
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

	@Test(priority = 21, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Return_For_RevisionFlow(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("RevisionFlow_Document_Publish_Registration_Return")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Return");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Return(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 22, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_ReInitiation_For_RevisionFlow(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("RevisionFlow_Document_Publish_Registration_ReInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_ReInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_ReInitiation(testData);

		Docsloginpage.docsiqlogout();
	}

	// ==================Publish Registration Approval==================//

	@Test(priority = 23, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Approve_For_RevisionFlow_For_RevisionFlow(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("RevisionFlow_Document_Publish_Registration_Approve")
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

}
