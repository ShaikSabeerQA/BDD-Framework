package com.Automation.Testcases.epiq320;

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
public class VerificationOf100MBDocumentPreviewatView_PrintAt320_TestCase extends ActionEngine {

	String ExcelPath = "./TestData320/Document100MBPreviewatView_Print.xlsx";

	public VerificationOf100MBDocumentPreviewatView_PrintAt320_TestCase() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as pdf upload.
	 */

	String sheet1 = "verificationOfViewPrint";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "upload100MBdocumentViewPrint")

	public Object[][] testVerificationOfViewPrint() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	/*
	 * This tests case method is about Verifying of 100 MB Document Preview at
	 * View-Print menu along with complete audit trails flow.
	 * 
	 */
	@Test(priority = 1, dataProvider = "upload100MBdocumentViewPrint", enabled = true)
	public void documentViewPrintOf100MBUpload(HashMap<String, String> testData) {

		spark.config().setReportName(
				"End To End Execution -" + ConfigsReader.getPropValue("Verify320ViewPrintScreenwith100MBFile"));
		n = 0;

		screenshotCounter = 0;

		test = extent.createTest("documentViewPrintOf100MBUpload")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SSD"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "documentViewPrintOf100MBUpload");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		verify100MB_documentViewPrint.verify100MBDocumentPreviewatView_Print(testData);
		Docsloginpage.docsiqlogout();

	}
}
