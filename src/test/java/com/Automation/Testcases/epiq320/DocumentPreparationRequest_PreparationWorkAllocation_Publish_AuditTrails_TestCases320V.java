package com.Automation.Testcases.epiq320;



import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;


public class DocumentPreparationRequest_PreparationWorkAllocation_Publish_AuditTrails_TestCases320V extends ActionEngine{

	String ExcelPath = "./TestData320/DocumentPreparationRequest_NewFlow_WorkAllocation_SK.xlsx";
	
	public DocumentPreparationRequest_PreparationWorkAllocation_Publish_AuditTrails_TestCases320V() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}
	
	
	String sheet1 = "preparationRequest";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Document_preparation_Preparation_Publish_Workallocation")

	public Object[][] getPreparationRequest_Registration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	
	


	@Test(priority = 1, dataProvider = "Document_preparation_Preparation_Publish_Workallocation", enabled = true)
	public void document_PreparationRequestRegistraionInitiation(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_Preparation_Request_Initiation_Transaction")
				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SK"))
				.assignCategory("Document_Preparation_Request_Initiation_Transaction");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_SK1"), ConfigsReader.getPropValue("320Initiatorpwd_SK1"));
      TimeUtil.shortWait();
		plantSelection.plant2_320();


		/*
		 * // test.createNode("documentNewFlow_Preparationrequest_Initiation").
		 * pass("documentNewFlow_Preparationrequest_Initiation Pass Test");
		 * 
		 * //documentNewFlow.document_preparation_Request(testData);
		 */		
		 preparationrequestNew.document_preparation_Request(testData);

		Docsloginpage.docsiqlogout();

	}

	
	
//	// Document Preparation Request Registration Approval


	@Test(priority = 2, dataProvider = "Document_preparation_Preparation_Publish_Workallocation", enabled = false)
	public void document_preparation_Request_Approval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Document_PreparationRequest_Registration_Aproval")
				.assignAuthor(ConfigsReader.getPropValue("320Approverpwd_SK"))
				.assignCategory("Document_PreparationRequest_Registration_Aproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_SK"), ConfigsReader.getPropValue("320Approverpwd_SK"));

		plantSelection.plant2_320();
		//docPreparationReqApproval.docRevision_docPrepReqReviApproval(testData);

		Docsloginpage.docsiqlogout();
	}
	@Test(priority = 3, dataProvider = "Document_preparation_Preparation_Publish_Workallocation", enabled = true)
	public void document_preparation_(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Document_PreparationRequest_Registration_Aproval")
				.assignAuthor(ConfigsReader.getPropValue("320Approverpwd_SK"))
				.assignCategory("Document_PreparationRequest_Registration_Aproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_SK"), ConfigsReader.getPropValue("320Initiatorpwd_SK"));
      TimeUtil.shortWait();
		plantSelection.plant2_320();
		// preparationWorkAll.documentPreparationRegistration_320(testData);

		Docsloginpage.docsiqlogout();
	}
	
	
	
		
		




}
