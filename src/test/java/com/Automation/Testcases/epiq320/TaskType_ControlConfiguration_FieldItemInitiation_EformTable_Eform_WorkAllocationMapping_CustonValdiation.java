package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;

public class TaskType_ControlConfiguration_FieldItemInitiation_EformTable_Eform_WorkAllocationMapping_CustonValdiation
		extends ActionEngine

{

	String ExcelPath = "./TestData320/Regsiter_ControlConfiguration.xlsx";

	public TaskType_ControlConfiguration_FieldItemInitiation_EformTable_Eform_WorkAllocationMapping_CustonValdiation() {
		super(ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	String sheet1 = "RegisterControl";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "RegisterControl_Registration")

	public Object[][] getTaskType_Registration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}
	

	@Test(priority = 1, dataProvider = "RegisterControl_Registration", enabled = true)
	public void TaskTypeRegistraionInitiation_320(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("TaskType_Registration")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SK"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "TaskType_Registration");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_SK"), ConfigsReader.getPropValue("320Initiatorpwd_SK"));

		plantSelection.plant2_320();

		registerTasktype.registerTaskType(testData);
		registerContolConfiguration.registerControlConfiguration(testData);
		for(int i=0;i<=9;i++) {
		eform_Table_Efrom_WorkAllocation.eForm_Table(testData);
		register_eform.registerEform(testData);
		}


		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 2, dataProvider = "RegisterControl_Registration", enabled =  true)
	public void ControlConfigurationRegistraionInitiation_320(HashMap<String, String> testData) throws Throwable {

		test = extent.createTest("Control_Registration")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SK"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Control_Registration");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("320InitiatorId_SK"), ConfigsReader.getPropValue("320Initiatorpwd_SK"));

		plantSelection.plant2_320();

		registerContolConfiguration.registerControlConfiguration(testData);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 3, dataProvider = "RegisterControl_Registration", enabled =  true)
	public void register_FieldItemInitiation(HashMap<String, String> testdata) throws Throwable {

		test = extent.createTest("Regsiter_FieldItemInitiation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SK"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "FieldItemInitiation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
				ConfigsReader.getPropValue("320InitiatorId_SK"), ConfigsReader.getPropValue("320Initiatorpwd_SK"));
		plantSelection.plant2_320();
		registerFieldItemInitation.registerFieldItemInitiation(testdata);
		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 4, dataProvider = "RegisterControl_Registration", enabled =  true)
	public void register_EformTable(HashMap<String, String> testdata) throws Throwable {

		test = extent.createTest("Regsiter_Eform table")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SK"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Register_Eform table");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
				ConfigsReader.getPropValue("320InitiatorId_SK"), ConfigsReader.getPropValue("320Initiatorpwd_SK"));

		plantSelection.plant2_320();

		eform_Table_Efrom_WorkAllocation.eForm_Table(testdata);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 5, dataProvider = "RegisterControl_Registration", enabled = true)
	public void register_eform(HashMap<String, String> testdata) throws Throwable {

		test = extent.createTest("Register_Eform")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SK"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Register_TaskType");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
				ConfigsReader.getPropValue("320InitiatorId_SK"), ConfigsReader.getPropValue("320Initiatorpwd_SK"));

		plantSelection.plant2_320();

	register_eform.registerEform(testdata);
		

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 6, dataProvider = "RegisterControl_Registration", enabled = true)
	public void register_Workallocation(HashMap<String, String> testdata) throws Throwable {

		test = extent.createTest("Register_WorkAllocation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SK"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Register_TaskType");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
				ConfigsReader.getPropValue("320InitiatorId_SK"), ConfigsReader.getPropValue("320Initiatorpwd_SK"));

		plantSelection.plant2_320();

		register_workall.registerworkalloc(testdata);

		Docsloginpage.docsiqlogout();
	}

	@Test(priority = 7, dataProvider = "RegisterControl_Registration", enabled = true)
	public void register_CustomValidation(HashMap<String, String> testdata) throws Throwable {

		test = extent.createTest("Register_CustomValidation")

				.assignAuthor(ConfigsReader.getPropValue("320InitiatorId_SK"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "Register_CustomValidation");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
				ConfigsReader.getPropValue("320InitiatorId_SK"), ConfigsReader.getPropValue("320Initiatorpwd_SK"));

		plantSelection.plant2_320();

		registerCustomValidationFunction.registerCustomValidation(testdata);

		Docsloginpage.docsiqlogout();

	}

}
