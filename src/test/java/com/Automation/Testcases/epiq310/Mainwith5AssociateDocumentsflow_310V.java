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

public class Mainwith5AssociateDocumentsflow_310V extends ActionEngine{
	
	
	
	//=======================// Document Initial flow it includes Document Return, Re-initiation, Approve and Audit Trails //=============================

		String ExcelPath = "./TestData310/DocumentInitialFlow_310.xlsx";

		public Mainwith5AssociateDocumentsflow_310V() {
			super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
		}

		// ================Preparation Request Flow==========================//

		String sheet1 = "PreparationRequest_RegApp_Audit";
		ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

		@DataProvider(name = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails")
		public Object[][] getdocument_preparation_RequestFlow() throws Exception {
			Object[][] obj = new Object[excel1.getRowCount()][1];
			for (int i = 1; i <= excel1.getRowCount(); i++) {
				HashMap<String, String> testData = excel1.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}

//		 ===============Preparation Request Registration Initiation==================//

		@Test(priority = 1, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
		public void PreparationRequest_Registration_Initaition_310(HashMap<String, String> testData) throws Exception {

			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Initial_flow"));
			n = 0;
			screenshotCounter = 0;
			test = extent.createTest("Document_Preparation_Request_Registration_Initiation.")
					.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
					.assignCategory("Document_Preparation_Request_Registration_Initiation.");
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
			plantSelection.plant1();
			Document_PreparationRequestFlow_0R1A_310version
					.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// ==========Preparation Request Registration Initiation Return=============//

		@Test(priority = 2, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
		public void PreparationRequest_Registration_Return_310(HashMap<String, String> testData) throws AWTException {

			test = extent.createTest("Document_PreparationRequest_Registration_Return")
					.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
							CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Return");
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
			plantSelection.plant1();
			Document_PreparationRequestFlow_0R1A_310version.Document_PreparationRequest_Registration_Return_310(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// =====Preparation Request Registration Re-Initiation==========//

		@Test(priority = 3, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
		public void PreparationRequest_Registration_Reinitaition_310(HashMap<String, String> testData) throws Exception {

			test = extent.createTest("Document_PreparationRequest_Registration_Re-Initiation")
					.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
					.assignCategory(CommonStrings.TestCaseName.getValue()
							+ "Document_PreparationRequest_Registration_Re-Initiation");
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
			plantSelection.plant1();
			Document_PreparationRequestFlow_0R1A_310version
					.Document_PreparationRequest_Registration_Reinitaition_310(testData);
			TimeUtil.shortertWait();
			Docsloginpage.docsiqlogout();

		}

		// ====Preparation Request Registration Approval==========//

		@Test(priority = 4, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
		public void PreparationRequest_Registration_Approve_AuditTrails_310(HashMap<String, String> testData)
				throws AWTException {

			test = extent.createTest("Document_PreparationRequest_Registration_Approval")
					.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
							CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Approval");
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
			plantSelection.plant1();
			Document_PreparationRequestFlow_0R1A_310version
					.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// =======Preparation Flow======//

		String sheet2 = "Preparation_Reg_App_Audit";
		ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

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

		@Test(priority = 5, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
		public void Preparation_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
			test = extent.createTest("DocumentPreparation_Registration_Initiation")
					.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
					.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");
			TimeUtil.mediumWait();
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
			plantSelection.plant1();
			Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition1Main_5Associates_310(testData,Constants.TRAINING_TASK_NO);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// ======Preparation Registration Initiation Return===========//

		@Test(priority = 6, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
		public void Preparation_Registration_Reviewer1_Return_310(HashMap<String, String> testData) throws Throwable {
			test = extent.createTest("DocumentPreparation_Registration_Reviwer1_Return")
					.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviwer1_Return");
//			
//			TimeUtil.mediumWait();
//			test = extent.createTest("DocumentPreparation_Registration_Return")
//					.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
//							CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Return");

			TimeUtil.mediumWait();
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));

//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

			plantSelection.plant1();
			Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer1_Return_310(testData,
					Constants.CFT_TASK_NO);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// =====Preparation Registration Re-initiation=============//

		@Test(priority = 7, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
		public void Preparation_Registration_ReInitaition_310(HashMap<String, String> testData) throws Throwable {
			test = extent.createTest("DocumentPreparation_Registration_Re-initiation")
					.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Re-initiation");
			TimeUtil.mediumWait();
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
			plantSelection.plant1();
			Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_ReInitaition1Main_5Associates_310(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// ============Preparation Registration Reviewer-1_Approval==============//

		@Test(priority = 8, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
		public void Preparation_Registration_Reviwer1_Approve_310(HashMap<String, String> testData) throws Throwable {
			test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
					.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");
			TimeUtil.mediumWait();
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
			plantSelection.plant1();
			Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// =========Preparation Registration Initiation Reviewer-2 Return============//

		@Test(priority = 9, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
		public void Preparation_Registration_Reviewer2_Return_310(HashMap<String, String> testData) throws Throwable {
			test = extent.createTest("DocumentPreparation_Registration_Reviewer2_Return")
					.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer2_Return");
			TimeUtil.mediumWait();
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
			plantSelection.plant1();
			Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviewer2_Return_310(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// ============Preparation Registration Re-initiation===============//

		@Test(priority = 10, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
		public void Preparation_Registration_Reviewer2_ReInitaition_310(HashMap<String, String> testData) throws Throwable {
			test = extent.createTest("DocumentPreparation_Registration_Re-initiation")
					.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Re-initiation");
			TimeUtil.mediumWait();
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
			plantSelection.plant1();
			Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_ReInitaition1Main_5Associates_310(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// ============Preparation Registration Reviewer-1_Approval==================//

		@Test(priority = 11, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
		public void Preparation_Registration_Reviwer1_Approve2_310(HashMap<String, String> testData) throws Throwable {
			test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
					.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");
			TimeUtil.mediumWait();
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
			plantSelection.plant1();
			Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		// =======Preparation Registration Reviewer-2_Approval=================//

		@Test(priority = 12, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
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

		@Test(priority = 13, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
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

		String sheet4 = "Publish_Flow";
		ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

		@DataProvider(name = "Publish_Flow")
		public Object[][] getPublish_Flow() throws Exception {
			Object[][] obj = new Object[excel4.getRowCount()][1];
			for (int i = 1; i <= excel4.getRowCount(); i++) {
				HashMap<String, String> testData = excel4.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}

		@Test(priority = 16, dataProvider = "Publish_Flow", enabled = true)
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

		@Test(priority = 17, dataProvider = "Publish_Flow", enabled = true)
		public void Publish_Registration_Return(HashMap<String, String> testData) throws Throwable {

			test = extent.createTest("Document_Publish_Registration_Return")
					.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
					.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Return");
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
			plantSelection.plant1();
			publishFlow.Document_Publish_Registration_Return(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

		@Test(priority = 18, dataProvider = "Publish_Flow", enabled = true)
		public void Publish_Registration_ReInitiation(HashMap<String, String> testData) throws Throwable {

			test = extent.createTest("Document_Publish_Registration_ReInitiation")
					.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
					.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_ReInitiation");
			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
			plantSelection.plant1();
			publishFlow.Document_Publish_Registration_ReInitiation(testData);
			TimeUtil.mediumWait();
			Docsloginpage.docsiqlogout();

		}

	//==================Publish Registration Approval==================//
		@Test(priority = 19, dataProvider = "Publish_Flow", enabled = true)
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
	
	

}
