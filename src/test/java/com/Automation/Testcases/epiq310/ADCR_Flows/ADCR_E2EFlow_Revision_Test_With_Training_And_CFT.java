package com.Automation.Testcases.epiq310.ADCR_Flows;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class ADCR_E2EFlow_Revision_Test_With_Training_And_CFT extends ActionEngine {
	String ExcelPath = "./TestData310/ADCR_E2E_Flow.xlsx";

	public ADCR_E2EFlow_Revision_Test_With_Training_And_CFT() {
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

	/** Document Preparation Request Registration Initiation */

	@Test(priority = 1, dataProvider = "document_preparation_Request", enabled = true)
	public void document_PreparationRequestRegi(HashMap<String, String> testData) throws Exception {

		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("ADCR_ScenarioName"));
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

	/** Document Preparation Request Registration Initiation Approval */

	@Test(priority = 2, dataProvider = "document_preparation_Request_Approval", enabled = true)
	public void documentpreparationRequestAppro(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Request_Registration_Aproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Preparation_Request_Registration_Aproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		Document_PreparationRequestFlow_0R1A_310version
				.Document_PreparationRequest_Registration_Approve_AuditTrails_310(testData);

		Docsloginpage.docsiqlogout();
	}

	/** Document_Preparation_Registration */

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

	/** Document Preparation Registration Initiation Approval */

	@Test(priority = 3, dataProvider = "document_Preparation_Registration", enabled = true)
	public void document_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		Document_PreparationFlow_2R1A_310Version.Document_Preparation_Registration_Initaition_310(testData,
				Constants.TRAINING_TASK_NO);
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();

	}

	/** Document Preparation Registration Approval */
	
	// ============Preparation Registration Reviewer-1_Approval==================//
	
	@Test(priority = 4, dataProvider = "document_Preparation_Registration", enabled = true)
	public void Preparation_Registration_Reviwer1_Approve2_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("DocumentPreparation_Registration_Reviewer1_Approval")
				.assignAuthor(ConfigsReader.getPropValue("Reviewer1ID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Reviewer1_Approval");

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

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_PreparationFlow_2R1A_310Version
				.Document_Preparation_Registration_Approver_Approve_AuditTrails_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Publish Registration Initiation
	String sheet4 = "doc_PublishInitiation";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "document_Publish_Registration")

	public Object[][] getdocument_Publish_Registration() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "document_Publish_Registration", enabled = true)
	public void doc_PublishInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Initiation").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Publish_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}

	// Document Publish Registration Initiation Approval
	@Test(priority = 8, dataProvider = "document_preparation_Request_Approval", enabled = true)
	public void document_PublishRegistraionInitiationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Approval").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Publish_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Approve(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}
	// Document Publish Audit Trails

	@Test(priority = 9, dataProvider = "document_preparation_Request_Approval", enabled = false)
	public void document_PublishRegistraion_AuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Approval").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Publish_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		publishFlow.Document_Publish_AuditTrails(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}

	// Associate Document Change Request Registration Initiation
	String sheet5 = "ADCR_Registration";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "AssociateDocumentChangeRequestRegistration")

	public Object[][] testAssociateDocumentChangeRequestRegistration() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 10, dataProvider = "AssociateDocumentChangeRequestRegistration", enabled = true)
	public void associateDocumentchangeRequestRegistrationInitiation(HashMap<String, String> testData) {
		test = extent.createTest("associateDocumentchangeRequestRegistrationInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "associateDocumentchangeRequestRegistrationInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		ADCR_Registration.associateDocChangeRequest(testData, Constants.REVISION_FLOW);

		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Registration Approval

	String sheet6 = "ADCR_Approval";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "AssociateDocumentChangeRequestRegistrationDrop")

	public Object[][] testAssociateDocumentChangeRequestRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 11, dataProvider = "AssociateDocumentChangeRequestRegistrationDrop", enabled = true)
	public void associatedocument_Approve(HashMap<String, String> testData) {

		test = extent.createTest("associatedocumentRegistraionApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associatedocumentRegistraionDrop");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		ADCR_Registration_Approval.associateDocumentChangeRequestApproval(testData);
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 12, enabled = true)
	public void associateDocumentRegistraionAuditTrails() {

		test = extent.createTest("associateDocumentRegistraionAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentRegistraionAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();
		ADCR_Registration_Approval.adcrAuditTrails();
		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Preparation request
	String sheet7 = "ADCR_AssociatePrepReq";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePrepReqInitiation")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePRInitiation() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Associate Document Change Request Annexure Preparation initiation
	@Test(priority = 13, dataProvider = "AssociateDocumentChangeRequestAnnexurePrepReqInitiation", enabled = true)
	public void associateDocumentPreparationRequestAndPrepRegInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("associateDocumentPreparationRequestInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationRequestInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		//PreparationRequest_ADCR.associateDocumentchangeRequestPreparationRequest(testData, Constants.TRAINING_TASK_YES);
		PreparationRequest_ADCR.associateDocumentchangeRequestPreparationRequest(testData, Constants.TRAINING_TASK_NO);
		//Constants.TRAINING_TASK_NO
		Docsloginpage.docsiqlogout();

	}
	
	// Associate Document Change Request Annexure Preparation review1

	@Test(priority = 14, enabled = true)

	public void associateDocumentPreparation_Approve_reviewer1() throws Throwable {

		test = extent.createTest("associateDocumentPreparationApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationApproval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));

		plantSelection.plant1();
		preparationRequestApproval_ADCR.aDCRpreparationApproval();

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Preparation Approval_Reviewer-2
	@Test(priority = 15, enabled = true)

	public void associateDocumentPreparation_Approve_reviewer2() throws Throwable {

		test = extent.createTest("associateDocumentPreparationApproval")

				.assignAuthor(ConfigsReader.getPropValue("Reviewer2ID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationApproval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));

		plantSelection.plant1();
		preparationRequestApproval_ADCR.aDCRpreparationApproval();

		Docsloginpage.docsiqlogout();

	}

	// CFT Task
	String sheet8 = "CFT Task";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "CFTTask")
	public Object[][] getCFTTask() throws Exception {
		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Work Allocation

	@Test(priority = 16, dataProvider = "CFTTask", enabled = true)
	public void workAllocation_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("CFT Task Inititaion").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document Preparation Registration Approver Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		CFTTaskInitiation310V.workAllocation_CFTTask(testData);
		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Preparation Return_Approver
	@Test(priority = 17, enabled = true)

	public void associateDocumentPreparation_Return_approver() throws Throwable {

		test = extent.createTest("associateDocumentPreparationApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		preparationRequestApproval_ADCR.aDCRpreparationApproval();

		Docsloginpage.docsiqlogout();

	}

	// CFT Task Initiation
	@Test(priority = 18, dataProvider = "CFTTask", enabled = true)
	public void CFTTaskInitiation_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("CFT Task Inititaion").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document Preparation Registration Approver Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		CFTTaskInitiation310V.taskInitiation_CFT(testData, Constants.AdcrFlow_Yes);
		Docsloginpage.docsiqlogout();
	}

	// CFT Task Approval
	@Test(priority = 19, dataProvider = "CFTTask", enabled = true)
	public void CFTTaskApproval_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("CFT Task Approval and Audit Trails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "CFT Task Approval and AuditTrails");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		CFTTaskInitiation310V.taskApproval_CFT(testData, Constants.AdcrFlow_Yes);
		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Preparation Re-Initiation
	@Test(priority = 20, enabled = true)

	public void associateDocumentPreparation_Reinitiation() throws Throwable {

		test = extent.createTest("associateDocumentPreparationRe-initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationRe-initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		PreparationRequest_ADCR.associateDocumentPreparationReinitiation(Constants.TRAINING_TASK_NO);
//		PreparationRequest_ADCR.associateDocumentPreparationReinitiation(Constants.TRAINING_TASK_YES);
		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Preparation Approval_Reviewer-1
	@Test(priority = 21, enabled = true)

	public void associateDocumentPreparationRe_initiation_Approve_reviewer1() throws Throwable {

		test = extent.createTest("associateDocumentPreparationApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer1ID"), ConfigsReader.getPropValue("Reviewer1PWD"));

		plantSelection.plant1();
		preparationRequestApproval_ADCR.aDCRpreparationApproval();

		Docsloginpage.docsiqlogout();

	}
	// Associate Document Change Request Annexure Preparation Approval_Reviewer-2

	@Test(priority = 22, enabled = true)

	public void associateDocumentPreparationRe_initiation_Approve_reviewer2() throws Throwable {

		test = extent.createTest("associateDocumentPreparationApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("Reviewer2ID"), ConfigsReader.getPropValue("Reviewer2PWD"));

		plantSelection.plant1();
		preparationRequestApproval_ADCR.aDCRpreparationApproval();

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Preparation Approval_Approver
	@Test(priority = 23, enabled = true)

	public void associateDocumentPreparationRe_initiation_Approve_approver() throws Throwable {

		test = extent.createTest("associateDocumentPreparationApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		preparationRequestApproval_ADCR.aDCRpreparationApproval();

		Docsloginpage.docsiqlogout();
	}
	// Associate Document Change Request Annexure Preparation Audit Trails

	@Test(priority = 24, enabled = true)

	public void associateDocumentPreparation_AuditTrails() throws Throwable {

		test = extent.createTest("associateDocumentPreparation_AudiTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparation_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		PreparationRequest_ADCR.preparation_AuditTrails_ADCR();

		Docsloginpage.docsiqlogout();
	}

	String sheet9 = "TrainingTask";
	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "TrainingTask")
	public Object[][] getTrainingTask() throws Exception {
		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Training Task Initiation
	@Test(priority = 25, dataProvider = "TrainingTask", enabled = false)
	public void trainingTaskInitiation_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Training Task Inititaion").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document Preparation Registration Approver Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		trainingTaskInitiation310V.trainingTaskInititaion(testData, Constants.AdcrFlow_Yes);
		Docsloginpage.docsiqlogout();
	}

	// Training Task Approval
	@Test(priority = 26, dataProvider = "TrainingTask", enabled = false)
	public void trainingTaskApproval_310(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Training Task Approval and Audit Trails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Training Task Approval and AuditTrails");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();

		trainingTaskInitiation310V.trainingTask_Approval(testData, Constants.AdcrFlow_Yes);;
		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Publish Initiation

	String sheet11 = "ADCR_PublishInitiation";
	ExcelUtilUpdated excel11 = new ExcelUtilUpdated(ExcelPath, sheet11);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePublishinitiation")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePublishinitiation() throws Exception {

		Object[][] obj = new Object[excel11.getRowCount()][1];
		for (int i = 1; i <= excel11.getRowCount(); i++) {
			HashMap<String, String> testData = excel11.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 27, dataProvider = "AssociateDocumentChangeRequestAnnexurePublishinitiation", enabled = true)
	public void associateDocumentPublishInitiation(HashMap<String, String> tesData) throws Throwable {
		test = extent.createTest("associateDocumentPublishInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		publishInitiation_ADCR.ADCR_PublishInitiation(tesData, Constants.REVISION_FLOW);

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Publish Return

	String sheet12 = "ADCR_PublishApproval";
	ExcelUtilUpdated excel12 = new ExcelUtilUpdated(ExcelPath, sheet12);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePublishApproval")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePublishApproval() throws Exception {

		Object[][] obj = new Object[excel12.getRowCount()][1];
		for (int i = 1; i <= excel12.getRowCount(); i++) {
			HashMap<String, String> testData = excel12.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 28, dataProvider = "AssociateDocumentChangeRequestAnnexurePublishApproval", enabled = true)
	public void associateDocumentPublish_Return_approver(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("associateDocumentPublishApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		publishInitiation_ADCR.ADCR_AssociateDoc_PublishApproval(testData);

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Publish Re_Initiation
	@Test(priority = 29, enabled = true)
	public void associateDocumentPublishRe_Initiation() throws Throwable {
		test = extent.createTest("associateDocumentPublishRe_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishRe_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();

		publishInitiation_ADCR.ADCR_Publish_ReInitiation(Constants.REVISION_FLOW);

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Publish Approval
	@Test(priority = 30, dataProvider = "AssociateDocumentChangeRequestAnnexurePublishApproval", enabled = true)
	public void associateDocumentPublish_Approve_approver(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("associateDocumentPublishApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		publishInitiation_ADCR.ADCR_AssociateDoc_PublishApproval(testData);

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Publish Audit Trails
	@Test(priority = 31, enabled = true)
	public void associateDocumentPublish_AuditTrails() throws Throwable {

		test = extent.createTest("associateDocumentPublishAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		publishInitiation_ADCR.Document_Publish_AuditTrails();

		Docsloginpage.docsiqlogout();

	}

	// ============Print Request Registration initiation===============//
	String sheet13 = "Print_Request_Flow";
	ExcelUtilUpdated excel13 = new ExcelUtilUpdated(ExcelPath, sheet13);

	@DataProvider(name = "Print_Request_Registration")
	public Object[][] Print_Registration_Initiation() throws Exception {
		Object[][] obj = new Object[excel13.getRowCount()][1];
		for (int i = 1; i <= excel13.getRowCount(); i++) {
			HashMap<String, String> testData = excel13.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 32, dataProvider = "Print_Request_Registration", enabled = true)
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

	// ============Print Request Registration initiation Return===============//
	@Test(priority = 33, dataProvider = "Print_Request_Registration", enabled = true)
	public void print_Request_Registration_Return(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_Return")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_Print_Request_0R1A_310Version.print_Request_Approval_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ============Print Request Registration Re-initiation===============//
	@Test(priority = 34, dataProvider = "Print_Request_Registration", enabled = true)
	public void print_Request_Registration_Reinitiation(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_ReInitiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		Document_Print_Request_0R1A_310Version.PrintRequest_Registration_ReInitiation_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ============Print Request Registration Re-initiation
	// Approval===============//
	@Test(priority = 35, dataProvider = "Print_Request_Registration", enabled = true)
	public void print_Request_Registration_Approve(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_Print_Request_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "Document_Print_Request_Registration_Initiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		Document_Print_Request_0R1A_310Version.print_Request_Approval_310(testData);
		Docsloginpage.docsiqlogout();
	}

	// ============Print flow===============//
	@Test(priority = 36, dataProvider = "Print_Request_Registration", enabled = false)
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
	// ================Re-Print Flow=====================//

	String sheet14 = "reprintRequestAuditTrails";
	ExcelUtilUpdated excel14 = new ExcelUtilUpdated(ExcelPath, sheet14);

	@DataProvider(name = "ReprinReqestAuditTrails")

	public Object[][] getReprintRequestRegAuditTrails() throws Exception {

		Object[][] obj = new Object[excel14.getRowCount()][1];
		for (int i = 1; i <= excel14.getRowCount(); i++) {
			HashMap<String, String> testData = excel14.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// =========================Re-Print Request Registration
	// Initiation===============//

	@Test(priority = 37, dataProvider = "ReprinReqestAuditTrails", enabled = false)
	public void documentReprintRequestWithAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Initiation").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Reprint_Request_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID").trim(), ConfigsReader.getPropValue("InitiatorPWD").trim());
		plantSelection.plant1();
		reprintRequest.document_Reprint_Req_Registration(testData);
		Docsloginpage.docsiqlogout();

	}

	// =========================Re-Print Request Registration
	// Return===============//

	@Test(priority = 38, dataProvider = "ReprinReqestAuditTrails", enabled = false)
	public void Reprint_Request_Return(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Return").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Reprint_Approval_With_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
		reprintRequest.documentReprintReq_ReturnAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

	// ========Re-Print Request Registration Re-Initiation===============//
	@Test(priority = 39, dataProvider = "ReprinReqestAuditTrails", enabled = false)
	public void documentReprintRequest_ReInit(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Re Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory("Reprint_Request_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID").trim(), ConfigsReader.getPropValue("InitiatorPWD").trim());
		plantSelection.plant1();
		reprintRequest.RePrintRequest_Registration_Re_Initiation_Main_310(testData);
		Docsloginpage.docsiqlogout();

	}

	// =======Re-Print Request Registration Approval and Audit
	// Trails===============//
	@Test(priority = 40, dataProvider = "ReprinReqestAuditTrails", enabled = false)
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

}
