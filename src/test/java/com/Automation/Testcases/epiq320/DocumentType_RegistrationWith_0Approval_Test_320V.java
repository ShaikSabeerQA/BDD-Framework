package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class DocumentType_RegistrationWith_0Approval_Test_320V extends ActionEngine {

	String ExcelPath = "./TestData320/DocumentTypeRegistration_With_0Approval.xlsx";

	public DocumentType_RegistrationWith_0Approval_Test_320V() {
		super(ConfigsReader.getPropValue("applicationUrl_320"));
	}
	

	String[] sheets = { "documentType", "commonConfigs","preRequestConfig",
			"preparationConfigs","publishConfigs" }; // Add more sheet names as needed
	ExcelUtilUpdated[] excelUtils = new ExcelUtilUpdated[sheets.length];

	{
		for (int i = 0; i < sheets.length; i++) {
			excelUtils[i] = new ExcelUtilUpdated(ExcelPath, sheets[i]);
		}
	}
	

	@DataProvider(name = "document_preparation_Request")
	public Object[][] getdocument_preparation_Request() throws Exception {
		Object[][] obj = new Object[excelUtils[0].getRowCount()][1];
		for (int i = 1; i <= excelUtils[0].getRowCount(); i++) {
			HashMap<String, String> testData = new HashMap<>();
			for (ExcelUtilUpdated excelUtil : excelUtils) {
				testData.putAll(excelUtil.getTestDataInMap(i));
			}
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	
	
	
	@Test(priority = 1, dataProvider = "document_preparation_Request", enabled = true)
	public void documentTypeRegistrationWith_0Approval(HashMap<String, String> testData) throws Exception {
		test = extent.createTest("Document_Preparation_Rsequest_Initiation")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_320_YD"))
				.assignCategory("Document_Preparation_Request_Initiation");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
				ConfigsReader.getPropValue("InitiatorId1_320_YD"), ConfigsReader.getPropValue("Initiatorpwd1_320_YD"));
		plantSelection.plant1_320();
		docTypeReg_0App.documentTypeConfi_With_0Approval(testData);
		Docsloginpage.docsiqlogout();

	}

}
