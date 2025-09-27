package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC extends ActionEngine {

	String ExcelPath = "./TestData310/Correction310FlowPreparationRequestPreparationPublishAuditTrailsPrint.xlsx";
	String ExcelPathImportFlow = "./TestData310/ImportRegistrationAndApprovalPlane.xlsx";

	public Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as WORD Upload Verify upload and Editing of
	 * large Word Document with additional data.
	 */

	// Import Registration Initiation

	String sheet1 = "Import_Registration_App_Audit";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPathImportFlow, sheet1);

	@DataProvider(name = "Import_Registartion_initiation")

	public Object[][] getImportRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "Import_Registartion_initiation", enabled = true)
	public void importRegistration(HashMap<String, String> testData) throws IOException {

		spark.config().setReportName(
				"End To End Execution -" + ConfigsReader.getPropValue("Verifying310DocumentCorrectionFlowToPrint"));
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("importRegistration")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "importRegistration");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		importRegAndApproval_Plane.ImportRegistrationPlane(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Registration Initiation Approval

	String sheet2 = "Import_Registration_App_Audit";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPathImportFlow, sheet2);

	@DataProvider(name = "Import_Registartion_Approval")

	public Object[][] getImportRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
	public void ImportApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("ImportApproval").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "ImportApproval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		importRegAndApproval_Plane.importApprovalPlane(testData);
		Docsloginpage.docsiqlogout();
	}

	// ==============================================

	String sheet3 = "DCdocumentPreReqRegistration";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "CorrectionOfDocumentPreparationRequestRegistration")

	public Object[][] testCorrectionOfRevisionFlowDocumentPreparationRequestRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "CorrectionOfDocumentPreparationRequestRegistration", enabled = true)
	public void correctionFlowOfDocumentAtPreparationRequestRegistration_WithAuditTrails(
			HashMap<String, String> testData) throws Throwable {

		spark.config().setReportName(
				"End To End Execution -" + ConfigsReader.getPropValue("VerifyingDocumentCorrectionFlowTillPrint310"));

		test = extent.createTest("correctionFlowOfDocumentAtPreparationRequestRegistration_WithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "correctionFlowOfDocumentAtPreparationRequestRegistration_WithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		newFlowsPreparationReqRegistrationApprovalAT
				.correctionFlowdocumentPreparationRequestRegistrationWithAuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet4 = "DCprepRequestApprovalAT";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "CorrectionFlowDocumentPreparationRequestRegistrationApproval")

	public Object[][] testdocumentPreparationRequestRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "CorrectionFlowDocumentPreparationRequestRegistrationApproval", enabled = true)
	public void correctionFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails(
			HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("correctionFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "correctionFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		newFlowsPreparationReqRegistrationApprovalAT
				.documentPreparationRequestRegistrationAuditTrails_Approval(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet5 = "DCDocsPreparationRegistration";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "CorrectionOfDocumentPreparationRegistration")

	public Object[][] testCorrectionDocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "CorrectionOfDocumentPreparationRegistration", enabled = true)
	public void correctionFlowOfDocumentAtPreparationRegistrationInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("correctionFlowOfDocumentAtPreparationRegistrationInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "correctionFlowOfDocumentAtPreparationRegistrationInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		docPrepRegApprvAT.correctionOfDocument_310PreparationRegistrationAuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet6 = "DCdocsPreRegistrationApprovalAT";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "CorrectionOfDocumentPreparationRegistrationApproval")

	public Object[][] testCorrectionDocumentPreparationRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "CorrectionOfDocumentPreparationRegistrationApproval", enabled = true)
	public void correctionOfdocumentAtPreparationRegistration_ApprovalAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("correctionOfdocumentAtPreparationRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "correctionOfdocumentAtPreparationRegistration_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		docPrepRegApprvAT.Doc_310PrepRegistration_ApprovalAuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

	String sheet7 = "DCdocPublishRegAndApprovalAT";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "CorrectionOfdocPublishRegistrationApprovalAndAuditTrails")

	public Object[][] testDataCorrectionDocumentPublishRegistrationAuditTrails() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "CorrectionOfdocPublishRegistrationApprovalAndAuditTrails", enabled = true)
	public void correctionFlowOfdocumentPublishRegistraionInitiationAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("correctionFlowOfdocumentPublishRegistraionInitiationAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "correctionFlowOfdocumentPublishRegistraionInitiationAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		docPublishRegistrationAT.modificationOfDocumentPublishRegistrationAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

	String sheet8 = "DCdocPublishRegAndApprovalAT";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "CorrectionDocumentPublishApprovalAuditTrails")

	public Object[][] testDataCorrectionOfDocumentPublishApprovalAndAuditTrails() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "CorrectionDocumentPublishApprovalAuditTrails", enabled = true)
	public void correctiondocumentPublishRegistration_ApprovalAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("correctiondocumentPublishRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "correctiondocumentPublishRegistration_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		docPublishRegistrationAT.documentPublishApproval_AuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet9 = "PrintFlow";
	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "DocumentPrintFlow")
	public Object[][] testDatadocument_PrintFlow() throws Exception {
		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "DocumentPrintFlow", enabled = true)
	public void document310PrintFlow(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("documentPrintRequestRegistrationFlow")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("documentPrintRequestRegistrationFlow");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		upload100MBPrintFlow.printflow310FromPreprationRequestToPrint(testData);

		Docsloginpage.docsiqlogout();
	}
}
