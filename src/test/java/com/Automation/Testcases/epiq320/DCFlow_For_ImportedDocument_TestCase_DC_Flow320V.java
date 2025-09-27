package com.Automation.Testcases.epiq320;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class DCFlow_For_ImportedDocument_TestCase_DC_Flow320V extends ActionEngine {

	String ExcelPath = "./TestData320/DCFlow_For_ImportedDocument.xlsx";

	public DCFlow_For_ImportedDocument_TestCase_DC_Flow320V() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	// ..............................Import Registration
	// Initiation............................

	String sheet1 = "Import_Registration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Import_Registartion_Initiation")

	public Object[][] getImportRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "Import_Registartion_Initiation", enabled = true)
	public void importRegistraion(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));

		plantSelection.plant1_320();

//				test.createNode("ImportRegistartioninitiation").pass("ImportRegistartioninitiation Pass Test");

		importInitiationFlow.RegistrationImport(testData);

		Docsloginpage.docsiqlogout();

	}
	// ............................Import Approvals................................

	String sheet2 = "Import_Approval";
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
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Import_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverRK"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));

		plantSelection.plant1_320();

//				test.createNode("ImportRegistartionApproval").pass("ImportRegistartionApproval Pass Test");

//		importApprovalsFlow.import_Approval(testData);

		Docsloginpage.docsiqlogout();
	}

	// ....................................Import Audit
	// Trails.................................

	String sheet3 = "Import_AuditTrails";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "ImportAuditTrails")

	public Object[][] getImportRegistrationAudit() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "ImportAuditTrails", enabled = true)

	public void importaudittrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Audit_Trails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Audit_Trails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));

		plantSelection.plant1_320();

		importAuditTrailsFlow.import_audittrials(testData);

		Docsloginpage.docsiqlogout();
	}

//........................... Preparation Request Registration Document correction............................

	String sheet4 = "DocumentCorrection_PRInitiation";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "DocumentCorrectionRequestRegistrationInitiation")

	public Object[][] getDocumentCorrectionRequestInititaion() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "DocumentCorrectionRequestRegistrationInitiation", enabled = true)
	public void Document_PreparationRequestRegistraionInitiation(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("DocumentRevision_PreparationRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PreparationRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		DocPreprationRequestFlow.DocPreparationRequest_Doc_Revision(testData);
		Docsloginpage.docsiqlogout();

		// UserGroup Un-mapping
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		User_Group_MappingAdding_Remove_320Version_DCversion.User_Group_MappingRegistration_320V(testData);
		Docsloginpage.docsiqlogout();

	}
//................................... Preparation Request Registration Approval ..................................................................................	

	String sheet5 = "DocumentCorrection_PRApproval";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "DocumentCorrectionRequestRegistrationInitiationApproval")

	public Object[][] getDocumentCorrectionRequestInititaionApproval() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "DocumentCorrectionRequestRegistrationInitiationApproval", enabled = true)
	public void Document_PreparationRequestRegistraionInitiationApproval(HashMap<String, String> testData) {

		test = extent.createTest("DocumentRevision_PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverRK"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PreparationRequest_Registration_Approval");

		// UnAuthorized User
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));

		plantSelection.plant1_320();

		DocPreprationRequestFlow.doccorrection_docPrepReqApproval(testData);
		Docsloginpage.docsiqlogout();

		// UserGroup Mapping
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		User_Group_MappingAdding_Remove_320Version_DCversion.User_Group_MappingRegistration_320V(testData);
		Docsloginpage.docsiqlogout();

		// Authorized User
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));

		plantSelection.plant1_320();
		DocPreprationRequestFlow.doccorrection_docPrepReqApproval(testData);
		Docsloginpage.docsiqlogout();

	}

	// ...............................Document Correction Preparation Registration
	// initiation................

	String sheet6 = "DocCorrection_PreparationIni";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "DocumentCorrectionPreparationRegistrationInitiation")

	public Object[][] getDocumentCorrectionPreparationInititaion() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "DocumentCorrectionPreparationRegistrationInitiation", enabled = true)
	public void documentrevision_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentcRevision_Preparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentcRevision_Preparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));

		plantSelection.plant1_320();

		DocPreparationInititaionFlow.documentPreparationRegi_RevisionFlow(testData);

		Docsloginpage.docsiqlogout();

		// UserGroup Un-Mapping

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		User_Group_MappingAdding_Remove_320Version_DCversion.User_Group_MappingRegistration_320V(testData);
		Docsloginpage.docsiqlogout();

	}

	// ......................... Document Correction Preparation Registration
	// Approval.................

	String sheet7 = "DocCorrection_PreparationApp";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "DocumentCorrectionRequestPreparationInitiationApproval")

	public Object[][] getDocumentCorrectionPreparationInititaionApproval() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "DocumentCorrectionRequestPreparationInitiationApproval", enabled = true)
	public void documentrevision_PreparationRegistraionApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentcRevision_Preparation_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverRK"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentcRevision_Preparation_Registration_Approval");

		// UnAuthorized User
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));

		plantSelection.plant1_320();

		DocPreparationInititaionFlow.Revision_preparationApproval(testData);

		Docsloginpage.docsiqlogout();

		// UserGroup Mapping

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		User_Group_MappingAdding_Remove_320Version_DCversion.User_Group_MappingRegistration_320V(testData);
		Docsloginpage.docsiqlogout();

		// Authorized User
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));

		plantSelection.plant1_320();

		DocPreparationInititaionFlow.Revision_preparationApproval(testData);

		Docsloginpage.docsiqlogout();

	}

	// .....................Document Correction Publish Registration
	// Initiation..............

	String sheet8 = "DocCorrection_Publish_Initia";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "DocumentCorrectionPublishInitiation")

	public Object[][] getDocumentCorrectionPublishInititaion() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "DocumentCorrectionPublishInitiation", enabled = true)
	public void documentrevision_PublishRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_Publish_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_Publish_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		DocpublishFlow.Revision_documentPublishInitiation(testData);
		Docsloginpage.docsiqlogout();

		// UserGroup UnMapping
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		User_Group_MappingAdding_Remove_320Version_DCversion.User_Group_MappingRegistration_320V(testData);
		Docsloginpage.docsiqlogout();

	}

	// ...................Document Correction Publish Registration
	// Approval...................

	String sheet9 = "DocuCorrection_Publish_Approv";
	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "DocumentCorrectionPublishInitiationApproval")

	public Object[][] getDocumentCorrectionPublishInititaionApproval() throws Exception {

		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "DocuCorrection_Publish_Approv", enabled = true)
	public void documentrevision_PublishRegistraionApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_Publish_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverRK"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_Publish_Registration_Approval");

		// UnAuthorized user
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));

		plantSelection.plant1_320();

		DocpublishFlow.RevisionDocument_publishApproval(testData);
		Docsloginpage.docsiqlogout();

		// UserGroup Mapping
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		User_Group_MappingAdding_Remove_320Version_DCversion.User_Group_MappingRegistration_320V(testData);
		Docsloginpage.docsiqlogout();

		// Authorized user
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));
		plantSelection.plant1_320();
		DocpublishFlow.RevisionDocument_publishApproval(testData);
		Docsloginpage.docsiqlogout();

	}

	// ........................Print Request Registration Inititaion

	String sheet10 = "PrintRequest_Reg_Initiation";
	ExcelUtilUpdated excel10 = new ExcelUtilUpdated(ExcelPath, sheet10);

	@DataProvider(name = "PrintInitiation")

	public Object[][] getDocumentCorrectionPrintInititaion() throws Exception {

		Object[][] obj = new Object[excel10.getRowCount()][1];
		for (int i = 1; i <= excel10.getRowCount(); i++) {
			HashMap<String, String> testData = excel10.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 10, dataProvider = "PrintInitiation", enabled = true)
	public void documentrevision_PrintRequestRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_PrintRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PrintRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		printFlow.PrintRequestRegistrationInitiation_320(testData);
		Docsloginpage.docsiqlogout();

		// UserGroup UnMapping
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		User_Group_MappingAdding_Remove_320Version_DCversion.User_Group_MappingRegistration_320V(testData);
		Docsloginpage.docsiqlogout();
	}

	// ..............Document Revision Print Request Registration
	// Approval......................

	String sheet11 = "PrintRequest_Reg_Approval";
	ExcelUtilUpdated excel11 = new ExcelUtilUpdated(ExcelPath, sheet11);

	@DataProvider(name = "PrintInitiationApproval")

	public Object[][] getDocumentCorrectionPrintInititaionApproval() throws Exception {

		Object[][] obj = new Object[excel11.getRowCount()][1];
		for (int i = 1; i <= excel11.getRowCount(); i++) {
			HashMap<String, String> testData = excel11.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 11, dataProvider = "PrintInitiationApproval", enabled = true)
	public void documentrevision_PrintRequestRegistraionApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_PrintRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverRK"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "DocumentRevision_PrintRequest_Registration_Approval");

		// Unauthorized user
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));
		plantSelection.plant1_320();
		printFlow.PrintRequestRegistrationApproval320(testData);
		Docsloginpage.docsiqlogout();

		// User Group Mapping
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));
		plantSelection.plant1_320();
		User_Group_MappingAdding_Remove_320Version_DCversion.User_Group_MappingRegistration_320V(testData);
		Docsloginpage.docsiqlogout();

		// Authorized user
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverRK"), ConfigsReader.getPropValue("ApproverPswd"));
		plantSelection.plant1_320();
		printFlow.PrintRequestRegistrationApproval320(testData);
		Docsloginpage.docsiqlogout();
	}

	// .....................Document Correction Print..................

	String sheet12 = "Document_Print";
	ExcelUtilUpdated excel12 = new ExcelUtilUpdated(ExcelPath, sheet12);

	@DataProvider(name = "Document_Print")

	public Object[][] getDocumentCorrectionPrint() throws Exception {

		Object[][] obj = new Object[excel12.getRowCount()][1];
		for (int i = 1; i <= excel12.getRowCount(); i++) {
			HashMap<String, String> testData = excel12.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 12, dataProvider = "Document_Print", enabled = true)
	public void documentrevision_DocumentPrint(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("DocumentRevision_DocumentPrint")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentRevision_DocumentPrint");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorMDM1"), ConfigsReader.getPropValue("PasswordMDM1"));

		plantSelection.plant1_320();

		printFlow.DocumentPrint_320(testData);
		Docsloginpage.docsiqlogout();
	}

}
