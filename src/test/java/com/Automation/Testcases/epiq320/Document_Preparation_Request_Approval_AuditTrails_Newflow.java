package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class Document_Preparation_Request_Approval_AuditTrails_Newflow extends ActionEngine {

	String ExcelPath = "./TestData320/DocumentPreparationRequest_NewFlow.xlsx";

	public Document_Preparation_Request_Approval_AuditTrails_Newflow() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	
	String sheet1 = "preparationRequest";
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
	public void document_PreparationRequestRegistraionInitiation(HashMap<String, String> testData) throws Exception {
		
		n = 0;
		 
		screenshotCounter = 0;

		test = extent.createTest("Document_Preparation_Request_Initiation_Transaction")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_320_YD"))
				.assignCategory("Document_Preparation_Request_Initiation_Transaction");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
				ConfigsReader.getPropValue("InitiatorId1_320_YD"), ConfigsReader.getPropValue("Initiatorpwd1_320_YD"));

		plantSelection.plant1_320();
//		test.createNode("documentNewFlow_Preparationrequest_Initiation")
//				.pass("documentNewFlow_Preparationrequest_Initiation Pass Test");
		documentNewFlow.document_preparation_Request(testData);

		Docsloginpage.docsiqlogout();

	}

	
	String sheet3 = "preparationRequestAuditTrails";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "document_preparation_Request_AuditTrails")

	public Object[][] getdocument_preparation_Request_AuditTrails() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Preparation Request Registration Initiation

	@Test(priority = 3, dataProvider = "document_preparation_Request_AuditTrails", enabled = false)
	public void docPreparationRequestAuditTrails_withoutApproval(HashMap<String, String> testData ) throws Exception {

	test = extent.createTest("Document_preparation_Request_AuditTrails_Without_Approval")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))
				.assignCategory("Document_preparation_Request_AuditTrails_Without_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
				ConfigsReader.getPropValue("InitiatorId1_320_YD"), ConfigsReader.getPropValue("Initiatorpwd1_320_YD"));

		plantSelection.plant1_320();
		TimeUtil.mediumWait();

		docPrepAuditTrails.documentPreparationRequest_AuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}

	
	
	String sheet2 = "preparationRequestApproval";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "Document_Preparation_Request_Approval")

	public Object[][] getdocument_preparation_Request_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "Document_Preparation_Request_Approval", enabled = true)
	public void document_preparation_Request_Approval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Document_Preparation_Registration_Aproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))
				.assignCategory("Document_Preparation_Registration_Aproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverId_320_YD"), ConfigsReader.getPropValue("Approverpwd_320_YD"));

		plantSelection.plant1_320();
		docPreparationReqApproval.documentPreparationRequestApproval(testData);

		Docsloginpage.docsiqlogout();
	}


	
	String sheet4 = "preparationRequestAuditTrails";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "document_preparation_Request_AuditTrails2")

	public Object[][] getdocument_preparation_Request_AuditTrails2() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Preparation Request Registration Initiation

	@Test(priority = 4, dataProvider = "document_preparation_Request_AuditTrails2", enabled = true)
	public void docPreparationRequestAuditTrails_withoutApproval2(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_preparation_Request_AuditTrails_With_Approval")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))
				.assignCategory("Document_preparation_Request_AuditTrails_With_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
				ConfigsReader.getPropValue("InitiatorId1_320_YD"), ConfigsReader.getPropValue("Initiatorpwd1_320_YD"));

		plantSelection.plant1_320();
		TimeUtil.mediumWait();

		docPrepAuditTrails.documentPreparationRequest_AuditTrails(testData);

		Docsloginpage.docsiqlogout();

	}



}
