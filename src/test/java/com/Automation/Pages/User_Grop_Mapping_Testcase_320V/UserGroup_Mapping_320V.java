package com.Automation.Pages.User_Grop_Mapping_Testcase_320V;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class UserGroup_Mapping_320V extends ActionEngine {
	JavascriptExecutor js = (JavascriptExecutor) driver;
	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);
	String SkipThisFieldText = "null";
	WebElement Ele;

	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	@FindBy(xpath = "//div[@class='arrow-left position-absolute']/following-sibling::a[text()='System Manager']")
	WebElement menuSystemManger;

	@FindBy(xpath = "//a[text()='Admin & Security']")
	WebElement menuAdmin_security;

	@FindBy(xpath = "//a[text()='Admin & Security']/following-sibling::ul/child::li/a[text()='Initiate']")
	WebElement menu_Initiatite;

	@FindBy(xpath = "//a[@id='DMS_System Manager_Admin & Security_MENU0152_MENU0095']")
	WebElement webmenu_UsergroupMapping;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement btnClientSearch;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBoxClientSearch;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblRecordsPerPage;

	// records per page text box
	@FindBy(xpath = "//input[@id='PageSize']")
	WebElement txtBoxRecPerPage;

	@FindBy(xpath = "//span[@id='PageSize-error']")
	WebElement errRecPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblpageNo;

	// text box page no
	@FindBy(xpath = "//input[@id='PageNo']")
	WebElement txtBoxPageNo;

	@FindBy(xpath = "//span[@id='PageNo-error']")
	WebElement errPageNNo;

	// search by label
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='User ID']")
	WebElement labelUserId;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement useridTextbox;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='User Name']")
	WebElement labelUserName;

	@FindBy(id = "SrhDescription")
	WebElement textboxUSername;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='Role']")
	WebElement labelRole;

	@FindBy(id = "SrhDescription2")
	WebElement textboxRole;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/tr/child::td/a")
	WebElement useridvalue;

	@FindBy(xpath = "//input[@id='UserGrpMapWithUser_Description']")
	WebElement Descriptiontextbox;

	@FindBy(xpath = "//input[@id='SearchTxt']")
	WebElement uniquecodetextbox;

	@FindBy(id = "UserGrpMapWithUser_userGroupLists_150__NewChkSelected")
	WebElement unicodecheckbox;

	@FindBy(xpath = "//textarea[@id='UserGrpMapWithUser_Remarks']")
	WebElement remarkes_reasonstextbox;

	@FindBy(xpath = "//input[@id='TrnClsJson']/parent::div/child::button[@id='btnSubmit']")
	WebElement usergroupsubmitbutton;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

// UserGroupMapping Audit Trails//...........................

	@FindBy(xpath = "//ul[@id='DMS_System Manager_Admin & Security']/child::li/child::a[text()='Audit Trails']")
	WebElement usrgroupmapping_AuditTrailsMenu;

	@FindBy(xpath = "//a[@id='DMS_System Manager_Admin & Security_MENU0151_MENU0095']")
	WebElement usrgroupmapping_AuditTrailsUsergroupmenu;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='Description']")
	WebElement usrgroupmapping_AuditTrailsdescription;

	@FindBy(id = "SrhDescription")
	WebElement usrgroupmapping_Descriptiontextbox;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='Initiated Between']")
	WebElement usrgroupmapping_AuditTrailsInitiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement audit_Userid;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement audit_Useridvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement audit_Description;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement audit_Descriptionvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement audit_InitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[3]")
	WebElement audit_InitiatedByvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement audit_InitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement audit_InitiatedOnvalue;

	@FindBy(xpath = "//input[@id='revCount']/preceding-sibling::div[1]/descendant::label")
	WebElement audit_Modificationtab;

	@FindBy(xpath = "//button[@id='AuditEventModal_View']")
	WebElement audit_ModificationProceedbutton;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement audit_labelUserGroupmapping;

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/following-sibling::div")
	WebElement audit_labelUserGroupmappingcrossicon;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]")
	WebElement audit_labelUserGroupmappingrevisionNo;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]/following-sibling::span")
	WebElement audit_labelUserGroupmappingModivicationNO;

	@FindBy(xpath = "//div[@id='CompareTRN']/div[2]/descendant::span[1]")
	WebElement audit_labelUserGroupmappingUniquecodevalue;

	@FindBy(xpath = "//label[text()='Description']/parent::div/child::span")
	WebElement audit_labelUserGroupmappingDescriptionvalue;

	@FindBy(id = "status_heading1")
	WebElement audit_labelfinalstatus;

	@FindBy(xpath = "//h6[@id='status_heading1']/parent::div/child::div/child::span")
	WebElement audit_labelEvents;

	@FindBy(id = "status-message-1-0")
	WebElement audit_labelInitiated;

	@FindBy(id = "approve-name-1-0")
	WebElement audit_valueInitiated;

	@FindBy(id = "approve-date-1-0")
	WebElement audit_DateInitiated;

	@FindBy(id = "event-text-1-0")
	WebElement audit_labelRemarksReasons;

	@FindBy(id = "progress-reports-1-0")
	WebElement audit_valueRemarksReasons;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[1]")
	WebElement audit_approvalsRequired;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[2]")
	WebElement audit_approvalsCompleted;

	public static String initUsername = "";

	public void User_Group_MappingReg_320V(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		click4(menuSystemManger, "</div><b>*</b> List of Available menus should be displayed.</div>",
				"<div><b>*</b> List of Available Menus are displayed.</div>", "System Menager Menu");
		click4(menuAdmin_security,
				"<div><b>*</b> List of available   menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of available   menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");

		click4(menu_Initiatite,
				"<div><b>*</b> List of available   menus should be displayed.</div> <div><b>*</b> User Group Mapping menu should be available.</div>",
				"<div><b>*</b> List of available   menus are displayed.</div> <div><b>*</b> User Group Mapping menu is available.</div>",
				"Initiate menu");

		click4(webmenu_UsergroupMapping, "<div><b>*</b> Users List Screen should be displayed.</div>",
				"<div><b>*</b> Users List screen is displayed.</div>", "User Group Mapping menu");
		switchToBodyFrame(driver);
		click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
		waitForElementVisibile(txtBxSearchThisPage);
		
		sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.",
				testData.get("invaliduserId"),
				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
				"Unique Code ");
		TimeUtil.shortertWait();
		sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.",
				testData.get("validuserid"),
				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
				"Unique Code ");
		
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced search icon");
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced search icon");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		highLightEle(driver, lblRecordsPerPage, "Record Per Page Label", test);
		highLightEle(driver, txtBoxRecPerPage, " Record Per Page Textbox", test);
		highLightEle(driver, lblpageNo, "Page Number Label", test);
		highLightEle(driver, txtBoxPageNo, " Page Number textbox", test);
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		highLightEle(driver, ddSearchBy, "Search By Dropdown", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(labelUserId, "<div><b>*</b> User Id textbox should be displayed.</div>",
				"<div><b>*</b> User Id textbox is displayed.</div>", "User Id option");
		sendKeys(useridTextbox, "Enter invalid User Id into User Id textbox", testData.get("invaliduserId"),
				"Entered data should be displayed in a textbox", "User Id", "User Id textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(labelUserName, "<div><b>*</b> User Name textbox should be displayed.</div>",
				"<div><b>*</b> User Name textbox is displayed.</div>", "User Name option");
		sendKeys(textboxUSername, "Enter invalid User Name into User Name textbox", testData.get("invaliduserName"),
				"Entered data should be displayed in a textbox", "User Name", "User Name textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		sendKeys(textboxUSername, "Enter valid User Name into User Name textbox", testData.get("validuserName"),
				"Entered data should be displayed in a textbox", "User Name", "User Name textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(labelRole, "<div><b>*</b> Role textbox should be displayed.</div>",
				"<div><b>*</b> Role textbox is displayed.</div>", "Role option");
		sendKeys(textboxRole, "Enter invalid Role into Role textbox", testData.get("invalidrole"),
				"Entered data should be displayed in a textbox", "Role", "User Name textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		sendKeys(textboxRole, "Enter valid Role into Role textbox", testData.get("validrole"),
				"Entered data should be displayed in a textbox", "Role", "User Name textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
	
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(labelUserId, "<div><b>*</b> User Id textbox should be displayed.</div>",
				"<div><b>*</b> User Id textbox is displayed.</div>", "User Id option");
		sendKeys(useridTextbox, "Enter valid User Id into User Id textbox", testData.get("validuserid"),
				"Entered data should be displayed in a textbox", "User Id", "User Id textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		TimeUtil.shortWait();
		click4(useridvalue,
				"<div><b>*</b> User Group Mapping Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> User Group Mapping Registration Initiation screen is displayed.</div>",
				"User Id value hyperlink");
		sendKeys(Descriptiontextbox, "Enter valid data into Description textbox", testData.get("description"),
				"Entered data should be displayed in a textbox", "Description", "Description textbox");
		sendKeys(uniquecodetextbox, "Enter valid Unique Code into Unique Code textbox", testData.get("UniqueCode"),
				"Entered data should be displayed in a textbox", "Unique Code", "Unique Code textbox");

		if (unicodecheckbox.isSelected()) {

			click4(unicodecheckbox, "<div><b>*</b> Unique Code value checkbox should be checked.</div>",
					"<div><b>*</b> Unique Code value checkbox is checked.</div>", "Unique Code value checkbox");
		}

		else {
			click4(unicodecheckbox, "<div><b>*</b> Unique Code value checkbox should be Unchecked.</div>",
					"<div><b>*</b> Unique Code value checkbox is Unchecked.</div>", "Unique Code value checkbox");
		}

		sendKeys(remarkes_reasonstextbox, "Enter valid data into Remarks / Reasons textbox",
				testData.get("remarks_reasons"), "Entered data should be displayed in a textbox", "Reamrks / Reasons",
				"Unique Code textbox");
		click4(usergroupsubmitbutton, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");

		TimeUtil.shortWait();

		WebElement ele = driver.findElement(By.xpath("//input[@id='UserESignUName']"));
		initUsername = ele.getAttribute("value");
		System.out.println(initUsername);

		ESign esign = PageFactory.initElements(driver, ESign.class);
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				"<div><b>*</b> User Group Mapping Registration Initiated User"
						+ "Id:{User Id} should be displayed as confirmation message.</div>",
				"<div><b>*</b>User Group Mapping Registration Initiated User"
						+ "Id:{User Id} is displayed as confirmation message..</div>");
		TimeUtil.shortWait();

		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> User List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> User List screen is displayed.</div>", "Done button");

	}

	public void User_Group_Mapping_AuditTrails_320V(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		click4(menuSystemManger, "</div><b>*</b> List of Available menus should be displayed.</div>",
				"<div><b>*</b> List of Available Menus are displayed.</div>", "System Menager Menu");
		click4(menuAdmin_security,
				"<div><b>*</b> List of available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");

		click4(usrgroupmapping_AuditTrailsMenu,
				"<div><b>*</b> List of available menus should be displayed.<div><div><b>*</b> User Group Mapping menu should be available.<div>",
				"<div><b>*</b> List of available menus are displayed.<div><div><b>*</b> User Group Mapping menu is available.<div>",
				"Audit Trails Menu");
		click4(usrgroupmapping_AuditTrailsUsergroupmenu,
				"<div><b>*</b> User Group Mapping Audit Trails screen should be displayed.<div>",
				"<div><b>*</b> User Group Mapping Audit Trails screen is displayed.</div>", "User Group Mapping Menu");

		switchToBodyFrame(driver);
		click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
		waitForElementVisibile(txtBxSearchThisPage);
		sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.",
				testData.get("validuserid"),
				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
				"Unique Code ");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced search icon");
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced search icon");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		highLightEle(driver, lblRecordsPerPage, "Record Per Page Label", test);
		highLightEle(driver, txtBoxRecPerPage, " Record Per Page Textbox", test);
		highLightEle(driver, lblpageNo, "Page Number Label", test);
		highLightEle(driver, txtBoxPageNo, " Page Number textbox", test);
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		highLightEle(driver, ddSearchBy, "Search By Dropdown", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(labelUserId, "<div><b>*</b> User Id textbox should be displayed.</div>",
				"<div><b>*</b> User Id textbox is displayed.</div>", "User Id");
		sendKeys(useridTextbox, "Enter invalid User Id into User Id textbox", testData.get("invaliduserId"),
				"Entered data should be displayed in a textbox", "User Id", "User Id textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
						+ " are displayed.</div>",
				"Search By Dropdown");

		click4(usrgroupmapping_AuditTrailsdescription, "<div><b>*</b> Description textbox should be displayed.</div>",
				"<div><b>*</b> Description textbox is displayed.</div>", "Description option");

		sendKeys(usrgroupmapping_Descriptiontextbox, "Enter invalid data into Description textbox",
				testData.get("invaliddescription"), "Entered data should be displayed in a textbox.", "Description",
				"Description textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		sendKeys(usrgroupmapping_Descriptiontextbox, "Enter valid data into Description textbox",
				testData.get("description"), "Entered data should be displayed in a textbox.", "Description",
				"Description textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(usrgroupmapping_AuditTrailsInitiatedBetween, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'Description' and 'Initiated Between'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(labelUserId, "<div><b>*</b> User Id textbox should be displayed.</div>",
				"<div><b>*</b> User Id textbox is displayed.</div>", "User Id");
		sendKeys(useridTextbox, "Enter valid User Id into User Id textbox", testData.get("validuserid"),
				"Entered data should be displayed in a textbox", "User Id", "User Id textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, audit_Userid, "UserId", test);
		highLightEle(driver, audit_Useridvalue, "UserIdValue", test);
		highLightEle(driver, audit_Description, "Description", test);
		highLightEle(driver, audit_Descriptionvalue, "DescriptionValue", test);
		highLightEle(driver, audit_InitiatedBy, "InitiatedBy", test);
		highLightEle(driver, audit_InitiatedByvalue, "InitiatedByvalue", test);
		highLightEle(driver, audit_InitiatedOn, "InitiatedOn", test);
		highLightEle(driver, audit_InitiatedOnvalue, "InitiatedOnvalue", test);
		highLightEle(driver, audit_Userid, "UserId", test);
		click4(audit_Useridvalue, "<div><b></b> Transactions screen should be displayed.</div>",
				"<div><b>*</b> Transactions screen is displayed.<div>", "User Id value");
		driver.switchTo().frame(0);
		scrollToViewElement(audit_Modificationtab);
		click4(audit_Modificationtab, "<div><b></b> Proceed button should be enabled.</div>",
				"<div><b>*</b> Proceed button is enabled.<div>", "Modification tab");
		click4(audit_ModificationProceedbutton,
				"<div><b></b> User Group Mapping - Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> User Group Mapping - Audit Trails screen is displayed.<div>", "Proceed button");
		highLightEle(driver, audit_labelUserGroupmapping, "LabelUserGroupMapping", test);
		highLightEle(driver, audit_labelUserGroupmappingcrossicon, "CrossIconUserGroupMapping", test);
		highLightEle(driver, audit_labelUserGroupmappingrevisionNo, "Revision No.", test);
		highLightEle(driver, audit_labelUserGroupmappingModivicationNO, "Modification No.", test);
		highLightEle(driver, audit_labelUserGroupmappingUniquecodevalue, "Unique Code", test);
		verifyExactCaption(audit_labelUserGroupmappingUniquecodevalue, testData.get("validuserid"), "Uniquecode");
		highLightEle(driver, audit_labelUserGroupmappingDescriptionvalue, "Description", test);
		verifyExactCaption(audit_labelUserGroupmappingDescriptionvalue, testData.get("description"),
				"Description Value");
		scrollToViewElement(audit_labelfinalstatus);
		highLightEle(driver, audit_labelfinalstatus, "Final Status", test);
		highLightEle(driver, audit_labelEvents, "Label Events", test);
		highLightEle(driver, audit_labelInitiated, "Label Initiated", test);
		highLightEle(driver, audit_valueInitiated, "Value Initiated", test);
		verifyExactCaption(audit_valueInitiated, initUsername, "Username");
		highLightEle(driver, audit_DateInitiated, "Initiated Date", test);
		verifyCaptionContains(audit_DateInitiated, currentDate, "Date");
		highLightEle(driver, audit_labelRemarksReasons, "Label Remarks/Reasons", test);
		highLightEle(driver, audit_valueRemarksReasons, "Value Remarks/Reasons", test);
		verifyExactCaption(audit_valueRemarksReasons, testData.get("remarks_reasons"), "Remarks Reasons Value");
		highLightEle(driver, audit_approvalsRequired, "No.Of Approvals Required", test);
		verifyExactCaption(audit_approvalsRequired, Constants.NoOF_APPROVALS_REQUIREDAS0, "No.Of Approvals Required");
		highLightEle(driver, audit_approvalsCompleted, "No.Of Approvals Completed", test);
		verifyExactCaption(audit_approvalsCompleted, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				"No.Of Approvals Completed");
		highLightEle(driver, audit_labelUserGroupmappingcrossicon, "CrossIconUserGroupMapping", test);
		click4(audit_labelUserGroupmappingcrossicon,
				"<div><b>*</b> User Group Mapping Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> User Group Mapping Audit Trails Screen is displayed.</div>", "Close Icon");

	}
}
