package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class User_Grop_Mapping_Testcase_320V extends ActionEngine {

	String ExcelPath = "./TestData320/Usergroupmapping_320.xlsx";

	public User_Grop_Mapping_Testcase_320V() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	String sheet1 = "Usergroupmapping";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "User_Group_Mapping_Registration_Initiation")

	public Object[][] getUser_Group_Mapping_Registration_Initiation() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 1, dataProvider = "User_Group_Mapping_Registration_Initiation", enabled = true)
	public void UserGroupMappingRegistration_320(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("User_Group_Mapping_Registration_Initiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "User_Group_Mapping_Registration_Initiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		UserGroupADD_Remove_320Version.User_Group_MappingReg_320V(testData);

		Docsloginpage.docsiqlogout();
	}

	String sheet2 = "Usergroupmapping";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "User_Group_Mapping_AuditTrails")

	public Object[][] getUser_Group_Mapping_AuditTrails() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 2, dataProvider = "User_Group_Mapping_AuditTrails", enabled = true)
	public void UserGroupMappingRegistrationAuditTrails_320(HashMap<String, String> testData) throws Exception {

		test = extent.createTest("User_Group_Mapping_AuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "User_Group_Mapping_AuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));

		plantSelection.plant1_320();

		UserGroupADD_Remove_320Version.User_Group_Mapping_AuditTrails_320V(testData);

		Docsloginpage.docsiqlogout();
	}

}
