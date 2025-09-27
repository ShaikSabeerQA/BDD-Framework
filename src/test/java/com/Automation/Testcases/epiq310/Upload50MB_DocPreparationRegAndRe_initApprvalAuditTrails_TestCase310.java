
package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

/*
 * This tests is about Verifying of Document Preparation registration with the flow
 * Return, Re-Initiation with approval of that document and checking that transaction in Audit trails.
 * 
 * 
 */

public class Upload50MB_DocPreparationRegAndRe_initApprvalAuditTrails_TestCase310 extends ActionEngine {

	String ExcelPath = "./TestData310/Upload50MBPdf_DocumentRe_initiation_Flow.xlsx";


	public Upload50MB_DocPreparationRegAndRe_initApprvalAuditTrails_TestCase310() {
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
 
	// Document Correction Preparation Request Registration Initiation 
 
	@Test(priority = 1, dataProvider = "document_preparation_Request", enabled = true)
	public void document_PreparationRequestRegi(HashMap<String, String> testData) throws Exception {
 
		test = extent.createTest("Document_Preparation_Request_Initiation_Transaction")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Initiation_Transaction");
 
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
 
		plantSelection.plant1();
//		test.createNode("documentNewFlow_Preparationrequest_Initiation")
//				.pass("documentNewFlow_Preparationrequest_Initiation Pass Test");
		DocumentPreparationrequest_ApprovalReniation.document_preparation_Request(testData);
 
		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();
 
	}
 
	String sheet2 = "documentpreparationRequestAppro";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);
 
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
	public void documentpreparationRequestAppro(HashMap<String, String> testData) throws Throwable {
 
		test = extent.createTest("Document_Preparation_Registration_Aproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Preparation_Registration_Aproval");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
 
		plantSelection.plant1();
		DocumentPreparationRequestReniation.documentPreparationRequestApproval(testData);
 
		Docsloginpage.docsiqlogout();
	}
 

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as pdf upload.
	 */

	String sheet3 = "documentPrepRegiInitiation";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);
 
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
	public void document_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {
 
		test = extent.createTest("Document_Preparation_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Initiation");
		TimeUtil.longwait();
 
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
		plantSelection.plant1();
 
		DocumentPreparation_approvalReniation.documentPreparation_NewFlow(testData);
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
 
	}
 
	
	// Document Preparation Registration Approval
 
	@Test(priority = 4, dataProvider = "document_Preparation_Registration", enabled = true)
	public void document_PreparationRegistraionInitiationApproval(HashMap<String, String> testData) throws Throwable {
 
		test = extent.createTest("Document_Preparation_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Preparation_Approval");
		TimeUtil.longwait();
 
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
		plantSelection.plant1();
 
		DocumentPreparation_approvalReniation.Dc_preparationApproval(testData);
 
		Docsloginpage.docsiqlogout();
		TimeUtil.mediumWait();
 
	}

	/*
	 * Method for Document preparation registration Re-initiation for with approval
	 * Audit trails Validation
	 * 
	 */

	String sheet5 = "documentReturnTrasaction";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);
 
	@DataProvider(name = "document_Return")
 
	public Object[][] getdocument_Return() throws Exception {
 
		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
 
	// Document Preparation Request Registration Initiation
 
	@Test(priority = 5, dataProvider = "document_Return", enabled = false)
	public void documentReturnTrasaction(HashMap<String, String> testData) throws Exception {
 
		test = extent.createTest("Document_Retun_Transaction").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Document_Retun_Transaction");
		TimeUtil.longwait();
		DocumentReturn_NewFlow_50mb_reinitiation.documentReturnFlow(testData);
 
		Docsloginpage.docsiqlogout();
		TimeUtil.longwait();
	}
 
	String sheet6 = "docRe_InitiationPrep";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);
 
	@DataProvider(name = "document_Preparation_Reinitiation")
 
	public Object[][] getdocument_Preparation_Reinitiation() throws Exception {
 
		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
 
	@Test(priority = 6, dataProvider = "document_Preparation_Reinitiation", enabled = true)
	public void docRe_InitiationPrep(HashMap<String, String> testData) throws Throwable {
 
		test = extent.createTest("document_Return_Re-initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("document_Return_Re-initiation");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
 
		plantSelection.plant1();
 
		Document_PreparationReinitiation_Flow_50mb.documentPreparationReinitiation(testData);
 
		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();
	}
}