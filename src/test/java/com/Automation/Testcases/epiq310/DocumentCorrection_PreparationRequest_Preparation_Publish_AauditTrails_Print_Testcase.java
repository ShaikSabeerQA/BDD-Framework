package com.Automation.Testcases.epiq310;

import java.awt.AWTException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class DocumentCorrection_PreparationRequest_Preparation_Publish_AauditTrails_Print_Testcase
		extends ActionEngine {

	String ExcelPath = "./TestData310/DocumentCorrection_PreparationRequest_Preparation_Publish_AauditTrails_Print.xlsx";

	public DocumentCorrection_PreparationRequest_Preparation_Publish_AauditTrails_Print_Testcase() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	String sheet1 = "DocumentCorrection_PRInitiation";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "documentcorrection_Preparationrequest_Initiation")

	public Object[][] getdocument_preparation_Request() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Correction Preparation Request Registration Initiation

	@Test(priority = 1, dataProvider = "documentcorrection_Preparationrequest_Initiation", enabled = true)
	public void documentcorrection_PreparationRequestRegistraionInitiation(HashMap<String, String> testData)
			throws Exception {

		test = extent.createTest("Documentcorrection_PreparationRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Documentcorrection_PreparationRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));
		plantSelection.plant1();

		Documentcorrection_PRinitiation.DocPrepReq_Doc_Correction(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet2 = "preparationRequestApproval";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "documentcorrection_Preparationrequest_Approval")

	public Object[][] getdocumentcorrection_Preparationrequest_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Document Correction Preparation Request Registration Approval

	@Test(priority = 2, dataProvider = "documentcorrection_Preparationrequest_Approval", enabled = true)
	public void documentcorrection_PreparationRequestRegistraionInitiationApproval(HashMap<String, String> testData)
			throws AWTException {

		test = extent.createTest("Documentcorrection_PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Documentcorrection_PreparationRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));

		plantSelection.plant1();

		Documentcorrection_PRinitiation_Approval.doccorrection_docPrepReqApproval(testData);
		Docsloginpage.docsiqlogout();
	}

	String sheet3 = "DocumentCorrectionPreInitiation";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "documentcorrection_Preparation_Registration")

	public Object[][] getdocumentcorrection_Preparation_Registration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Correction Preparation Registration Initiation

	@Test(priority = 3, dataProvider = "documentcorrection_Preparation_Registration", enabled = true)
	public void documentcorrection_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Documentcorrection_Preparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "Documentcorrection_Preparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));
		plantSelection.plant1();

		Documentcorrection_Preparation_Initiation.documentPreparation_DocCorrectionFlow(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet4 = "DC_Preparation_Approval";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "documentcorrection_Preparation_Registration_Aprroval")

	public Object[][] getdocumentcorrection_Preparation_Registration_Aprroval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Document Correction Preparation Registration Approval

	@Test(priority = 4, dataProvider = "documentcorrection_Preparation_Registration_Aprroval", enabled = true)
	public void documentcorrection_PreparationRegistraionInitiationApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Documentcorrection_Preparation_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "Documentcorrection_Preparation_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));

		plantSelection.plant1();

		Documentcorrection_Preparation_Approval.Dc_preparationApproval(testData);

		Docsloginpage.docsiqlogout();
	}
//
//	// Document Correction Publish Registration Initiation
//
//	@Test(priority = 5, dataProvider = "documentcorrection_Publish_Registration_Initiation", enabled = true)
//	public void documentcorrection_PublishRegistraionInitiation(String docUniqCode, String docTitle,
//			String txtFindDeptList, String txtFindDeptName, String printReason) throws Throwable {
//		
//		test = extent.createTest("Documentcorrection_Publish_Registration_Initiation")
//
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))
//
//				.assignCategory(
//						CommonStrings.TestCaseName.getValue() + "Documentcorrection_Publish_Registration_Initiation");
//
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));
//
//		plantSelection.plant1();
//
//		Documentcorrection_Publish_Initiation.DC_documentPublishInitiation(docUniqCode, docTitle, txtFindDeptList,
//				txtFindDeptName, printReason);
//		Docsloginpage.docsiqlogout();
//
//	}
//
//	// Document Correction publish Registration Approval
//
//	@Test(priority = 6, dataProvider = "documentcorrection_Publish_Registration_Approval", enabled = true)
//	public void documentcorrection_PublishRegistraionInitiationApproval(String docUniqCode, String docTitle,
//			String approved) throws Throwable {
//
//		test = extent.createTest("Documentcorrection_Publish_Registration_Approval")
//
//				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))
//
//				.assignCategory(
//						CommonStrings.TestCaseName.getValue() + "Documentcorrection_Publish_Registration_Approval");
//
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));
//
//		plantSelection.plant1();
//
//		Documentcorrection_Publish_Approval.DC_publishApproval(docUniqCode, docTitle, approved);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// Document Correction Complete Audit Trails
//
//	@Test(priority = 7, dataProvider = "documentcorrection_CompleteAuditTrails", enabled = true)
//	public void documentcorrection_CompleteAudit(String docUniqCode, String documenttitle, String annexuredoc, String annexuredoctitle) throws Throwable {
//
//			test = extent.createTest("DocumentCorrection_CompleteAuditTrails")
//
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))
//
//				.assignCategory(
//						CommonStrings.TestCaseName.getValue() + "DocumentCorrection_CompleteAuditTrails");
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));
//
//		plantSelection.plant1();
//
//		Dc_CompleteAuditTrails.CompleteAuditTrails(docUniqCode, documenttitle, annexuredoc, annexuredoctitle);
//		Docsloginpage.docsiqlogout();
//	}
//
//	// Document Correction Print Request Registration
//
//	@Test(priority = 8, dataProvider = "documentcorrection_PrintRequest_Registration", enabled = true)
//	public void documentcorrection_PrintRequestRegistraionInitiation(String docUniqCode, String docTitle,
//			String mainDocType, String description, String usergroup2, String txtBoxGlobalsearch, String txtFindbox1,
//			String txtFindbox2, String txtFindbox3, String txtFindbox4, String txtboxPages, String printReason,
//			String txtFindbox5, String txtFindbox6) throws Throwable {
//
//		test = extent.createTest("Documentcorrection_PrintRequest_Registration_Initiation")
//
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))
//
//				.assignCategory(
//						CommonStrings.TestCaseName.getValue() + "Documentcorrection_PrintRequest_Registration_Initiation");
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));
//
//		plantSelection.plant1();
//
//
//
//		Documentcorrection_PrintRequest_Registration.PrintRequestInitiation(docUniqCode, docTitle, mainDocType,
//				description, usergroup2, txtBoxGlobalsearch, txtFindbox1, txtFindbox2, txtFindbox3, txtFindbox4,
//				txtboxPages, printReason, txtFindbox5, txtFindbox6);
//		Docsloginpage.docsiqlogout();
//	}
//
//	// Document Correction Print Request Registration Approval
//
//	@Test(priority = 9, dataProvider = "documentcorrection_PrintRequest_Approval", enabled = true)
//	public void documentcorrection_PrintRequestRegistraionApproval(String docUniqCode1, String docTitle,
//			String approved) throws Throwable {
//
//		test = extent.createTest("Documentcorrection_PrintRequest_Registration_Approval")
//
//				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))
//
//				.assignCategory(
//						CommonStrings.TestCaseName.getValue() + "Documentcorrection_PrintRequest_Registration_Approval");
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));
//
//		plantSelection.plant1();
//
//	
//		Documentcorrection_PrintRequest_Approval.PrintRequestApproval(docUniqCode1, docTitle, approved);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// Document Correction Print
//
//	@Test(priority = 10, dataProvider = "documentcorrection_Print", enabled = true)
//	public void documentcorrection_Print(String printrquestUcode, String printID, String printdriver) throws Throwable {
//
//		test = extent.createTest("Documentcorrection_Print")
//
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))
//
//				.assignCategory(
//						CommonStrings.TestCaseName.getValue() + "Documentcorrection_Print");
//		
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("Company"),
//				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));
//
//		plantSelection.plant1();
//
//		Documentcorrection_Print1.print(printrquestUcode, printID, printdriver);
//		Docsloginpage.docsiqlogout();
//	}

//	@DataProvider(name = "documentcorrection_Publish_Registration_Initiation")
//	public Object[][] documentcorrection_Publish_Registration_Initiation() {
//		Object documentcorrection_Publish_Registration_Initiation[][] = Excelutil.getTestData(ExcelPath,
//				"DC_Publish_Initiation");
//		return documentcorrection_Publish_Registration_Initiation;
//	}
//
//	@DataProvider(name = "documentcorrection_Publish_Registration_Approval")
//	public Object[][] documentcorrection_Publish_Registration_Approval() {
//		Object documentcorrection_Publish_Registration_Approval[][] = Excelutil.getTestData(ExcelPath,
//				"DC_Publish_Approval");
//		return documentcorrection_Publish_Registration_Approval;
//	}
//
//	@DataProvider(name = "documentcorrection_PrintRequest_Registration")
//	public Object[][] documentcorrection_PrintRequest_Registration() {
//		Object documentcorrection_PrintRequest_Registration[][] = Excelutil.getTestData(ExcelPath,
//				"DC_PrintRequest_Initiation");
//		return documentcorrection_PrintRequest_Registration;
//	}
//
//	@DataProvider(name = "documentcorrection_PrintRequest_Approval")
//	public Object[][] documentcorrection_PrintRequest_Approval() {
//		Object documentcorrection_PrintRequest_Approval[][] = Excelutil.getTestData(ExcelPath,
//				"DC_PrintRequest_Approval");
//		return documentcorrection_PrintRequest_Approval;
//	}
//
//	@DataProvider(name = "documentcorrection_Print")
//	public Object[][] documentcorrection_Print() {
//		Object documentcorrection_Print[][] = Excelutil.getTestData(ExcelPath, "DC_Print");
//		return documentcorrection_Print;
//	}
//
//	@DataProvider(name = "documentcorrection_CompleteAuditTrails")
//	public Object[][] documentcorrection_CompleteAuditTrails() {
//		Object documentcorrection_CompleteAuditTrails[][] = Excelutil.getTestData(ExcelPath, "DC_CompleteAudit");
//		return documentcorrection_CompleteAuditTrails;
//	}

}
