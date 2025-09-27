package com.Automation.Testcases.epiq310;

import java.awt.AWTException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Document_Return_Flow_310V_Testcase extends ActionEngine {

	String ExcelPath = "./TestData310/Document_Return_Flow_310V.xlsx";

	public Document_Return_Flow_310V_Testcase() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	String sheet1 = "PreparationRequest_RegApp";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Document_preparation_Request_Reg_Drop_Return_Approval")

	public Object[][] getdocument_preparation_Request() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Preparation Request Registration Initiation

	@Test(priority = 1, dataProvider = "Document_preparation_Request_Reg_Drop_Return_Approval", enabled = true)
	public void PreparationRequestRegistrationInotiation310v(HashMap<String, String> testData) throws Exception {

		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("DocumentReturn"));
		n = 0;
		screenshotCounter = 0;
		test = extent.createTest("Document_Preparation_Request_Registration_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))
				.assignCategory("Document_Preparation_Request_Registration_Initiation.");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();
		Preparation_Request1R1A_310version.PreparationRequest_1R1A_310V(testData);
		Docsloginpage.docsiqlogout();

	}

	// Document Preparation Request Registration Drop

	@Test(priority = 2, dataProvider = "Document_preparation_Request_Reg_Drop_Return_Approval", enabled = true)
	public void PreparationRequestReg_Drop310(HashMap<String, String> testData) throws AWTException {

		test = extent.createTest("Document_PreparationRequest_Registration_Drop")

				.assignAuthor(ConfigsReader.getPropValue("310_Reviewer1ID_ST"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Drop");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("310_Reviewer1ID_ST"), ConfigsReader.getPropValue("310Initiatorpwd_ST_wrt"));
		plantSelection.plant1();
		Preparation_Request1R1A_310version.PreparationRequestDrop_310_1R1A(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Preparation Request Registration Initiation
	@Test(priority = 3, dataProvider = "Document_preparation_Request_Reg_Drop_Return_Approval", enabled = true)
	public void PreparationRequestRegistration310v(HashMap<String, String> testData) throws Exception {

		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("DocumentReturn"));
		n = 0;
		screenshotCounter = 0;
		test = extent.createTest("Document_Preparation_Request_Registration_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))
				.assignCategory("Document_Preparation_Request_Registration_Initiation.");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();
		Preparation_Request1R1A_310version.PreparationRequest_1R1A_310V(testData);
		Docsloginpage.docsiqlogout();

	}
	// Document Preparation Request Registration Initiation Return

	@Test(priority = 4, dataProvider = "Document_preparation_Request_Reg_Drop_Return_Approval", enabled = true)
	public void PreparationRequestReg_Return310(HashMap<String, String> testData) throws AWTException {

		test = extent.createTest("Document_PreparationRequest_Registration_Return")

				.assignAuthor(ConfigsReader.getPropValue("310_Reviewer1ID_ST"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Return");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("310_Reviewer1ID_ST"), ConfigsReader.getPropValue("310_Reviewer1PWD_ST"));
		plantSelection.plant1();
		Preparation_Request1R1A_310version.PreparationRequestReturn_310_1R1A(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Preparation Request Registration Initiation Re-Initiation

	@Test(priority = 5, dataProvider = "Document_preparation_Request_Reg_Drop_Return_Approval", enabled = true)
	public void PreparationRequestReg_Reinitiation310(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_PreparationRequest_Registration_Re-Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Document_PreparationRequest_Registration_Re-Initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();
		Preparation_Request1R1A_310version.PreparationRequest_Re_initiation_1R1A_310V(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Preparation Request Registration Initiation Reviewer Approval
	@Test(priority = 6, dataProvider = "Document_preparation_Request_Reg_Drop_Return_Approval", enabled = true)
	public void PreparationRequestReg_ReviewerApproval310(HashMap<String, String> testData) throws AWTException {

		test = extent.createTest("Document_PreparationRequest_Registration_Reviewer_Approval")

				.assignAuthor(ConfigsReader.getPropValue("310_Reviewer1ID_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Document_PreparationRequest_Registration_Reviewer_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("310_Reviewer1ID_ST"), ConfigsReader.getPropValue("310_Reviewer1PWD_ST"));
		plantSelection.plant1();
		Preparation_Request1R1A_310version.PreparationRequestReviewerApproval_310_1R1A(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Preparation Request Registration Initiation Approval

	@Test(priority = 7, dataProvider = "Document_preparation_Request_Reg_Drop_Return_Approval", enabled = true)
	public void PreparationRequestReg_Approval310(HashMap<String, String> testData) throws AWTException {

		test = extent.createTest("Document_PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("idapprover"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_Registration_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("idapprover"), ConfigsReader.getPropValue("pwdapprover"));
		plantSelection.plant1();
		Preparation_Request1R1A_310version.PreparationRequestApproval_310_1R1A(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Preparation Request Registration AuditTrails

	@Test(priority = 8, dataProvider = "Document_preparation_Request_Reg_Drop_Return_Approval", enabled = true)
	public void PreparationRequestReg_AuditTrails310(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_PreparationRequest_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_PreparationRequest_AuditTrails");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();
		Preparation_Request1R1A_310version.PreparationRequest_AuditTrails_310_1R1A(testData);
		Docsloginpage.docsiqlogout();
	}

	// Preparation Registration................................

	String sheet2 = "Preparation_Reg_App_Audit";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "Preparation_Registration_Initiation_Approval")

	public Object[][] Preparation_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Registration
	// .................................................................//
	@Test(priority = 9, dataProvider = "Preparation_Registration_Initiation_Approval", enabled = true)
	public void ReturnflowPreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		Preparation_Registration_Approval_Audit_2R1A_310Version.DocumentPreparationRegistration_2R1A_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ........................... Preparation Registration Reviewer-1_Approval
	// .................................................................//
	@Test(priority = 10, dataProvider = "Preparation_Registration_Initiation_Approval", enabled = true)
	public void PreparationRegistraionReviewer1_Approval_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("310_Reviewer1ID_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("310_Reviewer1ID_ST"), ConfigsReader.getPropValue("310_Reviewer1PWD_ST"));

		plantSelection.plant1();

		Preparation_Registration_Approval_Audit_2R1A_310Version.DocumentPreparationReviwer1Approve_2R1A_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ........................... Preparation Registration Reviewer-2_Approval
	// .................................................................//
	@Test(priority = 11, dataProvider = "Preparation_Registration_Initiation_Approval", enabled = true)
	public void PreparationRegistraionReviewer2_Approval_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("310_Reviewer2ID_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("310_Reviewer2ID_ST"), ConfigsReader.getPropValue("310_Reviewer2PWD_ST"));

		plantSelection.plant1();

		Preparation_Registration_Approval_Audit_2R1A_310Version.DocumentPreparationReviwer2Approve_2R1A_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ........................... Preparation Registration Approval
	// .................................................................//
	@Test(priority = 12, dataProvider = "Preparation_Registration_Initiation_Approval", enabled = true)
	public void PreparationRegistraionApproval_310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("idapprover"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("idapprover"), ConfigsReader.getPropValue("pwdapprover"));

		plantSelection.plant1();

		Preparation_Registration_Approval_Audit_2R1A_310Version.DocumentPreparationApprove_2R1A_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Return Flow

	@Test(priority = 13, dataProvider = "Preparation_Registration_Initiation_Approval", enabled = true)
	public void DocumentReturnTrasaction_310(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_Return_Flow")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Return_Flow");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		Document_Return_Menu_310Version.DocumentReturnMenuFlow_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ........................... Preparation Registration Re-initiation
	// .................................................................//
	@Test(priority = 14, dataProvider = "Preparation_Registration_Initiation_Approval", enabled = true)
	public void ReturnflowPreparationRegistraion_ReInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Re-initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Re-initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		Preparation_Registration_Approval_Audit_2R1A_310Version
				.DocumentPreparationRegistration_Re_initiation_2R1A_310(testData);
		Docsloginpage.docsiqlogout();
	}

}