package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class MassUpload_Document_Revision_320V extends ActionEngine {
	String ExcelPath = "./TestData310/MassuploadDocument_Revision_Flow_Testdata.xlsx";

	public MassUpload_Document_Revision_320V() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	String sheet1 = "DocumentRevision_PRInitiation";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "MassUpload_DocumentRevision_PreparationRequest_Initiation")

	public Object[][] getDPdocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	String sheet2 = "DocumentRevision_PRApproval";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "MassUpload_Documentrevision_PreparationRequest_Approval")

	public Object[][] MassuploadRevision_Preparationrequest_Approval() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// ........................... Preparation Request Registration Revision
	// .................................................................//
	@Test(priority = 1, dataProvider = "MassUpload_DocumentRevision_PreparationRequest_Initiation", enabled = true)
	public void MassUploaddocumentrivision_PreparationRequestRegistraionInitiation(HashMap<String, String> testData)
			throws Exception {

//			String documentType,
//			String description, String product, String genricName, String chngControlNum, String uploadFileText,
//			String uploadText, String findRepositorySection, String findRepositorySectionTitle,
//			String findExistingVersionDocumentUCode, String findExistingVersionDocumenttitle

		test = extent.createTest("MassUpload_DocumentRevision_PreparationRequest_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_PreparationRequest_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_Revision_PRRequest_Registration_Approval_320Version
				.Massuploaddoc_Revision_DocPreparationRequest_Registration(testData);
		Docsloginpage.docsiqlogout();
	}
	// ................................... Preparation Request Registration Approval
	// ..................................................................................

	@Test(priority = 2, dataProvider = "MassUpload_Documentrevision_PreparationRequest_Approval", enabled = true)
	public void MassUploaddocumentrivision_PreparationRequestRegistraionInitiationApproval(
			HashMap<String, String> testData) {

		test = extent.createTest("MassUpload_Documentrevision_PreparationRequest_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_Documentrevision_PreparationRequest_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_Revision_PRRequest_Registration_Approval_320Version
				.Massuploaddoc_Revision_DocPreparationRequest_Approval(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Revision Preparation Registration Initiation

	String sheet3 = "DocumentRevision_PreparationIni";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "MassUpload_DocumentRevision_Preparation_Registration")

	public Object[][] MassuploadRevision_Preparation_Regsitration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "MassUpload_DocumentRevision_Preparation_Registration", enabled = true)
	public void MassUploaddocumentrivision_PreparationRegistraionInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_Preparation_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_Preparation_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_Revision_DocPreparation_Registration_Approval_320Version
				.Massuploaddoc_RevisiondocumentPreparationRegistration(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Revision Preparation Registration Approval
	String sheet4 = "DocumentRevision_PreparationApp";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "MassUpload_DocumentRevision_Preparation_RegistrationApproval")

	public Object[][] MassuploadRevision_Preparation_RegsitrationApproval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "MassUpload_DocumentRevision_Preparation_RegistrationApproval", enabled = true)
	public void MassUploaddocumentrivision_PreparationRegistraionApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_Preparation_RegistrationApproval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_Preparation_RegistrationApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_Revision_DocPreparation_Registration_Approval_320Version
				.Massuploaddoc_RevisiondocumentPreparationRegistration_Approval(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Revision Publish Registration Initiation
	String sheet5 = "DocumentRevision_Publish_Initia";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "MassUpload_DocumentRevision_Publish_Registration_Initiation")

	public Object[][] MassuploadRevision_Publish_Regsitration() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "MassUpload_DocumentRevision_Publish_Registration_Initiation", enabled = true)
	public void MassUploaddocumentrivision_PublishRegistraionInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_Publish_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_Publish_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_RevisiondocumentPublishRegistration_Initiation_Approval_320Version
				.Massuploaddoc_Revision_documentPublishInitiation(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Revision Publish Registration Approval
	String sheet6 = "DocumentRevision_Publish_Approv";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "MassUpload_DocumentRevision_Publish_Registration_Approval")

	public Object[][] MassUpload_DocumentRevision_Publish_Registration_Approval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "MassUpload_DocumentRevision_Publish_Registration_Approval", enabled = true)
	public void MassUploaddocumentrivision_PublishRegistraionApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_Publish_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_Publish_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_RevisiondocumentPublishRegistration_Initiation_Approval_320Version
				.Massuploaddoc_Revision_publishApproval(testData);
		Docsloginpage.docsiqlogout();
	}

	// Complete Audit Trails

	String sheet7 = "Mass_CompleteAuditTrails";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "CompleteAuditTrails")

	public Object[][] MassUpload_Complete_Audit_Trails() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Document Correction Complete Audit Trails

	@Test(priority = 7, dataProvider = "CompleteAuditTrails", enabled = true)
	public void documentcorrection_CompleteAudit(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("CompleteAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "CompleteAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));

		plantSelection.plant1();

		Complete_Audit_Trails_MassUpload_320Version.Massupload_320Version_CompleteAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Revision Print Request Registration Initiation

	String sheet8 = "PrintRequest_Reg_Initiation";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "MassUpload_DocumentRevision_PrintRequest_Registration_Initiation")

	public Object[][] MassUpload_DocumentRevision_PrintRequest_Registration_Initiation() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "MassUpload_DocumentRevision_PrintRequest_Registration_Initiation", enabled = true)
	public void MassUploaddocumentrivision_PrintRequestRegistraionInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_PrintRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_PrintRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_RevisiondocumentPrintRequestRegistration_Initiation_Approval_Print_320Version
				.Massuploaddoc_Revision_PrintRequestRegistrationInitiation_320(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Revision Print Request Registration Approval

	String sheet9 = "PrintRequest_Reg_Approval";
	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "MassUpload_DocumentRevision_PrintRequest_Registration_Apprpoval")

	public Object[][] MassUpload_DocumentRevision_PrintRequest_Registration_Apprpoval() throws Exception {

		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "MassUpload_DocumentRevision_PrintRequest_Registration_Apprpoval", enabled = true)
	public void MassUploaddocumentrivision_PrintRequestRegistraionApproval(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_PrintRequest_Registration_Apprpoval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "MassUpload_DocumentRevision_PrintRequest_Registration_Apprpoval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_RevisiondocumentPrintRequestRegistration_Initiation_Approval_Print_320Version
				.Massuploaddoc_Revision_PrintRequestRegistrationApproval320(testData);

		Docsloginpage.docsiqlogout();
	}

	// Document Revision Print
	String sheet10 = "Document_Print";
	ExcelUtilUpdated excel10 = new ExcelUtilUpdated(ExcelPath, sheet10);

	@DataProvider(name = "MassUpload_DocumentRevision_DocumentPrint")

	public Object[][] MassUpload_DocumentRevision_DocumentPrint() throws Exception {

		Object[][] obj = new Object[excel10.getRowCount()][1];
		for (int i = 1; i <= excel10.getRowCount(); i++) {
			HashMap<String, String> testData = excel10.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 10, dataProvider = "MassUpload_DocumentRevision_DocumentPrint", enabled = true)
	public void MassUploaddocumentrivision_DocumentPrint(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("MassUpload_DocumentRevision_DocumentPrint")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId_YD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentRevision_DocumentPrint");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));

		plantSelection.plant1();

		Massuploaddoc_RevisiondocumentPrintRequestRegistration_Initiation_Approval_Print_320Version
				.Massuploaddoc_Revision_DocumentPrint_320(testData);
		Docsloginpage.docsiqlogout();
	}

}
