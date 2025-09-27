package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

/*
 * This tests class is about Verifying of 100 MB Document Preview at View-Print menu 
 * along with complete audit trails flow.
 *  
 */
public class VerificationOf50MBDocumentPreviewatView_PrintAt310_TestCase extends ActionEngine {

	String ExcelPath = "./TestData310/Document50MBPreviewatView_Print.xlsx";

	public VerificationOf50MBDocumentPreviewatView_PrintAt310_TestCase() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}
	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as pdf upload.
	 */

	String sheet1 = "verificationOfViewPrint";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "upload50MBdocumentViewPrint")

	public Object[][] testVerificationOfViewPrint() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	/*
	 * This tests case method is about Verifying of 50 MB Document Preview at
	 * View-Print menu along with complete audit trails flow.
	 * 
	 */
	@Test(priority = 1, dataProvider = "upload50MBdocumentViewPrint", enabled = true)
	public void documentViewPrintOf50MBUpload(HashMap<String, String> testData) {

		spark.config().setReportName(
				"End To End Execution -" + ConfigsReader.getPropValue("Verify310ViewPrintScreenwith50MBFile"));

		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("documentViewPrintOf50MBUpload")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "documentViewPrintOf100MBUpload");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		verify100MB_documentViewPrint.verify100MBDocumentPreviewatView_Print(testData);
		Docsloginpage.docsiqlogout();

	}
}
