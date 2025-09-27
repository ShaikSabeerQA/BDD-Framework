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

/**
 * This test case verifies the complete initial flow of the application. It
 * includes the CFT task and executed after the preparation phase.
 */

public class InitialDocumentFlowWithCFTDocsIQ310V_TC extends ActionEngine {

	String ExcelPath = "./TestData310/Training and CFT Initiation And Approve And AuditTrails All Flows_310V.xlsx";

	public InitialDocumentFlowWithCFTDocsIQ310V_TC() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	// ----------------Preparation Request Flow---------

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
	// Preparation Request Registration Initiation

	@Test(priority = 1, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Initaition_310(HashMap<String, String> testData) throws Exception {

		n = 0;
		screenshotCounter = 0;
		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("InitialFlow_With_CFTTask"));

		test = extent.createTest("Document Preparation Request Registration Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document Preparation Request Registration Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);

		Docsloginpage.docsiqlogout();

	}

	// Preparation Request Registration Approval

	@Test(priority = 2, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws AWTException {

		test = extent.createTest("Document Preparation Request Registration Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document Preparation Request Registration Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ----------Preparation Flow-----------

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

	// Preparation Registration Initiation

	@Test(priority = 3, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document Preparation Registration Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document Preparation Registration Initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);
		Docsloginpage.docsiqlogout();
	}

	// Work Allocation Mapping CFT Task

	String sheet3 = "CFT Task";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "CFTTask")
	public Object[][] getCFTTask() throws Exception {
		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Work Allocation

	@Test(priority = 4, dataProvider = "CFTTask", enabled = true)
	public void workAllocation_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Work Allocation Mapping CFT Task").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document Preparation Registration Approver Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		
		plantSelection.plant1();

		CFTTaskInitiation310V.workAllocation_CFTTask(testData);
		Docsloginpage.docsiqlogout();
	}

	// CFT Task Initiation
	@Test(priority = 5, dataProvider = "CFTTask", enabled = true)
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

	// CFT Task Approval
	@Test(priority = 6, dataProvider = "CFTTask", enabled = true)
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

	// ============Preparation Registration Reviewer-1_Approval==============//

	@Test(priority = 7, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document Preparation Registration Reviewer1 Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document Preparation Registration Reviewer1 Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// =======Preparation Registration Reviewer-2_Approval=================//

	@Test(priority = 8, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer2_Approve2_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document Preparation Registration Reviewer2 Approva")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation Registration Reviewer2 Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// =======Preparation Registration _Approval=================//
	@Test(priority = 9, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Approver_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("Document Preparation Registration Approver Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation Registration Approver Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ----------------Publish_Flow--------------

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

	// Publish Registration Registration
	@Test(priority = 10, dataProvider = "Publish_Flow", enabled = true)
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

	// Publish Registration Approval
	@Test(priority = 11, dataProvider = "Publish_Flow", enabled = true)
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

}
