package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Uploading_Word_Or_Pdf_Document_At_GenericTemplate_Test extends ActionEngine {
	String ExcelPath = "./TestData310/GenericTemplate.xlsx";

	public Uploading_Word_Or_Pdf_Document_At_GenericTemplate_Test() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}



	String sheet1 = "registration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "generic_Template")

	public Object[][] getgeneric_Template() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}


	// This method is for Extension of review date(Initiation ,approval. and audit
	// trails)
	@Test(priority = 1, dataProvider = "generic_Template", enabled = true)
	public void genericTemplateRegistration(HashMap<String, String> testData) throws Throwable {
		n = 0;

		screenshotCounter = 0;
		test = extent.createTest("generic_Template").assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))
				.assignCategory("generic_Template");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorId_YD").trim(),
				ConfigsReader.getPropValue("Initiatorpwd_YD").trim());
		plantSelection.plant1();
		generic_Template_Reg_Mod_StatCh.genericTemplateRegistration(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Preparation Request Registration Initiation

	String sheet2 = "preparationRequest";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "document_preparation_Request")

	public Object[][] getpreparationRequest() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "document_preparation_Request", enabled = true)
	public void document_PreparationRequestRegistraionInitiation(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_Preparation_Request_Initiation_Transaction")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))
				.assignCategory("Document_Preparation_Request_Initiation_Transaction");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));
		plantSelection.plant1();
		documentNewFlow.document_preparation_Request(testData);

		Docsloginpage.docsiqlogout();

	}

	String sheet3 = "preparationRequestApproval";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "Document_Preparation_Request_Approval")

	public Object[][] getpreparationRequestapproval() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "Document_Preparation_Request_Approval", enabled = true)
	public void document_preparation_Request_Approval(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("Document_PreparationRequest_Registration_Aproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))
				.assignCategory("Document_PreparationRequest_Registration_Aproval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));
		plantSelection.plant1();
		docPreparationReqApproval.documentPreparationRequestApproval(testData);
		Docsloginpage.docsiqlogout();
	}


	String sheet4 = "preparationRegistration";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "Document_Preparation_Registration")

	public Object[][] getpreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "Document_Preparation_Registration", enabled = true)
	public void document_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))
				.assignCategory("Document_Preparation_Initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorId_YD").trim(),
				ConfigsReader.getPropValue("Initiatorpwd_YD").trim());
		plantSelection.plant1();
		documentPreparationNewFlow.documentPreparation_NewFlow(testData);
		Docsloginpage.docsiqlogout();

	}

	// Document Preparation Registration Approval

	@Test(priority = 5, dataProvider = "document_Preparation_Registration_Aprroval", enabled = true)
	public void documentcorrection_PreparationRegistraionInitiationApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Document_Preparation_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))
				.assignCategory("Document_Preparation_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));
		plantSelection.plant1();
		documentPreparationNewFlow.Dc_preparationApproval(testData);
		Docsloginpage.docsiqlogout();
	}

}
