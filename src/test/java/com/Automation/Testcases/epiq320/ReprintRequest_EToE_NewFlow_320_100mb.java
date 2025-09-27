package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class ReprintRequest_EToE_NewFlow_320_100mb extends ActionEngine {

	/*
	 * This is test class is about End to end of Document Re-Print Request
	 * initiation approval and audit Trails stage.
	 */

	String ExcelPath = "./TestData320/ReprintRquest_NewFlow.xlsx";

	public ReprintRequest_EToE_NewFlow_320_100mb() {
		super(ConfigsReader.getPropValue("applicationUrl_320"));
	}

	/*
	 * Method for Document Reprint request initiation document
	 */

	String sheet1 = "reprintRequestAuditTrails";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "ReprinReqestAuditTrails")

	public Object[][] getreprintRequestAuditTrails() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "ReprinReqestAuditTrails", enabled = true)
	public void documentReprintRequestWithAuditTrails(HashMap<String, String> testData) {
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("Reprint_Request_Initiation_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_320_YD"))
				.assignCategory("Reprint_Request_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
				ConfigsReader.getPropValue("InitiatorId1_320_YD").trim(),
				ConfigsReader.getPropValue("Initiatorpwd1_320_YD").trim());

		plantSelection.plant1_320();

		reprintRequest.document_Reprint_Req_Registration(testData);
		Docsloginpage.docsiqlogout();
	}

	/*
	 * Method for Document Reprint request Approval Audit trails document
	 */

	@Test(priority = 2, enabled = true)
	public void reprinApprovalAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Initiation_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("ApproverId_320_YD"))
				.assignCategory("Reprint_Approval_With_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320"),
				ConfigsReader.getPropValue("ApproverId_320_YD"), ConfigsReader.getPropValue("Approverpwd_320_YD"));

		plantSelection.plant1_320();

		reprintRequest.documentReprintReq_ApprovalAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

}
