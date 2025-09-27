package com.Automation.Pages.PreprationRegistrationAllFlows;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.PreparationRequestWithApprovalFlow.DocumentPreparationRequestRegistrationApprovalAuditTrails;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

/*
 * This tests is about Verifying of Document Preparation registration with the object flow
 * approval of that document and checking that transaction in Audit trails.
 */

public class Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails extends ActionEngine {

	WebElement ele;
	WebElement getcode;
	String getCode;
	String s;
	public WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(3));
//	String mainDocumentTitle;

	String N = "-000";
	String reffDocUniqueTitle;

	Properties prop;
	public static String command;
	ProcessBuilder processBuilder;
	Process process;

	public static String initUniquecode = "";

//	public static String initMainUniquecode = "";

	public static String getUniqueCode() {
		return initUniquecode;
	}

	public static void setUniquecode(String reffDocUniqueTitle) {
		initUniquecode = reffDocUniqueTitle;
	}

	ESign esign = PageFactory.initElements(driver, ESign.class);
	// ------------------------------------------------------

	String documentTitleCode;

	public static String valChangeControlNumber = "";
	public static String ValApprover_1_AssignedTo = "";

//	public static String initMainDocTitle = "";
//
//	public static String getMainDocTitle() {
//		return initMainDocTitle;
//	}
//
//	public static void setMainDocTitle(String documentTitleCode) {
//		initMainDocTitle = documentTitleCode;
//	}
	// ------------------------------------------------------

	String Currentdate = getCurrentDate("dd MMM yyyy");

	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	WebElement Ele;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = LocatorsRepository.btnMytasks)
	WebElement btnMytasks;

	@FindBy(xpath = LocatorsRepository.btnDocumentTasks)
	WebElement btnDocumentTasks;

	@FindBy(xpath = LocatorsRepository.btnAdvanceSearch)
	WebElement btnAdvanceSearch;

	@FindBy(xpath = LocatorsRepository.globalSearch_Area)
	WebElement globalSearch_Area;

	@FindBy(xpath = LocatorsRepository.btnSearchIcon)
	WebElement btnSearchIcon;

	@FindBy(xpath = LocatorsRepository.btnCloseTotal_RecordsCount)
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = LocatorsRepository.btnTotal_Records_Count)
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement btnTotalRecordCountMsg;

//	@FindBy(xpath = "//button[@class='toast-close-button']")
//	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = LocatorsRepository.ddSelect_Top250Records)
	WebElement ddSelect_Top250Records;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Unique_Code)
	WebElement ddSelect_Doc_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Title)
	WebElement ddSelect_Doc_Title;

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

//	@FindBy(xpath = LocatorsRepository.displayedRecord)
//	WebElement displayedRecord;

	@FindBy(xpath = LocatorsRepository.searchFilterApplyBtn)
	WebElement searchFilterApplyBtn;

	@FindBy(xpath = LocatorsRepository.searchByInitiatedBetweenDropdown)
	WebElement searchByInitiatedBetweenDropdown;

	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Unique_Code)
	WebElement ddSelect_Document_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Title)
	WebElement ddSelect_Document_Title;

	@FindBy(className = "select2-selection__arrow")
	WebElement searchArea;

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

	// Document Preparation Under Preparation Documents List

	@FindBy(xpath = "//span[@id='MainTitle']")
	WebElement lblApprovalPageHeading;

	@FindBy(xpath = "//span[@id='SubTitle']")
	WebElement lblApprovalPage_SubHeading;

	@FindBy(xpath = "//span[@id='MainTitle' or text()=' Document Preparation Request']")
	WebElement lblPageHeading;

	@FindBy(xpath = "//span[@id='SubTitle' or text()='Registration Initiation']")
	WebElement lblPage_SubHeading;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectDisplayDocUnderPreparation;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement selectDisplay_Asso_DocUnderPreparation;

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]/following::textarea/../child::label")
	WebElement lblRevisionChangeDetails;

	@FindBy(xpath = "//div[@id='Preparation_SelRepDom_VMContPup']/../../../child::label")
	WebElement lblDistributionDept;

	@FindBy(xpath = "//div[@id='Preparation_SelRepDom_VMContPup']")
	WebElement val_DistributionDept;

	@FindBy(xpath = "//input[@id='Preparation_WorkflowCode']/../../child::label")
	WebElement lbl_WorkFlow;

	@FindBy(xpath = "//input[@id='Preparation_WorkflowCode']/..")
	WebElement val_WorkFlow;

	@FindBy(xpath = "//span[text()='Enter Value' or @id='PreparationRequest_DocumentDesc-error']/parent::span")
	WebElement errMessageRevisionChangeDetails;

	@FindBy(xpath = "// span[text()='Select Value' ]/parent::span")
	WebElement errMessageSelectExternalDocument;

	@FindBy(xpath = "//div[@id='toast-container']/child::div/child::button")
	WebElement close_ButtonErrorMessage_Pop_Up;

	@FindBy(xpath = "//div[@id='toast-container']/child::div/child::div[@class='toast-message']")
	WebElement errorMessage_Pop_Up_At_Prepration_initiation;

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]/following::textarea")
	WebElement txtRevisionChangeDetails;

	@FindBy(xpath = "//input[@id='Preparation_ECReadWriteCode']/../child::label")
	WebElement lblMainDocUniqueCode;// highlight Unique Code

	// input[@id='Preparation_ECReadWriteCode']/../child::label

	@FindBy(xpath = "//input[@id='Preparation_ECReadWriteCode']")
	WebElement txtUniqueCode;// highlight Unique Code

	@FindBy(xpath = "//input[@id='Preparation_ECReadWriteDesc']/../child::label")
	WebElement lblMainDocumentTitle;// highlight Unique Code

	@FindBy(xpath = "//input[@id='Preparation_ECReadWriteDesc']/../child::label")
	WebElement lbl_txtDocTitle;// highlight Doc Title

	@FindBy(xpath = "//input[@id='Preparation_ECReadWriteDesc']")
	WebElement txtDocTitle;// highlight Doc Title

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[8]/a")
	WebElement hyperLink_viewMainPrepration_Doc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[8]/a")
	WebElement hyperLink_view_ReffPrepration_Doc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[7]/a")
	WebElement hyperLink_ViewEditMainDraftPrepration_Doc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[7]/a")
	WebElement hyperLink_ViewEditReffDocDraftPrepration_Doc;

	// approval level complete audit trails elements
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]/a")
	WebElement hyperLink_Approval_CompleteAT_MainDoc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[6]/a")
	WebElement hyperLink_Approval_CompleteAT_ReffDoc;

	// Element for Associate document Preparation Request
	@FindBy(xpath = "//tbody/tr[@class='click-row odd']")
	WebElement select_Associate_Doc_Prep_Req;

	@FindBy(xpath = "//div[@id='PrevDocListTab_wrapper']/descendant::tr[@class='click-row odd']")
	WebElement select_Associate_Doc_Prep_ReqForRevisionDcoument;

//	   Elements for Departments list selections

	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following::button[@class='btn btn-popup'][1]/../../../child::label")
	WebElement lblAddDistributionDepartments;

	@FindBy(xpath = "//span[@class='popup-value-item-close']")
	WebElement button_RemoveExistingDepartment;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_SelRepDom']")
	WebElement btnAddDistributionDepartments;

	@FindBy(xpath = "//input[@id='PrepCCnumber']")
	WebElement prepChangeControlNumber;

	// Advance Search button
	@FindBy(xpath = "//div[@class='d-inline-block']/following::span[@id='Preparation_SelRepDombtnAdvSearch']")
	WebElement btnDepartmentslist_advanceSearch;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='Preparation_SelRepDombtnClientSearch']")
	WebElement btnGlobalSearchIcon;

	@FindBy(xpath = "//span[@id='Preparation_SelRepDom_CloseBtn']")
	WebElement btn_Close_Department_List;

	// ----------------------------------------------

	@FindBy(xpath = "//span[text()='Department List']")
	WebElement lblDepartmentListHeading;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::thead/child::tr/child::th[contains(text(),'Unique Code')]")
	WebElement lblDepartmentUniqueCode_SubHeading;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::thead/child::tr/child::th[contains(text(),'Department Name')]")
	WebElement lblDepartment_DeptName_SubHeading;

	// ----------------------------------------------

	@FindBy(xpath = "//label/input[@class='form-control caliber-textbox']")
	WebElement txtBoxDeptGlobalsearch;

	@FindBy(xpath = "//div[@class='col-sm-4']/child::span/child::span/child::span/child::span[@class='select2-selection__arrow']")
	WebElement searchboxDD_Departments;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Department Name')]")
	WebElement dd_DepartmentName; // drop down by Department name in department list

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dd_UniqueCode; // drop down by Unique Code in department list

	@FindBy(xpath = "//label[text()='Page Size']")
	WebElement lblformat_Pagesize;

	@FindBy(xpath = "//label[text()='Page Size']/following-sibling::div")
	WebElement format_Pagesize;

	@FindBy(xpath = "//label[text()='Format']/following::div/a/../../child::label")
	WebElement lbl_hyperLink_DocFormat;

	@FindBy(xpath = "//label[text()='Format']/following-sibling::div/a")
	WebElement hyperLink_DocFormat;

	@FindBy(xpath = "//span[@id='FormatPreviewCloseBtn']")
	WebElement btn_FormatPreviewClose;

	// Highlight department and no of copies

	@FindBy(xpath = "//table[@id='RepoDomainTbl']/thead/child::tr/child::th[1]")
	WebElement lblDepartment;

	@FindBy(xpath = "//table[@id='RepoDomainTbl']/thead/child::tr/child::th[2]")
	WebElement lblNoOfCopies;

	@FindBy(xpath = "//table[@id='RepoDomainTbl']/thead/child::tr/child::th[3]")
	WebElement lblDepartmentCheckBox;

	@FindBy(xpath = "//table[@id='RepoDomainTbl']/tbody/tr/td[1]")
	WebElement valDepartment;

	@FindBy(xpath = "//table[@id='RepoDomainTbl']/tbody/tr/td[2]")
	WebElement valNoOfCopies;

	@FindBy(xpath = "//table[@id='RepoDomainTbl']/tbody/tr/td[3]")
	WebElement valDepartmentCheckBox;
	// Workflow List Element--------------------------------------------------------

	@FindBy(xpath = "//span[text()='Workflow List']")
	WebElement lblWorkflow_ListMainHeading;

	@FindBy(xpath = "//table[@id='Preparation_WorkflowWorkflowListTab']/descendant::th[1]")
	WebElement lblWorkflow_ListUniqueCode_SubHeading;

	@FindBy(xpath = "//table[@id='Preparation_WorkflowWorkflowListTab']/descendant::th[2]")
	WebElement lblWorkflow_ListTitle_SubHeading;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_Workflow']/../../../child::label")
	WebElement label_WorkFlow;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_Workflow']")
	WebElement btn_AddItem_Preparation_Workflow;

	@FindBy(xpath = "//span[@id='Preparation_WorkflowbtnClientSearch']")
	WebElement SearchIcon_Workflow_List;

	@FindBy(xpath = "//parent::label/input[@class='form-control caliber-textbox']")
	WebElement global_searchArea_WorkFlow_list;

	@FindBy(xpath = "//span[@id='Preparation_WorkflowbtnAdvSearch']")
	WebElement btn_AdvanceSearch_WorkFlowList;

	@FindBy(xpath = "//span[@id='Preparation_Workflow_CloseBtn']")
	WebElement btn_CloseWorkFlowList;

	@FindBy(xpath = "//div[@id='Preparation_Workflow_filterpanel']/div/div/label/following::span/following::span[@class='select2-selection__arrow']")
	WebElement searchboxDD_WorkFlowList;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dd_Unique_Code_WorkFlowList;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Title')]")
	WebElement dd_Title_WorkFlowList;

	@FindBy(xpath = "//input[@id='Preparation_Workflow_FindTxt']")
	WebElement txtBox_WorkFlowList;

	@FindBy(xpath = "//input[@id='Preparation_Workflow_DisplayBtn']")
	WebElement btn_Apply_WorkFlowList;

	@FindBy(xpath = "//table[@id='Preparation_WorkflowWorkflowListTab']/tbody/tr")
	WebElement selectDisplayedRecord_WorkFlowList;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUser_WorkFlow;

	@FindBy(xpath = "//button[@id='Preparation_Workflow_selectBtn' and @class='caliber-button-primary']")
	WebElement btn_Add_UserWorkFlow;

	// Elements for Associate Documents Preparation request------------------------
	// label repository/section

	// document Version type
	@FindBy(xpath = "//label[@for='PreparationRequest_VersionType']")
	WebElement lblDeptVersionType;

	// Document New radio button
	@FindBy(xpath = "//input[@id='VersionType_0']/..")
	WebElement lblRdoBtndocumentNew;

	// Document Revision radio button
	@FindBy(xpath = "//input[@id='VersionType_1']/..")
	WebElement lblRdoBtndocumentRevision;

	// Document Correction radio button
	@FindBy(xpath = "//input[@id='VersionType_6']/..")
	WebElement lblRdoBtndocumentCorrection;

	// Document Unique Code
	@FindBy(xpath = "//label[text()=' Document Unique Code ']") //
	WebElement lblDocUniqueCode;

	@FindBy(xpath = "//input[@id='PreparationRequest_DocumentCode']") //
	WebElement valDocUniqueCode;

	@FindBy(xpath = "//label[text()='Document Title' and @for='PreparationRequest_DocumentDesc']")
	WebElement lblDocumentTitle;

	@FindBy(xpath = "//div/child::input[@id='PreparationRequest_DocumentDesc']")
	WebElement valDocumentTitle;

	// Document Version Number
	@FindBy(xpath = "//label[text()='Document Version Number']")
	WebElement lbldocVersionNum;

	// PreparationRequestVersionNo
	@FindBy(xpath = "//input[@id='PreparationRequest_VersionNo']")
	WebElement valVersionNumber;

	@FindBy(xpath = "//input[@id='CCnumber']")
	WebElement valReffDocChnageControlNumber;

	// input[@id='CCnumber']

	@FindBy(xpath = "//label[@for='PreparationRequest_RemarksReasons' or text()=' Remark / Reason ']")
	WebElement lblRemarks_Reason;

	@FindBy(xpath = "//label[@class='title-heading']/following-sibling::textarea/../child::label")
	WebElement labelRemarks_Reason;

	@FindBy(xpath = "//label[@class='title-heading']/following-sibling::textarea")
	WebElement txtAreaRemarks;

	// Chnage control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']")
	WebElement labelChangeContronNumber;
	// textbox change control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']/following-sibling::input")
	WebElement textChangeContronNumber;

	@FindBy(xpath = "//a[@id='btnModal_Remarks']")
	WebElement linkRemarksAdd_Standard_Reasons;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-main']/child::div/child::span/child::span[text()='Standard Remarks/Reasons']")
	WebElement lblRemarks_ReasonHeading;// for standard reason change list

	@FindBy(xpath = "//span[@id='RemarksbtnClientSearch']")
	WebElement button_StandardReason_SearchIcon;

	@FindBy(xpath = "//div[@id='ListTabStd_filter']/child::label/child::input")
	WebElement InputField_StandardReason;

	@FindBy(xpath = "//table[@id='ListTabStd']/child::thead/child::tr")
	WebElement lblRemarks_Reason_SubHeading;// for standard reason change list

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement radioButton_Approved_Reason;

	@FindBy(xpath = "//button[@id='Remarks_selectBtn']")
	WebElement buttonAdd_Approved_Reason;

	// -----------------------------------------------

	@FindBy(xpath = "//label[text()=' Department Type ']")
	WebElement lblDepartmentType;

	@FindBy(xpath = "//label[@id='DomainTypeLbl']")
	WebElement val_DepartmentType;

	// main document type label
	@FindBy(xpath = "//th[text()='Main Document Type']")
	WebElement lblmainDocType;

	// description label
	@FindBy(xpath = "//th[text()='Description']")
	WebElement lblDescription;

	// Document Type
	@FindBy(xpath = "//label[text()=' Document Type ']")
	WebElement lblDocType;

	// document type name
	@FindBy(xpath = "//label[@id='DocumentTypeLbl']")
	WebElement val_DocTypeName;

	// label department name
	@FindBy(xpath = "//label[text()=' Department Name ']")
	WebElement lblDeptName;

	@FindBy(xpath = "//label[@id='RepDomainNameLbl']")
	WebElement val_DeptName;

	@FindBy(xpath = "//th[text()='Document Repository ID']")
	WebElement lblDocument_RepositoryID;

	@FindBy(xpath = "//th[text()='Title']")
	WebElement lbl_TitleRepo;

	@FindBy(xpath = "//select[@id='PreparationRequest_Repository_selectDdl']/parent::div/child::label")
	WebElement lblSearchByRepoSection;

	@FindBy(xpath = "//button[@id='PreparationRequest_Repository_Section_cancelBtn']")
	WebElement lblCancelButton_Repository;

	@FindBy(xpath = "//span[text()='Section List']")
	WebElement lbl_SectionList;

	@FindBy(xpath = "//table[@class='table']/child::thead/child::tr/child::th[1]")
	WebElement lbl_SectionID;

	@FindBy(xpath = "//table[@class='table']/child::thead/child::tr/child::th[2]")
	WebElement lbl_SectionTitle;

	@FindBy(xpath = "//label[text()='Repository / Section']")
	WebElement lbl_RepositoryOrSection;

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[text()='Document Repository List']")
	WebElement lblDocumentRepositoryList;

	@FindBy(id = "btnModal_PreparationRequest_Repository")
	WebElement btnAddItemrepositoryOrSection;

	@FindBy(id = "PreparationRequest_RepositorybtnAdvSearch")
	WebElement btnAdvanceSearchRepoOrSect;

	@FindBy(id = "PreparationRequest_Repository_CloseBtn")
	WebElement btnCloseRepoOrSect;

	@FindBy(xpath = "//span[text()='Document Repository ID']")
	WebElement ddRepositoryListSearchBox;

	@FindBy(id = "PreparationRequest_Repository_FindTxt")
	WebElement DDRepositoryTextBox;

	@FindBy(id = "PreparationRequest_Repository_DisplayBtn")
	WebElement btnApplyRepoOrSec;// apply btn for selecting Drop Down repo list.

	@FindBy(xpath = "//input[@name='recordSelection']")
	WebElement rdoBtnRepo_Section_selection;

	// add button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_selectBtn")
	WebElement btnAdd_Section_List;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Document Repository ID')]")
	WebElement ddSelect_Document_Repository_ID; // Select Document_Repository by ID

	@FindBy(xpath = "//li[text()='Document Repository ID']")
	WebElement ddSelect_Document_Repository_ID1; // Select Document_Repository by ID

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Title')]")
	WebElement ddSelect_Repository_Title; //// Select Document_Repository by Title

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr")
	WebElement displayedRecordRepo_1;

	@FindBy(xpath = "//div[@class='d-inline-block  mr-1']/child::input[@id='VersionType_0']")
	WebElement rdoBtnNew;

	@FindBy(xpath = "//div[@class='d-inline-block  mr-1']/child::input[@id='VersionType_1']")
	WebElement rdoBtnRevision;

	@FindBy(xpath = "//div[@class='d-inline-block  mr-1']/child::input[@id='VersionType_6']")
	WebElement rdoBtnDocumentCorrection;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::input[@id='PreparationRequest_DocumentDesc']")
	WebElement txtBoxDocumentTitle;

	@FindBy(xpath = "//span[text()='Existing Document Titles']/parent::button")
	WebElement linkExisting_Document_Title;

	@FindBy(xpath = "//span[@id='PreparationRequest_DocumentTitle_CloseBtn']")
	WebElement closeBtnDocumentTitleList;

	@FindBy(xpath = "//div[@class='form-group']/child::input[@id='PreparationRequest_DocumentCode']")
	WebElement txtBoxDocumentUniqueCode;
	// Add product element
	// -------------------------------------------------------------------------------------------------------

	@FindBy(xpath = "//span[@id='PreparationRequest_RepositoryBaseId-error']")
	WebElement errMsgRepo_Section;// select Value

	@FindBy(xpath = "//span[@id='PreparationRequest_ProductBaseId-error']")
	WebElement errMsgProduct;// select Value

	@FindBy(xpath = "//span[text()='Enter Value' and @id='PreparationRequest_DocumentDesc-error']/parent::span")
	WebElement errMsg_EnterValue_DocumentTitle;

	@FindBy(xpath = "//span[text()='Enter Value' and @id='PreparationRequest_DocumentCode-error']/parent::span")
	WebElement errMsg_EnterValue_DocUniqueCode;

	@FindBy(xpath = "//span[text()='Enter Value' and @id='PreparationRequest_RemarksReasons-error']/parent::span")
	WebElement errMsg_EnterValue_Remarks_Reason;

	@FindBy(xpath = "//span[text()='Select Value' and @id='SelectedDecision-error']")
	WebElement errorMsg_EnterValue_Decision_at_Prep_ReturnPage;

	@FindBy(xpath = "//span[text()='Enter Value' and @id='Remarks-error']")
	WebElement errMsg_EnterValue_Remarks_Reason_at_Prep_ReturnPage;

	@FindBy(xpath = "//span[text()='Enter Value' or @id='Preparation_RevisionChangeDetails-error']/parent::span")
	WebElement errMsgRevisionChangeDetails;

	@FindBy(xpath = "//span[text()='Select Value' or @id='Preparation_ExternalFile-error']/parent::span")
	WebElement errMsgExternalDocumentUplaod;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]/child::span")
	WebElement errorMessege_Document_Re_Initiation_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[1]/child::span")
	WebElement errorMessege_Document_Re_Initiation_2;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]/child::span")
	WebElement errorMessege_Document_Prepration_Initiation_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[1]/child::span")
	WebElement errorMessege_Document_Prepration_Initiation_2;

	@FindBy(xpath = "//label[text()='Product']")
	WebElement lblProductCaption;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-title']/child::span[@id='pageTitle']/child::span[text()='Product List']")
	WebElement lblProductListInFrame;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Unique Code']")
	WebElement lblUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Generic Name']")
	WebElement lblGenericName;

	@FindBy(xpath = "//button[@id='btnModal_PreparationRequest_Product']")
	WebElement btnAddProduct;

	@FindBy(xpath = "//button[@id='PreparationRequest_Product_selectBtn']")
	WebElement btnAddProductWnidow;

	@FindBy(xpath = "//span[@id='PreparationRequest_ProductbtnClientSearch']")
	WebElement btnProductSearchFilterIcon;

	@FindBy(xpath = "//span[@class='Advanced Search' or  @id='PreparationRequest_ProductbtnAdvSearch']")
	WebElement btnAdvanceSearchProduct;

	@FindBy(xpath = "//span[@id='PreparationRequest_Product_CloseBtn']")
	WebElement closeBtnSearchProduct;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement select_product_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement select_product_2;

	@FindBy(xpath = "//span[@class='select2-selection select2-selection--single']/"
			+ "child::span[@id='select2-PreparationRequest_Product_selectDdl-container']")
	WebElement DDProductSearchBox;

	@FindBy(xpath = "//li[text()='Unique Code']")
	WebElement ddProduchUniqueCodeSelect;

	@FindBy(xpath = "//li[text()='Generic Name']")
	WebElement ddProduchGenericNameSelect;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='PreparationRequest_ProductbtnClientSearch']")
	WebElement searchIconProduct;

	@FindBy(xpath = "//input[@id='PreparationRequest_Product_FindTxt']")
	WebElement ddProduchtextBox;

	@FindBy(id = "PreparationRequest_Product_DisplayBtn")
	WebElement btnApplyProduct;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/descendant::input")
	WebElement displayRecordproduct;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/descendant::input")
	WebElement displayRecordproduct1;

	@FindBy(xpath = "//button[@id='PreparationRequest_Product_selectBtn' and @class='caliber-button-primary']")
	WebElement btnAddproduct;

	@FindBy(xpath = "//span[@class='popup-value-item-close PreparationRequest_Productremove-singlepopup']")
	WebElement btnClose_Added_Product;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::input[@id='btnConfirm_1']")
	WebElement btnSubmitEsign;

	// ---------------------------------------------------------------------------------
	// Approver 1 assigned to user group----------------------

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']/preceding::label[contains(text(),'Approver-1 Assigned To ')]")
	WebElement label_Approver_1Assigned;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement button_Add_Approver_1Assigned;

	@FindBy(xpath = "//span[@class='popup-value-item-close Preparation_ToUserToGroup_0remove-singlepopup']")
	WebElement button_RemoveExisting_Approver_1Assigned;

	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkFlowSelection;

	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeSubHeading;

	@FindBy(xpath = "//label[text()='Incharge']")
	WebElement lblInchargeSubHeading;

	@FindBy(xpath = "(//span[text()='User List'])[1]")
	WebElement lblUserListHeadingSingleUser;

	@FindBy(xpath = "//div[@id='Preparation_UserList0_filterpanel']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUser;

	@FindBy(xpath = "//span[@id='Preparation_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserList;

	@FindBy(xpath = "//div[@id='ListTab_filter']/label/input[@class='form-control caliber-textbox']")
	WebElement global_SearchArea;

	@FindBy(id = "Preparation_UserList0_CloseBtn")
	WebElement btn_Close_User_list;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement btn_Add_AssignedtoUserApproval;

	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_0']/parent::div")
	WebElement rdoBtn_AssignToUser;

	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_1']/parent::div")
	WebElement rdoBtn_AssignToUserGroup;

	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0UserGrpDetBtn']")
	WebElement link_review_ApprovalGroup;

	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement btn_Cancel_ApprovalGroup;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_UserList0']")
	WebElement add_ItemSingle_User;

	@FindBy(xpath = "//div[@id='Preparation_UserList0_filterpanel']/div/div/label/following::span[@class='select2-selection__arrow']")
	WebElement dd_Search_BoxUserList;

	@FindBy(xpath = "//span[@id='Preparation_UserList0btnAdvSearch']")
	WebElement btn_AdvanceSearchUserList;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users')]")
	WebElement dd_SelectUserLIst_ByUser;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Role')]")
	WebElement dd_SelectUserLIst_ByRole;

	@FindBy(xpath = "//input[@id='Preparation_UserList0_FindTxt']")
	WebElement txtBox_UserList;

	@FindBy(xpath = "//input[@id='Preparation_UserList0_DisplayBtn']")
	WebElement btnApply_UserList;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUserSingle; // select by single user from users

	@FindBy(xpath = "//button[@id='Preparation_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSingle; // select by single user from users add button

	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSingle;

	// ---------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//label[text()='Find']/following::input[@id='Preparation_SelRepDom_FindTxt']")
	WebElement txtBoxDepartment;

	@FindBy(xpath = "//input[@id='Preparation_SelRepDom_DisplayBtn']")
	WebElement btnaApplyDepartmentList;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/tr/td[3]/button")
	WebElement btnDepartmentAddRow;

	@FindBy(xpath = "//button[@id='Preparation_SelRepDom_selectBtn' and @class='caliber-button-primary']")
	WebElement btnMainDepartmentAdd;

	@FindBy(xpath = "//div[@id='ChgExtDocDiv']/descendant::label[1]")
	WebElement labelChangeUploadedExternalDocument;//

	@FindBy(xpath = "//div[@id='PreviousDocDiv']/descendant::label")
	WebElement labelPreviousVersionDocument;//

	@FindBy(xpath = "//div[@id='ChgExtDocDiv']/descendant::label[2]")
	WebElement labelChangeUploadedExternalDocumentAs_Yes;//

	@FindBy(xpath = "//div[@id='ChgExtDocDiv']/descendant::label[3]")
	WebElement labelChangeUploadedExternalDocumentAs_No;//

	@FindBy(xpath = "//input[@id='ChangeExtDoc_0']")
	WebElement radioButtonChangeUploadedExternalDocumentAs_Yes;//

	@FindBy(xpath = "//input[@id='ChangeExtDoc_1']")
	WebElement radioButtonChangeUploadedExternalDocumentAs_No;//

	@FindBy(xpath = "//label[text()='Previous Version Document']")
	WebElement lblPrevVerDoc;

	// cancel button
	@FindBy(xpath = "/html/body/form/div/div/div/div[1]/span")
	// "//div[@style='height:500px']/preceding-sibling::div/span")
	WebElement buttonClosePreviousDocPreview;

	// view hyper link
	@FindBy(xpath = "//div[@id='PreviousDocDiv']/descendant::a")
	WebElement viewHyperLinkPreviousVersionDoc;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "//label[text()='External Document']")
	WebElement lblExternalDocument;//

	@FindBy(xpath = "//div[@id='SourceDocDiv']/descendant::label[text()='Source Document']")
	WebElement lblSourceDocument;//

	@FindBy(xpath = "//label[text()='External Document']/following::label[@for='Preparation_ExternalFile']")
	WebElement selectExternalDocumentfile;// upload word document

	@FindBy(xpath = "//input[@id='WordPreviewBtn']")
	WebElement wordPreview_Button;// word document Preview button

	// input[@id='Preparation_SourceDocFile']

	// input[@id='WordPreviewBtn']

	@FindBy(xpath = "//input[@id='RunTimePreviewBtn']")
	WebElement Btn_Preview;// word document Preview button

	@FindBy(xpath = "//div[@style='height:520px']/../div/span") // apply this close btn everywhere not easily get xpath
	WebElement btnClosePreview;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[7]")
	WebElement link_DraftPrepration_ViewEdit;// Draft Prepration view/ edit link after main doc esign done.

//	@FindBy(xpath = "//label[text()='Source Document']/following::label[@for='Preparation_SourceDocFile']")
//	WebElement selectSourceDocumentfile;

	@FindBy(xpath = "//div[@id='SourceDocDiv']/descendant::label[text()='Choose File']")
	WebElement selectSourceDocumentfile;

	@FindBy(xpath = "//input[@id='Preparation_ExternalFile']")
	WebElement externalFileUploadElement;

	@FindBy(xpath = "//input[@id='Preparation_SourceDocFile']")
	WebElement sourceFileUploadElement;

	@FindBy(xpath = "//input[@id='RunTimePreviewBtn']")
	WebElement Btn_RunTimePreview;

	@FindBy(xpath = "//div[@id='app-content']/div/div[@id='PreviewModal']//span[@id='PreviewCloseBtn']")
	WebElement Btn_Close_RunTimePreview;// word preview close btn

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
	// ----------------------------------------------------------------------

	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[1]")
	WebElement departmentTableVal1;

	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[2]")
	WebElement departmentTableVal2;

	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[3]")
	WebElement departmentTableVal3;
	// ------------------------------------------------------------------------
	// Elements for Document Preparation Under complete Audit trails level

	@FindBy(xpath = "//span[@id='MainTitle']/..")
	WebElement lbl_Heading_CompleteAuditTrails;

	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lbl_DocumentType;

	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement val_DocumentType;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lbl_DepartmentType;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement valDepartmentType;

	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]")
	WebElement lbl_DocumentRepositorySection;

	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]/following-sibling::span")
	WebElement val_DocumentRepositorySection;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement lbl_DepartmentName;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement val_DepartmentName;

	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lbl_DocumentVersionType;

	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement val_DocumentVersionType;

	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lbl_InitialDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement val_InitialDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lbl_FinalDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement val_FinalDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lbl_UniqueCodeDefinition;

	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement val_UniqueCodeDefinition;

	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lbl_DocumentBaseCode;

	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement val_DocumentBaseCode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lbl_DocumentUniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement val_DocumentUniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Product')]")
	WebElement lbl_Product;

	@FindBy(xpath = "//label[contains(text(),'Product')]/following-sibling::span")
	WebElement val_Product;

	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lbl_DocumentVersionNumber;

	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement val_DocumentVersionNumber;

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]")
	WebElement lbl_Remark_sReason_s;

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]/following-sibling::span")
	WebElement val_Remark_sReason_s;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[1]")
	WebElement lbl_Department_InAT_Table;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[2]")
	WebElement lbl_NoOfCopies_InAT_Table;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[3]")
	WebElement lbl_AllowToView_InAT_Table;

	@FindBy(xpath = "(//table[@class='table']/child::thead/following::tbody/tr)[1]/child::td[1]")
	WebElement val_Department_InAT_Table;

	@FindBy(xpath = "(//table[@class='table']/child::thead/following::tbody/tr)[1]/child::td[2]")
	WebElement val_NoOfCopies_InAT_Table;

	@FindBy(xpath = "(//table[@class='table']/child::thead/following::tbody/tr)[1]/child::td[3]")
	WebElement val_AllowToView_InAT_Table;

	@FindBy(xpath = "//label[contains(text(),'Page Size')]")
	WebElement lbl_PageSize;

	@FindBy(xpath = "//label[contains(text(),'Page Size')]/following-sibling::span")
	WebElement val_PageSize;

	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]")
	WebElement lbl_WorkFlowAT;

	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]/following-sibling::span")
	WebElement val_WorkFlowAT;

	@FindBy(xpath = "//label[contains(text(),'Format')]")
	WebElement lbl_Format;

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement hyperLink_Format;// click

	@FindBy(xpath = "//label[contains(text(),'External Document')]")
	WebElement lbl_ExternalDocument;

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a")
	WebElement hyperLink_ExternalDocument;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lbl_DocumentWriterTask_eSignedBy;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following-sibling::span")
	WebElement val_DocumentWriterTask_eSignedBy;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lbl_DocumentWriterTask_eSignedOn;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]/following-sibling::span")
	WebElement val_DocumentWriterTask_eSignedOn;

	// Elements for Complete Audit trails at preparation Registration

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

	@FindBy(xpath = "//p[@id='status-message-1-0']")
	WebElement lblInitiated_1;

	// p[@id='status-message-1-0']

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]")
	WebElement lblInitiated_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]")
	WebElement lblInitiated_3;

	// ---------------------User initiator-----------------------

	@FindBy(xpath = "//p[@id='approve-name-1-0']")
	WebElement val_Initiator_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[1]")
	WebElement val_Initiator_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[1]")
	WebElement val_Initiator_User_3;

	// -------------------- Date and Time Initiated ------------------

	@FindBy(xpath = "//p[@id='approve-date-1-0']")
	WebElement val_Initiated_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[2]")
	WebElement val_Initiated_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[2]")
	WebElement val_Initiated_Date_3;

	// ---------------label remarks reasons initiated ---------------

	@FindBy(xpath = "//span[@id='event-text-1-0']")
	WebElement lblRemarks_Initiate_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::span")
	WebElement lblRemarks_Initiate_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::span")
	WebElement lblRemarks_Initiate_3;

	// ---------Initiated Remarks Value-------------------

	@FindBy(xpath = "//p[@id='progress-reports-1-0']")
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

	// ---------Approved Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_3;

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

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[7]/td/a")
	WebElement hyperLinkChangeHistoryAssociatePreviewAtViewComment;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[8]/td/a")
	WebElement hyperLinkChangeHistoryAssociatePreviewViewCommentTrackChanges;

	@FindBy(xpath = "//button[@class='btn btn-link']")
	WebElement link_ViewReviewComment;

	@FindBy(xpath = "//tbody/tr[1]/td[7]/a")
	WebElement link_MainDocViewReviewComment_td7;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[1]/div[1]/div[1]/div[1]/span[1]")
	WebElement btnClose_MainPreviewWithEsign;

	@FindBy(xpath = "//tbody/tr[1]/td[6]/a")
	WebElement btn_View_CompleteAuditTrails_Main_Doc;

	@FindBy(xpath = "/html/body/form/div[2]/div/div/div[1]/span")
	WebElement btn_CloseViewReviewComment;

	@FindBy(xpath = "/html/body/form/div[3]/div/div/div[1]/span")
	WebElement btn_Close_ReviewCommentsMain_Doc;

	@FindBy(xpath = "/html/body/form/div[1]/div/div/div[1]/span")
	WebElement btn_Close_ReviewComments_Doc;

	// elements for Associate doc

	@FindBy(xpath = "//tbody/tr[2]/td[6]/a")
	WebElement btn_View_CompleteAuditTrails_Asso_Doc;

	@FindBy(xpath = "//button[@id='RvTrackSheetBtn']")
	WebElement linkReviewComment_S;// Highlight

	@FindBy(xpath = "//span[text()=' Review Comments TrackSheet ']")
	WebElement heading_ReviewComment_TrackSheet;// Highlight

	@FindBy(xpath = "//th[contains(text(),'Main Document')]")
	WebElement headingMainDocument; // Highlight

	@FindBy(id = "//span[@id='select2-CycleNo-container']")
	WebElement all_Cycles; // Highlight

	// label cycle numbers
	@FindBy(xpath = "//label[text()='Cycle No.']")
	WebElement lblCycleNo;

	// drop down cycle numbers
	@FindBy(xpath = "//span[text()='All Cycles']/following-sibling::span")
	WebElement ddCycleNumber;

	// drop down all cycles
	@FindBy(xpath = "//li[text()='All Cycles']")
	WebElement ddAllCycles;

	// drop down cycle0
	@FindBy(xpath = "//li[text()='All Cycles']/following-sibling::li")
	WebElement ddCycle0;

	// label main document
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::th")
	WebElement lblMainDocTitle;

	// label document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tr[2]/th[contains(text(),'Document Unique Code')]")
	WebElement lblDocument_UniqueCode;

	// label document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tr[2]/th[contains(text(),'Document Title')]")
	WebElement lblDocument_Title;

	// value document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tbody[1]/tr/td[1]")
	WebElement valDocument_UniqueCode;

	// value document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tbody[1]/tr/td[2]")
	WebElement valDocument_Title;

	// label associate document
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr/th[contains(text(),'Associated Documents')]")
	WebElement lblassociateDocument;

	// label associate document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr[2]/th[contains(text(),'Document Unique Code')]")
	WebElement lblDocument_UniqueCode_Associate;

	// label associate document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr[2]/th[contains(text(),'Document Title')]")
	WebElement lblDocument_Title_Associate;

	// value associate document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/following-sibling::tbody/tr[1]/td[1]")
	WebElement valDocument_UniqueCode_Associate;

	// value associate document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/following-sibling::tbody/tr[1]/td[2]")
	WebElement valDocument_Title_Associate;

	// export to excel button
	@FindBy(id = "ExportExcelBtn")
	WebElement btnExportToExcel;

	@FindBy(xpath = "//span[@id='ReviewCommentCloseBtn']")
	WebElement BtnReviewCommentClose;// click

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

	@FindBy(xpath = "//div[@class='sub-page-layout-footer-actions']/following::button[@id='btnSubmit']")
	WebElement btnSubmitEsign1;

	// Elements For Documents Preparation Audit trails
	// ------------------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//ul[@id='DMS_Document Manager']/li[8]/a ")
	WebElement documentManagerAuditTrails;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0106']")
	WebElement auditTrailsDocPreparation;

	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddDocumentUniqueCodeSearch;

	@FindBy(xpath = "//section[@class='sub-page-layout sub-page-layout-transaction sub-page-layout-audit inline-form-frame']/child::header/child::div")
	WebElement headingDocument_PreparationAuditTrails;// Hightlight

	@FindBy(xpath = "//span[text()='Audit Trails']/parent::span")
	WebElement lbl_AuditTrailsDocumentStageHeading;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement lbl_Unique_CodeAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement val_Unique_CodeAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement lbl_Document_TitleAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following::span[1]")
	WebElement val_Document_TitleAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]")
	WebElement lbl_Distribution_DepartmentsAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement document_Version_Number;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement documentChangeControlNumberAT;

	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valueApprover_1AssignedTo;

	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following::span[1]")
	WebElement val_Distribution_DepartmentsAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]")
	WebElement lbl_Revision_Change_DetailsAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lbl_Approver_1AssignedTo; // Verify

	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following::span[1]")
	WebElement Val_Approver_1AssignedTo; // Verify

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lbl_ChangeControlNumber; // Verify

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following::span[1]")
	WebElement val_ChangeControlNumber; // Verify

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]/following-sibling::span")
	WebElement val_Revision_Change_DetailsAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Page Size')]")
	WebElement lbl_PageSizeAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Page Size')]/following-sibling::span")
	WebElement val_PageSizeAT; // Verify

	@FindBy(xpath = "//table[@class='table']/child::thead")
	WebElement auditTrailsTableDepartment; // Hightlight

	@FindBy(xpath = "//table[@class='table']/child::tbody")
	WebElement auditTrailsTableDepartment_Name; // Hightlight

	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]")
	WebElement lbl_Work_flowAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]/following::span[1]")
	WebElement val_Work_flowAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Format')]")
	WebElement lbl_formatAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement hyperlink_formatAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'External Document')]")
	WebElement lbl_External_DocumentAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a")
	WebElement hyperlink_External_DocumentAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lbl_DocumentWriter_Task_eSigned_ByAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following::span[1]")
	WebElement val_documentWriter_Task_eSigned_ByAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lbl_Document_Writer_Task_eSigned_OnAT; // Verify

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]/following::span[1]")
	WebElement val_Document_Writer_Task_eSigned_OnAT; // Verify

	@FindBy(xpath = "//div[@class='approve-status']/span[1]") // Audit Trails Reqiured value
	WebElement approvalReqValue;

	@FindBy(xpath = "//div[@class='approve-status']/span[2]") //// Audit Trails Completed value
	WebElement approvalCompletedValue;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']/child::span")
	WebElement btnClose_AuditTrails;

	@FindBy(xpath = "//div[@class='approve-status']")
	WebElement approvalDone;// Hightlight

	// --Margins Elemnets for audit Trails
	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]")
	WebElement lbl_HeadingMargins;// Hightlight Table Heading

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[1]/td[1]")
	WebElement marginTop;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[1]/td[2]")
	WebElement marginTop_Val; // Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[1]/td[3]")
	WebElement marginBottom;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[1]/td[4]")
	WebElement marginBottom_Val;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[2]/td[1]")
	WebElement margin_Left;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[2]/td[2]")
	WebElement marginLeft_Val;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[2]/td[3]")
	WebElement marginRight;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[2]/td[4]")
	WebElement marginRight_Val;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[3]/td[1]")
	WebElement margin_HeaderFromTop;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[3]/td[2]")
	WebElement Margin_HeaderFromTop_Val;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[3]/td[3]")
	WebElement Margin_FooterFromBottom;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[3]/td[4]")
	WebElement Margin_FooterFromBottom_Val;// Hightlight

	// ----------------------------------------------------------------------

	@FindBy(xpath = "//label[text()='Existing Document']")
	WebElement label_ExistingDocument;

	@FindBy(xpath = "//span[@id='WordViewEditErrLbl']/preceding-sibling::a")
	WebElement hyperlink_ExistingDocument;

	@FindBy(xpath = "//label[text()='Existing Document']/parent::div/descendant::a")
	WebElement hyperlink_ExistingDocumentPDF;

	@FindBy(xpath = "//label[text()='Change Uploaded External Document']")
	WebElement label_ChangeUploadedExternalDocument;

	@FindBy(xpath = "//input[@id='ChangeExtDoc_0']/parent::div")
	WebElement radioBtnLabel_Yes;

	@FindBy(xpath = "//input[@id='ChangeExtDoc_0']")
	WebElement radioButton_Yes;

	@FindBy(xpath = "//input[@id='ChangeExtDoc_1']/parent::div")
	WebElement radioBtnLabel_No;

	@FindBy(xpath = "//input[@id='ChangeExtDoc_1']")
	WebElement radioButton_No;

	@FindBy(xpath = "//label[@for='Preparation_Remarks' or text()=' Remark / Reason ']")
	WebElement label_Re_Iniation_RemarkReason;

	@FindBy(xpath = "//label[@for='Preparation_Remarks' or text()=' Remark / Reason ']/following-sibling::textarea")
	WebElement inputField_Re_Iniation_RemarkReason;

	@FindBy(xpath = "//tr[@class='audit-preview-row'][2]/td[4]")
	WebElement remarks_Approver;

//-------------------------------------------------------------------------------------------------------
	// driver.switchTo().frame(0);

	public Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails() {
		PageFactory.initElements(driver, this);

	}

//	String Code = DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode;

	public void verifyUploadAndEditingOfLargeWordDocumentWithAdditionalData(HashMap<String, String> testData)
			throws FindFailed, InterruptedException {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
//			testData.get("findDocNameGlobalSearch")
//			System.out.println("Code from different class" + Code);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					"QA-Prod-RZB-001", CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());

			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
//			System.out.println("Code from different class-1" + Code);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					"QA-Prod-RZB-001", CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		// Record per Page validation
//		myTaskAuditTrailsFieldValidation(lblDocRecordPerPage, inputTxtRecordPerPage, errMsgRecordPerPage,
//				btnAdvanceSearch, btnApply, inputTxtPageNumBox, lblDocPageNumBoxtxt, errMsgPageNumber,
//				msgDisplayNoDataAvailable);
		// -------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title'Menu.", "'Doc. Title'Menus should be clicked.", "'Doc. Title'Menu",
				"Doc. Title");

//		testData.get("docTitle").trim()
		sendKeys(txtBoxDescription, "Enter with valid ‘Doc. Title'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode,
				"Should be Enter with valid ‘Doc. Title'",
				"‘Doc. Title' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record", "Doc. Title");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		 ---Select By Dropdown advance search button Initiated_Between----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
				btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' Menu should be clicked.", "'Doc. Unique Code' Menu",
				"'Doc. Unique Code' Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Enter with valid ‘Doc. Unique Code'", "QA-Prod-RZB-001".trim(),
				"Should be enter with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());

		click3(hyperLink_ViewEditMainDraftPrepration_Doc, "View/Edit Draft Prepration for main document",
				" word document through ‘CCC tool’ screen should be displayed.",
				"word document through ‘CCC tool’ screen displayed", " reff. doc. hyperlink");
//---------------------------------------------------------------------------------
		TimeUtil.longwait();
		TimeUtil.longwait();
//		TimeUtil.longwait();
		String parent = driver.getWindowHandle();
		System.out.println("Parent window ID:-" + parent);
		String previewWindow = driver.getWindowHandles().toArray()[0].toString();
		System.out.println("preview window ID:-" + previewWindow);
		driver.switchTo().window(previewWindow);
		// Wait for the page to fully load
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		TimeUtil.mediumWait();

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		// Use SikuliX to interact with the MS Word document window
		Screen sikuliScreen = new Screen();
		// Use SikuliX to locate and enter data into text fields in the MS Word document
		sikuliScreen.type("C:\\QA_TestDocuments\\CCC_textfield.png",
				"This document is prepared initially with the basic risks identified during the functional specifications for the known risks related to the regulatory requirements and known functional requirements at that stage.");
		// Replace with actual path to text field image
		// You can add more SikuliX actions to interact with other elements in the MS
		// Word window as needed

		TimeUtil.longwait();
		TimeUtil.mediumWait();
		String buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_SaveAndCloseButton.png";
//		String buttonImagePathA1= Runtime.getRuntime().exec("C:\\QA_TestDocuments\\400KB Word Upload.exe");
		Screen screen = new Screen();
		Pattern buttonPattern = new Pattern(buttonImagePath);
		screen.wait(buttonPattern, 10);
		screen.click(buttonPattern);
//		Thread.sleep(90000);
		TimeUtil.longwaitforCCCWordPreview();
		clickOkPopUpUsingRobot();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		driver.switchTo().window(parent);
		switchToBodyFrame(driver);
//---------------------------------------------------------------------------------

		TimeUtil.shortWait();
		click3(hyperLink_ViewEditReffDocDraftPrepration_Doc, "View/Edit Draft Prepration for associate document",
				" word document through ‘CCC tool’ screen should be displayed.",
				"word document through ‘CCC tool’ screen displayed", " reff. doc. hyperlink");
		TimeUtil.longwait();
		parent = driver.getWindowHandle();
		System.out.println("Parent window ID:-" + parent);
		previewWindow = driver.getWindowHandles().toArray()[0].toString();
		System.out.println("preview window ID:-" + previewWindow);
		driver.switchTo().window(previewWindow);
		// Wait for the page to fully load
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		TimeUtil.mediumWait();

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		// Use SikuliX to interact with the MS Word document window
		sikuliScreen = new Screen();
		// Use SikuliX to locate and enter data into text fields in the MS Word document
		sikuliScreen.type("C:\\QA_TestDocuments\\CCC_textfield.png",
				"This document is prepared initially with the basic risks identified during the functional specifications for the known risks related to the regulatory requirements and known functional requirements at that stage.");
		// Replace with actual path to text field image
		// You can add more SikuliX actions to interact with other elements in the MS
		// Word window as needed

		TimeUtil.longwait();
		TimeUtil.mediumWait();
		buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_SaveAndCloseButton.png";
		screen = new Screen();
		buttonPattern = new Pattern(buttonImagePath);
		screen.wait(buttonPattern, 10);
		screen.click(buttonPattern);
//		Thread.sleep(90000);
		TimeUtil.longwaitforCCCWordPreview();
		clickOkPopUpUsingRobot();
		TimeUtil.longwait();
		driver.switchTo().window(parent);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();

		// ------------------------------------------------------------
		System.out.println("word preview at group submission.");
		click3(btnPreview_Document, "Preview document button", "‘Preview’ of the document display with changes made.",
				"‘Preview’ of the document displayed with changes made.", "Documnet preview");

		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
//		TimeUtil.longwait();
		TimeUtil.shortWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.longwait();
//		TimeUtil.mediumWait();
//		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.mediumWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
//		TimeUtil.longwait();
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
				"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
//		TimeUtil.longwait();
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		TimeUtil.shortWait(); // document view audit
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
//		Thread.sleep(55000);
//	String mainDocUniqueCode = ActionEngine.uniqueCode;
		WebElement getcode = driver.findElement(By.xpath("//span[@class='confirmation_text']"));
		saveUniqueCode(driver, getcode);
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
	}

	/*
	 * Method for Document preparation registration initiation for New document
	 * version with external document as pdf upload.
	 */

	public void document320FlowPreparationRegistrationAuditTrails(HashMap<String, String> testData) throws Throwable {

		s = "";
		N = "-000";

		prop = ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

			s = TextUtils.randomvalue(3);

		}
		reffDocUniqueTitle = "QA-Reff-";
		setUniquecode(initUniquecode = reffDocUniqueTitle + s);

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText(), test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		// Record per Page validation
//		myTaskAuditTrailsFieldValidation(lblDocRecordPerPage, inputTxtRecordPerPage, errMsgRecordPerPage,
//				btnAdvanceSearch, btnApply, inputTxtPageNumBox, lblDocPageNumBoxtxt, errMsgPageNumber,
//				msgDisplayNoDataAvailable);
		// -------------------------------------------------
//		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title'Menu.", "'Doc. Title'Menus should be clicked.", "'Doc. Title'Menu",
				"Doc. Title");
		sendKeys(txtBoxDescription, "Enter with valid ‘Doc. Title'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				"Should be Enter with valid ‘Doc. Title'",
				"‘Doc. Title' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record", "Doc. Title");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		 ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' Menu should be clicked.", "'Doc. Unique Code' Menu",
				"'Doc. Unique Code' Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Enter with valid ‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be enter with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(selectDisplayedDocument, "'Main Docuemnt'for preparation initiation",
				"'Main Docuemnt'for preparation initiation should be clicked.</div>" + "</div>" + "<div><b>*</b> "
						+ "registration page Should display",
				"'Main Docuemnt'for preparation initiation.</div>" + "</div>" + "<div><b>*</b> "
						+ "Registration page displayed",
				"Main Document");
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, lblPage_SubHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, txtUniqueCode, txtUniqueCode.getText(), test); // highlight Unique Code

		highLightElement(driver, txtDocTitle, txtDocTitle.getText(), test); // highlight Doc Title
		// --------------------------------------------------------------------
		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
		valChangeControlNumber = ccnNumber.getAttribute("value").trim();
		System.out.println("valChangeControlNumber at Prepration-" + valChangeControlNumber);
		TimeUtil.shortWait();
		click3(btnAddDistributionDepartments, "'Add item' Distribution departments",
				"'Add item' Distribution departments should be clicked and departments screen should display",
				"'Add item'Distribution departments and departments screen displayed", " Add Item");
		click3(btnGlobalSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		TimeUtil.shortWait();
		highLightElement(driver, btn_Close_Department_List, "btn_Close_Department_List", test);
		TimeUtil.shortWait();
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options is displayed",
				"Department");
		click3(dd_UniqueCode, "Unique Code option", "Unique Code option", "Unique Code option", "Unique Code");
		sendKeys(txtBoxDepartment, "Enter valid Deprtment Unique Code into textbox", testData.get("uniqueCode"),
				"should be Enter valid Deprtment Unique Code into textbox", "valid Deprtment Unique Code into textbox",
				"Unique Code");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
		waitForElementVisibile(btnDepartmentAddRow);
		highLightElement(driver, btnDepartmentAddRow, "btnDepartmentAddRow", test);
		// dd by Unique code------
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				"Department");
		click3(dd_DepartmentName, "'Department Name' option", "'Department Name' option",
				"drop down Department Name option", "Department Name");
		sendKeys(txtBoxDepartment, "Enter valid Department Name into textbox", testData.get("departmentName"),
				"should be Enter valid Department Name into textbox", "valid Department Name into textbox",
				"Department");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, lblDepartmentUniqueCode_SubHeading.getText(),
				test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, lblDepartment_DeptName_SubHeading.getText(), test);
		waitForElementVisibile(btnDepartmentAddRow);
		click3(btnDepartmentAddRow, "Department add button", "Department add button", "Department add button",
				"Add button");
		waitForElementVisibile(btnMainDepartmentAdd);
		click3(btnMainDepartmentAdd, "Department main Add button", "Department main Add button",
				"Department main Add button", "Department main Add button");
		TimeUtil.shortWait();
		// highlight for Department Table
		WebElement table = driver.findElement(By.xpath("//table[@id='RepoDomainTbl']"));

		List<WebElement> tableElements = table.findElements(By.xpath(".//*"));
		for (WebElement element : tableElements) {
			highLightElement(driver, element, element.getText(), test);

		}
		try {
			Robot robot = new Robot();

			for (int i = 0; i < 10; i++) {
				robot.keyPress(KeyEvent.VK_PAGE_DOWN);
				robot.delay(150); // add a delay of 1 second
				robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
			}

		} catch (AWTException e) {
			e.printStackTrace();
		}

		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		// Table Margins
//		scrollToViewElement(lbl_HeadingMargins);
//		highLightElement(driver, lbl_HeadingMargins, lbl_HeadingMargins.getText(), test);
//		scrollToViewElement(marginTop);
//		highLightElement(driver, marginTop, marginTop.getText(), test);
//		highLightElement(driver, marginTop_Val, marginTop_Val.getText(), test);
//		highLightElement(driver, marginBottom, marginBottom.getText(), test);
//		highLightElement(driver, marginBottom_Val, marginBottom_Val.getText(), test);
//		scrollToViewElement(margin_Left);
//		highLightElement(driver, margin_Left, margin_Left.getText(), test);
//		highLightElement(driver, marginLeft_Val, marginLeft_Val.getText(), test);
//		highLightElement(driver, marginRight, marginRight.getText(), test);
//		highLightElement(driver, marginRight_Val, marginRight_Val.getText(), test);
//		TimeUtil.shortWait();
//		scrollToViewElement(margin_HeaderFromTop);
//		highLightElement(driver, margin_HeaderFromTop, margin_HeaderFromTop.getText(), test);
//		highLightElement(driver, Margin_HeaderFromTop_Val, Margin_HeaderFromTop_Val.getText(), test);
//		highLightElement(driver, Margin_FooterFromBottom, Margin_FooterFromBottom.getText(), test);
//		highLightElement(driver, Margin_FooterFromBottom_Val, Margin_FooterFromBottom_Val.getText(), test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(format_Pagesize);
		scrollToBottomPage(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
		waitForElementVisibile(format_Pagesize);
		scrollToViewElement(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(hyperLink_DocFormat);
		waitForElementVisibile(hyperLink_DocFormat);
		click3(hyperLink_DocFormat, "hyperLink Document Format", "hyperLink Document Format",
				"hyperLink Document Format", "hyperlink");
		TimeUtil.shortWait();
		click3(btn_FormatPreviewClose, "Format Preview Close Button", "Format Preview Close Button",
				"Format Preview Close Button", "Format Preview Close Button");
		// =====User workflow Selection======================
		TimeUtil.shortWait();
		scrollToViewElement(btn_AddItem_Preparation_Workflow);
		click3(btn_AddItem_Preparation_Workflow, "Add Item Preparation Workflow button",
				"Add Item Preparation Workflow button", "Add Item Preparation Workflow button", "Add Item ");
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListMainHeading);
		highLightElement(driver, lblWorkflow_ListMainHeading, "lblWorkflow_ListMainHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, btn_AdvanceSearch_WorkFlowList, "btn_AdvanceSearch_WorkFlowList", test);
		// ---User workflow Selection by Unique code----------
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' UserGroup title' menus should be display",
				"department dropdown menus and 'Unique Code' UserGroup title' menus displayed", "Dropdown menus");

		click3(dd_Unique_Code_WorkFlowList, "Unique Code menu", "Unique Code menu", "Unique Code menu",
				"Unique Code  menu");
		sendKeys(txtBox_WorkFlowList, "Enter valid Unique Code user group", testData.get("workFlowCode").trim(),
				"Should be Enter " + "</br>+" + "valid Unique Code user group", "valid Unique Code user group",
				"User Group");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, "lblWorkflow_ListUniqueCode_SubHeading", test);
		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, "lblWorkflow_ListTitle_SubHeading", test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, "selectDisplayedRecord_WorkFlowList", test);
		// -User workflow Selection by Title
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' User Group title' option should be display",
				"department dropdown menus and 'Unique Code' User Group title' menus displayed", "WorkFlow list");

		click3(dd_Title_WorkFlowList, " User group Title menu", "User group Title menu", "User group Title menu",
				"Dropdown Title");
		sendKeys(txtBox_WorkFlowList, "Enter valid workFlow Title user group", testData.get("workFlowTitle"),
				"Should be Enter valid workFlow Title User group", "valid workFlow Title User group", "Title");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, lblWorkflow_ListUniqueCode_SubHeading.getText(),
				test);
		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, lblWorkflow_ListTitle_SubHeading.getText(), test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, selectDisplayedRecord_WorkFlowList.getText(),
				test);
		waitForElementVisibile(rdo_Button_SelectUser_WorkFlow);
		click3(rdo_Button_SelectUser_WorkFlow, "Radio button selected User WorkFlow",
				"Radio button selected User WorkFlow", "Radio button selected User WorkFlow", "Radio button");
		waitForElementVisibile(btn_Add_UserWorkFlow);
		click3(btn_Add_UserWorkFlow, "Add button WorkFlow", "Add button WorkFlow", "Add button WorkFlow",
				"WorkFlow" + "</br>" + "Add button");
		// ==========================================================
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1Assigned);
		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroup, "Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUser);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUser, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_User, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserList, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_list);
		highLightElement(driver, btn_Close_User_list, btn_Close_User_list.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		sendKeys(txtBox_UserList, "Enter valid Role", testData.get("role") + "%", "Should be Enter valid User Role",
				" valid User Role", "User Role");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserList, "Enter valid user", testData.get("users"), "Should be Enter valid user", "valid user",
				"User List");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
//		waitForElementVisibile(rdo_Button_SelectUserSingle);
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSingle, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSingle, "btn_Main_AddSelected_UserSingle", test);

		// Assign to user group---------------------------------------------------
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button");
		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
				"HyperLink");
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
		// ================================================================
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblExternalDocument);
//		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);

		if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("pdf")) {
			System.out.println("Uploading pdf 100 MB document");
			TimeUtil.shortWait();
			click3(selectExternalDocumentfile, "select External Document file from local system",
					"select External Document file from local system",
					"select External Document file from local system", "External Document ");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload50MB"));

			TimeUtil.mediumWait();
			scrollToViewElement(lblSourceDocument);
			highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
			click3(selectSourceDocumentfile, "select Source Document file from local system",
					"select Source Document file from local system", "select Source Document file from local system",
					"Source Document ");
			TimeUtil.mediumWait();
			Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));

			TimeUtil.shortWait();
			click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
			TimeUtil.longwait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			runTimePreviewScrollUpAndDown();

			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
					CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
					CommonStrings.Submitbutton_DSC.getValue());
			TimeUtil.shortWait();
			TimeUtil.shortWait();
			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));

		} else if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("word")) {
			System.out.println("Uploading Word 100 MB document");
			TimeUtil.shortWait();
			click3(selectExternalDocumentfile, "select External Document file from local system",
					"select External Document file from local system",
					"select External Document file from local system", "External Document ");
			TimeUtil.mediumWait();
			Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload100MB"));
			TimeUtil.longwait();
			TimeUtil.longwait();

			WebElement element = driver.findElement(By.xpath("//span[@id='Preparation_ExternalFile-error']"));
			waitForElementVisibileErrorWordPreview(element);

			Wait<WebDriver> waitfluent = new FluentWait<>(driver).withTimeout(Duration.ofMinutes(2))
					.pollingEvery(Duration.ofSeconds(2)).ignoring(Exception.class);

			// Wait for the element to be visible
			waitfluent.until(driver -> element.isDisplayed());
			scrollToViewElement(element);
			TimeUtil.shortWait();
			highLightElement(driver, element, "errorMsgPreview", test);
			System.out.println("Error message for word previw:-" + element.getText());
			scrollToViewElement(wordPreview_Button);
			TimeUtil.mediumWait();
			click3(wordPreview_Button, "Word Preview button", "Word Preview button", "Word Preview button",
					"Word Preview button");
			TimeUtil.longwaitforCCCWordPreview();
			String parent = driver.getWindowHandle();
			System.out.println("Parent window ID:-" + parent);
			String previewWindow = driver.getWindowHandles().toArray()[0].toString();
			System.out.println("preview window ID:-" + previewWindow);
			driver.switchTo().window(previewWindow);
			// Wait for the page to fully load
			wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
					.equals("complete"));
			TimeUtil.mediumWait();

			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
//			String buttonImagePath = "C:\\QA_TestDocuments\\CCC_CloseButton.png";
			String buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_CloseButton.png";
			Screen screen = new Screen();
			Pattern buttonPattern = new Pattern(buttonImagePath);

			screen.wait(buttonPattern, 10);
			screen.click(buttonPattern);
			TimeUtil.longwait();
			driver.switchTo().window(parent);
			switchToBodyFrame(driver);
			TimeUtil.longwait();
			click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.longwait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			runTimePreviewScrollUpAndDown();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
					CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
					CommonStrings.Submitbutton_DSC.getValue());
			Thread.sleep(55000);
			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
			Thread.sleep(55000);

		} else if (testData.get("wordFileEdition") != null
				&& testData.get("wordFileEdition").equals("editingWordFile")) {
			System.out.println("File for Editing of Word document.");
			TimeUtil.shortWait();
			scrollToViewElement(selectExternalDocumentfile);
			click3(selectExternalDocumentfile, "select External Document file from local system",
					"select External Document file from local system",
					"select External Document file from local system", "External Document ");
			TimeUtil.mediumWait();
			Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
			TimeUtil.longwait();
//			TimeUtil.longwait();

			WebElement element = driver.findElement(By.xpath("//span[@id='Preparation_ExternalFile-error']"));
			waitForElementVisibileErrorWordPreview(element);

			Wait<WebDriver> waitfluent = new FluentWait<>(driver).withTimeout(Duration.ofMinutes(2))
					.pollingEvery(Duration.ofSeconds(2)).ignoring(Exception.class);

			// Wait for the element to be visible
			waitfluent.until(driver -> element.isDisplayed());
			scrollToViewElement(element);
			TimeUtil.shortWait();
			highLightElement(driver, element, "errorMsgPreview", test);
			System.out.println("Error message for word previw:-" + element.getText());
			scrollToViewElement(wordPreview_Button);
			TimeUtil.mediumWait();
			click3(wordPreview_Button, "Word Preview button", "Word Preview button", "Word Preview button",
					"Word Preview button");
			TimeUtil.waitforCCCWordPreviewAtEditing();
			String parent = driver.getWindowHandle();
			System.out.println("Parent window ID:-" + parent);
			String previewWindow = driver.getWindowHandles().toArray()[0].toString();
			System.out.println("preview window ID:-" + previewWindow);
			driver.switchTo().window(previewWindow);
			// Wait for the page to fully load
			wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
					.equals("complete"));
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();

			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			String buttonImagePath = "C:\\QA_TestDocuments\\CCC_CloseButton.png";
//			String buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_CloseButton.png";
			Screen screen = new Screen();
			Pattern buttonPattern = new Pattern(buttonImagePath);
			screen.wait(buttonPattern, 10);
			screen.click(buttonPattern);
			TimeUtil.longwait();
			driver.switchTo().window(parent);
			switchToBodyFrame(driver);
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			runTimePreviewScrollUpAndDown();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
					CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
					CommonStrings.Submitbutton_DSC.getValue());
			Thread.sleep(10000);
			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
			Thread.sleep(10000);
		} else {
			System.out.println("All sheets are null");
		}
		// document pdf---------------------------------------------------------
		TimeUtil.mediumWait();
		// Flow For Associate Documents Preparation request-----------------------
		waitForClickability(select_Associate_Doc_Prep_Req);
		click3(select_Associate_Doc_Prep_Req, "select Associate Document for Preparation Request",
				"select Associate Document for Preparation Request and associate Document preparation request screen should display",
				"select Associate Document for Preparation Request and associate Document preparation request screen displayed",
				"Associate Selected document");
//		highLightElement(driver, lblDocType, "lblDocType", test);
//		highLightElement(driver, val_DocTypeName, "val_DocTypeName", test);
		TimeUtil.shortWait();

		waitForElementVisibile(btnAddItemrepositoryOrSection);
//		highLightElement(driver, lbl_RepositoryOrSection, "lbl_RepositoryOrSection", test);
		click3(btnAddItemrepositoryOrSection, "Add Item repository section button",
				"Add Item repository section button", "Add Item repository section button",
				CommonStrings.Addbutton_Str.getValue());
////		highLightElement(driver, btnSearchIcon, "btnSearchIcon", test);
//		highLightElement(driver, globalSearch_Area, "globalSearch_Area", test);
//		highLightElement(driver, btnAdvanceSearchRepoOrSect, "btnAdvanceSearchRepoOrSect", test);
////		waitForElementVisibile(btnCloseRepoOrSect);
//		highLightElement(driver, btnCloseRepoOrSect, "btnCloseRepoOrSect", test);
////		waitForElementVisibile(lblDocumentRepositoryList);
//		highLightElement(driver, lblDocumentRepositoryList, "lblDocument Repository List", test);
//		// --- select Repo by Document Repository ID---
//		highLightElement(driver, btnAdvanceSearchRepoOrSect, "btnAdvanceSearchRepoOrSect", test);

		click3(ddRepositoryListSearchBox, "dropdown repository options",
				"dropdown repository menus and Repository ID, Title should appear",
				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
		click3(ddSelect_Document_Repository_ID, "Repository ID", "Repository ID", "Repository ID", "Repository ID");
		sendKeys(DDRepositoryTextBox, "Enter valid Repository Id", testData.get("documentRepositoryID"),
				"valid Repository Id should enter", "valid 'Repository Id'", "Repository ID");
		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		TimeUtil.shortWait();
		// --- select Repo by Title--
		click3(ddRepositoryListSearchBox, "dropdown repository options",
				"dropdown repository menus and Repository ID, Title should appear",
				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
		click3(ddSelect_Repository_Title, "Repository Title", "Repository Title", "Repository Title",
				"Repository Title");
		sendKeys(DDRepositoryTextBox, "Enter valid Repository Title", testData.get("repositoryTitle"),
				"valid Repository Title should enter", "valid 'Repository Title'", "Repository Title");
		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		highLightElement(driver, lbl_SectionList, "lbl_SectionList", test);
		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionID));
		highLightElement(driver, lbl_SectionID, "lbl_SectionID", test);
		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionTitle));
		highLightElement(driver, lbl_SectionTitle, "lbl_SectionTitle", test);
		TimeUtil.shortWait();
		click3(rdoBtnRepo_Section_selection, "section selection radio button", "section selection radio button",
				"section selection radio button", " radio button");
		click3(btnAdd_Section_List, "Add section button", "Add section button", "Add section button",
				" Add section radio button");
		highLightElement(driver, lblCancelButton_Repository, "lblCancelButton_Repository", test);
		TimeUtil.shortWait();
		// --------------------------------------------------------------
//		highLightElement(driver, lblDeptName, "lblDeptName", test);
		highLightElement(driver, val_DeptName, "val_DeptName", test);

//		highLightElement(driver, lblDepartmentType, "lblDepartmentType", test);
		highLightElement(driver, val_DepartmentType, "val_DepartmentType", test);
		// ----------------------------------------------------------------------------
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentCorrection, "lblRdoBtndocumentCorrection", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentTitle));
//		highLightElement(driver, lblDocumentTitle, "lblDocumentTitle", test);
		click(txtBoxDocumentTitle, "txtBoxDocumentTitle");
		sendKeys(txtBoxDocumentTitle, "Enter valid document title", initUniquecode,
				"Valid document  title should be  entered", "Enter valid document title", "documenttitle");
		click3(linkExisting_Document_Title, "hyperlink existing document title ",
				"hyperlink existing  document title and  existing document screen should display",
				"hyperlink existing document title and  existing document screen display", "existing Document link");
		click3(closeBtnDocumentTitleList, "Document title close button", "Document title close button",
				"Document title close button", "close button");
		TimeUtil.shortWait();
		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentUniqueCode));
		sendKeys(txtBoxDocumentUniqueCode, "Enter valid document UniqueCode", initUniquecode,
				"Valid document  UniqueCode should be  entered", "Enter valid document Unique Code",
				"document Unique Code");
//		highLightElement(driver, lbldocVersionNum, "lbldocVersionNum", test);
//		highLightElement(driver, valVersionNumber, "valVersionNumber", test);
//		// ----------------------------------------------------------------------
		// ==Product Flow===================
//		TimeUtil.shortWait();
//		scrollToViewElement(btnAddProduct);
//		TimeUtil.shortWait();
////		highLightElement(driver, lblProductCaption, "highLightElement", test);
//		click3(btnAddProduct, "Add product button",
//				"add product button.</div>" + "</div>" + "<div><b>*</b> product screen should display ",
//				"add product button.</div>" + "</div>" + "<div><b>*</b>product screen displayed ",
//				"Add product button");
//		// global search area
//		click3(btnProductSearchFilterIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search Icon");
////		highLightElement(driver, lblProductListInFrame, "lblProductListInFrame", test);
//		sendKeys(globalSearch_Area, "Enter valid product code ", testData.get("findProductNameGlobalSearch"),
//				"Should Enter valid product code ", "Enter valid product code ", "product code");
//		// label caption highlight product list
//		highLightElement(driver, select_product_1, "select_product_1", test);
//		TimeUtil.shortWait();
//		click3(displayRecordproduct, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		click3(btnAddProductWnidow, "Product add button", "Product add button", "Product add button",
//				"Product add button");
//		click3(btnClose_Added_Product, "close button for added product ", "close button for added product ",
//				"close button for added product ", "close button");
//		TimeUtil.shortWait();
//		click3(btnAddProduct, "Add product button", "add product button and product screen should display ",
//				"add product button and product screen displayed ", "Add Product");
//		// next time add product
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options should display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options is displayed",
//				"Drop down  Searchbox");
//		click3(searchBox, "text Box ", "text Box ", "text Box ", "text Box");
//		click3(ddProduchUniqueCodeSelect, "Product Unique code option", "Product Unique code option",
//				"Product Unique code option", "Unique code");
//		sendKeys(ddProduchtextBox, "Enter valid Product unique code", testData.get("findProductNameVal").trim(),
//				"should be Enter valid Product unique code", "valid Product unique code", " unique code");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(select_product_1));
//		highLightElement(driver, select_product_1, "select_product_1", test);
//		wait.until(ExpectedConditions.elementToBeClickable(displayRecordproduct1));
//		click3(displayRecordproduct1, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		TimeUtil.shortWait();
//		// Search Product with generic name
//		TimeUtil.shortWait();
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options should display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options is displayed",
//				"Drop down  Searchbox");
//		click3(ddProduchGenericNameSelect, "Product Generic Name option", "Product Generic Name option",
//				"Product Generic Name option", "Product Generic Name");
//		sendKeys(ddProduchtextBox, "Enter valid Product Generic Name", testData.get("findProductGenericName").trim(),
//				"should be Enter valid Product Generic Name", "valid Product Generic Name", "Generic Name");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(displayRecordproduct));
//		click3(displayRecordproduct, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		wait.until(ExpectedConditions.elementToBeClickable(btnAddProductWnidow));
//		click3(btnAddProductWnidow, "Add product button", "Add product button", "Add product button",
//				"Add product button");
//		scrollToViewElement(lblRemarks_Reason);
//		highLightElement(driver, lblRemarks_Reason, "lblRemarks_Reason", test);

		sendKeys(textChangeContronNumber, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("changeControlNumber"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");
		TimeUtil.shortWait();
		scrollToViewElement(btnSubmitEsign);
		wait.until(ExpectedConditions.elementToBeClickable(btnSubmitEsign));
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.shortWait();

//-----------------------------------------------------------------------------------------------------------		
		/*
		 * Associate Document Preparation Under Preparation Documents List(after
		 * Associate document Preparation request submit is there)
		 */

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForClickability(selectDisplay_Asso_DocUnderPreparation);
		click3(selectDisplay_Asso_DocUnderPreparation, "Associte document under preparation",
				"Associte document under preparation", "Associte document under preparation", "Associte document");
		TimeUtil.shortWait();
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
		waitForElementVisibile(lblPage_SubHeading); // doc for prep reg
		TimeUtil.shortWait();

		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode reff document unique code", test);
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
		highLightElement(driver, lbl_txtDocTitle, "lbl_txtDocTitle reff document", test);
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title
		TimeUtil.shortWait();
//		waitForElementVisibile(txtRevisionChangeDetails);
//		sendKeys(txtRevisionChangeDetails, "Enter valid remaks", testData.get("revisionChangeDetails"),
//				"Should be enter Enter valid remaks", "valid remaks", "Revision change details");
		highLightElement(driver, lblDistributionDept, "Distribution Department", test);
		highLightElement(driver, val_DistributionDept, "val_DistributionDept", test);
		// highlight for Department Table
		scrollToViewElement(lblDepartment);
		highLightElement(driver, lblDepartment, "lblDepartment", test);
		highLightElement(driver, valDepartment, "valDepartment", test);
		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);
		highLightElement(driver, lbl_hyperLink_DocFormat, "label hyperLink_DocFormat", test);
		TimeUtil.shortWait();
		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
		waitForElementVisibile(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		click3(hyperLink_DocFormat, "Click on hyperlink format", "Click on hyperlink format",
				"Click on hyperlink format", "hyperlink");
		TimeUtil.mediumWait();
		click3(btn_FormatPreviewClose, "close button for Link format", "close button for Link format",
				"close button for Link format", "close button");
		waitForElementVisibile(lbl_WorkFlow);
		highLightElement(driver, lbl_WorkFlow, "label WorkFlow", test);
		waitForElementVisibile(val_WorkFlow);
		highLightElement(driver, val_WorkFlow, "value WorkFlow", test);
		TimeUtil.shortWait();
		// ==Upload Document==================================
		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.shortWait();

		if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("pdf")) {
			System.out.println("Uploading pdf 100 MB document");
			TimeUtil.shortWait();
			click3(selectExternalDocumentfile, "select External Document file from local system",
					"select External Document file from local system",
					"select External Document file from local system", "External Document ");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
//			Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload100MB"));
			Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload50MB"));
			scrollToViewElement(lblSourceDocument);
//		highLightElement(driver, lblSourceDocument, "lblSourceDocument", test);
			highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
			click3(selectSourceDocumentfile, "select Source Document file from local system",
					"select Source Document file from local system", "select Source Document file from local system",
					"Source Document ");
			TimeUtil.mediumWait();
//			@SuppressWarnings("unused")
			Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
			// scrollToViewElement(Btn_Preview);
			TimeUtil.shortWait();
			click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
			TimeUtil.longwait();
//		TimeUtil.mediumWait();
//		switchToBodyFrame(driver);
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			runTimePreviewScrollUpAndDown();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
					CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
					CommonStrings.Submitbutton_DSC.getValue());
			TimeUtil.shortWait();
			TimeUtil.shortWait();
			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));

		} else if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("word")) {
			System.out.println("Uploading Word 100 MB document");
			TimeUtil.shortWait();
			click3(selectExternalDocumentfile, "select External Document file from local system",
					"select External Document file from local system",
					"select External Document file from local system", "External Document ");
			TimeUtil.mediumWait();
			Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload100MB"));
			TimeUtil.longwait();
			TimeUtil.longwait();

			WebElement element = driver.findElement(By.xpath("//span[@id='Preparation_ExternalFile-error']"));
			waitForElementVisibileErrorWordPreview(element);
			Wait<WebDriver> waitfluent = new FluentWait<>(driver).withTimeout(Duration.ofMinutes(2))
					.pollingEvery(Duration.ofSeconds(2)).ignoring(Exception.class);

			// Wait for the element to be visible
			waitfluent.until(driver -> element.isDisplayed());
			scrollToViewElement(element);
			TimeUtil.shortWait();
			highLightElement(driver, element, "errorMsgPreview", test);
			System.out.println("Error message for word previw:-" + element.getText());
			scrollToViewElement(wordPreview_Button);
			TimeUtil.mediumWait();
			click3(wordPreview_Button, "Word Preview button", "Word Preview button", "Word Preview button",
					"Word Preview button");
			TimeUtil.longwaitforCCCWordPreview();
			String parent = driver.getWindowHandle();
			System.out.println("Parent window ID:-" + parent);
			String previewWindow = driver.getWindowHandles().toArray()[0].toString();
			System.out.println("preview window ID:-" + previewWindow);
			driver.switchTo().window(previewWindow);
			// Wait for the page to fully load
			wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
					.equals("complete"));
			TimeUtil.mediumWait();

			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			String buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_CloseButton.png";
			Screen screen = new Screen();
			Pattern buttonPattern = new Pattern(buttonImagePath);
			screen.wait(buttonPattern, 10);
			screen.click(buttonPattern);
			TimeUtil.longwait();
			driver.switchTo().window(parent);
			switchToBodyFrame(driver);
			TimeUtil.longwait();
			click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.longwait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			runTimePreviewScrollUpAndDown();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
					CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
					CommonStrings.Submitbutton_DSC.getValue());
			Thread.sleep(55000);
			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
			Thread.sleep(55000);

		} else if (testData.get("wordFileEdition") != null
				&& testData.get("wordFileEdition").equals("editingWordFile")) {
			System.out.println("File for Editing of Word document.");
			TimeUtil.shortWait();
			click3(selectExternalDocumentfile, "select External Document file from local system",
					"select External Document file from local system",
					"select External Document file from local system", "External Document ");
			TimeUtil.mediumWait();
			Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));

			TimeUtil.longwait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();

			WebElement element = driver.findElement(By.xpath("//span[@id='Preparation_ExternalFile-error']"));
			waitForElementVisibileErrorWordPreview(element);

			Wait<WebDriver> waitfluent = new FluentWait<>(driver).withTimeout(Duration.ofMinutes(2))
					.pollingEvery(Duration.ofSeconds(2)).ignoring(Exception.class);

			// Wait for the element to be visible
			waitfluent.until(driver -> element.isDisplayed());
			scrollToViewElement(element);
			TimeUtil.shortWait();
			highLightElement(driver, element, "errorMsgPreview", test);
			System.out.println("Error message for word previw:-" + element.getText());
			scrollToViewElement(wordPreview_Button);
			TimeUtil.mediumWait();
			click3(wordPreview_Button, "Word Preview button", "Word Preview button", "Word Preview button",
					"Word Preview button");
			TimeUtil.waitforCCCWordPreviewAtEditing();
			String parent = driver.getWindowHandle();
			System.out.println("Parent window ID:-" + parent);
			String previewWindow = driver.getWindowHandles().toArray()[0].toString();
			System.out.println("preview window ID:-" + previewWindow);
			driver.switchTo().window(previewWindow);
			// Wait for the page to fully load
			wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
					.equals("complete"));
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();

			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.mediumWait();
			String buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_CloseButton.png";
			Screen screen = new Screen();
			Pattern buttonPattern = new Pattern(buttonImagePath);
			screen.wait(buttonPattern, 10);
			screen.click(buttonPattern);
			TimeUtil.longwait();
			driver.switchTo().window(parent);
			switchToBodyFrame(driver);
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			runTimePreviewScrollUpAndDown();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
					CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
					CommonStrings.Submitbutton_DSC.getValue());
			Thread.sleep(15000);
			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
			Thread.sleep(15000);
		} else {
			System.out.println("All sheets are null");
		}
		/*
		 * complete Audit trails for main and Associate document Elements for hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
		waitForClickability(hyperLink_viewMainPrepration_Doc);
		click3(hyperLink_viewMainPrepration_Doc, "Complete audit trails for main document",
				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
				"‘Complete Audit Trails-Audit Trails’ screen displayed", " Associate document hyperlink");

		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);
		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);
		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);
		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);
		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
		scrollToViewElement(val_DocumentVersionType);
		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);
		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);
		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
		scrollToViewElement(val_UniqueCodeDefinition);
		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);
		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//		scrollToViewElement(lbl_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);
		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		if (lblInitiated_1.isDisplayed()) {
			highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
			highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
			highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
			highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
			highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
		}
//		if (lblReturned_1.isDisplayed()) {
//			highLightElement(driver, lblReturned_1, "lblInitiated_1", test);
//			highLightElement(driver, val_Returned_User_1, "val_Returned_User_1 skumar4", test);
//			highLightElement(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
//			highLightElement(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
//			highLightElement(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);
//
//		}
//		if (lblRe_Initiation_1.isDisplayed()) {
//			highLightElement(driver, lblRe_Initiation_1, "lblRe_Initiation_1", test);
//			highLightElement(driver, val_Re_Initiation_User_1, "val_Re_Initiation_User_1", test);
//			highLightElement(driver, val_Re_Initiation_Date_1, "val_Re_Initiation_Date_1", test);
//			highLightElement(driver, lblRemarks_Re_Initiation_1, "lblRemarks_Re_Initiation_1", test);
//			highLightElement(driver, val_Re_Initiation_Remarks_1, "val_Re_Initiation_Remarks_1", test);
//		}
//		if (lblApproved_1.isDisplayed()) {
		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);
//		}

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);
		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);
		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);
		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);
//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		TimeUtil.shortWait();
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(lbl_PageSize);
		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
		highLightElement(driver, val_PageSize, "val_PageSize", test);
		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);
		scrollToViewElement(lbl_Format);
		highLightElement(driver, lbl_Format, "lbl_Format", test);
		// -Highlight
		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", "close button");
		TimeUtil.shortWait();
		if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("pdf")) {
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "Preview document");
			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
					"Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
		} else if (testData.get("wordFileEdition") != null
				&& testData.get("wordFileEdition").equals("editingWordFile")) {
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "Preview document");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortertWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
					"Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
		} else if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("word")) {
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "Preview document");
			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
					"Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
		}
		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
		TimeUtil.shortWait();
		// Event section at preparation registration
		scrollToViewElement(lbl_FinalStatus_2);
		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_2, "label Events", test);

		scrollToViewElement(lblInitiated_2);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

//		scrollToViewElement(lblReturned_2);
//		highLightElement(driver, lblReturned_2, "lblReturned_2", test);
//		highLightElement(driver, val_Returned_User_2, "val_Returned_User_2 skumar4", test);
//		highLightElement(driver, val_Returned_Date_2, "val_Returned_Date_2", test);
//		highLightElement(driver, lblRemarks_Returned_2, "lblRemarks_Returned_2", test);
//		highLightElement(driver, val_Returned_Remarks_2, "val_Returned_Remarks_2", test);
//
//		scrollToViewElement(lblRe_Initiation_2);
//		highLightElement(driver, lblRe_Initiation_2, "lblRe_Initiation_2", test);
//		highLightElement(driver, val_Re_Initiation_User_2, "val_Re_Initiation_User_2", test);
//		highLightElement(driver, val_Re_Initiation_Date_2, "val_Re_Initiation_Date_2", test);
//		highLightElement(driver, lblRemarks_Re_Initiation_2, "lblRemarks_Re_Initiation_2", test);
//		highLightElement(driver, val_Re_Initiation_Remarks_2, "val_Re_Initiation_Remarks_2", test);
//		}
//		if (lblApproved_2.isDisplayed()) {
//			highLightElement(driver, lblApproved_2, "lblApproved_2", test);
//			highLightElement(driver, val_Approved_User_2, "val_Approved_User_2", test);
//			highLightElement(driver, val_Approved_Date_2, "val_Approved_Date_2", test);
//			highLightElement(driver, lblRemarks_Approved_2, "lblRemarks_Approved_2", test);
//			highLightElement(driver, val_Approved_Remarks_2, "val_Approved_Remarks_2", test);
//		}

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);

		TimeUtil.mediumWait();
		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "Back Button", test);
		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		/*
		 * Elements for hyperlink complete Audit Trails-- view For Reference doc
		 */
		TimeUtil.mediumWait();
		click3(hyperLink_view_ReffPrepration_Doc, "Complete audit trails forassociate document",
				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
				"‘Complete Audit Trails-Audit Trails’ screen displayed", "hyperlink");
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);

		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);

		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);

		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);

//		scrollToViewElement(lbl_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		scrollToViewElement(lbl_Remark_sReason_s);
//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

//		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
//		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
//		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
//		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
//		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);

		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);

		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);

		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);

		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", " close button");
		TimeUtil.shortWait();
		if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("pdf")) {
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "Preview document");
			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
					"Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
		} else if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("word")) {
			System.out.println("Word preview at external document");
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "Preview document");

			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
					"Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
		} else if (testData.get("wordFileEdition") != null
				&& testData.get("wordFileEdition").equals("editingWordFile")) {
			System.out.println("Word preview at external document");
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "Preview document");

			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
					"Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.shortWait();
		}
		TimeUtil.shortWait();
		scrollUpPage(driver);
		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
		TimeUtil.shortWait();
//		waitForElementVisibile(backButton);
//		highLightElement(driver, backButton, "backButton", test);
		doubleClick(driver, backButton, "backButton");
//--------------------------------------------------------------------------------------------------------
		// ====Draft/View-Edit Lnk for main and Associate document.=====
		if (testData.get("wordFileEdition") != null && testData.get("wordFileEdition").equals("editingWordFile")) {
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(hyperLink_ViewEditMainDraftPrepration_Doc, "View/Edit Draft Prepration for main document",
					" word document through ‘CCC tool’ screen should be displayed.",
					"word document through ‘CCC tool’ screen displayed", " reff. doc. hyperlink");
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			String parent = driver.getWindowHandle();
			System.out.println("Parent window ID:-" + parent);
			String previewWindow = driver.getWindowHandles().toArray()[0].toString();
			System.out.println("preview window ID:-" + previewWindow);
			driver.switchTo().window(previewWindow);
			// Wait for the page to fully load
			wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
					.equals("complete"));
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();

			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			// Use SikuliX to interact with the MS Word document window
			Screen sikuliScreen = new Screen();
			// Use SikuliX to locate and enter data into text fields in the MS Word document
			sikuliScreen.type("C://WF//docs-iq_TestAutomation//Documents//CCC_textfield.png",
					"This document is prepared initially with the basic risks identified during the functional specifications for the known risks related to the regulatory requirements and known functional requirements at that stage.");
			// Replace with actual path to text field image
			// You can add more SikuliX actions to interact with other elements in the MS
			// Word window as needed

			TimeUtil.longwait();
			TimeUtil.mediumWait();
			String buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_SaveAndCloseButton.png";
			Screen screen = new Screen();
			Pattern buttonPattern = new Pattern(buttonImagePath);
			screen.wait(buttonPattern, 10);
			screen.click(buttonPattern);
//			Thread.sleep(90000);
			TimeUtil.waitforCCCWordPreviewAtEditing();
			clickOkPopUpUsingRobot();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			driver.switchTo().window(parent);
			switchToBodyFrame(driver);
			// ==Draft/View-Edit Lnk for Associate document.======
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(hyperLink_ViewEditReffDocDraftPrepration_Doc, "View/Edit Draft Prepration for associate document",
					" word document through ‘CCC tool’ screen should be displayed.",
					"word document through ‘CCC tool’ screen displayed", " reff. doc. hyperlink");
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			parent = driver.getWindowHandle();
			System.out.println("Parent window ID:-" + parent);
			previewWindow = driver.getWindowHandles().toArray()[0].toString();
			System.out.println("preview window ID:-" + previewWindow);
			driver.switchTo().window(previewWindow);
			// Wait for the page to fully load
			wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
					.equals("complete"));
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();

			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			// Use SikuliX to interact with the MS Word document window
			sikuliScreen = new Screen();
			// Use SikuliX to locate and enter data into text fields in the MS Word document
			sikuliScreen.type("C://WF//docs-iq_TestAutomation//Documents//CCC_textfield.png",
					"This document is prepared initially with the basic risks identified during the functional specifications for the known risks related to the regulatory requirements and known functional requirements at that stage.");
			// Replace with actual path to text field image
			// You can add more SikuliX actions to interact with other elements in the MS
			// Word window as needed

			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_SaveAndCloseButton.png";
			screen = new Screen();
			buttonPattern = new Pattern(buttonImagePath);
			screen.wait(buttonPattern, 10);
			screen.click(buttonPattern);
//			Thread.sleep(90000);
			TimeUtil.waitforCCCWordPreviewAtEditing();
			clickOkPopUpUsingRobot();
			TimeUtil.longwait();
			driver.switchTo().window(parent);
			switchToBodyFrame(driver);
			TimeUtil.shortWait();
		}
		// -------------------------------------------------------------
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// main Preview Document with Group Esign submission
		if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("pdf")) {
			click3(btnPreview_Document, "Preview document button",
					"‘Preview’ of the document display with changes made.",
					"‘Preview’ of the document displayed with changes made.", "Documnet preview");
			TimeUtil.shortWait();
			driver.switchTo().frame(0);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.mediumWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.mediumWait();
			click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.mediumWait();
			click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
					"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			TimeUtil.shortWait(); // document view audit
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
		} else if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("word")) {
			System.out.println("word preview at group submission.");
			click3(btnPreview_Document, "Preview document button",
					"‘Preview’ of the document display with changes made.",
					"‘Preview’ of the document displayed with changes made.", "Documnet preview");

			driver.switchTo().frame(0);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.shortWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.mediumWait();
//			TimeUtil.longwait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.mediumWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
//			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.mediumWait();
			click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
			TimeUtil.longwait();
//			TimeUtil.longwait();
//			TimeUtil.longwait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.mediumWait();
			click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
					"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
//			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			TimeUtil.shortWait(); // document view audit
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
		} else if (testData.get("wordFileEdition") != null
				&& testData.get("wordFileEdition").equals("editingWordFile")) {
			System.out.println("word preview at group submission.");
			TimeUtil.mediumWait();
			click3(btnPreview_Document, "Preview document button",
					"‘Preview’ of the document display with changes made.",
					"‘Preview’ of the document displayed with changes made.", "Documnet preview");

			driver.switchTo().frame(0);
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
//			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.mediumWait();
			click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
					"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
					CommonStrings.ClosePreviewButton_Str.getValue());
			TimeUtil.shortWait(); // document view audit
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
		}
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.shortWait();
		Thread.sleep(20000);
//		String mainDocUniqueCode = ActionEngine.uniqueCode;
		WebElement getcode = driver.findElement(By.xpath("//span[@class='confirmation_text']"));
		saveUniqueCode(driver, getcode);

		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
//-------------------------------------------------------------------------------------------------------
		// --Audit Trails for main Documents
		switchToDefaultContent(driver);
//		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), CommonStrings.DocsIqIcon_DSC.getValue());
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsDocPreparation, CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AR.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue());
		switchToBodyFrame(driver);
		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		click3(searchArea, "Dropdown Selection button", "Dropdown Selection button", "Dropdown Selection button",
				"Selection button");
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"Unique Code");
		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", " Doc.Unique Code");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Records count");
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(), "Close button");
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());

		// Change to ChildFrame.
		// ----------------------------------------------------------
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				"Main Heading Audit trails Document_Preparation", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim());

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim());
		verifyCaptionContains(documentChangeControlNumberAT, valChangeControlNumber, valChangeControlNumber);

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);

		highLightElement(driver, lbl_PageSizeAT, "lbl_PageSizeAT", test);
		verifyExactCaption(val_PageSizeAT, testData.get("sizeOfPage"), testData.get("sizeOfPage"));// Page Size

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);

		verifyExactCaption(hyperlink_formatAT, testData.get("MainDocumentFormat"), testData.get("MainDocumentFormat")); // Format
		click3(linkFormat, "link format preview", "link format preview", "link format preview", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);

		if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("pdf")) {
			System.out.println("PDF preview at main Doc Audit Trails");
			waitForElementVisibile(link_ExternalDocument);
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "hyperlink");
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.longwait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.mediumWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
					"Document preview close button", "Preview close button");
			driver.switchTo().frame(0);
		} else if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("word")) {
			System.out.println("Word preview at main Doc Audit Trails");
			waitForElementVisibile(link_ExternalDocument);
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "hyperlink");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.shortWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.shortWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.mediumWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
					"Document preview close button", "Preview close button");
			driver.switchTo().frame(0);

		} else if (testData.get("wordFileEdition") != null
				&& testData.get("wordFileEdition").equals("editingWordFile")) {
			System.out.println("editing of Word preview at main Doc Audit Trails");
//			waitForElementVisibile(link_ExternalDocument);
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "hyperlink");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);

			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			click3(hyperLinkAssociatePreviewApprovalAudit, "Main document track changes preview",
					"Main document track changes preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "document track changes Preview should appeared",
					"Main document track changes preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "document track changes Preview is appeared",
					"Main Docuemnt track changes preview");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
					"Document preview close button", "Preview close button");
			driver.switchTo().frame(0);
		}
		TimeUtil.shortWait();

		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		highLightElement(driver, val_documentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);

		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, initEsignUserName, initEsignUserName);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("DD-MMM-YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
				val_Initiated_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		TimeUtil.shortWait();
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
		// Audit Trails for Associate Doc------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
//		waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
//		highLightElement(driver, lbl_AuditTrailsDocumentStageHeading, "lbl_AuditTrailsDocumentStageHeading", test);
		click3(displayedRecord_AssoDoc, "displayed record for associte document",
				"displayed record for associte document", "displayed record for associte document",
				" displayed record");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);

		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);

		verifyCaptionContains(documentChangeControlNumberAT, valChangeControlNumber, valChangeControlNumber);

//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("associateFormat"), testData.get("associateFormat")); // Format
																													// Hyper
																													// link
		scrollToViewElement(linkFormat);
		click3(linkFormat, "link format preview", "link format preview", "link format preview", "link format ");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Document previewclose button", "Document preview close button",
				"Document preview close button", "close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("pdf")) {
			System.out.println("PDF preview at main Doc Audit Trails");
			waitForElementVisibile(link_ExternalDocument);
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "hyperlink");
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.longwait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.mediumWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
					"Document preview close button", "Preview close button");
			driver.switchTo().frame(0);
		} else if (testData.get("fileTypeUpload") != null && testData.get("fileTypeUpload").equals("word")) {
			System.out.println("Word preview at main Doc Audit Trails");
			waitForElementVisibile(link_ExternalDocument);
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "hyperlink");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.shortWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.shortWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.mediumWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
					"Document preview close button", "Preview close button");
			driver.switchTo().frame(0);

		} else if (testData.get("wordFileEdition") != null
				&& testData.get("wordFileEdition").equals("editingWordFile")) {
			System.out.println("editing of Word preview at main Doc Audit Trails");
			waitForElementVisibile(link_ExternalDocument);
			click3(link_ExternalDocument, "Preview document button",
					"‘Preview’ of the document and display with changes made.",
					"‘Preview’ of the document and displayed with changes made.", "hyperlink");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.mediumWait();
			TimeUtil.shortWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Associate document preview",
					"Associate document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "document Preview should appeared",
					"Associate document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Associate Docuemnt preview");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			click3(hyperLinkAssociatePreviewApprovalAudit, "Associate document track changes preview",
					"Associate document track changes preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "document track changes Preview should appeared",
					"Associate document track changes preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "document track changes Preview is appeared",
					"Associate Docuemnt track changes preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
					"Document preview close button", "Preview close button");
			driver.switchTo().frame(0);

		}
		TimeUtil.shortWait();
		scrollToViewElement(val_documentWriter_Task_eSigned_ByAT);
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, initEsignUserName, initEsignUserName);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("DD-MMM-YYYY");// dd MMM yyyy
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
				val_Initiated_Remarks_1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		TimeUtil.shortWait();
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				"Close button");
		// ----------------------------------------------------------------------------

	}

	public void document_310PreparationRegistrationAuditTrails(HashMap<String, String> testData) throws Throwable {

		s = "";
		N = "-000";

		prop = ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

			s = TextUtils.randomvalue(3);

		}
		reffDocUniqueTitle = "QA-Reff-";
		setUniquecode(initUniquecode = reffDocUniqueTitle + s);

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();

//		DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle;
//		DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode;
//		DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode

		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText(), test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		// -------------------------------------------------
//		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title'Menu.", "'Doc. Title'Menus should be clicked.", "'Doc. Title'Menu",
				"Doc. Title");
		sendKeys(txtBoxDescription, "Enter with valid ‘Doc. Title'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				"Should be Enter with valid ‘Doc. Title'",
				"‘Doc. Title' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record", "Doc. Title");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		 ---Select By Dropdown advance search button Initiated_Between----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
				btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' Menu should be clicked.", "'Doc. Unique Code' Menu",
				"'Doc. Unique Code' Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Enter with valid ‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be enter with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
//		waitForElementVisibile(lblPageHeading);
//		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
//		waitForElementVisibile(lblPage_SubHeading);
//		verifyCaptionContains(lblPage_SubHeading, "Under Preparation Documents List", "Document Preparation");
		TimeUtil.shortWait();
		click3(selectDisplayedDocument, "'Main Docuemnt'for preparation initiation",
				"'Main Docuemnt'for preparation initiation should be clicked.</div>" + "</div>" + "<div><b>*</b> "
						+ "registration page Should display",
				"'Main Docuemnt'for preparation initiation.</div>" + "</div>" + "<div><b>*</b> "
						+ "Registration page displayed",
				"Main Document");
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, lblPage_SubHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, txtUniqueCode, txtUniqueCode.getText(), test); // highlight Unique Code

		highLightElement(driver, txtDocTitle, txtDocTitle.getText(), test); // highlight Doc Title
		// --------------------------------------------------------------------
		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
		valChangeControlNumber = ccnNumber.getAttribute("value").trim();
		System.out.println("valChangeControlNumber at Prepration-" + valChangeControlNumber);

//		sendKeys(txtRevisionChangeDetails, "enter revision change details in a textBox",
//				testData.get("revisionChangeDetails"), "Should be enter valid revision change details",
//				"Valid revision change details", "Revision remarks");
		TimeUtil.shortWait();
		click3(btnAddDistributionDepartments, "'Add item' Distribution departments",
				"'Add item' Distribution departments should be clicked and departments screen should display",
				"'Add item'Distribution departments and departments screen displayed", " Add Item");
		click3(btnGlobalSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		TimeUtil.shortWait();
		highLightElement(driver, btn_Close_Department_List, "btn_Close_Department_List", test);
		TimeUtil.shortWait();
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options is displayed",
				"Department");
		click3(dd_UniqueCode, "Unique Code option", "Unique Code option", "Unique Code option", "Unique Code");
		sendKeys(txtBoxDepartment, "Enter valid Deprtment Unique Code into textbox", testData.get("uniqueCode"),
				"should be Enter valid Deprtment Unique Code into textbox", "valid Deprtment Unique Code into textbox",
				"Unique Code");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
		waitForElementVisibile(btnDepartmentAddRow);
		highLightElement(driver, btnDepartmentAddRow, "btnDepartmentAddRow", test);
		// dd by Unique code------
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				"Department");
		click3(dd_DepartmentName, "'Department Name' option", "'Department Name' option",
				"drop down Department Name option", "Department Name");
		sendKeys(txtBoxDepartment, "Enter valid Department Name into textbox", testData.get("departmentName"),
				"should be Enter valid Department Name into textbox", "valid Department Name into textbox",
				"Department");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, lblDepartmentUniqueCode_SubHeading.getText(),
				test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, lblDepartment_DeptName_SubHeading.getText(), test);
		waitForElementVisibile(btnDepartmentAddRow);
		click3(btnDepartmentAddRow, "Department add button", "Department add button", "Department add button",
				"Add button");
		waitForElementVisibile(btnMainDepartmentAdd);
		click3(btnMainDepartmentAdd, "Department main Add button", "Department main Add button",
				"Department main Add button", "Department main Add button");
		TimeUtil.shortWait();
		// highlight for Department Table
		WebElement table = driver.findElement(By.xpath("//table[@id='RepoDomainTbl']"));

		List<WebElement> tableElements = table.findElements(By.xpath(".//*"));
		for (WebElement element : tableElements) {
			highLightElement(driver, element, element.getText(), test);

		}

		TimeUtil.shortWait();

		// Table Margins
		scrollToViewElement(lbl_HeadingMargins);
		highLightElement(driver, lbl_HeadingMargins, lbl_HeadingMargins.getText(), test);

		highLightElement(driver, marginTop, marginTop.getText(), test);
		highLightElement(driver, marginTop_Val, marginTop_Val.getText(), test);
		highLightElement(driver, marginBottom, marginBottom.getText(), test);
		highLightElement(driver, marginBottom_Val, marginBottom_Val.getText(), test);
		scrollToViewElement(margin_Left);
		highLightElement(driver, margin_Left, margin_Left.getText(), test);
		highLightElement(driver, marginLeft_Val, marginLeft_Val.getText(), test);
		highLightElement(driver, marginRight, marginRight.getText(), test);
		highLightElement(driver, marginRight_Val, marginRight_Val.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, margin_HeaderFromTop.getText(), test);
		highLightElement(driver, Margin_HeaderFromTop_Val, Margin_HeaderFromTop_Val.getText(), test);
		highLightElement(driver, Margin_FooterFromBottom, Margin_FooterFromBottom.getText(), test);
		highLightElement(driver, Margin_FooterFromBottom_Val, Margin_FooterFromBottom_Val.getText(), test);
		TimeUtil.shortWait();

		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
		waitForElementVisibile(format_Pagesize);
		scrollToViewElement(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(hyperLink_DocFormat);
		waitForElementVisibile(hyperLink_DocFormat);
		click3(hyperLink_DocFormat, "hyperLink Document Format", "hyperLink Document Format",
				"hyperLink Document Format", "hyperlink");
		TimeUtil.shortWait();
		click3(btn_FormatPreviewClose, "Format Preview Close Button", "Format Preview Close Button",
				"Format Preview Close Button", "Format Preview Close Button");
		// ====User workflow flow===================================
		TimeUtil.shortWait();
		click3(btn_AddItem_Preparation_Workflow, "Add Item Preparation Workflow button",
				"Add Item Preparation Workflow button", "Add Item Preparation Workflow button", "Add Item ");
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListMainHeading);
		highLightElement(driver, lblWorkflow_ListMainHeading, "lblWorkflow_ListMainHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, btn_AdvanceSearch_WorkFlowList, "btn_AdvanceSearch_WorkFlowList", test);
		// -User workflow Selection by Unique code
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' UserGroup title' menus should be display",
				"department dropdown menus and 'Unique Code' UserGroup title' menus displayed", "Dropdown menus");

		click3(dd_Unique_Code_WorkFlowList, "Unique Code menu", "Unique Code menu", "Unique Code menu",
				"Unique Code  menu");
		sendKeys(txtBox_WorkFlowList, "Enter valid Unique Code user group", testData.get("workFlowCode").trim(),
				"Should be Enter " + "</br>+" + "valid Unique Code user group", "valid Unique Code user group",
				"User Group");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, "lblWorkflow_ListUniqueCode_SubHeading", test);
		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, "lblWorkflow_ListTitle_SubHeading", test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, "selectDisplayedRecord_WorkFlowList", test);
		// -User workflow Selection by Title
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' User Group title' option should be display",
				"department dropdown menus and 'Unique Code' User Group title' menus displayed", "WorkFlow list");

		click3(dd_Title_WorkFlowList, " User group Title menu", "User group Title menu", "User group Title menu",
				"Dropdown Title");
		sendKeys(txtBox_WorkFlowList, "Enter valid workFlow Title user group", testData.get("workFlowTitle"),
				"Should be Enter valid workFlow Title User group", "valid workFlow Title User group", "Title");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, lblWorkflow_ListUniqueCode_SubHeading.getText(),
				test);
		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, lblWorkflow_ListTitle_SubHeading.getText(), test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, selectDisplayedRecord_WorkFlowList.getText(),
				test);
		waitForElementVisibile(rdo_Button_SelectUser_WorkFlow);
		click3(rdo_Button_SelectUser_WorkFlow, "Radio button selected User WorkFlow",
				"Radio button selected User WorkFlow", "Radio button selected User WorkFlow", "Radio button");
		waitForElementVisibile(btn_Add_UserWorkFlow);
		click3(btn_Add_UserWorkFlow, "Add button WorkFlow", "Add button WorkFlow", "Add button WorkFlow",
				"WorkFlow" + "</br>" + "Add button");
		// ======================================================
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1Assigned);
		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroup, "Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUser);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUser, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_User, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserList, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_list);
		highLightElement(driver, btn_Close_User_list, btn_Close_User_list.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		sendKeys(txtBox_UserList, "Enter valid Role", testData.get("role") + "%", "Should be Enter valid User Role",
				" valid User Role", "User Role");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserList, "Enter valid user", testData.get("users"), "Should be Enter valid user", "valid user",
				"User List");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSingle, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSingle, "btn_Main_AddSelected_UserSingle", test);
		TimeUtil.mediumWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
				"HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
		// ======================================================================
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblExternalDocument);
		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);

//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document ");

		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();
		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
//		switchToBodyFrame(driver);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		// document pdf---------------------------------------------------------

//----------------------------------------------------------------------------------------------------

		TimeUtil.mediumWait();
		// Flow For Associate Documents Preparation request-------------------------
		waitForClickability(select_Associate_Doc_Prep_Req);
		click3(select_Associate_Doc_Prep_Req, "select Associate Document for Preparation Request",
				"select Associate Document for Preparation Request and associate Document preparation request screen should display",
				"select Associate Document for Preparation Request and associate Document preparation request screen displayed",
				"Associate Selected document");
		TimeUtil.shortWait();

//		waitForElementVisibile(btnAddItemrepositoryOrSection);
//		click3(btnAddItemrepositoryOrSection, "Add Item repository section button",
//				"Add Item repository section button", "Add Item repository section button",
//				CommonStrings.Addbutton_Str.getValue());
//
//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Document_Repository_ID, "Repository ID", "Repository ID", "Repository ID", "Repository ID");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Id", testData.get("documentRepositoryID"),
//				"valid Repository Id should enter", "valid 'Repository Id'", "Repository ID");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		TimeUtil.shortWait();
//		// --- select Repo by Title--
//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Repository_Title, "Repository Title", "Repository Title", "Repository Title",
//				"Repository Title");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Title", testData.get("repositoryTitle"),
//				"valid Repository Title should enter", "valid 'Repository Title'", "Repository Title");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		highLightElement(driver, lbl_SectionList, "lbl_SectionList", test);
//		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionID));s
//		highLightElement(driver, lbl_SectionID, "lbl_SectionID", test);
//		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionTitle));
//		highLightElement(driver, lbl_SectionTitle, "lbl_SectionTitle", test);
//		TimeUtil.shortWait();
//		click3(rdoBtnRepo_Section_selection, "section selection radio button", "section selection radio button",
//				"section selection radio button", " radio button");
//		click3(btnAdd_Section_List, "Add section button", "Add section button", "Add section button",
//				" Add section radio button");
//		highLightElement(driver, lblCancelButton_Repository, "lblCancelButton_Repository", test);
		TimeUtil.shortWait();
		// --------------------------------------------------------------
//		highLightElement(driver, lblDeptName, "lblDeptName", test);
		highLightElement(driver, val_DeptName, "val_DeptName", test);

//		highLightElement(driver, lblDepartmentType, "lblDepartmentType", test);
		highLightElement(driver, val_DepartmentType, "val_DepartmentType", test);
		// ----------------------------------------------------------------------------
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentCorrection, "lblRdoBtndocumentCorrection", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentTitle));
//		highLightElement(driver, lblDocumentTitle, "lblDocumentTitle", test);
		click(txtBoxDocumentTitle, "txtBoxDocumentTitle");
		sendKeys(txtBoxDocumentTitle, "Enter valid document title", initUniquecode,
				"Valid document  title should be  entered", "Enter valid document title", "documenttitle");
		click3(linkExisting_Document_Title, "hyperlink existing document title ",
				"hyperlink existing  document title and  existing document screen should display",
				"hyperlink existing document title and  existing document screen display", "existing Document link");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		waitForClickability(closeBtnDocumentTitleList);
		click3(closeBtnDocumentTitleList, "Document title close button", "Document title close button",
				"Document title close button", "close button");
		TimeUtil.shortWait();
		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentUniqueCode));
		sendKeys(txtBoxDocumentUniqueCode, "Enter valid document UniqueCode", initUniquecode,
				"Valid document  UniqueCode should be  entered", "Enter valid document Unique Code",
				"document Unique Code");
		highLightElement(driver, lbldocVersionNum, "lbldocVersionNum", test);
		highLightElement(driver, valVersionNumber, "valVersionNumber", test);
		TimeUtil.shortWait();
		scrollToViewElement(valReffDocChnageControlNumber);
		TimeUtil.shortWait();
		sendKeys(valReffDocChnageControlNumber, "Enter valid Change Control Number ", valChangeControlNumber.trim(),
				"Should Enter valid Change Control Number ", "Enter valid Change Control Number",
				"Change Control Number");

//		// ----------------------------------------------------------------------
//		// Search Product with unique code
//		TimeUtil.shortWait();
//		scrollToViewElement(btnAddProduct);
//		TimeUtil.shortWait();
////		highLightElement(driver, lblProductCaption, "highLightElement", test);
//		click3(btnAddProduct, "Add product button",
//				"add product button.</div>" + "</div>" + "<div><b>*</b> product screen should display ",
//				"add product button.</div>" + "</div>" + "<div><b>*</b>product screen displayed ",
//				"Add product button");
//		// global search area
//		click3(btnProductSearchFilterIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search Icon");
////		highLightElement(driver, lblProductListInFrame, "lblProductListInFrame", test);
//		sendKeys(globalSearch_Area, "Enter valid product code ", testData.get("findProductNameGlobalSearch"),
//				"Should Enter valid product code ", "Enter valid product code ", "product code");
//		// label caption highlight product list
//		highLightElement(driver, select_product_1, "select_product_1", test);
//		TimeUtil.shortWait();
//		click3(displayRecordproduct, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		click3(btnAddProductWnidow, "Product add button", "Product add button", "Product add button",
//				"Product add button");
//		click3(btnClose_Added_Product, "close button for added product ", "close button for added product ",
//				"close button for added product ", "close button");
//		TimeUtil.shortWait();
//		click3(btnAddProduct, "Add product button", "add product button and product screen should display ",
//				"add product button and product screen displayed ", "Add Product");
//		// next time add product
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options should display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options is displayed",
//				"Drop down  Searchbox");
//		click3(searchBox, "text Box ", "text Box ", "text Box ", "text Box");
//		click3(ddProduchUniqueCodeSelect, "Product Unique code option", "Product Unique code option",
//				"Product Unique code option", "Unique code");
//		sendKeys(ddProduchtextBox, "Enter valid Product unique code", testData.get("findProductNameVal").trim(),
//				"should be Enter valid Product unique code", "valid Product unique code", " unique code");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(select_product_1));
//		highLightElement(driver, select_product_1, "select_product_1", test);
//		wait.until(ExpectedConditions.elementToBeClickable(displayRecordproduct1));
//		click3(displayRecordproduct1, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		TimeUtil.shortWait();
//		// Search Product with generic name
//		TimeUtil.shortWait();
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options should display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options is displayed",
//				"Drop down  Searchbox");
//		click3(ddProduchGenericNameSelect, "Product Generic Name option", "Product Generic Name option",
//				"Product Generic Name option", "Product Generic Name");
//		sendKeys(ddProduchtextBox, "Enter valid Product Generic Name", testData.get("findProductGenericName").trim(),
//				"should be Enter valid Product Generic Name", "valid Product Generic Name", "Generic Name");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(displayRecordproduct));
//		click3(displayRecordproduct, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		wait.until(ExpectedConditions.elementToBeClickable(btnAddProductWnidow));
//		click3(btnAddProductWnidow, "Add product button", "Add product button", "Add product button",
//				"Add product button");
//		scrollToViewElement(lblRemarks_Reason);
//		highLightElement(driver, lblRemarks_Reason, "lblRemarks_Reason", test);
//		highLightElement(driver, txtAreaRemarks, "txtAreaRemarks associate doc", test);
//		sendKeys(txtAreaRemarks, "Enter valid remaks", testData.get("revisionChangeDetails"),
//				"Should be enter Enter valid remaks", "valid remaks", "valid remaks");
		TimeUtil.mediumWait();
		scrollToViewElement(btnSubmitEsign);
		wait.until(ExpectedConditions.elementToBeClickable(btnSubmitEsign));
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();

//-----------------------------------------------------------------------------------------------------------		
		/*
		 * Associate Document Preparation Under Preparation Documents List(after
		 * Associate document Preparation request submit is there)
		 */

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForClickability(selectDisplay_Asso_DocUnderPreparation);
		click3(selectDisplay_Asso_DocUnderPreparation, "Associte document under preparation",
				"Associte document under preparation", "Associte document under preparation", "Associte document");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);

		TimeUtil.shortWait();

		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode reff document unique code", test);
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
		highLightElement(driver, lbl_txtDocTitle, "lbl_txtDocTitle reff document", test);
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, prepChangeControlNumber, prepChangeControlNumber.getText(), test);

//		sendKeys(txtRevisionChangeDetails, "Enter valid remaks", testData.get("revisionChangeDetails"),
//				"Should be enter Enter valid remaks", "valid remaks", "Revision change details");
		highLightElement(driver, lblDistributionDept, "Distribution Department", test);
		highLightElement(driver, val_DistributionDept, "val_DistributionDept", test);
		// highlight for Department Table
		scrollToViewElement(lblDepartment);
		highLightElement(driver, lblDepartment, "lblDepartment", test);
		highLightElement(driver, valDepartment, "valDepartment", test);
		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);
		highLightElement(driver, lbl_hyperLink_DocFormat, "label hyperLink_DocFormat", test);
		TimeUtil.shortWait();
//		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
//		waitForElementVisibile(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		click3(hyperLink_DocFormat, "Click on hyperlink format", "Click on hyperlink format",
				"Click on hyperlink format", "hyperlink");
		TimeUtil.mediumWait();
		click3(btn_FormatPreviewClose, "close button for Link format", "close button for Link format",
				"close button for Link format", "close button");
		waitForElementVisibile(lbl_WorkFlow);
		highLightElement(driver, lbl_WorkFlow, "label WorkFlow", test);
		waitForElementVisibile(val_WorkFlow);
		highLightElement(driver, val_WorkFlow, "value WorkFlow", test);
		TimeUtil.shortWait();

		WebElement app_1AssignedTo = driver.findElement(By.xpath(
				"//div[@id='Preparation_ToUserToGroup_0CodeDiv']/following-sibling::input[@id='Preparation_ToUserToGroup_0Code']"));
		ValApprover_1_AssignedTo = app_1AssignedTo.getAttribute("value");
		highLightElement(driver, app_1AssignedTo, "app_1AssignedTo", test);
		System.out.println("ValApprover_1_AssignedTo at reff Prepration-" + ValApprover_1_AssignedTo);

		TimeUtil.mediumWait();
		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();

//		scrollToViewElement(selectExternalDocumentfile);
//		TimeUtil.shortWait();
//
//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload10Pages"));
//
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		scrollToViewElement(lblSourceDocument);
////		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
//		TimeUtil.shortWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));

		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		/*
		 * complete Audit trails for main and Associate document Elements for hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
		waitForClickability(hyperLink_viewMainPrepration_Doc);
		click3(hyperLink_viewMainPrepration_Doc, "Complete audit trails for main document",
				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
				"‘Complete Audit Trails-Audit Trails’ screen displayed", " Associate document hyperlink");

		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);
		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);
		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);
		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);
		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
		scrollToViewElement(val_DocumentVersionType);
		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);
		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);
		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
		scrollToViewElement(val_UniqueCodeDefinition);
		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);
		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		if (lblInitiated_1.isDisplayed()) {
			highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
			highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
			highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
			highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
			highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
		}

		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);
		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);
		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);
		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);
//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		TimeUtil.shortWait();
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(lbl_PageSize);
		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
		highLightElement(driver, val_PageSize, "val_PageSize", test);
		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);
		scrollToViewElement(lbl_Format);
		highLightElement(driver, lbl_Format, "lbl_Format", test);
		// -Highlight
		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", "close button");
		TimeUtil.shortWait();

		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();

		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
		TimeUtil.shortWait();
		// Event section at preparation registration
		scrollToViewElement(lbl_FinalStatus_2);
		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_2, "label Events", test);

		scrollToViewElement(lblInitiated_2);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);

		TimeUtil.mediumWait();
		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "Back Button", test);
		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		/*
		 * Elements for hyperlink complete Audit Trails-- view For Reference doc
		 */
		TimeUtil.mediumWait();
		click3(hyperLink_view_ReffPrepration_Doc, "Complete audit trails forassociate document",
				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
				"‘Complete Audit Trails-Audit Trails’ screen displayed", "hyperlink");
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);

		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);

		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);

		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);

//		scrollToViewElement(lbl_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		scrollToViewElement(lbl_Remark_sReason_s);
//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

//		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
//		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
//		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
//		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
//		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);

		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);

		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);

		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);

		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", " close button");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		scrollUpPage(driver);
		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
		TimeUtil.shortWait();
//		waitForElementVisibile(backButton);
//		highLightElement(driver, backButton, "backButton", test);
		doubleClick(driver, backButton, "backButton");
//--------------------------------------------------------------------------------------------------------

		click3(btnPreview_Document, "Preview document button", "‘Preview’ of the document display with changes made.",
				"‘Preview’ of the document displayed with changes made.", "Documnet preview");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.mediumWait();
		click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
				"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		TimeUtil.shortWait(); // document view audit
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
//-------------------------------------------------------------------------------------------
	}

	// Document preparation Registration positive flow------
	public void document310PreparationRegistration(HashMap<String, String> testData) throws Throwable {

		s = "";
		N = "-000";

		prop = ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

			s = TextUtils.randomvalue(3);

		}
		reffDocUniqueTitle = "QA-Reff-";
		setUniquecode(initUniquecode = reffDocUniqueTitle + s);

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();

		// -------------------------------------------------
//		TimeUtil.shortWait();
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
//				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		// ---Select By Dropdown advance search button Document Title----------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Doc_Title, "'Doc. Title'Menu.", "'Doc. Title'Menus should be clicked.", "'Doc. Title'Menu",
//				"Doc. Title");
//		sendKeys(txtBoxDescription, "Enter with valid ‘Doc. Title'",
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
//				"Should be Enter with valid ‘Doc. Title'",
//				"‘Doc. Title' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record", "Doc. Title");
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
////		 ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' Menu should be clicked.", "'Doc. Unique Code' Menu",
				"'Doc. Unique Code' Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Enter with valid ‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be enter with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		click3(selectDisplayedDocument, "'Main Docuemnt'for preparation initiation",
				"'Main Docuemnt'for preparation initiation should be clicked.</div>" + "</div>" + "<div><b>*</b> "
						+ "registration page Should display",
				"'Main Docuemnt'for preparation initiation.</div>" + "</div>" + "<div><b>*</b> "
						+ "Registration page displayed",
				"Main Document");
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, lblPage_SubHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, txtUniqueCode, txtUniqueCode.getText(), test); // highlight Unique Code

		highLightElement(driver, txtDocTitle, txtDocTitle.getText(), test); // highlight Doc Title
		// --------------------------------------------------------------------
		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
		valChangeControlNumber = ccnNumber.getAttribute("value").trim();
		System.out.println("valChangeControlNumber at Prepration-" + valChangeControlNumber);

		TimeUtil.shortWait();
		click3(btnAddDistributionDepartments, "'Add item' Distribution departments",
				"'Add item' Distribution departments should be clicked and departments screen should display",
				"'Add item'Distribution departments and departments screen displayed", " Add Item");
		click3(btnGlobalSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		TimeUtil.shortWait();
		highLightElement(driver, btn_Close_Department_List, "btn_Close_Department_List", test);
		TimeUtil.shortWait();
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options is displayed",
				"Department");
		click3(dd_UniqueCode, "Unique Code option", "Unique Code option", "Unique Code option", "Unique Code");
		sendKeys(txtBoxDepartment, "Enter valid Deprtment Unique Code into textbox", testData.get("uniqueCode"),
				"should be Enter valid Deprtment Unique Code into textbox", "valid Deprtment Unique Code into textbox",
				"Unique Code");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
		waitForElementVisibile(btnDepartmentAddRow);
		highLightElement(driver, btnDepartmentAddRow, "btnDepartmentAddRow", test);
		// dd by Unique code------
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				"Department");
		click3(dd_DepartmentName, "'Department Name' option", "'Department Name' option",
				"drop down Department Name option", "Department Name");
		sendKeys(txtBoxDepartment, "Enter valid Department Name into textbox", testData.get("departmentName"),
				"should be Enter valid Department Name into textbox", "valid Department Name into textbox",
				"Department");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, lblDepartmentUniqueCode_SubHeading.getText(),
				test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, lblDepartment_DeptName_SubHeading.getText(), test);
		waitForElementVisibile(btnDepartmentAddRow);
		click3(btnDepartmentAddRow, "Department add button", "Department add button", "Department add button",
				"Add button");
		waitForElementVisibile(btnMainDepartmentAdd);
		click3(btnMainDepartmentAdd, "Department main Add button", "Department main Add button",
				"Department main Add button", "Department main Add button");
		TimeUtil.shortWait();
		// highlight for Department Table
//		WebElement table = driver.findElement(By.xpath("//table[@id='RepoDomainTbl']"));
//
//		List<WebElement> tableElements = table.findElements(By.xpath(".//*"));
//		for (WebElement element : tableElements) {
//			highLightElement(driver, element, element.getText(), test);
//
//		}

		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);

		TimeUtil.shortWait();

		scrollToViewElement(hyperLink_DocFormat);
		// ====User workflow flow===================================
		TimeUtil.shortWait();
		click3(btn_AddItem_Preparation_Workflow, "Add Item Preparation Workflow button",
				"Add Item Preparation Workflow button", "Add Item Preparation Workflow button", "Add Item ");
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListMainHeading);
		highLightElement(driver, lblWorkflow_ListMainHeading, "lblWorkflow_ListMainHeading", test);
//		TimeUtil.shortWait();
		// -User workflow Selection by Title
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' User Group title' option should be display",
				"department dropdown menus and 'Unique Code' User Group title' menus displayed", "WorkFlow list");

		click3(dd_Title_WorkFlowList, " User group Title menu", "User group Title menu", "User group Title menu",
				"Dropdown Title");
		sendKeys(txtBox_WorkFlowList, "Enter valid workFlow Title user group", testData.get("workFlowTitle"),
				"Should be Enter valid workFlow Title User group", "valid workFlow Title User group", "Title");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, selectDisplayedRecord_WorkFlowList.getText(),
				test);
		waitForElementVisibile(rdo_Button_SelectUser_WorkFlow);
		click3(rdo_Button_SelectUser_WorkFlow, "Radio button selected User WorkFlow",
				"Radio button selected User WorkFlow", "Radio button selected User WorkFlow", "Radio button");
		waitForElementVisibile(btn_Add_UserWorkFlow);
		click3(btn_Add_UserWorkFlow, "Add button WorkFlow", "Add button WorkFlow", "Add button WorkFlow",
				"WorkFlow" + "</br>" + "Add button");
		// ======================================================
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1Assigned);
		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		TimeUtil.shortWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
				"HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
		// ======================================================================
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblExternalDocument);
		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);
		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);

		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		// document pdf-----------------------------------------------------

		TimeUtil.mediumWait();
		// Flow For Associate Documents Preparation request-------------------------
		waitForClickability(select_Associate_Doc_Prep_Req);
		click3(select_Associate_Doc_Prep_Req, "select Associate Document for Preparation Request",
				"select Associate Document for Preparation Request and associate Document preparation request screen should display",
				"select Associate Document for Preparation Request and associate Document preparation request screen displayed",
				"Associate Selected document");
		TimeUtil.shortWait();

		scrollToViewElement(btnAddItemrepositoryOrSection);
		click3(btnAddItemrepositoryOrSection, "Add Item repository section button",
				"Add Item repository section button", "Add Item repository section button",
				CommonStrings.Addbutton_Str.getValue());

//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Document_Repository_ID, "Repository ID", "Repository ID", "Repository ID", "Repository ID");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Id", testData.get("documentRepositoryID"),
//				"valid Repository Id should enter", "valid 'Repository Id'", "Repository ID");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		TimeUtil.shortWait();
		// --- select Repo by Title--
		click3(ddRepositoryListSearchBox, "dropdown repository options",
				"dropdown repository menus and Repository ID, Title should appear",
				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
		click3(ddSelect_Repository_Title, "Repository Title", "Repository Title", "Repository Title",
				"Repository Title");
		sendKeys(DDRepositoryTextBox, "Enter valid Repository Title", testData.get("repositoryTitle"),
				"valid Repository Title should enter", "valid 'Repository Title'", "Repository Title");
		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		click3(rdoBtnRepo_Section_selection, "section selection radio button", "section selection radio button",
				"section selection radio button", " radio button");
		click3(btnAdd_Section_List, "Add section button", "Add section button", "Add section button",
				" Add section radio button");
//		highLightElement(driver, lblCancelButton_Repository, "lblCancelButton_Repository", test);
		TimeUtil.shortWait();
		// --------------------------------------------------------------
//		highLightElement(driver, lblDeptName, "lblDeptName", test);
		highLightElement(driver, val_DeptName, "val_DeptName", test);

//		highLightElement(driver, lblDepartmentType, "lblDepartmentType", test);
		highLightElement(driver, val_DepartmentType, "val_DepartmentType", test);
		// ----------------------------------------------------------------------------
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentCorrection, "lblRdoBtndocumentCorrection", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentTitle));
//		highLightElement(driver, lblDocumentTitle, "lblDocumentTitle", test);
		click(txtBoxDocumentTitle, "txtBoxDocumentTitle");
		sendKeys(txtBoxDocumentTitle, "Enter valid document title", initUniquecode,
				"Valid document  title should be  entered", "Enter valid document title", "documenttitle");
		TimeUtil.shortWait();
		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentUniqueCode));
		sendKeys(txtBoxDocumentUniqueCode, "Enter valid document UniqueCode", initUniquecode,
				"Valid document  UniqueCode should be  entered", "Enter valid document Unique Code",
				"document Unique Code");
		highLightElement(driver, lbldocVersionNum, "lbldocVersionNum", test);
		highLightElement(driver, valVersionNumber, "valVersionNumber", test);
		TimeUtil.shortWait();
		scrollToViewElement(valReffDocChnageControlNumber);
		TimeUtil.shortWait();
		sendKeys(valReffDocChnageControlNumber, "Enter valid Change Control Number ", valChangeControlNumber.trim(),
				"Should Enter valid Change Control Number ", "Enter valid Change Control Number",
				"Change Control Number");
		TimeUtil.shortWait();
		scrollToViewElement(btnSubmitEsign);
		wait.until(ExpectedConditions.elementToBeClickable(btnSubmitEsign));
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();

//-----------------------------------------------------------------------------------------------------------		
		/*
		 * Associate Document Preparation Under Preparation Documents List(after
		 * Associate document Preparation request submit is there)
		 */

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForClickability(selectDisplay_Asso_DocUnderPreparation);
		click3(selectDisplay_Asso_DocUnderPreparation, "Associte document under preparation",
				"Associte document under preparation", "Associte document under preparation", "Associte document");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);

		TimeUtil.shortWait();

		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode reff document unique code", test);
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
		highLightElement(driver, lbl_txtDocTitle, "lbl_txtDocTitle reff document", test);
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, prepChangeControlNumber, prepChangeControlNumber.getText(), test);

		TimeUtil.shortWait();
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
//		waitForElementVisibile(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		highLightElement(driver, hyperLink_DocFormat, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		waitForElementVisibile(lbl_WorkFlow);
		highLightElement(driver, lbl_WorkFlow, "label WorkFlow", test);
		waitForElementVisibile(val_WorkFlow);
		highLightElement(driver, val_WorkFlow, "value WorkFlow", test);
		TimeUtil.shortWait();

		WebElement app_1AssignedTo = driver.findElement(By.xpath(
				"//div[@id='Preparation_ToUserToGroup_0CodeDiv']/following-sibling::input[@id='Preparation_ToUserToGroup_0Code']"));
		ValApprover_1_AssignedTo = app_1AssignedTo.getAttribute("value");
		highLightElement(driver, app_1AssignedTo, "app_1AssignedTo", test);
		System.out.println("ValApprover_1_AssignedTo at reff Prepration-" + ValApprover_1_AssignedTo);

		TimeUtil.mediumWait();
		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();

//		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		runTimePreviewScrollUpAndDown();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();

		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		/*
		 * complete Audit trails for main and Associate document Elements for hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
//		highLightElement(driver, hyperLink_viewMainPrepration_Doc, "hyperLink view Main Prepration Doc", test);
//		highLightElement(driver, hyperLink_view_ReffPrepration_Doc, "hyperLink view Main Prepration Doc", test);

//		waitForClickability(hyperLink_viewMainPrepration_Doc);
//		click3(hyperLink_viewMainPrepration_Doc, "Complete audit trails for main document",
//				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
//				"‘Complete Audit Trails-Audit Trails’ screen displayed", " Associate document hyperlink");
//
//		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);
//		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
//		highLightElement(driver, val_DocumentType, "val_DocumentType", test);
//		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
//		highLightElement(driver, valDepartmentType, "valDepartmentType", test);
//		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
//		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);
//		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
//		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
//		scrollToViewElement(val_DocumentVersionType);
//		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
//		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);
//		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
//		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);
//		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
//		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
//		scrollToViewElement(val_UniqueCodeDefinition);
//		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
//		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
//		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
//		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);
//		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
//		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//
//		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
//		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
//		scrollToViewElement(lbl_FinalStatus_1);
//		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
//		highLightElement(driver, lbl_Events_1, "label Events", test);
//
//		scrollToViewElement(lblInitiated_1);
//		if (lblInitiated_1.isDisplayed()) {
//			highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
//			highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
//			highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
//			highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
//			highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
//		}
//
//		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
//		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
//		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
//		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
//		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);
//
//		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
//		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);
//		scrollToViewElement(lbl_CompleteATSubHeading_2);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);
//		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
//		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);
//		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
//		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);
////		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
////		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
//		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
//		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
//		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
//		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
//		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
//		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
//		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
//		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);
//
//		TimeUtil.shortWait();
//		// Table Margins
//		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
//		highLightElement(driver, marginTop, "marginTop", test);
//		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
//		highLightElement(driver, marginBottom, "marginBottom", test);
//		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
//		highLightElement(driver, margin_Left, "margin_Left", test);
//		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
//		highLightElement(driver, marginRight, "marginRight", test);
//		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
//		TimeUtil.shortWait();
//		scrollToViewElement(margin_HeaderFromTop);
//		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
//		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
//		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
//		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
//		TimeUtil.shortWait();
//		scrollToViewElement(lbl_PageSize);
//		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
//		highLightElement(driver, val_PageSize, "val_PageSize", test);
//		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
//		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);
//		scrollToViewElement(lbl_Format);
//		highLightElement(driver, lbl_Format, "lbl_Format", test);
//		// -Highlight
//		scrollToViewElement(linkFormat);
//		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
//		TimeUtil.shortWait();
//		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
//				"Format preview close button", "close button");
//		TimeUtil.shortWait();
//
//		click3(link_ExternalDocument, "Preview document button",
//				"‘Preview’ of the document and display with changes made.",
//				"‘Preview’ of the document and displayed with changes made.", "Preview document");
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor100MB();
//		scrollUpMethodUsingFor100MB();
//		driver.switchTo().parentFrame();
//		TimeUtil.shortWait();
//		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
//				"Close External Document", "Close button");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.mediumWait();
//
//		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);
//
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
//		TimeUtil.shortWait();
//		// Event section at preparation registration
//		scrollToViewElement(lbl_FinalStatus_2);
//		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
//		highLightElement(driver, lbl_Events_2, "label Events", test);
//
//		scrollToViewElement(lblInitiated_2);
//		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
//		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
//		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
//		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
//		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);
//
//		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
//		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
//
//		TimeUtil.mediumWait();
//		waitForElementVisibile(backButton);
//		highLightElement(driver, backButton, "Back Button", test);
//		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
//		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");
		/*
		 * Elements for hyperlink complete Audit Trails-- view For Reference doc
		 */
//		TimeUtil.mediumWait();
//		click3(hyperLink_view_ReffPrepration_Doc, "Complete audit trails forassociate document",
//				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
//				"‘Complete Audit Trails-Audit Trails’ screen displayed", "hyperlink");
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);
//
//		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
//		highLightElement(driver, val_DocumentType, "val_DocumentType", test);
//
//		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
//		highLightElement(driver, valDepartmentType, "valDepartmentType", test);
//
//		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
//		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);
//
//		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
//		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
//
//		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
//		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);
//
//		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
//		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);
//
//		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
//		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
//
//		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
//		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
//
//		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
//		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);
//
//		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
//		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//
//
//		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
//		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
//
//
//
//		scrollToViewElement(lbl_FinalStatus_1);
//		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
//		highLightElement(driver, lbl_Events_1, "label Events", test);
//
//		scrollToViewElement(lblInitiated_1);
//		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
//		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
//		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
//		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
//		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
//
//		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
//		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);
//
//		scrollToViewElement(lbl_CompleteATSubHeading_2);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);
//
//		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
//		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);
//
//		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
//		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);
//
//		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
//		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
//
//		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
//		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
//
//		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
//		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
//
//		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
//		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);
//
//		scrollToViewElement(linkFormat);
//		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
//		TimeUtil.shortWait();
//		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
//				"Format preview close button", " close button");
//		TimeUtil.shortWait();
//		click3(link_ExternalDocument, "Preview document button",
//				"‘Preview’ of the document and display with changes made.",
//				"‘Preview’ of the document and displayed with changes made.", "Preview document");
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor100MB();
//		scrollUpMethodUsingFor100MB();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		driver.switchTo().parentFrame();
//		TimeUtil.mediumWait();
//		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
//				"Close External Document", "Close button");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.mediumWait();
//		scrollUpPage(driver);
//		scrollToViewElement(lblInitiated_1);
//		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
//		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
//		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
//		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
//		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);
//
//		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
//		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
//		waitForElementVisibile(backButton);
//		highLightElement(driver, backButton, "backButton", test);
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
//		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");
//--------------------------------------------------------------------------------------------------------

//		click3(btnPreview_Document, "Preview document button", "‘Preview’ of the document display with changes made.",
//				"‘Preview’ of the document displayed with changes made.", "Documnet preview");
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.mediumWait();
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.mediumWait();
//		click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
//				"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		driver.switchTo().parentFrame();
//		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
//		TimeUtil.shortWait(); // document view audit
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
//		scrollToViewElement(btnSubmitEsignDown);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
//-------------------------------------------------------------------------------------------
	}

	public void DocumentPrepRegistrationApproval(HashMap<String, String> testData) throws Throwable {

		TimeUtil.mediumWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();
		TimeUtil.shortWait();

//		if (globalSearch_Area.isDisplayed()) {
//			waitForElementVisibile(globalSearch_Area);
//			// New Flow
//			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Revision Flow
//			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Correction Flow
//			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				TimeUtil.shortWait();
//			}
//			// =============================================
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText(), test);
//
//		} else {
//			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//					"Client Search Icon");
//
//			TimeUtil.shortWait();
//			waitForElementVisibile(globalSearch_Area);
//			// New Flow
//			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Revision Flow
//			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Correction Flow
//			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				TimeUtil.shortWait();
//			}
//			TimeUtil.shortWait();
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);
//
//		}

		// -------------------------------------------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
//				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Doc_Title, "'Doc. Title'Menu", "'Doc. Title'Menu", "'Doc. Title'Menu", "Doc. Title");
//		// New Flow
//		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//			sendKeys(txtBoxDescription, "Search with valid‘Doc. Title'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
//					"Should be search with valid ‘Doc. Title'", "‘Doc. Title' and getting required record",
//					"Doc. Title");
//			// Revision Flow
//		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//			sendKeys(txtBoxDescription, "Search with valid‘Doc. Title'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//					"Should be search with valid ‘Doc. Title'", "‘Doc. Title' and getting required record",
//					"Doc. Title");
//			// Correction Flow
//		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//			sendKeys(txtBoxDescription, "Search with valid‘Doc. Title'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//					"Should be search with valid ‘Doc. Title'", "‘Doc. Title' and getting required record",
//					"Doc. Title");
//			;
//			TimeUtil.shortWait();
//		}
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			TimeUtil.shortWait();
		}
		TimeUtil.shortWait();
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());

		// Return Page element
//		waitForElementVisibile(lblApprovalPageHeading);
		highLightElement(driver, lblApprovalPageHeading, "lblApprovalPageHeading", test);
		waitForElementVisibile(lblApprovalPage_SubHeading);
		highLightElement(driver, lblApprovalPage_SubHeading, "lblApprovalPage_SubHeading", test);

		// Next Page
		highLightElement(driver, rowDocumentPreparation2, "rowDocumentPreparation2", test);
		highLightElement(driver, rowDocumentPreparation, "rowDocumentPreparation", test);

		/*
		 * complete Audit trails for main and Associate document Elements with hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
//		TimeUtil.mediumWait();
//		waitForElementVisibile(hyperLink_Approval_CompleteAT_MainDoc);
//		click3(hyperLink_Approval_CompleteAT_MainDoc,
//				"Click ‘View’ hyperlink under‘Complete Audit Trails’ column of ‘Main Document’.",
//				"'Audit Trails’and screen should be displayed.<div><b>*</b> the ‘No. of Approvals Required’ should be read as ‘1’ and ‘No. of Approvals Completed’ should be read as ‘0’.",
//				" Audit Trails’and screen is displayed.<div><b>*</b>, the ‘No. of Approvals Required’ is read as ‘1’ and ‘No. of Approvals Completed’ is read as ‘0’.",
//				"View hyperlink");
//		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);
//
//		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
//		highLightElement(driver, val_DocumentType, "val_DocumentType", test);
//
//		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
//		highLightElement(driver, valDepartmentType, "valDepartmentType", test);
//
//		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
//		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);
//
//		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
//		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
//		scrollToViewElement(val_DocumentVersionType);
//		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
//		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);
//
//		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
//		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);
//
//		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
//		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
//
//		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
//		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
//		scrollToViewElement(lbl_DocumentBaseCode);
//		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
//		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);
//
//		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
//		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
////		scrollToViewElement(val_Product);
////		highLightElement(driver, lbl_Product, "lbl_Product", test);
////		highLightElement(driver, val_Product, "val_Product", test);
//
//		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
//		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
//
////		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
////		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);
//
//		scrollToViewElement(lbl_FinalStatus_1);
//		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
//		highLightElement(driver, lbl_Events_1, "label Events", test);
//
//		scrollToViewElement(lblInitiated_1);
//		if (lblInitiated_1.isDisplayed()) {
//			highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
//			highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
//			highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
//			highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
//			highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
//		}
////		if (lblReturned_1.isDisplayed()) {
////			highLightElement(driver, lblReturned_1, "lblInitiated_1", test);
////			highLightElement(driver, val_Returned_User_1, "val_Returned_User_1 skumar4", test);
////			highLightElement(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
////			highLightElement(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
////			highLightElement(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);
////
////		}
////		if (lblRe_Initiation_1.isDisplayed()) {
////			highLightElement(driver, lblRe_Initiation_1, "lblRe_Initiation_1", test);
////			highLightElement(driver, val_Re_Initiation_User_1, "val_Re_Initiation_User_1", test);
////			highLightElement(driver, val_Re_Initiation_Date_1, "val_Re_Initiation_Date_1", test);
////			highLightElement(driver, lblRemarks_Re_Initiation_1, "lblRemarks_Re_Initiation_1", test);
////			highLightElement(driver, val_Re_Initiation_Remarks_1, "val_Re_Initiation_Remarks_1", test);
////		}
//		if (lblApproved_1.isDisplayed()) {
//			highLightElement(driver, lblApproved_1, "lblApproved_1", test);
//			highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
//			highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
//			highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
//			highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);
//		}
//
//		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
//		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);
//
//		scrollToViewElement(lbl_CompleteATSubHeading_2);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);
//
//		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
//		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);
//
//		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
//		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);
//
////		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
////		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
//
//		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
//		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
//		scrollToViewElement(lbl_Department_InAT_Table);
//		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
//		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
//		scrollToViewElement(val_NoOfCopies_InAT_Table);
//		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
//		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
//
//		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
//		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);
//
//		TimeUtil.shortWait();
//		// Table Margins
//		scrollToViewElement(marginTop);
//		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
//		highLightElement(driver, marginTop, "marginTop", test);
//		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
//		highLightElement(driver, marginBottom, "marginBottom", test);
//		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
//		highLightElement(driver, margin_Left, "margin_Left", test);
//		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
//		highLightElement(driver, marginRight, "marginRight", test);
//		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
//		TimeUtil.shortWait();
//		scrollToViewElement(margin_HeaderFromTop);
//		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
//		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
//		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
//		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
//		TimeUtil.shortWait();
//
//		scrollToViewElement(lbl_PageSize);
//		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
//		highLightElement(driver, val_PageSize, "val_PageSize", test);
//
//		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
//		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);
//
////		scrollToViewElement(lbl_Format);
////		highLightElement(driver, lbl_Format, "lbl_Format", test);
//		// -Highlight
//		scrollToViewElement(linkFormat);
//		click3(linkFormat, "Link Format", "Link Format should be clicked", "Link Format", "Link Format");
//		TimeUtil.shortWait();
//		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked",
//				"Format preview close button", "close button");
//		TimeUtil.mediumWait();
//		scrollToViewElement(link_ExternalDocument);
//		click3(link_ExternalDocument, "Preview document button",
//				"‘Preview’ of the document should be clicked and display with changes made.",
//				"‘Preview’ of the document and displayed with changes made.", "Preview document");
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
//						+ "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		driver.switchTo().parentFrame();
//		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document should be clicked",
//				"Close External Document", "Close button");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.mediumWait();
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);
//
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
//		TimeUtil.shortWait();
//		// Event section at preparation registration
//
//		scrollToViewElement(lbl_FinalStatus_2);
//		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
//		highLightElement(driver, lbl_Events_2, "label Events", test);
//
//		scrollToViewElement(lblInitiated_1);
//		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
//		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
//		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
//		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
//		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
//
//		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
//		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
//
//		waitForElementVisibile(backButton);
//		highLightElement(driver, backButton, "backButton", test);
//		TimeUtil.mediumWait();
//		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
//		TimeUtil.shortWait();
//		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
//		TimeUtil.shortWait();
////		doubleClick(driver, backButton, "backButton");
//
//		/*
//		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
//		 */
//		TimeUtil.mediumWait();
////		waitForElementVisibile(hyperLink_Approval_CompleteAT_ReffDoc);
//		click3(hyperLink_Approval_CompleteAT_ReffDoc,
//				"Click ‘View’ hyperlink under‘Complete Audit Trails’ column of ‘Associate Document’.",
//				"'Audit Trails’ should be clicked and screen should be displayed.<div><b>*</b> the ‘No. of Approvals Required’ should be read as ‘1’ and ‘No. of Approvals Completed’ should be read as ‘0’.",
//				" Audit Trails’and screen is displayed.<div><b>*</b>, the ‘No. of Approvals Required’ is read as ‘1’ and ‘No. of Approvals Completed’ is read as ‘0’.",
//				"View hyperlink");
////		TimeUtil.shortWait();
////		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);
//
//		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
//		highLightElement(driver, val_DocumentType, "val_DocumentType", test);
//
//		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
//		highLightElement(driver, valDepartmentType, "valDepartmentType", test);
//
//		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
//		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);
//
//		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
//		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
//
//		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
//		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);
//
//		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
//		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);
//
//		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
//		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
//		scrollToViewElement(lbl_UniqueCodeDefinition);
//		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
//		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
//
//		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
//		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);
//
//		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
//		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
////		scrollToViewElement(lbl_Product);
////		highLightElement(driver, lbl_Product, "lbl_Product", test);
////		highLightElement(driver, val_Product, "val_Product", test);
//
//		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
//		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
//
////		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
////		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);
//
//		scrollToViewElement(lbl_FinalStatus_1);
//		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
//		highLightElement(driver, lbl_Events_1, "label Events", test);
//
////		scrollToViewElement(lblInitiated_1);
////		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
////		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
////		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
////		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
////		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
//
//		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
//		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);
//
//		scrollToViewElement(lbl_CompleteATSubHeading_2);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);
//
//		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
//		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);
//
//		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
//		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);
//
////		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
////		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
//		scrollToViewElement(val_DistributionDepartments);
//		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
//		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
//
//		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
//		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
//		scrollToViewElement(lbl_NoOfCopies_InAT_Table);
//		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
//		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
//		scrollToViewElement(lbl_AllowToView_InAT_Table);
//		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
//		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);
//
//		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
//		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);
//
//		scrollToViewElement(linkFormat);
//		click3(linkFormat, "Link Format", "Link Format should be clicked.", "Link Format", "Link Format");
//		TimeUtil.shortWait();
//		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked.",
//				"Format preview close button", "close button");
//		TimeUtil.shortWait();
//		click3(link_ExternalDocument, "Preview document button",
//				"‘Preview’ of the document should be clicked. and display with changes made.",
//				"‘Preview’ of the document and displayed with changes made.", "Preview document");
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
//						+ "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		driver.switchTo().parentFrame();
//		click3(btnPreview_CloseExternalDocument, "Close External Document",
//				"Close External Document should be clicked.", "Close External Document", "Close button");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		scrollUpPage(driver);
//		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);
//
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
//
//		scrollToViewElement(lblInitiated_2);
//		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
//		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
//		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
//		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
//		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);
//
//		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
//		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
//		scrollToViewElement(backButton);
//		highLightElement(driver, backButton, "backButton", test);
//		TimeUtil.shortWait();
//		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
//		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");
//------------------------------------------------------------------------------------------------------------------------
//------------------------------------------------------------------------------------------------------------
//		TimeUtil.mediumWait();
//		click3(link_MainDocViewReviewComment_td7, "click ‘View/Comment’ hyperlink under ‘Review Comments’ column.",
//				"‘Preview’ window of the uploaded ‘Main and Associated Documents’ should be displayed with its ‘Change History’ documents.",
//				"‘Preview’ window of the uploaded ‘Main and Associated Documents’ is displayed with its ‘Change History’ documents.",
//				"review/comment link");
//		TimeUtil.longwait();
//		driver.switchTo().frame(0);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b> "
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		click(hyperLinkAssociatePreviewApprovalAuditAssociate, "Associate document preview hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
//				"Associate document change history preview hyperlink");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		driver.switchTo().parentFrame();
//		TimeUtil.shortWait();
//		click3(btn_Close_ReviewComments_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);

		// --------------------------------------------------------------------------------------------------------------
		// Highlighted element in review/comment pop-up
//		TimeUtil.mediumWait();
//		waitForElementVisibile(linkReviewComment_S);
//		TimeUtil.shortWait();
//		click3(linkReviewComment_S, "‘View Review Comment(s)’ hyperlink.",
//				"‘Review Comments TrackSheet’ should be clicked and screen should be opened.</div><div><b>*</b> Drop down should be available to select the respected cycles with ‘Cycle No:(All Cycles, Cycle 0, …)’ as heading.<div><b>*</b>‘Export To Excel’ option should be available to export the comments",
//				"‘Review Comments TrackSheet’and screen is opened.", "Review/Comments hyperlink");
//		driver.switchTo().frame(1);
//		highLightElement(driver, heading_ReviewComment_TrackSheet, "heading_ReviewComment_TrackSheet", test);
//		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number should be clicked.",
//				"drop down Cycle Number", "Cycle Number");
//		click3(ddAllCycles, "drop down option 'all cycles'", "drop down option 'all cycles' should be clicked.",
//				"drop down option 'all cycles'", "All cycles");
//		TimeUtil.shortWait();
//		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number should be clicked.",
//				"drop down Cycle Number", "Cycle Number");
//		click3(ddCycle0, "drop down option 'zero cycle'", "drop down option 'zero cycle' should be clicked.",
//				"drop down option 'zero cycle'", "zero cycle");
//		TimeUtil.shortWait();
//		highLightElement(driver, lblMainDocTitle, "lblMainDocTitle", test);
//		highLightElement(driver, lblDocument_UniqueCode, "lblDocument_UniqueCode", test);
//		highLightElement(driver, valDocument_UniqueCode, "valDocument_UniqueCode", test);
//		highLightElement(driver, lblDocument_Title, "lblDocument_Title", test);
//		highLightElement(driver, valDocument_Title, "valDocument_Title", test);
//		highLightElement(driver, lblassociateDocument, "lblassociateDocument", test);
//		highLightElement(driver, lblDocument_UniqueCode_Associate, "lblDocument_UniqueCode_Associate", test);
//		highLightElement(driver, valDocument_UniqueCode_Associate, "valDocument_UniqueCode_Associate", test);
//		highLightElement(driver, lblDocument_Title_Associate, "lblDocument_Title_Associate", test);
//		highLightElement(driver, valDocument_Title_Associate, "valDocument_Title_Associate", test);
//		TimeUtil.shortWait();
//		scrollToViewElement(btnExportToExcel);
//		highLightElement(driver, btnExportToExcel, "btnExportToExcel", test);
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btn_CloseViewReviewComment, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		scrollToViewElement(labelbtnReturn);
		highLightElement(driver, labelbtnReturn, "labelbtnReturn", test);
		click3(rdobtnReturn, CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonReturn_Str.getValue(), CommonStrings.RadioButtonReturn_Str.getValue());
		highLightElement(driver, labelbtnApprove, "labelbtnApprove", test);
		click3(rdobtnApprove, CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonApproval_Str.getValue(), CommonStrings.RadioButtonApproval_Str.getValue());
		highLightElement(driver, labelRemarks_Reason, "labelRemarks_Reason", test);
		sendKeys(txtAreaRemarks, "enter remarks for Approval stage", testData.get("remarks"),
				"should be enter remarks for Approval stage", "enter remarks for Approval stage", "remarks");
//		TimeUtil.shortWait();
//		click3(linkRemarksAdd_Standard_Reasons, "add hyperlink for standard remarks/reasons",
//				"add hyperlink for standard remarks/reasons should be clicked.",
//				"add hyperlink for standard remarks/reasons", "add hyperlink");
//		waitForElementVisibile(lblRemarks_ReasonHeading);
//		highLightElement(driver, lblRemarks_ReasonHeading, "lblRemarks_ReasonHeading in standard remarks", test);
//		click3(button_StandardReason_SearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				CommonStrings.ClientSearchIcon_DSC.getValue());
//		sendKeys(InputField_StandardReason, "Enter valid standard remarks/reasons", "Approved",
//				"Should be Enter valid standard remarks/reasons", "Should be Enter valid standard remarks/reasons",
//				"input field remarks reasons");
//		TimeUtil.shortWait();
////		waitForElementVisibile(lblRemarks_Reason_SubHeading);
////		highLightElement(driver, lblRemarks_Reason_SubHeading, "lblRemarks_Reason_SubHeading in standard remarks",
////				test);
//		TimeUtil.shortWait();
//		click3(radioButton_Approved_Reason, "radio button 'Approved' option",
//				"radio button 'Approved' option should be clicked.", "radio button 'Approved' option",
//				"approved button");
//		click3(buttonAdd_Approved_Reason, CommonStrings.Addbutton_Str.getValue(),
//				CommonStrings.Addbutton_Str.getValue(), CommonStrings.Addbutton_Str.getValue(),
//				CommonStrings.Addbutton_Str.getValue());
		TimeUtil.shortWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));// epiqpwd
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

//		// ====================================================================
//		// -Approval page Audit Trails with Main and Associate document
//		switchToDefaultContent(driver);
//		TimeUtil.mediumWait();
//		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
//				CommonStrings.DocsIqIcon_AR.getValue(), CommonStrings.DocsIqIcon_DSC.getValue());
//		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
//				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
//				"Document managerMenu");
//		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
//				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
//				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
//				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
//		click3(auditTrailsDocPreparation, CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue(),
//				CommonStrings.AuditTrailsDocumentPrepration_AC.getValue(),
//				CommonStrings.AuditTrailsDocumentPrepration_AR.getValue(),
//				CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue());
//		switchToBodyFrame(driver);
//		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
//		TimeUtil.shortWait();
////		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
////				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
////				btnAdvanceSearch);
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu should be clicked.",
//				"'Doc. Unique Code'Menu", "‘Doc. Unique Code'");
//		// New Flow
//		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
//					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
//			// Revision Flow
//		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
//					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
//			// Correction Flow
//		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
//					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
//			TimeUtil.shortWait();
//		}
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		TimeUtil.shortWait();
//		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
//				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
//				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
//		// Change to ChildFrame.
//		// ----------------------------------------------------------
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.mediumWait();
////		waitForElementVisibile(headingDocument_PreparationAuditTrails);
//		highLightElement(driver, headingDocument_PreparationAuditTrails,
//				" Main Heading Audit trails Document_Preparation", test);
//		TimeUtil.shortWait();
//		// New Flow
//		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//			highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
//			verifyExactCaption(val_Unique_CodeAT,
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
//					"uniqueCodeValue");
//
//			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//			verifyExactCaption(val_Document_TitleAT,
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode, "docTitle");
//			// Revision Flow
//		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//			verifyExactCaption(val_Unique_CodeAT,
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode, "uniqueCodeValue");
//
//			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//			verifyExactCaption(val_Document_TitleAT,
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//					"docTitle");
//			// Correction Flow
//		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//			verifyExactCaption(val_Unique_CodeAT,
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode, "uniqueCodeValue");
//
//			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//			verifyExactCaption(val_Document_TitleAT,
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//					"docTitle");
//			TimeUtil.shortWait();
//		}
//		highLightElement(driver, lbl_ChangeControlNumber, "lbl_ChangeControlNumber", test);
//		verifyExactCaption(val_ChangeControlNumber, valChangeControlNumber, valChangeControlNumber);
//
////		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
////		verifyExactCaption(val_Unique_CodeAT,
////				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode.trim() + N, "uniqueCodeValue");
////
////		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
////		verifyExactCaption(val_Document_TitleAT,
////				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode, "docTitle");
//
////		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
////		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
////				testData.get("revisionChangeDetails"));
//
//		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
//		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
//				testData.get("distributionDepartment"));
//
//		scrollToViewElement(departmentTableVal1);
//		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
//		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
//		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
//		// Table Margins
//		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
//		highLightElement(driver, marginTop, "marginTop", test);
//		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
//		highLightElement(driver, marginBottom, "marginBottom", test);
//		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
//		scrollToViewElement(margin_Left);
//		highLightElement(driver, margin_Left, "margin_Left", test);
//		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
//		highLightElement(driver, marginRight, "marginRight", test);
//		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
//		TimeUtil.shortWait();
//		scrollToViewElement(margin_HeaderFromTop);
//		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
//		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
//		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
//		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
//		scrollToViewElement(val_PageSizeAT);
//		highLightElement(driver, lbl_PageSizeAT, "lbl_PageSizeAT", test);
//		verifyExactCaption(val_PageSizeAT, testData.get("sizeOfPage"), testData.get("sizeOfPage"));// Page Size
//
//		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
//		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow
//
//		highLightElement(driver, lbl_Approver_1AssignedTo, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(Val_Approver_1AssignedTo, ValApprover_1_AssignedTo, valChangeControlNumber);
//
//		scrollToViewElement(lbl_formatAT);
//		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
//		verifyExactCaption(hyperlink_formatAT, testData.get("format"), testData.get("format")); // Format Hyper link
//		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
//		TimeUtil.shortWait();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
//				"Format preview close button", "close button");
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
//		waitForElementVisibile(link_ExternalDocument);
//		click(link_ExternalDocument, "link_ExternalDocument");
//
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
//				"Document preview close button", "Preview close button");
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
//		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, Constants.DOCUMENT_WRITER_TASKeSIGNED_BY,
//				Constants.DOCUMENT_WRITER_TASKeSIGNED_BY);// user name
//		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
////		Currentdate = getCurrentDate("MM/DD/YYYY");
//		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
//		TimeUtil.shortWait();
//		// -----------------------------------------------------------------
//		// driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);
//
////		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
////				val_Initiated_Remarks_1);
//
//		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
//				val_Approved_Remarks_1);
//
//		TimeUtil.shortWait();
//		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
//				Constants.NoOF_APPROVALS_REQUIREDAS1);
//		TimeUtil.shortWait();
//		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
//				Constants.NoOF_APPROVALS_COMPLETEDAS1);
//		scrollToViewElement(btnClose_AuditTrails);
//		highlightElement(driver, btnClose_AuditTrails);
//		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
//				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
//				CommonStrings.AuditTrailsCloseButtonString.getValue());
//		// Audit Trails for Associate Doc ------------------------------
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		click3(displayedRecord_AssoDoc, "displayed record for associte document",
//				"displayed record for associte document", "displayed record for associte document",
//				" displayed record");
//		// validation elements
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, headingDocument_PreparationAuditTrails,
//				" Main Heading Audit trails Document_Preparation", test);
//		// New Flow
//		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//			highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
//			verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);// associate doc unique code
//
//			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//			verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);// associate doc title
//			// Revision Flow
//		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//			verifyExactCaption(val_Unique_CodeAT,
//					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffUniqueCode.trim(),
//					"uniqueCodeValue");
//
//			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//			verifyExactCaption(val_Document_TitleAT,
//					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
//					"docTitle");
//			// Correction Flow
//		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//			verifyExactCaption(val_Unique_CodeAT,
//					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffUniqueCode.trim(),
//					"uniqueCodeValue");
//
//			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//			verifyExactCaption(val_Document_TitleAT,
//					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
//					"docTitle");
//			TimeUtil.shortWait();
//		}
//
////		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
////		verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);// associate doc unique code
////
////		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
////		verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);// associate doc title
//
//		highLightElement(driver, lbl_ChangeControlNumber, "lbl_ChangeControlNumber", test);
//		verifyExactCaption(val_ChangeControlNumber, valChangeControlNumber, valChangeControlNumber);
//
//		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
//		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
//				testData.get("distributionDepartment"));
//
//		scrollToViewElement(departmentTableVal1);
//		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
//		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
//		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
//
//		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
//		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow
//
//		highLightElement(driver, lbl_Approver_1AssignedTo, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(Val_Approver_1AssignedTo, ValApprover_1_AssignedTo, valChangeControlNumber);
//
//		scrollToViewElement(lbl_formatAT);
//		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
//		verifyExactCaption(hyperlink_formatAT, testData.get("associateFormat"), testData.get("associateFormat")); // Format
//																													// Hyper
//																													// link
//
//		click3(linkFormat, "link format preview", "link format preview", "link format preview", "Link Format");
//		TimeUtil.shortWait();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		click3(btnFormatPreviewClose, "Document preview close button", "Document preview close button",
//				"Document preview close button", "Preview close button");
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
//		click3(link_ExternalDocument, "Preview document button",
//				"‘Preview’ of the document and display with changes made.",
//				"‘Preview’ of the document and displayed with changes made.", "hyperlink");
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
////		TimeUtil.shortWait();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
//				"Document preview close button", "Preview close button");
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
//		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, Constants.DOCUMENT_WRITER_TASKeSIGNED_BY,
//				Constants.DOCUMENT_WRITER_TASKeSIGNED_BY);// user name
//		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
////		Currentdate = getCurrentDate("MM/DD/YYYY");
//		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
//		TimeUtil.shortWait();
//		// -----------------------------------------------------------------
//		// driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);
//
////		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
////				val_Initiated_Remarks_1);
//
//		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
//				val_Approved_Remarks_1);
//
//		TimeUtil.shortWait();
//		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
//				Constants.NoOF_APPROVALS_REQUIREDAS1);
//		TimeUtil.shortWait();
//		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
//				Constants.NoOF_APPROVALS_COMPLETEDAS1);
//		TimeUtil.shortWait();
//		scrollToViewElement(btnClose_AuditTrails);
//		highlightElement(driver, btnClose_AuditTrails);
//		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
//				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
//				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// ---------------------------------------------------------------------

	}

	/*
	 * document Revision preparation Registration initiation with Associate
	 * document.
	 */

	public static String correction_RevisionReffUniqueCode = "";
	public static String correction_RevisionReffDocTitle = "";
	public static String correction_RevisionPublishApprovalReffCode = "";

	public void revisionOfdocument_310PreparationRegistrationAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		s = "";
		N = "-000";

		prop = ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomvalue(3);

		}
		reffDocUniqueTitle = "QA-Reff-";
		setUniquecode(initUniquecode = reffDocUniqueTitle + s);

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();

//		DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle;
//		DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode;
//		DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode

		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					testData.get("revisionFlowUniqueCodeValue")
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode,
					CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText(), test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					testData.get("revisionFlowUniqueCodeValue")
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode,
					CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		// -------------------------------------------------
//		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title'Menu.", "'Doc. Title'Menus should be clicked.", "'Doc. Title'Menu",
				"Doc. Title");
		sendKeys(txtBoxDescription, "Enter with valid ‘Doc. Title'",
//				testData.get("revisionFlowUniqueCodeValue")
				DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
				"Should be Enter with valid ‘Doc. Title'",
				"‘Doc. Title' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record", "Doc. Title");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		 ---Select By Dropdown advance search button Initiated_Between----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
				btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' Menu should be clicked.", "'Doc. Unique Code' Menu",
				"'Doc. Unique Code' Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Enter with valid ‘Doc. Unique Code'",
//				testData.get("revisionFlowUniqueCodeValue")
				DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
				"Should be enter with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, lblPage_SubHeading.getText(), test);

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(selectDisplayedDocument, "'Main Docuemnt'for preparation initiation",
				"'Main Docuemnt'for preparation initiation should be clicked.</div>" + "</div>" + "<div><b>*</b> "
						+ "registration page Should display",
				"'Main Docuemnt'for preparation initiation.</div>" + "</div>" + "<div><b>*</b> "
						+ "Registration page displayed",
				"Main Document");
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, lblPage_SubHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, txtUniqueCode, txtUniqueCode.getText(), test); // highlight Unique Code

		highLightElement(driver, txtDocTitle, txtDocTitle.getText(), test); // highlight Doc Title
		// --------------------------------------------------------------------
		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
		valChangeControlNumber = ccnNumber.getAttribute("value").trim();
		System.out.println("valChangeControlNumber at Prepration-" + valChangeControlNumber);
		TimeUtil.shortWait();
		// add Department==================================
		click3(btnAddDistributionDepartments, "'Add item' Distribution departments",
				"'Add item' Distribution departments should be clicked and departments screen should display",
				"'Add item'Distribution departments and departments screen displayed", " Add Item");
		click3(btnGlobalSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		TimeUtil.shortWait();
		highLightElement(driver, btn_Close_Department_List, "btn_Close_Department_List", test);
		TimeUtil.shortWait();
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options is displayed",
				"Department");
		click3(dd_UniqueCode, "Unique Code option", "Unique Code option", "Unique Code option", "Unique Code");
		sendKeys(txtBoxDepartment, "Enter valid Deprtment Unique Code into textbox", testData.get("uniqueCode"),
				"should be Enter valid Deprtment Unique Code into textbox", "valid Deprtment Unique Code into textbox",
				"Unique Code");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
		waitForElementVisibile(btnDepartmentAddRow);
		highLightElement(driver, btnDepartmentAddRow, "btnDepartmentAddRow", test);
		// dd by Unique code------
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				"Department");
		click3(dd_DepartmentName, "'Department Name' option", "'Department Name' option",
				"drop down Department Name option", "Department Name");
		sendKeys(txtBoxDepartment, "Enter valid Department Name into textbox", testData.get("departmentName"),
				"should be Enter valid Department Name into textbox", "valid Department Name into textbox",
				"Department");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, lblDepartmentUniqueCode_SubHeading.getText(),
				test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, lblDepartment_DeptName_SubHeading.getText(), test);
		waitForElementVisibile(btnDepartmentAddRow);
		click3(btnDepartmentAddRow, "Department add button", "Department add button", "Department add button",
				"Add button");
		waitForElementVisibile(btnMainDepartmentAdd);
		click3(btnMainDepartmentAdd, "Department main Add button", "Department main Add button",
				"Department main Add button", "Department main Add button");
		TimeUtil.shortWait();
		// highlight for Department Table
		WebElement table = driver.findElement(By.xpath("//table[@id='RepoDomainTbl']"));

		List<WebElement> tableElements = table.findElements(By.xpath(".//*"));
		for (WebElement element : tableElements) {
			highLightElement(driver, element, element.getText(), test);

		}

		TimeUtil.shortWait();

		// Table Margins
		scrollToViewElement(lbl_HeadingMargins);
		highLightElement(driver, lbl_HeadingMargins, lbl_HeadingMargins.getText(), test);

		highLightElement(driver, marginTop, marginTop.getText(), test);
		highLightElement(driver, marginTop_Val, marginTop_Val.getText(), test);
		highLightElement(driver, marginBottom, marginBottom.getText(), test);
		highLightElement(driver, marginBottom_Val, marginBottom_Val.getText(), test);
		scrollToViewElement(margin_Left);
		highLightElement(driver, margin_Left, margin_Left.getText(), test);
		highLightElement(driver, marginLeft_Val, marginLeft_Val.getText(), test);
		highLightElement(driver, marginRight, marginRight.getText(), test);
		highLightElement(driver, marginRight_Val, marginRight_Val.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, margin_HeaderFromTop.getText(), test);
		highLightElement(driver, Margin_HeaderFromTop_Val, Margin_HeaderFromTop_Val.getText(), test);
		highLightElement(driver, Margin_FooterFromBottom, Margin_FooterFromBottom.getText(), test);
		highLightElement(driver, Margin_FooterFromBottom_Val, Margin_FooterFromBottom_Val.getText(), test);
		TimeUtil.shortWait();

		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
		waitForElementVisibile(format_Pagesize);
		scrollToViewElement(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(hyperLink_DocFormat);
		waitForElementVisibile(hyperLink_DocFormat);
		click3(hyperLink_DocFormat, "hyperLink Document Format", "hyperLink Document Format",
				"hyperLink Document Format", "hyperlink");
		TimeUtil.shortWait();
		click3(btn_FormatPreviewClose, "Format Preview Close Button", "Format Preview Close Button",
				"Format Preview Close Button", "Format Preview Close Button");
		// ==User workflow Selection=============================
		TimeUtil.shortWait();
		click3(btn_AddItem_Preparation_Workflow, "Add Item Preparation Workflow button",
				"Add Item Preparation Workflow button", "Add Item Preparation Workflow button", "Add Item ");
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListMainHeading);
		highLightElement(driver, lblWorkflow_ListMainHeading, "lblWorkflow_ListMainHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, btn_AdvanceSearch_WorkFlowList, "btn_AdvanceSearch_WorkFlowList", test);
		// -User workflow Selection by Unique code
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' UserGroup title' menus should be display",
				"department dropdown menus and 'Unique Code' UserGroup title' menus displayed", "Dropdown menus");

		click3(dd_Unique_Code_WorkFlowList, "Unique Code menu", "Unique Code menu", "Unique Code menu",
				"Unique Code  menu");
		sendKeys(txtBox_WorkFlowList, "Enter valid Unique Code user group", testData.get("workFlowCode").trim(),
				"Should be Enter " + "</br>+" + "valid Unique Code user group", "valid Unique Code user group",
				"User Group");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, "lblWorkflow_ListUniqueCode_SubHeading", test);
		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, "lblWorkflow_ListTitle_SubHeading", test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, "selectDisplayedRecord_WorkFlowList", test);
		// -User workflow Selection by Title
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' User Group title' option should be display",
				"department dropdown menus and 'Unique Code' User Group title' menus displayed", "WorkFlow list");

		click3(dd_Title_WorkFlowList, " User group Title menu", "User group Title menu", "User group Title menu",
				"Dropdown Title");
		sendKeys(txtBox_WorkFlowList, "Enter valid workFlow Title user group", testData.get("workFlowTitle"),
				"Should be Enter valid workFlow Title User group", "valid workFlow Title User group", "Title");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, lblWorkflow_ListUniqueCode_SubHeading.getText(),
				test);
		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, lblWorkflow_ListTitle_SubHeading.getText(), test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, selectDisplayedRecord_WorkFlowList.getText(),
				test);
		waitForElementVisibile(rdo_Button_SelectUser_WorkFlow);
		click3(rdo_Button_SelectUser_WorkFlow, "Radio button selected User WorkFlow",
				"Radio button selected User WorkFlow", "Radio button selected User WorkFlow", "Radio button");
		waitForElementVisibile(btn_Add_UserWorkFlow);
		click3(btn_Add_UserWorkFlow, "Add button WorkFlow", "Add button WorkFlow", "Add button WorkFlow",
				"WorkFlow" + "</br>" + "Add button");
		// =========== Approver-1 assigned to flow======================
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1Assigned);
		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroup, "Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUser);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUser, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_User, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserList, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_list);
		highLightElement(driver, btn_Close_User_list, btn_Close_User_list.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		sendKeys(txtBox_UserList, "Enter valid Role", testData.get("role") + "%", "Should be Enter valid User Role",
				" valid User Role", "User Role");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserList, "Enter valid user", testData.get("users"), "Should be Enter valid user", "valid user",
				"User List");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSingle, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSingle, "btn_Main_AddSelected_UserSingle", test);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// Assign to user group---------------------------------------------------
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
				"HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		highLightEle(driver, labelPreviousVersionDocument, "Previous Version Document Label", test);
		TimeUtil.shortWait();
		click2(viewHyperLinkPreviousVersionDoc, "Click on View hyperlink.",
				"<div><b>*</b> View hyperlink should be clicked."
						+ "<div><b>*</b> Document preview should be displayed.",
				"View hyperlink." + "<div><b>*</b> Document preview is displayed.", "View hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper Link MainDocument Preview Approval Audit",
				test);
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
//		TimeUtil.shortWait();
//		// scroll();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
//				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
//				"Main document change history hyperlink."
//						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
//				"Main document change history hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click4(buttonClosePreviousDocPreview, "<div><b>*</b> Document preview should be closed.",
				"<div><b>*</b> Document preview is closed.", "Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightEle(driver, labelChangeUploadedExternalDocument, "Change Upload External Document", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_Yes, "Yes Radio button", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_No, "No Radio button", test);
		TimeUtil.shortWait();
		click4(radioButtonChangeUploadedExternalDocumentAs_Yes,
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"Yes radio button of Change Upload External Document");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblExternalDocument);
		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);

		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();

//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload10Pages"));
//
//		TimeUtil.mediumWait();
//		scrollToViewElement(lblSourceDocument);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
		scrollToViewElement(Btn_Preview);
		TimeUtil.shortWait();
		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
//		switchToBodyFrame(driver);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		// document pdf---------------------------------------------------------

//----------------------------------------------------------------------------------------------------

		TimeUtil.mediumWait();
		// Flow For Associate Documents Preparation request for revision of document==
		waitForClickability(select_Associate_Doc_Prep_ReqForRevisionDcoument);
		click3(select_Associate_Doc_Prep_ReqForRevisionDcoument, "select Associate Document for Preparation Request",
				"select Associate Document for Preparation Request and associate Document preparation request screen should display",
				"select Associate Document for Preparation Request and associate Document preparation request screen displayed",
				"Associate Selected document");
		TimeUtil.shortWait();

//		waitForElementVisibile(btnAddItemrepositoryOrSection);
//		click3(btnAddItemrepositoryOrSection, "Add Item repository section button",
//				"Add Item repository section button", "Add Item repository section button",
//				CommonStrings.Addbutton_Str.getValue());
//
//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Document_Repository_ID, "Repository ID", "Repository ID", "Repository ID", "Repository ID");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Id", testData.get("documentRepositoryID"),
//				"valid Repository Id should enter", "valid 'Repository Id'", "Repository ID");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		TimeUtil.shortWait();
//		// --- select Repo by Title--
//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Repository_Title, "Repository Title", "Repository Title", "Repository Title",
//				"Repository Title");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Title", testData.get("repositoryTitle"),
//				"valid Repository Title should enter", "valid 'Repository Title'", "Repository Title");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		highLightElement(driver, lbl_SectionList, "lbl_SectionList", test);
//		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionID));s
//		highLightElement(driver, lbl_SectionID, "lbl_SectionID", test);
//		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionTitle));
//		highLightElement(driver, lbl_SectionTitle, "lbl_SectionTitle", test);
//		TimeUtil.shortWait();
//		click3(rdoBtnRepo_Section_selection, "section selection radio button", "section selection radio button",
//				"section selection radio button", " radio button");
//		click3(btnAdd_Section_List, "Add section button", "Add section button", "Add section button",
//				" Add section radio button");
//		highLightElement(driver, lblCancelButton_Repository, "lblCancelButton_Repository", test);
		TimeUtil.shortWait();
		// --------------------------------------------------------------
//		highLightElement(driver, lblDeptName, "lblDeptName", test);
		highLightElement(driver, val_DeptName, "val_DeptName", test);

//		highLightElement(driver, lblDepartmentType, "lblDepartmentType", test);
		highLightElement(driver, val_DepartmentType, "val_DepartmentType", test);
		// ----------------------------------------------------------------------------
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentCorrection, "lblRdoBtndocumentCorrection", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentTitle));
		highLightElement(driver, txtBoxDocumentTitle, "txtBoxDocumentTitle", test);

//		click(txtBoxDocumentTitle, "txtBoxDocumentTitle");
//		sendKeys(txtBoxDocumentTitle, "Enter valid document title", initUniquecode,
//				"Valid document  title should be  entered", "Enter valid document title", "documenttitle");
		click3(linkExisting_Document_Title, "hyperlink existing document title ",
				"hyperlink existing  document title and  existing document screen should display",
				"hyperlink existing document title and  existing document screen display", "existing Document link");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(closeBtnDocumentTitleList, "Document title close button", "Document title close button",
				"Document title close button", "close button");
		TimeUtil.mediumWait();
//		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentUniqueCode));
		highLightElement(driver, txtBoxDocumentUniqueCode, "txtBoxDocumentUniqueCode", test);
//		sendKeys(txtBoxDocumentUniqueCode, "Enter valid document UniqueCode", initUniquecode,
//				"Valid document  UniqueCode should be  entered", "Enter valid document Unique Code",
//				"document Unique Code");
		highLightElement(driver, lbldocVersionNum, "lbldocVersionNum", test);
		highLightElement(driver, valVersionNumber, "valVersionNumber", test);

		TimeUtil.shortWait();
		scrollToViewElement(valReffDocChnageControlNumber);
		TimeUtil.shortWait();
		sendKeys(valReffDocChnageControlNumber, "Enter valid Change Control Number ", valChangeControlNumber.trim(),
				"Should Enter valid Change Control Number ", "Enter valid Change Control Number",
				"Change Control Number");

		// ----------------------------------------------------------------------
//		// Search Product with unique code
//		click3(btnClose_Added_Product, "close button for added product ", "close button for added product ",
//				"close button for added product ", "close button");
//		TimeUtil.shortWait();
//		scrollToViewElement(btnAddProduct);
//		TimeUtil.shortWait();
//		highLightElement(driver, lblProductCaption, "highLightElement", test);
//		click3(btnAddProduct, "Add product button",
//				"add product button.</div>" + "</div>" + "<div><b>*</b> product screen should display ",
//				"add product button.</div>" + "</div>" + "<div><b>*</b>product screen displayed ",
//				"Add product button");
//		// global search area
//		click3(btnProductSearchFilterIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search Icon");
////		highLightElement(driver, lblProductListInFrame, "lblProductListInFrame", test);
//		sendKeys(globalSearch_Area, "Enter valid product code ", testData.get("findProductNameGlobalSearch"),
//				"Should Enter valid product code ", "Enter valid product code ", "product code");
//		// label caption highlight product list
//		highLightElement(driver, select_product_1, "select_product_1", test);
//		TimeUtil.shortWait();
//		click3(displayRecordproduct, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		click3(btnAddProductWnidow, "Product add button", "Product add button", "Product add button",
//				"Product add button");
//		click3(btnClose_Added_Product, "close button for added product ", "close button for added product ",
//				"close button for added product ", "close button");
//		TimeUtil.shortWait();
//		click3(btnAddProduct, "Add product button", "add product button and product screen should display ",
//				"add product button and product screen displayed ", "Add Product");
//		// next time add product
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options should display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options is displayed",
//				"Drop down  Searchbox");
//		click3(searchBox, "text Box ", "text Box ", "text Box ", "text Box");
//		click3(ddProduchUniqueCodeSelect, "Product Unique code option", "Product Unique code option",
//				"Product Unique code option", "Unique code");
//		sendKeys(ddProduchtextBox, "Enter valid Product unique code", testData.get("findProductNameVal").trim(),
//				"should be Enter valid Product unique code", "valid Product unique code", " unique code");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(select_product_1));
//		highLightElement(driver, select_product_1, "select_product_1", test);
//		wait.until(ExpectedConditions.elementToBeClickable(displayRecordproduct1));
//		click3(displayRecordproduct1, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		TimeUtil.shortWait();
//		// Search Product with generic name
//		TimeUtil.shortWait();
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options should display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options is displayed",
//				"Drop down  Searchbox");
//		click3(ddProduchGenericNameSelect, "Product Generic Name option", "Product Generic Name option",
//				"Product Generic Name option", "Product Generic Name");
//		sendKeys(ddProduchtextBox, "Enter valid Product Generic Name", testData.get("findProductGenericName").trim(),
//				"should be Enter valid Product Generic Name", "valid Product Generic Name", "Generic Name");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(displayRecordproduct));
//		click3(displayRecordproduct, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		wait.until(ExpectedConditions.elementToBeClickable(btnAddProductWnidow));
//		click3(btnAddProductWnidow, "Add product button", "Add product button", "Add product button",
//				"Add product button");
//		scrollToViewElement(lblRemarks_Reason);
//		highLightElement(driver, lblRemarks_Reason, "lblRemarks_Reason", test);
//		highLightElement(driver, txtAreaRemarks, "txtAreaRemarks associate doc", test);
//		sendKeys(txtAreaRemarks, "Enter valid remaks", testData.get("revisionChangeDetails"),
//				"Should be enter Enter valid remaks", "valid remaks", "valid remaks");
		TimeUtil.mediumWait();
		scrollToViewElement(btnSubmitEsign);
		wait.until(ExpectedConditions.elementToBeClickable(btnSubmitEsign));
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();

//-----------------------------------------------------------------------------------------------------------		
		/*
		 * Associate Document Preparation Under Preparation Documents List(after
		 * Associate document Preparation request submit is there)
		 */

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForClickability(selectDisplay_Asso_DocUnderPreparation);
		click3(selectDisplay_Asso_DocUnderPreparation, "Associte document under preparation",
				"Associte document under preparation", "Associte document under preparation", "Associte document");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);

		TimeUtil.shortWait();

		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode reff document unique code", test);
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
		highLightElement(driver, lbl_txtDocTitle, "lbl_txtDocTitle reff document", test);
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, prepChangeControlNumber, prepChangeControlNumber.getText(), test);
		highLightElement(driver, lblDistributionDept, "Distribution Department", test);
		highLightElement(driver, val_DistributionDept, "val_DistributionDept", test);
		// highlight for Department Table
		scrollToViewElement(lblDepartment);
		highLightElement(driver, lblDepartment, "lblDepartment", test);
		highLightElement(driver, valDepartment, "valDepartment", test);
		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);
		highLightElement(driver, lbl_hyperLink_DocFormat, "label hyperLink_DocFormat", test);
		TimeUtil.shortWait();
//		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
//		waitForElementVisibile(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		click3(hyperLink_DocFormat, "Click on hyperlink format", "Click on hyperlink format",
				"Click on hyperlink format", "hyperlink");
		TimeUtil.mediumWait();
		click3(btn_FormatPreviewClose, "close button for Link format", "close button for Link format",
				"close button for Link format", "close button");
		waitForElementVisibile(lbl_WorkFlow);
		highLightElement(driver, lbl_WorkFlow, "label WorkFlow", test);
		waitForElementVisibile(val_WorkFlow);
		highLightElement(driver, val_WorkFlow, "value WorkFlow", test);
		TimeUtil.shortWait();

		highLightEle(driver, labelPreviousVersionDocument, "Previous Version Document Label", test);
		TimeUtil.shortWait();
		click2(viewHyperLinkPreviousVersionDoc, "Click on View hyperlink.",
				"<div><b>*</b> View hyperlink should be clicked."
						+ "<div><b>*</b> Document preview should be displayed.",
				"View hyperlink." + "<div><b>*</b> Document preview is displayed.", "View hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper Link MainDocument Preview Approval Audit",
				test);
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
//		TimeUtil.shortWait();
//		// scroll();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
//				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
//				"Main document change history hyperlink."
//						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
//				"Main document change history hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click4(buttonClosePreviousDocPreview, "<div><b>*</b> Document preview should be closed.",
				"<div><b>*</b> Document preview is closed.", "Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightEle(driver, labelChangeUploadedExternalDocument, "Change Upload External Document", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_Yes, "Yes Radio button", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_No, "No Radio button", test);
		TimeUtil.shortWait();
		click4(radioButtonChangeUploadedExternalDocumentAs_Yes,
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"Yes radio button of Change Upload External Document");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblExternalDocument);
//		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);
		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();

//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload10Pages"));
//		TimeUtil.mediumWait();
//		scrollToViewElement(lblSourceDocument);
////		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
		scrollToViewElement(Btn_Preview);
		TimeUtil.shortWait();
		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
//		switchToBodyFrame(driver);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		// ========================Associate doc code and title save=============
		TimeUtil.mediumWait();
		WebElement reffUniCode = driver.findElement(By.xpath("//table[@id='ListTab']/descendant::tr[3]/child::td[1]"));
		highLightElement(driver, reffUniCode, "correction-Revision reff Unique Code capture", test);
		correction_RevisionReffUniqueCode = reffUniCode.getText().trim();
		System.out.println("Preparation Reg. Correction/Revision refference document Unique code capture- "
				+ correction_RevisionReffUniqueCode);
		TimeUtil.mediumWait();
		WebElement reffCodetitle = driver
				.findElement(By.xpath("//table[@id='ListTab']/descendant::tr[3]/child::td[3]"));
		highLightElement(driver, reffCodetitle, "correction-Revision reff capture", test);
		correction_RevisionReffDocTitle = reffCodetitle.getText().trim();
		System.out.println("Preparation Reg. Correction/Revision refference document Title capture- "
				+ correction_RevisionReffDocTitle);
//		String publishApprovalUniqueCode = reffCodetitle.getText();
		correction_RevisionPublishApprovalReffCode = reffUniCode.getText().substring(0,
				reffCodetitle.getText().length() - 4);
		System.out.println(
				"correction_Revision Publish Approval Reff Code-- " + correction_RevisionPublishApprovalReffCode);
		// =======================================================

		/*
		 * complete Audit trails for main and Associate document Elements for hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
		TimeUtil.mediumWait();
		waitForClickability(hyperLink_viewMainPrepration_Doc);
		click3(hyperLink_viewMainPrepration_Doc, "Complete audit trails for main document",
				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
				"‘Complete Audit Trails-Audit Trails’ screen displayed", " Associate document hyperlink");

		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);
		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);
		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);
		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);
		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
		scrollToViewElement(val_DocumentVersionType);
		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);
		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);
		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
		scrollToViewElement(val_UniqueCodeDefinition);
		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);
		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
//		
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		if (lblInitiated_1.isDisplayed()) {
			highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
			highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
			highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
			highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
			highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
		}

		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);
		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);
		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);
		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);
		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		TimeUtil.shortWait();
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(lbl_PageSize);
		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
		highLightElement(driver, val_PageSize, "val_PageSize", test);
		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);
		scrollToViewElement(lbl_Format);
		highLightElement(driver, lbl_Format, "lbl_Format", test);
		// -Highlight
		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", "close button");
		TimeUtil.shortWait();

		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();

		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
		TimeUtil.shortWait();
		// Event section at preparation registration
		scrollToViewElement(lbl_FinalStatus_2);
		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_2, "label Events", test);

		scrollToViewElement(lblInitiated_2);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);

		TimeUtil.mediumWait();
		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "Back Button", test);
		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		/*
		 * Elements for hyperlink complete Audit Trails-- view For Reference doc
		 */
		TimeUtil.mediumWait();
		click3(hyperLink_view_ReffPrepration_Doc, "Complete audit trails forassociate document",
				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
				"‘Complete Audit Trails-Audit Trails’ screen displayed", "hyperlink");
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);

		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);

		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);

		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

//		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
//		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
//		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
//		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
//		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);

		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);

		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);

		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", " close button");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		scrollUpPage(driver);
		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
		TimeUtil.shortWait();
//		waitForElementVisibile(backButton);
//		highLightElement(driver, backButton, "backButton", test);
		doubleClick(driver, backButton, "backButton");
//--------------------------------------------------------------------------------------------------------

		click3(btnPreview_Document, "Preview document button", "‘Preview’ of the document display with changes made.",
				"‘Preview’ of the document displayed with changes made.", "Documnet preview");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.mediumWait();
		click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
				"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		TimeUtil.shortWait(); // document view audit
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
	}

	public void revisionOf310DocumenPreparationRegistrationPlaneFlow(HashMap<String, String> testData)
			throws Throwable {

		s = "";
		N = "-000";

		prop = ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomvalue(3);

		}
		reffDocUniqueTitle = "QA-Reff-";
		setUniquecode(initUniquecode = reffDocUniqueTitle + s);

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();

////		DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle;
////		DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode;
////		DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode
//
//		if (globalSearch_Area.isDisplayed()) {
//			waitForElementVisibile(globalSearch_Area);
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
////					testData.get("revisionFlowUniqueCodeValue")
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode,
//					CommonStrings.ClientSearchInputField_AC.getValue(),
//					CommonStrings.ClientSearchInputField_AR.getValue());
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText(), test);
//
//		} else {
//			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//					"Client Search Icon");
//
//			TimeUtil.shortWait();
//			waitForElementVisibile(globalSearch_Area);
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
////					testData.get("revisionFlowUniqueCodeValue")
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode,
//					CommonStrings.ClientSearchInputField_AC.getValue(),
//					CommonStrings.ClientSearchInputField_AR.getValue());
//			TimeUtil.shortWait();
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);
//
//		}
//
//		// -------------------------------------------------
////		TimeUtil.shortWait();
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
//				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		// ---Select By Dropdown advance search button Document Title----------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Doc_Title, "'Doc. Title'Menu.", "'Doc. Title'Menus should be clicked.", "'Doc. Title'Menu",
//				"Doc. Title");
//		sendKeys(txtBoxDescription, "Enter with valid ‘Doc. Title'",
////				testData.get("revisionFlowUniqueCodeValue")
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//				"Should be Enter with valid ‘Doc. Title'",
//				"‘Doc. Title' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record", "Doc. Title");
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
////		 ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' Menu should be clicked.", "'Doc. Unique Code' Menu",
				"'Doc. Unique Code' Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Enter with valid ‘Doc. Unique Code'",
//				testData.get("revisionFlowUniqueCodeValue")
				DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
				"Should be enter with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, lblPage_SubHeading.getText(), test);

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(selectDisplayedDocument, "'Main Docuemnt'for preparation initiation",
				"'Main Docuemnt'for preparation initiation should be clicked.</div>" + "</div>" + "<div><b>*</b> "
						+ "registration page Should display",
				"'Main Docuemnt'for preparation initiation.</div>" + "</div>" + "<div><b>*</b> "
						+ "Registration page displayed",
				"Main Document");
//		waitForElementVisibile(lblPageHeading);
//		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
//		waitForElementVisibile(lblPage_SubHeading);
//		highLightElement(driver, lblPage_SubHeading, lblPage_SubHeading.getText(), test);
//		waitForElementVisibile(lblPage_SubHeading);
//		highLightElement(driver, txtUniqueCode, txtUniqueCode.getText(), test); // highlight Unique Code

		highLightElement(driver, txtDocTitle, txtDocTitle.getText(), test); // highlight Doc Title
		// --------------------------------------------------------------------
		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
		valChangeControlNumber = ccnNumber.getAttribute("value").trim();
		System.out.println("valChangeControlNumber at Prepration-" + valChangeControlNumber);
		TimeUtil.shortWait();
		// add Department==================================
		click3(btnAddDistributionDepartments, "'Add item' Distribution departments",
				"'Add item' Distribution departments should be clicked and departments screen should display",
				"'Add item'Distribution departments and departments screen displayed", " Add Item");
//		click3(btnGlobalSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search this page Icon");
//		TimeUtil.shortWait();
//		highLightElement(driver, btn_Close_Department_List, "btn_Close_Department_List", test);
//		TimeUtil.shortWait();
//		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "<div><b>*</b> "
//						+ "'Unique code','Department Name' options should be display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>" + "<div><b>*</b> "
//						+ "'Unique code','Department Name' options is displayed",
//				"Department");
//		click3(dd_UniqueCode, "Unique Code option", "Unique Code option", "Unique Code option", "Unique Code");
//		sendKeys(txtBoxDepartment, "Enter valid Deprtment Unique Code into textbox", testData.get("uniqueCode"),
//				"should be Enter valid Deprtment Unique Code into textbox", "valid Deprtment Unique Code into textbox",
//				"Unique Code");
//		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
//		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
//		waitForElementVisibile(btnDepartmentAddRow);
//		highLightElement(driver, btnDepartmentAddRow, "btnDepartmentAddRow", test);
		// dd by Unique code------

		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				"Department");
		click3(dd_DepartmentName, "'Department Name' option", "'Department Name' option",
				"drop down Department Name option", "Department Name");
		sendKeys(txtBoxDepartment, "Enter valid Department Name into textbox", testData.get("departmentName"),
				"should be Enter valid Department Name into textbox", "valid Department Name into textbox",
				"Department");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, lblDepartmentUniqueCode_SubHeading.getText(),
				test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, lblDepartment_DeptName_SubHeading.getText(), test);
		waitForElementVisibile(btnDepartmentAddRow);
		click3(btnDepartmentAddRow, "Department add button", "Department add button", "Department add button",
				"Add button");
		waitForElementVisibile(btnMainDepartmentAdd);
		click3(btnMainDepartmentAdd, "Department main Add button", "Department main Add button",
				"Department main Add button", "Department main Add button");
		TimeUtil.shortWait();
		// highlight for Department Table
//		WebElement table = driver.findElement(By.xpath("//table[@id='RepoDomainTbl']"));
//
//		List<WebElement> tableElements = table.findElements(By.xpath(".//*"));
//		for (WebElement element : tableElements) {
//			highLightElement(driver, element, element.getText(), test);
//
//		}

		TimeUtil.shortWait();

		// Table Margins
//		scrollToViewElement(lbl_HeadingMargins);
//		highLightElement(driver, lbl_HeadingMargins, lbl_HeadingMargins.getText(), test);
//
//		highLightElement(driver, marginTop, marginTop.getText(), test);
//		highLightElement(driver, marginTop_Val, marginTop_Val.getText(), test);
//		highLightElement(driver, marginBottom, marginBottom.getText(), test);
//		highLightElement(driver, marginBottom_Val, marginBottom_Val.getText(), test);
//		scrollToViewElement(margin_Left);
//		highLightElement(driver, margin_Left, margin_Left.getText(), test);
//		highLightElement(driver, marginLeft_Val, marginLeft_Val.getText(), test);
//		highLightElement(driver, marginRight, marginRight.getText(), test);
//		highLightElement(driver, marginRight_Val, marginRight_Val.getText(), test);
//		TimeUtil.shortWait();
		scrollToViewElement(Margin_FooterFromBottom_Val);
//		highLightElement(driver, margin_HeaderFromTop, margin_HeaderFromTop.getText(), test);
//		highLightElement(driver, Margin_HeaderFromTop_Val, Margin_HeaderFromTop_Val.getText(), test);
//		highLightElement(driver, Margin_FooterFromBottom, Margin_FooterFromBottom.getText(), test);
//		highLightElement(driver, Margin_FooterFromBottom_Val, Margin_FooterFromBottom_Val.getText(), test);
		TimeUtil.shortWait();

//		waitForElementVisibile(lblformat_Pagesize);
//		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
//		waitForElementVisibile(format_Pagesize);
//		scrollToViewElement(format_Pagesize);
//		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
//		TimeUtil.shortWait();
//		scrollToViewElement(hyperLink_DocFormat);
//		waitForElementVisibile(hyperLink_DocFormat);
//		click3(hyperLink_DocFormat, "hyperLink Document Format", "hyperLink Document Format",
//				"hyperLink Document Format", "hyperlink");
//		TimeUtil.shortWait();
//		click3(btn_FormatPreviewClose, "Format Preview Close Button", "Format Preview Close Button",
//				"Format Preview Close Button", "Format Preview Close Button");
		// ==User workflow Selection=============================
		TimeUtil.shortWait();
		click3(btn_AddItem_Preparation_Workflow, "Add Item Preparation Workflow button",
				"Add Item Preparation Workflow button", "Add Item Preparation Workflow button", "Add Item ");
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListMainHeading);
		highLightElement(driver, lblWorkflow_ListMainHeading, "lblWorkflow_ListMainHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, btn_AdvanceSearch_WorkFlowList, "btn_AdvanceSearch_WorkFlowList", test);
		// -User workflow Selection by Unique code
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' UserGroup title' menus should be display",
				"department dropdown menus and 'Unique Code' UserGroup title' menus displayed", "Dropdown menus");

		click3(dd_Unique_Code_WorkFlowList, "Unique Code menu", "Unique Code menu", "Unique Code menu",
				"Unique Code  menu");
		sendKeys(txtBox_WorkFlowList, "Enter valid Unique Code user group", testData.get("workFlowCode").trim(),
				"Should be Enter " + "</br>+" + "valid Unique Code user group", "valid Unique Code user group",
				"User Group");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
//		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
//		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, "lblWorkflow_ListUniqueCode_SubHeading", test);
//		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
//		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, "lblWorkflow_ListTitle_SubHeading", test);
//		TimeUtil.shortWait();
//		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
//		highLightElement(driver, selectDisplayedRecord_WorkFlowList, "selectDisplayedRecord_WorkFlowList", test);
		// -User workflow Selection by Title
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' User Group title' option should be display",
				"department dropdown menus and 'Unique Code' User Group title' menus displayed", "WorkFlow list");

		click3(dd_Title_WorkFlowList, " User group Title menu", "User group Title menu", "User group Title menu",
				"Dropdown Title");
		sendKeys(txtBox_WorkFlowList, "Enter valid workFlow Title user group", testData.get("workFlowTitle"),
				"Should be Enter valid workFlow Title User group", "valid workFlow Title User group", "Title");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
//		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, lblWorkflow_ListUniqueCode_SubHeading.getText(),
//				test);
//		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
//		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, lblWorkflow_ListTitle_SubHeading.getText(), test);
//		TimeUtil.shortWait();
//		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
//		highLightElement(driver, selectDisplayedRecord_WorkFlowList, selectDisplayedRecord_WorkFlowList.getText(),
//				test);
		waitForElementVisibile(rdo_Button_SelectUser_WorkFlow);
		click3(rdo_Button_SelectUser_WorkFlow, "Radio button selected User WorkFlow",
				"Radio button selected User WorkFlow", "Radio button selected User WorkFlow", "Radio button");
		waitForElementVisibile(btn_Add_UserWorkFlow);
		click3(btn_Add_UserWorkFlow, "Add button WorkFlow", "Add button WorkFlow", "Add button WorkFlow",
				"WorkFlow" + "</br>" + "Add button");
		// =========== Approver-1 assigned to flow======================
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1Assigned);
		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

//		waitForElementVisibile(rdoBtn_AssignToUserGroup);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUserGroup, "Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup",
//				"Radio button Assigned to UserGroup", "Radio button");
//		waitForElementVisibile(rdoBtn_AssignToUser);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUser, "Radio button Assigned to User", "Radio button Assigned to User",
//				"Radio button Assigned to User", "Radio button");
//		click3(add_ItemSingle_User, "Add item single User ", "Add item single User ", "Add item single User ",
//				"Add item single User ");
//		waitForElementVisibile(lblUserListHeadingSingleUser);
//		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
//		click3(global_searchIcon_UserList, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search this page Icon");
//		waitForElementVisibile(btn_Close_User_list);
//		highLightElement(driver, btn_Close_User_list, btn_Close_User_list.getText(), test);
//		// By role-------------------
//		highLightElement(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
//		waitForElementVisibile(lblSearchByWorkflowUser);
//		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserList, "Dropdown User List", "Dropdown User List", "Dropdown User List",
//				"Dropdown User List");
//		waitForElementVisibile(lblSearchByWorkflowUser);
//		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
//		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
//		sendKeys(txtBox_UserList, "Enter valid Role", testData.get("role") + "%", "Should be Enter valid User Role",
//				" valid User Role", "User Role");
//		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
//		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
//				"Radio button singleuser", "Radio button single user");
//		waitForElementVisibile(displayedRecord_1);
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		highLightElement(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
//		TimeUtil.shortWait();
//		// By Users--------------------------------------------
//		TimeUtil.shortWait();
//		waitForElementVisibile(lblSearchByWorkflowUser);
//		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserList, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"Drop Down User List");
//		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"User List");
//		sendKeys(txtBox_UserList, "Enter valid user", testData.get("users"), "Should be Enter valid user", "valid user",
//				"User List");
//		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		waitForClickability(rdo_Button_SelectUserSingle);
//		TimeUtil.shortWait();
//		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
//				"Radio button single user", "Radio button   single user");
//		waitForElementVisibile(displayedRecord_1);
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		click3(btn_AddSelected_UserSingle, "Add button for Single user", "Add button for Single user",
//				"Add button for Single user", "Add button");
//		highLightElement(driver, btn_Main_AddSelected_UserSingle, "btn_Main_AddSelected_UserSingle", test);
//		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// Assign to user group---------------------------------------------------
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
				"HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
		// --------------------------------------------------------------------------
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//		highLightEle(driver, labelPreviousVersionDocument, "Previous Version Document Label", test);
//		TimeUtil.shortWait();
//		click2(viewHyperLinkPreviousVersionDoc, "Click on View hyperlink.",
//				"<div><b>*</b> View hyperlink should be clicked."
//						+ "<div><b>*</b> Document preview should be displayed.",
//				"View hyperlink." + "<div><b>*</b> Document preview is displayed.", "View hyperlink");
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper Link MainDocument Preview Approval Audit",
//				test);
//		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
//				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Main document preview should be displayed.",
//				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
//				"Main document hyperlink");
//		TimeUtil.shortWait();
//		// scroll();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
//				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
//				"Main document change history hyperlink."
//						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
//				"Main document change history hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		TimeUtil.shortWait();
//		click4(buttonClosePreviousDocPreview, "<div><b>*</b> Document preview should be closed.",
//				"<div><b>*</b> Document preview is closed.", "Preview close icon");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightEle(driver, labelChangeUploadedExternalDocument, "Change Upload External Document", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_Yes, "Yes Radio button", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_No, "No Radio button", test);
		TimeUtil.shortWait();
		click4(radioButtonChangeUploadedExternalDocumentAs_Yes,
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"Yes radio button of Change Upload External Document");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblExternalDocument);
		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);

		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();

//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload10Pages"));
//
//		TimeUtil.mediumWait();
//		scrollToViewElement(lblSourceDocument);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		scrollToViewElement(Btn_Preview);
//		TimeUtil.shortWait();
//		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
////		TimeUtil.mediumWait();
////		switchToBodyFrame(driver);
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		runTimePreviewScrollUpAndDown();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		// document pdf---------------------------------------------------------

//----------------------------------------------------------------------------------------------------

		TimeUtil.mediumWait();
		// Flow For Associate Documents Preparation request for revision of document==
		waitForClickability(select_Associate_Doc_Prep_ReqForRevisionDcoument);
		click3(select_Associate_Doc_Prep_ReqForRevisionDcoument, "select Associate Document for Preparation Request",
				"select Associate Document for Preparation Request and associate Document preparation request screen should display",
				"select Associate Document for Preparation Request and associate Document preparation request screen displayed",
				"Associate Selected document");
		TimeUtil.shortWait();

//		waitForElementVisibile(btnAddItemrepositoryOrSection);
//		click3(btnAddItemrepositoryOrSection, "Add Item repository section button",
//				"Add Item repository section button", "Add Item repository section button",
//				CommonStrings.Addbutton_Str.getValue());
//
//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Document_Repository_ID, "Repository ID", "Repository ID", "Repository ID", "Repository ID");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Id", testData.get("documentRepositoryID"),
//				"valid Repository Id should enter", "valid 'Repository Id'", "Repository ID");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		TimeUtil.shortWait();
//		// --- select Repo by Title--
//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Repository_Title, "Repository Title", "Repository Title", "Repository Title",
//				"Repository Title");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Title", testData.get("repositoryTitle"),
//				"valid Repository Title should enter", "valid 'Repository Title'", "Repository Title");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		highLightElement(driver, lbl_SectionList, "lbl_SectionList", test);
//		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionID));s
//		highLightElement(driver, lbl_SectionID, "lbl_SectionID", test);
//		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionTitle));
//		highLightElement(driver, lbl_SectionTitle, "lbl_SectionTitle", test);
//		TimeUtil.shortWait();
//		click3(rdoBtnRepo_Section_selection, "section selection radio button", "section selection radio button",
//				"section selection radio button", " radio button");
//		click3(btnAdd_Section_List, "Add section button", "Add section button", "Add section button",
//				" Add section radio button");
//		highLightElement(driver, lblCancelButton_Repository, "lblCancelButton_Repository", test);
		TimeUtil.shortWait();
		// --------------------------------------------------------------
//		highLightElement(driver, lblDeptName, "lblDeptName", test);
		highLightElement(driver, val_DeptName, "val_DeptName", test);

//		highLightElement(driver, lblDepartmentType, "lblDepartmentType", test);
		highLightElement(driver, val_DepartmentType, "val_DepartmentType", test);
		// ----------------------------------------------------------------------------
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentCorrection, "lblRdoBtndocumentCorrection", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentTitle));
		highLightElement(driver, txtBoxDocumentTitle, "txtBoxDocumentTitle", test);

//		click(txtBoxDocumentTitle, "txtBoxDocumentTitle");
//		sendKeys(txtBoxDocumentTitle, "Enter valid document title", initUniquecode,
//				"Valid document  title should be  entered", "Enter valid document title", "documenttitle");
		click3(linkExisting_Document_Title, "hyperlink existing document title ",
				"hyperlink existing  document title and  existing document screen should display",
				"hyperlink existing document title and  existing document screen display", "existing Document link");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(closeBtnDocumentTitleList, "Document title close button", "Document title close button",
				"Document title close button", "close button");
		TimeUtil.mediumWait();
//		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentUniqueCode));
		highLightElement(driver, txtBoxDocumentUniqueCode, "txtBoxDocumentUniqueCode", test);
//		sendKeys(txtBoxDocumentUniqueCode, "Enter valid document UniqueCode", initUniquecode,
//				"Valid document  UniqueCode should be  entered", "Enter valid document Unique Code",
//				"document Unique Code");
		highLightElement(driver, lbldocVersionNum, "lbldocVersionNum", test);
		highLightElement(driver, valVersionNumber, "valVersionNumber", test);

		TimeUtil.shortWait();
		scrollToViewElement(valReffDocChnageControlNumber);
		TimeUtil.shortWait();
		sendKeys(valReffDocChnageControlNumber, "Enter valid Change Control Number ", valChangeControlNumber.trim(),
				"Should Enter valid Change Control Number ", "Enter valid Change Control Number",
				"Change Control Number");

		// ----------------------------------------------------------------------

		TimeUtil.mediumWait();
		scrollToViewElement(btnSubmitEsign);
		wait.until(ExpectedConditions.elementToBeClickable(btnSubmitEsign));
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();

//-----------------------------------------------------------------------------------------------------------		
		/*
		 * Associate Document Preparation Under Preparation Documents List(after
		 * Associate document Preparation request submit is there)
		 */

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForClickability(selectDisplay_Asso_DocUnderPreparation);
		click3(selectDisplay_Asso_DocUnderPreparation, "Associte document under preparation",
				"Associte document under preparation", "Associte document under preparation", "Associte document");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);

		TimeUtil.shortWait();

//		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode reff document unique code", test);
//		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
//		highLightElement(driver, lbl_txtDocTitle, "lbl_txtDocTitle reff document", test);
//		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		highLightElement(driver, prepChangeControlNumber, prepChangeControlNumber.getText(), test);
//		highLightElement(driver, lblDistributionDept, "Distribution Department", test);
//		highLightElement(driver, val_DistributionDept, "val_DistributionDept", test);
		// highlight for Department Table
		scrollToViewElement(lblDepartment);
//		highLightElement(driver, lblDepartment, "lblDepartment", test);
//		highLightElement(driver, valDepartment, "valDepartment", test);
//		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
//		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
//		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
//		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);
//		highLightElement(driver, lbl_hyperLink_DocFormat, "label hyperLink_DocFormat", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
//		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
//		TimeUtil.shortWait();
//		click3(hyperLink_DocFormat, "Click on hyperlink format", "Click on hyperlink format",
//				"Click on hyperlink format", "hyperlink");
//		TimeUtil.mediumWait();
//		click3(btn_FormatPreviewClose, "close button for Link format", "close button for Link format",
//				"close button for Link format", "close button");
//		waitForElementVisibile(lbl_WorkFlow);
//		highLightElement(driver, lbl_WorkFlow, "label WorkFlow", test);
//		waitForElementVisibile(val_WorkFlow);
//		highLightElement(driver, val_WorkFlow, "value WorkFlow", test);
//		TimeUtil.shortWait();

//		highLightEle(driver, labelPreviousVersionDocument, "Previous Version Document Label", test);
//		TimeUtil.shortWait();
//		click2(viewHyperLinkPreviousVersionDoc, "Click on View hyperlink.",
//				"<div><b>*</b> View hyperlink should be clicked."
//						+ "<div><b>*</b> Document preview should be displayed.",
//				"View hyperlink." + "<div><b>*</b> Document preview is displayed.", "View hyperlink");
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper Link MainDocument Preview Approval Audit",
//				test);
//		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
//				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Main document preview should be displayed.",
//				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
//				"Main document hyperlink");

//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		TimeUtil.shortWait();
//		click4(buttonClosePreviousDocPreview, "<div><b>*</b> Document preview should be closed.",
//				"<div><b>*</b> Document preview is closed.", "Preview close icon");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightEle(driver, labelChangeUploadedExternalDocument, "Change Upload External Document", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_Yes, "Yes Radio button", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_No, "No Radio button", test);
		TimeUtil.shortWait();
		click4(radioButtonChangeUploadedExternalDocumentAs_Yes,
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"Yes radio button of Change Upload External Document");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblExternalDocument);
		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();

		scrollToViewElement(Btn_Preview);
		TimeUtil.shortWait();
//		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
////		TimeUtil.mediumWait();
////		switchToBodyFrame(driver);
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		runTimePreviewScrollUpAndDown();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		// ========================Associate doc code and title save=============
		TimeUtil.mediumWait();
		WebElement reffUniCode = driver.findElement(By.xpath("//table[@id='ListTab']/descendant::tr[3]/child::td[1]"));
		highLightElement(driver, reffUniCode, "correction-Revision reff Unique Code capture", test);
		correction_RevisionReffUniqueCode = reffUniCode.getText().trim();
		System.out.println("Preparation Reg. Correction/Revision refference document Unique code capture- "
				+ correction_RevisionReffUniqueCode);
		TimeUtil.mediumWait();
		WebElement reffCodetitle = driver
				.findElement(By.xpath("//table[@id='ListTab']/descendant::tr[3]/child::td[3]"));
		highLightElement(driver, reffCodetitle, "correction-Revision reff capture", test);
		correction_RevisionReffDocTitle = reffCodetitle.getText().trim();
		System.out.println("Preparation Reg. Correction/Revision refference document Title capture- "
				+ correction_RevisionReffDocTitle);
//		String publishApprovalUniqueCode = reffCodetitle.getText();
		correction_RevisionPublishApprovalReffCode = reffUniCode.getText().substring(0,
				reffCodetitle.getText().length() - 4);
		System.out.println(
				"correction_Revision Publish Approval Reff Code-- " + correction_RevisionPublishApprovalReffCode);
		// =======================================================

//--------------------------------------------------------------------------------------------------------

//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
	}

//-------------------------------------------------------------------------------------------

	/*
	 * Document Correction preparation Registration initiation with Associate
	 * document.
	 */
	public void correctionOfDocument_310PreparationRegistrationAuditTrails(HashMap<String, String> testData)
			throws Throwable {

		s = "";
		N = "-001";

		prop = ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

			s = TextUtils.randomvalue(3);

		}
		reffDocUniqueTitle = "QA-Reff-";
		setUniquecode(initUniquecode = reffDocUniqueTitle + s);

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();

//		DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle;
//		DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode;
//		DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode

		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					testData.get("correctionFlowUniqueCodeValue")
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText(), test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					testData.get("correctionFlowUniqueCodeValue")
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			System.out.println("DC Code at Prep Reg Main Doc"
					+ DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		// -------------------------------------------------
//		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title'Menu.", "'Doc. Title'Menus should be clicked.", "'Doc. Title'Menu",
				"Doc. Title");
		sendKeys(txtBoxDescription, "Enter with valid ‘Doc. Title'",
//				testData.get("correctionFlowDocTitle")
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
				"Should be Enter with valid ‘Doc. Title'",
				"‘Doc. Title' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record", "Doc. Title");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		 ---Select By Dropdown advance search button Initiated_Between----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
				btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' Menu should be clicked.", "'Doc. Unique Code' Menu",
				"'Doc. Unique Code' Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Enter with valid ‘Doc. Unique Code'",
//				testData.get("correctionFlowUniqueCodeValue")
				DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
				"Should be enter with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		verifyCaptionContains(lblPage_SubHeading, "Under Preparation Documents List", "Document Preparation");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(selectDisplayedDocument, "'Main Docuemnt'for preparation initiation",
				"'Main Docuemnt'for preparation initiation should be clicked.</div>" + "</div>" + "<div><b>*</b> "
						+ "registration page Should display",
				"'Main Docuemnt'for preparation initiation.</div>" + "</div>" + "<div><b>*</b> "
						+ "Registration page displayed",
				"Main Document");
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, lblPageHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, lblPage_SubHeading.getText(), test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, txtUniqueCode, txtUniqueCode.getText(), test); // highlight Unique Code

		highLightElement(driver, txtDocTitle, txtDocTitle.getText(), test); // highlight Doc Title
		// --------------------------------------------------------------------
		// --------------------------------------------------------------------
		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
		valChangeControlNumber = ccnNumber.getAttribute("value").trim();
		System.out.println("valChangeControlNumber at Prepration-" + valChangeControlNumber);
		TimeUtil.mediumWait();
		// add Department==================================
		click3(btnAddDistributionDepartments, "'Add item' Distribution departments",
				"'Add item' Distribution departments should be clicked and departments screen should display",
				"'Add item'Distribution departments and departments screen displayed", " Add Item");
		click3(btnGlobalSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		TimeUtil.shortWait();
		highLightElement(driver, btn_Close_Department_List, "btn_Close_Department_List", test);
		TimeUtil.shortWait();
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>" + "<div><b>*</b> "
						+ "'Unique code','Department Name' options is displayed",
				"Department");
		click3(dd_UniqueCode, "Unique Code option", "Unique Code option", "Unique Code option", "Unique Code");
		sendKeys(txtBoxDepartment, "Enter valid Deprtment Unique Code into textbox", testData.get("uniqueCode"),
				"should be Enter valid Deprtment Unique Code into textbox", "valid Deprtment Unique Code into textbox",
				"Unique Code");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
		waitForElementVisibile(btnDepartmentAddRow);
		highLightElement(driver, btnDepartmentAddRow, "btnDepartmentAddRow", test);
		// dd by Unique code------
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				"Department");
		click3(dd_DepartmentName, "'Department Name' option", "'Department Name' option",
				"drop down Department Name option", "Department Name");
		sendKeys(txtBoxDepartment, "Enter valid Department Name into textbox", testData.get("departmentName"),
				"should be Enter valid Department Name into textbox", "valid Department Name into textbox",
				"Department");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, lblDepartmentUniqueCode_SubHeading.getText(),
				test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, lblDepartment_DeptName_SubHeading.getText(), test);
		waitForElementVisibile(btnDepartmentAddRow);
		click3(btnDepartmentAddRow, "Department add button", "Department add button", "Department add button",
				"Add button");
		waitForElementVisibile(btnMainDepartmentAdd);
		click3(btnMainDepartmentAdd, "Department main Add button", "Department main Add button",
				"Department main Add button", "Department main Add button");
		TimeUtil.shortWait();
		// highlight for Department Table
		WebElement table = driver.findElement(By.xpath("//table[@id='RepoDomainTbl']"));

		List<WebElement> tableElements = table.findElements(By.xpath(".//*"));
		for (WebElement element : tableElements) {
			highLightElement(driver, element, element.getText(), test);

		}

		TimeUtil.shortWait();

		// Table Margins
		scrollToViewElement(lbl_HeadingMargins);
		highLightElement(driver, lbl_HeadingMargins, lbl_HeadingMargins.getText(), test);

		highLightElement(driver, marginTop, marginTop.getText(), test);
		highLightElement(driver, marginTop_Val, marginTop_Val.getText(), test);
		highLightElement(driver, marginBottom, marginBottom.getText(), test);
		highLightElement(driver, marginBottom_Val, marginBottom_Val.getText(), test);
		scrollToViewElement(margin_Left);
		highLightElement(driver, margin_Left, margin_Left.getText(), test);
		highLightElement(driver, marginLeft_Val, marginLeft_Val.getText(), test);
		highLightElement(driver, marginRight, marginRight.getText(), test);
		highLightElement(driver, marginRight_Val, marginRight_Val.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, margin_HeaderFromTop.getText(), test);
		highLightElement(driver, Margin_HeaderFromTop_Val, Margin_HeaderFromTop_Val.getText(), test);
		highLightElement(driver, Margin_FooterFromBottom, Margin_FooterFromBottom.getText(), test);
		highLightElement(driver, Margin_FooterFromBottom_Val, Margin_FooterFromBottom_Val.getText(), test);
		TimeUtil.shortWait();

		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
		waitForElementVisibile(format_Pagesize);
		scrollToViewElement(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(hyperLink_DocFormat);
		waitForElementVisibile(hyperLink_DocFormat);
		click3(hyperLink_DocFormat, "hyperLink Document Format", "hyperLink Document Format",
				"hyperLink Document Format", "hyperlink");
		TimeUtil.shortWait();
		click3(btn_FormatPreviewClose, "Format Preview Close Button", "Format Preview Close Button",
				"Format Preview Close Button", "Format Preview Close Button");
		// ==User workflow Selection=============================
		TimeUtil.shortWait();
		click3(btn_AddItem_Preparation_Workflow, "Add Item Preparation Workflow button",
				"Add Item Preparation Workflow button", "Add Item Preparation Workflow button", "Add Item ");
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListMainHeading);
		highLightElement(driver, lblWorkflow_ListMainHeading, "lblWorkflow_ListMainHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, btn_AdvanceSearch_WorkFlowList, "btn_AdvanceSearch_WorkFlowList", test);
		// -User workflow Selection by Unique code
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' UserGroup title' menus should be display",
				"department dropdown menus and 'Unique Code' UserGroup title' menus displayed", "Dropdown menus");

		click3(dd_Unique_Code_WorkFlowList, "Unique Code menu", "Unique Code menu", "Unique Code menu",
				"Unique Code  menu");
		sendKeys(txtBox_WorkFlowList, "Enter valid Unique Code user group", testData.get("workFlowCode").trim(),
				"Should be Enter " + "</br>+" + "valid Unique Code user group", "valid Unique Code user group",
				"User Group");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, "lblWorkflow_ListUniqueCode_SubHeading", test);
		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, "lblWorkflow_ListTitle_SubHeading", test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, "selectDisplayedRecord_WorkFlowList", test);
		// -User workflow Selection by Title
		click3(searchboxDD_WorkFlowList, "workflow list dropdown menus",
				"department dropdown menus and 'Unique Code' User Group title' option should be display",
				"department dropdown menus and 'Unique Code' User Group title' menus displayed", "WorkFlow list");

		click3(dd_Title_WorkFlowList, " User group Title menu", "User group Title menu", "User group Title menu",
				"Dropdown Title");
		sendKeys(txtBox_WorkFlowList, "Enter valid workFlow Title user group", testData.get("workFlowTitle"),
				"Should be Enter valid workFlow Title User group", "valid workFlow Title User group", "Title");
		click3(btn_Apply_WorkFlowList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(lblWorkflow_ListUniqueCode_SubHeading);
		highLightElement(driver, lblWorkflow_ListUniqueCode_SubHeading, lblWorkflow_ListUniqueCode_SubHeading.getText(),
				test);
		waitForElementVisibile(lblWorkflow_ListTitle_SubHeading);
		highLightElement(driver, lblWorkflow_ListTitle_SubHeading, lblWorkflow_ListTitle_SubHeading.getText(), test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		highLightElement(driver, selectDisplayedRecord_WorkFlowList, selectDisplayedRecord_WorkFlowList.getText(),
				test);
		waitForElementVisibile(rdo_Button_SelectUser_WorkFlow);
		click3(rdo_Button_SelectUser_WorkFlow, "Radio button selected User WorkFlow",
				"Radio button selected User WorkFlow", "Radio button selected User WorkFlow", "Radio button");
		waitForElementVisibile(btn_Add_UserWorkFlow);
		click3(btn_Add_UserWorkFlow, "Add button WorkFlow", "Add button WorkFlow", "Add button WorkFlow",
				"WorkFlow" + "</br>" + "Add button");
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1Assigned);
		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);
		// ===Approver-1 assigned to============================
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroup, "Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUser);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUser, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_User, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserList, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_list);
		highLightElement(driver, btn_Close_User_list, btn_Close_User_list.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		sendKeys(txtBox_UserList, "Enter valid Role", testData.get("role") + "%", "Should be Enter valid User Role",
				" valid User Role", "User Role");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserList, "Enter valid user", testData.get("users"), "Should be Enter valid user", "valid user",
				"User List");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSingle, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSingle, "btn_Main_AddSelected_UserSingle", test);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// Assign to user group---------------------------------------------------
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
				"HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
		// --------------------------------------------------------------------------

		highLightEle(driver, labelPreviousVersionDocument, "Previous Version Document Label", test);
		TimeUtil.shortWait();
		click2(viewHyperLinkPreviousVersionDoc, "Click on View hyperlink.",
				"<div><b>*</b> View hyperlink should be clicked."
						+ "<div><b>*</b> Document preview should be displayed.",
				"View hyperlink." + "<div><b>*</b> Document preview is displayed.", "View hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper Link MainDocument Preview Approval Audit",
				test);
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.shortWait();
		// scroll();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
//		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
//				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
//				"Main document change history hyperlink."
//						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
//				"Main document change history hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click4(buttonClosePreviousDocPreview, "<div><b>*</b> Document preview should be closed.",
				"<div><b>*</b> Document preview is closed.", "Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightEle(driver, labelChangeUploadedExternalDocument, "Change Upload External Document", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_Yes, "Yes Radio button", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_No, "No Radio button", test);
		TimeUtil.shortWait();
		click4(radioButtonChangeUploadedExternalDocumentAs_Yes,
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"Yes radio button of Change Upload External Document");

		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();

//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		scrollToViewElement(lblExternalDocument);
//		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);
//
//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload10Pages"));
//
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		scrollToViewElement(lblSourceDocument);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
//		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(Btn_Preview);
		TimeUtil.shortWait();
		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
//		switchToBodyFrame(driver);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		// document pdf---------------------------------------------------------

//----------------------------------------------------------------------------------------------------

		TimeUtil.mediumWait();
		// Flow For Associate Documents Preparation request for Correction of document==
		waitForClickability(select_Associate_Doc_Prep_Req);
		click3(select_Associate_Doc_Prep_Req, "select Associate Document for Preparation Request",
				"select Associate Document for Preparation Request and associate Document preparation request screen should display",
				"select Associate Document for Preparation Request and associate Document preparation request screen displayed",
				"Associate Selected document");
		TimeUtil.shortWait();

//		waitForElementVisibile(btnAddItemrepositoryOrSection);
//		click3(btnAddItemrepositoryOrSection, "Add Item repository section button",
//				"Add Item repository section button", "Add Item repository section button",
//				CommonStrings.Addbutton_Str.getValue());
//
//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Document_Repository_ID, "Repository ID", "Repository ID", "Repository ID", "Repository ID");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Id", testData.get("documentRepositoryID"),
//				"valid Repository Id should enter", "valid 'Repository Id'", "Repository ID");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		TimeUtil.shortWait();
//		// --- select Repo by Title--
//		click3(ddRepositoryListSearchBox, "dropdown repository options",
//				"dropdown repository menus and Repository ID, Title should appear",
//				"dropdown repository menus and Repository ID, Title  appeared", "Drop Down Search box");
//		click3(ddSelect_Repository_Title, "Repository Title", "Repository Title", "Repository Title",
//				"Repository Title");
//		sendKeys(DDRepositoryTextBox, "Enter valid Repository Title", testData.get("repositoryTitle"),
//				"valid Repository Title should enter", "valid 'Repository Title'", "Repository Title");
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		highLightElement(driver, lbl_SectionList, "lbl_SectionList", test);
//		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionID));s
//		highLightElement(driver, lbl_SectionID, "lbl_SectionID", test);
//		wait.until(ExpectedConditions.elementToBeClickable(lbl_SectionTitle));
//		highLightElement(driver, lbl_SectionTitle, "lbl_SectionTitle", test);
//		TimeUtil.shortWait();
//		click3(rdoBtnRepo_Section_selection, "section selection radio button", "section selection radio button",
//				"section selection radio button", " radio button");
//		click3(btnAdd_Section_List, "Add section button", "Add section button", "Add section button",
//				" Add section radio button");
//		highLightElement(driver, lblCancelButton_Repository, "lblCancelButton_Repository", test);
		TimeUtil.shortWait();
		// --------------------------------------------------------------
//		highLightElement(driver, lblDeptName, "lblDeptName", test);
		highLightElement(driver, val_DeptName, "val_DeptName", test);

//		highLightElement(driver, lblDepartmentType, "lblDepartmentType", test);
		highLightElement(driver, val_DepartmentType, "val_DepartmentType", test);
		// ----------------------------------------------------------------------------
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentCorrection, "lblRdoBtndocumentCorrection", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentTitle));
		highLightElement(driver, txtBoxDocumentTitle, "txtBoxDocumentTitle", test);

//		click(txtBoxDocumentTitle, "txtBoxDocumentTitle");
//		sendKeys(txtBoxDocumentTitle, "Enter valid document title", initUniquecode,
//				"Valid document  title should be  entered", "Enter valid document title", "documenttitle");
		click3(linkExisting_Document_Title, "hyperlink existing document title ",
				"hyperlink existing  document title and  existing document screen should display",
				"hyperlink existing document title and  existing document screen display", "existing Document link");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(closeBtnDocumentTitleList, "Document title close button", "Document title close button",
				"Document title close button", "close button");
		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(txtBoxDocumentUniqueCode));
		highLightElement(driver, txtBoxDocumentUniqueCode, "txtBoxDocumentUniqueCode", test);
//		sendKeys(txtBoxDocumentUniqueCode, "Enter valid document UniqueCode", initUniquecode,
//				"Valid document  UniqueCode should be  entered", "Enter valid document Unique Code",
//				"document Unique Code");
		highLightElement(driver, lbldocVersionNum, "lbldocVersionNum", test);
		highLightElement(driver, valVersionNumber, "valVersionNumber", test);

		TimeUtil.shortWait();
		scrollToViewElement(valReffDocChnageControlNumber);
		TimeUtil.shortWait();
		sendKeys(valReffDocChnageControlNumber, "Enter valid Change Control Number ", valChangeControlNumber.trim(),
				"Should Enter valid Change Control Number ", "Enter valid Change Control Number",
				"Change Control Number");
//		// ----------------------------------------------------------------------
//		// Search Product with unique code
//		click3(btnClose_Added_Product, "close button for added product ", "close button for added product ",
//				"close button for added product ", "close button");
//		TimeUtil.shortWait();
//		scrollToViewElement(btnAddProduct);
//		TimeUtil.shortWait();
////		highLightElement(driver, lblProductCaption, "highLightElement", test);
//		click3(btnAddProduct, "Add product button",
//				"add product button.</div>" + "</div>" + "<div><b>*</b> product screen should display ",
//				"add product button.</div>" + "</div>" + "<div><b>*</b>product screen displayed ",
//				"Add product button");
//		// global search area
//		click3(btnProductSearchFilterIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search Icon");
////		highLightElement(driver, lblProductListInFrame, "lblProductListInFrame", test);
//		sendKeys(globalSearch_Area, "Enter valid product code ", testData.get("findProductNameGlobalSearch"),
//				"Should Enter valid product code ", "Enter valid product code ", "product code");
//		// label caption highlight product list
//		highLightElement(driver, select_product_1, "select_product_1", test);
//		TimeUtil.shortWait();
//		click3(displayRecordproduct, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		click3(btnAddProductWnidow, "Product add button", "Product add button", "Product add button",
//				"Product add button");
//		click3(btnClose_Added_Product, "close button for added product ", "close button for added product ",
//				"close button for added product ", "close button");
//		TimeUtil.shortWait();
//		click3(btnAddProduct, "Add product button", "add product button and product screen should display ",
//				"add product button and product screen displayed ", "Add Product");
//		// next time add product
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options should display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options is displayed",
//				"Drop down  Searchbox");
//		click3(searchBox, "text Box ", "text Box ", "text Box ", "text Box");
//		click3(ddProduchUniqueCodeSelect, "Product Unique code option", "Product Unique code option",
//				"Product Unique code option", "Unique code");
//		sendKeys(ddProduchtextBox, "Enter valid Product unique code", testData.get("findProductNameVal").trim(),
//				"should be Enter valid Product unique code", "valid Product unique code", " unique code");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(select_product_1));
//		highLightElement(driver, select_product_1, "select_product_1", test);
//		wait.until(ExpectedConditions.elementToBeClickable(displayRecordproduct1));
//		click3(displayRecordproduct1, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		TimeUtil.shortWait();
//		// Search Product with generic name
//		TimeUtil.shortWait();
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options should display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>Product 'unique code' and 'generic name' options is displayed",
//				"Drop down  Searchbox");
//		click3(ddProduchGenericNameSelect, "Product Generic Name option", "Product Generic Name option",
//				"Product Generic Name option", "Product Generic Name");
//		sendKeys(ddProduchtextBox, "Enter valid Product Generic Name", testData.get("findProductGenericName").trim(),
//				"should be Enter valid Product Generic Name", "valid Product Generic Name", "Generic Name");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		wait.until(ExpectedConditions.elementToBeClickable(displayRecordproduct));
//		click3(displayRecordproduct, "selected product radio button", "selected product radio button",
//				"selected product radio button", "displayed product");
//		wait.until(ExpectedConditions.elementToBeClickable(btnAddProductWnidow));
//		click3(btnAddProductWnidow, "Add product button", "Add product button", "Add product button",
//				"Add product button");
//		scrollToViewElement(lblRemarks_Reason);
//		highLightElement(driver, lblRemarks_Reason, "lblRemarks_Reason", test);
//		highLightElement(driver, txtAreaRemarks, "txtAreaRemarks associate doc", test);
//		sendKeys(txtAreaRemarks, "Enter valid remaks", testData.get("revisionChangeDetails"),
//				"Should be enter Enter valid remaks", "valid remaks", "valid remaks");
		TimeUtil.mediumWait();
		scrollToViewElement(btnSubmitEsign);
		wait.until(ExpectedConditions.elementToBeClickable(btnSubmitEsign));
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();

//-----------------------------------------------------------------------------------------------------------		
		/*
		 * Associate Document Preparation Under Preparation Documents List(after
		 * Associate document Preparation request submit is there)
		 */

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForClickability(selectDisplay_Asso_DocUnderPreparation);
		click3(selectDisplay_Asso_DocUnderPreparation, "Associte document under preparation",
				"Associte document under preparation", "Associte document under preparation", "Associte document");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);

		TimeUtil.shortWait();

		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode reff document unique code", test);
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
		highLightElement(driver, lbl_txtDocTitle, "lbl_txtDocTitle reff document", test);
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title
		TimeUtil.shortWait();
		TimeUtil.shortWait();
////		waitForElementVisibile(txtRevisionChangeDetails);
//		sendKeys(txtRevisionChangeDetails, "Enter valid remaks", testData.get("revisionChangeDetails"),
//				"Should be enter Enter valid remaks", "valid remaks", "Revision change details");
		highLightElement(driver, lblDistributionDept, "Distribution Department", test);
		highLightElement(driver, val_DistributionDept, "val_DistributionDept", test);
		// highlight for Department Table
		scrollToViewElement(lblDepartment);
		highLightElement(driver, lblDepartment, "lblDepartment", test);
		highLightElement(driver, valDepartment, "valDepartment", test);
		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);
		highLightElement(driver, lbl_hyperLink_DocFormat, "label hyperLink_DocFormat", test);
		TimeUtil.shortWait();
//		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, lblformat_Pagesize.getText(), test);
//		waitForElementVisibile(format_Pagesize);
		highLightElement(driver, format_Pagesize, format_Pagesize.getText(), test);
		TimeUtil.shortWait();
		click3(hyperLink_DocFormat, "Click on hyperlink format", "Click on hyperlink format",
				"Click on hyperlink format", "hyperlink");
		TimeUtil.mediumWait();
		click3(btn_FormatPreviewClose, "close button for Link format", "close button for Link format",
				"close button for Link format", "close button");
		waitForElementVisibile(lbl_WorkFlow);
		highLightElement(driver, lbl_WorkFlow, "label WorkFlow", test);
		waitForElementVisibile(val_WorkFlow);
		highLightElement(driver, val_WorkFlow, "value WorkFlow", test);
		TimeUtil.shortWait();

//		// =========== Approver-1 assigned to flow======================
//		TimeUtil.mediumWait();
//		scrollToViewElement(button_Add_Approver_1Assigned);
//		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
//				"Add button Approver-1 Assigned", "Add button");
//		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);
//
//		waitForElementVisibile(rdoBtn_AssignToUserGroup);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUserGroup, "Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup",
//				"Radio button Assigned to UserGroup", "Radio button");
//		waitForElementVisibile(rdoBtn_AssignToUser);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUser, "Radio button Assigned to User", "Radio button Assigned to User",
//				"Radio button Assigned to User", "Radio button");
//		click3(add_ItemSingle_User, "Add item single User ", "Add item single User ", "Add item single User ",
//				"Add item single User ");
//		waitForElementVisibile(lblUserListHeadingSingleUser);
//		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
//		click3(global_searchIcon_UserList, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search this page Icon");
//		waitForElementVisibile(btn_Close_User_list);
//		highLightElement(driver, btn_Close_User_list, btn_Close_User_list.getText(), test);
//		// By role-------------------
//		highLightElement(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
//		waitForElementVisibile(lblSearchByWorkflowUser);
//		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserList, "Dropdown User List", "Dropdown User List", "Dropdown User List",
//				"Dropdown User List");
//		waitForElementVisibile(lblSearchByWorkflowUser);
//		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
//		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
//		sendKeys(txtBox_UserList, "Enter valid Role", testData.get("role") + "%", "Should be Enter valid User Role",
//				" valid User Role", "User Role");
//		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
//		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
//				"Radio button singleuser", "Radio button single user");
//		waitForElementVisibile(displayedRecord_1);
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		highLightElement(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
//		TimeUtil.shortWait();
//		// By Users--------------------------------------------
//		TimeUtil.shortWait();
//		waitForElementVisibile(lblSearchByWorkflowUser);
//		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserList, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"Drop Down User List");
//		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"User List");
//		sendKeys(txtBox_UserList, "Enter valid user", testData.get("users"), "Should be Enter valid user", "valid user",
//				"User List");
//		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		waitForClickability(rdo_Button_SelectUserSingle);
//		TimeUtil.shortWait();
//		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
//				"Radio button single user", "Radio button   single user");
//		waitForElementVisibile(displayedRecord_1);
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		click3(btn_AddSelected_UserSingle, "Add button for Single user", "Add button for Single user",
//				"Add button for Single user", "Add button");
//		highLightElement(driver, btn_Main_AddSelected_UserSingle, "btn_Main_AddSelected_UserSingle", test);
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		// Assign to user group---------------------------------------------------
//		waitForElementVisibile(rdoBtn_AssignToUserGroup);
//		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
//				"Radio button for assign user Group", "Radio button");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
//				"HyperLink");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
//				"Cancel button approval group", "Cancel button");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
//		// --------------------------------------------------------------------------

		// ==========================================

		highLightEle(driver, labelPreviousVersionDocument, "Previous Version Document Label", test);
		TimeUtil.shortWait();
		click2(viewHyperLinkPreviousVersionDoc, "Click on View hyperlink.",
				"<div><b>*</b> View hyperlink should be clicked."
						+ "<div><b>*</b> Document preview should be displayed.",
				"View hyperlink." + "<div><b>*</b> Document preview is displayed.", "View hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper Link MainDocument Preview Approval Audit",
				test);
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.shortWait();
		// scroll();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
//		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
//				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
//				"Main document change history hyperlink."
//						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
//				"Main document change history hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click4(buttonClosePreviousDocPreview, "<div><b>*</b> Document preview should be closed.",
				"<div><b>*</b> Document preview is closed.", "Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightEle(driver, labelChangeUploadedExternalDocument, "Change Upload External Document", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_Yes, "Yes Radio button", test);
		TimeUtil.shortWait();
		highLightEle(driver, labelChangeUploadedExternalDocumentAs_No, "No Radio button", test);
		TimeUtil.shortWait();
		click4(radioButtonChangeUploadedExternalDocumentAs_Yes,
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"Yes radio button of Change Upload External Document");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblExternalDocument);
		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);

		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externalFileUploadElement, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		scrollToViewElement(selectSourceDocumentfile);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(sourceFileUploadElement, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();

//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload10Pages"));
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		scrollToViewElement(lblSourceDocument);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
		scrollToViewElement(Btn_Preview);
		TimeUtil.shortWait();
		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
//		switchToBodyFrame(driver);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		// ========================Associate doc code and title save=============
		TimeUtil.mediumWait();
		WebElement reffUniCode = driver.findElement(By.xpath("//table[@id='ListTab']/descendant::tr[3]/child::td[1]"));
		highLightElement(driver, reffUniCode, "correction-Revision reff Unique Code capture", test);
		correction_RevisionReffUniqueCode = reffUniCode.getText().trim();
		System.out.println("Preparation Reg. Correction/Revision refference document Unique code capture- "
				+ correction_RevisionReffUniqueCode);
		TimeUtil.mediumWait();
		WebElement reffCodetitle = driver
				.findElement(By.xpath("//table[@id='ListTab']/descendant::tr[3]/child::td[3]"));
		highLightElement(driver, reffCodetitle, "correction-Revision reff capture", test);
		correction_RevisionReffDocTitle = reffCodetitle.getText().trim();
		System.out.println("Preparation Reg. Correction/Revision refference document Title capture- "
				+ correction_RevisionReffDocTitle);
		// =======================================================

		/*
		 * complete Audit trails for main and Associate document Elements for hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
		TimeUtil.mediumWait();
		waitForClickability(hyperLink_viewMainPrepration_Doc);
		click3(hyperLink_viewMainPrepration_Doc, "Complete audit trails for main document",
				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
				"‘Complete Audit Trails-Audit Trails’ screen displayed", " Associate document hyperlink");

		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);
		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);
		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);
		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);
		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
		scrollToViewElement(val_DocumentVersionType);
		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);
		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);
		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
		scrollToViewElement(val_UniqueCodeDefinition);
		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);
		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//		scrollToViewElement(lbl_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);
		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);
//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		if (lblInitiated_1.isDisplayed()) {
			highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
			highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
			highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
			highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
			highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
		}

		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);
		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);
		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);
		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);
//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		TimeUtil.shortWait();
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(lbl_PageSize);
		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
		highLightElement(driver, val_PageSize, "val_PageSize", test);
		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);
		scrollToViewElement(lbl_Format);
		highLightElement(driver, lbl_Format, "lbl_Format", test);
		// -Highlight
		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", "close button");
		TimeUtil.shortWait();

		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();

		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
		TimeUtil.shortWait();
		// Event section at preparation registration
		scrollToViewElement(lbl_FinalStatus_2);
		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_2, "label Events", test);

		scrollToViewElement(lblInitiated_2);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);

		TimeUtil.mediumWait();
		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "Back Button", test);
		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		/*
		 * Elements for hyperlink complete Audit Trails-- view For Reference doc
		 */
		TimeUtil.mediumWait();
		click3(hyperLink_view_ReffPrepration_Doc, "Complete audit trails forassociate document",
				"‘Complete Audit Trails-Audit Trails’ screen should be displayed.",
				"‘Complete Audit Trails-Audit Trails’ screen displayed", "hyperlink");
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);

		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);

		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);

		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);

//		scrollToViewElement(lbl_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		scrollToViewElement(lbl_Remark_sReason_s);
//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

//		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
//		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
//		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
//		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
//		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);

		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);

		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);

		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);

		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", " close button");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		scrollUpPage(driver);
		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(backButton, "Back Button", "Back Button", "Back Button", "Back Button");
		TimeUtil.shortWait();
//		waitForElementVisibile(backButton);
//		highLightElement(driver, backButton, "backButton", test);
		doubleClick(driver, backButton, "backButton");
//--------------------------------------------------------------------------------------------------------

		click3(btnPreview_Document, "Preview document button", "‘Preview’ of the document display with changes made.",
				"‘Preview’ of the document displayed with changes made.", "Documnet preview");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.mediumWait();
		click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
				"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		TimeUtil.shortWait(); // document view audit
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
	}

//-------------------------------------------------------------------------------------------
	/*
	 * document preparation approval for New, revision and Document correcton with
	 * audit trails
	 */
	public void Doc_310PrepRegistration_ApprovalAuditTrails(HashMap<String, String> testData) throws Throwable {

		TimeUtil.mediumWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();
		TimeUtil.shortWait();

		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
			}
			// =============================================
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText(), test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
			}
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		// -------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title'Menu", "'Doc. Title'Menu", "'Doc. Title'Menu", "Doc. Title");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxDescription, "Search with valid‘Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					"Should be search with valid ‘Doc. Title'", "‘Doc. Title' and getting required record",
					"Doc. Title");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxDescription, "Search with valid‘Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
					"Should be search with valid ‘Doc. Title'", "‘Doc. Title' and getting required record",
					"Doc. Title");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxDescription, "Search with valid‘Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
					"Should be search with valid ‘Doc. Title'", "‘Doc. Title' and getting required record",
					"Doc. Title");
			;
			TimeUtil.shortWait();
		}
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			TimeUtil.shortWait();
		}
		TimeUtil.shortWait();
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());

		// Return Page element
//		waitForElementVisibile(lblApprovalPageHeading);
		highLightElement(driver, lblApprovalPageHeading, "lblApprovalPageHeading", test);
		waitForElementVisibile(lblApprovalPage_SubHeading);
		highLightElement(driver, lblApprovalPage_SubHeading, "lblApprovalPage_SubHeading", test);

		// Next Page
		highLightElement(driver, rowDocumentPreparation2, "rowDocumentPreparation2", test);
		highLightElement(driver, rowDocumentPreparation, "rowDocumentPreparation", test);

		/*
		 * complete Audit trails for main and Associate document Elements with hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
		TimeUtil.mediumWait();
		waitForElementVisibile(hyperLink_Approval_CompleteAT_MainDoc);
		click3(hyperLink_Approval_CompleteAT_MainDoc,
				"Click ‘View’ hyperlink under‘Complete Audit Trails’ column of ‘Main Document’.",
				"'Audit Trails’and screen should be displayed.<div><b>*</b> the ‘No. of Approvals Required’ should be read as ‘1’ and ‘No. of Approvals Completed’ should be read as ‘0’.",
				" Audit Trails’and screen is displayed.<div><b>*</b>, the ‘No. of Approvals Required’ is read as ‘1’ and ‘No. of Approvals Completed’ is read as ‘0’.",
				"View hyperlink");
		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
		scrollToViewElement(val_DocumentVersionType);
		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);

		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
		scrollToViewElement(lbl_DocumentBaseCode);
		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//		scrollToViewElement(val_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		if (lblInitiated_1.isDisplayed()) {
			highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
			highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
			highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
			highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
			highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
		}
//		if (lblReturned_1.isDisplayed()) {
//			highLightElement(driver, lblReturned_1, "lblInitiated_1", test);
//			highLightElement(driver, val_Returned_User_1, "val_Returned_User_1 skumar4", test);
//			highLightElement(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
//			highLightElement(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
//			highLightElement(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);
//
//		}
//		if (lblRe_Initiation_1.isDisplayed()) {
//			highLightElement(driver, lblRe_Initiation_1, "lblRe_Initiation_1", test);
//			highLightElement(driver, val_Re_Initiation_User_1, "val_Re_Initiation_User_1", test);
//			highLightElement(driver, val_Re_Initiation_Date_1, "val_Re_Initiation_Date_1", test);
//			highLightElement(driver, lblRemarks_Re_Initiation_1, "lblRemarks_Re_Initiation_1", test);
//			highLightElement(driver, val_Re_Initiation_Remarks_1, "val_Re_Initiation_Remarks_1", test);
//		}
		if (lblApproved_1.isDisplayed()) {
			highLightElement(driver, lblApproved_1, "lblApproved_1", test);
			highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
			highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
			highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
			highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);
		}

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);

		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
		scrollToViewElement(lbl_Department_InAT_Table);
		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		scrollToViewElement(val_NoOfCopies_InAT_Table);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);

		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		TimeUtil.shortWait();
		// Table Margins
		scrollToViewElement(marginTop);
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();

		scrollToViewElement(lbl_PageSize);
		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
		highLightElement(driver, val_PageSize, "val_PageSize", test);

		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);

//		scrollToViewElement(lbl_Format);
//		highLightElement(driver, lbl_Format, "lbl_Format", test);
		// -Highlight
		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format should be clicked", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked",
				"Format preview close button", "close button");
		TimeUtil.mediumWait();
		scrollToViewElement(link_ExternalDocument);
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document should be clicked and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document should be clicked",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
		TimeUtil.shortWait();
		// Event section at preparation registration

		scrollToViewElement(lbl_FinalStatus_2);
		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_2, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);

		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
		 */
		TimeUtil.mediumWait();
//		waitForElementVisibile(hyperLink_Approval_CompleteAT_ReffDoc);
		click3(hyperLink_Approval_CompleteAT_ReffDoc,
				"Click ‘View’ hyperlink under‘Complete Audit Trails’ column of ‘Associate Document’.",
				"'Audit Trails’ should be clicked and screen should be displayed.<div><b>*</b> the ‘No. of Approvals Required’ should be read as ‘1’ and ‘No. of Approvals Completed’ should be read as ‘0’.",
				" Audit Trails’and screen is displayed.<div><b>*</b>, the ‘No. of Approvals Required’ is read as ‘1’ and ‘No. of Approvals Completed’ is read as ‘0’.",
				"View hyperlink");
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);

		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
		scrollToViewElement(lbl_UniqueCodeDefinition);
		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);

		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//		scrollToViewElement(lbl_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

//		scrollToViewElement(lblInitiated_1);
//		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
//		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
//		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
//		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
//		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
		scrollToViewElement(val_DistributionDepartments);
		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);

		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		scrollToViewElement(lbl_NoOfCopies_InAT_Table);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
		scrollToViewElement(lbl_AllowToView_InAT_Table);
		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);

		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format should be clicked.", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked.",
				"Format preview close button", "close button");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document should be clicked. and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "Close External Document",
				"Close External Document should be clicked.", "Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		scrollUpPage(driver);
		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(lblInitiated_2);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.shortWait();
		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
//------------------------------------------------------------------------------------------------------------------------
//------------------------------------------------------------------------------------------------------------
		TimeUtil.mediumWait();
		click3(link_MainDocViewReviewComment_td7, "click ‘View/Comment’ hyperlink under ‘Review Comments’ column.",
				"‘Preview’ window of the uploaded ‘Main and Associated Documents’ should be displayed with its ‘Change History’ documents.",
				"‘Preview’ window of the uploaded ‘Main and Associated Documents’ is displayed with its ‘Change History’ documents.",
				"review/comment link");
		TimeUtil.longwait();
		driver.switchTo().frame(0);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b> "
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click(hyperLinkAssociatePreviewApprovalAuditAssociate, "Associate document preview hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
				"Associate document change history preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btn_Close_ReviewComments_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		// --------------------------------------------------------------------------------------------------------------
		// Highlighted element in review/comment pop-up
		TimeUtil.mediumWait();
		waitForElementVisibile(linkReviewComment_S);
		TimeUtil.shortWait();
		click3(linkReviewComment_S, "‘View Review Comment(s)’ hyperlink.",
				"‘Review Comments TrackSheet’ should be clicked and screen should be opened.</div><div><b>*</b> Drop down should be available to select the respected cycles with ‘Cycle No:(All Cycles, Cycle 0, …)’ as heading.<div><b>*</b>‘Export To Excel’ option should be available to export the comments",
				"‘Review Comments TrackSheet’and screen is opened.", "Review/Comments hyperlink");
		driver.switchTo().frame(1);
		highLightElement(driver, heading_ReviewComment_TrackSheet, "heading_ReviewComment_TrackSheet", test);
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number should be clicked.",
				"drop down Cycle Number", "Cycle Number");
		click3(ddAllCycles, "drop down option 'all cycles'", "drop down option 'all cycles' should be clicked.",
				"drop down option 'all cycles'", "All cycles");
		TimeUtil.shortWait();
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number should be clicked.",
				"drop down Cycle Number", "Cycle Number");
		click3(ddCycle0, "drop down option 'zero cycle'", "drop down option 'zero cycle' should be clicked.",
				"drop down option 'zero cycle'", "zero cycle");
		TimeUtil.shortWait();
		highLightElement(driver, lblMainDocTitle, "lblMainDocTitle", test);
		highLightElement(driver, lblDocument_UniqueCode, "lblDocument_UniqueCode", test);
		highLightElement(driver, valDocument_UniqueCode, "valDocument_UniqueCode", test);
		highLightElement(driver, lblDocument_Title, "lblDocument_Title", test);
		highLightElement(driver, valDocument_Title, "valDocument_Title", test);
		highLightElement(driver, lblassociateDocument, "lblassociateDocument", test);
		highLightElement(driver, lblDocument_UniqueCode_Associate, "lblDocument_UniqueCode_Associate", test);
		highLightElement(driver, valDocument_UniqueCode_Associate, "valDocument_UniqueCode_Associate", test);
		highLightElement(driver, lblDocument_Title_Associate, "lblDocument_Title_Associate", test);
		highLightElement(driver, valDocument_Title_Associate, "valDocument_Title_Associate", test);
		TimeUtil.shortWait();
		scrollToViewElement(btnExportToExcel);
		highLightElement(driver, btnExportToExcel, "btnExportToExcel", test);
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btn_CloseViewReviewComment, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// driver.switchTo().frame(0);
//		waitForElementVisibile(labelDecision);
//		highLightElement(driver, labelDecision, "labelDecision", test);
		highLightElement(driver, labelbtnReturn, "labelbtnReturn", test);
		click3(rdobtnReturn, CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonReturn_Str.getValue(), CommonStrings.RadioButtonReturn_Str.getValue());
		highLightElement(driver, labelbtnApprove, "labelbtnApprove", test);
		click3(rdobtnApprove, CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonApproval_Str.getValue(), CommonStrings.RadioButtonApproval_Str.getValue());
		highLightElement(driver, labelRemarks_Reason, "labelRemarks_Reason", test);
		sendKeys(txtAreaRemarks, "enter remarks for Approval stage", testData.get("remarks"),
				"should be enter remarks for Approval stage", "enter remarks for Approval stage", "remarks");
		TimeUtil.shortWait();
		click3(linkRemarksAdd_Standard_Reasons, "add hyperlink for standard remarks/reasons",
				"add hyperlink for standard remarks/reasons should be clicked.",
				"add hyperlink for standard remarks/reasons", "add hyperlink");
		waitForElementVisibile(lblRemarks_ReasonHeading);
		highLightElement(driver, lblRemarks_ReasonHeading, "lblRemarks_ReasonHeading in standard remarks", test);
		click3(button_StandardReason_SearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		sendKeys(InputField_StandardReason, "Enter valid standard remarks/reasons", "Approved",
				"Should be Enter valid standard remarks/reasons", "Should be Enter valid standard remarks/reasons",
				"input field remarks reasons");
		TimeUtil.shortWait();
//		waitForElementVisibile(lblRemarks_Reason_SubHeading);
//		highLightElement(driver, lblRemarks_Reason_SubHeading, "lblRemarks_Reason_SubHeading in standard remarks",
//				test);
		TimeUtil.shortWait();
		click3(radioButton_Approved_Reason, "radio button 'Approved' option",
				"radio button 'Approved' option should be clicked.", "radio button 'Approved' option",
				"approved button");
		click3(buttonAdd_Approved_Reason, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue(), CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue());
		TimeUtil.shortWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));// epiqpwd
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// ====================================================================
		// -Approval page Audit Trails with Main and Associate document
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), CommonStrings.DocsIqIcon_DSC.getValue());
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsDocPreparation, CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AR.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue());
		switchToBodyFrame(driver);
		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
		TimeUtil.shortWait();
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu should be clicked.",
				"'Doc. Unique Code'Menu", "‘Doc. Unique Code'");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "Search with valid ‘Doc. Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"Should be  with valid ‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
			TimeUtil.shortWait();
		}
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		// ----------------------------------------------------------
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
//		waitForElementVisibile(headingDocument_PreparationAuditTrails);
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);
		TimeUtil.shortWait();
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
			verifyExactCaption(val_Unique_CodeAT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"uniqueCodeValue");

			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
			verifyExactCaption(val_Document_TitleAT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode, "docTitle");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			verifyExactCaption(val_Unique_CodeAT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode, "uniqueCodeValue");

			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
			verifyExactCaption(val_Document_TitleAT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
					"docTitle");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			verifyExactCaption(val_Unique_CodeAT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode, "uniqueCodeValue");

			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
			verifyExactCaption(val_Document_TitleAT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
					"docTitle");
			TimeUtil.shortWait();
		}
		highLightElement(driver, lbl_ChangeControlNumber, "lbl_ChangeControlNumber", test);
		verifyExactCaption(val_ChangeControlNumber, valChangeControlNumber, valChangeControlNumber);

//		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
//		verifyExactCaption(val_Unique_CodeAT,
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode.trim() + N, "uniqueCodeValue");
//
//		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//		verifyExactCaption(val_Document_TitleAT,
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode, "docTitle");

//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		scrollToViewElement(margin_Left);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		scrollToViewElement(val_PageSizeAT);
		highLightElement(driver, lbl_PageSizeAT, "lbl_PageSizeAT", test);
		verifyExactCaption(val_PageSizeAT, testData.get("sizeOfPage"), testData.get("sizeOfPage"));// Page Size

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		highLightElement(driver, lbl_Approver_1AssignedTo, "lbl_Revision_Change_DetailsAT", test);
		verifyExactCaption(Val_Approver_1AssignedTo, ValApprover_1_AssignedTo, valChangeControlNumber);

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("format"), testData.get("format")); // Format Hyper link
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", "close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
		waitForElementVisibile(link_ExternalDocument);
		click(link_ExternalDocument, "link_ExternalDocument");

		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, Constants.DOCUMENT_WRITER_TASKeSIGNED_BY,
				Constants.DOCUMENT_WRITER_TASKeSIGNED_BY);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
				Constants.NoOF_APPROVALS_COMPLETEDAS1);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
		// Audit Trails for Associate Doc ------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(displayedRecord_AssoDoc, "displayed record for associte document",
				"displayed record for associte document", "displayed record for associte document",
				" displayed record");
		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
			verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);// associate doc unique code

			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
			verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);// associate doc title
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			verifyExactCaption(val_Unique_CodeAT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffUniqueCode.trim(),
					"uniqueCodeValue");

			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
			verifyExactCaption(val_Document_TitleAT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
					"docTitle");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			verifyExactCaption(val_Unique_CodeAT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffUniqueCode.trim(),
					"uniqueCodeValue");

			highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
			verifyExactCaption(val_Document_TitleAT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
					"docTitle");
			TimeUtil.shortWait();
		}

//		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
//		verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);// associate doc unique code
//
//		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//		verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);// associate doc title

		highLightElement(driver, lbl_ChangeControlNumber, "lbl_ChangeControlNumber", test);
		verifyExactCaption(val_ChangeControlNumber, valChangeControlNumber, valChangeControlNumber);

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		highLightElement(driver, lbl_Approver_1AssignedTo, "lbl_Revision_Change_DetailsAT", test);
		verifyExactCaption(Val_Approver_1AssignedTo, ValApprover_1_AssignedTo, valChangeControlNumber);

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("associateFormat"), testData.get("associateFormat")); // Format
																													// Hyper
																													// link

		click3(linkFormat, "link format preview", "link format preview", "link format preview", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, Constants.DOCUMENT_WRITER_TASKeSIGNED_BY,
				Constants.DOCUMENT_WRITER_TASKeSIGNED_BY);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
				Constants.NoOF_APPROVALS_COMPLETEDAS1);
		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// ---------------------------------------------------------------------

	}

	/*
	 * Method for Document preparation registration return with Audit trails
	 * Validation.
	 * 
	 */
	public void Document320PrepRegistrationReturn_AuditTrails(HashMap<String, String> testData) {

		TimeUtil.mediumWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks Menu");
		TimeUtil.shortWait();
//		click(btnSearchIcon, "btnSearchIcon");
//		TimeUtil.shortWait();
//		highLightElement(driver, globalSearch_Area, "globalSearch_Area", test);
//		click(btnAdvanceSearch, "advance Search doc btn");
//		// TimeUtil.shortWait();
//		click(btnAdvanceSearch, "advance Search doc btn");
//		click(btnTotal_Records_Count, "btnTotal_Records_Count");
//		click(btnCloseTotal_RecordsCount, "btnCloseTotal_RecordsCount");
//		click(btnTotal_Records_Count, "btnTotal_Records_Count");
//		click(btnCloseTotal_RecordsCount, "btnCloseTotal_RecordsCount");
//		// method
//		jsClick(btnAdvanceSearch, "advance Search doc btn");
//		click(searchArea, "searchAreanew");
//		click(searchBox, "searchBox");
//		Ele = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
//		jse1.executeScript("arguments[0].value='Top 250 Records';", Ele);
//		click(ddSelect_Top250Records, " Select from drop Down 250Records");
//		click(btnApply, "btnApply");
//		click(btnTotal_Records_Count, "btnTotal_Records_Count");
//		click(btnCloseTotal_RecordsCount, "btnCloseTotal_RecordsCount");

//		// ---Select By Dropdown advance search button Document Title----------------
//		click(searchArea, "searchAreanew");
//		click(searchBox, "searchBox");
//		Ele = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
//		jse1.executeScript("arguments[0].value='Doc. Title';", Ele);
//		click(ddSelect_Doc_Title, " Select from drop Down Document_Title");
//		sendText(txtBoxDescription, docTitle, "SOP31-001");
//		click(btnApply, "btnApply");
//		click(btnTotal_Records_Count, "btnTotal_Records_Count");
//		click(btnCloseTotal_RecordsCount, "btnCloseTotal_RecordsCount");
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		// ---Select By Dropdown advance search button Initiated_Between----------------
//		click(searchArea, "searchAreanew");
//		click(searchBox, "searchBox");
//		Ele = driver.findElement(By.xpath("//input[@class='select2-search__field']"));
//		jse1.executeScript("arguments[0].value='Initiated Between';", Ele);
//		click(ddSelect_Initiated_Between, " Select from drop Down Initiated_Between");
//		click(btnCalendar_Icon, "btnCalendar_Icon");
//		selectDateInitiatedBtwn(btnApply_Calendar_Date);
//
//		click(btnApply, "btnApply");
//		// sendText(txtBoxDescription, documentUniqueCodeval, "SOP31-001");
//		click(btnTotal_Records_Count, "btnTotal_Records_Count");
//		click(btnCloseTotal_RecordsCount, "btnCloseTotal_RecordsCount");
		// highLightElement(driver, displayedRecord_1, test);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");

//		testData.get("uniqueCodeValue").trim()

		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());

		// Return Page element
//		waitForElementVisibile(lblApprovalPageHeading);
		highLightElement(driver, lblApprovalPageHeading, "lblApprovalPageHeading", test);
		waitForElementVisibile(lblApprovalPage_SubHeading);
		highLightElement(driver, lblApprovalPage_SubHeading, "lblApprovalPage_SubHeading", test);

		// Next Page
		highLightElement(driver, rowDocumentPreparation2, "rowDocumentPreparation2", test);
		highLightElement(driver, rowDocumentPreparation, "rowDocumentPreparation", test);
		// waitForElementVisibile(btn_View_CompleteAuditTrails_Main_Doc);
//------------------------------------------------------------------------------------------------
//		click(btn_View_CompleteAuditTrails_Main_Doc, "btn_View_CompleteAuditTrails_Main_Document ");
//		TimeUtil.shortWait();
//		// scrollDown(50);
//		jse1.executeScript("arguments[0].scrollIntoView();", linkFormat);
//		TimeUtil.shortWait();
//		click(linkFormat, "linkFormat");// click on format link
//		TimeUtil.shortWait();
//		// driver.switchTo().parentFrame();
//		click(btnFormatPreviewClose, "close format link");
//		TimeUtil.shortWait();
//		click(link_ExternalDocument, "click on external Document");
//		// TimeUtil.shortWait();
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click(hyperLinkInsideMainDocPreviewApprovalAudit, "hyperLinkMainDocPreviewApprovalAudit");
//		TimeUtil.shortWait();
//		scrollUpUsingRobot();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click(hyperLink_ChangeHistoryPreviewApprovalAudit, "hyperLinkChangeHistoryPreviewApprovalAudit");
//		TimeUtil.shortWait();
//		scrollUpUsingRobot();
//		driver.switchTo().parentFrame();
//		TimeUtil.mediumWait();
//		jsClick(btnPreview_CloseExternalDocument, "btnPreview_CloseExternalDocument");
//		TimeUtil.shortWait();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		WebElement ele = driver.findElement(By.xpath("//a[@class='back-button audit-back-button']"));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele);
//		highLightElement(driver, ele, "ele", test);
//		doubleclick(ele, "ele");
//		// elements for Associate Document
//		click(btn_View_CompleteAuditTrails_Asso_Doc, "btn_View_CompleteAuditTrails_Asso_Doc");// click on associate
//		TimeUtil.shortWait();
//		waitForElementVisibile(linkFormat);
//		TimeUtil.shortWait();
//		jse1.executeScript("arguments[0].scrollIntoView();", linkFormat);
//		TimeUtil.shortWait();
//		click(linkFormat, "click on format link");
//		TimeUtil.shortWait();
//		click(btnFormatPreviewClose, " close format link");
//		TimeUtil.shortWait();
//		click(link_ExternalDocument, "click on external Document");
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click(hyperLinkInsideMainDocPreviewApprovalAudit, "hyperLinkMainDocPreviewApprovalAudit");
//		TimeUtil.shortWait();
//		scrollUpUsingRobot();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click(hyperLink_ChangeHistoryPreviewApprovalAudit, "hyperLinkChangeHistoryPreviewApprovalAudit");
//		TimeUtil.shortWait();
//		scrollUpUsingRobot();
//		driver.switchTo().parentFrame();
//		TimeUtil.mediumWait();
//		jsClick(btnPreview_CloseExternalDocument, "btnPreview_CloseExternalDocument");// close External Document
//		TimeUtil.shortWait();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		scrollToViewElement(ele);
//		ele = driver.findElement(By.xpath("//a[@class='back-button audit-back-button']"));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele);
//		highLightElement(driver, ele, "ele", test);
//		waitForElementVisibile(ele);
//		jsClick(ele, "ele");
//		doubleclick(ele, "ele");

//--------------------------------------------------------------------------------------------------------------		
//		click(link_MainDocViewReviewComment_td7, "link_MainDocViewReviewComment_td7");
//		TimeUtil.mediumWait();
//		// driver.switchTo().parentFrame();
//		driver.switchTo().frame(0);
//		click(hyperLink_ChangeHistoryPreviewApprovalAudit, "hyperLink_ChangeHistoryPreviewApprovalAudit");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		click(hyperLinkAssociatePreviewApprovalAudit, "hyperLinkAssociatePreviewApprovalAudit");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		// driver.switchTo().parentFrame();
//		// driver.switchTo().frame(0);
//		click(hyperLinkAssociatePreviewApprovalAuditAssociate, "hyperLinkAssociatePreviewApprovalAuditAssociate");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		 //driver.switchTo().parentFrame();
//		// driver.switchTo().frame(0);
//		 TimeUtil.shortWait();
//		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
//				"hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate");
////		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		driver.switchTo().parentFrame();
////		driver.switchTo().frame(0);
//		TimeUtil.shortWait();	
//		jsClick(btn_Close_ReviewCommentsMain_Doc, "btn_Close_ReviewCommentsMain_Doc");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//--------------------------------------------------------------------------------------------------------------
		// Highlighted element in review/comment pop-up
		waitForElementVisibile(linkReviewComment_S);
		TimeUtil.shortWait();
		click3(linkReviewComment_S, "‘View Review Comment(s)’ hyperlink.",
				"‘Review Comments TrackSheet’and screen should be opened.</div><div><b>*</b> Drop down should be available to select the respected cycles with ‘Cycle No:(All Cycles, Cycle 0, …)’ as heading.<div><b>*</b>‘Export To Excel’ option should be available to export the comments",
				"‘Review Comments TrackSheet’and screen is opened.", "Review/Comments hyperlink");
		driver.switchTo().frame(1);
		highLightElement(driver, heading_ReviewComment_TrackSheet, "heading_ReviewComment_TrackSheet", test);
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number", "drop down Cycle Number",
				"Cycle Number");
		click3(ddAllCycles, "drop down option 'all cycles'", "drop down option 'all cycles'",
				"drop down option 'all cycles'", "All cycles");
		TimeUtil.shortWait();
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number", "drop down Cycle Number",
				"Cycle Number");
		click3(ddCycle0, "drop down option 'zero cycle'", "drop down option 'zero cycle'",
				"drop down option 'zero cycle'", "zero cycle");
		TimeUtil.shortWait();
		highLightElement(driver, lblMainDocTitle, "lblMainDocTitle", test);
		highLightElement(driver, lblDocument_UniqueCode, "lblDocument_UniqueCode", test);
		highLightElement(driver, valDocument_UniqueCode, "valDocument_UniqueCode", test);
		highLightElement(driver, lblDocument_Title, "lblDocument_Title", test);
		highLightElement(driver, valDocument_Title, "valDocument_Title", test);
		highLightElement(driver, lblassociateDocument, "lblassociateDocument", test);
		highLightElement(driver, lblDocument_UniqueCode_Associate, "lblDocument_UniqueCode_Associate", test);
		highLightElement(driver, valDocument_UniqueCode_Associate, "valDocument_UniqueCode_Associate", test);
		highLightElement(driver, lblDocument_Title_Associate, "lblDocument_Title_Associate", test);
		highLightElement(driver, valDocument_Title_Associate, "valDocument_Title_Associate", test);
		TimeUtil.shortWait();
		scrollToViewElement(btnExportToExcel);
		highLightElement(driver, btnExportToExcel, "btnExportToExcel", test);
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btn_CloseViewReviewComment, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// driver.switchTo().frame(0);

//		waitForElementVisibile(labelDecision);
//		highLightElement(driver, labelDecision, "labelDecision", test);
//		highLightElement(driver, labelbtnApprove, "labelbtnApprove", test);
		click3(rdobtnApprove, CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue(), CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue());
//		highLightElement(driver, labelbtnReturn, "labelbtnReturn", test);
		click3(rdobtnReturn, CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue(), CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue());
//		highLightElement(driver, labelRemarks_Reason, "labelRemarks_Reason", test);
		sendKeys(txtAreaRemarks, "Enter remarks at the Under prepration approval page", testData.get("remarks"),
				"Should be Enter remarks at the Under prepration approval page",
				"remarks at the Under prepration approval page", "Remarks");
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Approverpwd_SSD"));
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		// -Retrun page Audit Trails with main and associate document
		// ----Main Document------------------------------------------
//		switchToDefaultContent(driver);
//		TimeUtil.mediumWait();
//		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
//				CommonStrings.DocsIqIcon_AR.getValue(), CommonStrings.DocsIqIcon_DSC.getValue());
//		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
//				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
//				"Document managerMenu");
//		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
//				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
//				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
//				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
//		click3(auditTrailsDocPreparation, CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue(),
//				CommonStrings.AuditTrailsDocumentPrepration_AC.getValue(),
//				CommonStrings.AuditTrailsDocumentPrepration_AR.getValue(),
//				CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue());
//		switchToBodyFrame(driver);
////		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
//		TimeUtil.shortWait();
//		// ----------------------------------------------------------------------------
//		click3(searchArea, "Dropdown Selection button", "Dropdown Selection button", "Dropdown Selection button",
//				"Selection button");
//		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
//				"Unique Code");
//		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'", testData.get("uniqueCodeValue").trim(),
//				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", " Doc.Unique Code");
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Records count");
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(), "Close button");
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		TimeUtil.shortWait();
//		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
//				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
//				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
//		// Change to ChildFrame.
//		// ----------------------------------------------------------
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		waitForElementVisibile(headingDocument_PreparationAuditTrails);
//		highLightElement(driver, headingDocument_PreparationAuditTrails,
//				" Main Heading Audit trails Document_Preparation", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
//		verifyExactCaption(val_Unique_CodeAT, testData.get("uniqueCodeValue").trim(), testData.get("uniqueCodeValue"));
//
//		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//		verifyExactCaption(val_Document_TitleAT, testData.get("docTitle").trim(), testData.get("docTitle").trim());
//
//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails").trim(),
//				testData.get("revisionChangeDetails").trim());
//
//		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
//		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment").trim(),
//				testData.get("distributionDepartment").trim());
//
//		scrollToViewElement(departmentTableVal1);
//		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
//		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
//		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
//		// Table Margins
//		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
//		highLightElement(driver, marginTop, "marginTop", test);
//		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
//		highLightElement(driver, marginBottom, "marginBottom", test);
//		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
//		highLightElement(driver, margin_Left, "margin_Left", test);
//		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
//		highLightElement(driver, marginRight, "marginRight", test);
//		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
//		TimeUtil.shortWait();
//		scrollToViewElement(margin_HeaderFromTop);
//		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
//		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
//		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
//		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
//
//		highLightElement(driver, lbl_PageSizeAT, "lbl_PageSizeAT", test);
//		verifyExactCaption(val_PageSizeAT, testData.get("sizeOfPage").trim(), testData.get("sizeOfPage"));// Page Size
//
//		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
//		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow
//
//		scrollToViewElement(lbl_formatAT);
//		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
//		verifyExactCaption(hyperlink_formatAT, testData.get("format"), testData.get("format")); // Format Hyper link
//		click3(linkFormat, CommonStrings.LinkFormat_DSC.getValue(), CommonStrings.LinkFormat_AC.getValue(),
//				CommonStrings.LinkFormat_AR.getValue(), CommonStrings.LinkFormat_DSC.getValue());
//		TimeUtil.shortWait();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		click3(btnFormatPreviewClose, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
////		driver.switchTo().defaultContent();
////		switchToBodyFrame(driver);
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
//		waitForElementVisibile(link_ExternalDocument);
//		click3(link_ExternalDocument, CommonStrings.ExternalDocumentLink_DSC.getValue(),
//				CommonStrings.ExternalDocumentLink_AC.getValue(), CommonStrings.ExternalDocumentLink_AR.getValue(),
//				CommonStrings.ExternalDocumentLink_DSC.getValue());
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		TimeUtil.longwait();
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//		TimeUtil.longwait();
//		TimeUtil.shortertWait();
//		scrollDownMethodUsingFor100MB();
//		scrollUpMethodUsingFor100MB();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor100MB();
//		scrollUpMethodUsingFor100MB();
////		TimeUtil.shortWait();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		click3(btn_Close_ReviewCommentsMain_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
//		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, Constants.DOCUMENT_WRITER_TASKeSIGNED_BY,
//				Constants.DOCUMENT_WRITER_TASKeSIGNED_BY);// user name
//		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
////		Currentdate = getCurrentDate("DD-MMM-YYYY");;
//		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
//		TimeUtil.shortWait();
//		// -----------------------------------------------------------------
//		// driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);
//
//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);
//
//		auditTrailReturned(lblReturned_1, val_Returned_User_1, val_Returned_Date_1, lblRemarks_Returned_1,
//				val_Returned_Remarks_1);
//
//		TimeUtil.shortWait();
//		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
//				Constants.NoOF_APPROVALS_REQUIREDAS1);
//		TimeUtil.shortWait();
//		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
//				Constants.NoOF_APPROVALS_COMPLETEDAS0);
//		scrollToViewElement(btnClose_AuditTrails);
//		highlightElement(driver, btnClose_AuditTrails);
//		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
//				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
//				CommonStrings.AuditTrailsCloseButtonString.getValue());
//		// Audit Trails for Associate Doc ------------------------------
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		click3(displayedRecord_AssoDoc, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		// validation elements
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, headingDocument_PreparationAuditTrails,
//				" Main Heading Audit trails Document_Preparation", test);
//
//		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
//		verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);// associate doc unique code
//
//		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
//		verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);// associate doc title
//
//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));
//
//		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
//		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
//				testData.get("distributionDepartment"));
//
//		scrollToViewElement(departmentTableVal1);
//		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
//		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
//		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
//
//		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
//		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow
//
//		scrollToViewElement(lbl_formatAT);
//		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
//		verifyExactCaption(hyperlink_formatAT, testData.get("associateFormat"), testData.get("associateFormat")); // Format
//																													// Hyper
//																													// link
//		click3(linkFormat, CommonStrings.LinkFormat_DSC.getValue(), CommonStrings.LinkFormat_AC.getValue(),
//				CommonStrings.LinkFormat_AR.getValue(), CommonStrings.LinkFormat_DSC.getValue());
//
//		TimeUtil.shortWait();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		click3(btnFormatPreviewClose, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
////		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
//		click3(link_ExternalDocument, CommonStrings.ExternalDocumentLink_DSC.getValue(),
//				CommonStrings.ExternalDocumentLink_AC.getValue(), CommonStrings.ExternalDocumentLink_AR.getValue(),
//				CommonStrings.ExternalDocumentLink_DSC.getValue());
//		TimeUtil.longwait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
//				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
//				"Main Docuemnt preview");
//		TimeUtil.longwait();
//		TimeUtil.shortertWait();
//		scrollDownMethodUsingFor100MB();
//		scrollUpMethodUsingFor100MB();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview should appeared",
//				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
//						+ "change history document Preview is appeared",
//				"change history docuemnt preview");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor100MB();
//		scrollUpMethodUsingFor100MB();
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		click3(btn_Close_ReviewCommentsMain_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
//				CommonStrings.ClosePreviewButton_Str.getValue());
////		click(btn_Close_ReviewCommentsMain_Doc, "btn_Close_ReviewCommentsMain_Doc");
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
//		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, Constants.DOCUMENT_WRITER_TASKeSIGNED_BY,
//				Constants.DOCUMENT_WRITER_TASKeSIGNED_BY);// user name
//		highLightElement(driver, val_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
////		Currentdate = getCurrentDate("MM/DD/YYYY");
//		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
//		TimeUtil.shortWait();
//		// -----------------------------------------------------------------
//		// driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);
//
//		scrollToViewElement(lblInitiated_1);
//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);
//		TimeUtil.shortWait();
//
//		auditTrailReturned(lblReturned_1, val_Returned_User_1, val_Returned_Date_1, lblRemarks_Returned_1,
//				val_Returned_Remarks_1);
//		TimeUtil.shortWait();
//		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
//				Constants.NoOF_APPROVALS_REQUIREDAS1);
//		TimeUtil.shortWait();
//		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
//				Constants.NoOF_APPROVALS_COMPLETEDAS0);
//		TimeUtil.shortWait();
//		scrollToViewElement(btnClose_AuditTrails);
//		highlightElement(driver, btnClose_AuditTrails);
//		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
//				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
//				CommonStrings.AuditTrailsCloseButtonString.getValue());
//		// -----------------------------------------------------------------------------
//		// to check return doc is available or approver level or not-----------
//		switchToDefaultContent(driver);
//		TimeUtil.mediumWait();
//		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
//				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
//		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
//				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
//				"Document managerMenu");
//
//		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
//				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
//				"Transaction Menu");
//
//		TimeUtil.shortWait();
//		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
//				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");
//
//		switchToBodyFrame(driver);
//		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
//				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
//				"Document Tasksmenu");
//		TimeUtil.shortWait();
//		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
//
//		// Search by unique code
//
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
//				"‘Doc. Unique Code'");
//		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'", testData.get("uniqueCodeValue").trim(),
//				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
//		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		TimeUtil.shortWait();
//		MyDocTasksListTabNames();

	}

	/*
	 * Method for Document preparation registration Re-initiation for with approval
	 * Audit trails Validation
	 * 
	 */

	public void DoccumentEditingAt320PrepRegistrationRe_Iniation_AuditTrails(HashMap<String, String> testData)
			throws Throwable {

		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue()
				+ "<div><b>*</b> The re-initiated document should be displayed with ‘Status’ as ‘Under Preparation Request Re-Initiation'",
				CommonStrings.MyTaskMenu_AR.getValue()
						+ "<div><b>*</b> The re-initiated document is displayed with ‘Status’ as ‘Under Preparation Request Re-Initiation'",
				"Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(), CommonStrings.DocumentTaskMenu_AC
				.getValue()
				+ "<div><b>*</b> The re-initiated document should be displayed with ‘Status’ as ‘Under Preparation Request Re-Initiation'",
				CommonStrings.DocumentTaskMenu_AR.getValue()
						+ "<div><b>*</b> The re-initiated document is displayed with ‘Status’ as ‘Under Preparation Request Re-Initiation'",
				"Document Tasks menu");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		highLightElement(driver, btnAdvanceSearch, "advSearchbtn", test);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");
//		testData.get("uniqueCodeValue")
//		DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim()

		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
//		MyDocTasksListTabNames();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		TimeUtil.shortWait();
		// select main doc
		click3(selectDisplayedDocument, "Main document preparation re-initiation",
				"Main document preparation re-initiation and re-initiation screen should be displayed",
				"Main document preparation re-initiation and re-initiation screen is displayed", "Main Document");
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
//		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode", test);
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
//		waitForElementVisibile(lblMainDocumentTitle);
//		highLightElement(driver, lblMainDocumentTitle, "lblMainDocumentTitle", test);
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title
		WebElement mainDocTitle = driver.findElement(By.xpath("//input[@id='Preparation_ECReadWriteDesc']"));
		String mainDocumentTitle = mainDocTitle.getAttribute("value");
		System.out.println("mainDocumentTitle=" + mainDocumentTitle);
		// --------------------------------------------------------------------

		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
		valChangeControlNumber = ccnNumber.getAttribute("value").trim();
		System.out.println("valChangeControlNumber at Prepration Re-initiation" + valChangeControlNumber);

		TimeUtil.shortWait();
		// ======Add Department Flow=============
//		waitForElementVisibile(txtRevisionChangeDetails);
////		highLightElement(driver, lblRevisionChangeDetails, "lblRevisionChangeDetails", test);
//		sendKeys(txtRevisionChangeDetails, "Enter valid revision change details for document re-initiation",
//				testData.get("revisionChangeDetails"),
//				"Valid revision change details for document re-initiation should be entered",
//				"Valid revision change details for document re-initiation is entered", "Revision change details");
//		TimeUtil.shortWait();

		// Add Dept Flow
//		waitForElementVisibile(button_RemoveExistingDepartment);
//		TimeUtil.shortWait();
//		click3(button_RemoveExistingDepartment, "Remove existing department button",
//				"Remove existing department button", "Remove existing department button", "Remove button");
////		waitForElementVisibile(lblAddDistributionDepartments);
////		highLightElement(driver, lblAddDistributionDepartments, "lblAddDistributionDepartments", test);
//		click3(btnAddDistributionDepartments, "Add distibution-Departments",
//				"Add distibution-Departments and department screen should be available",
//				"Add distibution-Departments and department screen is available", "Department button");
//		click3(btnGlobalSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				CommonStrings.ClientSearchIcon_DSC.getValue());
//
//		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
//				"Department");
//		click3(dd_UniqueCode, "drop down department 'unique code'option", "drop down department 'unique code'option",
//				"drop down department 'unique code'option", "drop down Unique code");
//		sendKeys(txtBoxDepartment, "Enter with valid 'Department Unique Code' into textbox", testData.get("uniqueCode"),
//				"Should be Enter with valid 'Department Unique Code' into textbox",
//				"Valid 'Department Unique Code' into textbox", "Department Unique Code");
//		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
//		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
//		highLightElement(driver, btnDepartmentAddRow, "btnDepartmentAddRow", test);
//		// dd by Department Name------
//		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
//				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
//						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
//				"Department");
//		TimeUtil.shortWait();
//		click3(dd_DepartmentName, "drop down 'Department Name'option", "drop down department 'Department Name'option",
//				"drop down department 'Department Name'option", "drop down 'Department Name'");
//		sendKeys(txtBoxDepartment, "Enter with valid 'Department Name' into textbox", testData.get("departmentName"),
//				"Should be Enter with valid 'Department Name' into textbox", "Valid 'Department Name' into textbox",
//				"Department Name");
//		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
//		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
//		waitForElementVisibile(btnDepartmentAddRow);
//		click3(btnDepartmentAddRow, "selected department add button", "selected department add button",
//				"selected department add button", "department add button");
//		waitForElementVisibile(btnMainDepartmentAdd);
//		click3(btnMainDepartmentAdd, "department final add button", "department final add button",
//				"department final add button", "department add button");	
		// ============================================================
		TimeUtil.shortWait();
		// highlight for Department Table
		highLightElement(driver, lblDepartment, "lblDepartment", test);
		highLightElement(driver, valDepartment, "valDepartment", test);
		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);

		TimeUtil.shortWait();
		// Table Margins
//		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
//		scrollToViewElement(marginTop);
//		highLightElement(driver, marginTop, "marginTop", test);
//		scrollToViewElement(marginTop_Val);
//		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
//		highLightElement(driver, marginBottom, "marginBottom", test);
//		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
//		highLightElement(driver, margin_Left, "margin_Left", test);
//		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
//		highLightElement(driver, marginRight, "marginRight", test);
//		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
//		TimeUtil.shortWait();
//		scrollToViewElement(Margin_HeaderFromTop_Val);
//		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
//		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
//		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
//		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();

//		waitForElementVisibile(lblformat_Pagesize);
//		highLightElement(driver, lblformat_Pagesize, "lblformat_Pagesize", test);
//		waitForElementVisibile(format_Pagesize);
		scrollToViewElement(format_Pagesize);
		highLightElement(driver, format_Pagesize, "format_Pagesize", test);
		TimeUtil.mediumWait();
		scrollToViewElement(hyperLink_DocFormat);
		waitForElementVisibile(hyperLink_DocFormat);
		click3(hyperLink_DocFormat, CommonStrings.LinkFormat_DSC.getValue(), CommonStrings.LinkFormat_AC.getValue(),
				CommonStrings.LinkFormat_AR.getValue(), CommonStrings.LinkFormat_DSC.getValue());
		TimeUtil.shortWait();
		click3(btn_FormatPreviewClose, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());// Preview Close Button
		// -User workflow Selection
//		highLightElement(driver, label_WorkFlow, "label_WorkFlow", test);
		highLightElement(driver, btn_AddItem_Preparation_Workflow, "btn_AddItem_Preparation_Workflow", test);

		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();

		scrollToViewElement(button_RemoveExisting_Approver_1Assigned);
		click3(button_RemoveExisting_Approver_1Assigned, "button remove existing Approver-1 Assigned",
				"button remove existing Approver-1 Assigned", "button remove existing Approver-1 Assigned",
				"Add button");
		scrollToViewElement(button_Add_Approver_1Assigned);
		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroup, "Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUser);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUser, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_User, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserList, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_list);
		highLightElement(driver, btn_Close_User_list, btn_Close_User_list.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		sendKeys(txtBox_UserList, "Enter valid Role", testData.get("role") + "%", "Should be Enter valid User Role",
				" valid User Role", "User Role");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserList, "Enter valid user", testData.get("users"), "Should be Enter valid user", "valid user",
				"User List");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//				wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//				wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
//				waitForElementVisibile(rdo_Button_SelectUserSingle);
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSingle, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSingle, "btn_Main_AddSelected_UserSingle", test);

		// Assign to user group---------------------------------------------------
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button");
		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
				"HyperLink");
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
		// ================================================================

//		highLightElement(driver, label_ExistingDocument, "label_ExistingDocument", test);
		scrollToViewElement(hyperlink_ExistingDocument);
		highLightElement(driver, hyperlink_ExistingDocument, "hyperlink_ExistingDocument", test);
		click3(hyperlink_ExistingDocument, "existing document hyperlink",
				"existing document hyperlink and documents should available for preview",
				"existing document hyperlink and documents is available for preview", "hyperlink");
		// ====================================
		TimeUtil.waitforCCCWordPreviewAtEditing();
		String parent = driver.getWindowHandle();
		System.out.println("Parent window ID:-" + parent);
		String previewWindow = driver.getWindowHandles().toArray()[0].toString();
		System.out.println("preview window ID:-" + previewWindow);
		driver.switchTo().window(previewWindow);
		// Wait for the page to fully load
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.longwait();
//		TimeUtil.mediumWait();
		String buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_SaveAndCloseButton.png";
		Screen screen = new Screen();
		Pattern buttonPattern = new Pattern(buttonImagePath);
		screen.wait(buttonPattern, 10);
		screen.click(buttonPattern);
//		Thread.sleep(90000);
		TimeUtil.waitforCCCWordPreviewAtEditing();
		clickOkPopUpUsingRobot();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		driver.switchTo().window(parent);
		switchToBodyFrame(driver);
		// ==================================
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkAssociatePreviewApprovalAuditAssociate, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
				"Associate document change history preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
//		// elements for change uploaded documents
////		scrollToViewElement(label_ChangeUploadedExternalDocument);
////		waitForElementVisibile(label_ChangeUploadedExternalDocument);
////		highLightElement(driver, label_ChangeUploadedExternalDocument, "label_ChangeUploadedExternalDocument", test);
//		waitForElementVisibile(radioBtnLabel_Yes);
//		highLightElement(driver, radioBtnLabel_Yes, "radioBtnLabel_Yes", test);
//		TimeUtil.shortWait();
//		click3(radioButton_Yes, "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'");
//		waitForElementVisibile(radioBtnLabel_No);
//		highLightElement(driver, radioBtnLabel_No, "radioBtnLabel_No", test);
//		TimeUtil.shortWait();
//		click3(radioButton_No, "radio button 'No'", "radio button 'No'", "radio button 'No'", "radio button 'No'");
//		waitForElementVisibile(radioBtnLabel_Yes);
//		highLightElement(driver, radioBtnLabel_Yes, "radioBtnLabel_Yes", test);
//		TimeUtil.shortWait();
//		click3(radioButton_Yes, "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'");
//		// upload external and source document
//		scrollToViewElement(selectExternalDocumentfile);
////		waitForElementVisibile(lblExternalDocument);
////		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);
//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document");// upload PDF external document.
//		// document
//		TimeUtil.mediumWait();
//		command = System.getProperty("user.dir") + "\\TestDocuments\\100MB PDFUpload.exe";
//		processBuilder = new ProcessBuilder(command);
//		processBuilder.directory(new File(System.getProperty("user.dir")));
//		//
//		process = processBuilder.start();
//		// You can optionally wait for the process to finish
//		try {
//			int exitCode = process.waitFor();
//			System.out.println("Process exited with code: " + exitCode);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//
//		TimeUtil.shortWait();
//		highLightElement(driver, lblSourceDocument, "lblSourceDocument", test);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document");
//		// document
//		TimeUtil.mediumWait();
//		command = System.getProperty("user.dir") + "\\TestDocuments\\100MB PDFUpload.exe";
//		processBuilder = new ProcessBuilder(command);
//		processBuilder.directory(new File(System.getProperty("user.dir")));
//		//
//		process = processBuilder.start();
//		// You can optionally wait for the process to finish
//		try {
//			int exitCode = process.waitFor();
//			System.out.println("Process exited with code: " + exitCode);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}

		// Events section===========================================
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		scrollToViewElement(lblReturned_1);
		highLightElement(driver, lblReturned_1, "lblReturned_1", test);
		highLightElement(driver, val_Returned_User_1, "val_Returned_User_1", test);
		highLightElement(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightElement(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightElement(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);
		// ======================================================

		highLightElement(driver, label_Re_Iniation_RemarkReason, "label_Re_Iniation_RemarkReason", test);
		sendKeys(inputField_Re_Iniation_RemarkReason, "enter valid re-initiation remarks",
				testData.get("reInitiationRemarks"), "should be enter valid re-initiation remarks",
				"enter valid re-initiation remarks", "remarks");
		TimeUtil.shortertWait();

		scrollToViewElement(Btn_Preview);
		TimeUtil.shortWait();
		click3(Btn_Preview, "button preview", "button preview", "button preview", "button preview");
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);

		runTimePreviewScrollUpAndDown();

		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));

		// ------------------------------------------------------------

		/*
		 * Re-Initiation for Associate document at document preparation stage
		 * 
		 */
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		waitForClickability(selectDisplay_Asso_DocUnderPreparation);
		click3(selectDisplay_Asso_DocUnderPreparation, "associate document prepration re-initiation",
				"associate document prepration re-initiation and prepration re-initiation screen should available",
				"associate document prepration re-initiation and prepration re-initiation screen is available",
				"associte document");
		TimeUtil.shortWait();
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
		TimeUtil.shortWait();

		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title

		TimeUtil.shortWait();
//		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
//		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
//		highLightElement(driver, lblDistributionDept, "lblDistributionDept", test);
		highLightElement(driver, val_DistributionDept, "val_DistributionDept", test);
		// highlight for Department Table
		highLightElement(driver, lblDepartment, "lblDepartment", test);
		highLightElement(driver, valDepartment, "valDepartment", test);
		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);

		scrollToViewElement(format_Pagesize);
		highLightElement(driver, format_Pagesize, "format_Pagesize", test);
//		TimeUtil.shortWait();
		waitForElementVisibile(hyperLink_DocFormat);
		click3(hyperLink_DocFormat, "hyperLink Document Format", "hyperLink Document Format",
				"hyperLink Document Format", "hyperlink");
		TimeUtil.shortWait();
		click3(btn_FormatPreviewClose, "Format Preview Close Button", "Format Preview Close Button",
				"Format Preview Close Button", "Format Preview Close Button");
		// -User workflow Selection
//		highLightElement(driver, label_WorkFlow, "label_WorkFlow", test);
//		highLightElement(driver, btn_AddItem_Preparation_Workflow, "btn_AddItem_Preparation_Workflow", test);

//		highLightElement(driver, label_ExistingDocument, "label_ExistingDocument", test);
		scrollToViewElement(hyperlink_ExistingDocument);
		highLightElement(driver, hyperlink_ExistingDocument, "hyperlink_ExistingDocument", test);
		click3(hyperlink_ExistingDocument, "existing document hyperlink",
				"existing document hyperlink and documents should available for preview",
				"existing document hyperlink and documents is available for preview", "hyperlink");
		// ====================================
		TimeUtil.waitforCCCWordPreviewAtEditing();
		parent = driver.getWindowHandle();
		System.out.println("Parent window ID:-" + parent);
		previewWindow = driver.getWindowHandles().toArray()[0].toString();
		System.out.println("preview window ID:-" + previewWindow);
		driver.switchTo().window(previewWindow);
		// Wait for the page to fully load
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.longwait();
//		TimeUtil.mediumWait();
		buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_SaveAndCloseButton.png";
		screen = new Screen();
		buttonPattern = new Pattern(buttonImagePath);
		screen.wait(buttonPattern, 10);
		screen.click(buttonPattern);
//		Thread.sleep(90000);
		TimeUtil.waitforCCCWordPreviewAtEditing();
		clickOkPopUpUsingRobot();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		driver.switchTo().window(parent);
		switchToBodyFrame(driver);
		// ==================================
//		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		click(hyperLinkAssociatePreviewApprovalAuditAssociate, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
				"Associate document change history preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
//		click(btnClose_MainPreviewWithEsign, "btnClose_MainPreviewWithEsign");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
//		// elements for change uploaded documents
//		scrollToViewElement(label_ChangeUploadedExternalDocument);
////		waitForElementVisibile(label_ChangeUploadedExternalDocument);
////		highLightElement(driver, label_ChangeUploadedExternalDocument, "label_ChangeUploadedExternalDocument", test);
////		waitForElementVisibile(radioBtnLabel_Yes);
////		highLightElement(driver, radioBtnLabel_Yes, "radioBtnLabel_Yes", test);
//		TimeUtil.shortWait();
//		click3(radioButton_Yes, "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'");
////		waitForElementVisibile(radioBtnLabel_No);
////		highLightElement(driver, radioBtnLabel_No, "radioBtnLabel_No", test);
//		TimeUtil.shortWait();
//		click3(radioButton_No, "radio button 'No'", "radio button 'No'", "radio button 'No'", "radio button 'No'");
////		waitForElementVisibile(radioBtnLabel_Yes);
////		highLightElement(driver, radioBtnLabel_Yes, "radioBtnLabel_Yes", test);
//		TimeUtil.shortWait();
//		click3(radioButton_Yes, "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'");
//		// upload external and source document
//		scrollToViewElement(selectExternalDocumentfile);
////		waitForElementVisibile(lblExternalDocument);
////		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);
//		click3(selectExternalDocumentfile, "select External Document file from local system",
//				"select External Document file from local system", "select External Document file from local system",
//				"External Document ");
//		TimeUtil.mediumWait();
//		command = System.getProperty("user.dir") + "\\TestDocuments\\100MB PDFUpload.exe";
//		processBuilder = new ProcessBuilder(command);
//		processBuilder.directory(new File(System.getProperty("user.dir")));
//		//
//		process = processBuilder.start();
//		// You can optionally wait for the process to finish
//		try {
//			int exitCode = process.waitFor();
//			System.out.println("Process exited with code: " + exitCode);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
////
//		TimeUtil.shortWait();
//		waitForElementVisibile(lblSourceDocument);
//		highLightElement(driver, lblSourceDocument, "lblSourceDocument", test);
//		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
//		click3(selectSourceDocumentfile, "select Source Document file from local system",
//				"select Source Document file from local system", "select Source Document file from local system",
//				"Source Document ");
//		TimeUtil.mediumWait();
//		command = System.getProperty("user.dir") + "\\TestDocuments\\100MB PDFUpload.exe";
//		processBuilder = new ProcessBuilder(command);
//		processBuilder.directory(new File(System.getProperty("user.dir")));
//		//
//		process = processBuilder.start();
//		// You can optionally wait for the process to finish
//		try {
//			int exitCode = process.waitFor();
//			System.out.println("Process exited with code: " + exitCode);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		// Events section===========================================
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		scrollToViewElement(lblReturned_1);
		highLightElement(driver, lblReturned_1, "lblReturned_1", test);
		highLightElement(driver, val_Returned_User_1, "val_Returned_User_1", test);
		highLightElement(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightElement(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightElement(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);
		// ======================================================

		highLightElement(driver, inputField_Re_Iniation_RemarkReason, "label_Re_Iniation_RemarkReason", test);
		sendKeys(inputField_Re_Iniation_RemarkReason, "enter valid re-initiation remarks",
				testData.get("reInitiationRemarks"), "should be enter valid re-initiation remarks",
				"enter valid re-initiation remarks", "remarks");
//		sendText(inputField_Re_Iniation_RemarkReason, reInitiationRemarks, "reInitiation remarks");
		TimeUtil.shortertWait();
		scrollToViewElement(Btn_Preview);
		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);

		runTimePreviewScrollUpAndDown();

		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForClickability(btnSubmitEsignDown);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.mediumWait();
		// Draft/View-Edit Lnk for main document.
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(hyperLink_ViewEditMainDraftPrepration_Doc, "View/Edit Draft Prepration for main document",
				" word document through ‘CCC tool’ screen should be displayed.",
				"word document through ‘CCC tool’ screen displayed", " reff. doc. hyperlink");
		// ---------------------------------------------------------------------------------
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		parent = driver.getWindowHandle();
		System.out.println("Parent window ID:-" + parent);
		previewWindow = driver.getWindowHandles().toArray()[0].toString();
		System.out.println("preview window ID:-" + previewWindow);
		driver.switchTo().window(previewWindow);
		// Wait for the page to fully load
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		// Use SikuliX to interact with the MS Word document window
		Screen sikuliScreen = new Screen();
		// Use SikuliX to locate and enter data into text fields in the MS Word document
		sikuliScreen.type("C://WF//docs-iq_TestAutomation//Documents//CCC_Re_InitTextField.png",
				"The risk of required functionality not giving desired output or giving unintended output is identified and mitigation are built into the application");
		// Replace with actual path to text field image
		// You can add more SikuliX actions to interact with other elements in the MS
		// Word window as needed

		TimeUtil.longwait();
		TimeUtil.mediumWait();
		buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_SaveAndCloseButton.png";
		screen = new Screen();
		buttonPattern = new Pattern(buttonImagePath);
		screen.wait(buttonPattern, 10);
		screen.click(buttonPattern);
//				Thread.sleep(90000);
		TimeUtil.waitforCCCWordPreviewAtEditing();
		clickOkPopUpUsingRobot();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		driver.switchTo().window(parent);
		switchToBodyFrame(driver);
		// ---------------------------------------------------------------------------------
		// Draft/View-Edit Lnk for Associate document.
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(hyperLink_ViewEditReffDocDraftPrepration_Doc, "View/Edit Draft Prepration for associate document",
				" word document through ‘CCC tool’ screen should be displayed.",
				"word document through ‘CCC tool’ screen displayed", " reff. doc. hyperlink");
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		parent = driver.getWindowHandle();
		System.out.println("Parent window ID:-" + parent);
		previewWindow = driver.getWindowHandles().toArray()[0].toString();
		System.out.println("preview window ID:-" + previewWindow);
		driver.switchTo().window(previewWindow);
		// Wait for the page to fully load
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		// Use SikuliX to interact with the MS Word document window
		sikuliScreen = new Screen();
		// Use SikuliX to locate and enter data into text fields in the MS Word document
		sikuliScreen.type("C://WF//docs-iq_TestAutomation//Documents//CCC_Re_InitTextField.png",
				"The risk of required functionality not giving desired output or giving unintended output is identified and mitigation are built into the application");
		// Replace with actual path to text field image
		// You can add more SikuliX actions to interact with other elements in the MS
		// Word window as needed

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		buttonImagePath = System.getProperty("user.dir") + "\\Documents\\CCC_SaveAndCloseButton.png";
		screen = new Screen();
		buttonPattern = new Pattern(buttonImagePath);
		screen.wait(buttonPattern, 10);
		screen.click(buttonPattern);
//				Thread.sleep(90000);
		TimeUtil.waitforCCCWordPreviewAtEditing();
		clickOkPopUpUsingRobot();
		TimeUtil.longwait();
		driver.switchTo().window(parent);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();

		// Highlighted element in review/comment pop-up-------------------
//		waitForElementVisibile(linkReviewComment_S);
		TimeUtil.shortWait();
		click3(linkReviewComment_S, "‘View Review Comment(s)’ hyperlink.",
				"‘Review Comments TrackSheet’and screen should be opened.</div><div><b>*</b> Drop down should be available to select the respected cycles with ‘Cycle No:(All Cycles, Cycle 0, …)’ as heading.<div><b>*</b>‘Export To Excel’ option should be available to export the comments",
				"‘Review Comments TrackSheet’and screen is opened.", "Review/Comments hyperlink");
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		waitForElementVisibile(heading_ReviewComment_TrackSheet);
		highLightElement(driver, heading_ReviewComment_TrackSheet, "heading_ReviewComment_TrackSheet", test);
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number", "drop down Cycle Number",
				"Cycle Number");
//		click(ddCycleNumber, "ddCycleNumber");
		click3(ddAllCycles, "drop down option 'all cycles'", "drop down option 'all cycles'",
				"drop down option 'all cycles'", "All cycles");
		TimeUtil.shortWait();
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number", "drop down Cycle Number",
				"Cycle Number");
		click3(ddCycle0, "drop down option 'zero cycle'", "drop down option 'zero cycle'",
				"drop down option 'zero cycle'", "zero cycle");
		TimeUtil.shortWait();
		highLightElement(driver, lblMainDocTitle, "lblMainDocTitle", test);
		highLightElement(driver, lblDocument_UniqueCode, "lblDocument_UniqueCode", test);
		highLightElement(driver, valDocument_UniqueCode, "valDocument_UniqueCode", test);
		highLightElement(driver, lblDocument_Title, "lblDocument_Title", test);
		highLightElement(driver, valDocument_Title, "valDocument_Title", test);
		highLightElement(driver, lblassociateDocument, "lblassociateDocument", test);
		highLightElement(driver, lblDocument_UniqueCode_Associate, "lblDocument_UniqueCode_Associate", test);
		highLightElement(driver, valDocument_UniqueCode_Associate, "valDocument_UniqueCode_Associate", test);
		highLightElement(driver, lblDocument_Title_Associate, "lblDocument_Title_Associate", test);
		highLightElement(driver, valDocument_Title_Associate, "valDocument_Title_Associate", test);
		TimeUtil.shortWait();
		scrollToViewElement(btnExportToExcel);
		highLightElement(driver, btnExportToExcel, "btnExportToExcel", test);
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btn_CloseViewReviewComment, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// ------------------------------------------------------------------------------
		TimeUtil.mediumWait();
		// main Preview Document with Esign before group submission
		click3(btnPreview_Document, "Preview document button", "‘Preview’ of the document display with changes made.",
				"‘Preview’ of the document displayed with changes made.", "Documnet preview");
		TimeUtil.shortWait();
		// driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();

		// driver.switchTo().parentFrame();
		// driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		// driver.switchTo().parentFrame();
		// driver.switchTo().frame(1);
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		// driver.switchTo().parentFrame();
		// driver.switchTo().frame(1);
		click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
				"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
//		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		TimeUtil.mediumWait(); // document view audit
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForClickability(btnSubmitEsignDown);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// Re-Initiate page Audit Trails main document
		// --------------------------------------------------------------
		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), CommonStrings.DocsIqIcon_DSC.getValue());
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsDocPreparation, CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AR.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue());
		switchToBodyFrame(driver);
//		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
//		jsClick(btnAdvanceSearch, "advance Search doc btn");
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");
		TimeUtil.shortWait();
//		testData.get("uniqueCodeValue").trim() + "%"

		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		TimeUtil.shortWait();
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		// ----------------------------------------------------------
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim());

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim());

//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("uniqueCode"), testData.get("uniqueCode"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		scrollToViewElement(marginBottom_Val);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);

		highLightElement(driver, lbl_PageSizeAT, "lbl_PageSizeAT", test);
		verifyExactCaption(val_PageSizeAT, testData.get("sizeOfPage"), testData.get("sizeOfPage"));// Page Size

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("format"), testData.get("format")); // Format Hyper link
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_FormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", " close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//				TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyCaptionContains(val_documentWriter_Task_eSigned_ByAT, initEsignUserName.trim(),
				testData.get("documentWriterTaskeSignBy"));// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");// dd MMM yyyy
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
//		highLightElement(driver, val_Document_Writer_Task_eSigned_OnAT, "val_Document_Writer_Task_eSigned_OnAT", test);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);
//
//		auditTrailReturned(lblReturned_1, val_Returned_User_1, val_Returned_Date_1, lblRemarks_Returned_1,
//				val_Returned_Remarks_1);
//		
		scrollToViewElement(lblRe_Initiation_1);
		auditTrailReInitiated(lblRe_Initiation_1, val_Re_Initiation_User_1, val_Re_Initiation_Date_1,
				lblRemarks_Re_Initiation_1, val_Re_Initiation_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// Audit Trails for Associate Doc ------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(displayedRecord_AssoDoc, "displayed record for associte document",
				"displayed record for associte document", "displayed record for associte document",
				" displayed record");
//		jsClick(displayedRecord_AssoDoc, "displayedRecord_AssoDoc");// Associate Doc Audit trails
		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);

		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);

//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("uniqueCode"), testData.get("uniqueCode"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("associateFormat"), testData.get("associateFormat")); // Format
																													// Hyper
																													// link

		click3(linkFormat, "link format preview", "link format preview", "link format preview", "Link Format");
		TimeUtil.mediumWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
//				driver.switchTo().defaultContent();
//				switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);

		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, initEsignUserName, initEsignUserName);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
//		highLightElement(driver, val_Document_Writer_Task_eSigned_OnAT, "val_Document_Writer_Task_eSigned_OnAT", test);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblRe_Initiation_1);
//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);
//		TimeUtil.shortWait();
//
//		auditTrailReturned(lblReturned_1, val_Returned_User_1, val_Returned_Date_1, lblRemarks_Returned_1,
//				val_Returned_Remarks_1);
//		TimeUtil.shortWait();

		auditTrailReInitiated(lblRe_Initiation_1, val_Re_Initiation_User_1, val_Re_Initiation_Date_1,
				lblRemarks_Re_Initiation_1, val_Re_Initiation_Remarks_1);

		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
		// ----------------------------------------------------------------------------

	}

	/*
	 * Method for Document preparation registration Re-initiation for with approval
	 * Audit trails Validation
	 * 
	 */

	public void DocPrepRegistrationRe_Iniation_AuditTrails(HashMap<String, String> testData) throws Throwable {

		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue()
				+ "<div><b>*</b> The re-initiated document should be displayed with ‘Status’ as ‘Under Preparation Request Re-Initiation'",
				CommonStrings.MyTaskMenu_AR.getValue()
						+ "<div><b>*</b> The re-initiated document is displayed with ‘Status’ as ‘Under Preparation Request Re-Initiation'",
				"Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(), CommonStrings.DocumentTaskMenu_AC
				.getValue()
				+ "<div><b>*</b> The re-initiated document should be displayed with ‘Status’ as ‘Under Preparation Request Re-Initiation'",
				CommonStrings.DocumentTaskMenu_AR.getValue()
						+ "<div><b>*</b> The re-initiated document is displayed with ‘Status’ as ‘Under Preparation Request Re-Initiation'",
				"Document Tasks menu");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		highLightElement(driver, btnAdvanceSearch, "advSearchbtn", test);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
//		MyDocTasksListTabNames();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		TimeUtil.shortWait();
		// select main doc
		click3(selectDisplayedDocument, "Main document preparation re-initiation",
				"Main document preparation re-initiation and re-initiation screen should be displayed",
				"Main document preparation re-initiation and re-initiation screen is displayed", "Main Document");
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
//		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode", test);
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
//		waitForElementVisibile(lblMainDocumentTitle);
//		highLightElement(driver, lblMainDocumentTitle, "lblMainDocumentTitle", test);
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title
		WebElement mainDocTitle = driver.findElement(By.xpath("//input[@id='Preparation_ECReadWriteDesc']"));
		String mainDocumentTitle = mainDocTitle.getAttribute("value");
		System.out.println("mainDocumentTitle=" + mainDocumentTitle);
		// --------------------------------------------------------------------
		TimeUtil.shortWait();
		WebElement ccnNumber = driver.findElement(By.xpath("//input[@id='PrepCCnumber']"));
		highLightElement(driver, ccnNumber, ccnNumber.getText(), test);
		valChangeControlNumber = ccnNumber.getAttribute("value").trim();
		System.out.println(
				"valChangeControlNumber at Prepration Re-initiation for 100MB pdf File" + valChangeControlNumber);
		TimeUtil.shortWait();

		// Add Dept Flow
//		waitForElementVisibile(button_RemoveExistingDepartment);
		TimeUtil.mediumWait();
		click3(button_RemoveExistingDepartment, "Remove existing department button",
				"Remove existing department button", "Remove existing department button", "Remove button");
//		waitForElementVisibile(lblAddDistributionDepartments);
//		highLightElement(driver, lblAddDistributionDepartments, "lblAddDistributionDepartments", test);
		TimeUtil.shortWait();
		click3(btnAddDistributionDepartments, "Add distibution-Departments",
				"Add distibution-Departments and department screen should be available",
				"Add distibution-Departments and department screen is available", "Department button");
		click3(btnGlobalSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());

		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				"Department");
		click3(dd_UniqueCode, "drop down department 'unique code'option", "drop down department 'unique code'option",
				"drop down department 'unique code'option", "drop down Unique code");
		sendKeys(txtBoxDepartment, "Enter with valid 'Department Unique Code' into textbox", testData.get("uniqueCode"),
				"Should be Enter with valid 'Department Unique Code' into textbox",
				"Valid 'Department Unique Code' into textbox", "Department Unique Code");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
		highLightElement(driver, btnDepartmentAddRow, "btnDepartmentAddRow", test);
		// dd by Department Name------
		click3(searchboxDD_Departments, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				CommonStrings.searchByDropdown_DSC.getValue() + "</div>" + "</div>"
						+ "<div><b>*</b>'Unique code','Department Name' options should be display",
				"Department");
		TimeUtil.shortWait();
		click3(dd_DepartmentName, "drop down 'Department Name'option", "drop down department 'Department Name'option",
				"drop down department 'Department Name'option", "drop down 'Department Name'");
		sendKeys(txtBoxDepartment, "Enter with valid 'Department Name' into textbox", testData.get("departmentName"),
				"Should be Enter with valid 'Department Name' into textbox", "Valid 'Department Name' into textbox",
				"Department Name");
		click3(btnaApplyDepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, lblDepartmentUniqueCode_SubHeading, "lblDepartmentUniqueCode_SubHeading", test);
		highLightElement(driver, lblDepartment_DeptName_SubHeading, "lblDepartment_DeptName_SubHeading", test);
		waitForElementVisibile(btnDepartmentAddRow);
		click3(btnDepartmentAddRow, "selected department add button", "selected department add button",
				"selected department add button", "department add button");
		waitForElementVisibile(btnMainDepartmentAdd);
		click3(btnMainDepartmentAdd, "department final add button", "department final add button",
				"department final add button", "department add button");
		TimeUtil.shortWait();
		// highlight for Department Table
		highLightElement(driver, lblDepartment, "lblDepartment", test);
		highLightElement(driver, valDepartment, "valDepartment", test);
		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);

		TimeUtil.shortWait();
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		scrollToViewElement(marginTop);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();

		waitForElementVisibile(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, "lblformat_Pagesize", test);
		waitForElementVisibile(format_Pagesize);
		highLightElement(driver, format_Pagesize, "format_Pagesize", test);
		TimeUtil.shortWait();
		scrollToViewElement(hyperLink_DocFormat);
		waitForElementVisibile(hyperLink_DocFormat);
		click3(hyperLink_DocFormat, CommonStrings.LinkFormat_DSC.getValue(), CommonStrings.LinkFormat_AC.getValue(),
				CommonStrings.LinkFormat_AR.getValue(), CommonStrings.LinkFormat_DSC.getValue());
		TimeUtil.shortWait();
		click3(btn_FormatPreviewClose, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());// Preview Close Button
		// -User workflow Selection
//		highLightElement(driver, label_WorkFlow, "label_WorkFlow", test);
		scrollToViewElement(btn_AddItem_Preparation_Workflow);
		highLightElement(driver, btn_AddItem_Preparation_Workflow, "btn_AddItem_Preparation_Workflow", test);
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();

		scrollToViewElement(button_RemoveExisting_Approver_1Assigned);
		click3(button_RemoveExisting_Approver_1Assigned, "button remove existing Approver-1 Assigned",
				"button remove existing Approver-1 Assigned", "button remove existing Approver-1 Assigned",
				"Add button");
		scrollToViewElement(button_Add_Approver_1Assigned);
		click3(button_Add_Approver_1Assigned, "Add button Approver-1 Assigned", "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroup, "Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUser);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUser, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_User, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserList, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_list);
		highLightElement(driver, btn_Close_User_list, btn_Close_User_list.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		sendKeys(txtBox_UserList, "Enter valid Role", testData.get("role") + "%", "Should be Enter valid User Role",
				" valid User Role", "User Role");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUser);
		highLightElement(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserList, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserList, "Enter valid user", testData.get("users"), "Should be Enter valid user", "valid user",
				"User List");
		click3(btnApply_UserList, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//						wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//						wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
//						waitForElementVisibile(rdo_Button_SelectUserSingle);
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSingle, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSingle, "btn_Main_AddSelected_UserSingle", test);

		// Assign to user group---------------------------------------------------
		waitForElementVisibile(rdoBtn_AssignToUserGroup);
		click3(rdoBtn_AssignToUserGroup, "Radio button for assign user Group", "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button");
		click3(link_review_ApprovalGroup, "review approval group", "review approval group", "review approval group",
				"HyperLink");
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		click3(btn_Main_AddSelected_UserSingle, "main add button", "main add button", "main add button", "add button");
		// ================================================================

//		highLightElement(driver, label_ExistingDocument, "label_ExistingDocument", test);
		scrollToViewElement(hyperlink_ExistingDocumentPDF);
		highLightElement(driver, hyperlink_ExistingDocumentPDF, "hyperlink_ExistingDocument", test);
		click3(hyperlink_ExistingDocumentPDF, "existing document hyperlink",
				"existing document hyperlink and documents should available for preview",
				"existing document hyperlink and documents is available for preview", "hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		click(hyperLinkAssociatePreviewApprovalAuditAssociate, "Associate document preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
				"Associate document change history preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		// elements for change uploaded documents
//		scrollToViewElement(label_ChangeUploadedExternalDocument);
//		waitForElementVisibile(label_ChangeUploadedExternalDocument);
//		highLightElement(driver, label_ChangeUploadedExternalDocument, "label_ChangeUploadedExternalDocument", test);
		waitForElementVisibile(radioBtnLabel_Yes);
		highLightElement(driver, radioBtnLabel_Yes, "radioBtnLabel_Yes", test);
		TimeUtil.shortWait();
		click3(radioButton_Yes, "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'");
		waitForElementVisibile(radioBtnLabel_No);
		highLightElement(driver, radioBtnLabel_No, "radioBtnLabel_No", test);
		TimeUtil.shortWait();
		click3(radioButton_No, "radio button 'No'", "radio button 'No'", "radio button 'No'", "radio button 'No'");
		waitForElementVisibile(radioBtnLabel_Yes);
		highLightElement(driver, radioBtnLabel_Yes, "radioBtnLabel_Yes", test);
		TimeUtil.shortWait();
		click3(radioButton_Yes, "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'");
		// upload external and source document
		scrollToViewElement(selectExternalDocumentfile);
//		waitForElementVisibile(lblExternalDocument);
//		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);
		click3(selectExternalDocumentfile, "select External Document file from local system",
				"select External Document file from local system", "select External Document file from local system",
				"External Document");// upload PDF external document.
		// document
		TimeUtil.mediumWait();
		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload100MB"));
		TimeUtil.mediumWait();
//		highLightElement(driver, lblSourceDocument, "lblSourceDocument", test);
		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
		click3(selectSourceDocumentfile, "select Source Document file from local system",
				"select Source Document file from local system", "select Source Document file from local system",
				"Source Document");
		// document
		TimeUtil.mediumWait();
		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.mediumWait();
		// Events section
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		highLightEle(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightEle(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightEle(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightEle(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightEle(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		TimeUtil.shortWait();
		highLightEle(driver, lblReturned_1, "lblReturned_1", test);
		highLightEle(driver, val_Returned_User_1, "val_Returned_User_1", test);
		highLightEle(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightEle(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightEle(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);

		highLightElement(driver, label_Re_Iniation_RemarkReason, "label_Re_Iniation_RemarkReason", test);
		sendKeys(inputField_Re_Iniation_RemarkReason, "enter valid re-initiation remarks",
				testData.get("reInitiationRemarks"), "should be enter valid re-initiation remarks",
				"enter valid re-initiation remarks", "remarks");
		TimeUtil.shortertWait();

		scrollToViewElement(Btn_Preview);
		TimeUtil.shortWait();
		click3(Btn_Preview, "button preview", "button preview", "button preview", "button preview");
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);

		runTimePreviewScrollUpAndDown();

		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));

		// ------------------------------------------------------------

		/*
		 * Re-Initiation for Associate document at document preparation stage
		 * 
		 */
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		waitForClickability(selectDisplay_Asso_DocUnderPreparation);
		click3(selectDisplay_Asso_DocUnderPreparation, "associate document prepration re-initiation",
				"associate document prepration re-initiation and prepration re-initiation screen should available",
				"associate document prepration re-initiation and prepration re-initiation screen is available",
				"associte document");
		TimeUtil.shortWait();
//		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
//		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
//		waitForElementVisibile(lblPage_SubHeading); // doc for prep reg
		TimeUtil.shortWait();

//		highLightElement(driver, lblMainDocUniqueCode, "lblMainDocUniqueCode reff document unique code", test);
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test); // highlight Unique Code
//		highLightElement(driver, lbl_txtDocTitle, "lbl_txtDocTitle reff document", test);
		highLightElement(driver, txtDocTitle, "txtDocTitle", test); // highlight Doc Title

		TimeUtil.shortWait();
		highLightEle(driver, prepChangeControlNumber, "prepChangeControlNumber", test);
//		highLightElement(driver, lblDistributionDept, "lblDistributionDept", test);
		highLightElement(driver, val_DistributionDept, "val_DistributionDept", test);
		// highlight for Department Table
		highLightElement(driver, lblDepartment, "lblDepartment", test);
		highLightElement(driver, valDepartment, "valDepartment", test);
		highLightElement(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightElement(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightElement(driver, lblDepartmentCheckBox, "lblDepartmentCheckBox", test);
		highLightElement(driver, valDepartmentCheckBox, "valDepartmentCheckBox", test);

		scrollToViewElement(lblformat_Pagesize);
		highLightElement(driver, lblformat_Pagesize, "lblformat_Pagesize", test);
//		waitForElementVisibile(format_Pagesize);
//		highLightElement(driver, format_Pagesize, "format_Pagesize", test);
//		TimeUtil.shortWait();
		waitForElementVisibile(hyperLink_DocFormat);
		click3(hyperLink_DocFormat, "hyperLink Document Format", "hyperLink Document Format",
				"hyperLink Document Format", "hyperlink");
		TimeUtil.shortWait();
		click3(btn_FormatPreviewClose, "Format Preview Close Button", "Format Preview Close Button",
				"Format Preview Close Button", "Format Preview Close Button");
		// -User workflow Selection
//		highLightElement(driver, label_WorkFlow, "label_WorkFlow", test);
//		highLightElement(driver, btn_AddItem_Preparation_Workflow, "btn_AddItem_Preparation_Workflow", test);

//		highLightElement(driver, label_ExistingDocument, "label_ExistingDocument", test);
		scrollToViewElement(hyperlink_ExistingDocumentPDF);
		highLightElement(driver, hyperlink_ExistingDocumentPDF, "hyperlink_ExistingDocument", test);
		click3(hyperlink_ExistingDocument, "existing document hyperlink",
				"existing document hyperlink and documents should available for preview",
				"existing document hyperlink and documents is available for preview", "hyperlink");

//		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		click(hyperLinkAssociatePreviewApprovalAuditAssociate, "Associate document preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
				"Associate document change history preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
//		click(btnClose_MainPreviewWithEsign, "btnClose_MainPreviewWithEsign");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		// elements for change uploaded documents
		scrollToViewElement(label_ChangeUploadedExternalDocument);
//		waitForElementVisibile(label_ChangeUploadedExternalDocument);
//		highLightElement(driver, label_ChangeUploadedExternalDocument, "label_ChangeUploadedExternalDocument", test);
//		waitForElementVisibile(radioBtnLabel_Yes);
		highLightElement(driver, radioBtnLabel_Yes, "radioBtnLabel_Yes", test);
		TimeUtil.shortWait();
		click3(radioButton_Yes, "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'");
//		waitForElementVisibile(radioBtnLabel_No);
		highLightElement(driver, radioBtnLabel_No, "radioBtnLabel_No", test);
		TimeUtil.shortWait();
		click3(radioButton_No, "radio button 'No'", "radio button 'No'", "radio button 'No'", "radio button 'No'");
//		waitForElementVisibile(radioBtnLabel_Yes);
		highLightElement(driver, radioBtnLabel_Yes, "radioBtnLabel_Yes", test);
		TimeUtil.shortWait();
		click3(radioButton_Yes, "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'", "radio button 'Yes'");

		TimeUtil.mediumWait();
		// upload external and source document
		scrollToViewElement(selectExternalDocumentfile);
		click3(selectExternalDocumentfile, "select External Document file from local system",
				"select External Document file from local system", "select External Document file from local system",
				"External Document");// upload PDF external document.
		// document
		TimeUtil.mediumWait();
		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload100MB"));

		TimeUtil.mediumWait();
//		highLightElement(driver, lblSourceDocument, "lblSourceDocument", test);
		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
		click3(selectSourceDocumentfile, "select Source Document file from local system",
				"select Source Document file from local system", "select Source Document file from local system",
				"Source Document");
		// document
		TimeUtil.mediumWait();
		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
		// Events section
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		highLightEle(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightEle(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightEle(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightEle(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightEle(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		TimeUtil.shortWait();
		highLightEle(driver, lblReturned_1, "lblReturned_1", test);
		highLightEle(driver, val_Returned_User_1, "val_Returned_User_1", test);
		highLightEle(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightEle(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightEle(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);

		highLightElement(driver, inputField_Re_Iniation_RemarkReason, "label_Re_Iniation_RemarkReason", test);
		sendKeys(inputField_Re_Iniation_RemarkReason, "enter valid re-initiation remarks",
				testData.get("reInitiationRemarks"), "should be enter valid re-initiation remarks",
				"enter valid re-initiation remarks", "remarks");
//		sendText(inputField_Re_Iniation_RemarkReason, reInitiationRemarks, "reInitiation remarks");
		TimeUtil.shortertWait();
		scrollToViewElement(Btn_Preview);
		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		TimeUtil.longwait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);

		runTimePreviewScrollUpAndDown();

		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		waitForClickability(btnSubmitEsignDown_1);
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));

		// Highlighted element in review/comment pop-up-------------------
//		waitForElementVisibile(linkReviewComment_S);
		TimeUtil.shortWait();
		click3(linkReviewComment_S, "‘View Review Comment(s)’ hyperlink.",
				"‘Review Comments TrackSheet’and screen should be opened.</div><div><b>*</b> Drop down should be available to select the respected cycles with ‘Cycle No:(All Cycles, Cycle 0, …)’ as heading.<div><b>*</b>‘Export To Excel’ option should be available to export the comments",
				"‘Review Comments TrackSheet’and screen is opened.", "Review/Comments hyperlink");
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		waitForElementVisibile(heading_ReviewComment_TrackSheet);
		highLightElement(driver, heading_ReviewComment_TrackSheet, "heading_ReviewComment_TrackSheet", test);
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number", "drop down Cycle Number",
				"Cycle Number");
//		click(ddCycleNumber, "ddCycleNumber");
		click3(ddAllCycles, "drop down option 'all cycles'", "drop down option 'all cycles'",
				"drop down option 'all cycles'", "All cycles");
		TimeUtil.shortWait();
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number", "drop down Cycle Number",
				"Cycle Number");
		click3(ddCycle0, "drop down option 'zero cycle'", "drop down option 'zero cycle'",
				"drop down option 'zero cycle'", "zero cycle");
		TimeUtil.shortWait();
		highLightElement(driver, lblMainDocTitle, "lblMainDocTitle", test);
		highLightElement(driver, lblDocument_UniqueCode, "lblDocument_UniqueCode", test);
		highLightElement(driver, valDocument_UniqueCode, "valDocument_UniqueCode", test);
		highLightElement(driver, lblDocument_Title, "lblDocument_Title", test);
		highLightElement(driver, valDocument_Title, "valDocument_Title", test);
		highLightElement(driver, lblassociateDocument, "lblassociateDocument", test);
		highLightElement(driver, lblDocument_UniqueCode_Associate, "lblDocument_UniqueCode_Associate", test);
		highLightElement(driver, valDocument_UniqueCode_Associate, "valDocument_UniqueCode_Associate", test);
		highLightElement(driver, lblDocument_Title_Associate, "lblDocument_Title_Associate", test);
		highLightElement(driver, valDocument_Title_Associate, "valDocument_Title_Associate", test);
		TimeUtil.shortWait();
		scrollToViewElement(btnExportToExcel);
		highLightElement(driver, btnExportToExcel, "btnExportToExcel", test);
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btn_CloseViewReviewComment, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// ------------------------------------------------------------------------------
		TimeUtil.mediumWait();
		// main Preview Document with Esign before group submission
		click3(btnPreview_Document, "Preview document button", "‘Preview’ of the document display with changes made.",
				"‘Preview’ of the document displayed with changes made.", "Documnet preview");
		TimeUtil.shortWait();
		// driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");

		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		// driver.switchTo().parentFrame();
		// driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		// driver.switchTo().parentFrame();
		// driver.switchTo().frame(1);
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		// driver.switchTo().parentFrame();
		// driver.switchTo().frame(1);
		click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
				"hyperLinkChangeHistoryPreviewApprovalAuditAssociate");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
//		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		click3(btnClose_MainPreviewWithEsign, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		TimeUtil.mediumWait(); // document view audit
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForClickability(btnSubmitEsignDown_1);
		click3(btnSubmitEsignDown_1, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// Re-Initiate page Audit Trails main document
		// --------------------------------------------------------------
		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), CommonStrings.DocsIqIcon_DSC.getValue());
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsDocPreparation, CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AR.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue());
		switchToBodyFrame(driver);
//		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
//		jsClick(btnAdvanceSearch, "advance Search doc btn");
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");
		TimeUtil.shortWait();
		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		TimeUtil.shortWait();
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		// ----------------------------------------------------------
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim());

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim());

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("uniqueCode"), testData.get("uniqueCode"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		scrollToViewElement(marginBottom_Val);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);

		highLightElement(driver, lbl_PageSizeAT, "lbl_PageSizeAT", test);
		verifyExactCaption(val_PageSizeAT, testData.get("sizeOfPage"), testData.get("sizeOfPage"));// Page Size

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workflow"), testData.get("workflow")); // WorkFlow

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("format"), testData.get("format")); // Format Hyper link
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_FormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", " close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//				TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyCaptionContains(val_documentWriter_Task_eSigned_ByAT, testData.get("documentWriterTaskeSignBy").trim(),
				testData.get("documentWriterTaskeSignBy"));// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");// dd MMM yyyy
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		highLightElement(driver, val_Document_Writer_Task_eSigned_OnAT, "val_Document_Writer_Task_eSigned_OnAT", test);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		highLightEle(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightEle(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightEle(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightEle(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightEle(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		scrollToViewElement(lblReturned_1);
		highLightEle(driver, lblReturned_1, "lblReturned_1", test);
		highLightEle(driver, val_Returned_User_1, "val_Returned_User_1", test);
		highLightEle(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightEle(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightEle(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);

		scrollToViewElement(lblRe_Initiation_1);
		auditTrailReInitiated(lblRe_Initiation_1, val_Re_Initiation_User_1, val_Re_Initiation_Date_1,
				lblRemarks_Re_Initiation_1, val_Re_Initiation_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// Audit Trails for Associate Doc ------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(displayedRecord_AssoDoc, "displayed record for associte document",
				"displayed record for associte document", "displayed record for associte document",
				" displayed record");
//		jsClick(displayedRecord_AssoDoc, "displayedRecord_AssoDoc");// Associate Doc Audit trails
		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);

		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("uniqueCode"), testData.get("uniqueCode"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workflow"), testData.get("workflow")); // WorkFlow

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("associateFormat"), testData.get("associateFormat")); // Format
																													// Hyper
																													// link

		click3(linkFormat, "link format preview", "link format preview", "link format preview", "Link Format");
		TimeUtil.mediumWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
//				driver.switchTo().defaultContent();
//				switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);

		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, Constants.DOCUMENT_WRITER_TASKeSIGNED_BY,
				Constants.DOCUMENT_WRITER_TASKeSIGNED_BY);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		highLightElement(driver, val_Document_Writer_Task_eSigned_OnAT, "val_Document_Writer_Task_eSigned_OnAT", test);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		highLightEle(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightEle(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightEle(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightEle(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightEle(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		scrollToViewElement(lblReturned_1);
		highLightEle(driver, lblReturned_1, "lblReturned_1", test);
		highLightEle(driver, val_Returned_User_1, "val_Returned_User_1", test);
		highLightEle(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightEle(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightEle(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);

		TimeUtil.shortWait();
		scrollToViewElement(lblRe_Initiation_1);
		auditTrailReInitiated(lblRe_Initiation_1, val_Re_Initiation_User_1, val_Re_Initiation_Date_1,
				lblRemarks_Re_Initiation_1, val_Re_Initiation_Remarks_1);

		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
		// ----------------------------------------------------------------------------

	}

	/*
	 * Method for Document preparation registration initiation for with approval
	 * Audit trails Validation
	 * 
	 */
	public void DocPrepRegistration_ApprovalAuditTrails(HashMap<String, String> testData) throws Throwable {

		TimeUtil.mediumWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();

//		myTaskAuditTrailsFieldValidation(lblDocRecordPerPage, inputTxtRecordPerPage, errMsgRecordPerPage,
//				btnAdvanceSearch, btnApply, inputTxtPageNumBox, lblDocPageNumBoxtxt, errMsgPageNumber,
//				msgDisplayNoDataAvailable);
		// -------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title'Menu", "'Doc. Title'Menu", "'Doc. Title'Menu", "Doc. Title");
		sendKeys(txtBoxDescription, "Search with valid‘Doc. Title'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				"Should be search with valid ‘Doc. Title'", "‘Doc. Title' and getting required record", "Doc. Title");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");
//		testData.get("uniqueCodeValue").trim()
		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		TimeUtil.shortWait();
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());

		// Return Page element
		waitForElementVisibile(lblApprovalPageHeading);
		highLightElement(driver, lblApprovalPageHeading, "lblApprovalPageHeading", test);
		waitForElementVisibile(lblApprovalPage_SubHeading);
		highLightElement(driver, lblApprovalPage_SubHeading, "lblApprovalPage_SubHeading", test);

		// Next Page
		highLightElement(driver, rowDocumentPreparation2, "rowDocumentPreparation2", test);
		highLightElement(driver, rowDocumentPreparation, "rowDocumentPreparation", test);

		/*
		 * complete Audit trails for main and Associate document Elements with hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
		TimeUtil.mediumWait();
		waitForElementVisibile(hyperLink_Approval_CompleteAT_MainDoc);
		click3(hyperLink_Approval_CompleteAT_MainDoc,
				"Click ‘View’ hyperlink under‘Complete Audit Trails’ column of ‘Main Document’.",
				"'Audit Trails’and screen should be displayed.<div><b>*</b> the ‘No. of Approvals Required’ should be read as ‘1’ and ‘No. of Approvals Completed’ should be read as ‘0’.",
				" Audit Trails’and screen is displayed.<div><b>*</b>, the ‘No. of Approvals Required’ is read as ‘1’ and ‘No. of Approvals Completed’ is read as ‘0’.",
				"View hyperlink");
		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
		scrollToViewElement(val_DocumentVersionType);
		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);

		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
		scrollToViewElement(lbl_DocumentBaseCode);
		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//		scrollToViewElement(val_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		if (lblInitiated_1.isDisplayed()) {
			highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
			highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
			highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
			highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
			highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);
		}
//		if (lblReturned_1.isDisplayed()) {
//			highLightElement(driver, lblReturned_1, "lblInitiated_1", test);
//			highLightElement(driver, val_Returned_User_1, "val_Returned_User_1 skumar4", test);
//			highLightElement(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
//			highLightElement(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
//			highLightElement(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);
//
//		}
//		if (lblRe_Initiation_1.isDisplayed()) {
//			highLightElement(driver, lblRe_Initiation_1, "lblRe_Initiation_1", test);
//			highLightElement(driver, val_Re_Initiation_User_1, "val_Re_Initiation_User_1", test);
//			highLightElement(driver, val_Re_Initiation_Date_1, "val_Re_Initiation_Date_1", test);
//			highLightElement(driver, lblRemarks_Re_Initiation_1, "lblRemarks_Re_Initiation_1", test);
//			highLightElement(driver, val_Re_Initiation_Remarks_1, "val_Re_Initiation_Remarks_1", test);
//		}
		if (lblApproved_1.isDisplayed()) {
			highLightElement(driver, lblApproved_1, "lblApproved_1", test);
			highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
			highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
			highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
			highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);
		}

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);

		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
		scrollToViewElement(lbl_Department_InAT_Table);
		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		scrollToViewElement(val_NoOfCopies_InAT_Table);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);

		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		TimeUtil.shortWait();
		// Table Margins
		scrollToViewElement(marginTop);
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();

		scrollToViewElement(lbl_PageSize);
		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
		highLightElement(driver, val_PageSize, "val_PageSize", test);

		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);

//		scrollToViewElement(lbl_Format);
//		highLightElement(driver, lbl_Format, "lbl_Format", test);
		// -Highlight
		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format should be clicked", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked",
				"Format preview close button", "close button");
		TimeUtil.shortWait();
		scrollToViewElement(link_ExternalDocument);
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document should be clicked and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document should be clicked",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
		TimeUtil.shortWait();
		// Event section at preparation registration

		scrollToViewElement(lbl_FinalStatus_2);
		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_2, "label Events", test);

		scrollToViewElement(lblInitiated_1);
		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		scrollToViewElement(lblReturned_1);
		highLightElement(driver, lblReturned_1, "lblReturned_1", test);
		highLightElement(driver, val_Returned_User_1, "val_Returned_User_1 skumar4", test);
		highLightElement(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightElement(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightElement(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);

		scrollToViewElement(lblRe_Initiation_1);
		highLightElement(driver, lblRe_Initiation_1, "lblRe_Initiation_1", test);
		highLightElement(driver, val_Re_Initiation_User_1, "val_Re_Initiation_User_1", test);
		highLightElement(driver, val_Re_Initiation_Date_1, "val_Re_Initiation_Date_1", test);
		highLightElement(driver, lblRemarks_Re_Initiation_1, "lblRemarks_Re_Initiation_1", test);
		highLightElement(driver, val_Re_Initiation_Remarks_1, "val_Re_Initiation_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);

		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
		 */
		TimeUtil.mediumWait();
//		waitForElementVisibile(hyperLink_Approval_CompleteAT_ReffDoc);
		click3(hyperLink_Approval_CompleteAT_ReffDoc,
				"Click ‘View’ hyperlink under‘Complete Audit Trails’ column of ‘Associate Document’.",
				"'Audit Trails’ should be clicked and screen should be displayed.<div><b>*</b> the ‘No. of Approvals Required’ should be read as ‘1’ and ‘No. of Approvals Completed’ should be read as ‘0’.",
				" Audit Trails’and screen is displayed.<div><b>*</b>, the ‘No. of Approvals Required’ is read as ‘1’ and ‘No. of Approvals Completed’ is read as ‘0’.",
				"View hyperlink");
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);

		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
		scrollToViewElement(lbl_UniqueCodeDefinition);
		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);

		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//		scrollToViewElement(lbl_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

//		scrollToViewElement(lblInitiated_1);
//		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
//		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
//		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
//		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
//		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
		scrollToViewElement(val_DistributionDepartments);
		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);

		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		scrollToViewElement(lbl_NoOfCopies_InAT_Table);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
		scrollToViewElement(lbl_AllowToView_InAT_Table);
		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);

		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format should be clicked.", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked.",
				"Format preview close button", "close button");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document should be clicked. and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.mediumWait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "Close External Document",
				"Close External Document should be clicked.", "Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		scrollUpPage(driver);
		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(lblInitiated_2);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);

		scrollToViewElement(lblReturned_1);
		highLightElement(driver, lblReturned_1, "lblReturned_1", test);
		highLightElement(driver, val_Returned_User_1, "val_Returned_User_1 skumar4", test);
		highLightElement(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightElement(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightElement(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);

		scrollToViewElement(lblRe_Initiation_1);
		highLightElement(driver, lblRe_Initiation_1, "lblRe_Initiation_1", test);
		highLightElement(driver, val_Re_Initiation_User_1, "val_Re_Initiation_User_1", test);
		highLightElement(driver, val_Re_Initiation_Date_1, "val_Re_Initiation_Date_1", test);
		highLightElement(driver, lblRemarks_Re_Initiation_1, "lblRemarks_Re_Initiation_1", test);
		highLightElement(driver, val_Re_Initiation_Remarks_1, "val_Re_Initiation_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.shortWait();
		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
//------------------------------------------------------------------------------------------------------------------------
//------------------------------------------------------------------------------------------------------------
		TimeUtil.mediumWait();
		click3(link_MainDocViewReviewComment_td7, "click ‘View/Comment’ hyperlink under ‘Review Comments’ column.",
				"‘Preview’ window of the uploaded ‘Main and Associated Documents’ should be displayed with its ‘Change History’ documents.",
				"‘Preview’ window of the uploaded ‘Main and Associated Documents’ is displayed with its ‘Change History’ documents.",
				"review/comment link");
		TimeUtil.longwait();
		driver.switchTo().frame(0);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b> "
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click(hyperLinkAssociatePreviewApprovalAuditAssociate, "Associate document preview hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
				"Associate document change history preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btn_Close_ReviewComments_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		// --------------------------------------------------------------------------------------------------------------
		// Highlighted element in review/comment pop-up
		TimeUtil.mediumWait();
		waitForElementVisibile(linkReviewComment_S);
		TimeUtil.shortWait();
		click3(linkReviewComment_S, "‘View Review Comment(s)’ hyperlink.",
				"‘Review Comments TrackSheet’ should be clicked and screen should be opened.</div><div><b>*</b> Drop down should be available to select the respected cycles with ‘Cycle No:(All Cycles, Cycle 0, …)’ as heading.<div><b>*</b>‘Export To Excel’ option should be available to export the comments",
				"‘Review Comments TrackSheet’and screen is opened.", "Review/Comments hyperlink");
		driver.switchTo().frame(1);
		highLightElement(driver, heading_ReviewComment_TrackSheet, "heading_ReviewComment_TrackSheet", test);
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number should be clicked.",
				"drop down Cycle Number", "Cycle Number");
		click3(ddAllCycles, "drop down option 'all cycles'", "drop down option 'all cycles' should be clicked.",
				"drop down option 'all cycles'", "All cycles");
		TimeUtil.shortWait();
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number should be clicked.",
				"drop down Cycle Number", "Cycle Number");
		click3(ddCycle0, "drop down option 'zero cycle'", "drop down option 'zero cycle' should be clicked.",
				"drop down option 'zero cycle'", "zero cycle");
		TimeUtil.shortWait();
		highLightElement(driver, lblMainDocTitle, "lblMainDocTitle", test);
		highLightElement(driver, lblDocument_UniqueCode, "lblDocument_UniqueCode", test);
		highLightElement(driver, valDocument_UniqueCode, "valDocument_UniqueCode", test);
		highLightElement(driver, lblDocument_Title, "lblDocument_Title", test);
		highLightElement(driver, valDocument_Title, "valDocument_Title", test);
		highLightElement(driver, lblassociateDocument, "lblassociateDocument", test);
		highLightElement(driver, lblDocument_UniqueCode_Associate, "lblDocument_UniqueCode_Associate", test);
		highLightElement(driver, valDocument_UniqueCode_Associate, "valDocument_UniqueCode_Associate", test);
		highLightElement(driver, lblDocument_Title_Associate, "lblDocument_Title_Associate", test);
		highLightElement(driver, valDocument_Title_Associate, "valDocument_Title_Associate", test);
		TimeUtil.shortWait();
		scrollToViewElement(btnExportToExcel);
		highLightElement(driver, btnExportToExcel, "btnExportToExcel", test);
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btn_CloseViewReviewComment, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// driver.switchTo().frame(0);
//		waitForElementVisibile(labelDecision);
//		highLightElement(driver, labelDecision, "labelDecision", test);
		highLightElement(driver, labelbtnReturn, "labelbtnReturn", test);
		click3(rdobtnReturn, CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonReturn_Str.getValue(), CommonStrings.RadioButtonReturn_Str.getValue());
		highLightElement(driver, labelbtnApprove, "labelbtnApprove", test);
		click3(rdobtnApprove, CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonApproval_Str.getValue(), CommonStrings.RadioButtonApproval_Str.getValue());
		highLightElement(driver, labelRemarks_Reason, "labelRemarks_Reason", test);
		sendKeys(txtAreaRemarks, "enter remarks for Approval stage", testData.get("remarks"),
				"should be enter remarks for Approval stage", "enter remarks for Approval stage", "remarks");
		TimeUtil.shortWait();
		click3(linkRemarksAdd_Standard_Reasons, "add hyperlink for standard remarks/reasons",
				"add hyperlink for standard remarks/reasons should be clicked.",
				"add hyperlink for standard remarks/reasons", "add hyperlink");
		waitForElementVisibile(lblRemarks_ReasonHeading);
		highLightElement(driver, lblRemarks_ReasonHeading, "lblRemarks_ReasonHeading in standard remarks", test);
		click3(button_StandardReason_SearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		sendKeys(InputField_StandardReason, "Enter valid standard remarks/reasons", "Approved",
				"Should be Enter valid standard remarks/reasons", "Should be Enter valid standard remarks/reasons",
				"input field remarks reasons");
		TimeUtil.shortWait();
//		waitForElementVisibile(lblRemarks_Reason_SubHeading);
//		highLightElement(driver, lblRemarks_Reason_SubHeading, "lblRemarks_Reason_SubHeading in standard remarks",
//				test);
		TimeUtil.shortWait();
		click3(radioButton_Approved_Reason, "radio button 'Approved' option",
				"radio button 'Approved' option should be clicked.", "radio button 'Approved' option",
				"approved button");
		click3(buttonAdd_Approved_Reason, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue(), CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue());
		TimeUtil.shortWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Approverpwd_SSD"));// epiqpwd
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		// -Approval page Audit Trails with main and associate document
		// ---------------------------------------------------------------------
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), CommonStrings.DocsIqIcon_DSC.getValue());
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsDocPreparation, CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AR.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue());
		switchToBodyFrame(driver);
		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
		TimeUtil.shortWait();
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu should be clicked.",
				"'Doc. Unique Code'Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'", testData.get("uniqueCodeValue").trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		// ----------------------------------------------------------
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
//		waitForElementVisibile(headingDocument_PreparationAuditTrails);
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim());
		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim());

//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		scrollToViewElement(margin_Left);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		scrollToViewElement(val_PageSizeAT);
		highLightElement(driver, lbl_PageSizeAT, "lbl_PageSizeAT", test);
		verifyExactCaption(val_PageSizeAT, testData.get("sizeOfPage"), testData.get("sizeOfPage"));// Page Size
		scrollToViewElement(val_Work_flowAT);
		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("format"), testData.get("format")); // Format Hyper link

		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", "close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
		waitForElementVisibile(link_ExternalDocument);
		click(link_ExternalDocument, "link_ExternalDocument");
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, Constants.DOCUMENT_WRITER_TASKeSIGNED_BY,
				Constants.DOCUMENT_WRITER_TASKeSIGNED_BY);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		highLightEle(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightEle(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightEle(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightEle(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightEle(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		TimeUtil.shortWait();
		highLightEle(driver, lblReturned_1, "lblReturned_1", test);
		highLightEle(driver, val_Returned_User_1, "val_Returned_User_1", test);
		highLightEle(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightEle(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightEle(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);

		TimeUtil.shortWait();
		scrollToViewElement(lblRe_Initiation_1);
		highLightEle(driver, lblRe_Initiation_1, "lblRe_Initiation_1", test);
		highLightEle(driver, val_Re_Initiation_User_1, "val_Re_Initiation_User_1", test);
		highLightEle(driver, val_Re_Initiation_Date_1, "val_Re_Initiation_Date_1", test);
		highLightEle(driver, lblRemarks_Re_Initiation_1, "lblRemarks_Re_Initiation_1", test);
		highLightEle(driver, val_Re_Initiation_Remarks_1, "val_Re_Initiation_Remarks_1", test);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
				Constants.NoOF_APPROVALS_COMPLETEDAS1);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
		// Audit Trails for Associate Doc ------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(displayedRecord_AssoDoc, "displayed record for associte document",
				"displayed record for associte document", "displayed record for associte document",
				" displayed record");
		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);

		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);// associate doc unique code

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);// associate doc title

//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("associateFormat"), testData.get("associateFormat")); // Format
																													// Hyper
																													// link

		click3(linkFormat, "link format preview", "link format preview", "link format preview", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "hyperlink");
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.longwait();
		scrollDownMethodUsingFor100MB();
		scrollUpMethodUsingFor100MB();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, initEsignUserName, initEsignUserName);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

		scrollToViewElement(lblInitiated_1);
		highLightEle(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightEle(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightEle(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightEle(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightEle(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		TimeUtil.shortWait();
		highLightEle(driver, lblReturned_1, "lblReturned_1", test);
		highLightEle(driver, val_Returned_User_1, "val_Returned_User_1", test);
		highLightEle(driver, val_Returned_Date_1, "val_Returned_Date_1", test);
		highLightEle(driver, lblRemarks_Returned_1, "lblRemarks_Returned_1", test);
		highLightEle(driver, val_Returned_Remarks_1, "val_Returned_Remarks_1", test);

		TimeUtil.shortWait();
		scrollToViewElement(lblRe_Initiation_1);
		highLightEle(driver, lblRe_Initiation_1, "lblRe_Initiation_1", test);
		highLightEle(driver, val_Re_Initiation_User_1, "val_Re_Initiation_User_1", test);
		highLightEle(driver, val_Re_Initiation_Date_1, "val_Re_Initiation_Date_1", test);
		highLightEle(driver, lblRemarks_Re_Initiation_1, "lblRemarks_Re_Initiation_1", test);
		highLightEle(driver, val_Re_Initiation_Remarks_1, "val_Re_Initiation_Remarks_1", test);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
				Constants.NoOF_APPROVALS_COMPLETEDAS1);
		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// -----------------------------------------------------------------------

	}

	/*
	 * Method for Document preparation registration initiation for editing of word
	 * file with additional data with approval Audit trails Validation
	 * 
	 */
	public void Document320PrepRegistrationWithEditingOfAdditionalData_ApprovalAuditTrails(
			HashMap<String, String> testData) throws Throwable {

		TimeUtil.mediumWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();

//		myTaskAuditTrailsFieldValidation(lblDocRecordPerPage, inputTxtRecordPerPage, errMsgRecordPerPage,
//				btnAdvanceSearch, btnApply, inputTxtPageNumBox, lblDocPageNumBoxtxt, errMsgPageNumber,
//				msgDisplayNoDataAvailable);
		// -------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title'Menu", "'Doc. Title'Menu", "'Doc. Title'Menu", "Doc. Title");
		sendKeys(txtBoxDescription, "Search with valid‘Doc. Title'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				"Should be search with valid ‘Doc. Title'", "‘Doc. Title' and getting required record", "Doc. Title");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
//				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
//				btnAdvanceSearch);
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu",
				"‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		TimeUtil.shortWait();
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());

		// Return Page element
		waitForElementVisibile(lblApprovalPageHeading);
		highLightElement(driver, lblApprovalPageHeading, "lblApprovalPageHeading", test);
		waitForElementVisibile(lblApprovalPage_SubHeading);
		highLightElement(driver, lblApprovalPage_SubHeading, "lblApprovalPage_SubHeading", test);

		// Next Page
		highLightElement(driver, rowDocumentPreparation2, "rowDocumentPreparation2", test);
		highLightElement(driver, rowDocumentPreparation, "rowDocumentPreparation", test);

		/*
		 * complete Audit trails for main and Associate document Elements with hyperlink
		 * complete Audit Trails-- view For Main doc
		 */

		// Complete Audit Trails
		TimeUtil.mediumWait();
		waitForElementVisibile(hyperLink_Approval_CompleteAT_MainDoc);
		click3(hyperLink_Approval_CompleteAT_MainDoc,
				"Click ‘View’ hyperlink under‘Complete Audit Trails’ column of ‘Main Document’.",
				"'Audit Trails’and screen should be displayed.<div><b>*</b> the ‘No. of Approvals Required’ should be read as ‘1’ and ‘No. of Approvals Completed’ should be read as ‘0’.",
				" Audit Trails’and screen is displayed.<div><b>*</b>, the ‘No. of Approvals Required’ is read as ‘1’ and ‘No. of Approvals Completed’ is read as ‘0’.",
				"View hyperlink");
		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);
		scrollToViewElement(val_DocumentVersionType);
		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);

		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);
		scrollToViewElement(lbl_DocumentBaseCode);
		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//		scrollToViewElement(val_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

		scrollToViewElement(lblInitiated_1);

		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);

		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);
		scrollToViewElement(lbl_Department_InAT_Table);
		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		scrollToViewElement(val_NoOfCopies_InAT_Table);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);

		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		TimeUtil.shortWait();
		// Table Margins
		scrollToViewElement(marginTop);
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		TimeUtil.shortWait();

		scrollToViewElement(lbl_PageSize);
		highLightElement(driver, lbl_PageSize, "lbl_PageSize", test);
		highLightElement(driver, val_PageSize, "val_PageSize", test);

		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);

//		scrollToViewElement(lbl_Format);
//		highLightElement(driver, lbl_Format, "lbl_Format", test);
		// -Highlight
		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format should be clicked", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked",
				"Format preview close button", "close button");
		TimeUtil.shortWait();
		scrollToViewElement(link_ExternalDocument);
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document should be clicked and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "Close External Document", "Close External Document should be clicked",
				"Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
		TimeUtil.shortWait();
		// Event section at preparation registration

		scrollToViewElement(lbl_FinalStatus_2);
		highLightElement(driver, lbl_FinalStatus_2, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_2, "label Events", test);

		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		scrollToViewElement(lblApproved_1);
		highLightElement(driver, lblApproved_1, "lblApproved_1", test);
		highLightElement(driver, val_Approved_User_1, "val_Approved_User_1", test);
		highLightElement(driver, val_Approved_Date_1, "val_Approved_Date_1", test);
		highLightElement(driver, lblRemarks_Approved_1, "lblRemarks_Approved_1", test);
		highLightElement(driver, val_Approved_Remarks_1, "val_Approved_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);

		waitForElementVisibile(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
		 */
		TimeUtil.mediumWait();
//		waitForElementVisibile(hyperLink_Approval_CompleteAT_ReffDoc);
		click3(hyperLink_Approval_CompleteAT_ReffDoc,
				"Click ‘View’ hyperlink under‘Complete Audit Trails’ column of ‘Associate Document’.",
				"'Audit Trails’ should be clicked and screen should be displayed.<div><b>*</b> the ‘No. of Approvals Required’ should be read as ‘1’ and ‘No. of Approvals Completed’ should be read as ‘0’.",
				" Audit Trails’and screen is displayed.<div><b>*</b>, the ‘No. of Approvals Required’ is read as ‘1’ and ‘No. of Approvals Completed’ is read as ‘0’.",
				"View hyperlink");
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		highLightElement(driver, lbl_DocumentType, "label DocumentType", test);
		highLightElement(driver, val_DocumentType, "val_DocumentType", test);

		highLightElement(driver, lbl_DepartmentType, "lbl_DepartmentType", test);
		highLightElement(driver, valDepartmentType, "valDepartmentType", test);

		highLightElement(driver, lbl_DocumentRepositorySection, "lbl_DocumentRepositorySection", test);
		highLightElement(driver, val_DocumentRepositorySection, "val_DocumentRepositorySection", test);

		highLightElement(driver, lbl_DepartmentName, "lbl_DepartmentName", test);
		highLightElement(driver, val_DepartmentName, "val_DepartmentName", test);

		highLightElement(driver, lbl_DocumentVersionType, "lbl_DocumentVersionType", test);
		highLightElement(driver, val_DocumentVersionType, "val_DocumentVersionType", test);

		highLightElement(driver, lbl_InitialDocumentTitle, "lbl_InitialDocumentTitle", test);
		highLightElement(driver, val_InitialDocumentTitle, "val_InitialDocumentTitle", test);

		highLightElement(driver, lbl_FinalDocumentTitle, "lbl_FinalDocumentTitle", test);
		highLightElement(driver, val_FinalDocumentTitle, "val_FinalDocumentTitle", test);
		scrollToViewElement(lbl_UniqueCodeDefinition);
		highLightElement(driver, lbl_UniqueCodeDefinition, "lbl_UniqueCodeDefinition", test);
		highLightElement(driver, val_UniqueCodeDefinition, "val_UniqueCodeDefinition", test);

		highLightElement(driver, lbl_DocumentBaseCode, "lbl_DocumentBaseCode", test);
		highLightElement(driver, val_DocumentBaseCode, "val_DocumentBaseCode", test);

		highLightElement(driver, lbl_DocumentUniqueCode, "lbl_DocumentUniqueCode", test);
		highLightElement(driver, val_DocumentUniqueCode, "val_DocumentUniqueCode", test);
//		scrollToViewElement(lbl_Product);
//		highLightElement(driver, lbl_Product, "lbl_Product", test);
//		highLightElement(driver, val_Product, "val_Product", test);

		highLightElement(driver, lbl_DocumentVersionNumber, "lbl_DocumentVersionNumber", test);
		highLightElement(driver, val_DocumentVersionNumber, "val_DocumentVersionNumber", test);

//		highLightElement(driver, lbl_Remark_sReason_s, "lbl_Remark_sReason_s", test);
//		highLightElement(driver, val_Remark_sReason_s, "val_Remark_sReason_s", test);

		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, "label FinalStatus for transaction", test);
		highLightElement(driver, lbl_Events_1, "label Events", test);

//		scrollToViewElement(lblInitiated_1);
//		highLightElement(driver, lblInitiated_1, "lblInitiated_1", test);
//		highLightElement(driver, val_Initiator_User_1, "val_Initiator_User_1", test);
//		highLightElement(driver, val_Initiated_Date_1, "val_Initiated_Date_1", test);
//		highLightElement(driver, lblRemarks_Initiate_1, "lblRemarks_Initiate_1", test);
//		highLightElement(driver, val_Initiated_Remarks_1, "val_Initiated_Remarks_1", test);

		highLightElement(driver, lbl_ValNoOfApprovalRequird1_1, "lbl_ValNoOfApprovalRequird1_1", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_1, "lbl_ValNoOfApprovalCompleted0_1", test);

		scrollToViewElement(lbl_CompleteATSubHeading_2);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_2, "lbl_CompleteATSubHeading_2", test);

		highLightElement(driver, lbl_UniqueCode, "lbl_UniqueCode", test);
		highLightElement(driver, val_UniqueCode, "val_UniqueCode", test);

		highLightElement(driver, lbl_DocumentTitle, "lbl_DocumentTitle", test);
		highLightElement(driver, val_DocumentTitle, "val_DocumentTitle", test);

//		highLightElement(driver, lbl_RevisionChangeDetails, "lbl_RevisionChangeDetails", test);
//		highLightElement(driver, val_RevisionChangeDetails, "val_RevisionChangeDetails", test);
		scrollToViewElement(val_DistributionDepartments);
		highLightElement(driver, lbl_DistributionDepartments, "lbl_DistributionDepartments", test);
		highLightElement(driver, val_DistributionDepartments, "val_DistributionDepartments", test);

		highLightElement(driver, lbl_Department_InAT_Table, "lbl_Department_InAT_Table", test);
		highLightElement(driver, val_Department_InAT_Table, "val_Department_InAT_Table", test);
		scrollToViewElement(lbl_NoOfCopies_InAT_Table);
		highLightElement(driver, lbl_NoOfCopies_InAT_Table, "lbl_NoOfCopies_InAT_Table", test);
		highLightElement(driver, val_NoOfCopies_InAT_Table, "val_NoOfCopies_InAT_Table", test);
		scrollToViewElement(lbl_AllowToView_InAT_Table);
		highLightElement(driver, lbl_AllowToView_InAT_Table, "lbl_AllowToView_InAT_Table", test);
		highLightElement(driver, val_AllowToView_InAT_Table, "val_AllowToView_InAT_Table", test);

		highLightElement(driver, lbl_WorkFlowAT, "lbl_WorkFlowAT", test);
		highLightElement(driver, val_WorkFlowAT, "val_WorkFlowAT", test);

		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format should be clicked.", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked.",
				"Format preview close button", "close button");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document should be clicked. and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "Preview document");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "Close External Document",
				"Close External Document should be clicked.", "Close External Document", "Close button");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		scrollUpPage(driver);
		scrollToViewElement(lbl_DocumentWriterTask_eSignedBy);
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(lblInitiated_1);

		scrollToViewElement(lblInitiated_2);
		highLightElement(driver, lblInitiated_2, "lblInitiated_2", test);
		highLightElement(driver, val_Initiator_User_2, "val_Initiator_User_2", test);
		highLightElement(driver, val_Initiated_Date_2, "val_Initiated_Date_2", test);
		highLightElement(driver, lblRemarks_Initiate_2, "lblRemarks_Initiate_2", test);
		highLightElement(driver, val_Initiated_Remarks_2, "val_Initiated_Remarks_2", test);
		TimeUtil.shortWait();
		scrollToViewElement(lbl_ValNoOfApprovalRequird1_2);
		highLightElement(driver, lbl_ValNoOfApprovalRequird1_2, "lbl_ValNoOfApprovalRequird1_2", test);
		highLightElement(driver, lbl_ValNoOfApprovalCompleted0_2, "lbl_ValNoOfApprovalCompleted0_2", test);
		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.shortWait();
		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
//------------------------------------------------------------------------------------------------------------------------
//------------------------------------------------------------------------------------------------------------
		TimeUtil.mediumWait();
		click3(link_MainDocViewReviewComment_td7, "click ‘View/Comment’ hyperlink under ‘Review Comments’ column.",
				"‘Preview’ window of the uploaded ‘Main and Associated Documents’ should be displayed with its ‘Change History’ documents.",
				"‘Preview’ window of the uploaded ‘Main and Associated Documents’ is displayed with its ‘Change History’ documents.",
				"review/comment link");
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b> "
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click(hyperLinkAssociatePreviewApprovalAudit, "Associate document preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate, " main document track changes preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate,
				"Associate document change history preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewAtViewComment,
				"Associate document change history preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click(hyperLinkChangeHistoryAssociatePreviewViewCommentTrackChanges,
				"Associate document change history preview hyperlink");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click3(btn_Close_ReviewComments_Doc, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		// --------------------------------------------------------------------------------------------------------------
		// Highlighted element in review/comment pop-up
		TimeUtil.mediumWait();
		waitForElementVisibile(linkReviewComment_S);
		TimeUtil.shortWait();
		click3(linkReviewComment_S, "‘View Review Comment(s)’ hyperlink.",
				"‘Review Comments TrackSheet’ should be clicked and screen should be opened.</div><div><b>*</b> Drop down should be available to select the respected cycles with ‘Cycle No:(All Cycles, Cycle 0, …)’ as heading.<div><b>*</b>‘Export To Excel’ option should be available to export the comments",
				"‘Review Comments TrackSheet’and screen is opened.", "Review/Comments hyperlink");
		driver.switchTo().frame(1);
		highLightElement(driver, heading_ReviewComment_TrackSheet, "heading_ReviewComment_TrackSheet", test);
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number should be clicked.",
				"drop down Cycle Number", "Cycle Number");
		click3(ddAllCycles, "drop down option 'all cycles'", "drop down option 'all cycles' should be clicked.",
				"drop down option 'all cycles'", "All cycles");
		TimeUtil.shortWait();
		click3(ddCycleNumber, "drop down Cycle Number", "drop down Cycle Number should be clicked.",
				"drop down Cycle Number", "Cycle Number");
		click3(ddCycle0, "drop down option 'zero cycle'", "drop down option 'zero cycle' should be clicked.",
				"drop down option 'zero cycle'", "zero cycle");
		TimeUtil.shortWait();
		highLightElement(driver, lblMainDocTitle, "lblMainDocTitle", test);
		highLightElement(driver, lblDocument_UniqueCode, "lblDocument_UniqueCode", test);
		highLightElement(driver, valDocument_UniqueCode, "valDocument_UniqueCode", test);
		highLightElement(driver, lblDocument_Title, "lblDocument_Title", test);
		highLightElement(driver, valDocument_Title, "valDocument_Title", test);
		highLightElement(driver, lblassociateDocument, "lblassociateDocument", test);
		highLightElement(driver, lblDocument_UniqueCode_Associate, "lblDocument_UniqueCode_Associate", test);
		highLightElement(driver, valDocument_UniqueCode_Associate, "valDocument_UniqueCode_Associate", test);
		highLightElement(driver, lblDocument_Title_Associate, "lblDocument_Title_Associate", test);
		highLightElement(driver, valDocument_Title_Associate, "valDocument_Title_Associate", test);
		TimeUtil.shortWait();
		scrollToViewElement(btnExportToExcel);
		highLightElement(driver, btnExportToExcel, "btnExportToExcel", test);
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btn_CloseViewReviewComment, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// driver.switchTo().frame(0);
//		waitForElementVisibile(labelDecision);
//		highLightElement(driver, labelDecision, "labelDecision", test);
		highLightElement(driver, labelbtnReturn, "labelbtnReturn", test);
		click3(rdobtnReturn, CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonReturn_Str.getValue(), CommonStrings.RadioButtonReturn_Str.getValue());
		highLightElement(driver, labelbtnApprove, "labelbtnApprove", test);
		click3(rdobtnApprove, CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonApproval_Str.getValue(), CommonStrings.RadioButtonApproval_Str.getValue());
		highLightElement(driver, labelRemarks_Reason, "labelRemarks_Reason", test);
		sendKeys(txtAreaRemarks, "enter remarks for Approval stage", testData.get("remarks"),
				"should be enter remarks for Approval stage", "enter remarks for Approval stage", "remarks");
		TimeUtil.shortWait();
		click3(linkRemarksAdd_Standard_Reasons, "add hyperlink for standard remarks/reasons",
				"add hyperlink for standard remarks/reasons should be clicked.",
				"add hyperlink for standard remarks/reasons", "add hyperlink");
		waitForElementVisibile(lblRemarks_ReasonHeading);
		highLightElement(driver, lblRemarks_ReasonHeading, "lblRemarks_ReasonHeading in standard remarks", test);
		click3(button_StandardReason_SearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		sendKeys(InputField_StandardReason, "Enter valid standard remarks/reasons", "Approved",
				"Should be Enter valid standard remarks/reasons", "Should be Enter valid standard remarks/reasons",
				"input field remarks reasons");
		TimeUtil.shortWait();
//		waitForElementVisibile(lblRemarks_Reason_SubHeading);
//		highLightElement(driver, lblRemarks_Reason_SubHeading, "lblRemarks_Reason_SubHeading in standard remarks",
//				test);
		TimeUtil.shortWait();
		click3(radioButton_Approved_Reason, "radio button 'Approved' option",
				"radio button 'Approved' option should be clicked.", "radio button 'Approved' option",
				"approved button");
		click3(buttonAdd_Approved_Reason, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue(), CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue());
		TimeUtil.shortWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Approverpwd_SSD"));// epiqpwd
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		// -Approval page Audit Trails with main and associate document
		// ---------------------------------------------------------------------
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), CommonStrings.DocsIqIcon_DSC.getValue());
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsDocPreparation, CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AC.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_AR.getValue(),
				CommonStrings.AuditTrailsDocumentPrepration_DSC.getValue());
		switchToBodyFrame(driver);
		highLightElement(driver, btnAdvanceSearch, "btnAdvanceSearch", test);
		TimeUtil.shortWait();
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon, btnApply,
				btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele, btnApply_Calendar_Date,
				btnAdvanceSearch);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code'Menu", "'Doc. Unique Code'Menu should be clicked.",
				"'Doc. Unique Code'Menu", "‘Doc. Unique Code'");
		sendKeys(txtBoxMainDocType, "Search with valid‘Doc. Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				"Should be  with valid‘Doc. Unique Code'", "‘Doc. Unique Code'", "‘Doc. Unique Code'");
		click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		// ----------------------------------------------------------
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
//		waitForElementVisibile(headingDocument_PreparationAuditTrails);
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim());

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim());

//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		// Table Margins
		highLightElement(driver, lbl_HeadingMargins, "lbl_HeadingMargins", test);
		highLightElement(driver, marginTop, "marginTop", test);
		highLightElement(driver, marginTop_Val, "marginTop_Val", test);
		highLightElement(driver, marginBottom, "marginBottom", test);
		highLightElement(driver, marginBottom_Val, "marginBottom_Val", test);
		scrollToViewElement(margin_Left);
		highLightElement(driver, margin_Left, "margin_Left", test);
		highLightElement(driver, marginLeft_Val, "marginLeft_Val", test);
		highLightElement(driver, marginRight, "marginRight", test);
		highLightElement(driver, marginRight_Val, "marginRight_Val", test);
		TimeUtil.shortWait();
		scrollToViewElement(margin_HeaderFromTop);
		highLightElement(driver, margin_HeaderFromTop, "margin_HeaderFromTop", test);
		highLightElement(driver, Margin_HeaderFromTop_Val, "Margin_HeaderFromTop_Val", test);
		highLightElement(driver, Margin_FooterFromBottom, "Margin_FooterFromBottom", test);
		highLightElement(driver, Margin_FooterFromBottom_Val, "Margin_FooterFromBottom_Val", test);
		scrollToViewElement(val_PageSizeAT);
		highLightElement(driver, lbl_PageSizeAT, "lbl_PageSizeAT", test);
		verifyExactCaption(val_PageSizeAT, testData.get("sizeOfPage"), testData.get("sizeOfPage"));// Page Size
		scrollToViewElement(val_Work_flowAT);
		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("format"), testData.get("format")); // Format Hyper link
		click3(linkFormat, "Link Format", "Link Format", "Link Format", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button",
				"Format preview close button", "close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
		waitForElementVisibile(link_ExternalDocument);
		click(link_ExternalDocument, "link_ExternalDocument");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");

		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
//		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, initEsignUserName, initEsignUserName);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);
//
//		auditTrailReturned(lblReturned_1, val_Returned_User_1, val_Returned_Date_1, lblRemarks_Returned_1,
//				val_Returned_Remarks_1);
//
//		auditTrailReInitiated(lblRe_Initiation_1, val_Re_Initiation_User_1, val_Re_Initiation_Date_1,
//				lblRemarks_Re_Initiation_1, val_Re_Initiation_Remarks_1);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
				Constants.NoOF_APPROVALS_COMPLETEDAS1);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
		// Audit Trails for Associate Doc ------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(displayedRecord_AssoDoc, "displayed record for associte document",
				"displayed record for associte document", "displayed record for associte document",
				" displayed record");
		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, headingDocument_PreparationAuditTrails,
				" Main Heading Audit trails Document_Preparation", test);

		highLightElement(driver, lbl_Unique_CodeAT, "lbl_Unique_CodeAT", test);
		verifyExactCaption(val_Unique_CodeAT, initUniquecode + N, initUniquecode + N);// associate doc unique code

		highLightElement(driver, lbl_Document_TitleAT, "lbl_Document_TitleAT", test);
		verifyExactCaption(val_Document_TitleAT, initUniquecode, initUniquecode);// associate doc title

//		highLightElement(driver, lbl_Revision_Change_DetailsAT, "lbl_Revision_Change_DetailsAT", test);
//		verifyExactCaption(val_Revision_Change_DetailsAT, testData.get("revisionChangeDetails"),
//				testData.get("revisionChangeDetails"));

		highLightElement(driver, lbl_Distribution_DepartmentsAT, "lbl_Distribution_DepartmentsAT", test);
		verifyExactCaption(val_Distribution_DepartmentsAT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Work_flowAT, "lbl_Work_flowAT", test);
		verifyExactCaption(val_Work_flowAT, testData.get("workFlowCode"), testData.get("workFlowCode")); // WorkFlow

		scrollToViewElement(lbl_formatAT);
		highLightElement(driver, lbl_formatAT, "lbl_formatAT", test);
		verifyExactCaption(hyperlink_formatAT, testData.get("associateFormat"), testData.get("associateFormat")); // Format
																													// Hyper
																													// link

		click3(linkFormat, "link format preview", "link format preview", "link format preview", "Link Format");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnFormatPreviewClose, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_External_DocumentAT, "lbl_External_DocumentAT", test);
		click3(link_ExternalDocument, "Preview document button",
				"‘Preview’ of the document and display with changes made.",
				"‘Preview’ of the document and displayed with changes made.", "hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview should appeared",
				"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
						+ "change history document Preview is appeared",
				"change history docuemnt preview");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btn_Close_ReviewCommentsMain_Doc, "Document preview close button", "Document preview close button",
				"Document preview close button", "Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriter_Task_eSigned_ByAT, "lbl_DocumentWriter_Task_eSigned_ByAT", test);
//		verifyExactCaption(val_documentWriter_Task_eSigned_ByAT, initEsignUserName, initEsignUserName);// user name
		highLightElement(driver, lbl_Document_Writer_Task_eSigned_OnAT, "lbl_Document_Writer_Task_eSigned_OnAT", test);
//		Currentdate = getCurrentDate("MM/DD/YYYY");
		verifyCaptionContains(val_Document_Writer_Task_eSigned_OnAT, Currentdate, Currentdate);
		TimeUtil.shortWait();
		// -----------------------------------------------------------------
		// driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, "lbl_FinalStatus_1", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, "lbl_Events_1", test);

//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);
//
//		auditTrailReturned(lblReturned_1, val_Returned_User_1, val_Returned_Date_1, lblRemarks_Returned_1,
//				val_Returned_Remarks_1);
//
//		auditTrailReInitiated(lblRe_Initiation_1, val_Re_Initiation_User_1, val_Re_Initiation_Date_1,
//				lblRemarks_Re_Initiation_1, val_Re_Initiation_Remarks_1);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
				Constants.NoOF_APPROVALS_COMPLETEDAS1);
		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// -----------------------------------------------------------------------

	}

}
