package com.Automation.Testcases.epiq320;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class VerificationOfUpload100MBDocumentAtADCRFlow_TC extends ActionEngine {

	String ExcelPath = "./TestData320/Upload100mbAssociateDocumentChangeRequestflow.xlsx";

	public VerificationOfUpload100MBDocumentAtADCRFlow_TC() {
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
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

//			test.createNode("ImportRegistartioninitiation").pass("ImportRegistartioninitiation Pass Test");

		ImportRegistration.RegistrationImport(testData);
		Docsloginpage.docsiqlogout();
	}
//			Import Registration Initiation Approval

	@Test(priority = 2, dataProvider = "Import_Registartion_Approval", enabled = true)
	public void Importapproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

//			test.createNode("ImportRegistartionApproval").pass("ImportRegistartionApproval Pass Test");

		ImportRegistrationApproval.import_Approval(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet3 = "ADCR_Registration";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "AssociateDocumentChangeRequestRegistration")

	public Object[][] testAssociateDocumentChangeRequestRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// Associate Document Change Request Registration Initiation

	@Test(priority = 3, dataProvider = "AssociateDocumentChangeRequestRegistration", enabled = true)
	public void associateDocumentchangeRequestRegistrationInitiation(HashMap<String, String> testData) {
		test = extent.createTest("associateDocumentchangeRequestRegistrationInitiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SSD"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "associateDocumentchangeRequestRegistrationInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		upload100mbADCR_Registration.associateDocChangeRequest(testData);

		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Registration Approval

	String sheet4 = "ADCR_Approval";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "AssociateDocumentChangeRequestRegistrationApproval")

	public Object[][] testAssociateDocumentChangeRequestRegistrationApproval() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "AssociateDocumentChangeRequestRegistrationApproval", enabled = true)
	public void associatedocumentRegistraionApproval(HashMap<String, String> testData) {

		test = extent.createTest("associatedocumentRegistraionApproval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associatedocumentRegistraionApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();
		upload100mbADCR_Approval.associateDocumentChangeRequestApproval(testData);
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 5, enabled = false)
	public void associateDocumentRegistraionAuditTrails() {

		test = extent.createTest("associateDocumentRegistraionAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentRegistraionAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		upload100mbADCR_Approval.adcrAuditTrails();
		Docsloginpage.docsiqlogout();

		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Preparation request
	String sheet5 = "ADCR_AssociatePrepReq";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePrepReqInitiation")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePRInitiation() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "AssociateDocumentChangeRequestAnnexurePrepReqInitiation", enabled = true)
	public void associateDocumentPreparationRequestAndPrepRegInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("associateDocumentPreparationRequestInitiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SSD"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationRequestInitiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();
		upload100mbADCR_PRInitiation.associateDocumentchangeRequestPreparationRequest(testData);
		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Preparation Approval
	String sheet6 = "ADCRAssoPrepApproval";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePrepRegApproval")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePrepRegApproval() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "AssociateDocumentChangeRequestAnnexurePrepRegApproval", enabled = true)

	public void associateDocumentPreparationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("associateDocumentPreparationApproval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationApproval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();
		upload100mbADCR_PRApproval.aDCRpreparationApproval(testData);

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Publish Initiation

	String sheet7 = "ADCR_PublishInitiation";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePublishinitiation")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePublishinitiation() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "AssociateDocumentChangeRequestAnnexurePublishinitiation", enabled = false)
	public void associateDocumentPublishInitiation(HashMap<String, String> tesData) throws Throwable {
		test = extent.createTest("associateDocumentPublishInitiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishInitiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		upload100mbADCR_AssociateDoc_PublishInitiationApproval.ADCR_PublishInitiation(tesData);

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Publish Approval

	String sheet8 = "ADCR_PublishApproval";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePublishApproval")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePublishApproval() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "AssociateDocumentChangeRequestAnnexurePublishApproval", enabled = false)
	public void associateDocumentPublishApproval(HashMap<String, String> testData) throws Throwable {
//		String docUniqCode, String docTitle, String approved

		test = extent.createTest("associateDocumentPublishApproval")

				.assignAuthor(ConfigsReader.getPropValue("320ApproverId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishApproval");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));

		plantSelection.plant1_320();

		upload100mbADCR_AssociateDoc_PublishInitiationApproval.ADCR_AssociateDoc_PublishApproval(testData);

		Docsloginpage.docsiqlogout();

	}

	// Associate Document Change Request Annexure Complete Audit Trails

	String sheet9 = "ComplateAuditTrails";
	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexureCompleteAduitTrails")

	public Object[][] testAssociateDocumentChangeRequestAnnexureCompleteAduitTrails() throws Exception {

		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 10, dataProvider = "AssociateDocumentChangeRequestAnnexureCompleteAduitTrails", enabled = false)
	public void associatedocumentCompleteAuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Associate_Document_Complete_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Associate_Document_Complete_AuditTrails");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

//		ADCR_CompleteAuditTrails.ADCRCompleteAuditTrails(testData);
		upload100mbADCR_CompleteAuditTrails.ADCRCompleteAuditTrails(testData);

		Docsloginpage.docsiqlogout();
	}

}
