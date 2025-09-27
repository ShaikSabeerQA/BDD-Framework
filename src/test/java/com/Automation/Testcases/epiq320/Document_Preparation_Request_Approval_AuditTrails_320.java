package com.Automation.Testcases.epiq320;

import java.awt.AWTException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class Document_Preparation_Request_Approval_AuditTrails_320 extends ActionEngine {

	String ExcelPath = "./TestData320/upload_100MB_wordpdf_document_fileattachment.xlsx";

	public Document_Preparation_Request_Approval_AuditTrails_320() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}
	
	String sheet1 = "PR_RegistrationInitiation";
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

		test = extent.createTest("Document_Preparation_Request_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))
				.assignCategory("Document_Preparation_Request_Initiation_Transaction");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		PR_Request_100MB_Uploaddocument_320version.DocPrepReq_100MBdoc(testData);
		Docsloginpage.docsiqlogout();

	}


	String sheet2 = "PR_RegistrationApproval";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "Document_Preparation_Request_Approval")

	public Object[][] getDocument_Preparation_Request_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	
	
	@Test(priority = 2, dataProvider = "Document_Preparation_Request_Approval", enabled = true)
	public void documentcorrection_PreparationRequestRegistraionInitiationApproval(HashMap<String, String> testData) throws AWTException {

		test = extent.createTest("Documentcorrection_PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Documentcorrection_PreparationRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		Documentcorrection_PRinitiation_Approval.doccorrection_docPrepReqApproval(testData);
		Docsloginpage.docsiqlogout();
	}
	

	
	
	String sheet3 = "PR_RegistrationAuditTrails";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "document_preparation_Request_AuditTrails2")

	public Object[][] getImportRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	
	// Document Preparation Request Registration Initiation

	@SuppressWarnings("static-access")
	@Test(priority = 3, dataProvider = "document_preparation_Request_AuditTrails2", enabled = true)
	public void docPreparationRequestAuditTrails_withoutApproval2(HashMap<String, String> testData) throws Exception {

		this.test = extent.createTest("Document_preparation_Request_AuditTrails_With_Approval")
				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))
				.assignCategory("Document_preparation_Request_AuditTrails_With_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		TimeUtil.mediumWait();

		docPrepAuditTrails.documentPreparationRequest_AuditTrails2(testData);

		Docsloginpage.docsiqlogout();

	}



}
