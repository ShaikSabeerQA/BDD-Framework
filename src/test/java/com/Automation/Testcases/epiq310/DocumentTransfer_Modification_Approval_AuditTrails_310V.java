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

public class DocumentTransfer_Modification_Approval_AuditTrails_310V extends ActionEngine {

	String ExcelPath = "./TestData310/DocumentTransfer_Modification_Approval_AuditTrails_TestData.xlsx";
	
	public DocumentTransfer_Modification_Approval_AuditTrails_310V() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));

	}

//=======================// Document Initial flow it includes Document Return, Re-initiation, Approve and Audit Trails with data Validations //=============================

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

// ===============Preparation Request Registration Initiation==================//

	@Test(priority = 1, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Initaition_310(HashMap<String, String> testData) throws Exception {

		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("DocumentTransferModificationflow"));
		n = 0;
		screenshotCounter = 0;
		test = extent.createTest("Document_Preparation_Request_Registration_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Registration_Initiation.");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);

		Docsloginpage.docsiqlogout();

	}

// ====Preparation Request Registration Approval==========//

	@Test(priority = 2, dataProvider = "Document_Preparation_Request_Reg_Return_Approval_AuditTrails", enabled = true)
	public void PreparationRequest_Registration_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws AWTException {

		test = extent.createTest("Document_PreparationRequest_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Approval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);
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

	@Test(priority = 3, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Initaition_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);
		TimeUtil.shortWait();
		Docsloginpage.docsiqlogout();
	}

// ============Preparation Registration Reviewer-1_Approval==============//

	@Test(priority = 4, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		TimeUtil.shortWait();
		Docsloginpage.docsiqlogout();
	}

// =======Preparation Registration Reviewer-2_Approval=================//

	@Test(priority = 5, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Reviwer2_Approve2_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Reviewer2_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer2_Approval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
		TimeUtil.shortWait();
		Docsloginpage.docsiqlogout();
	}

// ==========Preparation Registration Approver_Approve===============//

	@Test(priority = 6, dataProvider = "Preparation_Registration_Initiation_Approval_AuditTrails", enabled = true)
	public void Preparation_Registration_Approver_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Approver_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentPreparation_Registration_Approver_Approval_AuditTrails");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
	}

// ====================Publish_Flow===================//

	String sheet3 = "Publish_Flow";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "Publish_Flow")
	public Object[][] getPublish_Flow() throws Exception {
		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Initaition(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

//==================Publish Registration Approval==================//
	@Test(priority = 8, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Approve")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Approve");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Approve(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Transfer Registration Initiation

	String TransferSheet = "DocTransfer_Reg_Approve_Audit";
	ExcelUtilUpdated TransferExcel = new ExcelUtilUpdated(ExcelPath, TransferSheet);

	@DataProvider(name = "DocumentTransfer_Registration_Approve_Audittrails")
	public Object[][] getDocumentTransfer_Registration_Approve_Audittrails() throws Exception {

		Object[][] obj = new Object[TransferExcel.getRowCount()][1];
		for (int i = 1; i <= TransferExcel.getRowCount(); i++) {
			HashMap<String, String> testData = TransferExcel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "DocumentTransfer_Registration_Approve_Audittrails", enabled = true)
	public void DocumentTransfer_Registration_Initiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Transfer_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registration_Initiation");
		TimeUtil.shortWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newDocumentTransfer_Registration_Approval_AuditTrails_310Version
				.DocumentTransfer_Registration_Initiation(testData);
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 10, dataProvider = "DocumentTransfer_Registration_Approve_Audittrails", enabled = true)
	public void DocumentTransfer_Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentTransfer_Registartion_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registartion_Approval");
		TimeUtil.shortWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newDocumentTransfer_Registration_Approval_AuditTrails_310Version.DocumentTransfer_Registration_Drop(testData);
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 11, dataProvider = "DocumentTransfer_Registration_Approve_Audittrails", enabled = true)
	public void DocumentTransfer_Registration_StatusChange(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Transfer_Registration_StatusChange")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registration_StatusChange");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newDocumentTransfer_Registration_Approval_AuditTrails_310Version
				.DocumentTransfer_StatusChange_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 12, dataProvider = "DocumentTransfer_Registration_Approve_Audittrails", enabled = true)
	public void DocumentTransfer_Registration_Modification(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Transfer_Registration_Modification")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registration_Modification");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newDocumentTransfer_Registration_Approval_AuditTrails_310Version
				.DocumentTransfer_Modification_Initiation(testData);
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 13, dataProvider = "DocumentTransfer_Registration_Approve_Audittrails", enabled = true)
	public void DocumentTransfer_Registration_Modification_Return(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Transfer_Registration_Modification")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registration_Modification");
		TimeUtil.longwait();

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newDocumentTransfer_Registration_Approval_AuditTrails_310Version.DocumentTransfer_Modification_Return(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Transfer Modification Re-Initiation

	@Test(priority = 14, dataProvider = "DocumentTransfer_Registration_Approve_Audittrails", enabled = true)
	public void DocumentTransfer_Modification_RE_Initiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Transfer_Modification_Re_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Modification_Initiation");
		TimeUtil.shortWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newDocumentTransfer_Registration_Approval_AuditTrails_310Version
				.DocumentTransfer_Modification_Re_Initiation(testData);
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 15, dataProvider = "DocumentTransfer_Registration_Approve_Audittrails", enabled = true)
	public void DocumentTransfer_Modification_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentTransfer_Registartion_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registartion_Approval");
		TimeUtil.shortWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newDocumentTransfer_Registration_Approval_AuditTrails_310Version
				.DocumentTransfer_Modification_Approve(testData);
		Docsloginpage.docsiqlogout();

	}

	@Test(priority = 16, dataProvider = "DocumentTransfer_Registration_Approve_Audittrails", enabled = true)
	public void DocumentTransfer_Modification_AuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentTransfer_Modification_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Modification_AuditTrails");
 
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();
		newDocumentTransfer_Registration_Approval_AuditTrails_310Version
				.DocumentTransfer_Modification_AuditTrails(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 17, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_plant2Registration_Initaition(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant2();

		publishFlow.Document_Publish_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	// ==================Publish Registration Approval==================//
	@Test(priority = 18, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_plant2Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Approve")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Approve");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant2();

		publishFlow.Document_Publish_Registration_Approve(testData);

		Docsloginpage.docsiqlogout();

	}

	// ============Print Request Registration initiation===============//
	String sheet4 = "Print_Request_Flow";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "Print_Request_Registration")
	public Object[][] Print_Registration_Initiation() throws Exception {
		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 19, dataProvider = "Print_Request_Registration", enabled = true)
	public void print_Request_Registration(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant2();
		Document_Print_Request_0R1A_310Version.PrintRequest_Registration_Initiation_withprinttype(testData);
		Docsloginpage.docsiqlogout();
	}

	// ============Print Request Registration
	// Approval===============//
	@Test(priority = 20, dataProvider = "Print_Request_Registration", enabled = true)
	public void print_Request_Registration_Approve(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant2();
		Document_Print_Request_0R1A_310Version.print_Request_Approval_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ============Print flow===============//
	@Test(priority = 21, dataProvider = "Print_Request_Registration", enabled = false)
	public void print_(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Print");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant2();
		Document_Print_Request_0R1A_310Version.printFlow(testData);
		Docsloginpage.docsiqlogout();
	}

}
