package com.Automation.Testcases.epiq320;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.ExcelUtilUpdated;
import com.Automation.Utils.TimeUtil;

/*
 * This tests class is about Verifying of Document repository registration initiation, Document type mapping and Document Authorization with each stage Audit Trails.
 * with no approval stages.
 */
public class VerifyFlowOfDepartmentUserMappingDocumentRepositoryDocumentTypeMappingDocumentAuthorizationWithAuditTrails_TC
		extends ActionEngine {

	String ExcelPath = "./TestData320/DocsIQMastersFlow.xlsx";

	public VerifyFlowOfDepartmentUserMappingDocumentRepositoryDocumentTypeMappingDocumentAuthorizationWithAuditTrails_TC() {
		super(com.Automation.Utils.ConfigsReader.getPropValue("epiq320ApplicationURL"));
	}

	String sheet1 = "DepartmentUserMapping";
	ExcelUtilUpdated excel1 = new ExcelUtilUpdated(ExcelPath, sheet1);

	@DataProvider(name = "DepartmentUserMappingAuditTrails")

	public Object[][] testdocumentPreparationRegistration() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	/*
	 * This tests is about Verifying of Document repository registration initiation
	 * stage Audit Trails. with no approval.
	 */
	@Test(priority = 1, dataProvider = "DepartmentUserMappingAuditTrails", enabled = true)
	public void departmentUserMappingRegistrationAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("departmentUserMappingRegistrationAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "departmentUserMappingRegistrationAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		mastersDepartmentFlow.department_UserMapping_Registration(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();
	}

	String sheet2 = "deptUserMappingModification";
	ExcelUtilUpdated excel2 = new ExcelUtilUpdated(ExcelPath, sheet2);

	@DataProvider(name = "DepartmentUserMappingModification")

	public Object[][] testDepartmentUserMappingModification() throws Exception {

		Object[][] obj = new Object[excel2.getRowCount()][1];
		for (int i = 1; i <= excel2.getRowCount(); i++) {
			HashMap<String, String> testData = excel2.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	/*
	 * This method is for Department User Mapping Modification flow with Audit
	 * trails
	 */

	@Test(priority = 5, dataProvider = "DepartmentUserMappingModification", enabled = true)
	public void departmentUserMappingModifacationWithAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("departmentUserMappingModifacationWithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(
						CommonStrings.TestCaseName.getValue() + "departmentUserMappingModifacationWithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		mastersDepartmentFlow.departmentUserMappingRegistrationModificationAuditTrails(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();
	}

	String sheet3 = "departmentUserGroupMappingAT";
	ExcelUtilUpdated excel3 = new ExcelUtilUpdated(ExcelPath, sheet3);

	@DataProvider(name = "DepartmentUserGroupMappingWithAuditTrails")

	public Object[][] testDepartmentUserGroupMappingWithAuditTrails() throws Exception {

		Object[][] obj = new Object[excel3.getRowCount()][1];
		for (int i = 1; i <= excel3.getRowCount(); i++) {
			HashMap<String, String> testData = excel3.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

//	@DataProvider(name = "departmentUserGroupMappingWithAuditTrails")
//	public Object[][] getDepartmentUserGroupMapping() {
//		Object getDepartmentUserGroupMappingdata[][] = Excelutil.getTestData(ExcelPath, "deptUserGroupMappingAT");
//		return getDepartmentUserGroupMappingdata;
//	}
	/*
	 * This method is for Department User group Mapping flow with Audit trails
	 */

	@Test(priority = 6, dataProvider = "DepartmentUserGroupMappingWithAuditTrails", enabled = true)
	public void departmentUserGroupMappingWithAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("departmentUserGroupMappingWithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "departmentUserGroupMappingWithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();
		mastersDepartmentFlow.departmentUserGroupMappingWithAuditTrails(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}

//---------------------------------------------------------------------------------------------------
	String sheet4 = "docRepositoryRegistrationAT";
	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);

	@DataProvider(name = "documentRepositoryRegistration")

	public Object[][] testDatadocumentRepositoryRegistrationFlow() throws Exception {

		Object[][] obj = new Object[excel4.getRowCount()][1];
		for (int i = 1; i <= excel4.getRowCount(); i++) {
			HashMap<String, String> testData = excel4.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	/*
	 * This tests is about Verifying of Document repository registration initiation
	 * stage Audit Trails. with no approval .
	 */
	@Test(priority = 2, dataProvider = "documentRepositoryRegistration", enabled = true)
	public void departmentRepositoryRegistration(HashMap<String, String> testData) {

		test = extent.createTest("departmentRepositoryRegistration")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "departmentRepositoryRegistration");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();
		docsIQMastersFlow.documentRepositoryRegistrationWithAuditTrails(testData);
//		docRepositorywithdocTypeMapping.documentRepositoryRegistrationWithAuditTrails(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}

	/*
	 * This tests is about Verifying of Document type mapping stage Audit Trails.
	 * with no approval.
	 */

	String sheet5 = "documentTypeMappingWithAT";
	ExcelUtilUpdated excel5 = new ExcelUtilUpdated(ExcelPath, sheet5);

	@DataProvider(name = "DocumentTypeMapping")

	public Object[][] testDocumentTypeMapping() throws Exception {

		Object[][] obj = new Object[excel1.getRowCount()][1];
		for (int i = 1; i <= excel1.getRowCount(); i++) {
			HashMap<String, String> testData = excel1.getTestDataInMap(i);
			obj[i - 1][0] = testData;
		}
		return obj;
	}

	@Test(priority = 3, dataProvider = "DocumentTypeMapping", enabled = true)
	public void documentTypeMappingWithAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("documentTypeMappingWithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "documentTypeMappingWithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();

		docsIQMastersFlow.document_TypeMappingWith_AuditTrails(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();

	}

	/*
	 * This tests is about Verifying of Document Authorization with active user
	 * stage Audit Trails. with no approval.
	 */
//	String sheet6 = "docRepositoryRegistrationAT";
//	ExcelUtilUpdated excel4 = new ExcelUtilUpdated(ExcelPath, sheet4);
//
//	@DataProvider(name = "documentRepositoryRegistration")
//
//	public Object[][] testDatadocumentRepositoryRegistrationFlow() throws Exception {
//
//		Object[][] obj = new Object[excel4.getRowCount()][1];
//		for (int i = 1; i <= excel4.getRowCount(); i++) {
//			HashMap<String, String> testData = excel4.getTestDataInMap(i);
//			obj[i - 1][0] = testData;
//		}
//		return obj;
//	}

	@Test(priority = 4, dataProvider = "documentRepositoryRegistration", enabled = true)
	public void documentAuthorizationWithAuditTrails(HashMap<String, String> testData) {

		test = extent.createTest("documentAuthorizationWithAuditTrails")

				.assignAuthor(ConfigsReader.getPropValue("InitiatorID"))

				.assignCategory(CommonStrings.TestCaseName.getValue() + "documentAuthorizationWithAuditTrails");

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1_320();
		docsIQMastersFlow.documentAuthoraizationWith_AuditTrails(testData);

		Docsloginpage.docsiqlogout();
		TimeUtil.shortWait();
	}

}
