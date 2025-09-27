package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class ReprintRequest_EToE_NewFlow extends ActionEngine {

	/*
	 * This is test czlass is about End to end of Document Re-Print Request
	 * initiation approval and audit Trails stage.
	 */

	String ExcelPath = "./TestData310/ReprintRquest_NewFlow.xlsx";

	public ReprintRequest_EToE_NewFlow() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	/*
	 * Method for Document Reprint request initiation document
	 */

	String sheet1 = "reprintRequestAuditTrails";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "ReprinReqestAuditTrails")

	public Object[][] getReprintRequestRegAuditTrails() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "ReprinReqestAuditTrails", enabled = true)
	public void documentReprintRequestWithAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Initiation_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID")).assignCategory("Reprint_Request_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company").trim(),
				ConfigsReader.getPropValue("InitiatorID").trim(), ConfigsReader.getPropValue("InitiatorPWD").trim());
		plantSelection.plant1();
		reprintRequest.document_Reprint_Req_Registration(testData);
		Docsloginpage.docsiqlogout();

	}

	/*
	 * Method for Re Print Request Return
	 */

	@Test(priority = 2, enabled = true)
	public void Reprint_Request_Return(HashMap<String, String> testData) {

		test = extent.createTest("Reprint_Request_Initiation_Approval_AuditTrails")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("Reprint_Approval_With_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		reprintRequest.documentReprintReq_ApprovalAuditTrails(testData);
		Docsloginpage.docsiqlogout();
	}

//	@Test(priority = 2, enabled = true)
//	public void reprinApprovalAuditTrails() {
//
//		test = extent.createTest("Reprint_Request_Initiation_Approval_AuditTrails")
//				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
//				.assignCategory("Reprint_Approval_With_AuditTrails");
//
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));
//
//		plantSelection.plant1();
//
//		reprintRequest.documentReprintReq_ApprovalAuditTrails();
//		Docsloginpage.docsiqlogout();
//	}

}
