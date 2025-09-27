package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC extends ActionEngine {

	String ExcelPath = "./TestData310/RevisionFlow310PreparationRequestPreparationPublishAuditTrailsPrint.xlsx";
	String ExcelPathImportFlow = "./TestData310/ImportRegistrationAndApprovalPlane.xlsx";

	public Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as PDF Upload Verify upload and Editing of
	 * large Word Document with additional data.
	 * 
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
				"End To End Execution -" + ConfigsReader.getPropValue("Verifying310DocumentRevisionFlowToPrint"));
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

		test = extent.createTest("ImportApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "ImportApproval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		importRegAndApproval_Plane.importApprovalPlane(testData);
		Docsloginpage.docsiqlogout();
	}

	// ==============================================

	String sheet3 = "RevisionPrepRequestRegistration";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "RevisionFlowDocumentPreparationRequestRegistration")

	public Object[][] testRevisionFlowDocumentPreparationRequestRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "RevisionFlowDocumentPreparationRequestRegistration", enabled = true)
	public void revisionFlowDocumentAtPreparationRequestRegistration_WithAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		spark.config().setReportName(
				"End To End Execution -" + ConfigsReader.getPropValue("VerifyingDocumentRevisionFlowTillPrint310"));

		test = extent.createTest("revisionFlowDocumentAtPreparationRequestRegistration_WithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "revisionFlowDocumentAtPreparationRequestRegistration_WithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newFlowsPreparationReqRegistrationApprovalAT
				.revisionFlowdocumentPreparationRequestRegistrationWithAuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet4 = "RevisionPrepRequestRegApproval";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "RevisionFlowDocumentPreparationRequestRegistrationApproval")

	public Object[][] testdocumentPreparationRequestRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "RevisionFlowDocumentPreparationRequestRegistrationApproval", enabled = true)
	public void revisionFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails(
			HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("revisionFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "revisionFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		newFlowsPreparationReqRegistrationApprovalAT
				.documentPreparationRequestRegistrationAuditTrails_Approval(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet5 = "RevisionDocsPreprationRegAT";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "RevisionDocumentPreparationRegistration")

	public Object[][] testRevisionDocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "RevisionDocumentPreparationRegistration", enabled = true)
	public void revisionFlowDocumentAtPreparationRegistrationInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("revisionFlowDocumentAtPreparationRegistrationInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "revisionFlowDocumentAtPreparationRegistrationInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		docPrepRegApprvAT.revisionOf310DocumenPreparationRegistrationPlaneFlow(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet6 = "RevisionDocsPrepRegApprovalAT";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "RevisionDocumentPreparationRegistrationApproval")

	public Object[][] testRevisionDocumentPreparationRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "RevisionDocumentPreparationRegistrationApproval", enabled = true)
	public void documentAtPreparationRegistration_ApprovalAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("revisionDocumentAtPreparationRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "revisionDocumentAtPreparationRegistration_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		docPrepRegApprvAT.Doc_310PrepRegistration_ApprovalAuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

	String sheet7 = "RevisiondocPublishRegApprovalAT";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "RevisionOfDocumentPublishRegistrationApprovalAndAuditTrails")

	public Object[][] testDataDocumentPublishRegistrationAuditTrails() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "RevisionOfDocumentPublishRegistrationApprovalAndAuditTrails", enabled = true)
	public void revisionOfdocumentPublishRegistraionInitiationAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("revisionOfdocumentPublishRegistraionInitiationAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "revisionOfdocumentPublishRegistraionInitiationAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		docPublishRegistrationAT.modificationOfDocumentPublishRegistrationAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

	String sheet8 = "RevisiondocPublishRegApprovalAT";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "RevisionOfDocumentPublishApprovalAndAuditTrails")

	public Object[][] testDataRevisionOfDocumentPublishApprovalAuditTrails() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "RevisionOfDocumentPublishApprovalAndAuditTrails", enabled = true)
	public void revisionOfdocumentPublishRegistration_ApprovalAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("revisionOfdocumentPublishRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "revisionOfdocumentPublishRegistration_ApprovalAuditTrails");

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

		test = extent.createTest("document310PrintFlow").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("document310PrintFlow");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		upload100MBPrintFlow.printflow310FromPreprationRequestToPrint(testData);

		Docsloginpage.docsiqlogout();
	}

}
