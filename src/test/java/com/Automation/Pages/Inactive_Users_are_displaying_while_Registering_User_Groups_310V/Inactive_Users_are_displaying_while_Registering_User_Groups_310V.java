package com.Automation.Pages.Inactive_Users_are_displaying_while_Registering_User_Groups_310V;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class Inactive_Users_are_displaying_while_Registering_User_Groups_310V extends ActionEngine {

	@FindBy(xpath = "//li[@id='CaliberMenuBefore']/following-sibling::li[2]/child::a")
	WebElement menuSystemManager;

	@FindBy(xpath = "//a[text()='Admin & Security']")
	WebElement sub_AdminandSecurity;

	@FindBy(xpath = "//a[text()='Admin & Security']/following-sibling::ul/child::li[1]/child::a[text()='Initiate']")
	WebElement sub_Initiatemenu;

	@FindBy(xpath = "//a[@id='USRSTS']")
	WebElement sub_SetUserProfilemenu;

	@FindBy(xpath = "//span[text()='User Account Status Setting / History']")
	WebElement label_UserAccountStatusSetting;

	@FindBy(id = "btnClientSearch")
	WebElement icon_SearchthisPage;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement icon_SearchthisPageTextbox;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement icon_AdvanceSearch;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']")
	WebElement icon_TotalRecordsCount;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button")
	WebElement button_Submit;

	@FindBy(className = "toast-close-button")
	WebElement buttonRecordsCountClose;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	@FindBy(id = "PageSize")
	WebElement textboxRecordPerPage;

	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	@FindBy(id = "PageNo")
	WebElement textboxPageNo;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	@FindBy(id = "select2-SearchType-container")
	WebElement dropdowndSearchBy;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[text()='Top 250 Records']")
	WebElement option_Top250Records;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[text()='User Name']")
	WebElement option_UserName;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[text()='Employee ID']")
	WebElement option_EmployeeID;

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(id = "btnTtlRcrds")
	WebElement TotalRecordbutton;

	@FindBy(className = "toast-message")
	WebElement totalRecordCountMessage;

	@FindBy(id = "SrhUserName")
	WebElement userName_Textbox;

	@FindBy(id = "SrhEmpId")
	WebElement employee_Textbox;

	@FindBy(id = "AIAUSR_7173")
	WebElement Checkbox;

	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement Remarkstextbox;

	@FindBy(xpath = "//button[@id='VUserAccStatus_selectBtn']")
	WebElement RemarksOkbutton;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button")
	WebElement Submitbutton;
	
	@FindBy(id = "txtESignPassword")
	WebElement Esign;
	
	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	public void User_Inactive_SSO_310(HashMap<String, String> testData) {

		waitForElementVisibile(menuSystemManager);

		click4(menuSystemManager,
				"<div><b>*</b> List of submenus should be dispalyed.</div><div><B>*</b> Admin & Security menu should be available.</div>",
				"<div><b>*</b> List of submenus are dispalyed.</div><div><B>*</b> Admin & Security menu is available.</div>",
				"System Manager menu");
		click4(sub_AdminandSecurity,
				"<div><b>*</b> List of submenus should be dispalyed.</div><div><B>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of submenus are dispalyed.</div><div><B>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");
		click4(sub_Initiatemenu,
				"<div><b>*</b> List of submenus should be dispalyed.</div><div><B>*</b> Set User Account Status menu should be available.</div>",
				"<div><b>*</b> List of submenus are dispalyed.</div><div><B>*</b> Set User Account Status menu is available.</div>",
				"Admin & Security menu");
		click4(sub_SetUserProfilemenu,
				"<div><b>*</b> User Account Status Setting / History screen should be displayed.",
				"<div><b>*</b> User Account Status Setting / History screen is displayed.</div>",
				"Set User Account Status menu");
		switchToBodyFrame(driver);
		click4(icon_SearchthisPage, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b>'Search This Page' search textbox is displayed.</div>", "Search this page icon");
		sendKeys(icon_SearchthisPageTextbox, "Enter valid User Name into ‘Search this Page’ search textbox.",
				testData.get("UserName"),
				"<div><b>*</b> User Name should be entered and dispalyed into ‘Search this Page’ search textbox and Records should be displayed based on the search criteria.</div>",
				"User Name.</div>", "Search this page textbox");
		click4(icon_AdvanceSearch, "<div><b>*</b> The available search filter options should be appeared.",
				"<div><b>*</b> The available search filter options are appeared.</div>", "Advanced Search icon");
		click4(icon_TotalRecordsCount, CommonStrings.TotalRecordCountButton_AC2.getValue(),
				CommonStrings.TotalRecordCountButton_AR2.getValue(), "Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);

		click4(dropdowndSearchBy,
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' should be available.</div>",
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' are available.</div>",
				"Search By Dropdown");
		highLightEle(driver, option_Top250Records, "Top250Records Dropdown", test);
		highLightEle(driver, option_UserName, "UserName", test);
		highLightEle(driver, option_EmployeeID, "Employee ID", test);
		click2(option_Top250Records, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(icon_AdvanceSearch, "<div><b>*</b> The available search filter options should be appeared.",
				"<div><b>*</b> The available search filter options are appeared.</div>", "Advanced Search icon");

		click4(dropdowndSearchBy,
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' should be available.</div>",
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' are available.</div>",
				"Search By Dropdown");
		click4(option_UserName, "<div><b>*</b> User Name like textbox should be displated.</div>",
				"<div><b>*</b> User Name like textbox is displated.</div>", "User Name option");
		sendKeys(userName_Textbox, "Enter valid User Name into UserName textbox.", testData.get("UserName"),
				"<div><b>*</b> User Name should be entered and dispalyed into UserName textbox.</div>",
				"User Name.</div>", "UserName textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(dropdowndSearchBy,
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' should be available.</div>",
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' are available.</div>",
				"Search By Dropdown");
		click4(option_EmployeeID, "<div><b>*</b> Employee ID like textbox should be displated.</div>",
				"<div><b>*</b> Employee ID like textbox is displated.</div>", "Employee ID option");
		sendKeys(employee_Textbox, "Enter valid Employee ID into Employee ID textbox.", testData.get("EmployeeId"),
				"<div><b>*</b> Employee ID should be entered and dispalyed into Employee ID textbox.</div>",
				"Employee ID.</div>", "Employee ID textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(dropdowndSearchBy,
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' should be available.</div>",
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' are available.</div>",
				"Search By Dropdown");
		click4(option_UserName, "<div><b>*</b> User Name like textbox should be displated.</div>",
				"<div><b>*</b> User Name like textbox is displated.</div>", "User Name option");
		sendKeys(userName_Textbox, "Enter valid User Name into UserName textbox.", testData.get("UserName"),
				"<div><b>*</b> User Name should be entered and dispalyed into UserName textbox.</div>",
				"User Name.</div>", "UserName textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(Checkbox, "<div><b>*</b> User Account Status Change Reason window should be displayed.</div>",
				"<div><b>*</b> User Account Status Change Reason window is displayed.</div>)", "Status Check box");
		TimeUtil.shortWait();
		sendKeys(Remarkstextbox, "Enter valid Reason into Reasons textbox.", testData.get("Reasons"),
				"<div><b>*</b> Reasons should be entered and dispalyed into Reasons textbox.</div>", "Reasons.</div>",
				"Reasons textbox");
		click4(RemarksOkbutton, "<div><b>*</b> User Account Status Setting / History screen should be displayed.</div>",
				"<div><b>*</b> User Account Status Setting / History screen is displayed.</div>", "Ok button");
		click4(Submitbutton, "</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"<div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Initiatorpwd1_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click4(EsignProceed, "<div><b>*</b> Confirmation Message should be displayed as User(s) Account Status Updated along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as User(s) Account Status Updated along with Done button.</div>",
				"Proceed button");


	}
	
	
	
	public void User_Active_SSO_310(HashMap<String, String> testData) {

		waitForElementVisibile(menuSystemManager);

		click4(menuSystemManager,
				"<div><b>*</b> List of submenus should be dispalyed.</div><div><B>*</b> Admin & Security menu should be available.</div>",
				"<div><b>*</b> List of submenus are dispalyed.</div><div><B>*</b> Admin & Security menu is available.</div>",
				"System Manager menu");
		click4(sub_AdminandSecurity,
				"<div><b>*</b> List of submenus should be dispalyed.</div><div><B>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of submenus are dispalyed.</div><div><B>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");
		click4(sub_Initiatemenu,
				"<div><b>*</b> List of submenus should be dispalyed.</div><div><B>*</b> Set User Account Status menu should be available.</div>",
				"<div><b>*</b> List of submenus are dispalyed.</div><div><B>*</b> Set User Account Status menu is available.</div>",
				"Admin & Security menu");
		click4(sub_SetUserProfilemenu,
				"<div><b>*</b> User Account Status Setting / History screen should be displayed.",
				"<div><b>*</b> User Account Status Setting / History screen is displayed.</div>",
				"Set User Account Status menu");
		switchToBodyFrame(driver);
		
		
		
		
		click4(icon_SearchthisPage, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b>'Search This Page' search textbox is displayed.</div>", "Search this page icon");
		sendKeys(icon_SearchthisPageTextbox, "Enter valid User Name into ‘Search this Page’ search textbox.",
				testData.get("UserName"),
				"<div><b>*</b> User Name should be entered and dispalyed into ‘Search this Page’ search textbox and Records should be displayed based on the search criteria.</div>",
				"User Name.</div>", "Search this page textbox");
		click4(icon_AdvanceSearch, "<div><b>*</b> The available search filter options should be appeared.",
				"<div><b>*</b> The available search filter options are appeared.</div>", "Advanced Search icon");
		click4(icon_TotalRecordsCount, CommonStrings.TotalRecordCountButton_AC2.getValue(),
				CommonStrings.TotalRecordCountButton_AR2.getValue(), "Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);

		click4(dropdowndSearchBy,
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' should be available.</div>",
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' are available.</div>",
				"Search By Dropdown");
		highLightEle(driver, option_Top250Records, "Top250Records Dropdown", test);
		highLightEle(driver, option_UserName, "UserName", test);
		highLightEle(driver, option_EmployeeID, "Employee ID", test);
		click2(option_Top250Records, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(icon_AdvanceSearch, "<div><b>*</b> The available search filter options should be appeared.",
				"<div><b>*</b> The available search filter options are appeared.</div>", "Advanced Search icon");

		click4(dropdowndSearchBy,
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' should be available.</div>",
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' are available.</div>",
				"Search By Dropdown");
		click4(option_UserName, "<div><b>*</b> User Name like textbox should be displated.</div>",
				"<div><b>*</b> User Name like textbox is displated.</div>", "User Name option");
		sendKeys(userName_Textbox, "Enter valid User Name into UserName textbox.", testData.get("UserName"),
				"<div><b>*</b> User Name should be entered and dispalyed into UserName textbox.</div>",
				"User Name.</div>", "UserName textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(dropdowndSearchBy,
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' should be available.</div>",
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' are available.</div>",
				"Search By Dropdown");
		click4(option_EmployeeID, "<div><b>*</b> Employee ID like textbox should be displated.</div>",
				"<div><b>*</b> Employee ID like textbox is displated.</div>", "Employee ID option");
		sendKeys(employee_Textbox, "Enter valid Employee ID into Employee ID textbox.", testData.get("EmployeeId"),
				"<div><b>*</b> Employee ID should be entered and dispalyed into Employee ID textbox.</div>",
				"Employee ID.</div>", "Employee ID textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(dropdowndSearchBy,
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' should be available.</div>",
				"<div><b>*</b> Option to select 'Top 250 Records', 'User Name', 'Employee ID' are available.</div>",
				"Search By Dropdown");
		click4(option_UserName, "<div><b>*</b> User Name like textbox should be displated.</div>",
				"<div><b>*</b> User Name like textbox is displated.</div>", "User Name option");
		sendKeys(userName_Textbox, "Enter valid User Name into UserName textbox.", testData.get("UserName"),
				"<div><b>*</b> User Name should be entered and dispalyed into UserName textbox.</div>",
				"User Name.</div>", "UserName textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(Checkbox, "<div><b>*</b> User Account Status Change Reason window should be displayed.</div>",
				"<div><b>*</b> User Account Status Change Reason window is displayed.</div>)", "Status Check box");
		TimeUtil.shortWait();
		sendKeys(Remarkstextbox, "Enter valid Reason into Reasons textbox.", testData.get("Reasons"),
				"<div><b>*</b> Reasons should be entered and dispalyed into Reasons textbox.</div>", "Reasons.</div>",
				"Reasons textbox");
		click4(RemarksOkbutton, "<div><b>*</b> User Account Status Setting / History screen should be displayed.</div>",
				"<div><b>*</b> User Account Status Setting / History screen is displayed.</div>", "Ok button");
		click4(Submitbutton, "</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"<div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Initiatorpwd1_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click4(EsignProceed, "<div><b>*</b> Confirmation Message should be displayed as User(s) Account Status Updated along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as User(s) Account Status Updated along with Done button.</div>",
				"Proceed button");


	}
	
	
}
