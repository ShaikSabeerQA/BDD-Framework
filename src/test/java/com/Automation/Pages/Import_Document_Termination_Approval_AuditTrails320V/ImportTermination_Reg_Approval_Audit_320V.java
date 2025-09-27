package com.Automation.Pages.Import_Document_Termination_Approval_AuditTrails320V;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ImportRegistration_Approvaland_AuditTrails320V.Import_RegistrationInitiation;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class ImportTermination_Reg_Approval_Audit_320V extends ActionEngine {

	public static String initMainDocUniqueCode = "";
	public static String initAssociateDocUniqueCode = "";

	public static String mainDocUniqueCode;
	public static String AssociateDocUniqueCode;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

	}

	public static String getAssociateDocUniqueCode() {// Accessor

		return initAssociateDocUniqueCode;

	}

	public static void setMainDocUniqueCode2(String AssociateDocUniqueCode) {// Mutator

		initAssociateDocUniqueCode = AssociateDocUniqueCode;

	}

	JavascriptExecutor js = (JavascriptExecutor) driver;
	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Transactions_MENU0124']")
	WebElement import_TerminateMenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0124']")
	WebElement import_TerminateAuditMenu;

	@FindBy(xpath = "//span[text()='Import Document Termination']/parent::span")
	WebElement labelImportdocumentTerminationDocumentsList;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement clientsearchbutton;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement clientsearchtextbox;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement advancesearchbutton;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']")
	WebElement totalrecordcount;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement totalRecordCountMessage;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement buttonRecordsCountClose;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement textboxRecordPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement textboxPageNo;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement textboxSearchThisPage;

	@FindBy(id = "btnAdvSearch")
	WebElement AdvancedSearchbutton;

	@FindBy(id = "btnClientSearch")
	WebElement Searchbutton;
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	// search by Drop down
	@FindBy(id = "SrhDescription")
	WebElement dropdowndDocumenttitletextbox;

	@FindBy(id = "select2-SearchType-container")
	WebElement dropdowndSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdowndAppTopRecords;

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Document Unique Code']")
	WebElement dropdowndUniqCodelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Unique Code']")
	WebElement labeldropdowndUniqCode;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Document Title']")
	WebElement dropdowndocumentTitlelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Initiated Between']")
	WebElement dropdownInitiatedBetweenlabel;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dropdownsearchbytextbox;

	@FindBy(xpath = "//span[@class='select2-results']")
	WebElement dropdownsearchbyuniquecode;

	@FindBy(id = "SrhUniqueCode")
	WebElement dropdownsearchbyuniquecodetextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropdownInitiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement buttonApplyCal;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Document Unique Code']")
	WebElement documentUniquecodeLabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[1]")
	WebElement documentUniquecodeValue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Document Title']")
	WebElement documentTitleLabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[2]")
	WebElement documentTitleValue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Version Number']")
	WebElement versionNumberLabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[3]")
	WebElement versionNumberValue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Initiated By']")
	WebElement initiatedBylabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[4]")
	WebElement initiatedByValue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Initiated On']")
	WebElement initiatedOnlabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[5]")
	WebElement initiatedOnValue;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement importDocumentTerminationRegistrationInitiation;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button[2]")
	WebElement viewExistinglabel;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button")
	WebElement submitlabel;

	@FindBy(xpath = "//label[text()='Unique Code']")
	WebElement uniquecodelabel;

	@FindBy(xpath = "//label[text()='Unique Code']/following-sibling::div/child::input")
	WebElement uniquecodevalue;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement documentUniquecodelabel;

	@FindBy(xpath = "//label[text()='Document Unique Code']/following-sibling::div/child::label")
	WebElement documentUniquecodevalue;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement documentTitlelabel;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::div/child::label")
	WebElement documentTitlevalue;

	@FindBy(xpath = "//label[text()='Existing Document']")
	WebElement labelExistingdocument;

	@FindBy(xpath = "//label[text()='Existing Document']/following-sibling::div/child::a")
	WebElement existingdocumentviewhyperlink;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[1]")
	WebElement documentlistlabel;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td/a")
	WebElement maindocumenthyperlink;

	@FindBy(xpath = "//div[@class='modal-content']/child::div/child::span")
	WebElement buttonCloseExternalDocument;

	@FindBy(xpath = "//div[@id='TerPopupClsBtnid']/child::span")
	WebElement buttonCloseExternalDocumentAudit;

	@FindBy(xpath = "//label[text()='Effective From']")
	WebElement labelEffectiveFrom;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement labelAuditEffectiveFrom;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement valueAuditEffectiveFrom;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]")
	WebElement labelAuditReviewbefore;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement valueAuditReviewbefore;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement labelAuditChangecontrol;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valueAuditChangecontrol;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]")
	WebElement labelAuditReasons;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]/following-sibling::span")
	WebElement valueAuditReasons;

	@FindBy(xpath = "//label[text()='Effective From']/following-sibling::div/child::label")
	WebElement valueEffectiveFrom;

	@FindBy(xpath = "//label[text()='Review Before']")
	WebElement labelReviewBefore;

	@FindBy(xpath = "//label[text()='Review Before']/following-sibling::div/child::label")
	WebElement valueReviewBefore;

	@FindBy(xpath = "//label[text()='Change Control Number']")
	WebElement labelChangeControlNumber;

	@FindBy(xpath = "//label[text()='Change Control Number']/following-sibling::div/child::label")
	WebElement valueChangeControlNumber;

	@FindBy(xpath = "//label[text()='Reason(s)']")
	WebElement labelReasons;

	@FindBy(id = "ImportDocTermination_Reasons")
	WebElement reasonsTextbox;

	@FindBy(xpath = "//span[@class='float-left  field-validation-valid']/following-sibling::button")
	WebElement submitbutton;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(xpath = "//span[@class='float-left  field-validation-valid']/following-sibling::button[2]")
	WebElement viewExistingbutton;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	// .............................Import Termination
	// Approval..................................................................................

	@FindBy(xpath = "//a[text()='Approval']")
	WebElement importTerminationApprovalMenu;

	@FindBy(id = "DMS_Document Manager_Approval_MENU0124")
	WebElement importTerminationMenu;

	@FindBy(xpath = "//span[text()='Import Document Termination']/parent::span")
	WebElement labelImportDocumentTerminationApprovalTasks;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement labelImportTerminationApprovalUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valueImportTerminationApprovalUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement labelImportTerminationApprovalDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement valueImportTerminationApprovalDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement labelImportTerminationApprovalInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[3]")
	WebElement valueImportTerminationApprovalInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement labelImportTerminationApprovalInitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement valueImportTerminationApprovalInitiatedOn;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement labelImportDocumetTerminationRegistrationApproval;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement revisionolabel;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/following-sibling::span")
	WebElement registrationlabel;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]")
	WebElement labeluniquecode;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')]/following-sibling::span)[1]")
	WebElement valueuniquecode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement labelDocumentuniquecode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valueDocumentuniquecode;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement labelDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valueDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]")
	WebElement labelReferenceCode;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]/following-sibling::span")
	WebElement valueReferenceCode;

	@FindBy(xpath = "//label[contains(text(),'Existing Document')]")
	WebElement labelExistingDocument;

	@FindBy(xpath = "//label[contains(text(),'Existing Document')]/following-sibling::span/a")
	WebElement valueExistingDocument;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement effectiveFromlabel;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement effectiveFromvalue;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]")
	WebElement reviewBeforelabel;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement reviewBeforevalue;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement changeControlNumberlabel;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement changeControlNumbervalue;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]")
	WebElement reasonslabel;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]/following-sibling::span")
	WebElement reasonsvalue;

	@FindBy(xpath = "//div[@id='status-change-events']/h6[@id='status_heading1']")
	WebElement finalstatusinitiatedlabel;

	@FindBy(xpath = "//span[@id='caliber-sub-title-2']")
	WebElement eventslabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='status-message-1-0']")
	WebElement initiatedlabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-name-1-0']")
	WebElement initiatedvalue;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-0']")
	WebElement initiateddate;

	@FindBy(xpath = "//span[@id='event-text-1-0']")
	WebElement remarksreasonslabel;

	@FindBy(xpath = "//span[@id='event-text-1-0']/following-sibling::p[@id='progress-reports-1-0']")
	WebElement remarksreasonsvalue;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[1]")
	WebElement noofapprovalrequiredlabel;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[2]")
	WebElement noofapprovalcompletedlabel;

	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement labelDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement radiobuttonApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
	WebElement radiobuttonReturn;

	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement rdoDrop;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement labelReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea")
	WebElement textboxResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
	WebElement linkAdd;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement labelStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement buttonSearchIcon;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement textSearchBox;

	@FindBy(id = "Remarks_CloseBtn")
	WebElement buttonCloseApproval;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement labelResonsOrRemarksStandReasonsOrRemarks;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement radiobuttonApproved;

	// Dropped label
	@FindBy(xpath = "//input[@data-ucode='Dropped']/..")
	WebElement lblDropped;

	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement labelapproved;

	@FindBy(id = "status-message-1-1")
	WebElement labelapprovedAudit;

	@FindBy(id = "approve-name-1-1")
	WebElement valueapprovedAudit;

	@FindBy(id = "approve-date-1-1")
	WebElement dateapprovedAudit;

	@FindBy(id = "event-text-1-1")
	WebElement lableapprovedremarksAudit;

	@FindBy(id = "progress-reports-1-1")
	WebElement valueapprovedremarksAudit;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement approvedradiobutton;

	@FindBy(id = "Remarks_cancelBtn")
	WebElement buttonRemarksCancel;

	@FindBy(id = "Remarks_selectBtn")
	WebElement buttonAddRemarks;

	@FindBy(xpath = "(//div[@class='sub-page-layout-footer-actions'])[2]/child::button")
	WebElement ApproverSubmitbutton;

	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement labelImportTroubleshootApprovalUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valueImportTroubleshootAuditUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement referenceCodelabel;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement referenceCodevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement labelImportTroubleshootAuditDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement valueImportTroubleshootAuditDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement labelImportTroubleshootAuditInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[3]")
	WebElement valueImportTroubleshootAuditInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement labelImportTroubleshootAuditInitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement valueImportTroubleshootAuditInitiatedOn;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement labelImportTroubleshootAuditTrailslabel;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement closebuttonAuditTrails;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement revisionolabel1;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/following-sibling::span")
	WebElement registrationlabel1;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-name-1-1']")
	WebElement valueapproved;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-1']")
	WebElement dateapproved;

	@FindBy(xpath = "//span[@id='event-text-1-1']")
	WebElement labelapproverremarksreasons;

	@FindBy(xpath = "//span[@id='event-text-1-1']/following-sibling::p[@id='progress-reports-1-1']")
	WebElement valueapproverremarksreasons;

	// Document Preparation Request//...........................................

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Preparation Request']")
	WebElement docPrepRequest;
	@FindBy(id = "DMS_Document Manager_Transactions_MENU0001")
	WebElement docPreparationRequest;
	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
	WebElement searchThisPageTxtBox;
	@FindBy(id = "btnClientSearch")
	WebElement searchThisPagebtn;
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBoxClientSearch;
	@FindBy(id = "btnAdvSearch")
	WebElement docPrepReqAdvancedSearch;
	@FindBy(xpath = "//span[@id='btnTtlRcrds']/i")
	WebElement docPrepReqtotalRecordsCountBtn;
	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement ttlRcrdCountMsg;
	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement btnRcrdsCountCls;
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lbldocrecorsPerPage;
	@FindBy(id = "PageSize")
	WebElement docrecorsPerPage;
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lbldocpageNumBoxtxt;
	@FindBy(id = "PageNo")
	WebElement docpageNumBoxtxt;
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;
	@FindBy(id = "select2-SearchType-container")
	WebElement docsearchByDD;
	/*
	 * // Document preparation request-->search by-->arrow
	 *
	 * @FindBy(id = "select2-SearchType-container") WebElement docsearchByDD;
	 *
	 * //
	 */
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddTopRec;
	@FindBy(xpath = "//td[contains(text(),'Yam_MainDoc')]")
	WebElement searchByTopRec;
	@FindBy(xpath = "//li[text()='Main Document Type']")
	WebElement ddDocsearchBymainDoc;
	@FindBy(xpath = "//li[text()='Description']")
	WebElement ddDescription;
	@FindBy(id = "SrhUniqueCode")
	WebElement docPrepReqLiketxtBox;
	@FindBy(xpath = "//div[@id='SrhDiv2' and contains(text(),'Like')]")
	WebElement docPrepReqLiketxtBox2;
	@FindBy(id = "SrhDescription")
	WebElement docLikeTextBox;
	@FindBy(id = "displayBtn")
	WebElement docPrepReqApplyBtn;
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_Repository']/descendant::tbody/tr")
	WebElement selectiongRepo;
	@FindBy(xpath = "//th[text()='Main Document Type']")
	WebElement lblmainDocType;
	@FindBy(xpath = "//th[text()='Description']")
	WebElement lbldescription;
// Document Type
	@FindBy(xpath = "//label[text()=' Document Type ']")
	WebElement lbldocType;
// document type name
	@FindBy(id = "DocumentTypeLbl")
	WebElement docTypeName;
// department name
	@FindBy(xpath = "//label[text()=' Department Name ']")
	WebElement lblDeptName;
// document Version type
	@FindBy(xpath = "//label[@for='PreparationRequest_VersionType']")
	WebElement lblDeptVersionType;
// New Radio Button
	@FindBy(xpath = "//input[@id='VersionType_0']/.")
	WebElement rdoNewBtn;
// revision radio button
	@FindBy(xpath = "//label[text()='Revision']")
	WebElement rdorevisionbtn;
// Document Correction radio button
	@FindBy(xpath = "//input[@id='VersionType_6']/.")
	WebElement documentCorrectionRdoBtn;
// page Title
	@FindBy(xpath = "//span[text()=' Document Preparation Request ']/../..")
	WebElement pageTitle;;
// Document Unique Code
	@FindBy(xpath = "//label[text()=' Document Unique Code ']")
	WebElement lblDocUniqueCode;
// unique code (Running Number)
	@FindBy(id = "UniqueCodeLbl")
	WebElement docUniqueCodeType;

	@FindBy(xpath = "//input[@id='PreparationRequest_DocumentCode']")
	WebElement docuniquecodevalue;

// Document Version Number
	@FindBy(xpath = "//label[text()='Document Version Number']")
	WebElement lbldocVersionNum;
// PreparationRequestVersionNo
	@FindBy(id = "PreparationRequest_VersionNo")
	WebElement docPrepReqVerNum;
// Chnage control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']")
	WebElement lblChangeContronNum;
// textbox change control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']/following-sibling::input")
	WebElement txtChangeControlNum;
// enter value error
	@FindBy(id = "PreparationRequest_CcNo-error")
	WebElement errEnterValChnangeCntrlNum;
// ------------------------------------------------------REVIEW/APPROVE ASSIGNED
// TO--------------------------------------------------------------------------------------------------------
// approver title label
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0Code']/parent::div/preceding-sibling::label")
	WebElement lblApproverTitle;
// select value error
	@FindBy(xpath = "//input[@value='PreparationRequest']/following-sibling::span/span[text()='Select Value']")
	WebElement errAppSelectValue;
// approver ADD ITEM
	@FindBy(id = "btnModal_PreparationRequest_ToUserToGroup_0")
	WebElement docPrepReqapproverAddItem;
// approver work Type label
	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeApprover;
// Approver Assign to user
	@FindBy(id = "PreparationRequest_ToUserToGroup_0WorkType_A1_0")
	WebElement rdoAssignToUserApprover;
// Approver assign to group
	@FindBy(xpath = "//label[contains(text(),'Assign To Group')]")
	WebElement tabAssignToGrpApprover;
// approver add button
	@FindBy(xpath = "//button[contains(@id,'PreparationRequest_ToUserToGroup_0_selectBtn') and @class='caliber-button-primary']")
	WebElement btnAddApprover;
	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkFlowSelection;
	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeSubHeading;
	@FindBy(xpath = "//label[text()='Incharge']")
	WebElement lblInchargeSubHeading;
	@FindBy(xpath = "(//span[text()='User List'])[1]")
	WebElement lblUserListHeadingSingleUser;
	@FindBy(xpath = "//div[@id='PreparationRequest_UserList0']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUser;
	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserList;
	@FindBy(xpath = "//div[@id='ListTab_filter']/label/input[@class='form-control caliber-textbox d-block']")
	WebElement global_SearchArea;
	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0_CloseBtn']")
	WebElement btn_Close_User_list;
	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement btn_Add_AssignedtoUserApproval;
	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_0']")
	WebElement rdoBtn_AssignToUser;
	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_1']")
	WebElement rdoBtn_AssignToUserGroup;
	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0UserGrpDetBtn']")
	WebElement link_review_ApprovalGroup;
	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement btn_Cancel_ApprovalGroup;
	@FindBy(xpath = "//button[@id='btnModal_PreparationRequest_UserList0']")
	WebElement add_ItemSingle_User;
	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0btnClientSearch']")
	WebElement dd_Search_BoxUserList;
	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0btnClientSearch']")
	WebElement btn_AdvanceSearchUserList;
	@FindBy(xpath = "//span[@id='select2-PreparationRequest_UserList0_selectDdl-container']")
	WebElement dropDownapproverAssignedTo;
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users Name')]")
	WebElement dd_SelectUserLIst_ByUser;
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Role')]")
	WebElement dd_SelectUserLIst_ByRole;
	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_FindTxt']")
	WebElement txtBox_UserList;
	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_RecordLimit']/preceding-sibling::label")
	WebElement labelRecordLimit;
	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_RecordLimit']")
	WebElement textBoxRecordLimit;
	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_DisplayBtn']")
	WebElement btnApply_UserList;
	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUserSingle; // select by single user from users
	@FindBy(xpath = "//button[@id='PreparationRequest_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSingle; // select by single user from users add button
	@FindBy(xpath = "//button[@id='PreparationRequest_UserList0_cancelBtn']")
	WebElement btn_cancel;
	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSingle;
// approver add button
	@FindBy(id = "PreparationRequest_ToUserToGroup_0_selectBtn")
	WebElement btnAddApprover2;
// Final submit
	@FindBy(id = "btnConfirm_1")
	WebElement finalSubmitRevision;
	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;
	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;
// done button in esign
// Reviewer assigned to
	@FindBy(xpath = "//label[text()='Reviewer-1 Assigned To ']")
	WebElement reviewerAssignedTo;
// Error Message(Select Value)
	@FindBy(id = "PreparationRequest_ToUserToGroup_0Code-error")
	WebElement reviewerAssignedToErrMsg;
// Add item button (Reviewer assigned to)
	@FindBy(id = "btnModal_PreparationRequest_ToUserToGroup_0")
	WebElement btnAddItemReviewerAssignedTo;
// work selection label
	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkSelection;
// close button approver
	@FindBy(xpath = "//span[text()='Workflow Selection']/../following-sibling::span")
	WebElement btnCloseApp;
// work type label
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_ToUserToGroup_0']/div/div/label[text()=' Work Type ']")
	WebElement lblWorkType;
// work type Assign to user
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_R1_0']/.")
	WebElement rdoAssignToUser;
// Work type Assign to group
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_R1_1']/.")
	WebElement rdoAssignToGroups;
// label Review/Approver Group
	@FindBy(xpath = "//label[text()='Review/Approver Group']")
	WebElement lblReviewOrApproverGroup;
// label approver group name
	@FindBy(id = "PreparationRequest_ToUserToGroup_0UserGrpDetBtn")
	WebElement approverGroupName;
// label userList
	@FindBy(xpath = "//div[@id='usergrpdet-quickSearch']/../preceding-sibling::span/span")
	WebElement lblUserList;
// close pop upbutton
	@FindBy(id = "UserGroupDetCloseBtn")
	WebElement btnClosePopUp;
// label User name
	@FindBy(xpath = "//th[text()='User Name']")
	WebElement lblUserName;
// label role
	@FindBy(xpath = "//th[text()='Role']")
	WebElement lblRole;
// Names of approvers
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[1]")
	WebElement name1;
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]")
	WebElement name2;
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[3]")
	WebElement name3;
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[4]")
	WebElement name4;
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[5]")
	WebElement name5;
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[6]")
	WebElement name6;
// close button
	@FindBy(id = "UserGroupDetcancelBtn")
	WebElement btnClose;
// Add button Assign to group
	@FindBy(id = "PreparationRequest_ToUserToGroup_0_selectBtn")
	WebElement btnAddAssignToGroups;
// review /approve group
	@FindBy(id = "PreparationRequest_ToUserToGroup_0UserGrpDiv")
	WebElement reviewOrApproveGroup;
// ADD BUTTON (Reviewer assigned to)
	@FindBy(id = "PreparationRequest_ToUserToGroup_0_selectBtn")
	WebElement btnAddReviewerAssignedTo;
// ---------------------------------------------FILE ATTACHMENT
// ANY--------------------------------------------------------------------------------------------------------
// file attach (any) label
	@FindBy(xpath = "//label[text()=' File Attachment(s) If Any ']")
	WebElement lblFileAttachAny;
// add item button file attach any
	@FindBy(id = "btnModal_PreparationRequest_FileAttach")
	WebElement btnAddItemFileAttachAny;
// Docs iq document uploader Label file attach any
	@FindBy(xpath = "//span[text()='docs-iq Document Uploader ']")
	WebElement lblDocUploaderFileAttachAny;
// search button file attach any
	@FindBy(id = "PreparationRequest_FileAttachbtnClientSearch")
	WebElement btnSearchFileAttachAny;
// search button file attach any
	@FindBy(id = "PreparationRequest_FileAttachbtnAdvSearch")
	WebElement btnAdvSearchFileAttachAny;
// close button file attach any
	@FindBy(xpath = "//div[@class='sub-page-layout-search']/span")
	WebElement btnCloseFileAttachAny;
// search files label file attach any
	@FindBy(id = "PreparationRequest_FileAttachSearchFileTabBtn")
	WebElement lblSrchFileAttachAny;
// searchBy label file attach any
	@FindBy(xpath = "//select[@id='PreparationRequest_FileAttach_selectDdl']/../../label")
	WebElement lblSearchByFileAttachAny;
// search by Drop down file attach any
	@FindBy(id = "select2-PreparationRequest_FileAttach_selectDdl-container")
	WebElement ddSearchByFileAttachAny;
// Document code label file attach any
	@FindBy(xpath = "//li[text()='Document Code']")
	WebElement ddDocCodeFileAttachAny;
// Document Description file attach any
	@FindBy(xpath = "//li[text()='Document Description']")
	WebElement ddDocDesFileAttachAny;
// find label file attach any
	@FindBy(xpath = "//input[@id='PreparationRequest_FileAttach_FindTxt']/../../label")
	WebElement lblFindFileAttachAny;
// find textbox file attach any
	@FindBy(id = "PreparationRequest_FileAttach_FindTxt")
	WebElement txtFindFileAttachAny;
// label record limit file attach any
	@FindBy(xpath = "//input[@id='PreparationRequest_FileAttach_RecordLimit']/../label")
	WebElement lblRcrdLmtFileAttachAny;
// selected record files count
	@FindBy(xpath = "//span[@id='PreparationRequest_FileAttach_recordCount']/..")
	WebElement lblFileCountFileAttachAny;
// textbox record limit file attach any
	@FindBy(id = "PreparationRequest_FileAttach_RecordLimit")
	WebElement txtRcrdLmtFileAttachAny;
// Apply button file attach any
	@FindBy(id = "PreparationRequest_FileAttach_DisplayBtn")
	WebElement btnApplyFileAttachAny;
// document code label file attach any
	@FindBy(xpath = "//th[contains(text(),'Document Code')]")
	WebElement lblDocCodeFileAttachAny;
// document description label file attach any
	@FindBy(xpath = "//th[contains(text(),'Document Description')]")
	WebElement lblDocDesFileAttachAny;
	@FindBy(xpath = "//tr[@class='thead-bg']/th[1]")
	WebElement lblDocCodeFileAttachAnyy;
// document description label file attach any
	@FindBy(xpath = "//tr[@class='thead-bg']/th[2]")
	WebElement lblDocDesFileAttachAnyy;
// file name (document code) file attach any
	@FindBy(xpath = "//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm notselected']/../preceding-sibling::td[2]")
	WebElement nameFileAttachAny1;
// button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm
// notselected']/./preceding-sibling::td[1]
// file name (document description) file attach any
	@FindBy(xpath = "//td[contains(text(),'test')]")
	WebElement nameFileAttachAny2;
// add button file attach any
	@FindBy(xpath = "//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm notselected']")
	WebElement btnAddFileAttachAny;
// remove button file attach any
	@FindBy(xpath = "//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm selected']")
	WebElement btnRmvFileAttachAny;
// selected items file attach any
	@FindBy(xpath = "//th[text()=' Selected Items']")
	WebElement lblSelectditems;
// label clear all file attach any
	@FindBy(xpath = "//span[text()='Clear All']")
	WebElement lblClrAllFileAttachAny;
// cancel button file attach any
	@FindBy(id = "PreparationRequest_FileAttach_cancelBtn")
	WebElement btnCnclFileAttachAny;
// select button file attach any
	@FindBy(id = "PreparationRequest_FileAttach_selectBtn")
	WebElement btnSlctFileAttachAny;
// upload files label file attach any
	@FindBy(id = "PreparationRequest_FileAttachUploadFileTabBtn")
	WebElement lblUpldFilesAttachAny;
// Document code file attach any(Upload files)
	@FindBy(xpath = "//label[contains(text(),'Document Code')]")
	WebElement lblDocCodeUpldFile;
// Document code textbox file attach any(Upload files)
	@FindBy(id = "DocumentCode")
	WebElement txtDocCodeUpldFile;
// Document description file attach any(Upload files)
	@FindBy(xpath = "//label[contains(text(),'Document Description')]")
	WebElement lblDocDescUpldFile;
// Document code textbox file attach any(Upload files)
	@FindBy(id = "DocumentDesc")
	WebElement txtDocDescUpldFile;
// keywords label file attach any(Upload files)
	@FindBy(xpath = "//input[@id='KeyWords']/preceding-sibling::label")
	WebElement lblKeyWrdsUpldFile;
// keywords textbox file attach any(Upload files)
	@FindBy(id = "KeyWords")
	WebElement txtKeyWrdsUpldFile;
// File upload label file attach any(Upload files)
	@FindBy(xpath = "//label[text()='File To Upload']")
	WebElement lblFileUpload;
// Choose file (file attach any(Upload files))
	@FindBy(xpath = "//label[text()='Choose File']")
	WebElement choosefileUpldFile;
// file name (file attach any(Upload files))
	@FindBy(xpath = "//div[@class='file-select-name']/span")
	WebElement fileNameUpldFile;
// Upload button (file attach any(Upload files))
	@FindBy(id = "PreparationRequest_FileAttach_submitBtn")
	WebElement btnUpload;
// text after file upload
	@FindBy(xpath = "//div[@class='sweet-alert showSweetAlert visible']")
	WebElement txtMessageupload;
// ok button
	@FindBy(className = "confirm")
	WebElement btnOkUpload;
// advanced search button in file attachment any
	@FindBy(id = "PreparationRequest_FileAttachbtnAdvSearch")
	WebElement advSearchFIleAttchAny;
// cancel button (file attach any(Upload files))
	@FindBy(xpath = "//div[@id='PreparationRequest_FileAttachquickSearch']/following-sibling::span")
	WebElement btnCancelUpldFile;
// ------------------------------------------------------------DEPARTMENT
// TYPE-----------------------------------------------------------------------------------------
// Department type label
	@FindBy(xpath = "//label[text()=' Department Type ']")
	WebElement lblDeptType;
// Department
	@FindBy(xpath = "//label[text()='Department']")
	WebElement deptname;
// --------------------------------------------------REPOSITORY/SECTION---------------------------------------------------------------------------------------------
// label repository/section
	@FindBy(xpath = "//label[text()='Repository / Section']")
	WebElement lblRepositoryOrSection;
// repository/section ADD ITEM BUTTON
	@FindBy(id = "btnModal_PreparationRequest_Repository")
	WebElement btnAddItemrepositoryOrSection;
// Select value error at repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_Section']/preceding-sibling::span")
	WebElement errSelectValrepositorysection;
// Document Repository List
	@FindBy(xpath = "//span[text()='Document Repository List']")
	WebElement lblDocRepoList;
// Search Button repository/section
	@FindBy(id = "PreparationRequest_RepositorybtnClientSearch")
	WebElement btnSearchrepositorysection;
	@FindBy(xpath = "//div[@id='PreparationRequest_Repositoryquick-search-div']/descendant::input")
	WebElement globalSearchRepoOrSec;
// advanced search repository/section
	@FindBy(id = "PreparationRequest_RepositorybtnAdvSearch")
	WebElement advancedSearchRepoOrSect;
// Cross button repository/section
	@FindBy(id = "PreparationRequest_Repository_CloseBtn")
	WebElement btnCrossRepoOrSect;
// Search by in repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_filterpanel']//label[text()='Search By']")
	WebElement searchbyRepositoryOrSection;
// Search by drop down in repository/section
	@FindBy(id = "select2-PreparationRequest_Repository_selectDdl-container")
	WebElement dDSearchbyRepositoryOrSection;
// textBox For Title Search repository/section
	@FindBy(className = "select2-search__field")
	WebElement txtTItlerepositorysection;
// Document Repository ID repository/section
	@FindBy(xpath = "//li[text()='Document Repository ID']")
	WebElement ddDocRepoID;
// TITLE in repository/section
// @FindBy(xpath = "//li[@class='select2-results__option
// select2-results__option--highlighted' and text()='Title']")
	@FindBy(xpath = "//ul[@id='select2-PreparationRequest_Repository_selectDdl-results']/li[text()='Title']")
	WebElement dDTitleRepoOrSec;
// FIND label in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_FindTxt']/../label")
	WebElement lblPrepReq_Repo_find;
// find by textbox
	@FindBy(id = "PreparationRequest_Repository_FindTxt")
	WebElement txtBoxfind;
// record limit in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_RecordLimit']/preceding-sibling::label")
	WebElement lblRecordLimitRepositoryOrSection;
// record limit textbox in repository/section
	@FindBy(id = "PreparationRequest_Repository_RecordLimit")
	WebElement txtRecordLimit;
// apply button
	@FindBy(id = "PreparationRequest_Repository_DisplayBtn")
	WebElement btnApplyRepoOrSec;
// label document repository id
	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[1]")
	WebElement lblDocumentRepositoryId;
// label title repository/section
	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[2]")
	WebElement lblTitle;
// repository name repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_filterpanel']/following-sibling::div/descendant::tbody/tr/td")
	WebElement lblrepoName;
// Section list repository/section
	@FindBy(xpath = "//span[text()='Section List']")
	WebElement lblSecList;
// section list cross button
	@FindBy(id = "PreparationRequest_Repository_Section_CloseBtn")
	WebElement btnCrossSecList;
// section id label repository/section
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_Repository_Section']/div/table/thead/tr/th[text()='Section ID']")
	WebElement lblSectionID;
// section title repository/section
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_Repository_Section']/div/table/thead/tr/th[text()='Section Title']")
	WebElement lblSectionTitle;
// radio button repository/section
	@FindBy(xpath = "(//input[@name='recordSelection'])[1]")
	WebElement rdoRepoOrSec;
// cancel button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_cancelBtn")
	WebElement btnCancel;
// add button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_selectBtn")
	WebElement btnAddSectionList;
// --------------------------------------------EXISTING VERSION
// DOCUMENT-------------------------------------------------------------------------------------------------------------------------------------------------------
// Existing version document label
	@FindBy(xpath = "//label[text()=' Existing Version Document ']")
	WebElement lblExtDocVersion;
// Existing version Document---->ADD Item
	@FindBy(id = "btnModal_PreparationRequest_PrevVerPreReq")
	WebElement existingVersionDocumentAddItem;
// existing version document SELECT VALUE ERROR
	@FindBy(xpath = "//span[@id='PreparationRequest_PrevVerPreReqAulId-error' and text()='Select Value']")
	WebElement selectVluErrExistingVersionDocument;
// ERROR MESSAGE : when we not select repository/section before going into
// existing version document(MODIFICATION REQUIRED)
	@FindBy(xpath = "//span[text()='Select Value For: Repository / Section']")
	WebElement errMsg;
// Document list label Existing version document
	@FindBy(xpath = "//span[text()='Document List']")
	WebElement lblDocListExiVerDoc;
// search button Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReqbtnClientSearch")
	WebElement btnSearchExiVerDoc;
// Advanced search Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReqbtnAdvSearch")
	WebElement btnAdvancedExiVerDoc;
// close button Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_CloseBtn")
	WebElement btnCloseExiVerDoc;
// Search by in Existing version document
	@FindBy(xpath = "//select[@id='PreparationRequest_PrevVerPreReq_selectDdl']/../label")
	WebElement searchBYExiVerDoc;
// search by drop down Existing version document¬¬¬¬¬¬¬
	@FindBy(xpath = "//span[text()='Document Unique Code']")
	WebElement ddSearchByExiVerDoc;
// drop down document unique code Existing version document
	@FindBy(xpath = "//li[text()='Document Unique Code']")
	WebElement ddDocUniqCodeExiVerDoc;
// drop down document title Existing version document
	@FindBy(xpath = "//li[text()='Document Title']")
	WebElement ddDocTitleExiVerDoc;
// find label in Existing version document
	@FindBy(xpath = "//input[@id='PreparationRequest_PrevVerPreReq_FindTxt']/preceding-sibling::label")
	WebElement lblfndInExiVerDoc;
// find textbox Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_FindTxt")
	WebElement txtFindByExiVerDoc;
// Document Unique code label
	@FindBy(xpath = "//th[text()='Document Unique Code']")
	WebElement lblDocUniqCodeExiVerDoc;
// label Document title
	@FindBy(xpath = "//th[text()='Document Title']")
	WebElement lblDocTitleExiVerDoc;
// label Version No
	@FindBy(xpath = "//th[text()='Version No.']")
	WebElement lblVersionNOExiVerDoc;
// label Effective Form
	@FindBy(xpath = "//th[text()='Effective From']")
	WebElement lblEffectiveFormExiVerDoc;
// label review before
	@FindBy(xpath = "//th[text()='Review Before']")
	WebElement lblRevwBfrExiVerDoc;
// record limit in Existing version document
	@FindBy(xpath = "//input[@id='PreparationRequest_PrevVerPreReq_RecordLimit']/preceding-sibling::label")
	WebElement recordLimitExiVerDoc;
// record in limit textbox Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_RecordLimit")
	WebElement txtRecordLimitExiVerDoc;
	/*
	 * // Existing version Document -->drop down
	 *
	 * @FindBy(id = "select2-PreparationRequest_PrevVerPreReq_selectDdl-container")
	 * WebElement existingVerDocDropDown;
	 *
	 * // Existing version Document -->find text
	 *
	 * @FindBy(id = "PreparationRequest_PrevVerPreReq_FindTxt") // sop28 WebElement
	 * existingVerDocFindTxt;
	 */
// radio button
	@FindBy(xpath = "//input[@name='recordSelection']")
	WebElement rdoExiVerDoc;
// Existing version Document-->apply button
	@FindBy(id = "PreparationRequest_PrevVerPreReq_DisplayBtn")
	WebElement existingVerDocApplyBtn;
// cancel button Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_cancelBtn")
	WebElement btnCancelExiVerDoc;
// Existing version Document -->add button
	@FindBy(id = "PreparationRequest_PrevVerPreReq_selectBtn")
	WebElement existingVerDocAddBtn;
// -------------------------------------------------------DOCUMENT
// TITLE-------------------------------------------------------------------------------------------------------------------------------------------------------
// Document Title label
	@FindBy(xpath = "//label[text()='Document Title' and @for='PreparationRequest_DocumentDesc']")
	WebElement lblDocTitle;
	@FindBy(xpath = "//label[@for='PreparationRequest_DocumentDesc']")
	WebElement textBoxDocumentTitle2;
// document title desctription
	@FindBy(id = "PreparationRequest_DocumentDesc")
	WebElement docTitleDesc;
// Document Title textbox
	@FindBy(id = "PreparationRequest_DocumentDesc")
	WebElement txtFielddocumentTitle;
// Document Title Existing document title exclamation
	@FindBy(id = "btnModal_PreparationRequest_DocumentTitle")
	WebElement btnPOPUPExiDocTitle;
	@FindBy(xpath = "//span[@id='pageTitle']/span[text()='Existing Document Title List']")
	WebElement headindExistingDocumentTitle;
	@FindBy(id = "PreparationRequest_DocumentTitlebtnClientSearch")
	WebElement buttonSearchExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitlequick-search-div']/descendant::input")
	WebElement globalSearchArea;
	@FindBy(id = "PreparationRequest_DocumentTitlebtnAdvSearch")
	WebElement buttonAdvSearchExiDocTitle;
	@FindBy(id = "PreparationRequest_DocumentTitle_CloseBtn")
	WebElement buttonCrossExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/child::div/child::div/label[1]")
	WebElement labelDocumentTypeExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/child::div/child::div/label[2]")
	WebElement valuedocumentTypeExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/descendant::div[3]/label")
	WebElement labelDocumentTitleExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/descendant::div[3]/input")
	WebElement textBoxdoctitleExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/descendant::div[4]/label")
	WebElement labelrecordlimitExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/descendant::div[4]/input")
	WebElement valrecordlimitExiDocTitle;
	@FindBy(id = "PreparationRequest_DocumentTitle_DisplayBtn")
	WebElement applyButtonExiDocTitle;
// Document title Error msg ENTER VALUE
	@FindBy(xpath = "//span[@id='PreparationRequest_DocumentDesc-error' and text()='Enter Value']")
	WebElement errMsgEnterValueDocTitle;
// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChngCntrlNUmAT;
// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChngCntrlNUmAT;
// Selecting Document Audit trails
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;
// label Document Preparation Request Audit trails
	@FindBy(id = "MainTitle")
	WebElement lblDocprep;
// label audit trails
	@FindBy(id = "SubTitle")
	WebElement lblAuditTrails;
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']")
	WebElement lblInitiated; // Iniiation label
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[1]")
	WebElement initiated_By; // Initiator Skumar 5
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[2]")
	WebElement initiation_Date; // Initiation Time
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblinitiationRemarks;
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[3]")
	WebElement initiationRemarks;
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
	@FindBy(xpath = "//td[text()='Re-initiated']/following-sibling::td[3]")
	WebElement lblReinitiatedSuggestion;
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

	// ....................................................Import Termination
	// Registration.......................................................................

	public void Import_TerminationRegistration_320V(HashMap<String, String> testData) throws Throwable {

		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transactionMenu, "Transactions Menu", test);
		click2(transactionMenu, "Click on Transactions Menu.",
				"<div><b>*</b> Transaction Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Document Termination Menu should be available.</div>",
				"Transaction Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Document Termination Menu is available.</div>",
				"Transaction Menu");
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", import_TerminateMenu);
		highLightEle(driver, import_TerminateMenu, "Import Troubleshoot Menu", test);
		click2(import_TerminateMenu, "Click on Import Document Termination Menu",
				"<div><b>*</b> Import Document Termination Menu should be clicked.</div><div><b>*</b> Import Document Termination Document List screen should be displayed.</div>",
				"Import Document Termination Menu.</div><div><b>*</b> Import Document Termination Document List screen is displayed.</div>",
				"Import Document Termination Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, labelImportdocumentTerminationDocumentsList,
				"Import Document Termination Documents List Label", test);
		highLightEle(driver, clientsearchbutton, "Client Search button", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = Import_RegistrationInitiation.mainDocUniqueCode;;
		sendKeys(textboxSearchThisPage, "Enter valid Document Unique code into 'Search this Page' textbox.", uniquecode,
				"<div><b>*</b> Document Unique Code should be entered and displayed in a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, advancesearchbutton, "Advanced Search button", test);
		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");

		highLightEle(driver, totalrecordcount, "Total Records button", test);

		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, dropdowndUniqCodelabel, "Document UniqCode Label", test);
		highLightEle(driver, dropdowndocumentTitlelabel, "Document Title Label", test);
		highLightEle(driver, dropdownInitiatedBetweenlabel, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code'textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndocumentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title textbox should be displayed.",
				"Document Title option.</div><div><b>*</b> Document Title textbox is displayed.</div>",
				"Document Title option");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Document title Textbox", test);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("doctitle"),
				"Document Title should be entered into 'Document title' textbox and it should be displayed in a textbox.</div>",
				"Document Title", "Document Title Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdownInitiatedBetweenlabel, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code'textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, documentUniquecodeLabel, "Document Unique Code Label", test);
		highLightEle(driver, documentUniquecodeValue, documentUniquecodeValue.getText(), test);
		highLightEle(driver, documentTitleLabel, "Document Title Label", test);
		highLightEle(driver, documentTitleValue, documentTitleValue.getText(), test);
		highLightEle(driver, versionNumberLabel, "Version Number Label", test);
		highLightEle(driver, versionNumberValue, versionNumberValue.getText(), test);
		highLightEle(driver, initiatedBylabel, "Initiated By Label", test);
		highLightEle(driver, initiatedByValue, initiatedByValue.getText(), test);
		highLightEle(driver, initiatedOnlabel, "Initiated On Label", test);
		highLightEle(driver, initiatedOnValue, initiatedOnValue.getText(), test);
		highLightEle(driver, documentUniquecodeLabel, "Document Unique Code Label", test);
		highLightEle(driver, documentUniquecodeValue, documentUniquecodeValue.getText(), test);

		click2(documentUniquecodeValue, "Click on 'Document Unique Code value.",
				"<div><b>*</b> Document Unique value should be clicked.</div><div><b>*</b> Import Document Termination Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Document Termination Registration Initiation screen is displayed.</div>",
				"Document Unique Code value");
		highLightEle(driver, importDocumentTerminationRegistrationInitiation,
				"Import Document Termination Registration Initiation Label", test);
		highLightEle(driver, viewExistinglabel, viewExistinglabel.getText(), test);
		highLightEle(driver, submitlabel, "Submit Label", test);
		highLightEle(driver, uniquecodelabel, "Unique Code Label", test);
		highLightEle(driver, uniquecodevalue, uniquecodevalue.getText(), test);
		highLightEle(driver, documentUniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentUniquecodevalue, documentUniquecodevalue.getText(), test);
		highLightEle(driver, documentTitlelabel, "Document Title Label", test);
		highLightEle(driver, documentTitlevalue, documentTitlevalue.getText(), test);
		highLightEle(driver, labelExistingdocument, "Existing Document Label", test);
		highLightEle(driver, existingdocumentviewhyperlink, "Existing Document View Hyperlink", test);

		click2(existingdocumentviewhyperlink, "Click on Existing Document View Hyperlink.",
				"<div><b>*</b> Existing Document View hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document View hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Existing Document View hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentlistlabel, "mainDocHyperLink", test);
		highLightEle(driver, maindocumenthyperlink, maindocumenthyperlink.getText(), test);
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(buttonCloseExternalDocument, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Document Termination Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Document Termination Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, labelEffectiveFrom, "Effective From Label", test);
		highLightEle(driver, valueEffectiveFrom, valueEffectiveFrom.getText(), test);
		highLightEle(driver, labelReviewBefore, "Review Before Label", test);
		highLightEle(driver, valueReviewBefore, valueReviewBefore.getText(), test);
		highLightEle(driver, labelChangeControlNumber, "Change Control Number Label", test);
		highLightEle(driver, valueChangeControlNumber, valueChangeControlNumber.getText(), test);
		highLightEle(driver, labelReasons, "Reason(s) Label", test);
		highLightEle(driver, reasonsTextbox, "Reasons(s) Textbox", test);
		sendKeys(reasonsTextbox, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Valid data should be entered and displayed into the Reason(s)textbox.", "Reason(s)",
				"Reason(s) textbox");
		highLightEle(driver, viewExistingbutton, "View Existing button", test);
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Document Termination Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Document Termination Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Document Termination Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Document Termination Document List screen is displayed.</div>",
				"Done button");

		// .......................................// Annexure
		// //..............................................................................................................

		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		String assuniquecode = Import_RegistrationInitiation.mainDocUniqueCode2;
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code'textbox.",
				assuniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, documentUniquecodeLabel, "Document Unique Code Label", test);
		highLightEle(driver, documentUniquecodeValue, documentUniquecodeValue.getText(), test);
		highLightEle(driver, documentTitleLabel, "Document Title Label", test);
		highLightEle(driver, documentTitleValue, documentTitleValue.getText(), test);
		highLightEle(driver, versionNumberLabel, "Version Number Label", test);
		highLightEle(driver, versionNumberValue, versionNumberValue.getText(), test);
		highLightEle(driver, initiatedBylabel, "Initiated By Label", test);
		highLightEle(driver, initiatedByValue, initiatedByValue.getText(), test);
		highLightEle(driver, initiatedOnlabel, "Initiated On Label", test);
		highLightEle(driver, initiatedOnValue, initiatedOnValue.getText(), test);
		highLightEle(driver, documentUniquecodeLabel, "Document Unique Code Label", test);
		highLightEle(driver, documentUniquecodeValue, documentUniquecodeValue.getText(), test);
		click2(documentUniquecodeValue, "Click on 'Document Unique Code value.",
				"<div><b>*</b> Document Unique value should be clicked.</div><div><b>*</b> Import Document Termination Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Document Termination Registration Initiation screen is displayed.</div>",
				"Document Unique Code value");
		highLightEle(driver, importDocumentTerminationRegistrationInitiation,
				"Import Document Termination Registration Initiation Label", test);
		highLightEle(driver, viewExistinglabel, viewExistinglabel.getText(), test);
		highLightEle(driver, submitlabel, "Submit Label", test);
		highLightEle(driver, uniquecodelabel, "Unique Code Label", test);
		highLightEle(driver, uniquecodevalue, uniquecodevalue.getText(), test);
		highLightEle(driver, documentUniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentUniquecodevalue, documentUniquecodevalue.getText(), test);
		highLightEle(driver, documentTitlelabel, "Document Title Label", test);
		highLightEle(driver, documentTitlevalue, documentTitlevalue.getText(), test);
		highLightEle(driver, labelExistingdocument, "Existing Document Label", test);
		highLightEle(driver, existingdocumentviewhyperlink, "Existing Document View Hyperlink", test);
		click2(existingdocumentviewhyperlink, "Click on Existing Document View Hyperlink.",
				"<div><b>*</b> Existing Document View hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document View hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Existing Document View hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentlistlabel, "mainDocHyperLink", test);
		highLightEle(driver, maindocumenthyperlink, maindocumenthyperlink.getText(), test);
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(buttonCloseExternalDocument, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Document Termination Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Document Termination Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, labelEffectiveFrom, "Effective From Label", test);
		highLightEle(driver, valueEffectiveFrom, valueEffectiveFrom.getText(), test);
		highLightEle(driver, labelReviewBefore, "Review Before Label", test);
		highLightEle(driver, valueReviewBefore, valueReviewBefore.getText(), test);
		highLightEle(driver, labelChangeControlNumber, "Change Control Number Label", test);
		highLightEle(driver, valueChangeControlNumber, valueChangeControlNumber.getText(), test);
		highLightEle(driver, labelReasons, "Reason(s) Label", test);
		highLightEle(driver, reasonsTextbox, "Reasons(s) Textbox", test);
		sendKeys(reasonsTextbox, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Valid data should be entered and displayed into the Reason(s)textbox.", "Reason(s)",
				"Reason(s) textbox");
		highLightEle(driver, viewExistingbutton, "View Existing button", test);
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Document Termination Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Document Termination Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		AssociateDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + AssociateDocUniqueCode);
		setMainDocUniqueCode(initAssociateDocUniqueCode = AssociateDocUniqueCode);
		System.out.println("initAssociateDocUniqueCode=" + initAssociateDocUniqueCode);
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Document Termination Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Document Termination Document List screen is displayed.</div>",
				"Done button");
	}

	// .........................................// Termination Approval
	// //.................................................................................
	public void Import_TerminationApproval_320V(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Approval Menu should be displayed.</div>",
				"<div><b>*</b> Document Manager Menu.</div><div><b>*</b> Approval Menu is displayed.</div>",
				"Document Manager Menu");
		highLightEle(driver, importTerminationApprovalMenu, "Import Troubleshoot Approval Menu", test);
		click2(importTerminationApprovalMenu, "Click on Approval Menu.",
				"<div><b>*</b>Approval Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Document Termination Menu should be available.</div>",
				"Approval Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Document Termination Menu is available.</div>",
				"Approval Menu");
		highLightEle(driver, importTerminationMenu, "Import Troubleshoot Menu", test);
		click2(importTerminationMenu, "Click on Import Document Termination Menu.",
				"<div><b>*</b> Import Document Termination Menu should be clicked.</div><div><b>*</b> Import Document Termination Approval Tasks screen should be displayed.</div>",
				"Import Document Termination Menu.</div><div><b>*</b> Import Document Termination Approval Tasks screen is displayed.</div>",
				"Import Document Termination Menu");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
//		highLightEle(driver, labelImportDocumentTerminationApprovalTasks,
//				"Import Document Termination Approval Tasks Label", test);
		highLightEle(driver, clientsearchbutton, "Client Search button", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = ImportTermination_Reg_Approval_Audit_320V.mainDocUniqueCode;
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into 'Search this Page' textbox.",
				uniquecode, "<div><b>*</b> Unique Code Should be entered and displayed in a textbox.</div>",
				"Unique Code.</div>", "Search this page textbox");
//				sendText(textboxSearchThisPage, "DOLO65_1-000-T1", "DOLO65_1-000-T1");
		click2(AdvancedSearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(AdvancedSearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, labeldropdowndUniqCode, "Document UniqCode Label", test);
		highLightEle(driver, dropdowndocumentTitlelabel, "Document Title Label", test);
		highLightEle(driver, dropdownInitiatedBetweenlabel, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(labeldropdowndUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);

		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndocumentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Textbox Document Title", test);
//			sendText(textLikeDocTitle, docTitle, docTitle);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("doctitleapp"),
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdownInitiatedBetweenlabel, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, labeldropdowndUniqCode, "SearchBy Dropdown Uniquecode", test);
		click2(labeldropdowndUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelImportTerminationApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTerminationApprovalUniquecode,
				valueImportTerminationApprovalUniquecode.getText(), test);
		highLightEle(driver, labelImportTerminationApprovalDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueImportTerminationApprovalDocumentTitle,
				valueImportTerminationApprovalDocumentTitle.getText(), test);
		highLightEle(driver, labelImportTerminationApprovalInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueImportTerminationApprovalInitiatedBy,
				valueImportTerminationApprovalInitiatedBy.getText(), test);
		highLightEle(driver, labelImportTerminationApprovalInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueImportTerminationApprovalInitiatedOn,
				valueImportTerminationApprovalInitiatedOn.getText(), test);
		highLightEle(driver, labelImportTerminationApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTerminationApprovalUniquecode,
				valueImportTerminationApprovalUniquecode.getText(), test);
		click2(valueImportTerminationApprovalUniquecode, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Document Termination Registration Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Document Termination Registrtion Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		highLightEle(driver, labelImportDocumetTerminationRegistrationApproval,
				"Import Document Termination Registration Approval Label", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, labeluniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueuniquecode, valueuniquecode.getText(), test);
		highLightEle(driver, labelDocumentuniquecode, "Document Unique Code Label", test);
		highLightEle(driver, valueDocumentuniquecode, valueDocumentuniquecode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
//			highLightEle(driver, labelReferenceCode, "Reference Code Label", test);
//			highLightEle(driver, valueReferenceCode, valueReferenceCode.getText(), test);
		highLightEle(driver, labelExistingDocument, "Existing Document Label", test);
		highLightEle(driver, valueExistingDocument, "Existing Document View Hyperlink", test);
		TimeUtil.shortWait();
		click2(valueExistingDocument, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentlistlabel, "mainDocHyperLink", test);
		highLightEle(driver, maindocumenthyperlink, maindocumenthyperlink.getText(), test);
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(buttonCloseExternalDocument, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Document Termination Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Document Termination Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, effectiveFromlabel, "Effective From Label", test);
		highLightEle(driver, effectiveFromvalue, effectiveFromvalue.getText(), test);
		highLightEle(driver, reviewBeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewBeforevalue, reviewBeforevalue.getText(), test);
		highLightEle(driver, changeControlNumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changeControlNumbervalue, changeControlNumbervalue.getText(), test);
		highLightEle(driver, reasonslabel, "Reason(s) Label", test);
		highLightEle(driver, reasonsvalue, reasonsvalue.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", labelDecision);
		highLightEle(driver, labelDecision, "Decision Label", test);
		highLightEle(driver, radiobuttonApprove, "Approve Radio button", test);
		highLightEle(driver, radiobuttonReturn, "Return Radio button", test);
		highLightEle(driver, rdoDrop, "Drop Radio Button", test);
		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, labelReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, textboxResonsOrRemarks, "Remark / Reason Textbox", test);
		highLightEle(driver, linkAdd, "Add hyperlink", test);
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		highLightEle(driver, labelStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label", test);
		highLightEle(driver, buttonSearchIcon, "Serach Icon button", test);
		highLightEle(driver, buttonCloseApproval, "Close button", test);
		highLightEle(driver, labelResonsOrRemarksStandReasonsOrRemarks, "Remark / Reason Label", test);
//			highLightEle(driver, radiobuttonApproved, "Approved Radio button", test);
//			highLightEle(driver, labelapproved, "Approved Label", test);
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into 'Search This Page' textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
		highLightEle(driver, labelapproved, "Approved Radio button", test);
		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, buttonRemarksCancel, "Remarks Cancel button", test);
		highLightEle(driver, buttonAddRemarks, "AddRemarks button", test);
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");
		highLightEle(driver, ApproverSubmitbutton, "Submit button", test);
		click2(ApproverSubmitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Document Termination Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Document Termination Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Document Termination Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Document Termination Approval Tasks screen is displayed.</div>",
				"Done button");

		// .................................... . //Annexure
		// Approval//..........................................................................

		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, labeldropdowndUniqCode, "SearchBy Dropdown Uniquecode", test);
		click2(labeldropdowndUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		String AssociateDocUniqueCode = ImportTermination_Reg_Approval_Audit_320V.AssociateDocUniqueCode;
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", AssociateDocUniqueCode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelImportTerminationApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTerminationApprovalUniquecode,
				valueImportTerminationApprovalUniquecode.getText(), test);
		highLightEle(driver, labelImportTerminationApprovalDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueImportTerminationApprovalDocumentTitle,
				valueImportTerminationApprovalDocumentTitle.getText(), test);
		highLightEle(driver, labelImportTerminationApprovalInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueImportTerminationApprovalInitiatedBy,
				valueImportTerminationApprovalInitiatedBy.getText(), test);
		highLightEle(driver, labelImportTerminationApprovalInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueImportTerminationApprovalInitiatedOn,
				valueImportTerminationApprovalInitiatedOn.getText(), test);
		highLightEle(driver, labelImportTerminationApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTerminationApprovalUniquecode,
				valueImportTerminationApprovalUniquecode.getText(), test);
		click2(valueImportTerminationApprovalUniquecode, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Document Termination Registration Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Document Termination Registrtion Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		highLightEle(driver, labelImportDocumetTerminationRegistrationApproval,
				"Import Document Termination Registration Approval Label", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, labeluniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueuniquecode, valueuniquecode.getText(), test);
		highLightEle(driver, labelDocumentuniquecode, "Document Unique Code Label", test);
		highLightEle(driver, valueDocumentuniquecode, valueDocumentuniquecode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
//			highLightEle(driver, labelReferenceCode, "Reference Code Label", test);
//			highLightEle(driver, valueReferenceCode, valueReferenceCode.getText(), test);
		highLightEle(driver, labelExistingDocument, "Existing Document Label", test);
		highLightEle(driver, valueExistingDocument, "Existing Document View Hyperlink", test);
		TimeUtil.shortWait();
		click2(valueExistingDocument, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentlistlabel, "mainDocHyperLink", test);
		highLightEle(driver, maindocumenthyperlink, maindocumenthyperlink.getText(), test);
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(buttonCloseExternalDocument, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Document Termination Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Document Termination Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, effectiveFromlabel, "Effective From Label", test);
		highLightEle(driver, effectiveFromvalue, effectiveFromvalue.getText(), test);
		highLightEle(driver, reviewBeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewBeforevalue, reviewBeforevalue.getText(), test);
		highLightEle(driver, changeControlNumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changeControlNumbervalue, changeControlNumbervalue.getText(), test);
		highLightEle(driver, reasonslabel, "Reason(s) Label", test);
		highLightEle(driver, reasonsvalue, reasonsvalue.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", labelDecision);
		highLightEle(driver, labelDecision, "Decision Label", test);
		highLightEle(driver, radiobuttonApprove, "Approve Radio button", test);
		highLightEle(driver, radiobuttonReturn, "Return Radio button", test);
		highLightEle(driver, rdoDrop, "Drop Radio Button", test);

		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, labelReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, textboxResonsOrRemarks, "Remark / Reason Textbox", test);
		highLightEle(driver, linkAdd, "Add hyperlink", test);
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		highLightEle(driver, labelStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label", test);
		highLightEle(driver, buttonSearchIcon, "Serach Icon button", test);
		highLightEle(driver, buttonCloseApproval, "Close button", test);
		highLightEle(driver, labelResonsOrRemarksStandReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, radiobuttonApproved, "Approved Radio button", test);
		highLightEle(driver, labelapproved, "Approved Label", test);
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into 'Search This Page' textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
		highLightEle(driver, labelapproved, "Approved Radio button", test);
		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, buttonRemarksCancel, "Remarks Cancel button", test);
		highLightEle(driver, buttonAddRemarks, "AddRemarks button", test);
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");
		highLightEle(driver, ApproverSubmitbutton, "Submit button", test);
		click2(ApproverSubmitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Document Termination Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Document Termination Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Document Termination Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Document Termination Approval Tasks screen is displayed.</div>",
				"Done button");

	}

	public void ImportTerminationAuditTrials_320V(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Audit Trails Menu should be displayed.</div>",
				"<div><b>*</b> Document Manager Menu.</div><div><b>*</b> Audit Trails Menu is displayed.</div>",
				"Document Manager Menu");
		js.executeScript("arguments[0].scrollIntoView();", auditTrails);
		highLightEle(driver, auditTrails, "Audit Trails Menu", test);
		click2(auditTrails, "Click on Audit Trails Menu.",
				"<div><b>*<b> Audit Trails Menu should be clicked.</div><div><b>*</b> List of menus should be displayed.</div><div><b>*</b> Import Document Termination Menu should be available.</div>",
				"Audit Trails Menu.</div><div><b>*</b> List of menus are displayed.</div><div><b>*</b> Import Document Termination Menu is available.</div>",
				"Import Document Termination Menu");
		scrollToViewElement(import_TerminateAuditMenu);
		highLightEle(driver, import_TerminateAuditMenu, "Import Troubleshoot Menu", test);
		click2(import_TerminateAuditMenu, "Click on Import Document Termination Menu.",
				"<div><b>*</b> Import Document Termination Menu should be clicked.</div><div><b>*</b> Import Document Termination Audit Trails screen should be displayed.</div>",
				"Audit Trails Menu.</div><div><b>*</b> Import Document Termination Audit Trails screen is displayed.</div>",
				"Import Document Termination Menu");
		switchToBodyFrame(driver);

		highLightEle(driver, clientsearchbutton, "Client Search button", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		String uniquecode = ImportTermination_Reg_Approval_Audit_320V.mainDocUniqueCode;
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into 'Search this Page' textbox.",
				uniquecode, "<div><b>*</b> Unique Code Should be entered and displayed in a textbox.</div>",
				"Unique Code.</div>", "Search this page textbox");

		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, labeldropdowndUniqCode, "Document UniqCode Label", test);
		highLightEle(driver, dropdowndocumentTitlelabel, "Document Title Label", test);
		highLightEle(driver, dropdownInitiatedBetweenlabel, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(labeldropdowndUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndocumentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Textbox Document Title", test);
//			sendText(textLikeDocTitle, docTitle, docTitle);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("doctitleapp"),
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdownInitiatedBetweenlabel, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, labeldropdowndUniqCode, "SearchBy Dropdown Uniquecode", test);
		click2(labeldropdowndUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootAuditUniquecode, valueImportTroubleshootAuditUniquecode.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootAuditDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueImportTroubleshootAuditDocumentTitle,
				valueImportTroubleshootAuditDocumentTitle.getText(), test);
		highLightEle(driver, labelImportTroubleshootAuditInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueImportTroubleshootAuditInitiatedBy, valueImportTroubleshootAuditInitiatedBy.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootAuditInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueImportTroubleshootAuditInitiatedOn, valueImportTroubleshootAuditInitiatedOn.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootAuditUniquecode, valueImportTroubleshootAuditUniquecode.getText(),
				test);
		click2(valueImportTroubleshootAuditUniquecode, "Click on Unique Code value.",
				"<div><b>*</b> Unique Code value should be clicked.</div><div><b>*</b> Import Document Termination - Audit Trails screen should be displayed.</div>",
				"Unique Code value.</div><div><b>*</b> Import Document Termination - Audit Trails screen is displayed.</div>",
				"Unique Code value.");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightEle(driver, labelImportTroubleshootAuditTrailslabel, "Import Troubleshoot AuditTrails Label", test);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, labeluniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueuniquecode, valueuniquecode.getText(), test);
		highLightEle(driver, labelDocumentuniquecode, "Document Unique Code Label", test);
		highLightEle(driver, valueDocumentuniquecode, valueDocumentuniquecode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
//			highLightEle(driver, labelReferenceCode, "Reference Code Label", test);
//			highLightEle(driver, valueReferenceCode, valueReferenceCode.getText(), test);
		highLightEle(driver, labelExistingDocument, "Existing Document Label", test);
		highLightEle(driver, valueExistingDocument, "Existing Document View Hyperlink", test);
		TimeUtil.shortWait();
		click2(valueExistingDocument, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentlistlabel, "mainDocHyperLink", test);
		highLightEle(driver, maindocumenthyperlink, maindocumenthyperlink.getText(), test);
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click2(buttonCloseExternalDocumentAudit, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Document Termination - Audit Trails screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Document Termination - Audit Trails screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		highLightEle(driver, labelAuditEffectiveFrom, "Effective From Label", test);
		highLightEle(driver, valueAuditEffectiveFrom, valueAuditEffectiveFrom.getText(), test);
		highLightEle(driver, labelAuditReviewbefore, "Review Before Label", test);
		highLightEle(driver, valueAuditReviewbefore, valueAuditReviewbefore.getText(), test);
		highLightEle(driver, labelAuditChangecontrol, "Change Control Number Label", test);
		highLightEle(driver, valueAuditChangecontrol, valueAuditChangecontrol.getText(), test);
		highLightEle(driver, labelAuditReasons, "Reason(s) Label", test);
		highLightEle(driver, valueAuditReasons, valueAuditReasons.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);

		highLightEle(driver, labelapprovedAudit, "Approved Label", test);
		highLightEle(driver, valueapprovedAudit, valueapprovedAudit.getText(), test);
		highLightEle(driver, dateapprovedAudit, dateapprovedAudit.getText(), test);
		highLightEle(driver, lableapprovedremarksAudit, "Remarkes/Reasons Label", test);
		highLightEle(driver, valueapprovedremarksAudit, valueapprovedremarksAudit.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", closebuttonAuditTrails);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		click2(closebuttonAuditTrails, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Document Termination Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Document Termination Audit Trails screen is displayed.</div>",
				"Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		// ...........................Annexure Audit
		// Trails..........................................................................................................

		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, labeldropdowndUniqCode, "SearchBy Dropdown Uniquecode", test);
		click2(labeldropdowndUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		String AssociateDocUniqueCode = ImportTermination_Reg_Approval_Audit_320V.AssociateDocUniqueCode;
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", AssociateDocUniqueCode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootAuditUniquecode, valueImportTroubleshootAuditUniquecode.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootAuditDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueImportTroubleshootAuditDocumentTitle,
				valueImportTroubleshootAuditDocumentTitle.getText(), test);
		highLightEle(driver, labelImportTroubleshootAuditInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueImportTroubleshootAuditInitiatedBy, valueImportTroubleshootAuditInitiatedBy.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootAuditInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueImportTroubleshootAuditInitiatedOn, valueImportTroubleshootAuditInitiatedOn.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootAuditUniquecode, valueImportTroubleshootAuditUniquecode.getText(),
				test);
		click2(valueImportTroubleshootAuditUniquecode, "Click on Unique Code value.",
				"<div><b>*</b> Unique Code value should be clicked.</div><div><b>*</b> Import Document Termination - Audit Trails screen should be displayed.</div>",
				"Unique Code value.</div><div><b>*</b> Import Document Termination - Audit Trails screen is displayed.</div>",
				"Unique Code value.");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightEle(driver, labelImportTroubleshootAuditTrailslabel, "Import Troubleshoot AuditTrails Label", test);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, labeluniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueuniquecode, valueuniquecode.getText(), test);
		highLightEle(driver, labelDocumentuniquecode, "Document Unique Code Label", test);
		highLightEle(driver, valueDocumentuniquecode, valueDocumentuniquecode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
//			highLightEle(driver, labelReferenceCode, "Reference Code Label", test);
//			highLightEle(driver, valueReferenceCode, valueReferenceCode.getText(), test);
		highLightEle(driver, labelExistingDocument, "Existing Document Label", test);
		highLightEle(driver, valueExistingDocument, "Existing Document View Hyperlink", test);
		TimeUtil.shortWait();
		click2(valueExistingDocument, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentlistlabel, "mainDocHyperLink", test);
		highLightEle(driver, maindocumenthyperlink, maindocumenthyperlink.getText(), test);
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click2(buttonCloseExternalDocumentAudit, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Document Termination - Audit Trails screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Document Termination - Audit Trails screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		highLightEle(driver, labelAuditEffectiveFrom, "Effective From Label", test);
		highLightEle(driver, valueAuditEffectiveFrom, valueAuditEffectiveFrom.getText(), test);
		highLightEle(driver, labelAuditReviewbefore, "Review Before Label", test);
		highLightEle(driver, valueAuditReviewbefore, valueAuditReviewbefore.getText(), test);
		highLightEle(driver, labelAuditChangecontrol, "Change Control Number Label", test);
		highLightEle(driver, valueAuditChangecontrol, valueAuditChangecontrol.getText(), test);
		highLightEle(driver, labelAuditReasons, "Reason(s) Label", test);
		highLightEle(driver, valueAuditReasons, valueAuditReasons.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);

		highLightEle(driver, labelapprovedAudit, "Approved Label", test);
		highLightEle(driver, valueapprovedAudit, valueapprovedAudit.getText(), test);
		highLightEle(driver, dateapprovedAudit, dateapprovedAudit.getText(), test);
		highLightEle(driver, lableapprovedremarksAudit, "Remarkes/Reasons Label", test);
		highLightEle(driver, valueapprovedremarksAudit, valueapprovedremarksAudit.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", closebuttonAuditTrails);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		click2(closebuttonAuditTrails, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Document Termination Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Document Termination Audit Trails screen is displayed.</div>",
				"Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

	}

	// .........................Document Preparation
	// Request...................................................//

	public void document_preparation_Request_Registration_320(HashMap<String, String> testData) throws Exception {
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transactionMenu, "Transactions Menu", test);
		click2(transactionMenu, "Click on Transactions Menu.",
				"<div><b>*</b> Transaction Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Document Termination Menu should be available.</div>",
				"Transaction Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Document Termination Menu is available.</div>",
				"Transaction Menu");
		click2(docPreparationRequest, "Click on Document Preparation Request Menu.",
				"<div><b>*</b> Document Preparation Request Menu should be clicked.</div>"
						+ "<div><b>*</b> 'Main document Type List' screen should be displayed.</div>",
				"Document Preparation Request Menu.</div>"
						+ "<div><b>*</b> 'Main document Type List' screen is displayed.</div>",
				"Document Preparation Request menu");
		switchToBodyFrame(driver);
		click2(searchThisPagebtn, "Click on 'Search This Page' icon.",
				"<div><b>*</b> Search This Page icon should be clicked.</div>"
						+ "<div><b>*</b> 'Search This Page' search textbox should be displayed.</div>",
				"'Search This Page' icon.</div>"
						+ "<div><b>*</b> 'Search This Page' search textbox is displayed.</div>",
				"Search This Page icon");
//		waitForElementVisibile(txtBoxClientSearch);
		if (txtBoxClientSearch.isDisplayed()) {
			sendKeys(txtBoxClientSearch, "Enter valid data into the 'Search This Page' textbox.",
					testData.get("documentType"), "Entered data should be displayed in the 'Search This Page' textbox.",
					"Document type ", "Document type");
		} else {
			click(searchThisPagebtn, "Search button");
			sendKeys(txtBoxClientSearch, "Enter valid data into the 'Search This Page' textbox.",
					testData.get("documentType"), "Entered data should be displayed in the 'Search This Page' textbox.",
					"Document type ", "Document type");
		}

		TimeUtil.shortWait();
		click2(docPrepReqAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(docPrepReqAdvancedSearch, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search icon");
		click2(docPrepReqtotalRecordsCountBtn, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lbldocrecorsPerPage, "Document Records PerPage Label.", test);
		highLightEle(driver, docrecorsPerPage, "Document Records PerPage.", test);
		highLightEle(driver, lbldocpageNumBoxtxt, "Document Page Number Textbox Label.", test);
		highLightEle(driver, docpageNumBoxtxt, "Document Page Number Textbox Label.", test);
		highLightEle(driver, lblSearchBy, "Search By Label.", test);
//		highLightEle(driver, docsearchByDD, "Document Search By Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddTopRec, "Top250 Records Dropdown.", test);
		highLightEle(driver, ddDocsearchBymainDoc, "Search By Main Document Type Dropdown.", test);
		highLightEle(driver, ddDescription, "Description Dropdown.", test);
		highLightEle(driver, ddTopRec, "Top 250 Records Dropdown.", test);
		click2(ddTopRec, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
//		highLightEle(driver, docPrepReqApplyBtn, "Apply button.", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(docPrepReqtotalRecordsCountBtn, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label.", test);
//		highLightEle(driver, docsearchByDD, "Document Search By Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
//		highLightEle(driver, ddDocsearchBymainDoc, "Search By Main Document Type Dropdown.", test);
		click2(ddDocsearchBymainDoc, "Click on 'Main Document Type' option.",
				"<div><b>*</b>' Main Document Type' option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed. </div>",
				"'Main Document Type' option.</div>" + "<div><b>*</b> Like textbox is displayed. </div>",
				"Main Document Type option");
//		highLightEle(driver, docPrepReqLiketxtBox, "Document PreparationRequest Like Textbox.", test);
		sendKeys(docPrepReqLiketxtBox, "Enter valid Main Document Type into the Like textbox.",
				testData.get("documentType"),
				"Entered Main Document Type should be displayed in the Like textbox.</div>", "Main Document Type",
				"Main Document Type");
//		highLightEle(driver, docPrepReqApplyBtn, "Apply button.", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(docPrepReqtotalRecordsCountBtn, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lblmainDocType, "Main Document Type Label.", test);
		highLightEle(driver, lbldescription, "Description Label.", test);
		highLightEle(driver, selectingDoc, "Selecting Document.", test);
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, lblSearchBy, "Search By Label.", test);
//		highLightEle(driver, docsearchByDD, "Document Search By Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
//		highLightEle(driver, ddDescription, "Search By description.", test);
		click2(ddDescription, "Click on 'Description' option.",
				"<div><b>*</b> Description option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed. </div>",
				"'Description' option." + "<div><b>*</b> Like textbox is displayed. </div>", "Description option");
//		highLightEle(driver, docLikeTextBox, "Document Preparation Request Like Textbox.", test);
		sendKeys(docLikeTextBox, "Enter valid Description into the Like textbox", testData.get("description"),
				"Entered Description should be displayed in the Like textbox.", "Description", "Description");
//		highLightEle(driver, docPrepReqApplyBtn, "Apply button.", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(docPrepReqtotalRecordsCountBtn, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lblmainDocType, "Main Document Type Label.", test);
		highLightEle(driver, lbldescription, "Description Label.", test);
		click2(selectingDoc, "Click on Main Document Type.", "<div><b>*</b> Main Document Type should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Main Document Type.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Main Document Type");
		highLightEle(driver, pageTitle, "Document Preparation Request Registration Initiation.", test);
		highLightEle(driver, lbldocType, "Document Type Label.", test);
		highLightEle(driver, docTypeName, "documentType", test);
// ------------------------------------------------------department type-----------------------------------------------------------------------------------------
		js.executeScript("arguments[0].scrollIntoView();", lblDeptType);
		highLightEle(driver, lblDeptType, "Department Type Label.", test);
		highLightEle(driver, lblDeptName, "Department Name Label.", test);
// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		highLightEle(driver, lblRepositoryOrSection, "Repository / Section Label.", test);
//		highLightEle(driver, btnAddItemrepositoryOrSection, "Add Item button.", test);
		click2(btnAddItemrepositoryOrSection, "Click on Repository/Section Add Item button.",
				"<div><b>*</b> Repository/Section Add item button should be clicked.</div>"
						+ "<div><b>*</b> 'Document Repository List' window should be displayed.</div>",
				"Repository/Section Add Item button.</div>"
						+ "<div><b>*</b> 'Document Repository List' window is displayed.</div>",
				"Add Item button");
		highLightEle(driver, lblDocRepoList, "Document Repository List Label.", test);
		highLightEle(driver, btnSearchrepositorysection, "Search RepositorySection button.", test);
		highLightEle(driver, advancedSearchRepoOrSect, "Advanced Search.", test);
		highLightEle(driver, btnCrossRepoOrSect, "Cross RepositorySection button.", test);
		try {
			if (driver
					.findElement(By
							.xpath("//div[@id='PreparationRequest_Repository_filterpanel']//label[text()='Search By']"))
					.isDisplayed()) {
				highLightEle(driver, searchbyRepositoryOrSection, "Search By RepositorySection button.", test);
				highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By RepositorySection Dropdown.", test);
			} else {
				click(advancedSearchRepoOrSect, "Advanced Search");
				highLightEle(driver, searchbyRepositoryOrSection, "Search By Repository Section.", test);
				highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Repository Section Dropdown.", test);
			}
		} catch (Exception e) {
		}
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' are displayed.</div>",
				"Search By Dropdown");
//		highLightEle(driver, ddDocRepoID, "Document Repository ID Dropdown.", test);
		click2(ddDocRepoID, "Click on 'Document Repository ID' option.",
				"Document Repository ID option should be clicked.", "Document Repository ID option.",
				"Document Repository ID option");
		highLightEle(driver, lblPrepReq_Repo_find, "Find Label.", test);
//		highLightEle(driver, txtBoxfind, "Find Textbox.", test);
		sendKeys(txtBoxfind, "Enter valid Document Repository ID into the Find textbox.",
				testData.get("findRepositorySection"),
				"Entered Document Repository ID should be displayed in the Find textbox.", "Document Repository ID",
				"Document Repository ID");
		click2(btnApplyRepoOrSec, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		highLightEle(driver, lblRecordLimitRepositoryOrSection, "Records Limit Label.", test);
		highLightEle(driver, txtRecordLimit, "Records Limit Textbox.", test);
		highLightEle(driver, btnApplyRepoOrSec, "Apply button.", test);
// click2(btnApplyRepoOrSec, "Click on Apply button.",
//
// "Records should be displayed based on the search criteria.",
//
// "Record are displayed based on thesearch criteria.");
		highLightEle(driver, lblrepoName, "Document Repository Name.", test);
//		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By RepositorySection Dropdown.", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The option to search with 'DocumentRepository ID', 'Title' should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' are displayed.</div>",
				"Search By Dropdown");
//		highLightEle(driver, dDTitleRepoOrSec, "Title Dropdown.", test);
		click2(dDTitleRepoOrSec, "Click on 'Title' option.", "Title option should be clicked.", "Title option.",
				"Title option");
		highLightEle(driver, lblPrepReq_Repo_find, "Find Label.", test);
		highLightEle(driver, txtBoxfind, "Find Textbox.", test);
		sendKeys(txtBoxfind, "Enter valid Title into the Find textbox.", testData.get("findRepositorySectionTitle"),
				"Entered Title should be displayed in the Find textbox.", "Title", "Title");
		highLightEle(driver, lblRecordLimitRepositoryOrSection, "Records Limit Label.", test);
		highLightEle(driver, txtRecordLimit, "Records Limit Textbox.", test);
//		highLightEle(driver, btnApplyRepoOrSec, "Apply button.", test);
		click2(btnApplyRepoOrSec, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		for (int i = 0; i <= 5; i++)
			try {
// driver.findElement(By.xpath("//table[@id='ListTab']/tbody/tr")).click()
				waitForElementVisibile(selectiongRepo);
				click2(selectiongRepo, "Click on required 'Document Repository ID'.",
						"<div><b>*</b> Document Repository Id should be clicked.</div>"
								+ "<div><b>*</b> 'Section List' window should be displayed.</div>",
						"Document Repository ID</div>" + "<div><b>*</b> 'Section List' window is displayed.</div>",
						"Document Repository ID");
				break;
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
			}
		highLightEle(driver, lblSecList, "Select List Label.", test);
		highLightEle(driver, btnCrossSecList, "Cross button at Section List.", test);
		highLightEle(driver, lblSectionID, " Section ID Label.", test);
		highLightEle(driver, lblSectionTitle, " Section Title Label.", test);
//		highLightEle(driver, rdoRepoOrSec, "Radio button.", test);
		click2(rdoRepoOrSec, "Click on required 'Section ID'.",
				"<div><b>*</b> The selected 'Section ID' radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"selected 'Section ID' radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>",
				"Section id radio button");
		highLightEle(driver, btnCancel, " Cancel button.", test);
//		highLightEle(driver, btnAddSectionList, "Add button in Section List.", test);
		click2(btnAddSectionList, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> 'Section List' window should be closed.</div>"
				+ "<div><b>*</b> Screen should redirect to 'Document Preparation Request Registration Initiation' screen.</div>",
				"Add button.</div>" + "<div><b>*</b> 'Section List 'window is closed.</div>"
						+ "<div><b>*</b> Screen redirected to 'Document Preparation Request Registration Initiation' screen.</div>",
				"Add button");
		highLightEle(driver, lblDeptVersionType, "Document Version Type Label.", test);
		highLightEle(driver, rdoNewBtn, "Version New Radio button.", test);
		highLightEle(driver, rdorevisionbtn, "Vesrion Revision Radio button.", test);
		highLightEle(driver, documentCorrectionRdoBtn, "Version Document Currection Radio button.", test);
		highLightEle(driver, lblDocUniqueCode, "Document Unique Code Label.", test);
		highLightEle(driver, docuniquecodevalue, docuniquecodevalue.getText(), test);
		String uniquecode = Import_RegistrationInitiation.mainDocUniqueCode;
		sendKeys(docuniquecodevalue, "Enter valid Unique Code into the Document Unique Code textbox.",
				uniquecode,
				"<div><b>*</b> Document Unique Code should be entered and displayed into the Document Unique Code textbox.</div>",
				"Document Unique Code.</div>", "Document Unique Code textbox");

// -----------------------------------------Document title----------------------------------------------------------------------------------------------------------
		highLightEle(driver, lblDocTitle, "Document Title Label.", test);
//		highLightEle(driver, txtFielddocumentTitle, "Document title textBox .", test);
		sendKeys(txtFielddocumentTitle, "Enter Document Title into the Document Title textbox.",
				testData.get("documentTitle"),
				"Entered Document Title should be displayed in the Document Title textbox.", "Document Title",
				"Document Title");
//		highLightEle(driver, btnPOPUPExiDocTitle, "Existing Document Titles button.", test);
		click2(btnPOPUPExiDocTitle, "Click on Existing Document Titles pop-up button.",
				"<div><b>*</b> 'Existing Document Titles' pop-up button should be clicked.</div>"
						+ "<div><b>*</b> 'Existing Document Titles List' window should be displayed.</div>",
				"'Existing Document Titles' Pop-up button.</div>"
						+ "<div><b>*</b> 'Existing Document Titles List' window is displayed.</div>",
				"Existing Document Titles Pop-up button");
		TimeUtil.mediumWait();
		highLightEle(driver, headindExistingDocumentTitle, headindExistingDocumentTitle.getText(), test);
//		highLightEle(driver, buttonSearchExiDocTitle, "Search button.", test);
		click2(buttonSearchExiDocTitle, "Click on Search This Page icon.",
				"<div><b>*</b> 'Search This Page 'icon should be clicked.</div>"
						+ "<div><b>*</b> Search This Page search textbox should be displayed.</div>",
				"'Search This Page' Icon.</div>"
						+ "<div><b>*</b> 'Search This Page' search textbox is displayed.</div>",
				"Search This Page icon");
		sendKeys(globalSearchArea, "Enter valid Document Title into the 'search This Page' textbox.",
				Constants.documentTitle2,
				"Entered Document Title should be displayed in the 'search This Page' textbox.", "Document Title",
				"Document Title");
		highLightEle(driver, buttonAdvSearchExiDocTitle, "Advance search button.", test);
		highLightEle(driver, buttonCrossExiDocTitle, "cross button.", test);
		highLightEle(driver, labelDocumentTypeExiDocTitle, "Document type.", test);
		highLightEle(driver, valuedocumentTypeExiDocTitle, "Value document type.", test);
		highLightEle(driver, labelDocumentTitleExiDocTitle, "documentTitle.", test);
//		highLightEle(driver, textBoxdoctitleExiDocTitle, "DocumentTitle textbox.", test);
		sendKeys(textBoxdoctitleExiDocTitle, "Enter valid Title into the 'Document Title' textbox.",
				Constants.documentTitle2, "Entered Document Title should be displayed in the 'Document Title' textbox.",
				"Document Title", "Document Title");
		highLightEle(driver, labelrecordlimitExiDocTitle, "Label record limit.", test);
		highLightEle(driver, valrecordlimitExiDocTitle, "Record limit textbox.", test);
//		highLightEle(driver, applyButtonExiDocTitle, "Apply button.", test);
		click2(applyButtonExiDocTitle, "Click on Apply button.",
				"<div><b>*</b> 'Apply button' should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"'Apply button'.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
//		highLightEle(driver, buttonCrossExiDocTitle, "cross button.", test);
		click2(buttonCrossExiDocTitle, "Click on Close icon.", "<div><b>*</b> 'Close icon' should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"'Close icon'.</div>"
						+ "<div><b>*</b> Screen redirected to the Document Preparation Request Registration Initiation screen.</div>",
				"Close icon");
		TimeUtil.shortWait();
		highLightEle(driver, lbldocVersionNum, "Document Version Number Label.", test);
		highLightEle(driver, docPrepReqVerNum, docPrepReqVerNum.getText(), test);
		highLightEle(driver, lblChangeContronNum, "Change Control Number Label.", test);
//		highLightEle(driver, txtChangeControlNum, "Change Control Number Textbox.", test);
		sendKeys(txtChangeControlNum, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("chngControlNum"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");
////----------------------------------------------------------approver-------------------------------------------------------------------------------------------
		highLightEle(driver, lblApproverTitle, "lblApproverAssignedTo", test);
//		highLightEle(driver, docPrepReqapproverAddItem, "btnAddItemApproverReinitate", test);
		click2(docPrepReqapproverAddItem, "Click on 'Add Item' button of 'Approver-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		highLightEle(driver, lblWorkSelection, "lblWorkSelection", test);
		highLightEle(driver, btnCloseApp, "btnCloseApp", test);
		highLightEle(driver, lblWorkTypeApprover, "lblWorkTypeApprover", test);
		highLightEle(driver, rdoAssignToUserApprover, "rdoAssignToUserApprover", test);
//		highLightEle(driver, rdoAssignToGrpApprover, "rdoAssignToGrpApprover", test);
		click2(add_ItemSingle_User, "Click on Incharge 'Add Item' button.",
				"<div><b>*</b> Incharge 'Add Item' button should be clicked.</div> "
						+ "<div><b>*</b> Users List window should be displayed.</div>",
				"Incharge 'Add Item' button.</div>" + "<div><b>*</b> Users List window is displayed.</div>",
				"Incharge Add Item button");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightEle(driver, lblUserListHeadingSingleUser, "lblUserListHeadingSingleUser", test);
		waitForElementVisibile(btn_Close_User_list);
		highLightEle(driver, btn_Close_User_list, "btn_Close_User_list", test);
		highLightEle(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
//		highLightEle(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> 'Search by Dropdown' should be clicked.</div>"
						+ "<div><b>*</b> 'User Name' and 'Role' Options should be displayed.</div>",
				"'Search By Dropdown'.</div>" + "<div><b>*</b> 'UserName and 'Role' options are displayed'.",
				"Search By Dropdown");
		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		highLightEle(driver, dd_SelectUserLIst_ByRole, "dd_SelectUserLIst_ByRole", test);
		click2(dd_SelectUserLIst_ByRole, "Click on 'Role' option.", "'Role' option should be clicked.",
				"'Role' option.", "Role option");
		sendKeys(txtBox_UserList, "Enter valid Role into Find textbox.", Constants.role320_ST,
				"Entered data should be displayed in the Find textbox.", "'Role'.", "Role");
		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.<div><b>*</b> 'UserName' and 'Role' options should be displayed.",
				"Search By Dropdown.</div>" + "<div><b>*</b> 'User Name' and 'Role' options are displayed.",
				"Search By Dropdown");
//		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		click2(dd_SelectUserLIst_ByUser, "Click on 'User Name' option.", "'User Name' option should be clicked.",
				"'User Name' option.", "User Name option");
//		highLightEle(driver, txtBox_UserList, "Userlist textbox", test);
		sendKeys(txtBox_UserList, "Enter valid User Name into Find textbox.", Constants.users320_ST,
				"Entered User Name should be displayed in the Find textbox.", "User Name.", "User Name");
		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
//				"<div><b>*</b> Search by Dropdown should be clicked.<div><b>*</b> 'User Name' and 'Role' options should be displayed.",
//				"Search By Dropdown.</div>" + "<div><b>*</b> 'User Name' and 'Role' options are displayed.",
//				"Search By Dropdown");
		waitForElementVisibile(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click2(rdo_Button_SelectUserSingle, "Click on User Name radio button.",
				"<div><b>*</b> User Name radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"User Name radio button." + "<div><b>*</b> Add button is enabled.</div>", "User Name radio button");
		highLightEle(driver, btn_cancel, "btn_cancel", test);
		highLightEle(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		click2(btn_Close_User_list, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> Workflow Selection window is displayed.</div>", "Close icon");
		TimeUtil.shortWait();
		click2(tabAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		highLightEle(driver, lblReviewOrApproverGroup, "lblReviewOrApproverGroup", test);
//		highLightEle(driver, approverGroupName, "approverGroupName", test);
		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> 'Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		highLightEle(driver, lblUserList, "lblUserList.", test);
		highLightEle(driver, btnClosePopUp, "btnClosePopUp.", test);
		highLightEle(driver, lblUserName, "lblUserName.", test);
		highLightEle(driver, lblRole, "lblRole.", test);
		highLightEle(driver, name1, name1.getText(), test);
		highLightEle(driver, name2, name2.getText(), test);
		highLightEle(driver, name3, name3.getText(), test);
//		highLightEle(driver, name4, name4.getText(), test);
//		highLightEle(driver, name5, name5.getText(), test);
//		highLightEle(driver, name6, name6.getText(), test);
//		highLightEle(driver, btnClosePopUp, "btnCloseuserGrp.", test);
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");
		scrollToViewElement(finalSubmitRevision);
//		highLightEle(driver, finalSubmitRevision, "final Submission button.", test);
		click2(finalSubmitRevision, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		ESign esign = PageFactory.initElements(driver, ESign.class);
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.confimation_Msg_DocPrepReq_Ac.getValue(),
				CommonStrings.confimation_Msg_DocPrepReq_AR.getValue());
		TimeUtil.shortWait();
// String mainDocUniqueCode;
// save unique code of confirmation text
		saveUniqueCode(driver, confirmationTextRevision);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextRevision, "Confirmation Text Approval.", test);
//		highLightEle(driver, btnDonePopUpRevision, "Done button.", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to Main Document Type List screen.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to Main Document Type List screen.</div>",
				"Done button");

	}

}
