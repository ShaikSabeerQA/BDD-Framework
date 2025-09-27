package com.Automation.Testcases.epiq320;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Upload_100MB_document_at_correction_flow_320V extends ActionEngine {

	String ExcelPath = "./TestData320/PublishDocument_Preparation_Request(Revision cycle with imported document)_with_Audit_Trails_Print_TestData.xlsx";

	public Upload_100MB_document_at_correction_flow_320V() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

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

	// Import Registration Initiation

	@Test(priority = 1, dataProvider = "Import_Registartion_Initiation", enabled = true)
	public void importRegistraion(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

//				test.createNode("ImportRegistartioninitiation").pass("ImportRegistartioninitiation Pass Test");

		ImportRegistration.RegistrationImport(testData);
		Docsloginpage.docsiqlogout();

	}

	// Import Registration Initiation Approval

	@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
	public void Importapproval(HashMap<String, String> testData) throws Throwable {
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Import_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

//				test.createNode("ImportRegistartionApproval").pass("ImportRegistartionApproval Pass Test");

		ImportRegistrationApproval.import_Approval(testData);

		Docsloginpage.docsiqlogout();
	}


	String sheet4 = "DocumentRevision_PRInitiation";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "DocumentRevision_PreparationRequest_Initiation")

	public Object[][] getDocumentRevision_PreparationRequest_Initiation() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	String sheet5 = "DocumentRevision_PRApproval";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "Documentrevision_PreparationRequest_Approval")

	public Object[][] getDocumentrevision_PreparationRequest_Approval() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	// Import Audit Trails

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

	@Test(priority = 3, dataProvider = "ImportAuditTrails", enabled = false)

	public void importaudittrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Audit_Trails")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Audit_Trails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

//		test.createNode("ImportAuditTrails").pass("ImportAuditTrails Pass Test");

		importauditrails.import_audittrials(testData);

		Docsloginpage.docsiqlogout();
	}

//........................... Preparation Request Registration Revision .................................................................//
	@Test(priority = 4, dataProvider = "DocumentRevision_PreparationRequest_Initiation", enabled = true)
	public void Document_PreparationRequestRegistraionInitiation(String documentType, String description,
			String product, String genricName, String chngControlNum, String uploadFileText, String uploadText,
			String findRepositorySection, String findRepositorySectionTitle, String findExistingVersionDocumentUCode,
			String findExistingVersionDocumenttitle) throws Exception {

		test = extent.createTest("DocumentRevision_PreparationRequest_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PreparationRequest_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		DocumentCorrection_PreparationANDApproval_320version.DocPreparationRequest_Doc_Correction320(
				documentType, product, genricName, chngControlNum, uploadFileText, uploadText, findRepositorySection, findRepositorySectionTitle, findExistingVersionDocumentUCode, findExistingVersionDocumenttitle);
		Docsloginpage.docsiqlogout();
	}
//................................... Preparation Request Registration Approval ..................................................................................	


	@Test(priority = 5, dataProvider = "Documentrevision_PreparationRequest_Approval", enabled = true)
	public void Document_PreparationRequestRegistraionInitiationApproval(String docUniqCode, String docTitle,
			String approved) {

		test = extent.createTest("DocumentRevision_PreparationRequest_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue()
						+ "DocumentRevision_PreparationRequest_Registration_Approval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		DocumentCorrection_PreparationANDApproval_320version.doccorrection_docPrepReqApproval320(docUniqCode, docTitle, approved);
		Docsloginpage.docsiqlogout();
	}

	// Document Revision Preparation Registration Initiation
		String sheet6 = "DocumentRevision_PreparationIni";
		ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

		@DataProvider(name = "DocumentRevision_Preparation_Registration")

		public Object[][] getDocumentRevision_Preparation_Registrationl() throws Exception {

			Object[][] obj = new Object[excel6.getRowCount()][1];
			for (int i = 1; i <= excel6.getRowCount(); i++) {
				HashMap<String, String> testData = excel6.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}

		@Test(priority = 6, dataProvider = "DocumentRevision_Preparation_Registration", enabled = true)
		public void documentrevision_PreparationRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

			test = extent.createTest("DocumentcRevision_Preparation_Registration_Initiation")

					.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

					.assignCategory(CommonStrings.TestCaseName.getValue()
							+ "DocumentcRevision_Preparation_Registration_Initiation");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

			plantSelection.plant1_320();

			PreparationRegistration_Approval_320Version.documentPreparationRegi_RevisionFlow(testData);

			Docsloginpage.docsiqlogout();
		}

		// Document Revision Preparation Registration Approval

		String sheet7 = "DocumentRevision_PreparationApp";
		ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

		@DataProvider(name = "DocumentRevision_Preparation_RegistrationApproval")

		public Object[][] getDocumentRevision_Preparation_RegistrationApproval() throws Exception {

			Object[][] obj = new Object[excel7.getRowCount()][1];
			for (int i = 1; i <= excel7.getRowCount(); i++) {
				HashMap<String, String> testData = excel7.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}

		@Test(priority = 7, dataProvider = "DocumentRevision_Preparation_RegistrationApproval", enabled = true)
		public void documentrevision_PreparationRegistraionApproval(HashMap<String, String> testData)
				throws Throwable {

			test = extent.createTest("DocumentcRevision_Preparation_Registration_Approval")

					.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

					.assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentcRevision_Preparation_Registration_Approval");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

			plantSelection.plant1_320();

			PreparationRegistration_Approval_320Version.Revision_preparationApproval(testData);

			Docsloginpage.docsiqlogout();
		}

		// Document Revision Publish Registration Initiation

		String sheet8 = "DocumentRevision_Publish_Initia";
		ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

		@DataProvider(name = "DocumentRevision_Publish_Registration_Initiation")

		public Object[][] getDocumentRevision_Publish_Registration_Initiation() throws Exception {

			Object[][] obj = new Object[excel8.getRowCount()][1];
			for (int i = 1; i <= excel8.getRowCount(); i++) {
				HashMap<String, String> testData = excel8.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}

		@Test(priority = 8, dataProvider = "DocumentRevision_Publish_Registration_Initiation", enabled = true)
		public void documentrevision_PublishRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

			test = extent.createTest("DocumentRevision_Publish_Registration_Initiation")

					.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

					.assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentRevision_Publish_Registration_Initiation");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

			plantSelection.plant1_320();

			PublishRegistration_Approval_320Version.Revision_documentPublishInitiation(testData);

			Docsloginpage.docsiqlogout();
		}

		// Document Revision Publish Registration Approval

		String sheet9 = "DocumentRevision_Publish_Approv";
		ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

		@DataProvider(name = "DocumentRevision_Publish_Registration_Approval")

		public Object[][] getDocumentRevision_Publish_Registration_Approval() throws Exception {

			Object[][] obj = new Object[excel9.getRowCount()][1];
			for (int i = 1; i <= excel9.getRowCount(); i++) {
				HashMap<String, String> testData = excel9.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}

		@Test(priority = 9, dataProvider = "DocumentRevision_Publish_Registration_Approval", enabled = true)
		public void documentrevision_PublishRegistraionApproval(HashMap<String, String> testData)
				throws Throwable {

			test = extent.createTest("DocumentRevision_Publish_Registration_Approval")

					.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

					.assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentRevision_Publish_Registration_Approval");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

			plantSelection.plant1_320();

			PublishRegistration_Approval_320Version.RevisionDocument_publishApproval(testData);
			Docsloginpage.docsiqlogout();
		}

		// Document Revision Print Request Registration Initiation

		String sheet10 = "PrintRequest_Reg_Initiation";
		ExcelUtilUpdated excel10 = new ExcelUtilUpdated(ExcelPath, sheet10);

		@DataProvider(name = "DocumentRevision_PrintRequest_Registration_Initiation")

		public Object[][] getDocumentRevision_PrintRequest_Registration_Initiation() throws Exception {

			Object[][] obj = new Object[excel10.getRowCount()][1];
			for (int i = 1; i <= excel10.getRowCount(); i++) {
				HashMap<String, String> testData = excel10.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}
		@Test(priority = 10, dataProvider = "DocumentRevision_PrintRequest_Registration_Initiation", enabled = true)
		public void documentrevision_PrintRequestRegistraionInitiation(HashMap<String, String> testData) throws Throwable {

			test = extent.createTest("DocumentRevision_PrintRequest_Registration_Initiation")

					.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

					.assignCategory(CommonStrings.TestCaseName.getValue()
							+ "DocumentRevision_PrintRequest_Registration_Initiation");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

			plantSelection.plant1_320();

			PrintRequest_RegistrationInitiation_Approval_Print_320Version.PrintRequestRegistrationInitiation_320(testData);

			Docsloginpage.docsiqlogout();
		}

		// Document Revision Print Request Registration Approval
		String sheet11 = "PrintRequest_Reg_Approval";
		ExcelUtilUpdated excel11 = new ExcelUtilUpdated(ExcelPath, sheet11);

		@DataProvider(name = "DocumentRevision_PrintRequest_Registration_Apprpoval")

		public Object[][] getDocumentRevision_PrintRequest_Registration_Apprpoval() throws Exception {

			Object[][] obj = new Object[excel11.getRowCount()][1];
			for (int i = 1; i <= excel11.getRowCount(); i++) {
				HashMap<String, String> testData = excel11.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}

		@Test(priority = 11, dataProvider = "DocumentRevision_PrintRequest_Registration_Apprpoval", enabled = true)
		public void documentrevision_PrintRequestRegistraionApproval(HashMap<String, String> testData)
				throws Throwable {

			test = extent.createTest("DocumentRevision_PrintRequest_Registration_Approval")

					.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

					.assignCategory(
							CommonStrings.TestCaseName.getValue() + "DocumentRevision_PrintRequest_Registration_Approval");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

			plantSelection.plant1_320();

			PrintRequest_RegistrationInitiation_Approval_Print_320Version.PrintRequestRegistrationApproval320(testData);

			Docsloginpage.docsiqlogout();
		}

		// Document Revision Print Request Registration Approval

		String sheet12 = "Document_Print";
		ExcelUtilUpdated excel12 = new ExcelUtilUpdated(ExcelPath, sheet12);

		@DataProvider(name = "DocumentRevision_DocumentPrint")

		public Object[][] getDocumentRevision_DocumentPrint() throws Exception {

			Object[][] obj = new Object[excel12.getRowCount()][1];
			for (int i = 1; i <= excel12.getRowCount(); i++) {
				HashMap<String, String> testData = excel12.getTestDataInMap(i);
				obj[i - 1][0] = testData;
			}
			return obj;
		}
		@Test(priority = 12, dataProvider = "DocumentRevision_DocumentPrint", enabled = true)
		public void documentrevision_DocumentPrint(HashMap<String, String> testData)
				throws Throwable {

			test = extent.createTest("DocumentRevision_DocumentPrint")

					.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

					.assignCategory(CommonStrings.TestCaseName.getValue() + "DocumentRevision_DocumentPrint");

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
					ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

			plantSelection.plant1_320();

			PrintRequest_RegistrationInitiation_Approval_Print_320Version.DocumentPrint_320(testData);
			Docsloginpage.docsiqlogout();
		}

}
