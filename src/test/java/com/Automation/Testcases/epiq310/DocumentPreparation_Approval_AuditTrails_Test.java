package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class DocumentPreparation_Approval_AuditTrails_Test extends ActionEngine {

	String ExcelPath1 = "./TestData310/DocumentPreparation_Approval_AuditTrails.xlsx";

	String ExcelPath2 = "./TestData310/Document_New_EndToEnd_Flow.xlsx";

	public DocumentPreparation_Approval_AuditTrails_Test() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	String sheet1 = "preparationRequest";

	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath2, sheet1);

	@DataProvider(name = "document_preparation_Request")
	public Object[][] getdocument_preparation_Request() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Correction Preparation Request Registration Initiation

	@Test(priority = 1, dataProvider = "document_preparation_Request", enabled = true)
	public void documentcorrection_PreparationRequestRegistraionInitiation(HashMap<String, String> testData)
			throws Exception {

		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Document_Preparation_Request_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		documentNewFlow.document_preparation_Request(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet2 = "preparationRequestApproval";

	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath2, sheet2);

	@DataProvider(name = "document_preparation_Request_Approval")
	public Object[][] getdocument_preparation_Request_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "document_preparation_Request_Approval", enabled = true)
	public void document_preparation_Request_Approval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Request_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Preparation_Request_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		docPreparationReqApproval.documentPreparationRequestApproval(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----document_Preparation_Registration----- //
	String sheet3 = "preparationRegistration";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath1, sheet3);

	@DataProvider(name = "document_Preparation_Registration")

	public Object[][] getdocument_Preparation_Registration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "document_Preparation_Registration", enabled = true)
	public void documentcorrection_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		documentPreparationNewFlow.documentPreparation_NewFlow(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet4 = "preparationApprovaldocUniqCode";

	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath1, sheet4);

	@DataProvider(name = "document_Preparation_Registration_Aprroval")

	public Object[][] getdocument_Preparation_Registration_Aprroval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Preparation Registration Approval

	@Test(priority = 4, dataProvider = "document_Preparation_Registration_Aprroval", enabled = true)
	public void document_PreparationRegistraionInitiationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Approval").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Preparation_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		documentPreparationNewFlow.Dc_preparationApproval(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Preparation Registration Approval audit trails
	String sheet5 = "preparationAuditTrails";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath1, sheet5);

	@DataProvider(name = "document_Preparation_AuditTrails2")
	public Object[][] getdocument_Preparation_AuditTrails2() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "document_Preparation_AuditTrails2", enabled = true)
	public void documentcorrection_PreparationAuditTrails2(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_AuditTrails_With_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Preparation_AuditTrails_With_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		documentPreparationNewFlow.preparationInitiationAuditTrails2(testData);

		Docsloginpage.docsiqlogout();
	}

}
