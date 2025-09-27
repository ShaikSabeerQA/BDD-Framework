package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class EFormTable_Eform_MailConfig_Test extends ActionEngine {
	String ExcelPath = "./TestData320/EformTable_Eform_MaillConfigruration.xlsx";

	public EFormTable_Eform_MailConfig_Test() {
		super(ConfigsReader.getPropValue("applicationUrl_320"));
	}

	ExcelUtilUpdated excel = new ExcelUtilUpdated(ExcelPath, "registration");

	@DataProvider(name = "EformTableRegistration")
	public Object[][] Eform() throws Exception {

		Object[][] obj = new Object[excel.getRowCount()][1];
		for (int i = 1; i <= excel.getRowCount(); i++) {
			HashMap<String, String> testData = excel.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	// This method is for Extension of review date(Initiation ,approval. and audit
	// trails)
	@Test(priority = 1, dataProvider = "EformTableRegistration", enabled = true)
	public void eformTable_Eform(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("EformTableRegistration")
				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_320_YD"))
				.assignCategory("EformTableRegistration");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(), "default", "password");
		plantSelection.plant2_320();
		eform_Table_Efrom_WorkAllocation.eForm_Table(testData);
		Docsloginpage.docsiqlogout();
	}

	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, "fieldInitiation");

	@DataProvider(name = "field_Item_Registration")

	public Object[][] field_Item_Initiation() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;

	}

	// This method is for Extension of review date(Initiation ,approval. and audit
	// trails)
	@Test(priority = 2, dataProvider = "field_Item_Registration", enabled = true)
	public void fieldItemInitiation(HashMap<String, String> testData) throws Throwable {
		test = extent.createTest("EformTableRegistration").assignAuthor("default")
				.assignCategory("EformTableRegistration");
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(), "default", "password");
		plantSelection.plant2_320();
		registerFieldItemInitation.registerFieldItemInitiation(testData);
//		TimeUtil.longwait();
		Docsloginpage.docsiqlogout();
	}

}
