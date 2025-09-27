package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Pages.PreparationRequestWithApprovalFlow.DocumentPreparationRequestRegistrationApprovalAuditTrails;
import com.Automation.Pages.PublishRegistartionFlow.Doc310_PublishRegistrationAndApprovalAudiTrails;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

/*This tests is about Verifying of Document Preparation registration initiation for New document
version with external document as WORD Upload and Source document as PDF and 
checking that transaction in Audit trails and
Verify upload and Editing of large Word Document with additional data.
 */

public class VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC extends ActionEngine {

	String ExcelPath = "./TestData320/Upload100MB_DocumentPreparationAndRe_initiation.xlsx";
	String ExcelPathNewFlow = "./TestData320/NewFlowPreparationRequestRegistrationApproval.xlsx";

	public VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
//		epiq310ApplicationURL
	}

	DocumentPreparationRequestRegistrationApprovalAuditTrails newFlowsPreparationReqRegistrationApprovalAT;
	Doc310_PublishRegistrationAndApprovalAudiTrails docPublishRegistrationAT;

	@BeforeMethod
	public void initillizeObjects() {

		newFlowsPreparationReqRegistrationApprovalAT = new DocumentPreparationRequestRegistrationApprovalAuditTrails();
		docPublishRegistrationAT = new Doc310_PublishRegistrationAndApprovalAudiTrails();
//		loginPage = new LoginPage();
//		homePage = new HomePage();
//		logout = new Logout();
	}

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as WORD Upload Verify upload and Editing of
	 * large Word Document with additional data.
	 */

	String sheet1 = "NewFlowPrepRequestRegistration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPathNewFlow, sheet1);

	@DataProvider(name = "NewFlowDocumentPreparationRequestRegistration")

	public Object[][] testdocumentPreparationRequestRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "NewFlowDocumentPreparationRequestRegistration", enabled = true)
	public void newFlowDocumentAtPreparationRequestRegistration_WithAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("newFlowDocumentAtPreparationRequestRegistration_WithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "newFlowDocumentAtPreparationRequestRegistration_WithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();
//		plant1

		newFlowsPreparationReqRegistrationApprovalAT
				.newFlowdocumentPreparationRequestRegistrationWithAuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet2 = "PrepRequestRegApprovalAT";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPathNewFlow, sheet2);

	@DataProvider(name = "NewFlowDocumentPreparationRequestRegistrationApproval")

	public Object[][] testdocumentPreparationRequestRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "NewFlowDocumentPreparationRequestRegistrationApproval", enabled = true)
	public void newFlowDocumentAtPreparationRequestRegistrationApproval_WithAuditTrails(
			HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("newFlowDocumentAtPreparationRequestRegistrationApproval_WithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "newFlowDocumentAtPreparationRequestRegistrationApproval_WithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1_320();

		newFlowsPreparationReqRegistrationApprovalAT
				.documentPreparationRequestRegistrationAuditTrails_Approval(testData);
		Docsloginpage.docsiqlogout();

	}

	// ------------------------------------------------------------------------
	String sheet3 = "EditingWordDocPreparationRegAT";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "EditingOfWordFileAtDocumentPreparation")

	public Object[][] testdocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "EditingOfWordFileAtDocumentPreparation", enabled = true)
	public void editingWordDocumentAtPreparationRegistration_WithAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("editingWordDocumentAtPreparationRegistration_WithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "editingWordDocumentAtPreparationRegistration_WithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		docPrepRegApprvAT.document320FlowPreparationRegistrationAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

	// ------------------------------------------------------------------------
	String sheet4 = "DocsPreparationReturnAuditTrail";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "documentPreparationRegistrationReturn")

	public Object[][] testdocumentPreparationRegistrationReturn() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "documentPreparationRegistrationReturn", enabled = true)
	public void document320AtPreparationRegistration_WithReturn(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("document320AtPreparationRegistration_WithReturn")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "document320AtPreparationRegistration_WithReturn");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1_320();

		docPrepRegApprvAT.Document320PrepRegistrationReturn_AuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

	// ------------------------------------------------------------------------
	String sheet5 = "EditingWordDocPrepRe_InitRegAT";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "documentPreparationRe_InitiationRegforWordFileEdition")

	public Object[][] testdocumentPreparationRegistration320Re_initiation() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "documentPreparationRe_InitiationRegforWordFileEdition", enabled = true)
	public void document320AtPreparationRegistrationEditingofAdditionalDataATRe_Initiation(
			HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("document320AtPreparationRegistrationEditingofAdditionalDataATRe_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "document320AtPreparationRegistrationEditingofAdditionalDataATRe_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		docPrepRegApprvAT.DoccumentEditingAt320PrepRegistrationRe_Iniation_AuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

	// ------------------------------------------------------------------------
	String sheet6 = "DocPrepRegApprovalDataEditionAT";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "documentPreparationRegistrationAprovalforWordFileEdition")

	public Object[][] testdocumentPreparationRegistrationAproval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "documentPreparationRegistrationAprovalforWordFileEdition", enabled = true)
	public void document320AtPreparationRegistrationEditingofAdditionalData_WithApproval(
			HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("document320AtPreparationRegistrationEditingofAdditionalData_WithApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "document320AtPreparationRegistrationEditingofAdditionalData_WithApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1_320();

		docPrepRegApprvAT.Document320PrepRegistrationWithEditingOfAdditionalData_ApprovalAuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

	// ------------------------------------------------------------------------
	String sheet7 = "docPublishRegWordEdit_Approval";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "documentPublishWordFileEditionRegistration")

	public Object[][] testdocumentPublishWordFileEditionRegistrationAproval() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "documentPublishWordFileEditionRegistration", enabled = true)
	public void document320AtPublishRegistrationEditingOfAdditionalData_WithApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("document320AtPublishRegistrationEditingOfAdditionalData_WithApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "document320AtPublishRegistrationEditingOfAdditionalData_WithApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		docPublishRegistrationAT.document320PublishRegistrationWordFileEditionAuditTrails(testData);

	}

	// ------------------------------------------------------------------------
	String sheet8 = "docPublishRegWordEdit_Approval";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "documentPublishWordFileEditionApproval")

	public Object[][] testdocumentPublishWordFileEditionApproval() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "documentPublishWordFileEditionApproval", enabled = true)
	public void document320AtPublishEditingOfAdditionalData_WithApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("document320AtPublishEditingOfAdditionalData_WithApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "document320AtPublishEditingOfAdditionalData_WithApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1_320();

		docPublishRegistrationAT.document320PublishApproval_WordFileEditionAuditTrails(testData);

	}
}