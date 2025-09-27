package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class DocumentPreparation_Approval_AuditTrails_Test extends ActionEngine {
	String ExcelPath = "./TestData320/DocumentPreparation_Approval_AuditTrails.xlsx";

	public DocumentPreparation_Approval_AuditTrails_Test() {
		super(ConfigsReader.getPropValue("applicationUrl_320"));
	}
//document_Preparation_Registration
	
	String sheet1 = "preparationRegistration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "document_Preparation_Registration")

	public Object[][] getdocument_Preparation_Registration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	@Test(priority = 1, dataProvider = "document_Preparation_Registration", enabled = true)
	public void documentcorrection_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))
				.assignCategory("Document_Preparation_Initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
				ConfigsReader.getPropValue("InitiatorId1_320_YD"), ConfigsReader.getPropValue("Initiatorpwd1_320_YD"));

		plantSelection.plant2_320();

		
		documentPreparationNewFlow.documentPreparation_NewFlow(testData);
		Docsloginpage.docsiqlogout();

	}
//document_Preparation_AuditTrails
	
	
	String sheet2 = "preparationAuditTrails";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "document_Preparation_AuditTrails")

	public Object[][] getdocument_Preparation_AuditTrails() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "document_Preparation_AuditTrails", enabled = false)
	public void documentcorrection_PreparationAuditTrails(HashMap<String, String> testData) throws Throwable {


		test = extent.createTest("Document_Preparation_AuditTrails_Without_Approval")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))
				.assignCategory("Document_Preparation_AuditTrails_Without_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company"),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));

		plantSelection.plant1();

		documentPreparationNewFlow.preparationInitiationAuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

	
	
	String sheet3 = "preparationApprovaldocUniqCode";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "document_Preparation_Registration_Aprroval")

	public Object[][] getdocument_Preparation_Registration_Aprroval() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Document  Preparation Registration Approval

	@Test(priority = 3, dataProvider = "document_Preparation_Registration_Aprroval", enabled = true)
	public void document_PreparationRegistraionInitiationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))
				.assignCategory("Document_Preparation_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320"),
				ConfigsReader.getPropValue("ApproverId_320_YD"), ConfigsReader.getPropValue("Approverpwd_320_YD"));

		plantSelection.plant2_320();

		

		documentPreparationNewFlow.Dc_preparationApproval(testData);

		Docsloginpage.docsiqlogout();
	}
	
	String sheet4 = "preparationAuditTrails";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "document_Preparation_AuditTrails2")

	public Object[][] getdocument_Preparation_AuditTrails2() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "document_Preparation_AuditTrails2", enabled = false)
	public void documentcorrection_PreparationAuditTrails2(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Preparation_AuditTrails_With_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))
				.assignCategory("Document_Preparation_AuditTrails_With_Approval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));

		plantSelection.plant1();
		

		documentPreparationNewFlow.preparationInitiationAuditTrails2(testData);

		Docsloginpage.docsiqlogout();
			}

	

}
