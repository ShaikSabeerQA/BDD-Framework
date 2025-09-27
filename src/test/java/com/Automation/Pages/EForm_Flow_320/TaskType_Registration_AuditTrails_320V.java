package com.Automation.Pages.EForm_Flow_320;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class TaskType_Registration_AuditTrails_320V extends ActionEngine {

	// - main Document Code
	public static String initMainDocUniqueCode1 = "";

	String mainDocUniqueCode1;

	public static String getMainDocUniqueCode1() {// Accessor
		return initMainDocUniqueCode1;
	}

	public static void setMainDocUniqueCode1(String mainDocUniqueCode1) {// Mutator
		initMainDocUniqueCode1 = mainDocUniqueCode1;
//				System.out.println("=="+docTitleText);
	}

	public static String InitiateTaskType = "";
	public static String TaskTypeCode;

	
	public static String getLevel() {

		return InitiateTaskType;

	}

	public static void setMainDocUniqueCode(String TaskType) {// Mutator

		InitiateTaskType = TaskType;
	}

	public static String TaskName = "";

	// public static String mainDocUniqueCode2;
	public static String initTaskDocUniqueCode2 = "";
	public static String taskDocUniqueCode2;
	public static String TaskNameUniqueCode = "";
	public static String initTaskDocUniqueCode = "";

	public static String getTaskDocUniqueCode() {

		return initTaskDocUniqueCode;

	}

	public static void setTaskDocUniqueCode(String taskDocUniqueCode) {// Mutator

		initTaskDocUniqueCode = taskDocUniqueCode;

//        System.out.println("=="+docTitleText);

	}

	public static void setTaskNameUnique(String taskUniqueCode) {// Mutator

		TaskNameUniqueCode = taskUniqueCode;

//        System.out.println("=="+docTitleText);

	}

	public static String getTaskName() {
		return TaskName;
	}

	public static void setTaskname(String taskname) {
		TaskName = taskname;
	}

	String Currentdate = getCurrentDate("dd-MMM-yyyy");
	ESign esign = PageFactory.initElements(driver, ESign.class);

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuEformManager)
	WebElement eformManagerMenu;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;
	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUptaskname;

	public static String taskname1;
	public static String taskname2;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/preceding-sibling::a[text() = 'Initiate']")
	WebElement initiateMenu;

	// Audit trails

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/preceding-sibling::a[text() = 'Audit Trails']")
	WebElement auditTrailsMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/child::li/child::div[@class = 'arrow-left position-absolute']/following-sibling::a[text() = 'Task Type']")
	WebElement taskTypeMenu;

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement label_TaskTypeRegistrationicon;

	@FindBy(xpath = "//label[text() = 'Module']/parent::div")
	WebElement label_Module_Document_Managericon;

	@FindBy(xpath = "//label[text() = 'Task Name']")
	WebElement taskNameicon;

	@FindBy(id = "TaskType_TaskTypeCode")
	WebElement taskNameTextBox;

	@FindBy(xpath = "//div[@id = 'screenactionbuttons']/child::button[text() = 'Submit']")
	WebElement submitbutton;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/button[2]")
	WebElement tasktype_ViewExistinghyperlink;

	@FindBy(id = "btnClientSearch")
	WebElement buttonClientSearch;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement tasktype_Searchthispageicon;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement tasktype_Searchthispagetextbox;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement tasktype_AdvanceSearchicon;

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

	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Task Name']")
	WebElement docsearchByTaskName;

	@FindBy(id = "SrhUniqueCode")
	WebElement searchTextbox;

	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Initiated Between']")
	WebElement docsearchByInitiatedBetween;
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//table[@id = 'ListTab']/descendant::tr[@class = 'click-row odd']")
	WebElement taskName;

	@FindBy(xpath = "//a[@class = 'back-button audit-back-button']")
	WebElement backButton;
	
	@FindBy(xpath = "//span[contains(text(),'Document Manager')]")
	WebElement moduleNameValue;
	//div[@class = 'col-3 control-column col-sm-6']/descendant::span
	@FindBy(xpath = "//div[@class = 'col-3 control-column col-sm-6']/descendant::span")
	WebElement taskNameValue;
	

	@FindBy(xpath = "//div[@class = 'd-inline-block']/child::span[@class = 'list-filter-icons popup-close-button iframe-popup-close-button']")
	WebElement btncls;

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;
	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	// Task type audit trails

	@FindBy(xpath = "//tr[@class = 'clickRow odd']/td[1]")
	WebElement slectingTaskName;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement tasktypeauditlbl;

	// audit revision title Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;

	// registration value Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;
	@FindBy(xpath = "//label[contains(text(), 'Module')]")
	WebElement lblModule;
	@FindBy(xpath = "//span[contains(text(), 'Document Manager')]")
	WebElement lbDocumentManager;
	@FindBy(xpath = "//label[contains(text(),'Task Name')]")
	WebElement lbTaskName;
	@FindBy(xpath = "//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6")
	WebElement lblFinalStatusRe_initiate;

	@FindBy(xpath = "//span[@class='inline-block caliber-sub-title-1']")
	WebElement lblEvents;

	@FindBy(xpath = "//p[@class='status-message' and text()='Initiated']")
	WebElement lblInitiated;

	// value initaiated by
	@FindBy(id = "approve-name-1-0")
	WebElement initiated;

	// value initaiated On
	@FindBy(id = "approve-date-1-0")
	WebElement initiatedOn;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-0']")
	WebElement initiatedValue;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-0']")
	WebElement initiateddate;

	@FindBy(id = "event-text-1-0")
	WebElement lbRemarksReasons;

	@FindBy(id = "progress-reports-1-0")
	WebElement remarksReasons;
	@FindBy(xpath = "//span[text() = 'No. of Approvals Required:']")
	WebElement noOFAppReq;

	@FindBy(xpath = "//span[text() = 'No. of Approvals Completed:']")
	WebElement noOFAppCom;
	@FindBy(xpath = "//div[@class = 'sub-page-layout-header-actions']/span[@class = 'popup-close-button']")
	WebElement closeButton;

	// label[contains(text(),'Task Name')]/following-sibling::span
	@FindBy(xpath = "//label[contains(text(),'Task Name')]/following-sibling::span")
	WebElement TaskNameAud;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/li/a[text()= 'Task Type']")
	WebElement taskTypeAuditTrailsMenu;

	@FindBy(xpath = "//span[text() = 'Task Type']")
	WebElement taskTypeLabelAudit;

	@FindBy(xpath = "//span[text() = 'Audit Trails']")
	WebElement taskTypelabelauditTrails;

	public void registerTaskType(HashMap<String, String> testdata) throws Throwable {

		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);

			setTaskname(TaskName = testdata.get("TaskNameTextbox") + s);

			TimeUtil.mediumWait();
			waitForElementVisibile(docsiQIcon);

			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of Available Menus should be dispalyed.</div>"
							+ "<b>*</b> 'Initiate','Modify','Status Change', 'Audit trails' menu is displayed. </div>",
					"<div><b>*</b>  List of Available Menus are dispalyed.</div>"
							+ "<div><b>*</b> 'Initiate','Modify','Status Change', 'Audit trails' menu is displayed.</div>",
					"eform Manager menu");

			highLightEle(driver, initiateMenu, "Initiate", test);

			click4(initiateMenu,
					"<div><b>*</b> 'Task Type','Control Configuration','Field Item Initiation','Eform Table','Eform',Work Allocation Mapping',Custom Validation Function','Mail Configuration' menus should be displayed.</div> "
							+ "<div><b>*</b> TaskType menu should be displayed.</div>",
					"<div><b>*</b> 'Task Type','Control Configuration','Field Item Initiation','Eform Table','Eform',Work Allocation Mapping',Custom Validation Function','Mail Configuration' menus should be displayed.</div> <div>"
							+ "<b>*</b> TaskType menu is displayed.</div>",
					"Initiate menu");

			highLightEle(driver, taskTypeMenu, "tasktype", test);

			click4(taskTypeMenu,

					"<div><b>*</b> Tasktype Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Tasktype Registration Initiation screen is displayed.</div>", "Task Type menu");

			switchToBodyFrame(driver);

			highLightEle(driver, label_TaskTypeRegistrationicon, "Task Type Registration", test);
			
			highLightEle(driver, tasktype_ViewExistinghyperlink, "Task Type View Existing", test);

			
			
			click4(tasktype_ViewExistinghyperlink, "<div><b>*</b> Task Type window should be displayed.</div>",
					"</div><b>*</b> Task type window is displayed.</div>", "View Existing hyperlink");

			TimeUtil.shortWait();

			driver.switchTo().frame(0);

			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");

			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
					"Advanced Search button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);

			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);

			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
			
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter invalid Task name into ‘Search this Page’ textbox.",
					testdata.get("InvalidUniqueCode"),
					"<div><b>*</b> Invalid Task name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"TaskName.</div>", "Search this page textbox");

			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
			highLightEle(driver, labelpageNo, "PageNo.", test);
			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> 'Top 250 Records','Task Name','Initated Between' menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);

			click4(ddAppTopRec,
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records shouldvailable.</div>",
					"Top 250 Records");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");

			

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> 'Top 250 Records','Task Name','Initated Between' menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByTaskName, "Search By Task Name .", test);

			click4(docsearchByTaskName, "<div><b>*</b> Task Name text box should be displayed.</div>",
					"</div><b>*</b> Task Name text box is displayed.</div>",

					"TaskName");

			sendKeys(searchTextbox, "<div><b>*</b> Enter in valid Task name into ‘Task Name’ textbox.",
					testdata.get("InvalidUniqueCode"),
					"<div><b>*</b> task name Should not displayed.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"TaskName.</div>", "SearchBy Task Name textbox");
			TimeUtil.shortWait();

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			// valid Task Name

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> 'Top 250 Records','Task Name','Initated Between' menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByTaskName, "Search By Task Name .", test);

			click4(docsearchByTaskName, "<div><b>*</b> Task Name text box should be displayed.</div>",
					"</div><b>*</b> Task Name text box is displayed.</div>",

					"TaskName");

			sendKeys(searchTextbox, "<div><b>*</b> Enter valid Task name into ‘Task Name’ textbox.",
					testdata.get("TaskName"),
					"<div><b>*</b> task name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"TaskName.</div>", "SearchBy Task Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, buttonClientSearch, "Client Search button", test);

			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					testdata.get("TaskName"),
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByInitiatedBetween, "Search By InitateBetween .", test);

			click2(ddAppInitiatedBetween, "Click on Initiated Between option.",
					CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
					"Initiated Between option");
			highLightEle(driver, iconCalender, "Calender Icon", test);
			click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
					CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
			selectDateInitiatedBtwn(btnApplyCal);

			highLightEle(driver, btnApplyApp, "Apply button", test);
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> 'Top 250 Records','Task Name','Initated Between' menus are displayed. menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");
			highLightEle(driver, docsearchByTaskName, "Search By Task Name.", test);

			click4(docsearchByTaskName, "<div><b>*</b> Task Name text box should be displayed.</div>",
					"</div><b>*</b> Task Name text box is displayed.</div>",

					"TaskName");
			TimeUtil.shortWait();

			sendKeys(searchTextbox, "<div><b>*</b> Enter valid Task name into ‘Task Name’ textbox.",
					testdata.get("TaskName"),
					"<div><b>*</b> task name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"TaskName.</div>", "SearchBy Task Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, taskName, "TaskName.", test);

			click4(taskName, "<div><b>*</b> Task Type Registration details should be displayed.</div>",
					"</div><b>*</b> Task Type Registration details should be displayed.</div>",

					"TaskType");
			
		
			
			highLightEle(driver, moduleNameValue, "Module", test);
			TimeUtil.shortWait();
			highLightEle(driver, taskNameValue, "Task name", test);
			TimeUtil.shortWait();
			highLightEle(driver, backButton, "back arrow button", test);

			click4(backButton, "<div><b>*</b> Task type window is displayed.</div>",
					"</div><b>*</b> Task type window is displayed.</div>",

					"back arrow");
			highLightEle(driver, btncls, "click on close button ", test);
			
			

			click4(btncls, "<div><b>*</b> Task type registration screen should  displayed.</div>",
					"</div><b>*</b>Task type registration screen should  displayed.</div>",

					"Close Button Icon");

			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			highLightEle(driver, label_TaskTypeRegistrationicon, "Task Type Registration", test);

			highLightEle(driver, label_Module_Document_Managericon, "click on close button ", test);

			highLightEle(driver, taskNameicon, "task name label ", test);

			sendKeys(taskNameTextBox, "<div><b>*</b> Enter valid Task name into ‘Task Name’ textbox.", TaskName,
					"<div><b>*</b> task name Should be entered.</di><div><b>*</b>"
							+ "Enter valid Task name into ‘Task Name’ textbox..</div>",
					"TaskName.</div>", "Task Name textbox");
			click4(submitbutton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");

			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
					"<div><b>*</b> Task Type Registration Initiated"
							+ "Task Name:{Task Name} should be displayed as confirmation message",
					"<div><b>*</b> Task Type Registration Initiated"
							+ "Task Name:{Task Name} is displayed as confirmation message");
             
			saveUniqueCode(driver, Confirmationtext);
			TaskTypeCode = ActionEngine.uniqueCode;
			System.out.println("main Document value data=" + TaskTypeCode);
			setMainDocUniqueCode(InitiateTaskType = TaskTypeCode);
			System.out.println("initMainDocUniqueCode=" + InitiateTaskType);
			highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
			highLightEle(driver, Confirmationtext, "Confirmation Text Approval.", test);
			click2(btnDonePopUptaskname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>"
							+ "<div><b>*</b> Screen should redirect to blank page.</div>",
					"Done button.</div>" + "<div><b>*</b> Screen redirected to blank page.</div>", "Done button");

			TimeUtil.shortWait();
			switchToDefaultContent(driver);

			// ---------------------Task type Audit trails-----------------------------------
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Manager menu is available.</div>",
					"Eform manager menu");

			highLightEle(driver, auditTrailsMenu, "Initiate", test);
			click4(auditTrailsMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Audit Trails menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Audit Trails menu is available.</div>",
					"Audit Trails menu");

			highLightEle(driver, taskTypeAuditTrailsMenu, "task type audit trails", test);

			click4(taskTypeAuditTrailsMenu,

					"<div><b>*</b> Tasktype screen should be displayed.</div>",

					"<div><b>*</b> Tasktype screen is displayed.</div>", "Task Type menu");

			switchToBodyFrame(driver);

			highLightEle(driver, taskTypeLabelAudit, "Task Type", test);
			highLightEle(driver, taskTypelabelauditTrails, "Audit Trails", test);

			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");

			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
					"Advanced Search button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);

			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
			highLightEle(driver, labelpageNo, "PageNo.", test);
			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");
			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
			click4(ddAppTopRec,
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records shouldvailable.</div>",
					"Top 250 Records");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");

			// invalid task name

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");
			highLightEle(driver, docsearchByTaskName, "Search By Task Name .", test);

			click4(docsearchByTaskName, "<div><b>*</b> Task Name text box should be displayed.</div>",
					"</div><b>*</b> Task Name text box is displayed.</div>",

					"TaskName");

			sendKeys(searchTextbox, "<div><b>*</b> Enter valid Task name into ‘Task Name’ textbox.",
					testdata.get("TaskName1"),
					"<div><b>*</b> task name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"TaskName.</div>", "SearchBy Task Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			// valid task name

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");
			highLightEle(driver, docsearchByTaskName, "Search By Task Name .", test);

			click4(docsearchByTaskName, "<div><b>*</b> Task Name text box should be displayed.</div>",
					"</div><b>*</b> Task Name text box is displayed.</div>",

					"TaskName");

			String taskname = TaskType_Registration_AuditTrails_320V.TaskTypeCode;

			sendKeys(searchTextbox, "<div><b>*</b> Enter valid Task name into ‘Task Name’ textbox.", taskname,
					"<div><b>*</b> task name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"TaskName.</div>", "SearchBy Task Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
					testdata.get("InvalidUniqueCode"),
					"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
					"TaskName.</div>", "Search this page textbox");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					taskname,
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			TimeUtil.shortWait();
			highLightEle(driver, slectingTaskName, "Click on Task Name value.", test);
			click2(slectingTaskName, "Click on Task name value.",
					"<div><b>*</b> Task name should be clicked.</div><div><b>*</b> Task type Audit Trails screen should be displayed.</div>",
					"Task Name Value.</div><div><b>*</b> Task Type Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
					"Task Name value");

			TimeUtil.mediumWait();
			driver.switchTo().frame(0);
			highLightEle(driver, tasktypeauditlbl, "Task Type Audit Trails - Audit Trails Label", test);

			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
			highLightEle(driver, lblRegValue, "lblRegValue", test);
			highLightEle(driver, lblModule, "lblModule", test);
             
			highLightEle(driver, lbDocumentManager, "DocumentManager", test);
			TimeUtil.shortWait();
			highLightEle(driver, moduleNameValue, "Module", test);
			TimeUtil.shortWait();
			verifyExactCaption(lbDocumentManager, CommonStrings.Document_Manager.getValue(), "Document Manager");
             
			TimeUtil.shortWait();
			
			highLightEle(driver, TaskNameAud, "TaskName", test);
			TimeUtil.mediumWait();
			verifyExactCaption(TaskNameAud, taskname, "TaskName");

			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

			highLightEle(driver, lblEvents, "lblEvents", test);

			highLightEle(driver, lblInitiated, "lblIntiated", test);

			highLightEle(driver, initiated, initiated.getText(), test);

			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");

//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");

			highLightEle(driver, lbRemarksReasons, "lbRemarksReasons", test);
			verifyExactCaption(lbRemarksReasons, CommonStrings.EVENTS_REMARKS_REASON.getValue(), "remarksreasons label");
			highLightEle(driver, remarksReasons, "remarksReasons", test);

			verifyCaptionContains(remarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");

			highLightEle(driver, noOFAppReq, "noOFApp", test);

			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");

			highLightEle(driver, noOFAppReq, "noOFApp", test);

			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");

			click4(closeButton,
					"<div><b>*</b> Click on Close button,Task Type Audit Trails should be displayed.</div>"
							+ " <div><b>*</b>Task Type Audit Trails.</div>",
					"<div><b>*</b> Task Type Audit Trails are displayed.</div> <div>"
							+ "<b>*</b>Task Type Audit Trails.</div>",
					"TaskTypeAuditTrails");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			
			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByInitiatedBetween, "Search By InitateBetween .", test);
			click2(ddAppInitiatedBetween, "Click on Initiated Between option.",
					CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
					"Initiated Between option");
			highLightEle(driver, iconCalender, "Calender Icon", test);
			click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
					CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
			selectDateInitiatedBtwn(btnApplyCal);

			highLightEle(driver, btnApplyApp, "Apply button", test);
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
			switchToDefaultContent(driver);
		}

	}
}
