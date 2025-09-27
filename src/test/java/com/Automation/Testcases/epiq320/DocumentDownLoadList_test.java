package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

/*
 * This class is for Document DownLoad list (Revision) TestCase
 */
public class DocumentDownLoadList_test extends ActionEngine {

	String ExcelPath = "./TestData320/Dm_documentdownloadList.xlsx";

	public DocumentDownLoadList_test() {
		super(ConfigsReader.getPropValue("applicationUrl_320"));
	}

	
	String sheet1 = "downloadList2";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "documentDownLoadlist")

	public Object[][] getdocumentDownLoadlist() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "documentDownLoadlist", enabled = true)

	/*
	 * This Method is for Document DownLoad list (Revision)
	 */
	public void documentDownloadList(HashMap<String, String> testData) throws Throwable {
		n = 0;
		 
		screenshotCounter = 0;

		test = extent.createTest("documentDownloadList").assignAuthor(ConfigsReader.getPropValue("InitiatorId1_320_YD"))
				.assignCategory("documentDownloadList");
		TimeUtil.mediumWait();
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
				ConfigsReader.getPropValue("InitiatorId1_320_YD").trim(),
				ConfigsReader.getPropValue("Initiatorpwd1_320_YD").trim());

		plantSelection.plant1_320();

		documentDownloadList.documentDownloadList(testData);
		Docsloginpage.docsiqlogout();
	}

}
