package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Upload310_50MBDocumentatPrintFlow_TestCase extends ActionEngine {

	String ExcelPath = "./TestData310/50MB_UploadPrintFlow.xlsx";

	public Upload310_50MBDocumentatPrintFlow_TestCase() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));

	}

	
	String sheet3 = "PrintRequestRegistration";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "DocumentPrintRequestRegistrationFlow")
	public Object[][] testDatadocument_PrintrequestFlow() throws Exception {
		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	@Test(priority = 3, dataProvider = "DocumentPrintRequestRegistrationFlow", enabled = true)
	public void documentPrintRequestRegistrationFlow(HashMap<String, String> testData) throws Throwable {

		spark.config().setReportName(
				"End To End Execution -" + ConfigsReader.getPropValue("VerifyViewPrintScreenwith50MBFile"));
		test = extent.createTest("documentPrintRequestRegistrationFlow")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorPWD"))
				.assignCategory("documentPrintRequestRegistrationFlow");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();
		printRequestInitiation50MBPDF.printRequestInitiationFlow(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet4 = "PrintRequestApproval";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "DocumentPrintRequestApprovalFlow")
	public Object[][] testDatadocumentPrintRequestApprovalFlow() throws Exception {
		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 4, dataProvider = "DocumentPrintRequestApprovalFlow", enabled = true)
	public void document100MBPrintRequestApprovalFlow(HashMap<String, String> testData) throws Throwable {

		
		test = extent.createTest("documentPrintRequestApprovalFlow")
				.assignAuthor(ConfigsReader.getPropValue("PrintApprover310"))
				.assignCategory("documentPrintRequestApprovalFlow");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();
//		upload100MBPrintFlow.print(testData);
		printRequestApproval50MBPDF.printRequestApprovalFlow(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet5 = "PrintFlow";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "DocumentPrintFlow")
	public Object[][] testDatadocument_PrintFlow() throws Exception {
		Object[][] obj = new Object[excel5.getRowCount()][1];
		for (int i = 1; i <= excel5.getRowCount(); i++) {
			HashMap<String, String> testData = excel5.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 5, dataProvider = "DocumentPrintFlow", enabled = true)
	public void document_PrintFlow(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("document_PrintFlow").assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
				.assignCategory("document_PrintFlow");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();
		printFlow50MBPDF.print(testData);

		Docsloginpage.docsiqlogout();
	}

}
