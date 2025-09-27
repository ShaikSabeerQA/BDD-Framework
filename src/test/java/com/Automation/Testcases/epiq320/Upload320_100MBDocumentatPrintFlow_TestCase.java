package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Upload320_100MBDocumentatPrintFlow_TestCase extends ActionEngine {

	String ExcelPath = "./TestData320/100MB_UploadPrintFlow.xlsx";

	public Upload320_100MBDocumentatPrintFlow_TestCase() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));

	}

	String sheet1 = "PrintRequestRegistration";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "DocumentPrintRequestRegistrationFlow")
	public Object[][] testDatadocument_PrintrequestFlow() throws Exception {
		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "DocumentPrintRequestRegistrationFlow", enabled = true)
	public void documentPrintRequestRegistrationFlow(HashMap<String, String> testData) throws Throwable {

		spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Print320Flow_100MBUpload"));

		test = extent.createTest("documentPrintRequestRegistrationFlow")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("documentPrintRequestRegistrationFlow");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();
		printRequestRegistration.printRequestInitiationFlow(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet2 = "PrintRequestApproval";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "DocumentPrintRequestApprovalFlow")
	public Object[][] testDatadocumentPrintRequestApprovalFlow() throws Exception {
		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "DocumentPrintRequestApprovalFlow", enabled = true)
	public void document100MBPrintRequestApprovalFlow(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("document100MBPrintRequestApprovalFlow")
				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))
				.assignCategory("document100MBPrintRequestApprovalFlow");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1_320();
//		upload100MBPrintFlow.print(testData);
		printRequestApproval320.printRequestApprovalFlow(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet3 = "PrintFlow";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "DocumentPrintFlow")
	public Object[][] testDatadocument_PrintFlow() throws Exception {
		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "DocumentPrintFlow", enabled = true)
	public void document_PrintFlow(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("document_PrintFlow").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("document_PrintFlow");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();
		upload100MBPrintFlow.print(testData);

		Docsloginpage.docsiqlogout();
	}

}
