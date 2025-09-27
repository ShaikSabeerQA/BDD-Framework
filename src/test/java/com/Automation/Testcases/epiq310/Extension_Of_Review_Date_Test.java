
package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.ExcelUtilUpdated;
//this test class is for extension of review date with one main and 2 associate documents (Initiation , approval and audit trails)
import com.Automation.Utils.TimeUtil;

/*
 * This test class is for Document Extension of Review Date Flow  
 */

public class Extension_Of_Review_Date_Test extends ActionEngine {

	String ExcelPath = "./TestData310/ExtensionOfReviewDate.xlsx";

	public Extension_Of_Review_Date_Test() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	String sheet1 = "document_PreparationRequestRegi";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "document_preparation_Request")

	public Object[][] getdocument_preparation_Request() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Preparation Request Registration Initiation

	@Test(priority = 1, dataProvider = "document_preparation_Request", enabled = true)
	public void document_PreparationRequestRegi(HashMap<String, String> testData) throws Exception {

		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("ExtensionOFReviewDate"));
		n = 0;
		screenshotCounter = 0;
		test = extent.createTest("Document_Preparation_Request_Registration_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Registration_Initiation.");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Initaition_310(testData, Constants.INITIAL_FLOW);
		Docsloginpage.docsiqlogout();
	}

	String sheet2 = "documentpreparationRequestAppro";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "document_preparation_Request_Approval")

	public Object[][] getdocument_preparation_Request_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Preparation Request Registration Initiation approval
	@Test(priority = 2, dataProvider = "document_preparation_Request_Approval", enabled = true)
	public void documentpreparationRequestAppro(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Request_Registration_Aproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Preparation_Request_Registration_Aproval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);

		Docsloginpage.docsiqlogout();
	}

//document_Preparation_Registration
	String sheet3 = "documentPrepRegiInitiation";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "document_Preparation_Registration")

	public Object[][] getdocument_Preparation_Registration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Preparation Registration Initiation
	@Test(priority = 3, dataProvider = "document_Preparation_Registration", enabled = true)
	public void document_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Initiation");
		TimeUtil.longwait();

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,Constants.TRAINING_TASK_NO );
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();

	}

	// Document Preparation Registration Approval

	// ============Preparation Registration Reviewer-1_Approval==================//

	@Test(priority = 4, dataProvider = "document_Preparation_Registration", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve2_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer1_Approve_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// =======Preparation Registration Reviewer-2_Approval=================//

	@Test(priority = 5, dataProvider = "document_Preparation_Registration", enabled = true)
	public void Preparation_Registration_Reviwer2_Approve2_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Reviewer2_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer2_Approval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Reviwer2_Approve_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ==========Preparation Registration Approver_Approve===============//

	@Test(priority = 6, dataProvider = "document_Preparation_Registration", enabled = true)
	public void Preparation_Registration_Approver_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Approver_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Approver_Approval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
	}

	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, "doc_PublishInitiation");

	@DataProvider(name = "document_Publish_Registration")

	public Object[][] getdocument_Publish_Registration() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Document publish Initiation

	@Test(priority = 7, dataProvider = "document_Publish_Registration", enabled = true)
	public void doc_PublishInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Initiation").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Publish_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	TimeUtil.mediumWait();

	}

	// Document publish Initiation approval
	@Test(priority = 8, dataProvider = "document_Publish_Registration", enabled = true)
	public void document_PublishRegistraionInitiationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Approval").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Publish_Approval");
		TimeUtil.longwait();
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Approve(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}

	ExcelUtilUpdated excel = new ExcelUtilUpdated(ExcelPath, "ExtensionInitiation");

	@DataProvider(name = "ExtensionOfReviewDate")

	public Object[][] testDataReviewApprovalRegistrationFlow() throws Exception {

		Object[][] obj = new Object[excel.getRowCount()][1];
		for (int i = 1; i <= excel.getRowCount(); i++) {
			HashMap<String, String> testData = excel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}

		return obj;

	}
	// This method is for Extension of review date(Initiation)

	@Test(priority = 9, dataProvider = "ExtensionOfReviewDate", enabled = true)
	public void ExtensionOfReviewDate(HashMap<String, String> testData) {

		test = extent.createTest("Extension_Of_Review_Date").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Extension_Of_Review_Date");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		extensionOfReviewDate.extensionOfReviewDateInitiation(testData);
		Docsloginpage.docsiqlogout();

	}
	// This method is for Extension of review date(return)

	@Test(priority = 10, dataProvider = "ExtensionOfReviewDate", enabled = true)
	public void ExtensionOfReviewDate_Return(HashMap<String, String> testData) {

		test = extent.createTest("Extension_Of_Review_Date_Return")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Extension_Of_Review_Date_Return");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		extensionOfReviewDate.extensionOfReviewDate_Return_Approval(testData);
		Docsloginpage.docsiqlogout();

	}
	// This method is for Extension of review date(Re-Initiation)

	@Test(priority = 11, dataProvider = "ExtensionOfReviewDate", enabled = true)
	public void ExtensionOfReviewDate_Reinitiation(HashMap<String, String> testData) {

		test = extent.createTest("Extension_Of_Review_Date_Reinitiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Extension_Of_Review_Date_Reinitiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();
		extensionOfReviewDate.extensionOfReviewDate_Reinitiation(testData);
		Docsloginpage.docsiqlogout();

	}
	// This method is for Extension of review date(approval)

	@Test(priority = 12, dataProvider = "ExtensionOfReviewDate", enabled = true)
	public void ExtensionOfReviewDate_Approve(HashMap<String, String> testData) {

		test = extent.createTest("Extension_Of_Review_Date_Approval")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Extension_Of_Review_Date_Approval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		extensionOfReviewDate.extensionOfReviewDate_Return_Approval(testData);
		Docsloginpage.docsiqlogout();

	}

}
