package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

/*This tests is about Verifying of Document Preparation registration initiation for New document
version with external document as WORD Upload and Source document as PDF and 
checking that transaction in Audit trails.
 */

public class VerifiyPreviewOntheDocumentPreparationScreenWithWordAndPDFDocuments_TC extends ActionEngine {

	String ExcelPath = "./TestData320/Upload100MB_DocumentPreparationAndRe_initiation.xlsx";

	public VerifiyPreviewOntheDocumentPreparationScreenWithWordAndPDFDocuments_TC() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as WORD Upload and Source document as PDF.
	 */
//	public static String fileTypeToUpload = "word";
	String sheet1 = "DocsPrepRegistrationWordFile";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "DocumentPrepRegistration")

	public Object[][] testdocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "DocumentPrepRegistration", enabled = true)
	public void documentPreparationRegistration_WithAuditTrails(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("documentPreparationRegistration_WithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "documentPreparationRegistration_WithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		docPrepRegApprvAT.document320FlowPreparationRegistrationAuditTrails(testData);
		Docsloginpage.docsiqlogout();

	}

}
