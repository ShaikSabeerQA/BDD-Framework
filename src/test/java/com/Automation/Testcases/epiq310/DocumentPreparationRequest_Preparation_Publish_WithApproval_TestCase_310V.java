package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class DocumentPreparationRequest_Preparation_Publish_WithApproval_TestCase_310V extends ActionEngine {

	String ExcelPath = "./TestData310/PublishDocument_Preparation_Request(Revision cycle with imported document)_with_Audit_Trails_Print_TestData.xlsx";

	public DocumentPreparationRequest_Preparation_Publish_WithApproval_TestCase_310V() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	// Import Registration Initiation

	String sheet1 = "Import_Registration_App_Audit";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Import_Registartion_initiation")

	public Object[][] getImportRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "Import_Registartion_initiation", enabled = true)
	public void importRegistraion(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.upload50MB_ImportRegistration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Registration Initiation Approval

	String sheet2 = "Import_Registration_App_Audit";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "Import_Registartion_Approval")

	public Object[][] getImportRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
	public void Importapproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.import_Approval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet3 = "DocumentRevision_PRInitiation";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "DocumentRevision_PreparationRequest_Initiation")

	public Object[][] getdocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Request Registration Revision
	// .................................................................//
	@Test(priority = 3, dataProvider = "DocumentRevision_PreparationRequest_Initiation", enabled = true)
	public void Document_PreparationRequestRegistraionInitiation(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("DocumentRevision_PreparationRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PreparationRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		DocumentPreparationRequest_Preparation_Publish_WithApproval_310V.DocPreparationRequest_Doc_Revision(testData);
		Docsloginpage.docsiqlogout();
	}

	String sheet4 = "DocumentRevision_PRApproval";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "Documentrevision_PreparationRequest_Approval")

	public Object[][] getdocumentcorrection_Preparationrequest_Approval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

//................................... Preparation Request Registration Approval ..................................................................................	

	@Test(priority = 4, dataProvider = "Documentrevision_PreparationRequest_Approval", enabled = true)
	public void Document_PreparationRequestRegistraionInitiationApproval(HashMap<String, String> testData) {

		test = extent.createTest("DocumentRevision_PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PreparationRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));

		plantSelection.plant1();

		DocumentPreparationRequest_Preparation_Publish_WithApprovalandAudittrails_320V
				.doccorrection_docPrepReqApproval(testData);
		Docsloginpage.docsiqlogout();
	}

	String sheet5 = "DocumentRevision_PreparationIni";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "DocumentRevision_Preparation_Registration")

	public Object[][] getdocumentrevision_Preparation_Registration() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "DocumentRevision_Preparation_Registration", enabled = true)
	public void documentrevision_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentcRevision_Preparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentcRevision_Preparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		PreparationRegistration_Approval_310V.documentPreparationRegi_RevisionFlow(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet6 = "DocumentRevision_PreparationApp";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "DocumentRevision_Preparation_RegistrationApproval")

	public Object[][] getdocumentrevision_PreparationRegistraionApproval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "DocumentRevision_Preparation_RegistrationApproval", enabled = true)
	public void documentrevision_PreparationRegistraionApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentcRevision_Preparation_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentcRevision_Preparation_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));

		plantSelection.plant1();

		PreparationRegistration_Approval_310V.Revision_preparationApproval(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet7 = "DocumentRevision_Publish_Reg";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "DocumentRevision_Publish_Registration")

	public Object[][] getdocumentrevision_PublishRegistraionInitiation() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "DocumentRevision_Publish_Registration", enabled = true)
	public void documentrevision_PublishRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentcRevision_Publish_Registration_Initiaton")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentcRevision_Publish_Registration_Initiaton");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		PublishRegistration_Approval_310V.Revision_documentPublishInitiation(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet8 = "DocumentRevision_Publish_Approv";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "DocumentRevision_Publish_Registration_Approval")

	public Object[][] getdocumentrevision_Publish_Approval() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "DocumentRevision_Publish_Registration_Approval", enabled = true)
	public void documentrevision_Preparation_Approval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_Publish_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_Publish_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));

		plantSelection.plant1();

		PublishRegistration_Approval_310V.RevisionDocument_publishApproval(testData);

		Docsloginpage.docsiqlogout();
	}

//	 Document Revision Print Request Registration Initiation
	String sheet9 = "PrintRequest_Reg_Initiation";
	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "DocumentRevision_PrintRequest_Registration_Initiation")

	public Object[][] getDocumentRevision_PrintRequest_Registration_Initiation() throws Exception {

		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "DocumentRevision_PrintRequest_Registration_Initiation", enabled = true)
	public void documentrevision_PrintRequestRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_PrintRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PrintRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		PrintRequest_RegistrationInitiation_Approval_Print_310V.PrintRequestRegistrationInitiation_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Revision Print Request Registration Approval
	String sheet10 = "PrintRequest_Reg_Approval";
	ExcelUtilUpdated excel10 = new ExcelUtilUpdated(ExcelPath, sheet10);

	@DataProvider(name = "DocumentRevision_PrintRequest_Registration_Apprpoval")

	public Object[][] getDocumentRevision_PrintRequest_Registration_Apprpoval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel10.getRowCount(); i++) {
			HashMap<String, String> testData = excel10.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 10, dataProvider = "DocumentRevision_PrintRequest_Registration_Apprpoval", enabled = true)
	public void documentrevision_PrintRequestRegistraionApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_PrintRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_ST"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_PrintRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverId_ST"), ConfigsReader.getPropValue("Approverpwd_ST"));

		plantSelection.plant1();

		PrintRequest_RegistrationInitiation_Approval_Print_310V.PrintRequestRegistrationApproval310(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Revision Print Request Registration Approval
	String sheet11 = "Document_Print";
	ExcelUtilUpdated excel11 = new ExcelUtilUpdated(ExcelPath, sheet11);

	@DataProvider(name = "DocumentRevision_DocumentPrint")

	public Object[][] getDocumentRevision_DocumentPrint() throws Exception {

		Object[][] obj = new Object[excel11.getRowCount()][1];
		for (int i = 1; i <= excel11.getRowCount(); i++) {
			HashMap<String, String> testData = excel11.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 11, dataProvider = "DocumentRevision_DocumentPrint", enabled = true)
	public void documentrevision_DocumentPrint(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_DocumentPrint")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentRevision_DocumentPrint");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		PrintRequest_RegistrationInitiation_Approval_Print_310V.DocumentPrint_310(testData);
		Docsloginpage.docsiqlogout();
	}

}
