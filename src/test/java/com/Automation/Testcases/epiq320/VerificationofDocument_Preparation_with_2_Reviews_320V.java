package com.Automation.Testcases.epiq320;

import java.awt.AWTException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class VerificationofDocument_Preparation_with_2_Reviews_320V extends ActionEngine {

	String ExcelPath = "./TestData320/Verification_Document_Preparation_with_2_Reviews_320V.xlsx";

	public VerificationofDocument_Preparation_with_2_Reviews_320V() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	
	// Document Preparation Request Registration Initiation
	
	String sheet1 = "PR_Reg_app_Preparationreg_Ap_Ad";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "document_preparation_Request")

	public Object[][] getDocumentPreparationRequest() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "document_preparation_Request", enabled = true)
	public void document_PreparationRequestRegistraionInitiation(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_Preparation_Request_Initiation.")
				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))
				.assignCategory("Document_Preparation_Request_Initiation_Transaction");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		Document_Preparation_with_2_Reviews_320Version.PreparationRequestReg_Review_320V(testData);
		Docsloginpage.docsiqlogout();

	}

//PreparationRequest Approval//.......................................
	String sheet2 = "PR_Reg_app_Preparationreg_Ap_Ad";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "Document_Preparation_Request_Approval")

	public Object[][] getDocumentPreparationRequestApproval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "Document_Preparation_Request_Approval", enabled = true)
	public void documentcorrection_PreparationRequestRegistraionInitiationApproval(HashMap<String, String> testData) throws AWTException {

		test = extent.createTest("Document_PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Document_PreparationRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();
		Document_Preparation_with_2_Reviews_320Version.PreparationRequestApproval_Review320V(testData);	
		Docsloginpage.docsiqlogout();
	}
	
	
	String sheet3 = "Doc_Preparation_Reg_App";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "Preparation_Registration_Initiation")

	public Object[][] Preparation_Registration_Initiation() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Registration
	// .................................................................//
	@Test(priority = 3, dataProvider = "Preparation_Registration_Initiation", enabled = true)
	public void PreparationRegistraionInitiation_320(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentPreparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		Document_Preparation_Approval_with_2_Reviews_320Version.DocumentPreparationRegistration_2Reviews_320(testData);
		Docsloginpage.docsiqlogout();
	}

	// Preparation Return
	String sheet4 = "Doc_Preparation_Reg_App";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "Preparation_Registration_Return")

	public Object[][] Preparation_Registration_Return() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Registration Return
	// .................................................................//
	@Test(priority = 4, dataProvider = "Preparation_Registration_Return", enabled = true)
	public void PreparationRegistraionReturn_320(HashMap<String, String> testData) throws Throwable {


		test = extent.createTest("DocumentPreparation_Registration_Return")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentPreparation_Registration_Return");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		Document_Preparation_Approval_with_2_Reviews_320Version.DocumentPreparationRegistrationReturn_2Reviews_320(testData);
		Docsloginpage.docsiqlogout();
	}

}
