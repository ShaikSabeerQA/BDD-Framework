package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Document_Preparation_Request_Approval_AuditTrails_Newflow extends ActionEngine {

	String ExcelPath = "./TestData310/DocumentPreparationRequest_NewFlow.xlsx";

	public Document_Preparation_Request_Approval_AuditTrails_Newflow() {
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

	// Document Preparation Request Registration Initiation

	@Test(priority = 1, dataProvider = "document_preparation_Request", enabled = true)
	public void document_PreparationRequestRegi(HashMap<String, String> testData) throws Exception {

		spark.config()
				.setReportName("End To End Execution -" + ConfigsReader.getPropValue("DocumentPreparationRequest"));

		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Document_Preparation_Request_Initiation_Transaction")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Initiation_Transaction");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		documentNewFlow.document_preparation_Request(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet2 = "documentpreparationRequestAppro";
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
	public void documentpreparationRequestAppro(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Registration_Aproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Preparation_Registration_Aproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		docPreparationReqApproval.documentPreparationRequestApproval(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet3 = "docPreparationRequestAuditTrail";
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

	@Test(priority = 3, dataProvider = "document_preparation_Request_AuditTrails", enabled = true)
	public void docPreparationRequestAuditTrail(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_preparation_Request_AuditTrails_With_Approval")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_preparation_Request_AuditTrails_With_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		docPrepAuditTrails.documentPreparationRequest_AuditTrails(testData);

		Docsloginpage.docsiqlogout();
	}

}
