package com.Automation.Testcases.epiq310;

import java.io.IOException;
import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class Inactive_Users_are_displaying_while_Registering_User_Groups_TestCase_310V extends ActionEngine {

	String ExcelPath = "./TestData310/Inactiveusers_displaying_while_Regerting_User_Group_310.xlsx";

	public Inactive_Users_are_displaying_while_Registering_User_Groups_TestCase_310V() {
		super(ConfigsReader.getPropValue("SSOURL_310"));

	}
	
	//Active and Inactive the user
	
	String sheet1 = "SetUserAccountStatus";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "Set_User_Account")

	public Object[][] getImportRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	
	@Test(priority = 1, dataProvider = "Set_User_Account", enabled = true)
	public void UserActive_Inactive_310(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Set_User_Account_Status")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Set_User_Account_Status");
		
		Docsloginpage.loginToSSOApplication(ConfigsReader.getPropValue("Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		Inactive_Users_are_displaying_while_Registering_User_Groups_310Version.User_Inactive_SSO_310(testData);

		Docsloginpage.docsiqlogout();
	}
	
	@Test(priority = 1, dataProvider = "Set_User_Account", enabled = true)
	public void UserActive_Active_310(HashMap<String, String> testData) throws IOException {

		test = extent.createTest("Set_User_Account_Status")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorId1_ST"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Set_User_Account_Status");
		
		Docsloginpage.loginToSSOApplication(ConfigsReader.getPropValue("Company"),
				ConfigsReader.getPropValue("InitiatorId1_ST"), ConfigsReader.getPropValue("Initiatorpwd1_ST"));

		plantSelection.plant1();

		Inactive_Users_are_displaying_while_Registering_User_Groups_310Version.User_Active_SSO_310(testData);

		Docsloginpage.docsiqlogout();
	}
	
	
	
	
}
