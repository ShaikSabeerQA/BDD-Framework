package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Document_Transfer_Flow_310V_Scenario extends ActionEngine {
	String ExcelPath = "./TestData310/DocumentTransfer_Registration_Approval_AuditTrails_TestData.xlsx";

	public Document_Transfer_Flow_310V_Scenario() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));

	}

// Import Registration Initiation

	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, "Import_Registration_App_Audit");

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
	public void importRegistraion(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();
		Import_Registration_Flow_310V.ImportRegistration_Initiation_310V(testData);

		Docsloginpage.docsiqlogout();
	}

// Import Registration Initiation Approval

	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, "Import_Registration_App_Audit");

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
	public void Importapproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		Import_Registration_Flow_310V.import_Approval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

// Document Transfer Registration Initiation

	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, "DocTransfer_Reg_App_Audit");

	@DataProvider(name = "DocumentTransfer_Registration")

	public Object[][] getDocumentTransferRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "DocumentTransfer_Registration", enabled = true)
	public void DocumentTransfer_Registration310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Transfer_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();
		document_Transfer_Flow_310V.DocumentTransfer_Registration_310V(testData);

		Docsloginpage.docsiqlogout();
	}

// Document Transfer Registration Approval

	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, "DocTransfer_Reg_App_Audit");

	@DataProvider(name = "DocumentTransfer_RegistrationApproval")

	public Object[][] getDocumentTransferRegistrationApp() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "DocumentTransfer_RegistrationApproval", enabled = true)
	public void DocumentTransfer_Registration_Approval310(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentTransfer_Registartion_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_Registartion_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));

		plantSelection.plant1();

		document_Transfer_Flow_310V.DocumentTransfer_Registration_Approval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

// Document Transfer AuditTrails

	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, "DocTransfer_Reg_App_Audit");

	@DataProvider(name = "DocumentTransfer_Audit")

	public Object[][] getDocumentTransferAudit() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "DocumentTransfer_Audit", enabled = true)
	public void DocumentTransfer_AuditTrails_310V(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentTransfer_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Transfer_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		document_Transfer_Flow_310V.Document_Transfer_AuditTarils_310V(testData);

		Docsloginpage.docsiqlogout();
	}

// Transfer Document Publish Registration Initiation

	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, "TransferDoc_PublishIni_App_Prin");

	@DataProvider(name = "Publish_Registration_Initiation")

	public Object[][] getDocumentpublishreg() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "Publish_Registration_Initiation", enabled = true)
	public void Publish_RegistrationInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Publish_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Publish_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant2();

		document_Transfer_Flow_310V.Publish_Registration_Initiation_310V(testData);

		Docsloginpage.docsiqlogout();
	}

// Transfer Document Publish Registration Approval

	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, "TransferDoc_PublishIni_App_Prin");

	@DataProvider(name = "Publish_Registration_Approval")

	public Object[][] getDocumentpublishregApp() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "Publish_Registration_Approval", enabled = true)
	public void TramsferDocument_Publish_RegistrationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Publish_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Publish_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));

		plantSelection.plant2();

		document_Transfer_Flow_310V.Publish_Registration_Approval_310(testData);

		Docsloginpage.docsiqlogout();
	}

// Transfer TransferDocument Print Request
// Registration......................................................................

	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, "TransferDoc_PRReq_App_Print");

	@DataProvider(name = "Printrequest_Registration_initiation")

	public Object[][] getDocumentPrintrequestreg() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "Printrequest_Registration_initiation", enabled = true)
	public void TramsferDocument_PrintRequest_Registration(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("PrintRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "PrintRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant2();

		print_Request_Flow_310V.printRequestInitiation2_310(testData);
		Docsloginpage.docsiqlogout();
	}

// ...............Print Request
// Registration_Approval......................................................................

	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, "TransferDoc_PRReq_App_Print");

	@DataProvider(name = "Printrequest_Registration_Approval")

	public Object[][] getDocumentPrintrequestregapp() throws Exception {

		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "Printrequest_Registration_Approval", enabled = true)
	public void TransferDocument_Print_Request_Approval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("PrintRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "PrintRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));

		plantSelection.plant2();

		print_Request_Flow_310V.PrintRequestApproval_310V(testData);
		Docsloginpage.docsiqlogout();
	}

// .............print.....................

	ExcelUtilUpdated excel10 = new ExcelUtilUpdated(ExcelPath, "TransferDoc_PRReq_App_Print");

	@DataProvider(name = "Document_Print")

	public Object[][] getDocumentPrint() throws Exception {

		Object[][] obj = new Object[excel10.getRowCount()][1];
		for (int i = 1; i <= excel10.getRowCount(); i++) {
			HashMap<String, String> testData = excel10.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 10, dataProvider = "Document_Print", enabled = true)
	public void TransferDocument_Print(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document Print")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document Print");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant2();

		print_Request_Flow_310V.Transferdoc_print_310(testData);
		Docsloginpage.docsiqlogout();
	}
}
