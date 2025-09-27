package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class VerificationOfUploadDocumentAtADCRFlow_TC extends ActionEngine {

	String ExcelPath = "./TestData310/AssociateDocumentChangeRequestflow_ADCR.xlsx";

	public VerificationOfUploadDocumentAtADCRFlow_TC() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	// Import Registration Initiation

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
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Import_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.ImportRegistration_Initiation_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Registration Initiation Approval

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

		test = extent.createTest("Import_Registration_Approval").assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newImportRegistration_Apprval_AuditTrails.import_Approval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Registration Initiation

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

	@Test(priority = 3, dataProvider = "AssociateDocumentChangeRequestRegistration", enabled = true)
	public void associateDocumentchangeRequestRegistrationInitiation(HashMap<String, String> testData) {

		test = extent.createTest("associateDocumentchangeRequestRegistrationInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "associateDocumentchangeRequestRegistrationInitiation");
		TimeUtil.longwait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		ADCR_RegistrationInitiation.AssociateDocChangeRequest(testData);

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

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associatedocumentRegistraionApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		ADCR_RegistrationApproval310.associateDocumentChangeRequestApproval(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 5, enabled = true)
	public void associateDocumentRegistraionAuditTrails() {

		test = extent.createTest("associateDocumentRegistraionAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentRegistraionAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		ADCR_RegistrationApproval310.ADCR_Audit_Trails();

		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Preparation request
	String sheet6 = "ADCR_AssociatePrepReq";
	ExcelUtilUpdated excel6 = new ExcelUtilUpdated(ExcelPath, sheet6);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePrepReqInitiation")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePRInitiation() throws Exception {

		Object[][] obj = new Object[excel6.getRowCount()][1];
		for (int i = 1; i <= excel6.getRowCount(); i++) {
			HashMap<String, String> testData = excel6.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 6, dataProvider = "AssociateDocumentChangeRequestAnnexurePrepReqInitiation", enabled = true)
	public void associateDocumentPreparationRequestAndPrepRegInitiation(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("associateDocumentPreparationRequestInitiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory(
						CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationRequestInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		ADCRAssociateDocPRInitiation.associateDocumentchangeRequestPreparationRequest(testData);

		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Preparation Approval
	String sheet7 = "ADCRAssoPrepApproval";
	ExcelUtilUpdated excel7 = new ExcelUtilUpdated(ExcelPath, sheet7);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePrepRegApproval")
	public Object[][] testAssociateDocumentChangeRequestAnnexurePrepRegApproval() throws Exception {

		Object[][] obj = new Object[excel7.getRowCount()][1];
		for (int i = 1; i <= excel7.getRowCount(); i++) {
			HashMap<String, String> testData = excel7.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 7, dataProvider = "AssociateDocumentChangeRequestAnnexurePrepRegApproval", enabled = true)
	public void associateDocumentPreparationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("associateDocumentPreparationApproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPreparationApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		ADCRAssociateDocPRApproval.ADCR_preparationApproval(testData);

		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Publish Initiation

	String sheet8 = "ADCR_PublishInitiation";
	ExcelUtilUpdated excel8 = new ExcelUtilUpdated(ExcelPath, sheet8);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePublishinitiation")

	public Object[][] testAssociateDocumentChangeRequestAnnexurePublishinitiation() throws Exception {

		Object[][] obj = new Object[excel8.getRowCount()][1];
		for (int i = 1; i <= excel8.getRowCount(); i++) {
			HashMap<String, String> testData = excel8.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 8, dataProvider = "AssociateDocumentChangeRequestAnnexurePublishinitiation", enabled = true)
	public void associateDocumentPublishInitiation(HashMap<String, String> tesData) throws Throwable {

		test = extent.createTest("associateDocumentPublishInitiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		ADCR_AssociateDoc_PublishInitiationApproval_310.ADCR_PublishInitiation(tesData);

		Docsloginpage.docsiqlogout();
	}

	// Associate Document Change Request Annexure Publish Approval
	String sheet9 = "ADCR_PublishApproval";

	ExcelUtilUpdated excel9 = new ExcelUtilUpdated(ExcelPath, sheet9);

	@DataProvider(name = "AssociateDocumentChangeRequestAnnexurePublishApproval")
	public Object[][] testAssociateDocumentChangeRequestAnnexurePublishApproval() throws Exception {

		Object[][] obj = new Object[excel9.getRowCount()][1];
		for (int i = 1; i <= excel9.getRowCount(); i++) {
			HashMap<String, String> testData = excel9.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 9, dataProvider = "AssociateDocumentChangeRequestAnnexurePublishApproval", enabled = true)
	public void associateDocumentPublishApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("associateDocumentPublishApproval")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory(CommonStrings.TestCaseName.getValue() + "associateDocumentPublishApproval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		ADCR_AssociateDoc_PublishInitiationApproval_310.ADCR_AssociateDoc_PublishApproval(testData);

		Docsloginpage.docsiqlogout();
	}
}
