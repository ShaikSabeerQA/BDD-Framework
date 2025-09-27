package com.Automation.Pages.Re_Print_Flow;

import java.util.HashMap;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.DocumentInitaitialRevisionCorrectionFlows_310.Document_PrintRequestFlow_0R1A_310;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

/*
 * This is page class is about End to end of Document Re-Print Request initiation approval and audit Trails stage.
 */

public class DocumentReprintRequest extends ActionEngine {
	WebElement getcode;
	JavascriptExecutor js = (JavascriptExecutor) driver;
	public static String getCode;
	String s;
//		String mainDocumentTitle;
	String data;
	String mainDocumentCode;
	String AssociateDocumentCode;
	String AllDocumentCode;
	String N = "-00";
	String reffDocUniqueTitle;

	String documentTitleUniqueCodeval;
	Properties prop;

	public static String initUniquecode = "";

//		public static String initMainUniquecode = "";

	public static String getUniqueCode() {
		return initUniquecode;
	}

	public static void setUniquecode(String documentTitleUniqueCodeval) {
		initUniquecode = documentTitleUniqueCodeval;
	}

	// ------------------------------------------------------

	public static String documentTitleCode;

	public static String InitAssociatedocTitleText = "";

	String associateDocTitle;

	public static String getAssociateDocTitle() {// Accessor
		return InitAssociatedocTitleText;
	}

	public static void setAssociateDocTitle(String associateDocTitle) {// Mutator
		InitAssociatedocTitleText = associateDocTitle;
//			System.out.println("=="+docTitleText);
	}

	// ---------------------------------------------------------------
	// - main Document Code
	public static String initMainDocUniqueCode = "";

	String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor
		return initMainDocUniqueCode;
	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator
		initMainDocUniqueCode = mainDocUniqueCode;
//			System.out.println("=="+docTitleText);
	}

	// ------------------------------------------------------
	// - Associate Document Code
	public static String initAssociateDocUniqueCode = "";

	String associateDocUniqueCode;

	public static String getAssociateDocUniqueCode() {// Accessor
		return initAssociateDocUniqueCode;
	}

	public static void setAssociateDocUniqueCode(String associateDocUniqueCode) {// Mutator
		initAssociateDocUniqueCode = associateDocUniqueCode;
//			System.out.println("=="+docTitleText);
	}

	// ------------------------------------------------------
	// - ALl Document Code
	public static String initAllDocUniqueCode = "";

	String allDocUniqueCode;

	public static String getAllDocUniqueCode() {// Accessor
		return initAllDocUniqueCode;
	}

	public static void setAllDocUniqueCode(String allDocUniqueCode) {// Mutator
		initAllDocUniqueCode = allDocUniqueCode;
	}

	// ------------------------------------------------------
	// - Print type for main document
	public static String initPrintTypeMainDoc = "";

	String printTypeMainDocument;

	public static String getPrintTypeMainDoc() {// Accessor
		return initPrintTypeMainDoc;
	}

	public static void setPrintTypeMainDoc(String printTypeMainDocument) {// Mutator
		initPrintTypeMainDoc = printTypeMainDocument;
	}
	// ------------------------------------------------------

	// ------------------------------------------------------
	// - Print type for Associate document document
	public static String initPrintTypeAssociateDoc = "";

	String printTypeAssociateDocument;

	public static String getPrintTypeAssociateDoc() {// Accessor
		return initPrintTypeMainDoc;
	}

	public static void setPrintTypeAssociateDoc(String printTypeAssociateDocument) { // Mutator
		initPrintTypeAssociateDoc = printTypeAssociateDocument;
	}

	// -------------------------------------------------------
	// - Print type for All document
	public static String initPrintTypeAllDoc = "";

	String printTypeAllDocument;

	public static String getPrintTypeAllDoc() {// Accessor
		return initPrintTypeAllDoc;
	}

	public static void setPrintTypeAllDoc(String printTypeAllDocument) {// Mutator
		initPrintTypeAllDoc = printTypeAllDocument;
	}
	// ------------------------------------------------------

	String Currentdate = getCurrentDate("dd MMM yyyy");

	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	WebElement Ele;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagermenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionmenu;

	@FindBy(xpath = LocatorsRepository.btnMytasks)
	WebElement btnMytasks;

	@FindBy(xpath = "//span[text()='Reprint Request Re-Initiation']")
	WebElement Reprint_Request_Re_Initiation;

	@FindBy(xpath = LocatorsRepository.btnDocumentTasks)
	WebElement btnDocumentTasks;

	@FindBy(xpath = "//span[contains(text(),'Reprint Request Re-Initiation')]//parent::li")
	WebElement btn_ReprintRequestRe_initiation;

	@FindBy(xpath = "//span[contains(text(),'Reprint Request Approval')]//parent::li")
	WebElement btn_ReprintRequestApproval;

	@FindBy(xpath = LocatorsRepository.btnAdvanceSearch)
	WebElement btnAdvanceSearch;

	@FindBy(xpath = LocatorsRepository.globalSearch_Area)
	WebElement globalSearch_Area;

	@FindBy(xpath = LocatorsRepository.btnSearchIcon)
	WebElement btnSearchIcon;

	@FindBy(xpath = LocatorsRepository.btnClose_Pop_upTotal_Records_Count)
	WebElement btnClose_Pop_upTotal_Records_Count;

	@FindBy(xpath = LocatorsRepository.btnTotal_Records_Count)
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement btnTotalRecordCountMsg;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = LocatorsRepository.ddSelect_Top250Records)
	WebElement ddSelect_Top250Records;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Unique_Code)
	WebElement ddSelect_Doc_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Title)
	WebElement ddSelect_Doc_Title;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Title)
	WebElement ddSelect_Document_Title;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Print ID')]")
	WebElement ddSelect_PrintID;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Initiated Between')]")
	WebElement ddSelect_InitiatedBetween;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Reprint ID')]")
	WebElement ddSelect_ReprintID;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Reason(s)')]")
	WebElement ddSelect_Resons;

	@FindBy(xpath = LocatorsRepository.btnApply_Calendar_Date)
	WebElement btnApply_Calendar_Date;

	@FindBy(xpath = LocatorsRepository.btnCalendar_Icon)
	WebElement btnCalendar_Icon;

	@FindBy(xpath = LocatorsRepository.ddSelect_Initiated_Between)
	WebElement ddSelect_Initiated_Between;

	@FindBy(xpath = LocatorsRepository.ddSelect_Prepration_requestInitiated_Btwn)
	WebElement ddSelect_Prepration_requestInitiated_Btwn;

	// verify dropdown date with all option----
	@FindBy(xpath = LocatorsRepository.searchFilter)
	WebElement searchFilter;

	@FindBy(xpath = LocatorsRepository.searchByNew)
	WebElement searchByNew;

	@FindBy(xpath = LocatorsRepository.commonGlobalSearch)
	WebElement commonGlobalSearch;

	@FindBy(xpath = LocatorsRepository.globalSearchTextEnter)
	WebElement globalSearchTextEnter;

	@FindBy(xpath = LocatorsRepository.searchFilterApplyBtn)
	WebElement searchFilterApplyBtn;

	@FindBy(xpath = LocatorsRepository.searchByInitiatedBetweenDropdown)
	WebElement searchByInitiatedBetweenDropdown;

	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Unique_Code)
	WebElement ddSelect_Document_Unique_Code;

	@FindBy(xpath = LocatorsRepository.subMenu_RePrintRequest)
	WebElement submenu_RePrintRequest;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0137']")
	WebElement menu_AuditTrails_ReprintRequest;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement documentManagerAuditTrails;

	@FindBy(xpath = "//input[@id='btnSubmitTmp' or @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown;

	@FindBy(xpath = "//input[@id='btnSubmitTmp' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown_1;

	@FindBy(xpath = "//input[@id='btnSubmitTmp_1' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignTop;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;

	@FindBy(className = "select2-selection__arrow")
	WebElement searchArea;

	@FindBy(xpath = "//input[@class='select2-search__field']/../following-sibling::span/ul/li[3]")
	WebElement printRequestUniqueCode;
	
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Reprint ID')]")
	WebElement PrintId;

	@FindBy(xpath = "//input[@id = 'SrhUniqueCode']")
	WebElement printRequest_UniqueCode_Textbox;
	//SrhUniqueCode
	
	//input[@id = 'SrhUniqueCode']
	@FindBy(xpath = "//a[text()='Print']")
	WebElement printhyperlink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAudit;

	@FindBy(id = "select2-PrinterSelList-container")
	WebElement printdropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement printdrivertetbox;

	@FindBy(xpath = "//input[@id='fileInput']/following-sibling::span/descendant::li")
	WebElement printdiverval;

	@FindBy(id = "btnPrint")
	WebElement printbutton;

	@FindBy(xpath = "//button[@id='OkBtn']")
	WebElement okButton;

	@FindBy(xpath = "//span[@id='select2-RePrintRequest_CopyNo-container']/following-sibling::span")
	WebElement searchArea_1;

	@FindBy(xpath = "(//span[@class='select2-selection__arrow'])[2]")
	WebElement searchArea_allDoc;

	@FindBy(className = "select2-search__field")
	WebElement searchBox;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxDescription;// Document Title

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxMainDocType;// Document Unique Code

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement displayedRecord_2;

	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddUniqueCodeSearch;

	@FindBy(xpath = "//input[@class='w-75 caliber-textbox'][1]")
	WebElement txtBox;

	@FindBy(xpath = "//td[@class='applyBtn']")
	WebElement btnApply;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement displayedRecord;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement displayedRecord_AssoDoc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement selectDisplayedDocument;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblDocRecordPerPage;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr/child::td[@class='dataTables_empty']")
	WebElement msgDisplayNoDataAvailable;

	// Records per page
	@FindBy(xpath = "//td[@class='recPerPage']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage;
	// page number label
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblDocPageNumBoxtxt;

	@FindBy(xpath = "//label[text()='Page No.']/following::input[@id='PageNo']")
	WebElement inputTxtPageNumBox;

	@FindBy(xpath = "//td[@class='recPerPage']/child::span[ @class='field-validation-error' or @id='PageSize-error']")
	WebElement errMsgRecordPerPage;

	@FindBy(xpath = "//td[@class='pageNo']/child::span[ @class='field-validation-error' or @id='PageNo-error']")
	WebElement errMsgPageNumber;

	@FindBy(xpath = "//span[@id='PageNo-error']") // for 99999 max no validation
	WebElement errMsgMaxPageNumber;

	// label searchby
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	@FindBy(xpath = "//span[text()='Reprint Request']/..")
	WebElement labelRe_PrintRequestDocumentList;

	@FindBy(xpath = "//span[@id='MainTitle' or text()=' Document Preparation Request']")
	WebElement labelPageHeading;

	@FindBy(xpath = "//span[@id='SubTitle' or text()='Registration Initiation']")
	WebElement labelPage_SubHeading;

	@FindBy(xpath = "//label[text()='Reprint ID']")
	WebElement labelReprintID;

	@FindBy(xpath = "//input[@id='RePrintRequest_PrintDocData_PrintReqDesc']/../../child::label")
	WebElement label_DocTitle;// highlight Doc Title

	@FindBy(xpath = "//input[@id='RePrintRequest_PrintDocData_PrintReqDesc']/..")
	WebElement value_DocTitle;// highlight Doc Title

	@FindBy(xpath = "//input[@id='RePrintRequest_PrintDocData_LocationUCode']/../../child::label")
	WebElement label_CopyToDepartment;// highlight Doc Title

	@FindBy(xpath = "//input[@id='RePrintRequest_PrintDocData_LocationUCode']/..")
	WebElement value_CopyToDepartment;// highlight Doc Title

	@FindBy(xpath = "//input[@id='RePrintRequest_PrintDocData_PrintReqCode']/parent::div/parent::div/child::label")
	WebElement label_PrintID;// highlight Doc Title

	@FindBy(xpath = "//input[@id='RePrintRequest_PrintDocData_PrintReqCode']/parent::div/child::a")
	WebElement hyperLink_PrintID;// highlight Doc Title

	// elements for Print request complete Audit trails

	@FindBy(xpath = "//span[text()='Print Request ']/parent::div")
	WebElement label_HeadingPrintRequest_AT;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[1]")
	WebElement label_SubHeadingPrintRequest_AT;

	@FindBy(xpath = "//label[contains(text(),' Unique Code')]")
	WebElement label_UniqueCode;

	@FindBy(xpath = "(//label[contains(text(),' Unique Code')]/following-sibling::span)[1]")
	WebElement value_UniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement label_DocumentUniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement value_DocumentUniqueCode;

	@FindBy(xpath = "(//label[contains(text(),'Document Title')]/following-sibling::span)[1]/../child::label")
	WebElement label_DocumentTitle;

	@FindBy(xpath = "(//label[contains(text(),'Document Title')]/following-sibling::span)[1]")
	WebElement value_DocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Document Reprint')]")
	WebElement label_Document_Reprint;

	@FindBy(xpath = "//label[contains(text(),'Document Reprint')]/following-sibling::span")
	WebElement value_Document_Reprint;

	@FindBy(xpath = "//label[contains(text(),'Print Request Work Flow')]")
	WebElement label_PrintRequestWorkflow;

	@FindBy(xpath = "//label[contains(text(),'Print Request Work Flow')]/following-sibling::div/child::button")
	WebElement hyperlink_PrintRequestWorkflow;// button

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Prefix')]")
	WebElement label_IssuanceCodePrefix;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Prefix')]/following-sibling::span")
	WebElement value_IssuanceCodePrefix;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Suffix')]")
	WebElement label_IssuanceCodeSuffix;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Suffix')]/following-sibling::span")
	WebElement value_IssuanceCodeSuffix;

	@FindBy(xpath = "(//label[contains(text(),'Issuance Code')])[3]")
	WebElement label_IssuanceCode;

	@FindBy(xpath = "(//label[contains(text(),'Issuance Code')]/following-sibling::span)[3]")
	WebElement value_IssuanceCode;

	@FindBy(xpath = "//label[contains(text(),'Print Type')]/following-sibling::div/child::span/../../label")
	WebElement label_PrintType;

	@FindBy(xpath = "//label[contains(text(),'Print Type')]/following-sibling::div/child::span")
	WebElement value_PrintType;

	@FindBy(xpath = "//label[@for='RePrintRequest_PrintDocData_PrintTypeName']")
	WebElement label_PrintType_Main;

	@FindBy(xpath = "//label[@for='RePrintRequest_PrintDocData_PrintTypeName']/parent::div/child::div")
	WebElement value_PrintType_Main;

	@FindBy(xpath = "//label[contains(text(),'User Group')]")
	WebElement label_UserGroup;

	@FindBy(xpath = "//label[@for='RePrintRequest_PageRange']")
	WebElement label_PrintRange;

	@FindBy(xpath = "//input[@id='PageRange_0']/parent::div")
	WebElement label_AllPrintRange;

	@FindBy(xpath = "//input[@id='PageRange_0']")
	WebElement radio_Button_AllPrintRange;

	@FindBy(xpath = "//input[@id='PageRange_1']/parent::div")
	WebElement label_PagesPrintRange;

	@FindBy(xpath = "//input[@id='PageRange_1']")
	WebElement radio_Button_PagesPrintRange;

	@FindBy(xpath = "//label[@for='PageRange_1']")
	WebElement radio_Button_PagesPrintRanges2;

	@FindBy(xpath = "//span[@id='RePrintRequest_Pages-error']")
	WebElement error_message_Reprint_PagesNo;

	@FindBy(xpath = "//span[@id='RePrintRequest_PrintReqDesc-error']")
	WebElement error_message_Reprint_reason;

	@FindBy(xpath = "//label[@for='RePrintRequest_Pages' and text()='Pages']")
	WebElement label_Pages;

	@FindBy(xpath = "//input[@id='RePrintRequest_Pages']")
	WebElement inputField_PageRange;

	@FindBy(xpath = "//label[@for='RePrintRequest_PrintReqDesc' and text()='Reason(s)']")
	WebElement label_ReprintReasons;

	@FindBy(xpath = "//textarea[@id='RePrintRequest_PrintReqDesc']")
	WebElement inputField_Reasons;

	@FindBy(xpath = "//input[@id='RePrintRequest_Pages']")
	WebElement inputField_PagesNo;

	@FindBy(xpath = "//li[@class='select2-results__option select2-results__option--highlighted']")
	WebElement dd_SelectCopyNo;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement buttonSubmitE_sign;

	@FindBy(xpath = "//label[@for='RePrintRequest_CopyNo']")
	WebElement label_CopyNo;

	@FindBy(xpath = "//label[contains(text(),'User Group')]/following-sibling::div/child::button")
	WebElement hyperlink_UserGroup;// button

	@FindBy(xpath = "//label[contains(text(),'Change History Required')]")
	WebElement label_ChangeHistoryRequired;

	@FindBy(xpath = "//label[contains(text(),'Change History Required')]/following-sibling::div/child::span")
	WebElement value_ChangeHistoryRequired;

	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]")
	WebElement label_RequiredCopyCount;

	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]/following-sibling::div/child::span")
	WebElement value_RequiredCopyCount;

	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]")
	WebElement label_RequestForCopyTo;

	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]/following-sibling::div/child::span")
	WebElement value_RequestForCopyTo;

	@FindBy(xpath = "(//label[contains(text(),'Copy To')])[2]")
	WebElement lblcopyToAudit;

	@FindBy(xpath = "(//label[contains(text(),'Copy To')])[2]/following-sibling::div")
	WebElement valcopyToAudit;

//		 table Department elements

	@FindBy(xpath = "//table[@class='table dataTable']/child::thead/child::tr/child::th[contains(text(),'Department(s)')]")
	WebElement label_Department_S;

	@FindBy(xpath = "//table[@class='table dataTable']/child::thead/child::tr/child::th[contains(text(),'Department Name')]")
	WebElement label_DepartmentName;

	@FindBy(xpath = "//table[@class='table dataTable']/child::thead/child::tr/child::th[contains(text(),'Document(s)')]")
	WebElement label_Document_S;

	@FindBy(xpath = "//table[@class='table dataTable']/child::thead/child::tr/child::th[contains(text(),'Preview')]")
	WebElement label_Preview;

	@FindBy(xpath = "//table[@class='table dataTable']/child::tbody/child::tr/child::td[1]")
	WebElement value_DepartmentName;

	@FindBy(xpath = "//table[@class='table dataTable']/child::tbody/child::tr/child::td[2]")
	WebElement value_Document_S;

	@FindBy(xpath = "//table[@class='table dataTable']/child::tbody/child::tr/child::td[3]/child::input")
	WebElement button_Preview;// after clicking this go through the documents scrolls

	@FindBy(xpath = "//label[contains(text(),'No. of Copies')]")
	WebElement label_No_of_Copies;

	@FindBy(xpath = "//label[contains(text(),'No. of Copies')]/following-sibling::div/child::span")
	WebElement value_No_of_Copies;

	@FindBy(xpath = "//span[contains(text(),' Pages')]/parent::div/preceding-sibling::label")
	WebElement label_Print_Range;

	@FindBy(xpath = "//span[contains(text(),' Pages')]")
	WebElement value_Pages_PrintRange;

	@FindBy(xpath = "//label[contains(text(),'No. of Copies')]/parent::div/parent::div/parent::div/following-sibling::div/descendant::label")
	WebElement label_Print_RangeForAllDoc;

	@FindBy(xpath = "//label[contains(text(),'No. of Copies')]/parent::div/parent::div/parent::div/following-sibling::div/descendant::div[3]")
	WebElement value_Print_RangeForAllDoc;

	@FindBy(xpath = "//span[contains(text(),' Pages')]/parent::div/preceding-sibling::label/parent::div/parent::div/parent::div/following-sibling::div/descendant::label")
	WebElement label_Pageslabel;

	@FindBy(xpath = "//span[contains(text(),' Pages')]/parent::div/preceding-sibling::label/parent::div/parent::div/parent::div/following-sibling::div/descendant::div[3]")
	WebElement value_Pageslabel;

	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]")
	WebElement label_PrintRequestValidUpto;

	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]/following-sibling::div/child::span")
	WebElement value_PrintRequestValidUpto;

	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement label_PrintReason;

	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement value_PrintReason; // remarks

	// Workflow sub window elements

	@FindBy(xpath = "//span[text()='Workflow Details']")
	WebElement label_HeadingWorkflowDetails;

	@FindBy(xpath = "//td[contains(text(),'No. of Reviews')]/parent::tr")
	WebElement value_NoOf_Reviews;

	@FindBy(xpath = "//td[contains(text(),'No. of Approvals')]/parent::tr")
	WebElement value_NoOf_Approvals;
	@FindBy(xpath = "//span[text()='Workflow Details']")
	WebElement lblworkFlowDetails;

	@FindBy(id = "WorkFlowDetCloseBtn")
	WebElement btncrossWorkFlowDetails;

	@FindBy(xpath = "//td[text()='No. of Reviews']")
	WebElement lblNoOfReviews;

	@FindBy(xpath = "//td[text()='No. of Reviews']/following-sibling::td")
	WebElement valNoOfReviews;

	@FindBy(xpath = "//td[text()='No. of Approvals']")
	WebElement lblNoOfApprovals;

	@FindBy(xpath = "//td[text()='No. of Approvals']/following-sibling::td")
	WebElement valNoOfApprovals;

	@FindBy(xpath = "//label[contains(text(),'Approvers Group List')]")
	WebElement lblApproverGroupList;

	@FindBy(xpath = "//label[text()='User Group Code']/..")
	WebElement lblUserGroupCode;

	// label User name
	@FindBy(xpath = "//th[text()='User Name']")
	WebElement workFlowDetlblUserName;

	// label role
	@FindBy(xpath = "//th[text()='Role']")
	WebElement workFlowDetlblRole;

	// Names of approvers
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]/preceding-sibling::tr")
	WebElement workFlowDetname1;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]")
	WebElement workFlowDetname2;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[3]")
	WebElement workFlowDetname3;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[4]")
	WebElement workFlowDetname4;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[5]")
	WebElement workFlowDetname5;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[6]")
	WebElement workFlowDetname6;

	@FindBy(id = "WorkFlowDetcancelBtn")
	WebElement btnCancelWorkFlowDet;

	// User Groups sub window elements

	@FindBy(xpath = "//span[contains(text(),'User List')]")
	WebElement label_HeadingUserList;

	@FindBy(xpath = "//th[text()='User Name']")
	WebElement caption_UserName;

	@FindBy(xpath = "//th[text()='Role']")
	WebElement caption_Role;

	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement close_Button_UserList;

	// elements for selected document list sub window

	@FindBy(xpath = "//button[@id='btnModal_RePrintRequest_Document']")
	WebElement addButton_DocumentReprint;

	@FindBy(xpath = "//span[contains(text(),'Selected Document(s) List ')]")
	WebElement label_SelectedDocumentList;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement label_SearchBy;

	@FindBy(xpath = "//span[@id='RePrintRequest_DocumentbtnClientSearch']")
	WebElement searchThisPageBtn;

	@FindBy(xpath = "//div[@id='RePrintRequest_Documentquick-search-div']/descendant::input")
	WebElement searchThisPageTxtBx;

	@FindBy(xpath = "//span[@id='select2-RePrintRequest_Document_selectDdl-container']/../child::span[@class='select2-selection__arrow']")
	WebElement selectfromDropdown;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dropDown_DocumentUnqueCode;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Document Title')]")
	WebElement dropDown_DocumentTitle;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tbody/tr/td[2]")
	WebElement document_title;

	@FindBy(xpath = "//input[@id='RePrintRequest_Document_FindTxt']")
	WebElement documentInputFiled;

	@FindBy(xpath = "//input[@id='RePrintRequest_Document_DisplayBtn']")
	WebElement buttonApply;

	@FindBy(xpath = "//div[@id='modalBody_RePrintRequest_Document']/descendant::td[1]/input")
	WebElement radioButton_SelectDoc;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Unique Code']")
	WebElement label_SelectDocUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Document Title']")
	WebElement label_SelectDocDocumentTitle;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/child::tr[1]")
	WebElement selectedDocument;

	@FindBy(xpath = "//button[@id='RePrintRequest_Document_selectBtn' or text()='Add']")
	WebElement buttonAddForDocumentSelected;

	// -------------------------------------------------------
	// Elements for view existing----------

	@FindBy(xpath = "//div[@class='sub-page-layout-footer-actions']/child::button[@class='caliber-button-tertiary existingList']")
	WebElement button_ViewExisting;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement button_Close_ViewExisting;

	@FindBy(xpath = "//span[@class='popup-close-button iframe-popup-close-button']")
	WebElement button_Close_ReprintRequestParticulars;

	// Elements for Audit trails event-------------------------------------

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[1]")
	WebElement lbl_CompleteATSubHeading_1;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[2]")
	WebElement lbl_CompleteATSubHeading_2;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[3]")
	WebElement lbl_CompleteATSubHeading_3;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[4]")
	WebElement lbl_CompleteATSubHeading_4;

	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]")
	WebElement lbl_DocumentTitle;

	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]/following-sibling::span")
	WebElement val_DocumentTitle;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]")
	WebElement lbl_UniqueCode;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]/following-sibling::span")
	WebElement val_UniqueCode;

	@FindBy(xpath = "(//label[contains(text(),'Revision/Change Details')])")
	WebElement lbl_RevisionChangeDetails;

	@FindBy(xpath = "(//label[contains(text(),'Revision/Change Details')])/following-sibling::span")
	WebElement val_RevisionChangeDetails;

	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])")
	WebElement lbl_DistributionDepartments;

	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])/following-sibling::span")
	WebElement val_DistributionDepartments;

	// Final Status labels for all complete AT and Audit Trails

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[1]")
	WebElement lbl_FinalStatus_1;

	@FindBy(xpath = "(//*[contains(text(),'Print ID')]/following-sibling::span/a)")
	WebElement PrintID;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[2]")
	WebElement lbl_FinalStatus_2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[3]")
	WebElement lbl_FinalStatus_3;

	// Events Status labels for all complete AT and Audit Trails

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[1]")
	WebElement lbl_Events_1;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[2]")
	WebElement lbl_Events_2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[3]")
	WebElement lbl_Events_3;

	// -----------------Label initiated---------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]")
	WebElement lblInitiated_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]")
	WebElement lblInitiated_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]")
	WebElement lblInitiated_3;

	// ---------------------User initiator-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[1]")
	WebElement val_Initiator_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[1]")
	WebElement val_Initiator_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[1]")
	WebElement val_Initiator_User_3;

	// -------------------- Date and Time Initiated ------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[2]")
	WebElement val_Initiated_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[2]")
	WebElement val_Initiated_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[2]")
	WebElement val_Initiated_Date_3;

	// ---------------label remarks reasons initiated ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_Initiate_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::span")
	WebElement lblRemarks_Initiate_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::span")
	WebElement lblRemarks_Initiate_3;

	// ---------Initiated Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[3]")
	WebElement val_Initiated_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[3]")
	WebElement val_Initiated_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[3]")
	WebElement val_Initiated_Remarks_3;

	// -----------------Label Returned---------------------------------------------

	@FindBy(xpath = "(// p[@class='status-message' and text()='Returned'])[1]")
	WebElement lblReturned_1;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Returned'])[2]")
	WebElement lblReturned_2;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Returned'])[3]")
	WebElement lblReturned_3;

	// ---------------------User Returned-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[1]/following-sibling::p[1]")
	WebElement val_Returned_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[2]/following-sibling::p[1]")
	WebElement val_Returned_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[3]/following-sibling::p[1]")
	WebElement val_Returned_User_3;

	// -------------------- Date and Time Returned------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[1]/following-sibling::p[2]")
	WebElement val_Returned_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[2]/following-sibling::p[2]")
	WebElement val_Returned_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[3]/following-sibling::p[2]")
	WebElement val_Returned_Date_3;

	// ---------------label remarks reasons Returned ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[1]/following-sibling::span")
	WebElement lblRemarks_Returned_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[2]/following-sibling::span")
	WebElement lblRemarks_Returned_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[3]/following-sibling::span")
	WebElement lblRemarks_Returned_3;

	// ---------Returned Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[1]/following-sibling::p[3]")
	WebElement val_Returned_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[2]/following-sibling::p[3]")
	WebElement val_Returned_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[3]/following-sibling::p[3]")
	WebElement val_Returned_Remarks_3;

	// -----------------Label Re-Initiation-----------------

	@FindBy(xpath = "(// p[@class='status-message' and text()='Re-Initiated'])[1]")
	WebElement lblRe_Initiation_1;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Re-Initiated'])[2]")
	WebElement lblRe_Initiation_2;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Re-Initiated'])[3]")
	WebElement lblRe_Initiation_3;

	// ---------------------User Re-Initiation-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[1]/following-sibling::p[1]")
	WebElement val_Re_Initiation_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[2]/following-sibling::p[1]")
	WebElement val_Re_Initiation_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[3]/following-sibling::p[1]")
	WebElement val_Re_Initiation_User_3;

	// -------------------- Date and Time Re-Initiation------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[1]/following-sibling::p[2]")
	WebElement val_Re_Initiation_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[2]/following-sibling::p[2]")
	WebElement val_Re_Initiation_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[3]/following-sibling::p[2]")
	WebElement val_Re_Initiation_Date_3;

	// ---------------label remarks reasons Re-Initiation ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_Re_Initiation_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[2]/following-sibling::span")
	WebElement lblRemarks_Re_Initiation_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[3]/following-sibling::span")
	WebElement lblRemarks_Re_Initiation_3;

	// ---------Re-Initiation Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[1]/following-sibling::p[3]")
	WebElement val_Re_Initiation_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[2]/following-sibling::p[3]")
	WebElement val_Re_Initiation_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[3]/following-sibling::p[3]")
	WebElement val_Re_Initiation_Remarks_3;

	// -----------------Label Approved---------------------------------------------

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[1]")
	WebElement lblApproved_1;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[2]")
	WebElement lblApproved_2;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[3]")
	WebElement lblApproved_3;

	// ---------------------User Approved-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[1]")
	WebElement val_Approved_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[1]")
	WebElement val_Approved_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[1]")
	WebElement val_Approved_User_3;

	// -------------------- Date and Time Approved------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[2]")
	WebElement val_Approved_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[2]")
	WebElement val_Approved_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[2]")
	WebElement val_Approved_Date_3;

	// ---------------label remarks reasons Approved ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::span")
	WebElement lblRemarks_Approved_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::span")
	WebElement lblRemarks_Approved_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::span")
	WebElement lblRemarks_Approved_3;

	// ---------Returned Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_3;

	// Approve Status label audit trail
	@FindBy(xpath = "//div[@id='approve-status']/span[1]")
	WebElement lblApproveStatus1;

	// Approve Status label audit trail
	@FindBy(xpath = "//div[@id='approve-status']/span[2]")
	WebElement lblApproveStatus2;
	// - drop elements----------------------
	@FindBy(xpath = "//p[text()='Dropped']")
	WebElement lblDropped;// Re-initiated label

	@FindBy(xpath = "//p[text()='Dropped']/following-sibling::p[1]")
	WebElement dropped_By;// reinitiaed_By Skumar 5

	@FindBy(xpath = "//p[text()='Dropped']/following-sibling::p[2]")
	WebElement dropped_Date;

	@FindBy(xpath = "//p[text()='Dropped']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblDroppedRemarks;

	@FindBy(xpath = "//p[text()='Dropped']/following-sibling::p[3]")
	WebElement droppedRemarks;
	// -------------------------------------------------------

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[1]")
	WebElement lbl_ValNoOfApprovalRequird1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[2]")
	WebElement lbl_ValNoOfApprovalRequird1_2;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[3]")
	WebElement lbl_ValNoOfApprovalRequird1_3;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]")
	WebElement lbl_ValNoOfApprovalCompleted0_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[2]")
	WebElement lbl_ValNoOfApprovalCompleted0_2;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[3]")
	WebElement lbl_ValNoOfApprovalCompleted0_3;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]")
	WebElement lbl_ValNoOfApprovalCompleted1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[2]")
	WebElement lbl_ValNoOfApprovalCompleted1_2;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[3]")
	WebElement lbl_ValNoOfApprovalCompleted1_3;

	@FindBy(xpath = "//tbody/tr[1]")
	WebElement rowDocumentPreparation;

	@FindBy(xpath = "//tbody/tr[2]")
	WebElement rowDocumentPreparation2;

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a") // 1
	WebElement linkFormat;

	@FindBy(xpath = "//span[@id='FormatPreviewCloseBtn']") // 2
	WebElement btnFormatPreviewClose; // close btn

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a") // 3
	WebElement link_ExternalDocument;

	@FindBy(xpath = "//div[@style='height:520px']/../div/span") // 4
	WebElement btnPreview_CloseExternalDocument;// close btn

	@FindBy(xpath = "/html/body/form/section/section/div[3]/div/div/div[1]/span") // 4
	WebElement btnPreview_CloseExternalDocument_1;// close btn

	@FindBy(xpath = "//a[@class='back-button audit-back-button']") // 5
	WebElement btnBack_View_CompleteAuditTrails; // arrow back btn

	@FindBy(css = "a[class='back-button audit-back-button'] > i")
	WebElement backButton;

	@FindBy(xpath = "//input[@id='PreviewBtn']")
	WebElement btnPreview_Document;

	// external button
	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkInsideMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLink_ChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[3]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAuditAssociate;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[5]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAuditAssociate;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[6]/td/a")
	WebElement hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate;

	// Final Audit Trails Elements

	@FindBy(xpath = "//span[text()='Audit Trails']/parent::span")
	WebElement lbl_AuditTrailsDocumentStageHeading;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement lblAuditTrailsHeading;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement lblAuditTrailsSubHeading;

	@FindBy(xpath = "//label[contains(text(),'Print Type')]")
	WebElement label_PrintTypeAT;

	@FindBy(xpath = "//label[contains(text(),'Print Type')]/parent::div/child::span")
	WebElement value_PrintTypeAT;

	@FindBy(xpath = "//label[contains(text(),'Copy To')]")
	WebElement label_CopyToDepartmantAT;

	@FindBy(xpath = "//label[contains(text(),'Document Reprint')]")
	WebElement label_DocumentReprint;

	@FindBy(xpath = "//label[contains(text(),'Document Reprint')]/following-sibling::span")
	WebElement value_DocumentReprint;

	@FindBy(xpath = "//label[contains(text(),'Copy To')]/parent::div/child::span")
	WebElement value_CopyToDepartmantAT;

	@FindBy(xpath = "//label[contains(text(),'Print Range')]")
	WebElement label_PrintRangeAT;

	@FindBy(xpath = "//label[contains(text(),'Print Range')]/parent::div/child::span")
	WebElement value_PrintRangeAT;

	@FindBy(xpath = "//label[contains(text(),'Pages')]")
	WebElement label_Pages_At;

	@FindBy(xpath = "//label[contains(text(),'Pages')]/following-sibling::span")
	WebElement value_Pages_At;

	@FindBy(xpath = "//label[contains(text(),'Copy No.')]")
	WebElement label_CopyNoAT;

	@FindBy(xpath = "//label[contains(text(),'Copy No.')]/parent::div/child::span")
	WebElement value_CopyNoAT;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]")
	WebElement label_ReasonAT;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]/parent::div/child::span")
	WebElement value_ReasonAT;

	@FindBy(xpath = "//label[contains(text(),'Print ID')]")
	WebElement label_PrintID_AT;

	@FindBy(xpath = "//label[contains(text(),'Print ID')]/parent::div/child::span/child::a")
	WebElement value_PrintID_AT;

	@FindBy(xpath = "//label[contains(text(),'Reprint ID')]")
	WebElement label_ReprintID_AT;

	@FindBy(xpath = "//label[contains(text(),'Reprint ID')]/parent::div/child::span")
	WebElement value_ReprintID_AT;

	@FindBy(xpath = "//div[@class='approve-status']/child::span[1]")
	WebElement lbl_ValNoOfApprovalRequird_1;

	@FindBy(xpath = "//div[@class='approve-status']/child::span[2]")
	WebElement lblValNoOfApprovalCompleted_0;

	@FindBy(xpath = "//div[@class='approve-status']/child::span[2]")
	WebElement lblValNoOfApprovalCompleted_1;
	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']/child::span")
	WebElement btnClose_AuditTrails;

	@FindBy(xpath = "//*[@id='PrintReqModal']/div/div/div[1]/span")
	WebElement btnClose_AuditTrailsPrint;

	// Return and Re-Initiation, approval flow with Audit trails
	@FindBy(xpath = "//span[@id='MainTitle']")
	WebElement lblApprovalPageHeading;

	@FindBy(xpath = "//span[@id='SubTitle']")
	WebElement lblApprovalPage_SubHeading;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement lblRevision_Registration; // At approval page

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_2']/parent::div/../../../child::label")
	WebElement labelDecision;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_2']/parent::div")
	WebElement labelbtnApprove;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_2']")
	WebElement rdobtnApprove;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_3']/parent::div")
	WebElement labelbtnReturn;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_3']")
	WebElement rdobtnReturn;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_4']/parent::div")
	WebElement labelbtnDrop;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_4']")
	WebElement rdobtnDrop;// click

	@FindBy(xpath = "//div[@class='sub-page-layout-footer-actions']/following::button[@id='btnSubmit']")
	WebElement btnSubmitEsign1;

	@FindBy(xpath = "//label[@class='title-heading']/following-sibling::textarea/../child::label")
	WebElement labelRemarks_Reason;

	@FindBy(xpath = "//label[@class='title-heading']/following-sibling::textarea")
	WebElement txtAreaRemarks;

	@FindBy(xpath = "//span[text()='Enter Value' and @id='Remarks-error']")
	WebElement errorMsg_EnterValue_Decision_at_Reprint_ReturnPage;

	@FindBy(xpath = "//span[text()='Select Value' and @id='SelectedDecision-error']")
	WebElement errMsg_SelectValue_Remarks_Reason_at_Prep_ReturnPage;

	@FindBy(xpath = "//span[text()='Enter Value' and @id='RePrintRequest_Remarks-error']")
	WebElement errorMsg_EnterValue_at_Reprint_Re_InitiationPage;

	// label decision
	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement lblDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement rdoApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/.")
	WebElement rdoReturn;

	// label returned
	@FindBy(xpath = "//td[text()='Returned']")
	WebElement lblRetuned;

	// label returned by
	@FindBy(xpath = "//td[text()='Returned']/following-sibling::td[1]")
	WebElement lblReturnedBy;

	// label returned by
	@FindBy(xpath = "//td[text()='Returned']/following-sibling::td[2]")
	WebElement lblReturnedOn;

	// label returned suggestion
	@FindBy(xpath = "//td[text()='Returned']/following-sibling::td[3]")
	WebElement lblReturnedSuggestion;

	// label reinitiated by
	@FindBy(xpath = "//td[text()='Re-initiated']")
	WebElement lblReinitiated;

	// label reinitiated by
	@FindBy(xpath = "//td[text()='Re-initiated']/following-sibling::td[1]")
	WebElement lblReinitiatedBy;

	// label reinitiated On
	@FindBy(xpath = "//td[text()='Re-initiated']/following-sibling::td[2]")
	WebElement lblReinitiatedOn;

	// label reinitiated Suggestion
	@FindBy(xpath = "//td[text()='Re-initiated']/following-sibling::td[1]")
	WebElement lblReinitiatedSuggestion;

	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement rdoDrop;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement lblReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(id = "Remarks")
	WebElement txtResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
	WebElement linkAdd;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement btnSearchIcon1;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnClose;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement lblResonsOrRemarksStandReasonsOrRemarks;

	// Approved label
	@FindBy(xpath = "//input[@data-ucode='Approved']/.")
	WebElement lblapproved;

	// Approved radio button
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement rdoApproved;

	@FindBy(id = "RemarksbtnClientSearch")
	WebElement buttonSearchIcon;

	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement textSearchBox;

	@FindBy(xpath = "//*[@id='ListTabStd']/tbody/tr[1]/td/input")
	WebElement approvedradiobutton;

	// Remarks cancel button
	@FindBy(id = "Remarks_cancelBtn")
	WebElement btnRemarksCancel;
	//
	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	// final submit button
	@FindBy(xpath = "//span[@class='float-left field-validation-valid']/following-sibling::button")
	WebElement finalSubmit;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

	@FindBy(xpath = "//div[@id='approve-status']/span[1]")
	WebElement approverStatus1;

	@FindBy(xpath = "//div[@id='approve-status']/span[2]")
	WebElement approverStatus2;

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']")
	WebElement lblApproved;// Approved label

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']/following-sibling::p[1]")
	WebElement approved_By;// Approved By Skumar 4

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']/following-sibling::p[2]")
	WebElement approved_Date;//

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblApprovedRemarks;

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']/following-sibling::p[3]")
	WebElement approvedRemarks;

	@FindBy(id = "RePrintRequest_PrintReqDesc")
	WebElement PrintReqDesc;

	@FindBy(id = "RePrintRequest_Pages")
	WebElement RePrintRequestPages;

	@FindBy(id = "RePrintRequest_Remarks")
	WebElement Remarks;

	@FindBy(xpath = "//input[@id='AppClsJson']/parent::div/child::button")
	WebElement buttonsubmitbutton;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;
	
	@FindBy(xpath = "//span[text()='Reprint']//parent::li")
	WebElement ReprintMenu;

	// ---------------------------------------------------------------------------------------

	public DocumentReprintRequest() {

		PageFactory.initElements(driver, this);

	}

	/*
	 * Method for Document Reprint request initiation document
	 */

	public void document_Reprint_Req_Registration(HashMap<String, String> testData) {

		s = "";
		N = "-00";

		prop = ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES"))

		{

			s = TextUtils.randomvalue(3);

		}

		documentTitleUniqueCodeval = "OQ-SOP-";

		setUniquecode(initUniquecode = documentTitleUniqueCodeval + s);

		waitForElementVisibile(docsiqIcon);

////	//---------------------------------------------------------------------------
////			// --Reprint for All(Doc) Main and Associate document---------
//
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click2(docsiqIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		waitForElementVisibile(documentManagermenu);
		click2(documentManagermenu, "Click on Document Manager menu.",
				"<div><b>*</b> Document Manager menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager menu");
		click2(transactionmenu, "Click on Transactions menu.",
				"<div><b>*</b> Transactions menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu should be displayed.</div>",
				"Transactions menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu is displayed.</div>",
				"Transactions menu");
		click2(submenu_RePrintRequest, "Click on Reprint Request menu.",
				"<div><b>*</b> Reprint Request menu should be clicked.</div>"
						+ "<div><b>*</b> 'Reprint Request Document List' screen should be displayed.</div>",

				"Reprint Request menu." + "<div><b>*</b> 'Reprint Request Document List' screen is displayed.</div>",
				"Reprint Request menu");
		switchToBodyFrame(driver);

		// ----Select By Dropdown advance search button print ID-----------------
		click2(searchArea, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Print ID, Document Title and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Print ID, Document Title and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddSelect_PrintID, "Click on Print ID option.",
				"<div><b>*</b> Print ID option should be clicked.</div>"
						+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
				"Print ID option.</div>" + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
		//String PrintID = Document_PrintRequestFlow_0R1A_310.PrintidUniqueCode;
		
		String PrintID = "2025320QualiSection114-000/All/P4";
		
		sendKeys(txtBoxMainDocType, "Enter valid data into the Reprint ID textbox.", PrintID,
				"Entered data should be displayed in the Reprint ID textbox.", "Print ID", "Print ID");
		click2(btnApply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");

		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Reprint Request Registration Initiation screen should be displayed.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> Reprint Request Registration Initiation screen is displayed.</div>",
				"Record appeared based on search criteria");
		TimeUtil.shortWait();
		waitForElementVisibile(labelPageHeading);

		waitForElementVisibile(labelPage_SubHeading);

		click2(addButton_DocumentReprint, "Click on 'Add Item' button of Document Reprint.",
				"<div><b>*</b> 'Add Item' button of Document Reprint should be clicked.</div>"
						+ "<div><b>*</b> Selected Document(s) List window should be displayed.",
				"'Add Item' button of Document Reprint."
						+ "<div><b>*</b> Selected Document(s) List window is displayed.</div>",
				"Add Item button");
		waitForElementVisibile(label_SelectedDocumentList);

		//String uniqueCode1 = PrintID.substring(0, PrintID.length() - 7);
	//	System.out.println(uniqueCode1);

		waitForElementVisibile(label_SearchBy);

		click2(selectfromDropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Document Title' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");// serachArea
		click2(dropDown_DocumentUnqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique code option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique code option." + "<div><b>*</b> Find textbox is displayed.", "Unique Code option");
        String uniq = "2025320QualiSection114-000";
       sendKeys(documentInputFiled, "Enter valid data into the Find textbox.", uniq,
				"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(buttonApply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");

		waitForElementVisibile(selectedDocument);

		TimeUtil.shortWait();
		click2(radioButton_SelectDoc, "Click on radio button of record appeared based on search criteria.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.",
				"Radio button." + "<div><b>*</b> Add button is enabled.", "Radio button");
		click2(buttonAddForDocumentSelected, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked."
						+ "<div><b>*</b> Selected Document(s) List window should be closed."
						+ "<div><b>*</b> Reprint Request Registration Initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Selected Document(s) List window is closed."
						+ "<div><b>*</b> Reprint Request Registration Initiation screen is displayed.",
				"Add button");

		TimeUtil.shortWait();
		if (label_DocTitle.isDisplayed()) {
			waitForElementVisibile(label_DocTitle);

		}
		waitForElementVisibile(value_DocTitle);

		if (label_CopyToDepartment.isDisplayed()) {
			waitForElementVisibile(label_CopyToDepartment);

		}
		waitForElementVisibile(value_CopyToDepartment);

		if (label_PrintID.isDisplayed()) {
			waitForElementVisibile(label_PrintID);

		}
//		click2(hyperLink_PrintID, "Click on Print ID hyperlink.",
//				"<div><b>*</b> Print ID hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Print Request-Audit Trails screen should be displayed.",
//				"Print ID hyperlink." + "<div><b>*</b> Print Request-Audit Trails screen should be displayed.</div>",
//				"Print ID hyperlink");
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		waitForElementVisibile(label_HeadingPrintRequest_AT);
//
//		waitForElementVisibile(label_SubHeadingPrintRequest_AT);
//
//		scrollToViewElement(label_ChangeHistoryRequired);
//
//		scrollToViewElement(label_Department_S);
//
//		click2(button_Preview, "Click on Preview button.",
//				"<div><b>*</b> Preview button should be clicked.</div>"
//						+ "<div><b>*</b> Document preview should be displayed.</div>",
//				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
//		TimeUtil.mediumWait();
////		TimeUtil.longwait();
////		driver.switchTo().frame(0);
////		click2(hyperLinkInsideMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
////				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
////						+ "<div><b>*</b> Main document preview should be displayed.",
////				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
////				"Main document hyperlink");
////		TimeUtil.mediumWait();
////		scrollDownMethodUsingFor();
////		scrollUpMethodUsingFor();
////		TimeUtil.shortWait();
////		click2(hyperLink_ChangeHistoryPreviewApprovalAudit, "Click on Associate document hyperlink.",
////				"<div><b>*</b> Associate document hyperlink should be clicked.</div>"
////						+ "<div><b>*</b> Associate document preview should be displayed.",
////				"Associate document hyperlink." + "<div><b>*</b> Associate document preview is displayed.",
////				"Associate document hyperlink");
////		TimeUtil.mediumWait();
////		scrollDownMethodUsingFor();
////		scrollUpMethodUsingFor();
////		TimeUtil.mediumWait();
//
//	//	driver.switchTo().parentFrame();
//		click2(btnPreview_CloseExternalDocument_1, "Click on close pop-up.",
//				"<div><b>*</b> Close pop-up should be clicked.</div>"
//						+ "<div><b>*</b> Document preview should be closed.</div>"
//						+ "<div><b>*</b> Print Request-Audit Trails screen should be displayed.</div>",
//				"Close pop-up." + "<div><b>*</b> Document preview is closed.</div>"
//						+ "<div><b>*</b> Print Request-Audit Trails screen is displayed.</div>",
//				"Close pop-up");
//		
//
//		TimeUtil.shortWait();
//		if (label_No_of_Copies.isDisplayed()) {
//			scrollToViewElement(label_No_of_Copies);
//			waitForElementVisibile(label_No_of_Copies);
//
//		}
//
//		if (label_Print_RangeForAllDoc.isDisplayed()) {
//
//		}
//
//		if (label_PrintRequestValidUpto.isDisplayed()) {
//
//		}
//
//		if (label_PrintReason.isDisplayed()) {
//
//		}
//
//		TimeUtil.mediumWait();
//
//		scrollToViewElement(lbl_FinalStatus_1);
//
//		TimeUtil.shortWait();
//
//		scrollToViewElement(lblApproved_1);
//
//		scrollToViewElement(lblApproveStatus1);
//
//		waitForElementVisibile(backButton);
//
//		scrollToViewElement(backButton);
//		click2(backButton, "Click on Back arrow.",
//				"<div><b>*</b> Back arrow should be clicked."
//						+ "<div><b>*</b> Print Request-Audit Trails screen should be closed.</div>"
//						+ "<div><b>*</b> Reprint Request Registration Initiation screen should be displayed.</div>.",
//				"Back arrow." + "<div><b>*</b> Print Request-Audit Trails screen is closed.</div>"
//						+ "<div><b>*</b> Reprint Request Registration Initiation screen is displayed.</div>.",
//				"Back arrow");
//		TimeUtil.shortWait();
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();

		click2(searchArea_allDoc, "Click on 'Copy No' Dropdown.",
				"<div><b>*</b> 'Copy No' Dropdown should be clicked."
						+ "<div><b>*</b> 'Copy No' search textbox should be displayed.",
				"'Copy No' Dropdown." + "<div><b>*</b> 'Copy No' search textbox is displayed.", "'Copy No' Dropdown");
		sendKeys(searchBox, "Enter valid 'Copy No' into the 'Copy No' textbox.", testData.get("copyNo"),
				"Entered data should be displayed in the 'Copy No' textbox.", "Copy No", "Copy No");

		click2(dd_SelectCopyNo, "Click on the 'Copy No' displayed based on search criteria.",
				"The 'Copy No' displayed based on search criteria should be clicked.",
				"the 'Copy No' displayed based on search criteria.", "Copy No");

		TimeUtil.shortWait();
		if (radio_Button_PagesPrintRange.isDisplayed()) {
			click2(radio_Button_PagesPrintRange, "Click on 'Pages' radio button.",
					"<div><b>*</b> Pages radio button should be clicked.</div>"
							+ "<div><b>*</b> pages field along with textbox should be displayed.</div>",
					"Pages radio button." + "<div><b>*</b> pages field along with textbox is displayed.</div>",
					"Pages radio button");
		} else {
			click2(radio_Button_PagesPrintRanges2, "Click on 'Pages' radio button.",
					"<div><b>*</b> Pages radio button should be clicked.</div>"
							+ "<div><b>*</b> pages field along with textbox should be displayed.</div>",
					"Pages radio button." + "<div><b>*</b> pages field along with textbox is displayed.</div>",
					"Pages radio button");
		}
		sendKeys(inputField_PagesNo, "Enter valid data into the 'Pages' textbox.", "2",
				"Entered data should be displayed in the 'Pages' textbox.", "Pages", "Pages");

		sendKeys(inputField_Reasons, "Enter valid data into the 'Reason(s)' textbox.", "Reprint request",
				"Entered data should be displayed in the 'Reason(s)' textbox.", "Reason(s)", "Reason(s)");
		TimeUtil.shortWait();
//		scrollToViewElement(button_ViewExisting);
//		TimeUtil.longwait();
//		click2(button_ViewExisting, "Click on View Existing button.",
//				"<div><b>*</b> View Existing button should be clicked.</div>"
//						+ "<div><b>*</b> Reprint Request  screen should be displayed.",
//				"View Existing button" + "<div><b>*</b> Reprint Request screen is displayed.", "View Existing button");
//		TimeUtil.longwait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//
//		TimeUtil.shortWait();
//
//		click2(searchArea, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
//				+ "<div><b>*</b> The options to search with Top 250 Records, Reprint ID, Reason(s) and Initiated Between should be displayed.</div>",
//				"Search By Dropdown."
//						+ "<div><b>*</b> The options to search with Top 250 Records, Reprint ID, Reason(s) and Initiated Between are displayed.</div>",
//				"Search By Dropdown");
//		click2(ddSelect_ReprintID, "Click on Reprint ID option.",
//				"<div><b>*</b> Reprint ID option should be clicked.</div>"
//						+ "<div><b>*</b> Reprint ID textbox should be displayed.</div>",
//				"Reprint ID option.</div>" + "<div><b>*</b> Reprint ID textbox is displayed.</div>",
//				"Reprint ID option");
//		sendKeys(txtBoxMainDocType, "Enter valid data into the Reprint ID textbox.",
//				testData.get("viewExistingPrintID"), "Entered data should be displayed in the Reprint ID textbox.",
//				"Reprint ID", "Reprint ID");
//		click2(btnApply, "Click on Apply button.",
//				"<div><b>*</b> Apply button should be clicked.</div>"
//						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
//				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
//				"Apply button");
//
//		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//						+ "<div><b>*</b> Reprint Request-Particulars screen should be displayed.</div>",
//				"Record which is displayed based on search criteria."
//						+ "<div><b>*</b> Reprint Request-Particulars screen is displayed.</div>",
//				"Record appeared based on search criteria");
//		click2(button_Close_ReprintRequestParticulars, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be clicked.</div>"
//						+ "<div><b>*</b> Reprint Request Registration Initiation screen should be displayed.",
//				"Close icon." + "<div><b>*</b> Reprint Request Registration Initiation screen is displayed.",
//				"Close icon");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);

		click2(buttonSubmitE_sign, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.Reprint_Request_Confirmation_Message_AC.getValue(),
				CommonStrings.Reprint_Request_Confirmation_Message_AR.getValue());// epiqpwd

		TimeUtil.mediumWait();
		saveUniqueCode(driver, txtConfirmationEsignText);
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Reprint Request Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Reprint Request Document List screen is displayed.</div>",

				"Done button");

	}

	/*
	 * Method for Document Reprint request Approval Audit trails document
	 */

	public void documentReprintReq_ApprovalAuditTrails(HashMap<String, String> testData) {
		waitForElementVisibile(docsiqIcon);

		click2(docsiqIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(documentManagermenu, "Click on Document Manager menu.",

				"<div><b>*</b> Document Manager menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document Manager menu");
		click2(transactionmenu, "Click on Transactions menu.",

				"<div><b>*</b> Transactions menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu should be displayed.</div>",
				"Transactions menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu is displayed.</div>",
				"Transactions menu");
		click2(btnMytasks, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
//		switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();

		TimeUtil.shortWait();
		click2(btn_ReprintRequestApproval, "Click on Reprint Request Approval menu.",
				"<div>* Reprint Request Approval menu should be clicked.</div>"
						+ "<div>* Reprint Request Approval Tasks screen should be displayed.",
				"Reprint Request Approval menu." + "<div>* Reprint Request Approval Tasks screen is displayed.",
				"Reprint Request Approval menu");

		TimeUtil.shortWait();
		TimeUtil.shortWait();

		click2(searchArea, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Reprint ID, Reason(s) and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Reprint ID, Reason(s) and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddSelect_ReprintID, "Click on Reprint ID option.",
				"<div><b>*</b> Reprint ID option should be clicked.</div>"
						+ "<div><b>*</b> Reprint ID textbox should be displayed.</div>",
				"Reprint ID option.</div>" + "<div><b>*</b> Reprint ID textbox is displayed.</div>",
				"Reprint ID option");

		sendKeys(txtBoxMainDocType, "Enter valid data into the Reprint ID textbox.", uniqueCode,
				"Entered data should be displayed in the Reprint ID textbox.", "Reprint ID", "Reprint ID");
		click2(btnApply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");

		
		TimeUtil.mediumWait();
		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Reprint Request Registration Approval screen should be displayed with all the details.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> Reprint Request Registration Approval screen is displayed with all the details.</div>",
				"Record appeared based on search criteria");
		TimeUtil.shortWait();
		waitForElementVisibile(lblApprovalPageHeading);

//		waitForElementVisibile(lblApprovalPage_SubHeading);
//
//		waitForElementVisibile(lblRevision_Registration);

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		scrollToViewElement(lbl_FinalStatus_1);

		TimeUtil.shortWait();

		scrollToViewElement(btnClose_AuditTrails);
		TimeUtil.shortWait();

		scrollToViewElement(lblDecision);

		click2(rdoApprove, "Click on Approve Radio button.",

				CommonStrings.ApproverAddButtonRe_AC1.getValue(), CommonStrings.ApproverAddButtonRe_AR1.getValue(),
				"Approve Radio button");

		scrollToViewElement(linkAdd);
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");

		click2(rdoApproved, "Click on Approve radio button.",

				CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
				"Approve Radio button");

		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButtonRe_AC1.getValue(),
				CommonStrings.ApproverAddButtonRe_AR1.getValue(), "Add button");

		scrollToViewElement(btnSubmitEsign1);
		click2(btnSubmitEsign1, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.confimation_Msg_ReprintApproval_Ac.getValue(),
				CommonStrings.confimation_Msg_ReprintApproval_AR.getValue());

		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> <div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Reprint Request Approval Tasks screen is displayed.</div>",

				"Done button");

////--------------------------- Audit trails for Reprint request for Main Documents-----------------------
//
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click2(docsiqIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		waitForElementVisibile(documentManagermenu);
		click2(documentManagermenu, "Click on Document Manager menu.",
				"<div><b>*</b> Document Manager menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager menu");
		click2(documentManagerAuditTrails, "Click on AuditTrails menu.",
				"<div><b>*</b> AuditTrails menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu should be displayed.",
				"AuditTrails menu" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu is displayed.",
				"AuditTrails menu");
		click2(menu_AuditTrails_ReprintRequest, "Click on Reprint Request menu under AuditTrails menu.",
				"<div><b>*</b> Reprint Request menu should be clicked.</div>"
						+ "<div><b>*</b> Reprint Request-Audit Trails screen Should be displayed.</div>",
				"Reprint Request menu." + "<div><b>*</b> Reprint Request-Audit Trails screen is displayed.</div>",
				"Reprint Request menu");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();

		TimeUtil.shortWait();
		click2(searchArea, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Print ID, Document Title and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Print ID, Document Title and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddSelect_ReprintID, "Click on Reprint ID option.",
				"<div><b>*</b> Reprint ID option should be clicked.</div>"
						+ "<div><b>*</b> Reprint ID textbox should be displayed.</div>",
				"Reprint ID option.</div>" + "<div><b>*</b> Reprint ID textbox is displayed.</div>",
				"Reprint ID option");
//		String initAllDocUniqueCode="03202419-00/All/P3/RP1";

		sendKeys(txtBoxMainDocType, "Enter valid data into the Reprint ID textbox.", uniqueCode,

				"Entered data should be displayed in the Reprint ID textbox.", "Print ID", "Print ID");
//		sendKeys(txtBoxMainDocType, "Enter valid data into the Reprint ID textbox.", initAllDocUniqueCode,
//				"Entered data should be displayed in the Reprint ID textbox.", "Print ID", "Print ID");
		click2(btnApply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");

		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Reprint Request Registration Initiation screen should be displayed.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> Reprint Request Registration Initiation screen is displayed.</div>",
				"Record appeared based on search criteria");

		// Change to ChildFrame.
		driver.switchTo().frame(0);

		TimeUtil.shortWait();
		scrollToViewElement(lbl_FinalStatus_1);
		TimeUtil.shortWait();
		scrollToViewElement(lblApproved);
		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		click2(btnClose_AuditTrails, "Click on Close icon.",
				"<div><b>*</b> Close icon should be closed.</div>"
						+ "<div><b>*</b> Reprint Request Audit Trails screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Reprint Request Audit Trails screen is displayed.</div>", "Close icon");

	}

	//

	/*
	 * Method for Document Reprint request Return document
	 */

	public void documentReprintReq_ReturnAuditTrails(HashMap<String, String> testData) {
//		String Ucode = "SOP_Main_Doc44729-000/All/P3/RP1";

		waitForElementVisibile(docsiqIcon);

		click2(docsiqIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(documentManagermenu, "Click on Document Manager menu.",

				"<div><b>*</b> Document Manager menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document Manager menu");
		click2(transactionmenu, "Click on Transactions menu.",

				"<div><b>*</b> Transactions menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu should be displayed.</div>",
				"Transactions menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu is displayed.</div>",
				"Transactions menu");
		click2(btnMytasks, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
//		switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(btn_ReprintRequestApproval, "Click on Reprint Request Approval menu.",
				"<div>* Reprint Request Approval menu should be clicked.</div>"
						+ "<div>* Reprint Request Approval Tasks screen should be displayed.",
				"Reprint Request Approval menu." + "<div>* Reprint Request Approval Tasks screen is displayed.",
				"Reprint Request Approval menu");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click2(searchArea, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Reprint ID, Reason(s) and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Reprint ID, Reason(s) and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddSelect_ReprintID, "Click on Reprint ID option.",
				"<div><b>*</b> Reprint ID option should be clicked.</div>"
						+ "<div><b>*</b> Reprint ID textbox should be displayed.</div>",
				"Reprint ID option.</div>" + "<div><b>*</b> Reprint ID textbox is displayed.</div>",
				"Reprint ID option");
		sendKeys(txtBoxMainDocType, "Enter valid data into the Reprint ID textbox.", uniqueCode,
				"Entered data should be displayed in the Reprint ID textbox.", "Reprint ID", "Reprint ID");
		click2(btnApply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");

		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Reprint Request Registration Approval screen should be displayed with all the details.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> Reprint Request Registration Approval screen is displayed with all the details.</div>",
				"Record appeared based on search criteria");
		TimeUtil.shortWait();
		waitForElementVisibile(lblApprovalPageHeading);

		waitForElementVisibile(lblApprovalPage_SubHeading);

		waitForElementVisibile(lblRevision_Registration);

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		scrollToViewElement(lbl_FinalStatus_1);

		TimeUtil.shortWait();

		scrollToViewElement(btnClose_AuditTrails);
		TimeUtil.shortWait();

		scrollToViewElement(lblDecision);

		click2(rdoReturn, "Click on Return Radio button.",

				CommonStrings.ApproverAddButtonRe_AC1.getValue(), CommonStrings.ApproverAddButtonRe_AR1.getValue(),
				"Approve Radio button");

		scrollToViewElement(linkAdd);
		TimeUtil.mediumWait();
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");

//		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
//				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
//
//		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.", "Returned",
//				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
//				"Remarks/Reasons.</div>", "Search This Page Textbox");
		TimeUtil.mediumWait();
		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("return"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(btnSearchIcon, "Search button");
			TimeUtil.shortWait();
			TimeUtil.shortWait();
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("return"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		}

		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");

//		click2(rdoApproved, "Click on Approve radio button.",
//				CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
//				"Approve Radio button");

		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButtonRe_AC1.getValue(),
				CommonStrings.ApproverAddButtonRe_AR1.getValue(), "Add button");

		scrollToViewElement(btnSubmitEsign1);
		click2(btnSubmitEsign1, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.confimation_Msg_ReprintApproval_Ac.getValue(),
				CommonStrings.confimation_Msg_ReprintApproval_AR.getValue());

		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> <div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Reprint Request Approval Tasks screen is displayed.</div>",
				"Done button");

//--------------------------- Audit trails for Reprint request for Main Documents-----------------------

//		switchToDefaultContent(driver);
//		click2(docsiqIcon, "Click on docs-iq Icon.",
//				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");
//
//		waitForElementVisibile(documentManagermenu);
//		click2(documentManagermenu, "Click on Document Manager menu.",
//				"<div><b>*</b> Document Manager menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
//				"Document Manager menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> Transactions menu is displayed.</div>",
//				"Document Manager menu");
//		click2(documentManagerAuditTrails, "Click on AuditTrails menu.",
//				"<div><b>*</b> AuditTrails menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Reprint Request menu should be displayed.",
//				"AuditTrails menu" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> Reprint Request menu is displayed.",
//				"AuditTrails menu");
//		click2(menu_AuditTrails_ReprintRequest, "Click on Reprint Request menu under AuditTrails menu.",
//				"<div><b>*</b> Reprint Request menu should be clicked.</div>"
//						+ "<div><b>*</b> Reprint Request-Audit Trails screen Should be displayed.</div>",
//				"Reprint Request menu." + "<div><b>*</b> Reprint Request-Audit Trails screen is displayed.</div>",
//				"Reprint Request menu");
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//
//		TimeUtil.shortWait();
//		click2(searchArea, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
//				+ "<div><b>*</b> The options to search with Top 250 Records, Print ID, Document Title and Initiated Between should be displayed.</div>",
//				"Search By Dropdown."
//						+ "<div><b>*</b> The options to search with Top 250 Records, Print ID, Document Title and Initiated Between are displayed.</div>",
//				"Search By Dropdown");
//		click2(ddSelect_ReprintID, "Click on Reprint ID option.",
//				"<div><b>*</b> Reprint ID option should be clicked.</div>"
//						+ "<div><b>*</b> Reprint ID textbox should be displayed.</div>",
//				"Reprint ID option.</div>" + "<div><b>*</b> Reprint ID textbox is displayed.</div>",
//				"Reprint ID option");
////		String initAllDocUniqueCode="03202419-00/All/P3/RP1";
//
//		sendKeys(txtBoxMainDocType, "Enter valid data into the Reprint ID textbox.", initAllDocUniqueCode,
//				"Entered data should be displayed in the Reprint ID textbox.", "Print ID", "Print ID");
//		click2(btnApply, "Click on Apply button.",
//				"<div><b>*</b> Apply button should be clicked.</div>"
//						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
//				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
//				"Apply button");
//
//		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//						+ "<div><b>*</b> Reprint Request Registration Initiation screen should be displayed.</div>",
//				"Record which is displayed based on search criteria."
//						+ "<div><b>*</b> Reprint Request Registration Initiation screen is displayed.</div>",
//				"Record appeared based on search criteria");
//
//		// Change to ChildFrame.
//		driver.switchTo().frame(0);
//
//		TimeUtil.shortWait();
//
//		scrollToViewElement(lbl_FinalStatus_1);
//
//		TimeUtil.shortWait();
//
//		scrollToViewElement(lblApproved);
//
//		TimeUtil.shortWait();
//
//		TimeUtil.shortWait();
//
//		TimeUtil.shortWait();
//		scrollToViewElement(btnClose_AuditTrails);
//
//		click2(btnClose_AuditTrails, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be closed.</div>"
//						+ "<div><b>*</b> Reprint Request Audit Trails screen should be displayed.</div>",
//				"Close icon." + "<div><b>*</b> Reprint Request Audit Trails screen is displayed.</div>", "Close icon");

	}

	public void RePrintRequest_Registration_Re_Initiation_Main_310(HashMap<String, String> testData) {

	
//		String ucode="SOP_Main_Doc42772-000-DC1/All/P3";
		waitForElementVisibile(docsiqIcon);
		click2(docsiqIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(documentManagermenu, "Click on Document Manager menu.",
				"<div><b>*</b> Document Manager menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager menu");
		click2(transactionmenu, "Click on Transactions menu.",
				"<div><b>*</b> Transactions menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu should be displayed.</div>",
				"Transactions menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Reprint Request menu is displayed.</div>",
				"Transactions menu");
		click2(btnMytasks, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
//		switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(Reprint_Request_Re_Initiation, CommonStrings.ImportApprovalMenu_DC.getValue(),
				CommonStrings.ImportApprovalMenu_AC.getValue(), CommonStrings.ImportApprovalMenu_AR.getValue(),
				"Import Approval Menu");
		TimeUtil.shortWait();
		click2(searchArea, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Reprint ID, Reason(s) and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Reprint ID, Reason(s) and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddSelect_ReprintID, "Click on Print ID option.",
				"<div><b>*</b> Print ID option should be clicked.</div>"
						+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
				"Print ID option.</div>" + "<div><b>*</b> Print ID textbox is displayed.</div>",
				"Print ID option");
		sendKeys(txtBoxMainDocType, "Enter valid data into the Reprint ID textbox.", uniqueCode,
				"Entered data should be displayed in the Reprint ID textbox.", "Print ID", "Print ID");
		click2(btnApply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Reprint Request Registration Approval screen should be displayed with all the details.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> Reprint Request Registration Approval screen is displayed with all the details.</div>",
				"Record appeared based on search criteria");
//		sendKeys(RePrintRequestPages, "Enter the value in 'Pages' field",testData.get("ReInitPages"),
//				"Entered data should be displayed in the ''Pages' textbox.", "'Pages'", "'Pages'");	
		TimeUtil.shortWait();
		sendKeys(PrintReqDesc, "Enter the value in 'PrintReqDesc' field", testData.get("ReIniPrintReqDes"),
				"Entered data should be displayed in the ''PrintReqDesc'' textbox.", "'PrintReqDesc'",
				"'PrintReqDesc'");
		sendKeys(Remarks, "Enter the value in 'Remarks/Reasons' field", testData.get("ReIniRemarks"),
				"Entered data should be displayed in the 'Remarks' textbox.", "'Remarks'", "'Remarks'");
		TimeUtil.shortWait();
		click2(buttonSubmitE_sign, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Approved Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Registration Apprpved Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>", "Done button");
	}
	
	public void Re_Print(HashMap<String, String> testData) throws InterruptedException {

	String ucode = "2025414QualiSection11-000/P1/RP6";
		
		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);
		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagermenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");
		click3(transactionmenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");
		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");
	//	switchToBodyFrame(driver);
	Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.shortWait();
		click2(ReprintMenu, "<div><b>*</b> Click on RePrint menu </div>",
				"<div><b>*</b> Reprint menu should be clicked</div><div><b>*</b> Reprint Document List screen should be displayed.</div>",
				"<div><b>*</b> Reprint menu</div><div><b>*</b> Reprint Document List is displayed.</div>",
				"Reprint menu");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click2(searchArea, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
						+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
				"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
						+ "Print Request Unique Code and Initiated Between is displayed.",
				"Search By Dropdown");
		
		click2(PrintId, "Click on Print Request Unique Code option.",
				"<div><b>*</b> Print Request Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Print Request Unique Code textbox should be displayed.</div>",
				"Print Request Unique Code option."
						+ "<div><b>*</b> Print Request Unique Code textbox is displayed.</div>",
				"Print ID option");
//	String PrintID = Document_PrintRequestFlow_0R1A_310.PrintidUniqueCode;
//		System.out.println(PrintID);
	//	String RePrintID = "2025320QualiSection114-000/All/P4/RP4";
		sendKeys(printRequest_UniqueCode_Textbox,
				"<div><b>*</b> Enter valid Print Request Unique Code into the textbox.",ucode,
				"<div><b>*</b> Print Request Unique Code should be entered and diaplayed in the textbox.</div>",
				"Print Request Unique Code.", "Print Request Unique Code");
		click2(btnApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

//		WebElement printId = driver.findElement(By.xpath("//table[@id='ListTab']/tbody/child::tr/td[4]"));
//		PrintidUniqueCode = printId.getText();
		click2(printhyperlink, "Click on Print hyperlink.",
				"<div><b>*</b> Print hyperlink should be clicked.</div><div><b>*</b> Document Preview should be displayed.</div>",
				"Print hyperlink.</div><div><b>*</b> Document Preview is displayed.</div>", "Print hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
		TimeUtil.longwait();
		TimeUtil.shortWait();
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document Hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.mediumWait();
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
				"Main document change history hyperlink."
						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
				"Main document change history hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.mediumWait();
		click2(printdropdown, "Click on Print Dropdown.",
				"<div><b>*</b> Print Dropdown should be clicked.</div><div><b>*</b> Configured print drivers should be displayed with textbox.</div>",
				"Print Dropdwon.</div><div><b>*</b> Configured print drivers are displayed with textbox.</div>",
				"Print Dropdown");
		TimeUtil.shortWait();
		sendKeys(printdrivertetbox, "Enter valid print driver name into textbox.", testData.get("printdriver"),
				"Print driver name should be entered and dispalyed into textbox.</div>", "Print driver name",
				"Print driver textbox");
		TimeUtil.shortWait();
		waitForElementVisibile(printdiverval);
		click2(printdiverval, "Click on Print driver.",
				"<div><b>*</b> Print driver should be clicked.</div><div><b>*</b> Print driver should be selected.</div>",
				"Print driver.</div><div><b>*</b> Print driver is selected.</div>", "Print Driver");
		TimeUtil.longwait();
		click2(printbutton, "Click Print button.",
				"<div><b>*</b> Print button should be clicked.</div><div><b>*</b> Print is in progress popup should be displayed.</div>",
				"Print button.</div><div><b>*</b> Print is in progress popup is displayed.</div>", "Print button");
		Thread.sleep(2000);
//		closeWindowApp();
		TimeUtil.longwait();
		ActionEngine.saveFileDialog("issuancecodeverificationreprint23");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		WebElement alertOk = driver.findElement(By.xpath("//button[@class='swal-button swal-button--confirm']"));
		TimeUtil.longwait();
		Actions actions = new Actions(driver);
		actions.moveToElement(alertOk).click().perform();

	}
}


