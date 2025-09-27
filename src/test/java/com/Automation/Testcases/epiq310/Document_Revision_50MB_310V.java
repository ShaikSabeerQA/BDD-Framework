package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Document_Revision_50MB_310V extends ActionEngine {

	String ExcelPath = "./TestData310/Document_Revision_Flow_50MBPDF_Testdata.xlsx";

	String ExcelPathImportFlow = "./TestData310/ImportRegistrationAndApprovalPlane.xlsx";

	public Document_Revision_50MB_310V() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

//	// -----Import Registration Initiation----- //
//
//	String sheet1 = "Import_Registration_App_Audit";
//
//	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPathImportFlow, sheet1);
//
//	@DataProvider(name = "Import_Registartion_initiation")
//	public Object[][] getImportRegistration() throws Exception {
//
//		Object[][] obj = new Object[excel1.getRowCount()][1];
//		for (int i = 1; i <= excel1.getRowCount(); i++) {
//			HashMap<String, String> testData = excel1.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 1, dataProvider = "Import_Registartion_initiation", enabled = true)
//	public void importRegistration(HashMap<String, String> testData) throws IOException {
//
//		spark.config().setReportName(
//				"End To End Execution -" + ConfigsReader.getPropValue("VerifyingDocumentRevisionFlowTillPrint310"));
//
//		test = extent.createTest("importRegistration").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "importRegistration");
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));
//
//		plantSelection.plant1();
//
//		importRegAndApproval_Plane.ImportRegistrationPlane(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
//	// -----Import Registration Initiation Approval----- //
//
//	String sheet2 = "Import_Registration_App_Audit";
//
//	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPathImportFlow, sheet2);
//
//	@DataProvider(name = "Import_Registartion_Approval")
//	public Object[][] getImportRegistrationApproval() throws Exception {
//
//		Object[][] obj = new Object[excel2.getRowCount()][1];
//		for (int i = 1; i <= excel2.getRowCount(); i++) {
//			HashMap<String, String> testData = excel2.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}
//
//	@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
//	public void ImportApproval(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("ImportApproval")
//
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//
//				.assignCategory(CommonStrings.TestCaseName.getValue() + "ImportApproval");
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		plantSelection.plant1();
//
//		importRegAndApproval_Plane.importApprovalPlane(testData);
//
//		Docsloginpage.docsiqlogout();
//	}
//
	String sheet3 = "DocumentRevision_PRInitiation";

	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "MassUpload_DocumentRevision_PreparationRequest_Initiation")

	public Object[][] getDPdocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// -----Preparation Request Registration Revision----- //

	@Test(priority = 3, dataProvider = "MassUpload_DocumentRevision_PreparationRequest_Initiation", enabled = true)
	public void MassUploaddocumentrivision_PreparationRequestRegistraionInitiation(HashMap<String, String> testData)
			throws Exception {

		spark.config().setReportName("End To End Execution -"
				+ ConfigsReader.getPropValue("Verifying50MBPDFDocumentRevisionFlowTillPrint310"));

		test = extent.createTest("MassUpload_DocumentRevision_PreparationRequest_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_PreparationRequest_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		preparationRequestFlow_50MB_RevisionFlow
				.Massuploaddoc_Revision_DocPreparationRequest_Registration_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Preparation Request Registration Approval----- //

	String sheet4 = "DocumentRevision_PRApproval";

	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "MassUpload_Documentrevision_PreparationRequest_Approval")
	public Object[][] MassuploadRevision_Preparationrequest_Approval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "MassUpload_Documentrevision_PreparationRequest_Approval", enabled = true)
	public void MassUploaddocumentrivision_PreparationRequestRegistraionInitiationApproval(
			HashMap<String, String> testData) {

		test = extent.createTest("MassUpload_Documentrevision_PreparationRequest_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_Documentrevision_PreparationRequest_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		preparationRequestFlow_50MB_RevisionFlow.Massuploaddoc_Revision_DocPreparationRequest_Approval_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Document Revision Preparation Registration Initiation----- //

	String sheet5 = "DocumentRevision_PreparationIni";

	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "MassUpload_DocumentRevision_Preparation_Registration")
	public Object[][] MassuploadRevision_Preparation_Regsitration() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "MassUpload_DocumentRevision_Preparation_Registration", enabled = true)
	public void MassUploaddocumentrivision_PreparationRegistrationInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_Preparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_Preparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		preparationFlow_50MB_RevisionFlow.Massuploaddoc_RevisiondocumentPreparationRegistration_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Document Revision Preparation Registration Approval----- //
	String sheet6 = "DocumentRevision_PreparationApp";

	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "MassUpload_DocumentRevision_Preparation_RegistrationApproval")
	public Object[][] MassuploadRevision_Preparation_RegsitrationApproval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "MassUpload_DocumentRevision_Preparation_RegistrationApproval", enabled = true)
	public void MassUploaddocumentrivision_PreparationRegistraionApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_Preparation_RegistrationApproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_Preparation_RegistrationApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		preparationFlow_50MB_RevisionFlow.Massuploaddoc_RevisiondocumentPreparationRegistration_Approval(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Document Revision Publish Registration Initiation----- //
	String sheet7 = "DocumentRevision_Publish_Initia";

	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "MassUpload_DocumentRevision_Publish_Registration_Initiation")
	public Object[][] MassuploadRevision_Publish_Regsitration() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "MassUpload_DocumentRevision_Publish_Registration_Initiation", enabled = true)
	public void MassUploaddocumentrivision_PublishRegistraionInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_Publish_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_Publish_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		publishFlow_50MB_RevisionFlow.Massuploaddoc_Revision_documentPublishInitiation(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Document Revision Publish Registration Approval----- //
	String sheet8 = "DocumentRevision_Publish_Approv";

	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "MassUpload_DocumentRevision_Publish_Registration_Approval")
	public Object[][] MassUpload_DocumentRevision_Publish_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "MassUpload_DocumentRevision_Publish_Registration_Approval", enabled = true)
	public void MassUploaddocumentrivision_PublishRegistraionApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_Publish_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_Publish_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		publishFlow_50MB_RevisionFlow.Massuploaddoc_Revision_publishApproval(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Complete Audit Trails

	String sheet9 = "Mass_CompleteAuditTrails";

	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "CompleteAuditTrails")
	public Object[][] MassUpload_Complete_Audit_Trails() throws Exception {

		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// -----Document Correction Complete Audit Trails----- //

	@Test(priority = 9, dataProvider = "CompleteAuditTrails", enabled = true)
	public void documentcorrection_CompleteAudit(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("CompleteAuditTrails").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "CompleteAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		completeAuditTrailsFlow_50MB_RevisionFlow.Massupload_310Version_CompleteAuditTrails(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Document Revision Print Request Registration Initiation----- //

	String sheet10 = "PrintRequest_Reg_Initiation";

	ExcelUtilUpdated excel10 = new ExcelUtilUpdated(ExcelPath, sheet10);

	@DataProvider(name = "MassUpload_DocumentRevision_PrintRequest_Registration_Initiation")
	public Object[][] MassUpload_DocumentRevision_PrintRequest_Registration_Initiation() throws Exception {

		Object[][] obj = new Object[excel10.getRowCount()][1];
		for (int i = 1; i <= excel10.getRowCount(); i++) {
			HashMap<String, String> testData = excel10.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 10, dataProvider = "MassUpload_DocumentRevision_PrintRequest_Registration_Initiation", enabled = true)
	public void MassUploaddocumentrivision_PrintRequestRegistraionInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_PrintRequest_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_PrintRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		printrequestFlow_50MB_RevisionFlow.Massuploaddoc_Revision_PrintRequestRegistrationInitiation_310(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Document Revision Print Request Registration Approval----- //

	String sheet11 = "PrintRequest_Reg_Approval";

	ExcelUtilUpdated excel11 = new ExcelUtilUpdated(ExcelPath, sheet11);

	@DataProvider(name = "MassUpload_DocumentRevision_PrintRequest_Registration_Approval")
	public Object[][] MassUpload_DocumentRevision_PrintRequest_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel11.getRowCount()][1];
		for (int i = 1; i <= excel11.getRowCount(); i++) {
			HashMap<String, String> testData = excel11.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 11, dataProvider = "MassUpload_DocumentRevision_PrintRequest_Registration_Approval", enabled = true)
	public void MassUploaddocumentrivision_PrintRequestRegistraionApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_PrintRequest_Registration_Approval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_PrintRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		printrequestFlow_50MB_RevisionFlow.Massuploaddoc_Revision_PrintRequestRegistrationApproval310(testData);

		Docsloginpage.docsiqlogout();
	}

	// -----Document Revision Print
	String sheet12 = "Document_Print";

	ExcelUtilUpdated excel12 = new ExcelUtilUpdated(ExcelPath, sheet12);

	@DataProvider(name = "MassUpload_DocumentRevision_DocumentPrint")
	public Object[][] MassUpload_DocumentRevision_DocumentPrint() throws Exception {

		Object[][] obj = new Object[excel12.getRowCount()][1];
		for (int i = 1; i <= excel12.getRowCount(); i++) {
			HashMap<String, String> testData = excel12.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 12, dataProvider = "MassUpload_DocumentRevision_DocumentPrint", enabled = true)
	public void MassUploaddocumentrivision_DocumentPrint(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_DocumentPrint")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentRevision_DocumentPrint");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		printrequestFlow_50MB_RevisionFlow.Massuploaddoc_Revision_DocumentPrint_310(testData);

		Docsloginpage.docsiqlogout();
	}
}
