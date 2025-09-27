package com.Automation.Pages.Registration_Role_GlobalProfile_StandardReason_UserGroups_Audit_Trail320V;

import java.util.HashMap;
import java.util.List;
import java.util.Properties;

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
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Role_GlobalProfile_StandardReasons_UserGroupRegistration_320V extends ActionEngine {

	WebElement element = null;
	String xpath;
	Properties prop;
	JavascriptExecutor js = (JavascriptExecutor) driver;

	public static String InitiateRole = "";
	public static String RoleCode;

	public static String getLevel() {

		return InitiateRole;

	}

	public static void setMainDocUniqueCode(String Role) {// Mutator

		InitiateRole = Role;
	}

	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String StandredRemarks_Reasons) {
		Uniquecode = StandredRemarks_Reasons;
	}

	String Currentdate = getCurrentDate("dd-MMM-yyyy");

	ESign esign = PageFactory.initElements(driver, ESign.class);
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

	@FindBy(xpath = "//a[@id='DMS_System Manager_Admin & Security_MENU0152_MENU0069']")
	WebElement webmenu_Role;

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement label_Role;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/button[2]")
	WebElement role_ViewExistinghyperlink;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement role_Searchthispageicon;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement role_Searchthispagetextbox;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement role_AdvanceSearchicon;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labeldocrecorsPerPage;

	@FindBy(id = "PageSize")
	WebElement docrecorsPerPage;

	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labeldocpageNumBoxtxt;

	@FindBy(id = "PageNo")
	WebElement docpageNumBoxtxt;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement txtBoxRecPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement txtBoxPageNo;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	@FindBy(id = "select2-SearchType-container")
	WebElement docsearchByDD;

	@FindBy(xpath = "//span[@class='select2-results']/ul[@id='select2-SearchType-results']/child::li[1]")
	WebElement dropdownTop250Records;

	@FindBy(id = "displayBtn")
	WebElement docPrepReqApplyBtn;

	@FindBy(xpath = "//span[@class='select2-results']/ul[@id='select2-SearchType-results']/child::li[2]")
	WebElement dropdownLevel;

	@FindBy(id = "SrhUniqueCode")
	WebElement textboxLevel;

	@FindBy(xpath = "//span[@class='select2-results']/ul[@id='select2-SearchType-results']/child::li[3]")
	WebElement dropdownRole;

	@FindBy(id = "SrhDescription")
	WebElement textbox_Role;

	@FindBy(xpath = "//span[@class='select2-results']/ul[@id='select2-SearchType-results']/child::li[4]")
	WebElement dropdownInitiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']")
	WebElement role_TotalRecordsCounticon;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/child::tr")
	WebElement select_record;

	@FindBy(xpath = "//label[contains(text(),' Level')]/following-sibling::span")
	WebElement viewexiting_Level;

	@FindBy(xpath = "//label[contains(text(),' Role')]/following-sibling::span")
	WebElement viewexiting_Role;

	@FindBy(xpath = "//label[contains(text(),' Category')]/following-sibling::span")
	WebElement viewexiting_Category;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement viewexiting_backbutton;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement backbutton;

	@FindBy(xpath = "//input[@id='RoleRegistration_RoleRegistrationCode']")
	WebElement textbox_LevelReg;

	@FindBy(xpath = "//input[@id='RoleRegistration_RoleRegistrationDesc']")
	WebElement textbox_RoleReg;

	@FindBy(xpath = "//span[@id='select2-RoleRegistration_CategoryId-container']")
	WebElement category_Dropdown;

	@FindBy(xpath = "//ul[@id='select2-RoleRegistration_CategoryId-results']/child::li[2]")
	WebElement category_Technical;

	@FindBy(xpath = "//ul[@id='select2-RoleRegistration_CategoryId-results']/child::li[3]")
	WebElement category_Viewer;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button[@id='btnSubmit_1']")
	WebElement Submit;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	@FindBy(xpath = "//a[text()='Admin & Security']/following-sibling::ul/child::li/a[text()='Audit Trails']")
	WebElement role_AuditTrails;

	@FindBy(xpath = "//a[@id='DMS_System Manager_Admin & Security_MENU0151_A0381']")
	WebElement auditTrails_Role;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement mainpageLabel_Role;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[1]")
	WebElement label_Level;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::tbody/child::tr/child::td[1]")
	WebElement value_Level;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Role']")
	WebElement Role_label;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::tbody/child::tr/child::td[2]")
	WebElement value_Role;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Initiated By']")
	WebElement label_InitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::tbody/child::tr/child::td[3]")
	WebElement value_InitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Initiated On']")
	WebElement label_InitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement initiatedOn_valueInit;

	@FindBy(xpath = "//p[@id='approve-date-1-0']")
	WebElement value_InitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Revision No.']")
	WebElement label_RevisionNo;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::tbody/child::tr/child::td[5]")
	WebElement value_RevisionNo;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement label_MainTitelRole;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]")
	WebElement label_RevisionNumber;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]/following-sibling::span")
	WebElement label_NumberRegistration;

	@FindBy(id = "status_heading1")
	WebElement label_FinalStatus;

	@FindBy(xpath = "//span[@id='caliber-sub-title-2']")
	WebElement label_Events;

	@FindBy(id = "status-message-1-0")
	WebElement label_Initiated;

	@FindBy(id = "approve-name-1-0")
	WebElement value_Initiated;

	@FindBy(id = "approve-date-1-0")
	WebElement value_Date;

	@FindBy(id = "event-text-1-0")
	WebElement label_Remarks_Reasons;

	@FindBy(id = "progress-reports-1-0")
	WebElement value_Remarks_Reasons;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[1]")
	WebElement label_ApprovalRequired;

	@FindBy(xpath = "//div[@id='left-heading-1']/following-sibling::div/child::span[text()='No. of Approvals Required:']")
	WebElement ApprovalRequired_label;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[1]")
	WebElement value_ApprovalRequired;

	@FindBy(xpath = "//div[@id='left-side-1']/descendant::div/following-sibling::div/child::span[text()='No. of Approvals Completed:']")
	WebElement label_ApprovalCompleted;

	@FindBy(xpath = "//div[@id='left-side-1']/descendant::div/following-sibling::div/child::span[text()='No. of Approvals Completed:']/child::span")
	WebElement value_ApprovalCompleted;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']/child::span")
	WebElement Closeicon;

	// ..............................// Global Profile Registration
	// //................................................................

	@FindBy(xpath = "//a[@id='DMS_System Manager_Admin & Security_MENU0152_MENU0084']")
	WebElement menu_GlobalProfile;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement label_GlobalProfile;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[2]")
	WebElement globalProfile_Role;

	@FindBy(id = "SrhUniqueCode")
	WebElement globalProfile_Roletextbox;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[3]")
	WebElement globalProfile_Category;

	@FindBy(id = "select2-SrhCategory1-container")
	WebElement dropdown_Category;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[2]")
	WebElement technical_Category;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[3]")
	WebElement viewe_Category;

	@FindBy(xpath = "//span[@id='select2-GlobalProfile_CategoryId-container']")
	WebElement Profile_Category;

	@FindBy(xpath = "//ul[@id='select2-GlobalProfile_CategoryId-results']/li[text()='Technical']")
	WebElement Profile_Category_Technical;

	@FindBy(xpath = "//ul[@id='select2-GlobalProfile_CategoryId-results']/li[text()='Viewer']")
	WebElement Profile_Category_Viewer;

	@FindBy(xpath = "//span[@id='select2-GlobalProfile_RoleId-container']")
	WebElement Profile_Role;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement Profile_Roletextbox;

	@FindBy(xpath = "//ul[@id='select2-GlobalProfile_RoleId-results']/child::li")
	WebElement Profile_Rolevalue;

	@FindBy(xpath = "//input[@id='SMDChk_2']")
	WebElement checkbox_last;

	@FindBy(xpath = "//input[@id='SMDChk_32']")
	WebElement checkbox_Master;

	@FindBy(xpath = "//div[@id='1']/div/child::label")
	WebElement checkbox_Configurationlabel;

	@FindBy(xpath = "//div[@id='3']/div/child::label")
	WebElement checkbox_SystemManager;

	@FindBy(xpath = "//input[@id='TrnClsJson']/parent::div/child::button[@id='btnSubmit']")
	WebElement global_Submitbutton;

	// Global Profile Audit Trails.....................................

	@FindBy(id = "DMS_System Manager_Admin & Security_MENU0151_AM0173")
	WebElement globalprofile_AuditTrailsmenu;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement globalprofile_AuditTrail_label;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]")
	WebElement globalprofile_AuditTrail_RevisionNumber;

	@FindBy(xpath = "//div[@class='audit-revision-region-main']/child::span[2]")
	WebElement globalprofile_AuditTrail_Registration;

	@FindBy(xpath = "//label[contains(text(),'Category')]/following-sibling::span")
	WebElement globalprofile_AuditTrail_Categoryvalue;

	@FindBy(xpath = "//label[contains(text(),'Role')]/following-sibling::span")
	WebElement globalprofile_AuditTrail_Rolevalue;

//.......Standard Reasons //......................................................................................	

	@FindBy(id = "DMS_System Manager_Admin & Security_MENU0152_MENU0071")
	WebElement standardReasons_Menu;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement label_StandaredReasons;

	@FindBy(xpath = "//span[@class='select2-results']/ul[@id='select2-SearchType-results']/child::li[3]")
	WebElement dropdownInitiatedBetween_StarndardReasons;

	@FindBy(xpath = "//textarea[@id='StandardReasons_StandardReasonsCode']")
	WebElement starndardReasons_Remarks_Reasonstextbox;

	@FindBy(id = "DMS_System Manager_Admin & Security_MENU0151_AM0146")
	WebElement starndardReasons_AuditTrailsMenu;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement label_StarndardReasons_AuditTrails;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement StarndardReasons_AuditTrails_label;

	@FindBy(xpath = "//label[contains(text(),'Reasons')]/following-sibling::span")
	WebElement value_Reason_AuditTrails;

	// User Group Registration
	// //...............................................................................................................................................

	@FindBy(id = "DMS_System Manager_Admin & Security_MENU0152_MENU0072")
	WebElement menu_UserGroup;

	@FindBy(xpath = "//span[@class='select2-results']/ul[@id='select2-SearchType-results']/child::li[2]")
	WebElement dropdown_UserGroupUniquecode;

	@FindBy(xpath = "//span[@class='select2-results']/ul[@id='select2-SearchType-results']/child::li[3]")
	WebElement dropdown_UserGroupName;

	@FindBy(xpath = "//span[@class='select2-results']/ul[@id='select2-SearchType-results']/child::li[4]")
	WebElement dropdown_UserGroupInitiatedbetween;

	@FindBy(id = "SrhDescription")
	WebElement dropdown_UserGroupNameTextbox;

	@FindBy(xpath = "//input[@id='UserGrp_UserGrpCode']")
	WebElement userGroup_Uniquecode;

	@FindBy(xpath = "//input[@id='UserGrp_UserGrpDesc']")
	WebElement userGroup_Name;

	@FindBy(xpath = "//select[@id='UsrGrp_Left']/parent::div/child::input")
	WebElement userGroup_AvailableUserstextbox;

	@FindBy(id = "UsrGrp_Left_rightAll")
	WebElement userGroup_AvailableUsersArrowbutton;

	@FindBy(xpath = "//input[@id='TrnClsJson']/parent::div/child::button[@id='btnSubmit']")
	WebElement userGroup_Submitbutton;

	// ........................... // User Group Registration AudiTrails//
	// .................................................................//

	@FindBy(id = "DMS_System Manager_Admin & Security_MENU0151_A0542")
	WebElement userGroup_AuditTrailsmenu;

	@FindBy(xpath = "//span[@id='pageTitle']")
	WebElement label_UserGroupAuditTrails;

	@FindBy(xpath = "//label[text()='Unique Code']/parent::div/child::span")
	WebElement value_UniqueCodeAuditTrails;

	@FindBy(xpath = "//label[text()='Name']/parent::div/child::span")
	WebElement value_NameAuditTrails;

	@FindBy(xpath = "//label[text()='Selected User(s)']/parent::div/child::span")
	WebElement value_SelctedUsersAuditTrails;

	public void RoleRegistration_320(HashMap<String, String> testData) {

		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);

		}
		String Role = testData.get("Role");
		setUniquecode(Uniquecode = Role + s);
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		click4(menuSystemManger, "</div><b>*</b> List of Available menus should be displayed.</div>",
				"<div><b>*</b> List of Available Menus are displayed.</div>", "System Menager Menu");
		click4(menuAdmin_security,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");

		click4(menu_Initiatite,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Register Role menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Register Role menu is available.</div>",
				"Initiate menu");

		click4(webmenu_Role, "<div><b>*</b> Role Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Role Registration Initiation screen is displayed.</div>", "Register Role menu");
		switchToBodyFrame(driver);
		click4(role_ViewExistinghyperlink, "<div><b>*</b> Role window should be displayed.</div>",
				"</div><b>*</b> Role window is displayed.</div>", "View Existing hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		click2(role_Searchthispageicon, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(role_Searchthispagetextbox, "Enter valid Role into ‘Search this Page’ search textbox.",
				testData.get("Viewexisting_Role"),
				"<div><b>*</b> Role should be entered and displayed into a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, role_TotalRecordsCounticon, "Total Records button", test);
		click2(role_TotalRecordsCounticon, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdownTop250Records, "Top250 Records Dropdown.", test);
		highLightEle(driver, dropdownLevel, "Search By Main Document Type Dropdown.", test);
		highLightEle(driver, dropdownRole, "Description Dropdown.", test);
		highLightEle(driver, dropdownInitiatedBetween, "Initiated Between Dropdown", test);
		click2(dropdownTop250Records, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");

		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdownLevel, "<div><b>*</b> Level textbox should be displayed</div>",
				"<div><b>*</b> Level textbox is displayed.</div>", "Level option");
		sendKeys(textboxLevel, "Enter valid Level into Level textbox", testData.get("Viewexisting_Level"),
				"Level should be entered and displayed into the Level textbox.", "Level", "Level textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");

		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdownRole, "<div><b>*</b> Role Like textbox should be displayed</div>",
				"<div><b>*</b> Role Like textbox is displayed.</div>", "Role option");
		sendKeys(textbox_Role, "Enter valid Role into Role Like textbox", testData.get("Viewexisting_Role"),
				"Role should be entered and displayed into the Role Like textbox.", "Role", "Role Like textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");

		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(dropdownInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdownLevel, "<div><b>*</b> Level textbox should be displayed</div>",
				"<div><b>*</b> Level textbox is displayed.</div>", "Level option");
		sendKeys(textboxLevel, "Enter valid Level into Level textbox", testData.get("Viewexisting_Level"),
				"Level should be entered and displayed into the Level textbox.", "Level", "Level textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click4(select_record, "<div><b>*</b> Role - Particulars window should be displayed.</div>",
				"<div><b>*</b> Role - Particulars window is displayed.</div>", "Role Value hyperlink");
		highLightEle(driver, viewexiting_Level, viewexiting_Level.getText(), test);
		highLightEle(driver, viewexiting_Role, viewexiting_Role.getText(), test);
		highLightEle(driver, viewexiting_Category, viewexiting_Category.getText(), test);
		highLightEle(driver, viewexiting_Category, viewexiting_Category.getText(), test);
		click4(viewexiting_backbutton, "<div><b>*</b> Role window should be displayed.</div>",
				"</div><b>*</b> Role window is displayed.</div>", "Role - Particulars Back button");
		click4(backbutton, "<div><b>*</b> Role Registration Initiation screen should be displayed.</div>",
				"</div><b>*</b> Role Registration Initiation screen is displayed.</div>", "Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		sendKeys(textbox_LevelReg, "Enter valid Level into Level texbox.", testData.get("Level"),
				"Entered data should be displayed into Level textbox.", "Level", "Level Textbox");
		sendKeys(textbox_RoleReg, "Enter valid Role into Role texbox.", Uniquecode,
				"Entered data should be displayed into Role textbox.", "Role", "Role Textbox");
		click4(category_Dropdown, "<div><b>*</b> Option to select 'Technical' and 'Viewer' should be available.</div>",
				"<div><b>*</b> 'Technical' and 'Viewer' optiones are available.</div>", "Category Dropdown");
		highLightEle(driver, category_Technical, category_Technical.getText(), test);
		highLightEle(driver, category_Viewer, category_Viewer.getText(), test);
		click4(category_Technical, "<div><b>*</b> Selected Category should be displayed.</div>",
				"</div><b>*</b> Selected Category is displayed.</div>", "Technical");
		click4(Submit, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Role Registration Initiated Role {Role} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Role Registration Initiated Role {Role} along with Done button.</div>",
				"Proceed button");
		// .................................. // Save UniqueCode // //
		// ..........................................................
		saveUniqueCode(driver, confirmationTextRevision);
		RoleCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + RoleCode);
		setMainDocUniqueCode(InitiateRole = RoleCode);
		System.out.println("initMainDocUniqueCode=" + InitiateRole);
		highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextRevision, "Confirmation Text Approval.", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to blank page.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to blank page.</div>", "Done button");

	}

//................................... // Role Audit Trails //................................................................................//
	public void Role_AuditTrails_320(HashMap<String, String> testData) {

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
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Audit Trails menu is available.</div>",
				"Admin & Security menu");
		click4(role_AuditTrails,
				"<div><b>*</b> List of available menus should be displayed.</div> <div><b>*</b> Role menu should be available",
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Role menu is available.</div>",
				"AuditTrails menu");
		click4(auditTrails_Role,
				"<div><b>*</b> List of available menus should be displayed.</div> <div><b>*</b> Role Audit Trails screen should be displayed",
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Role Audit Trails screen is displayed.</div>",
				"Role menu");
		switchToBodyFrame(driver);
		highLightEle(driver, mainpageLabel_Role, mainpageLabel_Role.getText(), test);
		String uniquecode = Role_GlobalProfile_StandardReasons_UserGroupRegistration_320V.RoleCode;
		click2(role_Searchthispageicon, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(role_Searchthispagetextbox, "Enter valid Role into ‘Search this Page’ search textbox.", uniquecode,
				"<div><b>*</b> Role should be entered and displayed into a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, role_TotalRecordsCounticon, "Total Records button", test);
		click2(role_TotalRecordsCounticon, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdownTop250Records, "Top250 Records Dropdown.", test);
		highLightEle(driver, dropdownLevel, "Search By Main Document Type Dropdown.", test);
		highLightEle(driver, dropdownRole, "Description Dropdown.", test);
		highLightEle(driver, dropdownInitiatedBetween, "Initiated Between Dropdown", test);
		click2(dropdownTop250Records, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");

		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdownLevel, "<div><b>*</b> Level textbox should be displayed</div>",
				"<div><b>*</b> Level textbox is displayed.</div>", "Level option");
		sendKeys(textboxLevel, "Enter valid Level into Level textbox", testData.get("Level"),
				"Level should be entered and displayed into the Level textbox.", "Level", "Level textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");

		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdownRole, "<div><b>*</b> Role Like textbox should be displayed</div>",
				"<div><b>*</b> Role Like textbox is displayed.</div>", "Role option");
		sendKeys(textbox_Role, "Enter valid Role into Role Like textbox", uniquecode,
				"Role should be entered and displayed into the Role Like textbox.", "Role", "Role Like textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");

		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(dropdownInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Level', 'Role' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdownRole, "<div><b>*</b> Role Like textbox should be displayed</div>",
				"<div><b>*</b> Role Like textbox is displayed.</div>", "Role option");
		sendKeys(textbox_Role, "Enter valid Role into Role Like textbox", uniquecode,
				"Role should be entered and displayed into the Role Like textbox.", "Role", "Role Like textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, label_Level, label_Level.getText(), test);
		highLightEle(driver, value_Level, value_Level.getText(), test);
		highLightEle(driver, Role_label, Role_label.getText(), test);
		highLightEle(driver, value_Role, value_Role.getText(), test);
		highLightEle(driver, label_InitiatedBy, label_InitiatedBy.getText(), test);
		highLightEle(driver, value_InitiatedBy, value_InitiatedBy.getText(), test);
		highLightEle(driver, label_InitiatedOn, label_InitiatedOn.getText(), test);
		highLightEle(driver, initiatedOn_valueInit, initiatedOn_valueInit.getText(), test);
		highLightEle(driver, label_RevisionNo, label_RevisionNo.getText(), test);
		highLightEle(driver, value_RevisionNo, value_RevisionNo.getText(), test);
		highLightEle(driver, label_Level, label_Level.getText(), test);
		highLightEle(driver, value_Level, value_Level.getText(), test);
		click4(value_Level, "<div><b>*</b> Role Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Role Audit Trails screen is displayed.</div>", "Level value");
		driver.switchTo().frame(0);
		highLightEle(driver, label_MainTitelRole, label_MainTitelRole.getText(), test);
		highLightEle(driver, label_RevisionNumber, label_RevisionNumber.getText(), test);
		highLightEle(driver, label_NumberRegistration, label_NumberRegistration.getText(), test);
		highLightEle(driver, viewexiting_Level, viewexiting_Level.getText(), test);
		verifyExactCaption(viewexiting_Level, testData.get("Level"), "Given Level");
		highLightEle(driver, viewexiting_Role, viewexiting_Role.getText(), test);
		verifyExactCaption(viewexiting_Role, uniquecode, "Given Role");
		highLightEle(driver, viewexiting_Category, viewexiting_Category.getText(), test);
		verifyExactCaption(viewexiting_Category, Constants.INITI_CATEGORY_VALUE, "Given Category");
		scrollToViewElement(label_FinalStatus);
		highLightEle(driver, label_FinalStatus, label_FinalStatus.getText(), test);
		highLightEle(driver, label_Events, label_Events.getText(), test);
		highLightEle(driver, label_Initiated, label_Initiated.getText(), test);
		verifyExactCaption(label_Initiated, Constants.INIT_ACTION_LBL, "Initiated");
		highLightEle(driver, value_Initiated, value_Initiated.getText(), test);
		verifyExactCaption(value_Initiated, Constants.INIT_ACTIONBY_VALUE2, "Initiator");
		highLightEle(driver, value_Date, value_Date.getText(), test);
		verifyCaptionContains(value_InitiatedOn, Currentdate, "Date");
		highLightEle(driver, label_Remarks_Reasons, label_Remarks_Reasons.getText(), test);
		verifyExactCaption(label_Remarks_Reasons, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasns");
		highLightEle(driver, value_Remarks_Reasons, value_Remarks_Reasons.getText(), test);
		verifyExactCaption(value_Remarks_Reasons, Constants.BLANK_REMARK, "Remarks/Reasns");
		highLightEle(driver, ApprovalRequired_label, ApprovalRequired_label.getText(), test);
		verifyExactCaption(ApprovalRequired_label, Constants.NoOF_APPROVALS_REQUIREDAS0, "Remarks/Reasns");
//		highLightEle(driver, value_ApprovalRequired, value_ApprovalRequired.getText(), test);
//		verifyExactCaption(value_ApprovalRequired, Constants.NoOF_APPROVALS_REQUIREDAS0, "Remarks/Reasns");
		highLightEle(driver, label_ApprovalCompleted, label_ApprovalCompleted.getText(), test);
		verifyExactCaption(label_ApprovalCompleted, Constants.NoOF_APPROVALS_COMPLETEDAS0, "Remarks/Reasns");
//		highLightEle(driver, value_ApprovalCompleted, value_ApprovalCompleted.getText(), test);
		highLightEle(driver, Closeicon, Closeicon.getText(), test);
		click4(Closeicon, "<div><b>*</b> Screen should redirect to Role Audit Trails screen.</div>",
				"Close icon." + "<div><b>*</b> Screen redirected to Role Audit Trails screen.</div>", "Close icon");
		switchToDefaultContent(driver);
	}

	// ..............................// Global Profile Registration
	// //................................................................

	public void GlobalProfile_Registration_320(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		click4(menuSystemManger, "</div><b>*</b> List of Available menus should be displayed.</div>",
				"<div><b>*</b> List of Available Menus are displayed.</div>", "System Menager Menu");
		click4(menuAdmin_security,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");

		click4(menu_Initiatite,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Global Profile menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Global Profile menu is available.</div>",
				"Initiate menu");

		click4(menu_GlobalProfile,
				"<div><b>*</b> Gllobal Profile Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Global Profile Registration Initiation screen is displayed.</div>",
				"Global Profile menu");
		switchToBodyFrame(driver);
		highLightEle(driver, label_GlobalProfile, label_GlobalProfile.getText(), test);
		click4(role_ViewExistinghyperlink, "<div><b>*</b> Global Profile window should be displayed.</div>",
				"</div><b>*</b> Global Profile window is displayed.</div>", "View Existing hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, role_TotalRecordsCounticon, "Total Records button", test);
		click2(role_TotalRecordsCounticon, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdownTop250Records, "Top250 Records Dropdown.", test);
		highLightEle(driver, globalProfile_Role, "Role.", test);
		highLightEle(driver, globalProfile_Category, "Cateogry.", test);
		highLightEle(driver, dropdownInitiatedBetween, "Initiated Between Dropdown", test);
		click2(dropdownTop250Records, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click2(role_Searchthispageicon, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(role_Searchthispagetextbox, "Enter valid Role into ‘Search this Page’ search textbox.",
				testData.get("Viewexisting_Role"),
				"<div><b>*</b> Role should be entered and displayed into a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Role, "<div><b>*</b> Role textbox should be displayed</div>",
				"<div><b>*</b> Role textbox is displayed.</div>", "Role option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Role into Role textbox", testData.get("Viewexisting_Role"),
				"Role should be entered and displayed into the Role textbox.", "Role", "Role textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");

		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Category, "<div><b>*</b> Category dropdown should be displayed</div>",
				"<div><b>*</b> Category dropdown is displayed.</div>", "Category option");
		click4(dropdown_Category, "<div><b>*</b> Option to select 'Techinical' and 'Viewer' should be available.</div>",
				"<div><b>*</b> Options to select 'Technical' and 'viewer' are available.</div>", "Cateogry dropdown");
		highLightEle(driver, technical_Category, technical_Category.getText(), test);
		highLightEle(driver, viewe_Category, viewe_Category.getText(), test);
		click4(technical_Category, "<div><b>*</b> Selected Category should be displayed.</div>",
				"</div><b>*</b> Selected Category is displayed.</div>", "Technical");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(dropdownInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Role, "<div><b>*</b> Role textbox should be displayed</div>",
				"<div><b>*</b> Role textbox is displayed.</div>", "Role option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Role into Role textbox", testData.get("Viewexisting_Role"),
				"Role should be entered and displayed into the Role textbox.", "Role", "Role textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click4(select_record, "<div><b>*</b> Global Profile - Particulars window should be displayed.</div>",
				"<div><b>*</b> Global Profile - Particulars window is displayed.</div>", "Role Value hyperlink");
		click4(viewexiting_backbutton, "<div><b>*</b> Global Profile window should be displayed.</div>",
				"</div><b>*</b> Global Profile window is displayed.</div>", "Global Profile - Particulars Back button");
		click4(backbutton, "<div><b>*</b> Global Profile Registration Initiation screen should be displayed.</div>",
				"</div><b>*</b> Global Profile Registration Initiation screen is displayed.</div>", "Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click4(Profile_Category, "<div><b>*</b> Option to select 'Techinical' and 'Viewer' should be available.</div>",
				"<div><b>*</b> Options to select 'Technical' and 'viewer' are available.</div>", "Cateogry dropdown");
		highLightEle(driver, Profile_Category_Technical, technical_Category.getText(), test);
		highLightEle(driver, Profile_Category_Viewer, viewe_Category.getText(), test);
		click4(Profile_Category_Technical, "<div><b>*</b> Selected Category should be displayed.</div>",
				"</div><b>*</b> Selected Category is displayed.</div>", "Technical");

		click4(Profile_Role, "<div><b>*</b> Available roles should be displayed.</div>",
				"</div><b>*</b> Available roles are is displayed.</div>", "Role");

		String uniquecode = Role_GlobalProfile_StandardReasons_UserGroupRegistration_320V.RoleCode;
		sendKeys(Profile_Roletextbox, "Enter valid role into Role dropdown textbox", uniquecode,
				"Entered data should be displayed into role textbox", "Role", "Role dropdown textbox");
		click4(Profile_Rolevalue, "<div><b>*</b> List of Home Screen Menu / Sub Menu Items should be displayed.</div>",
				"</div><b>*</b> List of Home Screen Menu / Sub Menu Items are is displayed.</div>", "Role value");

		// Find all checkbox elements by their class name
		List<WebElement> checkboxes = driver
				.findElements(By.xpath("//div[@id='MenuDiv']/descendant::label[text()='Select All']"));

		// Iterate through each checkbox
//		for (WebElement checkbox : checkboxes)
		System.out.println(checkboxes.size());
		for (int i = 0; i < checkboxes.size() - 5; i++) {
			WebElement checkbox = checkboxes.get(i);
			// Check if the checkbox is selected or not
			if (!checkbox.isSelected()) {
				TimeUtil.shortWait();

				// If not selected, click on it to select
				checkbox.click();

			}

		}
		try {
			SelectRadioBtnAndCheckbox(driver, checkbox_last, "Checkbox");
		} catch (Exception e) {

		}

//				scrollToViewElement(global_Submitbutton);
		click4(global_Submitbutton, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Global Profile Registration Initiated Role {Role} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Global Profile Registration Initiated Role {Role} along with Done button.</div>",
				"Proceed button");
		// .................................. // Save UniqueCode // //
		// ..........................................................
		saveUniqueCode(driver, confirmationTextRevision);
		RoleCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + RoleCode);
		setMainDocUniqueCode(InitiateRole = RoleCode);
		System.out.println("initMainDocUniqueCode=" + InitiateRole);
		highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextRevision, "Confirmation Text Approval.", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to blank page.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to blank page.</div>", "Done button");

	}

	public void GlobalProfile_Registration_AuditTrails(HashMap<String, String> testData) {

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
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Audit Trails menu is available.</div>",
				"Admin & Security menu");
		click4(role_AuditTrails,
				"<div><b>*</b> List of available menus should be displayed.</div> <div><b>*</b> Global Profile menu should be available",
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Global Profile menu is available.</div>",
				"AuditTrails menu");
		click4(globalprofile_AuditTrailsmenu,
				"<div><b>*</b> List of available menus should be displayed.</div> <div><b>*</b> Global Profile Audit Trails screen should be displayed",
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Global Profile Audit Trails screen is displayed.</div>",
				"Role menu");
		switchToBodyFrame(driver);
		highLightEle(driver, mainpageLabel_Role, mainpageLabel_Role.getText(), test);
		String uniquecode = Role_GlobalProfile_StandardReasons_UserGroupRegistration_320V.RoleCode;
		click2(role_Searchthispageicon, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(role_Searchthispagetextbox, "Enter valid Role into ‘Search this Page’ search textbox.", uniquecode,
				"<div><b>*</b> Role should be entered and displayed into a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, role_TotalRecordsCounticon, "Total Records button", test);
		click2(role_TotalRecordsCounticon, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdownTop250Records, "Top250 Records Dropdown.", test);
		highLightEle(driver, globalProfile_Role, "Role.", test);
		highLightEle(driver, globalProfile_Category, "Cateogry.", test);
		highLightEle(driver, dropdownInitiatedBetween, "Initiated Between Dropdown", test);
		click2(dropdownTop250Records, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Role, "<div><b>*</b> Role textbox should be displayed</div>",
				"<div><b>*</b> Role textbox is displayed.</div>", "Role option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Role into Role textbox", uniquecode,
				"Role should be entered and displayed into the Role textbox.", "Role", "Role textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");

		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Category, "<div><b>*</b> Category dropdown should be displayed</div>",
				"<div><b>*</b> Category dropdown is displayed.</div>", "Category option");
		click4(dropdown_Category, "<div><b>*</b> Option to select 'Techinical' and 'Viewer' should be available.</div>",
				"<div><b>*</b> Options to select 'Technical' and 'viewer' are available.</div>", "Cateogry dropdown");
		highLightEle(driver, technical_Category, technical_Category.getText(), test);
		highLightEle(driver, viewe_Category, viewe_Category.getText(), test);
		click4(technical_Category, "<div><b>*</b> Selected Category should be displayed.</div>",
				"</div><b>*</b> Selected Category is displayed.</div>", "Technical");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(dropdownInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Role', 'Category' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Role, "<div><b>*</b> Role textbox should be displayed</div>",
				"<div><b>*</b> Role textbox is displayed.</div>", "Role option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Role into Role textbox", uniquecode,
				"Role should be entered and displayed into the Role textbox.", "Role", "Role textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click4(select_record, "<div><b>*</b> Global Profile - Particulars window should be displayed.</div>",
				"<div><b>*</b> Global Profile - Particulars window is displayed.</div>", "Role Value hyperlink");
		driver.switchTo().frame(0);
		highLightEle(driver, globalprofile_AuditTrail_label, globalprofile_AuditTrail_label.getText(), test);
		highLightEle(driver, globalprofile_AuditTrail_RevisionNumber, globalprofile_AuditTrail_RevisionNumber.getText(),
				test);
		highLightEle(driver, globalprofile_AuditTrail_Registration, globalprofile_AuditTrail_Registration.getText(),
				test);
		verifyExactCaption(globalprofile_AuditTrail_Categoryvalue, Constants.INITI_CATEGORY_VALUE, "Given Category");
		verifyExactCaption(globalprofile_AuditTrail_Rolevalue, uniquecode, "Given Role");

		String[] points = { "Document Manager", "Masters", "Department-User Mapping", "Department-User Mapping",
				"Document Repository", "Document Type Mapping", "Document Authorization",
				"Department - User Mapping (Modify)", "Department – User Group Mapping", "Transactions", "My Tasks",
				"Document Preparation Request", "Associated Document Change Request", "Document Status Change",
				"External Document Request Handler", "Print Request", "Reprint Request", "Import", "View/Print Request",
				"Document Return", "Document Transfer", "Document Movement", "Import Troubleshoot",
				"Import Document Termination", "WorkItem Status Change", "Work Transfer",
				"Print Request: Active Documents", "Print Request: Obsolete Documents",
				"Print Request: Inactive Documents", "Document Download List", "Extension of Review Date", "Modify",
				"Document Transfer", "Status Change", "Document Transfer", "Approval", "Document Transfer",
				"Import Troubleshoot", "Import Document Termination", "Work Transfer", "Re-initiate",
				"Document Transfer", "Import Troubleshoot", "Audit Trails", "Document Preparation Request",
				"Document Preparation", "Document Publish", "Print Request", "Reprint Request",
				"External Document Request Handler", "Import", "Department-User Mapping", "Document Authorization",
				"Document Repository", "Department - User Group Mapping", "Associated Document Change Request",
				"External Document Transfer", "Document Status Change", "Document Return", "Document Transfer",
				"Issuance", "Acknowledgement", "Retrieval Request", "Retrieval Confirmation",
				"Reference Document Request", "Reference Document Issuance", "Reference Document Receipt",
				"Reference Document Return", "Reference Document Return Receipt", "Document Destruction Request",
				"Document Destruction", "Import Troubleshoot", "Import Document Termination", "WorkItem Status Change",
				"Work Transfer", "Document Type Mapping", "Extension of Review Date", "Reports", "View Log",
				"Print Log", "Active Documents", "Reprint Log", "Complete Audit Trail", "Obsolete Documents",
				"Master Index", "Print Request Status Report", "RePrint Request Status Report",
				"Document Status Report", "Document List", "Reference Details", "Pendencies",
				"Issuance and Acknowledgement Log", "Retrieval Log", "Reference Document Log",
				"Document Destruction Log", "Inactive Documents", "User Access Privileges", "Document Download Report",
				"Configuration", "Initiate", "Review/Approval Workflow", "PDF Table Generator", "Generic Template",
				"Document Type", "Mail Configuration", "Print Driver", "Document Movement Configuration",
				"Flow Chart URL Config.", "Flow Chart Config.", "Modify", "Document Repository",
				"Review/Approval Workflow", "Generic Template", "PDF Table Generator", "Document Type",
				"Mail Configuration", "Print Driver", "Document Movement Configuration", "Flow Chart URL Config.",
				"Flow Chart Config.", "Status Change", "Document Repository", "Review/Approval Workflow",
				"Generic Template", "Document Type", "Mail Configuration", "Print Driver", "Approval",
				"Document Repository", "Review/Approval Workflow", "Generic Template", "Document Type", "Print Driver",
				"Document Movement Configuration", "Re-initiate", "Document Repository", "Review/Approval Workflow",
				"Generic Template", "Document Type", "Print Driver", "Document Movement Configuration", "Transfer",
				"Document Repository", "Review/Approval Workflow", "Generic Template", "Document Type", "Print Driver",
				"Document Movement Configuration", "Audit Trails", "Review/Approval Workflow", "PDF Table Generator",
				"Generic Template", "Document Type", "Mail Configuration", "Print Driver",
				"Document Movement Configuration", "Flow Chart URL Config.", "Flow Chart Config.", "System Manager",
				"Admin & Security", "Initiate", "Register Role", "Set Global Profile", "Register Standard Reason",
				"Register User Group", "Status Change User Group", "Standard Reason Status Change",
				"User Group Mapping", "Modify", "Set Global Profile", "Set User Profile", "Audit Trails", "Role",
				"Global Profile", "User Profile", "Standard Reasons", "User Group", "User Group Mapping", "Reports",
				"Role Wise Global Profile Report", "Configuration", "Department-User Mapping", "Document Repository",
				"Review/Approval Workflow", "Generic Template", "Document Type", "Document Preparation Request",
				"Document Preparation", "Publish Document(s)", "Print Request", "Reprint Request", "Print Driver",
				"Associated Document Change Request", "Import", "Document Status Change", "Document Transfer",
				"External Document Request Handler", "Document Movement Configuration", "Extension of Review Date",
				"Issuance", "Retrieval Request", "Reference Document Request", "Document Destruction Request",
				"Import Troubleshoot", "Import Document Termination", "WorkItem Status Change", "Work Transfer" };

		// Loop through each point
//		for (String point : points) {
//			// Find the element corresponding to the point
//			for (int i = 0; i <= 205; i++) {
////				 xpath = "//div[@id='CompareTRN']/child::div[3]/child::div[1]/following-sibling::div["+i+"]/descendant::div[contains(text(),'"+point+"')]";
//				xpath="//div[@id='CompareTRN']/child::div[3]/child::div["+i+"]/descendant::div[contains(text(),'"+point+"')]";
////			" + point + "
//
//				// Check if the element is displayed on the page
//			}
//			System.out.println(xpath);
//           element=driver.findElement(By.xpath(xpath));
//			if (element.isDisplayed()) {
//				System.out.println(point + " - Found");
//			} else {
//				System.out.println(point + " - Not Found");
//			}
//
//		}

		for (String point : points) {
			// Build the XPath for the current point
			String xpath = "//div[@id='CompareTRN']/child::div[3]/descendant::*[contains(text(),'" + point + "')]";
//			String xpath2 = "//div[@id='CompareTRN']/child::div[3]/descendant::span[contains(text(),'" + point + "')]";

			// Find the element corresponding to the point
			WebElement element = driver.findElement(By.xpath(xpath));
//			WebElement element2 = driver.findElement(By.xpath(xpath2));
			// Check if the element is displayed on the page
			if (element.isDisplayed()) {
				System.out.println(point + " - Found");
//				verifyExactCaption(element, point, "");
			}
//			} else if (!element.isDisplayed() || element2.isDisplayed()) {
//				
//					System.out.println(point + " - Found");
//				}
			else {
				System.out.println(point + " - notFound");
			}
		}

//		for (String point : points) {
//		    // Build the XPath for the current point
//		    String xpath = "//div[@id='CompareTRN']/child::div[3]/descendant::div[contains(text(),'" + point + "')]";
//		    String xpath2 = "//div[@id='CompareTRN']/child::div[3]/descendant::span[contains(text(),'" + point + "')]";
//
//		    // Find the elements corresponding to the points
//		    WebElement element = null;
//		    WebElement element2 = null;
//		    try {
//		        element = driver.findElement(By.xpath(xpath));
//		    } catch (NoSuchElementException e) {
//		        // Do nothing
//		    }
//		    try {
//		        element2 = driver.findElement(By.xpath(xpath2));
//		    } catch (NoSuchElementException e) {
//		        // Do nothing
//		    }
//
//		    // Check if at least one of the elements is displayed on the page
//		    if ((element != null || element.isDisplayed()) || (element2 != null || !element2.isDisplayed())) {
//		        System.out.println(point + " - Found");
//		    } else if ((element == null || !element.isDisplayed()) && (element2 != null || element2.isDisplayed())) {
//		        System.out.println(point + " - Found");
//		    } else {
//		        System.out.println(point + " - notFound");
//		    }
//		}

		scrollToViewElement(label_FinalStatus);
		highLightEle(driver, label_FinalStatus, label_FinalStatus.getText(), test);
		highLightEle(driver, label_Events, label_Events.getText(), test);
		highLightEle(driver, label_Initiated, label_Initiated.getText(), test);
		verifyExactCaption(label_Initiated, Constants.INIT_ACTION_LBL, "Initiated");
		highLightEle(driver, value_Initiated, value_Initiated.getText(), test);
		verifyExactCaption(value_Initiated, Constants.INIT_ACTIONBY_VALUE2, "Initiator");
		highLightEle(driver, value_Date, value_Date.getText(), test);
		verifyCaptionContains(value_InitiatedOn, Currentdate, "Date");
		highLightEle(driver, label_Remarks_Reasons, label_Remarks_Reasons.getText(), test);
		verifyExactCaption(label_Remarks_Reasons, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasns");
		highLightEle(driver, value_Remarks_Reasons, value_Remarks_Reasons.getText(), test);
		verifyExactCaption(value_Remarks_Reasons, Constants.BLANK_REMARK, "Remarks/Reasns");
		highLightEle(driver, label_ApprovalRequired, label_ApprovalRequired.getText(), test);
		verifyExactCaption(label_ApprovalRequired, Constants.NoOF_APPROVALS_REQUIREDAS0, "Remarks/Reasns");
//		highLightEle(driver, value_ApprovalRequired, value_ApprovalRequired.getText(), test);
//		verifyExactCaption(value_ApprovalRequired, Constants.NoOF_APPROVALS_REQUIREDAS0, "Remarks/Reasns");
		highLightEle(driver, label_ApprovalCompleted, label_ApprovalCompleted.getText(), test);
		verifyExactCaption(label_ApprovalCompleted, Constants.NoOF_APPROVALS_COMPLETEDAS0, "Remarks/Reasns");
//		highLightEle(driver, value_ApprovalCompleted, value_ApprovalCompleted.getText(), test);
		highLightEle(driver, Closeicon, Closeicon.getText(), test);
		click4(Closeicon, "<div><b>*</b> Screen should redirect to Role Audit Trails screen.</div>",
				"Close icon." + "<div><b>*</b> Screen redirected to Role Audit Trails screen.</div>", "Close icon");
		switchToDefaultContent(driver);
	}

//..................................// 	StandardReasons_Registration //...............................................................................
	public void StandardReasons_Registration(HashMap<String, String> testData) {

		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);

		}
		String StandredRemarks_Reasons = testData.get("StandredRemarks_Reasons");
		setUniquecode(Uniquecode = StandredRemarks_Reasons + s);

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		click4(menuSystemManger, "</div><b>*</b> List of Available menus should be displayed.</div>",
				"<div><b>*</b> List of Available Menus are displayed.</div>", "System Menager Menu");
		click4(menuAdmin_security,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");

		click4(menu_Initiatite,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Register Standard Reasons menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Register Standard Reasons menu is available.</div>",
				"Initiate menu");

		click4(standardReasons_Menu,
				"<div><b>*</b> Standard Reasons Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Standard Reasons Registration Initiation screen is displayed.</div>",
				"Register Standard Reasons menu");
		switchToBodyFrame(driver);
		highLightEle(driver, label_StandaredReasons, label_StandaredReasons.getText(), test);
		click4(role_ViewExistinghyperlink,
				"<div><b>*</b> Standard Reasons Registration of New Standard Reason window should be displayed.</div>",
				"</div><b>*</b> Standard Reasons Registration of New Standard Reason window is displayed.</div>",
				"View Existing hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, role_TotalRecordsCounticon, "Total Records button", test);
		click2(role_TotalRecordsCounticon, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdownTop250Records, "Top250 Records Dropdown.", test);
		highLightEle(driver, globalProfile_Role, "Role.", test);
//		highLightEle(driver, globalProfile_Category, "Cateogry.", test);
		highLightEle(driver, dropdownInitiatedBetween_StarndardReasons, "Initiated Between Dropdown", test);
		click2(dropdownTop250Records, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click2(role_Searchthispageicon, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(role_Searchthispagetextbox, "Enter valid UniqueCode into ‘Search this Page’ search textbox.",
				testData.get("ExistingReasons"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Search this page textbox");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Role, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Unique Code into Unique Code textbox",
				testData.get("ExistingReasons"),
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(dropdownInitiatedBetween_StarndardReasons, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Role, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Unique Code into Unique Code textbox",
				testData.get("ExistingReasons"),
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click4(select_record, "<div><b>*</b> Standard Reasons - Particulars window should be displayed.</div>",
				"<div><b>*</b> Standard Reasons - Particulars window is displayed.</div>", "Unique Code hyperlink");

		click4(viewexiting_backbutton, "<div><b>*</b> Standard Reasons window should be displayed.</div>",
				"</div><b>*</b> Standard Reasons window is displayed.</div>",
				"Global Profile - Particulars Back button");
		click4(backbutton,
				"<div><b>*</b> Standard Reasons Registration of New Standard Reason screen should be displayed.</div>",
				"</div><b>*</b> Standard Reasons Registration of New Standard Reason screen is displayed.</div>",
				"Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		sendKeys(starndardReasons_Remarks_Reasonstextbox,
				"Enter valid Remarks / Reasons into Remarks / Reasons textbox", Uniquecode,
				"Remarks / Reasons should be entered and displayed into the Remarks / Reasons textbox.",
				"Remarks / Reasons", "Remarks / Reasons textbox");
		click4(global_Submitbutton, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Standard Reasons Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Standard Reasons Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		// .................................. // Save UniqueCode // //
		// ..........................................................
		saveUniqueCode(driver, confirmationTextRevision);
		RoleCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + RoleCode);
		setMainDocUniqueCode(InitiateRole = RoleCode);
		System.out.println("initMainDocUniqueCode=" + InitiateRole);
		highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextRevision, "Confirmation Text Approval.", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to blank page.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to blank page.</div>", "Done button");

	}

	// ..................................// StandardReasons_Registration_AuditTrails
	// //...............................................................................

	public void StandardReasons_Registration_AuditTrails(HashMap<String, String> testData) {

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
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Audit Trails menu is available.</div>",
				"Admin & Security menu");
		click4(role_AuditTrails,
				"<div><b>*</b> List of available menus should be displayed.</div> <div><b>*</b> Standard Reasons menu should be available",
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Standard Reasons menu is available.</div>",
				"AuditTrails menu");
		click4(starndardReasons_AuditTrailsMenu,
				"<div><b>*</b> Standard Reasons Audit Trails screen should be displayed",
				"<div><b>*</b> Standard Reasons Audit Trails screen is displayed.</div>", "Standard Reasons menu");
		switchToBodyFrame(driver);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, role_TotalRecordsCounticon, "Total Records button", test);
		click2(role_TotalRecordsCounticon, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdownTop250Records, "Top250 Records Dropdown.", test);
		highLightEle(driver, globalProfile_Role, "Role.", test);
//	highLightEle(driver, globalProfile_Category, "Cateogry.", test);
		highLightEle(driver, dropdownInitiatedBetween_StarndardReasons, "Initiated Between Dropdown", test);
		click2(dropdownTop250Records, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//	highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click2(role_Searchthispageicon, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = Role_GlobalProfile_StandardReasons_UserGroupRegistration_320V.RoleCode;
		sendKeys(role_Searchthispagetextbox, "Enter valid UniqueCode into ‘Search this Page’ search textbox.",
				uniquecode, "<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>",
				"Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Role, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Unique Code into Unique Code textbox", uniquecode,
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//	highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(dropdownInitiatedBetween_StarndardReasons, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//	highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(globalProfile_Role, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Unique Code into Unique Code textbox", uniquecode,
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//	highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click4(select_record, "<div><b>*</b> Standard Reasons - Particulars window should be displayed.</div>",
				"<div><b>*</b> Standard Reasons - Particulars window is displayed.</div>",
				"Unique Code Value hyperlink");
		driver.switchTo().frame(0);
		highLightEle(driver, StarndardReasons_AuditTrails_label, "StarndardReasons_AuditTrails_label", test);
		highLightEle(driver, label_RevisionNumber, label_RevisionNumber.getText(), test);
		highLightEle(driver, label_NumberRegistration, label_NumberRegistration.getText(), test);
		verifyExactCaption(value_Reason_AuditTrails, uniquecode, "Uniquecode");
		scrollToViewElement(label_FinalStatus);
		highLightEle(driver, label_FinalStatus, label_FinalStatus.getText(), test);
		highLightEle(driver, label_Events, label_Events.getText(), test);
		highLightEle(driver, label_Initiated, label_Initiated.getText(), test);
		verifyExactCaption(label_Initiated, Constants.INIT_ACTION_LBL, "Initiated");
		highLightEle(driver, value_Initiated, value_Initiated.getText(), test);
		verifyExactCaption(value_Initiated, Constants.INIT_ACTIONBY_VALUE2, "Initiator");
		highLightEle(driver, value_Date, value_Date.getText(), test);
		verifyCaptionContains(value_InitiatedOn, Currentdate, "Date");
		highLightEle(driver, label_Remarks_Reasons, label_Remarks_Reasons.getText(), test);
		verifyExactCaption(label_Remarks_Reasons, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasns");
		highLightEle(driver, value_Remarks_Reasons, value_Remarks_Reasons.getText(), test);
		verifyExactCaption(value_Remarks_Reasons, Constants.BLANK_REMARK, "Remarks/Reasns");
		highLightEle(driver, label_ApprovalRequired, label_ApprovalRequired.getText(), test);
		verifyExactCaption(label_ApprovalRequired, Constants.NoOF_APPROVALS_REQUIREDAS0, "Remarks/Reasns");
//		highLightEle(driver, value_ApprovalRequired, value_ApprovalRequired.getText(), test);
//		verifyExactCaption(value_ApprovalRequired, Constants.NoOF_APPROVALS_REQUIREDAS0, "Remarks/Reasns");
		highLightEle(driver, label_ApprovalCompleted, label_ApprovalCompleted.getText(), test);
		verifyExactCaption(label_ApprovalCompleted, Constants.NoOF_APPROVALS_COMPLETEDAS0, "Remarks/Reasns");
//		highLightEle(driver, value_ApprovalCompleted, value_ApprovalCompleted.getText(), test);
		highLightEle(driver, Closeicon, Closeicon.getText(), test);
		click4(Closeicon, "<div><b>*</b> Screen should redirect to Role Audit Trails screen.</div>",
				"Close icon." + "<div><b>*</b> Screen redirected to Role Audit Trails screen.</div>", "Close icon");
		switchToDefaultContent(driver);
	}

	// ............................ User Group Registration
	// //.........................................................................

	public void UserGroup_Registration(HashMap<String, String> testData) {

		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);

		}
		String UserGroupvalue = testData.get("UserGroupvalue");
		setUniquecode(Uniquecode = UserGroupvalue + s);

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		click4(menuSystemManger, "</div><b>*</b> List of Available menus should be displayed.</div>",
				"<div><b>*</b> List of Available Menus are displayed.</div>", "System Menager Menu");
		click4(menuAdmin_security,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");

		click4(menu_Initiatite,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Register User Group menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Register User Group menu is available.</div>",
				"Initiate menu");

		click4(menu_UserGroup, "<div><b>*</b> User Group Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> User Group Registration Initiation screen is displayed.</div>",
				"Register Standard Reasons menu");
		switchToBodyFrame(driver);
		highLightEle(driver, label_StandaredReasons, label_StandaredReasons.getText(), test);
		click4(role_ViewExistinghyperlink, "<div><b>*</b> User Group window should be displayed.</div>",
				"</div><b>*</b> User Group window is displayed.</div>", "View Existing hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, role_TotalRecordsCounticon, "Total Records button", test);
		click2(role_TotalRecordsCounticon, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', 'Name' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', 'Name' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdownTop250Records, "Top250 Records Dropdown.", test);
		highLightEle(driver, dropdown_UserGroupUniquecode, "Role.", test);
		highLightEle(driver, dropdown_UserGroupName, "Cateogry.", test);
		highLightEle(driver, dropdown_UserGroupInitiatedbetween, "Initiated Between Dropdown", test);
		click2(dropdownTop250Records, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click2(role_Searchthispageicon, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(role_Searchthispagetextbox, "Enter valid UniqueCode into ‘Search this Page’ search textbox.",
				testData.get("ExistingUserGroupvalue"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Search this page textbox");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdown_UserGroupUniquecode, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Unique Code into Unique Code textbox",
				testData.get("ExistingUserGroupvalue"),
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdown_UserGroupName, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(dropdown_UserGroupNameTextbox, "Enter valid Name into Name Like textbox",
				testData.get("ExistingUserGroupName"),
				"Name should be entered and displayed into the Name Like textbox.", "Name", "Name Like textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(dropdown_UserGroupInitiatedbetween, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdown_UserGroupUniquecode, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Unique Code into Unique Code textbox",
				testData.get("ExistingUserGroupvalue"),
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click4(select_record, "<div><b>*</b> User Group - Particulars window should be displayed.</div>",
				"<div><b>*</b> User Group - Particulars window is displayed.</div>", "Unique Code Value hyperlink");

		click4(viewexiting_backbutton, "<div><b>*</b> User Group window should be displayed.</div>",
				"</div><b>*</b> User Group window is displayed.</div>", "User Group- Particulars Back button");
		click4(backbutton, "<div><b>*</b> User Group Registration Initiation screen should be displayed.</div>",
				"</div><b>*</b> User Group Registration Initiation screen is displayed.</div>", "Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		sendKeys(userGroup_Uniquecode, "Enter valid Unique Code into Unique Code textbox", Uniquecode,
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		sendKeys(userGroup_Name, "Enter valid Name into Name textbox", testData.get("UserGroupName"),
				"Name should be entered and displayed into the Name textbox.", "Name", "Name textbox");

		sendKeys(userGroup_AvailableUserstextbox, "Enter valid User Name into Available User(s) textbox",
				testData.get("UserName"),
				"User Name should be entered and displayed into the Available User(s) textbox.", "Name",
				"Available User(s) textbox");
		TimeUtil.shortWait();
		click4(userGroup_AvailableUsersArrowbutton,
				"<div><b>*</b> User should be moved from Available User(s)list to Selected User(s)list.</div>",
				"<div><b>*</b> User should be moved from Available User(s)list to Selected User(s)list.</div>",
				"First Arrow button");
		click4(global_Submitbutton, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
//				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
//		click2(EsignProceed, "Click on Proceed button.",
//				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as User Group Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
//				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as User Group Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
//				"Proceed button");
		// .................................. // Save UniqueCode // //
		// ..........................................................
		saveUniqueCode(driver, confirmationTextRevision);
		RoleCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + RoleCode);
		setMainDocUniqueCode(InitiateRole = RoleCode);
		System.out.println("initMainDocUniqueCode=" + InitiateRole);
		highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextRevision, "Confirmation Text Approval.", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to blank page.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to blank page.</div>", "Done button");

	}

	// ........................... // User Group Registration AudiTrails//
	// .................................................................//

	public void UserRefistration_AuditTrails(HashMap<String, String> testData) {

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
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Audit Trails menu is available.</div>",
				"Admin & Security menu");
		click4(role_AuditTrails,
				"<div><b>*</b> List of available menus should be displayed.</div> <div><b>*</b> Register User Group menu should be available",
				"<div><b>*</b> List of available menus are displayed.</div> <div><b>*</b> Register User Group menu is available.</div>",
				"AuditTrails menu");
		click4(userGroup_AuditTrailsmenu, "<div><b>*</b> User Group Audit Trails screen should be displayed",
				"<div><b>*</b> User Group Audit Trails screen is displayed.</div>", "User Group menu");
		switchToBodyFrame(driver);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, role_TotalRecordsCounticon, "Total Records button", test);
		click2(role_TotalRecordsCounticon, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);

		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', 'Name' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', 'Name' and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdownTop250Records, "Top250 Records Dropdown.", test);
		highLightEle(driver, dropdown_UserGroupUniquecode, "Role.", test);
		highLightEle(driver, dropdown_UserGroupName, "Cateogry.", test);
		highLightEle(driver, dropdown_UserGroupInitiatedbetween, "Initiated Between Dropdown", test);
		click2(dropdownTop250Records, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click2(role_Searchthispageicon, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = Role_GlobalProfile_StandardReasons_UserGroupRegistration_320V.RoleCode;
		sendKeys(role_Searchthispagetextbox, "Enter valid UniqueCode into ‘Search this Page’ search textbox.",
				uniquecode, "<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>",
				"Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdown_UserGroupUniquecode, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Unique Code into Unique Code textbox", uniquecode,
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdown_UserGroupName, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(dropdown_UserGroupNameTextbox, "Enter valid Name into Name Like textbox",
				testData.get("UserGroupName"), "Name should be entered and displayed into the Name Like textbox.",
				"Name", "Name Like textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(dropdown_UserGroupInitiatedbetween, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code' and Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> 'Top 250 records', 'Unique Code', and Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click4(dropdown_UserGroupUniquecode, "<div><b>*</b> Unique Code textbox should be displayed</div>",
				"<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
		sendKeys(globalProfile_Roletextbox, "Enter valid Unique Code into Unique Code textbox", uniquecode,
				"Unique Code should be entered and displayed into the Unique Code textbox.", "Unique Code",
				"Unique Code textbox");
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(role_TotalRecordsCounticon, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		click4(select_record, "<div><b>*</b> User Group - Audit Trails window should be displayed.</div>",
				"<div><b>*</b> User Group - Audit Trails window is displayed.</div>", "Unique Code Value hyperlink");
		driver.switchTo().frame(0);
		highLightEle(driver, label_RevisionNumber, label_RevisionNumber.getText(), test);
		highLightEle(driver, label_NumberRegistration, label_NumberRegistration.getText(), test);
		verifyExactCaption(value_UniqueCodeAuditTrails, uniquecode, "Uniquecode");
		verifyExactCaption(value_NameAuditTrails, testData.get("UserGroupName"), "Username");
		verifyExactCaption(value_SelctedUsersAuditTrails, testData.get("UserName"), "UserName");
		scrollToViewElement(label_FinalStatus);
		highLightEle(driver, label_FinalStatus, label_FinalStatus.getText(), test);
		highLightEle(driver, label_Events, label_Events.getText(), test);
		highLightEle(driver, label_Initiated, label_Initiated.getText(), test);
		verifyExactCaption(label_Initiated, Constants.INIT_ACTION_LBL, "Initiated");
		highLightEle(driver, value_Initiated, value_Initiated.getText(), test);
		verifyExactCaption(value_Initiated, Constants.INIT_ACTIONBY_VALUE2, "Initiator");
		verifyCaptionContains(value_InitiatedOn, Currentdate, "Date");
		verifyExactCaption(value_InitiatedOn, Currentdate, "Date");
		highLightEle(driver, label_Remarks_Reasons, label_Remarks_Reasons.getText(), test);
		verifyExactCaption(label_Remarks_Reasons, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasns");
		highLightEle(driver, value_Remarks_Reasons, value_Remarks_Reasons.getText(), test);
		verifyExactCaption(value_Remarks_Reasons, Constants.BLANK_REMARK, "Remarks/Reasns");
		highLightEle(driver, label_ApprovalRequired, label_ApprovalRequired.getText(), test);
		verifyExactCaption(label_ApprovalRequired, Constants.NoOF_APPROVALS_REQUIREDAS0, "Remarks/Reasns");
//		highLightEle(driver, value_ApprovalRequired, value_ApprovalRequired.getText(), test);
//		verifyExactCaption(value_ApprovalRequired, Constants.NoOF_APPROVALS_REQUIREDAS0, "Remarks/Reasns");
		highLightEle(driver, label_ApprovalCompleted, label_ApprovalCompleted.getText(), test);
		verifyExactCaption(label_ApprovalCompleted, Constants.NoOF_APPROVALS_COMPLETEDAS0, "Remarks/Reasns");
//		highLightEle(driver, value_ApprovalCompleted, value_ApprovalCompleted.getText(), test);
		highLightEle(driver, Closeicon, Closeicon.getText(), test);
		click4(Closeicon, "<div><b>*</b> Screen should redirect to Role Audit Trails screen.</div>",
				"Close icon." + "<div><b>*</b> Screen redirected to Role Audit Trails screen.</div>", "Close icon");
		switchToDefaultContent(driver);
	}

}
