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

public class Register_ControlConfiguration_AuditTrails_320 extends ActionEngine

{
	public static String ControlName = "";

	public static String Uniquecode = "";

	public static String mainDocUniqueCode;

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuEformManager)
	WebElement eformManagerMenu;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpControlname;
	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;
	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//tr[@class = 'click-row odd']")
	WebElement controlNamevalue;

	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;
	// total records button
	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/preceding-sibling::a[text() = 'Initiate']")
	WebElement initiateMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/child::li/child::div[@class = 'arrow-left position-absolute']/following-sibling::a[text() = 'Control Configuration']")
	WebElement controlConfigurationMenu;

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement label_ControlConfigurationRegistrationicon;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/button[2]")
	WebElement controlConfiguration_ViewExistinghyperlink;

	@FindBy(xpath = "//span[@id = 'pageTitle']/child::span[text() = 'Control Configuration']")
	WebElement controlConfigicon;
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

	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Control Name']")
	WebElement docsearchByControlName;

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Initiated Between']")
	WebElement docsearchByInitiatedBetween;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	
	@FindBy(xpath = "(//div[@id='CompareTRN']/child::div[2]/child::div/child::div/div[1])[1]")
	WebElement controltypevalue;
	
	
	//span[contains(text(),'Department')]
	
	@FindBy(xpath = "(//div[@id='CompareTRN']/child::div[2]/child::div/child::div/div[1])[2]")
	WebElement objecttypeValue;
	
	@FindBy(xpath = "(//div[@id='CompareTRN']/child::div[2]/child::div/child::div/div[1])[3]")
	WebElement controlnamevalue;
	@FindBy(xpath = "//a[@class = 'back-button audit-back-button']")
	WebElement backButton;

	@FindBy(xpath = "//div[@class = 'd-inline-block']/child::span[@class = 'list-filter-icons popup-close-button iframe-popup-close-button']")
	WebElement btncls;

	// --------------Control Type --------------------------

	@FindBy(xpath = "//label[text() = 'Control Type  ']")
	WebElement controlTypeLabel;

	@FindBy(xpath = "//span[@id = 'select2-CtrlTypeDdl-container']")
	WebElement docsearchByCT;

	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'PopUp']")
	WebElement ddAppPopUP;

	@FindBy(xpath = "//label[text() = 'Object Type']")
	WebElement objectTypeLabel;
	@FindBy(xpath = "//label[text() = 'Department']")
	WebElement deptLabel;
	@FindBy(id = "CtrlNameTxt")
	WebElement controlTb;

	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'DropDown List']")
	WebElement ddAppDDL;
	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'CheckBox List']")
	WebElement ddAppCBL;

	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'RadioBtn List']")
	WebElement ddAppRBL;

	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'Work Allocation User Group Type2']")
	WebElement ddAppWAUG;

	@FindBy(xpath = "//label[text() = 'Control Name']")
	WebElement controlnameLabel;

	@FindBy(id = "SrhUniqueCode")
	WebElement controlnametextbox;

	@FindBy(id = "btnSubmit_1")
	WebElement submitButton;

	@FindBy(xpath = "//tr[@class = 'clickRow odd']/td[1]")
	WebElement slectingControlName;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement controlconfigauditlbl;
	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;

	// Control COnfigurations value Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;

	//@FindBy(xpath = "//span[contains(text(),'PopUp')]")
	@FindBy(xpath = "(//div[@id='CompareTRN']/child::div[2]/child::div[1]/div)[1]")
	WebElement controlTypeVal1;
	//@FindBy(xpath = "//span[contains(text(),'DropDown List')]")
	@FindBy(xpath = "(//div[@id='CompareTRN']/child::div[2]/child::div[1]/div)[1]")
	WebElement controlTypeVa12;
	
	//@FindBy(xpath = "//span[contains(text(),'CheckBox List')]")
	@FindBy(xpath = "(//div[@id='CompareTRN']/child::div[2]/child::div[1]/div)[1]")
	WebElement controlTypeVa13;
	
	//@FindBy(xpath = "//span[contains(text(),'Radio Btn List')]")
	@FindBy(xpath = "(//div[@id='CompareTRN']/child::div[2]/child::div[1]/div)[1]")
	WebElement controlTypeVa14;
	
	//label[text() = 'Control Name']/following-sibling::span
	@FindBy(xpath = "//label[text() = 'Control Name']/following-sibling::span")
	WebElement  lbControlName;
	@FindBy(xpath = "//span[contains(text(),'Work Allocation User Group Type2')]")
	WebElement controlTypeVa15;

	//@FindBy(xpath = "//span[contains(text(),'Department')]")
	@FindBy(xpath = "(//div[@id='CompareTRN']/child::div[2]/child::div[1]/div)[2]")
	WebElement objectTypeVal;

	//@FindBy(xpath = "//label[@for = 'ControlConfigurationV1_CntrlCnfgDesc']/following-sibling::span")
	//@FindBy(xpath = "(//label[@for='ControlConfigurationV1_CntrlCnfgDesc']/following-sibling::span")
	
	@FindBy(xpath = "//div[@class  = 'form-group']/descendant::label[text() = 'Control Name']/following-sibling::span")
	WebElement controlNameVal;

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
	
	//String currentTaskAudiitTrails  = getcurrentTaskAudiitTrails ("dd-MMM-yyyy");

	@FindBy(id = "event-text-1-0")
	WebElement lbRemarksReasons;

	@FindBy(id = "progress-reports-1-0")
	WebElement remarksReasons;
	@FindBy(xpath = "//span[contains(text() , 'No. of Approvals Required:')]")
	WebElement noOFAppReq;

	@FindBy(xpath = "//span[text() = 'No. of Approvals Completed:']")
	WebElement noOFAppCom;

	@FindBy(xpath = "//div[@class = 'sub-page-layout-header-actions']/span[@class = 'popup-close-button']")
	WebElement closeButton;

	@FindBy(id = "btnClientSearch")
	WebElement buttonClientSearch;
	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	@FindBy(xpath = "//table[@id = 'ListTab']/descendant::tr[@class = 'click-row odd']")
	WebElement ControlnameValue;

	@FindBy(id = "select2-CtrlTypeDdl-container")
	WebElement controlTypedropdown;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = "//div[@id = 'screenactionbuttons']/child::button[text() = 'Submit']")
	WebElement submitbutton;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	public static String InitiateCOntrolType = "";
	public static String InitiateCOntrolType1 = "";
	public static String InitiateCOntrolType2 = "";
	public static String InitiateCOntrolType3 = "";
	public static String InitiateCOntrolType4 = "";
	public static String ControlTypeCode;

	public static String ControlTypeCode1;
	public static String ControlTypeCode2;
	public static String ControlTypeCode3;
	public static String ControlTypeCode4;

	public static String getControl() {

		return InitiateCOntrolType;

	}

	public static void setMainDocUniqueCode(String ControlType) {// Mutator

		InitiateCOntrolType = ControlType;
	}

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/preceding-sibling::a[text() = 'Audit Trails']")
	WebElement auditTrailsMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/li/a[text()= 'Control Configuration']")
	WebElement controlConfigAuditTrailsMenu;

	@FindBy(xpath = "//span[text() = 'Control Configuration']")
	WebElement controlconfigLabelAudit;

	@FindBy(xpath = "//span[text() = 'Audit Trails']")
	WebElement controlconfiglabelauditTrails;

	ESign esign = PageFactory.initElements(driver, ESign.class);

	public static String Controlname = "";
	public static String initControlDocUniqueCode = "";

	public static String getControlDocUniqueCode() {

		return initControlDocUniqueCode;

	}

	public static void setControlDocUniqueCode(String controlDocUniqueCode) {// Mutator

		initControlDocUniqueCode = controlDocUniqueCode;

//        System.out.println("=="+docTitleText);

	}

	public static void setControlname(String controlname) {
		Controlname = controlname;
	}

	public static String getControlName() {
		return Controlname;
	}
	public static String Controlnamework = "";
	
	public static void setControlnamework(String controlnamework) {
		Controlnamework = controlnamework;
	}

	public static String getControlNamework() {
		return Controlnamework;
	}
	
public static String Controlnamepopup = "";
	
	public static void setControlnamepopup(String controlnamepop) {
		Controlnamepopup = controlnamepop;
	}

	public static String getControlNamepop() {
		return Controlnamepopup;
	}

	public void registerControlConfiguration(HashMap<String, String> testdata) throws Throwable {
		
		int s = 0;
		int s1 = 0;
		int s2 = 0;
		String coname = testdata.get("ControlName");
		
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);
			s1 = TextUtils.randomNumber(2);
            s2 = TextUtils.randomNumber(4);
			setControlname(Controlname = testdata.get("ContolNameTextbox") + s);
			
			setControlnamework(Controlnamework = testdata.get("Work") + s1);
			
			setControlnamepopup(Controlnamepopup = testdata.get("Popcontrol") + s2);
			
			
			TimeUtil.longwait();
//			waitForElementVisibile(docsiQIcon);

			click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
					CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");


		
			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
					"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
					"Eform Manager Menu");

			highLightEle(driver, initiateMenu, "Initiate", test);
			click4(initiateMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigurationMenu, "control Configuration", test);

			click4(controlConfigurationMenu,

					"<div><b>*</b> Control Configuration Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Registration Initiation screen is displayed.</div>",
					"ControlConfigurationMenu");

			switchToBodyFrame(driver);
			highLightEle(driver, label_ControlConfigurationRegistrationicon, "ControlConfigurationRegistrationicon",
					test);
			
			highLightEle(driver, controlConfiguration_ViewExistinghyperlink, "controlConfiguration_ViewExistinghyperlink",
					test);

			TimeUtil.mediumWait();
			click4(controlConfiguration_ViewExistinghyperlink,
					"<div><b>*</b> Control Configuration window should be displayed.</div>",
					"</div><b>*</b> Control Configuration window is displayed.</div>", "View Existing hyperlink");

			TimeUtil.mediumWait();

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
			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
			highLightEle(driver, labelpageNo, "PageNo.", test);
			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
			

			click4(ddSearchBy,
					"<div><b>*</b> Top 250 Records,Control Name,Initiated Between options should be displayed.</div>",
					"<div><b>*</b>Top 250 Records,Control Name,Initiated Between options are displayed.</div>",
					"SearchByDropDown");

			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);

			click2(ddAppTopRec, "Click on Top 250 Records Option.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.Top250Records_AR.getValue(), "Top250Records");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
			click4(ddSearchBy,
					"<div><b>*</b> Top 250 Records,Control Name,Initiated Between options should be displayed.</div>",
					"<div><b>*</b>Top 250 Records,Control Name,Initiated Between options are displayed.</div>",
					"SearchByDropDown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");
               
			sendKeys(controlnametextbox, "<div><b>*</b> Enter invalid Control name into ‘Control Name’ textbox.", testdata.get("InvalidControlName"),
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "Control Name textbox");
			

			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
			    TimeUtil.mediumWait();
				sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
						coname,
						"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
						"Uniquecode.</div>", "Search this page textbox");
            
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘Control Name’ textbox.", coname,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "Control Name textbox");
			
			

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");

			click4(ddSearchBy,
					"<div><b>*</b> Top 250 Records,Control Name,Initiated Between options should be displayed.</div>",
					"<div><b>*</b>Top 250 Records,Control Name,Initiated Between options are displayed.</div>",
					"SearchByDropDown");

			highLightEle(driver, docsearchByInitiatedBetween, "Search By InitateBetween .", test);
			click2(ddAppInitiatedBetween, "Click on Initiated Between option.",
					CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
					"Initiated Between option");
			highLightEle(driver, iconCalender, "Calender Icon", test);
			click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
					CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
			selectDateInitiatedBtwn(btnApplyCal);
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
			
			click4(ddSearchBy,
					"<div><b>*</b> Top 250 Records,Control Name,Initiated Between options should be displayed.</div>",
					"<div><b>*</b>Top 250 Records,Control Name,Initiated Between options are displayed.</div>",
					"Search By DropDown");
			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlNameOption");

			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘Control Name’ textbox.", coname,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "Control Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");

			click4(ControlnameValue, "<div><b>*</b> Control Name window is displayed.</div>",
					"</div><b>*</b>Control Name displayed.</div>",

					"ControlName");
			TimeUtil.mediumWait();
            
           
            
            
            highLightEle(driver,controltypevalue, "control type", test);
            TimeUtil.mediumWait();
            highLightEle(driver,objecttypeValue, "control type", test);
            TimeUtil.mediumWait();
            
            
            highLightEle(driver,controlnamevalue, "control name", test);
            TimeUtil.mediumWait();
            
            highLightEle(driver, backButton, "back arrow button", test);
            TimeUtil.mediumWait();
			highLightEle(driver, backButton, "back arrow button", test);

			click4(backButton, "<div><b>*</b> Control Configuration window is displayed.</div>",
					"</div><b>*</b> Control Configuration window is displayed.</div>",

					"BackArrowButton");

			highLightEle(driver, btncls, "click on close button ", test);

			click4(btncls, "<div><b>*</b> Click on close button.</div>", "</div><b>*</b> Click on close button.</div>",

					"Control Configuration Window Close");

			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			highLightEle(driver, label_ControlConfigurationRegistrationicon, "Control ConfiguratonRegistration", test);

			click4(controlTypedropdown,
					"<div><b>*</b> Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options should be displayed.</div>",
					"<div><b>*</b>Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options are displayed.",
					"ControlTypeDropDown");
			/// --PopUp Option-
			click4(ddAppPopUP,
					"<div><b>*</b>List of Options should be displayed.</div> <div>"
							+ "<b>*</b> Option type & Department should be displayed </div>",
					"<div><b>*</b> List of Options are displayed.</div> <div>"
							+ "<b>*</b> Option type & Department should be displayed</div>",
					"PopUpOption");
			

			highLightEle(driver, objectTypeLabel, "objectTypeLabel", test);

			highLightEle(driver, deptLabel, "deptLabel", test);
             
			sendKeys(controlTb, "<div><b>*</b> Enter valid Control name into ‘Control Name textbox.", Controlnamepopup,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "SearchBy Control Name textbox");

			click4(submitbutton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");
               
			saveUniqueCode(driver, Confirmationtext);
			ControlTypeCode = ActionEngine.uniqueCode;
			System.out.println("main Document value data=" + ControlTypeCode);
			setMainDocUniqueCode(InitiateCOntrolType = ControlTypeCode);
			System.out.println("initMainDocUniqueCode=" + InitiateCOntrolType);
			highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);

			highLightEle(driver, Confirmationtext, "Confirmation Text.", test);

			highLightEle(driver, btnDonePopUpControlname, "Done button", test);

			click2(btnDonePopUpControlname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");

			
			switchToDefaultContent(driver);
			TimeUtil.mediumWait();
			waitForElementVisibile(docsiQIcon);

			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "Eform Manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform Manager Menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Manager Menu is available.</div>",
					"Eform Manager menu");

			highLightEle(driver, initiateMenu, "Initiate", test);
			click4(initiateMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div>"
							+ "<b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigurationMenu, "control Configuration", test);

			click4(controlConfigurationMenu,

					"<div><b>*</b> Control Configuration Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Registration Initiation screen is displayed.</div>",
					"Control Configuration menu");
			switchToBodyFrame(driver);

			highLightEle(driver, label_ControlConfigurationRegistrationicon, "Control ConfiguratonRegistration", test);

			
			click4(controlTypedropdown,
					"<div><b>*</b> Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options should be displayed.</div>",
					"<div><b>*</b>Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options are displayed.",
					"ControlTypeDropDown");
			// ---------DropDownList------------------------------------------------
			click4(ddAppDDL,
					"<div><b>*</b> Control Name Text Box should be displayed.</div> <div><b>*</b> Control Name Text Box should be available.</div>",
					"<div><b>*</b> Control Name Text Box are displayed.</div> <div><b>*</b>DropDown List .</div>",
					"DropDownListOption");
			// -----------------------------------------------------------------------------
			sendKeys(controlTb, "<div><b>*</b> Enter valid Control name into ‘Control Name' textbox.",
					"Controlname" + s,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "Control Name textbox");

			click4(submitbutton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");
			saveUniqueCode(driver, Confirmationtext);
			ControlTypeCode1 = ActionEngine.uniqueCode;
			System.out.println("main Document value data=" + ControlTypeCode1);
			setMainDocUniqueCode(InitiateCOntrolType1 = ControlTypeCode1);

			System.out.println("initMainDocUniqueCode=" + InitiateCOntrolType1);
			highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);

			highLightEle(driver, Confirmationtext, "Confirmation Text.", test);

			highLightEle(driver, btnDonePopUpControlname, "Done button", test);

			click2(btnDonePopUpControlname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");

			// -----------------------------------------------Check Box List-----------------------
			
			switchToDefaultContent(driver);
			TimeUtil.mediumWait();
			waitForElementVisibile(docsiQIcon);
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);
			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b>Eform Manager menu is available.</div>",
					"EformManagermenu");

			highLightEle(driver, initiateMenu, "Initiate", test);
			click4(initiateMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigurationMenu, "control Configuration", test);

			click4(controlConfigurationMenu,

					"<div><b>*</b> Control Configuration Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Registration Initiation screen is displayed.</div>",
					"Control Configuration menu");
			switchToBodyFrame(driver);

			highLightEle(driver, label_ControlConfigurationRegistrationicon, "Control ConfiguratonRegistration", test);

			click4(controlTypedropdown,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> PopUp menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> PopUp menu  menu is available.</div>",
					"PopUp menu ");
			// -------------Check Box List ----------------------
			click4(ddAppCBL,
					"<div><b>*</b> Control Name Text Box should be displayed.</div> <div><b>*</b> Control Name Text Box should be available.</div>",
					"<div><b>*</b> Control Name Text Box are displayed.</div> <div><b>*</b>CheckBox List.</div>",
					"CheckBoxListOption");

			sendKeys(controlTb, "<div><b>*</b> Enter valid Control name into ‘Control Name’ textbox.", "name" + s,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "SearchBy Control Name textbox");

			click4(submitbutton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");

			saveUniqueCode(driver, Confirmationtext);
			ControlTypeCode2 = ActionEngine.uniqueCode;
			System.out.println("main Document value data=" + ControlTypeCode2);
			setMainDocUniqueCode(InitiateCOntrolType2 = ControlTypeCode2);

			System.out.println("initMainDocUniqueCode2=" + InitiateCOntrolType2);
			highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);

			highLightEle(driver, Confirmationtext, "Confirmation Text.", test);

			highLightEle(driver, btnDonePopUpControlname, "Done button", test);

			click2(btnDonePopUpControlname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");
			switchToDefaultContent(driver);
			TimeUtil.mediumWait();
			waitForElementVisibile(docsiQIcon);
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);
			click4(eformManagerMenu,
					"<div><b>*</b> List of menus should be displayed.</div> <div>"
							+ "<b>*</b> Initiate menu should be available.</div>",
					"<div><b>*</b> List of menus are displayed.</div> <div>"
							+ "<b>*</b> Initiate menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, initiateMenu, "Initiate", test);
			click4(initiateMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div>"
							+ "<b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigurationMenu, "control Configuration", test);

			click4(controlConfigurationMenu,

					"<div><b>*</b> Control Configuration Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Registration Initiation screen is displayed.</div>",
					"Control Configuration menu");
			switchToBodyFrame(driver);

			highLightEle(driver, label_ControlConfigurationRegistrationicon, "Control ConfiguratonRegistration", test);

			click4(controlTypedropdown,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div>"
							+ "<b>*</b> PopUp menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> PopUp menu  menu is available.</div>",
					"ControlTypeDropDown");
			// --------RadioBtn List-----------------------
			click4(ddAppRBL,
					"<div><b>*</b> Control Name Text Box should be displayed.</div> <div><b>*</b> Control Name Text Box should be available.</div>",
					"<div><b>*</b> Control Name Text Box are displayed.</div> <div><b>*</b>RadioButtonList .</div>",

					"RadioButtonListOption");

			sendKeys(controlTb, "<div><b>*</b> Enter valid Control name into ‘Control Name’ textbox.", "Dept" + s,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "Control Name textbox");

			click4(submitbutton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");
			saveUniqueCode(driver, Confirmationtext);
			ControlTypeCode3 = ActionEngine.uniqueCode;
			System.out.println("main Document value data=" + ControlTypeCode3);
			setMainDocUniqueCode(InitiateCOntrolType3 = ControlTypeCode3);

			System.out.println("initMainDocUniqueCode2=" + InitiateCOntrolType3);
			highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);

			highLightEle(driver, Confirmationtext, "Confirmation Text.", test);

			highLightEle(driver, btnDonePopUpControlname, "Done button", test);

			click2(btnDonePopUpControlname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");
			switchToDefaultContent(driver);
			TimeUtil.mediumWait();
			waitForElementVisibile(docsiQIcon);
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);
			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, initiateMenu, "Initiate", test);
			click4(initiateMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigurationMenu, "control Configuration", test);

			click4(controlConfigurationMenu,

					"<div><b>*</b> Control Configuration Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Registration Initiation screen is displayed.</div>",
					"Control Configuration menu");
			switchToBodyFrame(driver);

			highLightEle(driver, label_ControlConfigurationRegistrationicon, "Control ConfiguratonRegistration", test);

			click4(controlTypedropdown,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> PopUp menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> PopUp menu  menu is available.</div>",
					"ControlTypeDropDown");
			// ---------------Work Allocation User Group Type2
			click4(ddAppWAUG,
					"<div><b>*</b> Control Name Text Box should be displayed.</div> <div><b>*</b> Control Name Text Box should be available.</div>",
					"<div><b>*</b> Control Name Text Box are displayed.</div> <div><b>*</b>DropDown List .</div>",
					"WorkAllocationUserGroup Type2");
			
               
			sendKeys(controlTb, "<div><b>*</b> Enter valid Control name into ‘Control Name’ textbox.",Controlnamework,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "Control Name textbox");

			click4(submitbutton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");
			saveUniqueCode(driver, Confirmationtext);
			ControlTypeCode4 = ActionEngine.uniqueCode;
			System.out.println("main Document value data=" + ControlTypeCode4);
			setMainDocUniqueCode(InitiateCOntrolType4 = ControlTypeCode4);

			System.out.println("initMainDocUniqueCode4=" + InitiateCOntrolType4);
			highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);

			highLightEle(driver, Confirmationtext, "Confirmation Text.", test);

			highLightEle(driver, btnDonePopUpControlname, "Done button", test);

			click2(btnDonePopUpControlname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");

//------------------------------------Control Configuration Audit Trails----------------------------
			TimeUtil.mediumWait();
			switchToDefaultContent(driver);

			// ---------------------Control type Audit Trails-----------------------------------------------------------

			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, auditTrailsMenu, "Initiate", test);
		     click4(auditTrailsMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigAuditTrailsMenu, "control configuration audit trails", test);

			click4(controlConfigAuditTrailsMenu,

					"<div><b>*</b> Control Configuration Audit Trails screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Audit Trails  screen is displayed.</div>",
					"Control Configuration Audit Trails menu");

			switchToBodyFrame(driver);

	

			highLightEle(driver, controlconfigLabelAudit, "Control Type", test);
			
			highLightEle(driver, controlconfiglabelauditTrails, "Audit Trails", test);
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
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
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
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");
			sendKeys(controlnametextbox, "<div><b>*</b> Enter invalid Control name into ‘Control Name’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			TimeUtil.mediumWait();
			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");
			
           
			String controlname1 = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode;
			System.out.println(controlname1);
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘Control Name’ textbox.",
					controlname1,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, slectingControlName, "Click on Control Name value.", test);

			click2(slectingControlName, "Click on Control name value.",
					"<div><b>*</b> Control name should be clicked.</div><div><b>*</b> Control type Audit Trails - Audit Trails screen should be displayed.</div>",
					"Control Name Value.</div><div><b>*</b> Control Configuration Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
					"Control Name value");

			TimeUtil.leastShortWait();
			driver.switchTo().frame(0);

			highLightEle(driver, controlconfigauditlbl, "Control Audit Trails - Audit Trails Label", test);

			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
			highLightEle(driver, lblRegValue, "lblRegValue", test);
			 
			TimeUtil.mediumWait();

			highLightEle(driver, controlTypeVal1, "ControlType", test);
            
			TimeUtil.mediumWait();
			verifyExactCaption(controlTypeVal1, CommonStrings.PopUp.getValue(), "popup");
			TimeUtil.mediumWait(); 
			
			highLightEle(driver, objectTypeVal, "Objecttype", test);
			TimeUtil.mediumWait();
			verifyExactCaption(objectTypeVal, CommonStrings.Department.getValue(), "Department");
			TimeUtil.mediumWait();
			
     		highLightEle(driver,controlNameVal, "ControlName", test);
			TimeUtil.mediumWait();
			System.out.println(controlname1);
			verifyExactCaption(controlNameVal, controlname1, "ControlName");
			TimeUtil.mediumWait();

			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

			highLightEle(driver, lblEvents, "lblEvents", test);

			highLightEle(driver, lblInitiated, "lblIntiated", test);

			highLightEle(driver, initiated, initiated.getText(), test);
			
		    verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue() , "Initiated by ");

			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
			
//			verifyCaptionContains(initiatedOn,currentTaskAudiitTrails , "Date");
			
			highLightEle(driver, lbRemarksReasons, "lbRemarksReasons", test);
			verifyExactCaption(lbRemarksReasons,CommonStrings.EVENTS_REMARKS_REASON.getValue(),"remarksreasons label");
			highLightEle(driver, remarksReasons, "remarksReasons", test);
			
			verifyCaptionContains(remarksReasons,CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");

			highLightEle(driver,noOFAppReq, "noOFApp", test);
			
			verifyExactCaption(noOFAppReq,CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(),"No of Approval Required ");
             
            highLightEle(driver,noOFAppCom, "noOFApp", test);
			
			verifyExactCaption(noOFAppCom,CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(),"No of Approval Completed ");


			click4(closeButton,
					"<div><b>*</b> Control COnfiguration Audit Trails should be displayed.</div>"
							+ " <div><b>*</b>Control Type Audit Trails.</div>",
					"<div><b>*</b> Control Type Audit Trails are displayed.</div> <div>"
							+ "<b>*</b>Control Type Audit Trails.</div>",
					"Control Configuration AuditTrails");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
             
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
			TimeUtil.mediumWait();
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					controlname1,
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
//			switchToBodyFrame(driver);
			switchToDefaultContent(driver);
			// Drop Down Audit Trails-----------------
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, auditTrailsMenu, "Initiate", test);
			click4(auditTrailsMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigAuditTrailsMenu, "control configuration audit trails", test);

			click4(controlConfigAuditTrailsMenu,

					"<div><b>*</b> Control Configuration Audit Trails screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Audit Trails  screen is displayed.</div>",
					"Control Configuration Audit Trails menu");

			switchToBodyFrame(driver);

			// ---------------------Audit trails-----------------------------------

			highLightEle(driver, controlconfigLabelAudit, "Control Configurations", test);
			highLightEle(driver, controlconfiglabelauditTrails, "Audit Trails", test);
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

			// ---------------------------------------------------------------
			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
			click4(ddAppTopRec,
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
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
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");
			sendKeys(controlnametextbox, "<div><b>*</b> Enter invalid Control name into ‘ControlName’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			
			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");

			String controlname2 = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode1;
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘ControlName’ textbox.",
					controlname2,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, slectingControlName, "Click on Control Name value.", test);

			click2(slectingControlName, "Click on Control name value.",
					"<div><b>*</b> Control name should be clicked.</div><div><b>*</b> Control type Audit Trails - Audit Trails screen should be displayed.</div>",
					"Control Name Value.</div><div><b>*</b> Control Configuration Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
					"Control Name value");

			TimeUtil.leastShortWait();
			driver.switchTo().frame(0);

			highLightEle(driver, controlconfigauditlbl, "Control Audit Trails - Audit Trails Label", test);

			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
			highLightEle(driver, lblRegValue, "lblRegValue", test);
			TimeUtil.mediumWait();

			highLightEle(driver, controlTypeVa12, "ControlType", test);
			TimeUtil.mediumWait();
            
			verifyExactCaption(controlTypeVa12, CommonStrings.DropDownList.getValue(), "DropDownList");
			TimeUtil.mediumWait();
			highLightEle(driver, lbControlName, "ControlName", test);
			verifyExactCaption(controlNameVal, controlname2, "ControlName");
			TimeUtil.mediumWait();
			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

			highLightEle(driver, lblEvents, "lblEvents", test);

			highLightEle(driver, lblInitiated, "lblIntiated", test);

			highLightEle(driver, initiated, initiated.getText(), test);
			
		    verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");

			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
			
//			verifyCaptionContains(initiatedOn,currentTaskAudiitTrails , "Date");
			
			highLightEle(driver, lbRemarksReasons, "lbRemarksReasons", test);
			verifyExactCaption(lbRemarksReasons,CommonStrings.EVENTS_REMARKS_REASON.getValue(),"remarksreasons label");
			highLightEle(driver, remarksReasons, "remarksReasons", test);
			
			verifyCaptionContains(remarksReasons,CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");

			highLightEle(driver,noOFAppReq, "noOFApp", test);
			
			verifyExactCaption(noOFAppReq,CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(),"No of Approval Required ");
             
            highLightEle(driver,noOFAppCom, "noOFApp", test);
			
			verifyExactCaption(noOFAppCom,CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(),"No of Approval Completed ");


			click4(closeButton,
					"<div><b>*</b> Control COnfiguration Audit Trails should be displayed.</div>"
							+ " <div><b>*</b>Control Type Audit Trails.</div>",
					"<div><b>*</b> Control Type Audit Trails are displayed.</div> <div>"
							+ "<b>*</b>Control Type Audit Trails.</div>",
					"Control TypeAuditTrails");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter invalid Control name into ‘Search this Page’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"ControlName.</div>", "Search this page textbox");

			TimeUtil.mediumWait();
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					controlname2,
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

			// ---check list
			switchToDefaultContent(driver);
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, auditTrailsMenu, "Initiate", test);
			click4(auditTrailsMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigAuditTrailsMenu, "control configuration audit trails", test);

			click4(controlConfigAuditTrailsMenu,

					"<div><b>*</b> Control Configuration Audit Trails screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Audit Trails  screen is displayed.</div>",
					"Control Configuration Audit Trails menu");

			switchToBodyFrame(driver);

			// ---------------------Audit trails-----------------------------------

			highLightEle(driver, controlconfigLabelAudit, "Control Type", test);
			highLightEle(driver, controlconfiglabelauditTrails, "Audit Trails", test);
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
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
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
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘control Name’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");


			String controlname3 = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode2;
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘control Name’ textbox.",
					controlname3,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, slectingControlName, "Click on Control Name value.", test);

			click2(slectingControlName, "Click on Control name value.",
					"<div><b>*</b> Control name should be clicked.</div><div><b>*</b> Control Configuration Audit Trails - Audit Trails screen should be displayed.</div>",
					"Control Name Value.</div><div><b>*</b> Control Configuration Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
					"Control Name value");

			TimeUtil.leastShortWait();
			driver.switchTo().frame(0);

			highLightEle(driver, controlconfigauditlbl, "Control Audit Trails - Audit Trails Label", test);

			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
			highLightEle(driver, lblRegValue, "lblRegValue", test);
         
			highLightEle(driver, controlTypeVa13, "ControlType", test);

			TimeUtil.mediumWait();
			verifyExactCaption(controlTypeVa13, CommonStrings.CheckBox_List.getValue(), "check box list");
			TimeUtil.mediumWait();
//			highLightEle(driver, lbControlName, "ControlName", test);
			verifyExactCaption(controlNameVal, controlname3, "ControlName");
			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

			highLightEle(driver, lblEvents, "lblEvents", test);

			highLightEle(driver, lblInitiated, "lblIntiated", test);

			highLightEle(driver, initiated, initiated.getText(), test);
			
		    verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue() , "Initiated by ");

			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
			
//			verifyCaptionContains(initiatedOn,currentTaskAudiitTrails , "Date");
			
			highLightEle(driver, lbRemarksReasons, "lbRemarksReasons", test);
			verifyExactCaption(lbRemarksReasons,CommonStrings.EVENTS_REMARKS_REASON.getValue(),"remarksreasons label");
			highLightEle(driver, remarksReasons, "remarksReasons", test);
			
			verifyCaptionContains(remarksReasons,CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");

			highLightEle(driver,noOFAppReq, "noOFApp", test);
			
			verifyExactCaption(noOFAppReq,CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(),"No of Approval Required ");
             
            highLightEle(driver,noOFAppReq, "noOFApp", test);
			
			verifyExactCaption(noOFAppCom,CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(),"No of Approval Completed ");


			click4(closeButton,
					"<div><b>*</b> Control COnfiguration Audit Trails should be displayed.</div>"
							+ " <div><b>*</b>Control Type Audit Trails.</div>",
					"<div><b>*</b> Control COnfiguration Audit Trails are displayed.</div> <div>"
							+ "<b>*</b>Control Type Audit Trails.</div>",
					"ControlTypeAuditTrails");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
			TimeUtil.mediumWait();

			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					controlname3,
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
			// Radio button audit trails
			// ---check list
			switchToDefaultContent(driver);
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, auditTrailsMenu, "Initiate", test);
			click4(auditTrailsMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigAuditTrailsMenu, "control configuration audit trails", test);

			click4(controlConfigAuditTrailsMenu,

					"<div><b>*</b> Control Configuration Audit Trails screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Audit Trails  screen is displayed.</div>",
					"Control Configuration Audit Trails menu");

			switchToBodyFrame(driver);

			// ---------------------Audit trails-----------------------------------

			highLightEle(driver, controlconfigLabelAudit, "Control Type", test);
			highLightEle(driver, controlconfiglabelauditTrails, "Audit Trails", test);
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
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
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
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");
			sendKeys(controlnametextbox, "<div><b>*</b> Enter invalid Control name into ‘control Name’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			
			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");


			String controlname4 = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode3;
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘control Name’ textbox.",
					controlname4,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, slectingControlName, "Click on Control Name value.", test);

			click2(slectingControlName, "Click on Control name value.",
					"<div><b>*</b> Control name should be clicked.</div><div><b>*</b> Control type Audit Trails - Audit Trails screen should be displayed.</div>",
					"Control Name Value.</div><div><b>*</b> Control Configuration Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
					"Control Name value");

			TimeUtil.leastShortWait();
			driver.switchTo().frame(0);

			highLightEle(driver, controlconfigauditlbl, "Control Audit Trails - Audit Trails Label", test);

			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
			highLightEle(driver, lblRegValue, "lblRegValue", test);
             
			highLightEle(driver, controlTypeVa14, "ControlType", test);
			TimeUtil.mediumWait();
			
			verifyExactCaption(controlTypeVa14, CommonStrings.Radio_Btn_List.getValue(), "radio button list");
			TimeUtil.mediumWait();
			
      		highLightEle(driver, lbControlName, "ControlName", test);
		

			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

			highLightEle(driver, lblEvents, "lblEvents", test);

			highLightEle(driver, lblInitiated, "lblIntiated", test);

			highLightEle(driver, initiated, initiated.getText(), test);
			
		    verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue() , "Initiated by ");

			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
			
//			verifyCaptionContains(initiatedOn,currentTaskAudiitTrails , "Date");
			
			highLightEle(driver, lbRemarksReasons, "lbRemarksReasons", test);
			verifyExactCaption(lbRemarksReasons,CommonStrings.EVENTS_REMARKS_REASON.getValue(),"remarksreasons label");
			highLightEle(driver, remarksReasons, "remarksReasons", test);
			
			verifyCaptionContains(remarksReasons,CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");

			highLightEle(driver,noOFAppReq, "noOFApp", test);
			
			verifyExactCaption(noOFAppReq,CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(),"No of Approval Required ");
             
            highLightEle(driver,noOFAppCom, "noOFApp", test);
			
			verifyExactCaption(noOFAppCom,CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(),"No of Approval Completed ");

			

			click4(closeButton,
					"<div><b>*</b> Control COnfiguration Audit Trails should be displayed.</div>"
							+ " <div><b>*</b>Control Type Audit Trails.</div>",
					"<div><b>*</b> Control Type Audit Trails are displayed.</div> <div>"
							+ "<b>*</b>Control Type Audit Trails.</div>",
					"ControlTypeAuditTrails");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

			
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter invalid Unique Code into ‘Search this Page’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
			TimeUtil.mediumWait();
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					controlname4,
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
			// --work allocation
			// work allocation
			switchToDefaultContent(driver);
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, auditTrailsMenu, "Initiate", test);
			click4(auditTrailsMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, controlConfigAuditTrailsMenu, "control configuration audit trails", test);

			click4(controlConfigAuditTrailsMenu,

					"<div><b>*</b> Control Configuration Audit Trails screen should be displayed.</div>",

					"<div><b>*</b> Control Configuration Audit Trails  screen is displayed.</div>",
					"Control Configuration Audit Trails menu");

			switchToBodyFrame(driver);

			// ---------------------Audit trails-----------------------------------

			highLightEle(driver, controlconfigLabelAudit, "Control Type", test);
			highLightEle(driver, controlconfiglabelauditTrails, "Audit Trails", test);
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
					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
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
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");
			sendKeys(controlnametextbox, "<div><b>*</b> Enter invalid Control name into ‘control Name’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByControlName, "Search By Control Name .", test);

			click4(docsearchByControlName, "<div><b>*</b> Control Name text box should be displayed.</div>",
					"</div><b>*</b> Control Name text box is displayed.</div>",

					"ControlName");
  
			String controlname5 = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode4;
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘control Name’ textbox.",
					controlname5,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Control Name textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, slectingControlName, "Click on Control Name value.", test);

			click2(slectingControlName, "Click on Control name value.",
					"<div><b>*</b> Control name should be clicked.</div><div><b>*</b> Control type Audit Trails - Audit Trails screen should be displayed.</div>",
					"Control Name Value.</div><div><b>*</b> Control Configuration Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
					"Control Name value");

			TimeUtil.leastShortWait();
			driver.switchTo().frame(0);

			highLightEle(driver, controlconfigauditlbl, "Control Audit Trails - Audit Trails Label", test);

			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
			highLightEle(driver, lblRegValue, "lblRegValue", test);

			highLightEle(driver, controlTypeVa15, "ControlType", test);
			TimeUtil.mediumWait();
			verifyExactCaption(controlTypeVa15, CommonStrings.Work_Allocation_User_Group_Type2.getValue(),
					"Work Allocation User Group Type2");
			

//			highLightEle(driver, lbControlName, "ControlName", test);
			TimeUtil.mediumWait();
			verifyExactCaption(controlNameVal, controlname5, "ControlName");
			TimeUtil.mediumWait();
			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

			highLightEle(driver, lblEvents, "lblEvents", test);

			highLightEle(driver, lblInitiated, "lblIntiated", test);

			highLightEle(driver, initiated, initiated.getText(), test);
			
		    verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue() , "Initiated by ");

			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
			
//			verifyCaptionContains(initiatedOn,currentTaskAudiitTrails , "Date");
			
			highLightEle(driver, lbRemarksReasons, "lbRemarksReasons", test);
			verifyExactCaption(lbRemarksReasons,CommonStrings.EVENTS_REMARKS_REASON.getValue(),"remarksreasons label");
			highLightEle(driver, remarksReasons, "remarksReasons", test);
			
			verifyCaptionContains(remarksReasons,CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");

			highLightEle(driver,noOFAppReq, "noOFApp", test);
			
			verifyExactCaption(noOFAppReq,CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(),"No of Approval Required ");
             
            highLightEle(driver,noOFAppCom, "noOFApp", test);
			
			verifyExactCaption(noOFAppCom,CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(),"No of Approval Completed ");

			
			click4(closeButton,
					"<div><b>*</b> Control COnfiguration Audit Trails should be displayed.</div>"
							+ " <div><b>*</b>Control Type Audit Trails.</div>",
					"<div><b>*</b> Control Type Audit Trails are displayed.</div> <div>"
							+ "<b>*</b>Control Type Audit Trails.</div>",
					"ControlTypeAuditTrails");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter invalid Control Name into ‘Search this Page’ textbox.",
					testdata.get("InvalidControlName"),
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Search this page textbox");
			TimeUtil.mediumWait();

			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Control Name into ‘Search this Page’ textbox.",
					controlname5,
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Control Name.</div>", "Search this page textbox");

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
			switchToDefaultContent(driver);

		}
	}
}
