
package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Pages.PreparationRequestWithApprovalFlow.DocumentPreparationRequestRegistrationApprovalAuditTrails;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

/*
 * This tests is about Verifying of Document Preparation registration with the flow
 * Return, Re-Initiation with approval of that document and checking that transaction in Audit trails.
 * 
 * 
 */

public class Upload100MB_DocPreparationRegApprvalAuditTrails_TestCase extends ActionEngine {

	String ExcelPath = "./TestData320/Upload100MB_DocumentPreparationAndRe_initiation.xlsx";
	String ExcelPathNewFlow = "./TestData320/NewFlowPreparationRequestRegistrationApproval.xlsx";

	public Upload100MB_DocPreparationRegApprvalAuditTrails_TestCase() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	@BeforeMethod
	public void initillizeObjects() {

		newFlowsPreparationReqRegistrationApprovalAT = new DocumentPreparationRequestRegistrationApprovalAuditTrails();

	}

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

		spark.config().setReportName(
				"End To End Execution -" + ConfigsReader.getPropValue("upload100MB_docuemntPrep_ReInitiationFlow"));
		n = 0;
		screenshotCounter = 0;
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

//		newFlowsPreparationReqRegistrationApprovalAT.documentPreparationRequestRegistrationWithAuditTrails(testData);
		newFlowsPreparationReqRegistrationApprovalAT
				.documentPreparationRequestRegistrationAuditTrails_Approval(testData);
		Docsloginpage.docsiqlogout();

	}

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as pdf upload.
	 */

	String sheet3 = "DocsPrepRegistration";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "DocumentPrepRegistration")

	public Object[][] testdocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "DocumentPrepRegistration", enabled = true)
	public void documentPreparationRegistration_WithAuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("documentPreparationRegistration_WithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "documentPreparationRegistration_WithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		docPrepRegApprvAT.document320FlowPreparationRegistrationAuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

	/*
	 * Method for Document preparation registration Return with audit trails
	 * Validation.
	 *
	 * 
	 */
	String sheet4 = "DocsPreparationReturnAuditTrail";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "DocsPreprationReturnAuditTrails")
	public Object[][] testDataDocsPreRegReturnAuditTrails() throws Exception {
		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "DocsPreprationReturnAuditTrails", enabled = true)
	public void documentPreparationRegReturn_AuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("documentPreparationRegReturn_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "documentPreparationRegReturn_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1_320();
		docPrepRegApprvAT.Document320PrepRegistrationReturn_AuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	/*
	 * Method for Document preparation registration Re-initiation for with approval
	 * Audit trails Validation
	 * 
	 */

	String sheet5 = "DocsPrepRegReInitationAT";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "DocsPrepRegistrationRe_InitationAuditTrails")
	public Object[][] testDataDPdocumentPreparationRegistrationReInitationAuditTrails() throws Exception {
		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "DocsPrepRegistrationRe_InitationAuditTrails", enabled = true)
	public void documentPreprationRe_Iniation_AuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("documentPreprationRe_Iniation_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "documentPreprationRe_Iniation_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();
		docPrepRegApprvAT.DocPrepRegistrationRe_Iniation_AuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet6 = "DocsPrepRegistrationApprovalAT";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "DocsPrepRegistrationApprovalAuditTrails")
	public Object[][] testDataDocumentPreparationRegApprovalAuditTrails() throws Exception {
		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	/*
	 * Method for Document preparation registration initiation for with approval
	 * Audit trails Validation
	 * 
	 */
	@Test(priority = 6, dataProvider = "DocsPrepRegistrationApprovalAuditTrails", enabled = true)
	public void documentPreparation_ApprovalAuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("documentPreparation_ApprovalAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "documentPreparation_ApprovalAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1_320();
		docPrepRegApprvAT.DocPrepRegistration_ApprovalAuditTrails(testData);

		Docsloginpage.docsiqlogout();

		TimeUtil.shortWait();

	}

}
