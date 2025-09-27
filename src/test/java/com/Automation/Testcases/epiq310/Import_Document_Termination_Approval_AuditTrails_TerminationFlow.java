package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Import_Document_Termination_Approval_AuditTrails_TerminationFlow extends ActionEngine {

	String ExcelPath = "./TestData310/ImportDocumentTerminationApprovalandAudit TrailsTerminationFlow.xlsx";

	public Import_Document_Termination_Approval_AuditTrails_TerminationFlow() {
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
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Import_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();



		Import_Registration_Approval_Audit_Trails_DocumentTermination_version.ImportRegistration_Initiation_310V_termination(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Registration Initiation Approval

	@Test(priority = 2, dataProvider = "Import_Registartion_initiation", enabled = true)
	public void Importapproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Registration_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Registration_Apprpval");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();


		Import_Registration_Approval_Audit_Trails_DocumentTermination_version.import_Approval_310V_termination(testData);

		Docsloginpage.docsiqlogout();
	}
	// Import Document Termination Registration Initiation
	

		
	@Test(priority = 3, dataProvider = "Import_Registartion_initiation", enabled = true)
	public void Import_Termination_Registration(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Termination_Registartion_initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Termination_Registartion_initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImportTermination_Reg_Approval_Audit_310Version.Import_TerminationRegistration_310V(testData);
		Docsloginpage.docsiqlogout();
	}

	// Import Document  Termination Registration Approval


	
	@Test(priority = 4, dataProvider = "Import_Registartion_initiation", enabled = true)
	public void Import_Termination_RegistrationApproval(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Import_Termination_Registartion_Approval")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Termination_Registartion_initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		newImportTermination_Reg_Approval_Audit_310Version.Import_TerminationApproval_310V(testData);

		Docsloginpage.docsiqlogout();
	}

	// Import Document  Termination Audit Trails

	
	@Test(priority = 5, dataProvider = "Import_Registartion_initiation", enabled = true)
	public void Import_TerminationAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		test = extent.createTest("Import_Termination_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Import_Termination_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImportTermination_Reg_Approval_Audit_310Version.ImportTerminationAuditTrials_310V(testData);
		Docsloginpage.docsiqlogout();
	}

	// Document Preparation Request



	@Test(priority = 6, dataProvider = "Import_Registartion_initiation", enabled = true)
	public void document_PreparationRequestRegistraionInitiation(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("Document_Preparation_Request_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("Document_Preparation_Request_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		newImportTermination_Reg_Approval_Audit_310Version.document_preparation_Request_Registration_310(testData);

		Docsloginpage.docsiqlogout();

	}

}
