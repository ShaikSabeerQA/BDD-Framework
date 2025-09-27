package com.Automation.Testcases.epiq310;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

public class DocumentDownloadList_Test extends ActionEngine {
	/*
	 * This class is for Document DownLoad list (Revision) TestCase
	 */

		String ExcelPath = "./TestData310/Dm_documentdownloadList.xlsx";

		public DocumentDownloadList_Test() {
			super(ConfigsReader.getPropValue("epiq310ApplicationURL"));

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

			test = extent.createTest("Document dowmload list")
					.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))
					.assignCategory("Document_Preparation_Re-initiation");

			TimeUtil.mediumWait();

			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
					ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

			plantSelection.plant1();

			documentDownloadList.documentDownloadList(testData);
			Docsloginpage.docsiqlogout();

		}

	}


