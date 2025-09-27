package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V extends ActionEngine {

	String ExcelPath = "./TestData320/RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V_TestData.xlsx";

	public RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	ExcelUtilUpdated excel = new ExcelUtilUpdated(ExcelPath, "Review Approval Workflow Reg");

	@DataProvider(name = "Review Approval Workflow Registration")

	public Object[][] testDataReviewApprovalRegistrationFlow() throws Exception {

		Object[][] obj = new Object[excel.getRowCount()][1];
		for (int i = 1; i <= excel.getRowCount(); i++) {
			HashMap<String, String> testData = excel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;

	}

	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, "PDF Table Registration");

	@DataProvider(name = "PDF Table Registration")

	public Object[][] pdfTableRegistration() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, "Generic Template Registration");

	@DataProvider(name = "Generic Template Registration")

	public Object[][] genericTemplateRegistration() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, "Print Driver Registration");

	@DataProvider(name = "Print Driver Registration")

	public Object[][] printDriverRegistration() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, "Product Registration");

	@DataProvider(name = "Product Registration")

	public Object[][] productRegistration() throws Exception {

		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	/*
	 * This Test Case is for flow of Review/Approval Workflow with zero Approval
	 * having registration witsh 1 Review and 1 Approval with the 1 user Group with
	 * Proper Audit trails validation.
	 */

	@Test(priority = 1, dataProvider = "Review Approval Workflow Registration", enabled = true)
	public void registrationFlowOf_ReviewApproval_WorkflowWithAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("registrationFlowOf_ReviewApproval_WorkflowWithAuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))
				.assignCategory("registrationFlowOf_ReviewApproval_WorkflowWithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),

				ConfigsReader.getPropValue("InitiatorMDM1").trim(), ConfigsReader.getPropValue("PasswordMDM1").trim());
		plantSelection.plant1_320();
		reviewApprovalWF.reviewApprovalWorkFlowWithAuditTrail(testData);
		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}

	@Test(priority = 2, dataProvider = "PDF Table Registration", enabled = true)
	public void PDF_Table_Registration(HashMap<String, String> testData) {

		test = extent.createTest("PDF_Table_Registration").assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))
				.assignCategory("PDF_Table_Registration");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),

				ConfigsReader.getPropValue("InitiatorMDM1").trim(), ConfigsReader.getPropValue("PasswordMDM1").trim());
		plantSelection.plant1_320();
		PDFTableRegistration_320V.PDFTableGeneratorWithAuditTrails(testData);
		// Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}

	@Test(priority = 3, dataProvider = "Generic Template Registration", enabled = true)
	public void GenericTemplateregistration(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("GenericTemplateRegistration")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1")).assignCategory("Product Registration");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),

				ConfigsReader.getPropValue("InitiatorMDM1").trim(), ConfigsReader.getPropValue("PasswordMDM1").trim());

		plantSelection.plant1_320();
		GenericTemplate320V.genericTemplateRegistration(testData);

		Docsloginpage.docsiqlogout();

	}

	@Test(priority = 4, dataProvider = "Print Driver Registration", enabled = true)
	public void PrintDriver_Registration(HashMap<String, String> testData) {

		test = extent.createTest("PrintDriverRegistration").assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))
				.assignCategory("PrintDriverRegistration");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),

				ConfigsReader.getPropValue("InitiatorMDM1").trim(), ConfigsReader.getPropValue("PasswordMDM1").trim());
		plantSelection.plant1_320();
		printDriverRegistration_320V.printdriver_registation320V(testData);
		printDriverRegistration_320V.printDriver_AuditTrails(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();
	}

	@Test(priority = 5, dataProvider = "Product Registration", enabled = true)
	public void product_Registration(HashMap<String, String> testData) throws InterruptedException {

		test = extent.createTest("Product_Registration_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1")).assignCategory("Product Registration");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),

				ConfigsReader.getPropValue("InitiatorMDM1").trim(), ConfigsReader.getPropValue("PasswordMDM1").trim());

		plantSelection.plant1_320();
		productRegistration.productRegistrationInititaion(testData);

		Docsloginpage.docsiqlogout();
	}

}
