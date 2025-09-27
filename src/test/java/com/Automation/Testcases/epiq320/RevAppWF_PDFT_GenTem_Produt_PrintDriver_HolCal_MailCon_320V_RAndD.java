package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V_RAndD extends ActionEngine {

	String ExcelPath = "./TestData320/RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V_TestData.xlsx";

	public RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V_RAndD() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	String sheet1 = "TestData";
	ExcelUtilUpdated excel = new ExcelUtilUpdated(ExcelPath, sheet1);
	@DataProvider(name = "RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon")

	public Object[][] testDataReviewApprovalRegistrationFlow() throws Exception {
		Object[][] obj = new Object[excel.getRowCount()][1];
		for (int i = 1; i <= excel.getRowCount(); i++) {
			HashMap<String, String> testData = excel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	/*
	 * This Test Case is for flow of Review/Approval Workflow with zero Approval
	 * having registration witsh 1 Review and 1 Approval with the 1 user Group with
	 * Proper Audit trails validation.
	 */

	@Test(priority = 1, dataProvider = "RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon", enabled = true)
	public void registrationFlowOf_ReviewApproval_WorkflowWithAuditTrails(HashMap<String, String> testData)
			throws Throwable, Throwable {

		test = extent.createTest("registrationFlowOf_ReviewApproval_WorkflowWithAuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_320_YD"))
				.assignCategory("registrationFlowOf_ReviewApproval_WorkflowWithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),

				ConfigsReader.getPropValue("InitiatorId1_320_YD").trim(),
				ConfigsReader.getPropValue("Initiatorpwd1_320_YD").trim());
		plantSelection.plant1_320();
		reviewApprovalWF_RandD.reviewApprovalWorkFlowWithAuditTrail(testData);
//		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();
		Docsloginpage.docsiqlogout();

	}

	String sheet2 = "Approval1";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "RevAppWF_PDFT_Approval")

	public Object[][] testDataReviewApprovalRegistrationFlowApproal() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "RevAppWF_PDFT_Approval", enabled = true)
	public void approval(HashMap<String, String> testData) throws ClassNotFoundException {

		test = extent.createTest("registrationFlowOf_ReviewApproval_WorkflowWithAuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_320_YD"))
				.assignCategory("registrationFlowOf_ReviewApproval_WorkflowWithAuditTrails");
//		findAndInvokeMethod("approval_no1",driver ); 

		approvalForObjectFlow2(testData, reviewApprovalWF_RandD, "com.Automation.Pages.epiq310.ReviewApproval_WF_epiq320_RAndD");
		TimeUtil.shortWait();

	}

//	@Test(priority = 2, dataProvider = "RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon", enabled = true)
//	public void PDF_Table_Registration(HashMap<String, String> testData) {
//
//		test = extent.createTest("PDF_Table_Registration").assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1"))
//				.assignCategory("PDF_Table_Registration");
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
//
//				ConfigsReader.getPropValue("InitiatorMDM1").trim(), ConfigsReader.getPropValue("PasswordMDM1").trim());
//		plantSelection.plant1_320();
//		PDFTableRegistration_320V.PDFTableGeneratorWithAuditTrails(testData);
//		// Docsloginpage.docsiqlogout();
//		TimeUtil.shortWait();
//
//	}
//
//	@Test(priority = 3, dataProvider = "RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon", enabled = true)
//	public void GenericTemplateregistration(HashMap<String, String> testData) throws Throwable {
//
//		test = extent.createTest("GenericTemplateRegistration")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1")).assignCategory("Product Registration");
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
//
//				ConfigsReader.getPropValue("InitiatorMDM1").trim(), ConfigsReader.getPropValue("PasswordMDM1").trim());
//
//		plantSelection.plant1_320();
//		GenericTemplate320V.genericTemplateRegistration(testData);
//
//		Docsloginpage.docsiqlogout();
//
//	}
//
//	@Test(priority = 4, dataProvider = "RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon", enabled = true)
//	public void product_Registration(HashMap<String, String> testData) throws InterruptedException {
//
//		test = extent.createTest("Product_Registration_Initiation")
//				.assignAuthor(ConfigsReader.getPropValue("InitiatorMDM1")).assignCategory("Product Registration");
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
//
//				ConfigsReader.getPropValue("InitiatorMDM1").trim(), ConfigsReader.getPropValue("PasswordMDM1").trim());
//
//		plantSelection.plant1_320();
//		productRegistration.productRegistrationInititaion(testData);
//
//		Docsloginpage.docsiqlogout();
//	}

}
