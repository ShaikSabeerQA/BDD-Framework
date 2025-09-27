package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC
		extends ActionEngine {

	String ExcelPath = "./TestData310/NewFlow310DocumentPreparationRequestPreparationPublishWithAuditTrailsPrint.xlsx";
	String ExcelPathPrintFlow = "./TestData310/PrintFlow310V.xlsx";

	public Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as WORD Upload Verify upload and Editing of
	 * large Word Document with additional data.
	 */

	String sheet1 = "DocumentPreReqRegistration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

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

		spark.config().setReportName(
				"End To End Execution -" + ConfigsReader.getPropValue("Verifying310NewFlowPreparationRequestToPrint"));
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("newFlowDocumentAtPreparationRequestRegistration_WithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "newFlowDocumentAtPreparationRequestRegistration_WithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newFlowsPreparationReqRegistrationApprovalAT
				.newFlowdocumentPreparationRequestRegistrationWithAuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet2 = "PrepRequestApprovalAT";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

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
	public void newFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("newFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "newFlowDocumentAtPreparationRequestRegistration_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		newFlowsPreparationReqRegistrationApprovalAT
				.documentPreparationRequestRegistrationAuditTrails_Approval(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet3 = "DocsPreprationRegistrationAT";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "DocumentPreparationRegistration")

	public Object[][] testDocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "DocumentPreparationRegistration", enabled = true)
	public void documentAtPreparationRegistrationInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("documentAtPreparationRegistrationInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "documentAtPreparationRegistrationInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		docPrepRegApprvAT.document_310PreparationRegistrationAuditTrails(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();

	}

	String sheet4 = "DocsPreRegistrationApprovalAT";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "DocumentPreparationRegistrationApproval")

	public Object[][] testDocumentPreparationRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "DocumentPreparationRegistrationApproval", enabled = true)
	public void documentAtPreparationRegistration_ApprovalAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("documentAtPreparationRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "documentAtPreparationRegistration_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
		docPrepRegApprvAT.Doc_310PrepRegistration_ApprovalAuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

	String sheet5 = "docPublishRegAndApprovalAT";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "docPublishRegistrationApprovalAndAuditTrails")

	public Object[][] testDataDocumentPublishRegistrationAuditTrails() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "docPublishRegistrationApprovalAndAuditTrails", enabled = true)
	public void documentPublishRegistraionInitiationAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("documentPublishRegistraionInitiationAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "documentPublishRegistraionInitiationAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
		docPublishRegistrationAT.documentPublishRegistrationAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

	String sheet6 = "docPublishRegAndApprovalAT";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "documentPublishApprovalAndAuditTrails")

	public Object[][] testDataDocumentPublishApprovalAndAuditTrails() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "documentPublishApprovalAndAuditTrails", enabled = true)
	public void documentPublishRegistration_ApprovalAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("documentPublishRegistration_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "documentPublishRegistration_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		docPublishRegistrationAT.documentPublishApproval_AuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet7 = "PrintFlow";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPathPrintFlow, sheet7);

	@DataProvider(name = "DocumentPrintFlow")
	public Object[][] testDatadocument_PrintFlow() throws Exception {
		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "DocumentPrintFlow", enabled = true)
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