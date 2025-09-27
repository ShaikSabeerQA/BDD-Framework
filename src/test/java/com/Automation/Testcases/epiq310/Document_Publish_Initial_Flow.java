
package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Document_Publish_Initial_Flow extends ActionEngine {

	// =======================// Document Publish Flow
	// //=============================

	String ExcelPath = "./TestData310/Document_Publish_Initial_Flow.xlsx";

	public Document_Publish_Initial_Flow() {
		super(ConfigsReader.getPropValue("epiq310ApplicationURL"));
	}

	// =======================// Publish_Flow
	// //========================================//

	String publish_InitialFlow_sheet = "Publish_Flow";
	ExcelUtilUpdated publish_InitialFlow_excel = new ExcelUtilUpdated(ExcelPath, publish_InitialFlow_sheet);

	@DataProvider(name = "Publish_Flow")
	public Object[][] getPublish_Flow() throws Exception {
		Object[][] obj = new Object[publish_InitialFlow_excel.getRowCount()][1];
		for (int i = 1; i <= publish_InitialFlow_excel.getRowCount(); i++) {
			HashMap<String, String> testData = publish_InitialFlow_excel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Initaition(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Initiation(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 2, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Return(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Return")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Return");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Return(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 3, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_ReInitiation(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_ReInitiation")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_ReInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_ReInitiation(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 4, dataProvider = "Publish_Flow", enabled = true)
	public void Publish_Registration_Approve(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Document_Publish_Registration_Approve")

				.assignAuthor(ConfigsReader.getPropValue("ApproverID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Document_Publish_Registration_Approve");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		publishFlow.Document_Publish_Registration_Approve(testData);

//		publishFlow.Document_Publish_AuditTrails(testData);

		Docsloginpage.docsiqlogout();
	}

}
