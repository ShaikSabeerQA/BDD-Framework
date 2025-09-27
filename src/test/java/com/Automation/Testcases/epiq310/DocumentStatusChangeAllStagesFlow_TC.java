package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

// This Test class is about changing the document status change for Preparation request 
//Re-Initaiation, Preparation registration, Re-Initiation , Publish registration and Publish Re-Initiation

public class DocumentStatusChangeAllStagesFlow_TC extends ActionEngine {

	String ExcelPath = "./TestData310/DocumentStatusChangeFlow_310.xlsx";

	public DocumentStatusChangeAllStagesFlow_TC() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	// ============Preparation Request Flow==================//
	@DataProvider(name = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails")
	public Object[][] getDocumentPreparationRequestFlow() throws Exception {
		ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, "PreparationRequest_RegApp_Audit");
		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
		spark.config().setReportName("End To End Execution -Document Status Change Flow All Stages");
		n = 0;
		screenshotCounter = 0;
		test = extent.createTest("Document Status Changre for Preparation Request Registration Re_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Status Changre for Preparation Request Registration Re_Initiation.");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);
		Docsloginpage.docsiqlogout();
		// ------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version.Document_PreparationRequest_Registration_Return_310(testData);
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeRegistaration();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
		// --------------------------------------------------------------------------

	}

	@Test(priority = 2, enabled = true)
	public void documentStatusChangeAprovalFlow() {

		test = extent.createTest("Document Status Change Aproval for Preparation Request Re-Initiaion.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Status Change Aproval for Preparation Request Re-Initiaion.");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeAproval();
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 3, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {

		test = extent
				.createTest("Document Status Change Registration for Document Preparation Registration Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						"Document Status Change Registration for Document Preparation Registration Initiation.");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeRegistaration();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
		// --------------------------------------------------------------------------

	}

	@Test(priority = 4, enabled = true)
	public void documentStatusChangeAprovalFlowforPreparationRegistrationFlow() {

		test = extent.createTest("Document Status Change Aproval for Preparation Registration")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Status Change Aproval for Preparation Registration");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeAproval();
		Docsloginpage.docsiqlogout();
	}

	/// ========================================
	@Test(priority = 5, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void DocumentStatusChangeForDocumentPreparation_RegistrationRe_Initaition_310(
			HashMap<String, String> testData) throws Throwable {

		test = extent
				.createTest("Document Status Change Registration for Document Preparation Registration Re_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Registration_Re_Initiation.");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);
		Docsloginpage.docsiqlogout();
		// ------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		TimeUtil.mediumWait();
	//	TimeUtil.mediumWait();
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//		
//		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer1_Return_310(testData,
				Constants.TRAINING_TASK_NO);
		
		
	TimeUtil.mediumWait();
	Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeRegistaration();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
		// --------------------------------------------------------------------------

	}

	@Test(priority = 6, enabled = true)
	public void documentStatusChangeAprovalFlowforPreparationRe_InitiationFlow() {

		test = extent.createTest("Document Status Change Aproval for Preparation Registration Re_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Status Change Aproval for Preparation Registration Re_Initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeAproval();
		Docsloginpage.docsiqlogout();
	}

	
	
	@Test(priority = 7, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void DocumentStatusChangeForDocumentPublishRegistrations_Initaition_310(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Document Status Change For Document Publish Registration Initaition")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Status Change For Document Publish Registration Initaition");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);
		Docsloginpage.docsiqlogout();
		// ------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
		// --------------------------------------------------------------------------
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		// ---------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeRegistaration();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
		// --------------------------------------------------------------------------

	}

	@Test(priority = 8, enabled = true)
	public void documentStatusChangeAprovalFlowforDocumentPublishRegistrationFlow() {

		test = extent.createTest("Document Status Change Aproval for Publish Registration Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Status Change Aproval for Publish Registration Initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeAproval();
		Docsloginpage.docsiqlogout();
	}
	

	// -=-=--=-=-=-=-=-=--=-=-=-
	@Test(priority = 9, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void DocumentStatusChangeForDocumentPublishRegistrationsRe_Initaition_310(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Document Status Change For Document Publish Registration Re_Initaition")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Status Change For Document Publish Registration Re_Initaition");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);
		Docsloginpage.docsiqlogout();
		// ------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
		// --------------------------------------------------------------------------
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		// ---------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		// ---------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		publishFlow.Document_Publish_Registration_Initiation(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();
		// ---------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		publishFlow.Document_Publish_Registration_Return(testData);
		TimeUtil.mediumWait();
		Docsloginpage.docsiqlogout();

		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeRegistaration();
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
		// --------------------------------------------------------------------------

	}

	@Test(priority = 10, enabled = true)
	public void documentStatusChangeAprovalFlowforDocumentPublishRegistrationRe_InitiationFlow() {

		test = extent.createTest("Document Status Change Aproval for Publish Registration Re_Initation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Status Change Aproval for Publish Registration Re_Initation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		documentStatusChangeflow.documentStatusChangeAproval();
		Docsloginpage.docsiqlogout();
	}

}
