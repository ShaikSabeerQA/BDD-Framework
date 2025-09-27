package com.Automation.Pages.DocumentTransfer_Registration_Approval_AuditTrails_TestCase_310V;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class DocumentTransfer_Registration_Approval_AuditTrails_310V extends ActionEngine {

	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static String initMainDocUniqueCode1 = "";
	public static String mainDocUniqueCode1;

	public static String getMainDocUniqueCode1() {

		return initMainDocUniqueCode1;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

	}

	ESign esign = PageFactory.initElements(driver, ESign.class);

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;
	@FindBy(xpath = "//ul[@id='DMS_Document Manager']/child::li/child::a[text() = 'Modify']")
	WebElement ModifyMenu;
	@FindBy(xpath = "//ul[@id='DMS_Document Manager']/child::li/child::a[text() = 'Approval']")
	WebElement ApprovalMenu;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager']/child::li/child::a[text() = 'Status Change']")
	WebElement StatusMenu;
	@FindBy(id = "DMS_Document Manager_Transactions_MENU0111")
	WebElement documentTransferMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_Document Manager_Modify']/li/child::a[@id = 'DMS_Document Manager_Modify_MENU0111']")
	WebElement documentTransferModificationMenu;

	@FindBy(xpath = "//ul[@class = 'nav nav-pills nav-justified']/descendant::button[text() = 'Modification']")
	WebElement documentTransferModificationModifyMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_Document Manager_Status Change']/li/child::a[@id = 'DMS_Document Manager_Status Change_MENU0111']")
	WebElement documentTransferStatusChangeMenu;

	@FindBy(xpath = "//button[text() = 'Inactive']")
	WebElement documentTransferInactiveMenu;
	@FindBy(xpath = "//span[text()='Document Transfer']/parent::span")
	WebElement documentTransferPlantListlabel;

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

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Plant Unique Code']")
	WebElement dropdowndPlantUniquecodelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Unique Code']")
	WebElement labeldropdowndUniqCode;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Plant Name']")
	WebElement dropdownPlantNamelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Initiated Date']")
	WebElement dropdownInitiatedBetweenlabel;

	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	// cancel button in calender
	@FindBy(xpath = "//button[text()='CANCEL' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
	WebElement btnCancelCal;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dropdownsearchbytextbox;

	@FindBy(xpath = "//span[@class='select2-results']")
	WebElement dropdownsearchbyuniquecode;

	@FindBy(id = "SrhUniqueCode")
	WebElement dropdownsearchbyuniquecodetextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropdownInitiatedBetween;

//		@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
//		WebElement iconCalender;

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

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement labelPlantUniquecode;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[1]")
	WebElement valuePlantUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement labelPlantName;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[2]")
	WebElement valuePlantName;

	@FindBy(xpath = "//span[text()='Document Transfer']/parent::span")
	WebElement labelDocumentTransferDocumentList;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Document Unique Code']")
	WebElement labelDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement labelDocumentUniqueCodelabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement labelDocumenttitlelabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement labelDocumenttypelabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement labelstagelabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[5]")
	WebElement labelinchargegroupuser;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[5]")
	WebElement labelstatuslabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Document Title']")
	WebElement labelDocumentTitle;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Preparation Request Initiated Between']")
	WebElement labelInitiatedbetween;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement documentUniqueCodelabel2;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[1]")
	WebElement documentUniqueCodevalue2;
	
	@FindBy(id = "DocumentTransfer_WorkItemTaskList_0__Selected")
	WebElement traningCheckBox1;
	
	@FindBy(name = "DocumentTransfer.LoadSelDocumentCls[0].WorkItemTaskList[0].Selected")
	WebElement traningCheckBox2;

	
	@FindBy(name = "DocumentTransfer.LoadSelDocumentCls[0].Selected")
	WebElement deselectAssociateDocument;

	@FindBy(id = "DocChk_38464")
	WebElement selectAssociateDocument;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement documentTitlelabel2;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[2]")
	WebElement documentTitlevalue2;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement labelEffectiveDate;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[3]")
	WebElement valueEffectiveDate;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement labelReviewefore;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[4]")
	WebElement valueReviewefore;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[5]")
	WebElement labelVersionNumber;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[5]")
	WebElement valueVersionNumber;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement labelDocumentTransferRegistrationInitiation;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button[2]")
	WebElement viewExistingbutton;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::input")
	WebElement buttonSubmit;

	@FindBy(xpath = "//label[text()='Document Transfer Unique Code ']")
	WebElement labelDocumentTransferUniqueCode;

	@FindBy(xpath = "//label[text()='Document Transfer Unique Code ']/following-sibling::input")
	WebElement valueDocumentTransferUniqueCode;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement labelDocumentUCode;

	@FindBy(xpath = "//label[text()='Document Unique Code']/following-sibling::input")
	WebElement valueDocumentUCode;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement labelDocumentTitle2;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::div/child::label")
	WebElement valueDocumentTitle2;

	@FindBy(xpath = "//label[text()='Selected Plant']")
	WebElement labelSelectedPlant;

	@FindBy(xpath = "//input[@id='DocumentTransfer_SelPlantCode']")
	WebElement valueSelectedPlant;

	@FindBy(xpath = "//label[text()='Other Details (If Any)']")
	WebElement labelOtherDetails;

	@FindBy(id = "DocumentTransfer_DocTransferDesc")
	WebElement valueOtherDetails;

	@FindBy(xpath = "//table[@id='doctab']/thead/child::tr/child::th[text()='Associated Documents List']")
	WebElement labelAssociatedDocumentsList;

	@FindBy(xpath = "//table[@id='doctab']/thead/child::tr/child::th[text()='Document Unique Code']")
	WebElement labelAssociatedDocumentsUniquecode;

	@FindBy(xpath = "//tbody/child::tr/child::td[1]/child::label")
	WebElement valueAssociatedDocumentsUniquecode;

	@FindBy(xpath = "//table[@id='doctab']/thead/child::tr/child::th[text()='Document Title']")
	WebElement labelAssociatedDocumentsTitle;

	@FindBy(xpath = "//tbody/child::tr/child::td[2]")
	WebElement valueAssociatedDocumentsTitle;

	@FindBy(xpath = "//table[@id='doctab']/thead/child::tr/child::th[text()='Effective Date']")
	WebElement labelAssociatedDocumentsEffectiveDate;

	@FindBy(xpath = "//tbody/child::tr/child::td[3]")
	WebElement valueAssociatedDocumentsEffectiveDate;

	@FindBy(xpath = "//table[@id='doctab']/thead/child::tr/child::th[text()='Review Before']")
	WebElement labelAssociatedDocumentsReviewBefore;

	@FindBy(xpath = "//tbody/child::tr/child::td[4]")
	WebElement valueAssociatedDocumentsReviewBefore;

	@FindBy(xpath = "//table[@id='doctab']/thead/child::tr/child::th[text()='Version No.']")
	WebElement labelAssociatedDocumentsVersionNumber;

	@FindBy(xpath = "//tbody/child::tr/child::td[5]")
	WebElement valueAssociatedDocumentsVersionNumber;

	@FindBy(xpath = "//table[@id='doctab']/thead/child::tr/child::th[text()='Transfer Status']")
	WebElement labelAssociatedDocumentsTransferSatus;

	@FindBy(xpath = "//tbody/child::tr/child::td[6]")
	WebElement valueAssociatedDocumentsTransferSatus;

	@FindBy(xpath = "//table[@id='doctab']/thead/child::tr/child::th[text()='Select']")
	WebElement labelAssociatedDocumentsSelect;

	@FindBy(xpath = "//tbody/child::tr/child::td[7]")
	WebElement associatedDocumentsSelectCheckbox;

	@FindBy(xpath = "//tbody/child::tr/child::td[7]/child::input")
	WebElement SelectCheckbox;

	@FindBy(xpath = "//input[@id='checkdoclist']/following-sibling::button")
	WebElement viewExistinglabel;

	@FindBy(xpath = "//input[@id='AppClsJson']/parent::div/child::button[@id='btnSubmit']")
	WebElement submitlabel;

	@FindBy(xpath = "//input[@id='TrnClsJson']/parent::div/child::input[@id='btnConfirm']")
	WebElement submit_2label;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	@FindBy(xpath = "(//a[text()='Approval'])[1]")
	WebElement documentTransferApprovalMenu;
	@FindBy(xpath = "//ul[@id='DMS_Document Manager']/child::li[7]/a")
	WebElement documentTransferReinitiateMenu;

	@FindBy(id = "DMS_Document Manager_Re-initiate_MENU0111")
	WebElement documentTransferMenuReinitation;
	@FindBy(id = "DMS_Document Manager_Approval_MENU0111")
	WebElement documentTransferMenuAproval;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement labelDocumentTransferApprovalTasks;

	@FindBy(xpath = "//li[text()='Document Transfer Unique Code ']")
	WebElement labelDocumentTransferUniquecode;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Document Title']")
	WebElement documentTitlelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Initiated Between']")
	WebElement initiatedBetweenlabel;

	@FindBy(xpath = "//button[text()='Registration']")
	WebElement tabRegistration;

	@FindBy(xpath = "//button[text()='Modification']")
	WebElement tabModification;

	@FindBy(xpath = "//button[text()='Status Change']")
	WebElement tabStatusChange;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement DocumentTransferUniquecodelabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/child::tr/child::td[1]")
	WebElement DocumentTransferUniquecodevalue;
	
	
	@FindBy(xpath = "//div[text() = 'Modification']")
	WebElement DocumentTransferModificationAuditTrails;
	
	@FindBy(xpath = "//button[@id = 'AuditEventModal_View']")
	WebElement DocumentTransferModificationAuditTrailsProceedButton;
	

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Document Title']")
	WebElement DocumentTitlelabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/child::tr/child::td[2]")
	WebElement DocumentTitlevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Initiated By']")
	WebElement labelInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/child::tr/child::td[3]")
	WebElement valueInitiated;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Initiated On']")
	WebElement labelInitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/child::tr/child::td[4]")
	WebElement valueInitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Revision No.']")
	WebElement revisionNumberLabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/child::tr/child::td[5]")
	WebElement revisionNumbervalue;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement labelDocumentTrasferRegistrationApproval;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button")
	WebElement submitbutton;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]")
	WebElement labelRevisionNumber;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]/following-sibling::span")
	WebElement labelRegistration;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Document Transfer Unique Code')]")
	WebElement labelDocument_Transfer_Uniquecode;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Document Transfer Unique Code')]/following-sibling::span")
	WebElement valueDocument_Transfer_Uniquecode;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Document Unique Code')]")
	WebElement labelDocument_Uniquecode;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valueDocument_Uniquecode;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Document Title')]")
	WebElement labelDocument_Title;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valueDocument_Title;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Selected Plant')]")
	WebElement labelSelect_Plant;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Selected Plant')]/following-sibling::span")
	WebElement valueSelect_Plant;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Other Details (If Any)')]")
	WebElement labelOther_Details;

	@FindBy(xpath = "//div[@class='form-group']/child::label[contains(text(),'Other Details (If Any)')]/following-sibling::span")
	WebElement valueOther_Details;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Associated Documents List']")
	WebElement labelAssociated_Documents_List;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Document Unique Code']")
	WebElement labelAssociated_Document_Uniquecode;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td[1]")
	WebElement valueAssociated_Document_Uniquecode;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Document Title']")
	WebElement labelAssociated_Document_Title;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td[2]")
	WebElement valueAssociated_Document_Title;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Effective Date']")
	WebElement labelAssociated_Document_EffectiveDate;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td[3]")
	WebElement valueAssociated_Document_EffectiveDate;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Review Before']")
	WebElement labelAssociated_Document_ReviweBefore;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td[4]")
	WebElement valueAssociated_Document_ReviweBefore;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Version No.']")
	WebElement labelAssociated_Document_VersionNumber;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td[5]")
	WebElement valueAssociated_Document_VersionNumber;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Transfer Status']")
	WebElement labelAssociated_Document_TransferStatus;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td[6]")
	WebElement valueAssociated_Document_TransferStatus;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Select']")
	WebElement labelAssociated_Document_Select;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td[7]")
	WebElement valueAssociated_Document_Select;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td/child::input")
	WebElement Associated_Document_Selectcheckbox;

	@FindBy(xpath = "//div[@id='event-div1']/h6[@id='status_heading1']")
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

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement closebuttonAuditTrails;

	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement labelDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement radiobuttonApprove;
	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement radiobuttonDrop;
	// Return Radio Button

	@FindBy(xpath = "//label[text()='Return']")
	WebElement radioButtonreturn;
	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
	WebElement radiobuttonReturn;

	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement rdoDrop;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement labelReasonsOrRemarks;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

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

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='status-message-1-1']")
	WebElement approvedlabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-name-1-1']")
	WebElement valueapproved;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-1']")
	WebElement dateapproved;

	@FindBy(xpath = "//span[@id='event-text-1-1']")
	WebElement labelapproverremarksreasons;

	@FindBy(xpath = "//span[@id='event-text-1-1']/following-sibling::p[@id='progress-reports-1-1']")
	WebElement valueapproverremarksreasons;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement approvedradiobutton;

	@FindBy(id = "Remarks_cancelBtn")
	WebElement buttonRemarksCancel;

	@FindBy(id = "Remarks_selectBtn")
	WebElement buttonAddRemarks;

	@FindBy(xpath = "(//div[@class='sub-page-layout-footer-actions'])[2]/child::button")
	WebElement ApproverSubmitbutton;

	// ...................Document Transfer
	// AuditTrails......................................................................
	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0111")
	WebElement document_TransferMenu;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement labelDocumentTransferAuditTrails;

	@FindBy(xpath = "//span[text()='Document Transfer ']/parent::div")
	WebElement documentTransferAuditTrailsLabel;

	// .....publish registration approval //....................................

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "//span[text()='Document Publish']/parent::span")
	WebElement labelDocumentPublishUnderPublishDocumentsList;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[1]")
	WebElement slectingSecondDoc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[6]/a")
	WebElement hyperLinkViewAssociate;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]/a")
	WebElement hyperLinkViewMain;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement lblDocTasks;

	@FindBy(xpath = "//span[text()='Document Tasks']/parent::span")
	WebElement labelDocumetTaskDocumentList;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox d-block']")
	WebElement searchThisPagetextbox;

	// search button
	@FindBy(id = "btnClientSearch")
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

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valueDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement valueDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Doc Type']")
	WebElement labelDocumentType;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[3]")
	WebElement valueDocumentType;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Stage']")
	WebElement labelStage;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement valueStage;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Incharge Group/User']")
	WebElement labelInchargeGroupUser;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[5]")
	WebElement valueInchargeGroupUser;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Status']")
	WebElement labelStatus;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[6]")
	WebElement valueStatus;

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

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddAppDocUniqCode;

	// drop down by Doc transfer. Unique Code
	@FindBy(xpath = "//li[text()='Document Transfer Unique Code ']")
	WebElement ddAppDocTransUniqCode;

	// drop down by Doc. Title
	@FindBy(xpath = "//li[text()='Doc. Title']")
	WebElement ddAppDocTitle;

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtLikeDocTitle;

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//div[@id='FromDate_dateRangeSelector']/../preceding-sibling::div[1]/input")
	WebElement txtLike;

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;
	// -------------------------------------------------------------------------------------labels---------------------------------------------------------------------
	// MainHeading
	@FindBy(xpath = "//span[text()='Document Publish']/..")
	WebElement titleHeading;

	@FindBy(xpath = "//th[contains(text(),'Unique Code')]")
	WebElement lblUniqCode;

	@FindBy(xpath = "//th[contains(text(),'Version Number')]")
	WebElement lblVersionNum;

	@FindBy(xpath = "//th[contains(text(),'Document Title')]")
	WebElement lblDocTitle2;

	@FindBy(xpath = "//th[contains(text(),'Document Type')]")
	WebElement lblDocType2;

	@FindBy(xpath = "//th[text()='VersionType']")
	WebElement lblVersionType;

	@FindBy(xpath = "//th[text()='Document Type']")
	WebElement lblDocumentType;

	@FindBy(xpath = "//th[text()='Complete Audit Trails']")
	WebElement lblCompltAuditTrails;

	@FindBy(xpath = "//th[contains(text(),'Complete Audit Trails')]/following-sibling::th")
	WebElement lblSelectall;

	@FindBy(xpath = "//th[text()='Publish Status']")
	WebElement lblPublishStatus;

	@FindBy(xpath = "//th[text()='Target Date']")
	WebElement lblTargetDate;

	// page heading
	@FindBy(xpath = "//span[text()=' Document Publish ']/../..")
	WebElement initiatorpageHeadingPublish;

	// label uniq code
	@FindBy(xpath = "//label[@for='DocumentPublish_DocPubCode']")
	WebElement lblUniqCodePublish;

	// value uniq code
	@FindBy(xpath = "//label[@for='DocumentPublish_DocPubCode']/following-sibling::input")
	WebElement valuniqcodePublish;

	// label document title
	@FindBy(xpath = "//label[@for='DocumentPublish_DocPubDesc']")
	WebElement lbldocTitlePublish;

	// value document title
	@FindBy(xpath = "//label[@for='DocumentPublish_DocPubDesc']/following-sibling::input")
	WebElement valDocTitlePublish;

	// label version number
	@FindBy(xpath = "//label[@for='DocumentPublish_VersionNo']")
	WebElement lblVersionNumPunlish;

	// value version number
	@FindBy(xpath = "//label[@for='DocumentPublish_VersionNo']/following-sibling::input")
	WebElement valVersionNumPublish;

	// label effective form
	@FindBy(xpath = "//label[@for='DocumentPublish_EffectiveDate']")
	WebElement lbleffectiveFromPublish;

	// text box effective frome
	@FindBy(id = "DocumentPublish_EffectiveDate_display")
	WebElement txtBoxEffectiveFromPublish;

	// calender icon at effective from
	@FindBy(xpath = "//button[@id='DocumentPublish_EffectiveDate_btn']/span")
	WebElement iconCalEffectiveFromPublish;

	@FindBy(xpath = "//div[@class='daterangepicker ltr auto-apply show-ranges single openscenter show-calendar']")
	WebElement datePickerId;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li[text()='Today'])[1]")
	WebElement btnToday;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li/following-sibling::li[text()='Yesterday'])[1]")
	WebElement btnYesterday;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li[text()='Today'])[2]")
	WebElement btnToday2;

	@FindBy(xpath = "(//div[@class='ranges'])[2]/ul/li[text()='Yesterday']")
	WebElement btnYesterday2;

	@FindBy(xpath = "(//td[@data-title='r3c1'])[3]")
	WebElement nextDayDate;

	@FindBy(xpath = "(//td[@data-title='r3c2'])[3]")
	WebElement dateBeyondSRBfr;

	@FindBy(xpath = "(//th[@class='next available'])[3]")
	WebElement nextMonth;

	@FindBy(xpath = "//span[@id='DocumentPublish_EffectiveDate-error']")
	WebElement errMessageEffectiveFromPublish;

	@FindBy(xpath = "//span[@id='DocumentPublish_ReviewDate-error']")
	WebElement errMessageReviewBfrPublish;

	// label review required
	@FindBy(xpath = "//label[@for='DocumentPublish_ReviewRequired']")
	WebElement lblReviewRequired;

	// review required radio button yes
	@FindBy(xpath = "//input[@name='DocumentPublish.ReviewRequired']/following-sibling::label[text()='Yes']")
	WebElement rdo_Yes_ReviewRequiredPublish;

	// review required radio button No
	@FindBy(xpath = "//input[@name='DocumentPublish.ReviewRequired']/following-sibling::label[text()='No']")
	WebElement rdo_No_ReviewRequiredPublish;

	// label review before
	@FindBy(xpath = "//label[@for='DocumentPublish_ReviewDate']")
	WebElement lblReviewbefore;

	// calender icon review befor
	@FindBy(xpath = "//button[@id='DocumentPublish_ReviewDate_btn']/span")
	WebElement iconCalReviewbeforePublish;

	// next day date
	// td[contains(@class,'today active start-date active end-date
	// available')]/following-sibling::td[1]
//			@FindBy(xpath = "(//div[@class='calendar-table'])[3]/table/thead/following-sibling::tbody/descendant::td[@class='today available']/following-sibling::td[1]")
//			WebElement nextDaydateReviewBfrPublish;
	// td[@class='today available']/following-sibling::td[1]

	@FindBy(id = "DocumentPublish_ReviewDate-error")
	WebElement errorMessageReviewBfr;

	// review befor textBox
	@FindBy(id = "DocumentPublish_ReviewDate_display")
	WebElement txtBoxReviewBfrPublish;

	// label auto publish as yes
	@FindBy(xpath = "//label[contains(text(),' Auto Publish Associate')]")
	WebElement lblautoPublish;

	// radio button yes at auto distribution
	@FindBy(xpath = "//input[@name='DocumentPublish.AutoPublish']/following-sibling::label[text()='Yes']")
	WebElement rdo_Yes_AutoDistributionPublish;

	// radio button no at auto distribution
	@FindBy(xpath = "//input[@name='DocumentPublish.AutoPublish']/following-sibling::label[text()='No']")
	WebElement rdo_No_AutoDistributionPublish;

	// label previous version
	@FindBy(xpath = "//label[text()='Previous Version']")
	WebElement lblPrevVersionPublish;

	// hyperlink document view
	@FindBy(xpath = "//label[text()='Previous Version']/following-sibling::div/a[text()='Document View']")
	WebElement linkHyperdocView;

	// hyper link document complete audit trails
	@FindBy(xpath = "//label[text()='Previous Version']/following-sibling::div/a[2]")
	WebElement linkHyperDocCompleteAuditTrails;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement completeauditlbl;

	// Previous Version Effective Date
	@FindBy(xpath = "//label[text()='Previous Version Effective Date']")
	WebElement lblPrevVersioneffectivedate;

	// hyperlink document view
	@FindBy(xpath = "//label[text()='Previous Version Effective Date']/following-sibling::div/label")
	WebElement valuePrevVersioneffectivedate;

	// Previous Version Review Date
	@FindBy(xpath = "//label[text()='Previous Version Review Date']")
	WebElement lblPrevVersionReviewdate;

	@FindBy(xpath = "//label[text()='Previous Version Review Date']/following-sibling::div/label")
	WebElement valuePrevVersionReviewdate;

	// ---------------------------------------------------------- complete AUDIT
	// TRAILS---------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//span[text()='Complete Audit Trails ']/..")
	WebElement auditTrailsHeading;

	@FindBy(xpath = "//span[text()='Preparation Request']")
	WebElement lblPrepRequest;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement btnBack;

	// audit revision title Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;

	// registration value Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;

	// Document type label audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lblDocTypeAT;

	// Document type value audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement valDocTypeAT;

	// Department type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lblDeptTypeAT;

	// Department type value audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement valDeptTypeAT;

	// document repository/section label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]")
	WebElement lblDocRepoORSEcAT;

	// document repository/section value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]/following-sibling::span")
	WebElement valDocRepoORSEcAT;

	// Department Name label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement lblDeptNameAT;

	// Department Name value audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement valDeptNameAT;

	// document version type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lblDocVerTypeAT;

	// document version type value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement valDocVerTypeAT;

	// Existing Version Document label audit trail
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]")
	WebElement lblExiVerDocAT;

	// Existing Version Document value audit trail
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement valExiVerDocAT;

	// initial document title label
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lblIniDocTitleAT;

	// value initial document title
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement valIniDocTitleAT;

	// label final document title
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lblFinalDocTitleAT;

	// value final document title
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement valFinalDocTitleAT;

	// Unique Code Definition label audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lblUniqCodeDefAT;

	// Unique Code Definition value audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement valUniqCodeDefAT;

	// Document Base Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lblDocBaseCodeAT;

	// Document Base Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement valDocBaseCodeAT;

	// Document Unique Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lbldocUniqCodeAT;

	// Document Unique Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valdocUniqCodeAT;

	// Document Version Number label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lblDocVerNumAT;

	// Document Version Number value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement valDocVerNumAT;

	// Caption Value label audit trail
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]")
	WebElement lblCaptionvalue;

	// Caption Value audit trail
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]/following-sibling::span")
	WebElement valCaptionvalue;

	// label change control number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChangrCntrlNum;

	// value change control number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChangrCntrlNum;

	// Approval label audit trail
	@FindBy(xpath = "//label[contains(text(),'Approver')]")
	WebElement lblApprovalAT;

	// Approval value audit trail
	@FindBy(xpath = "//label[contains(text(),'Approver')]/following-sibling::span")
	WebElement valApprovalAT;

	// file attachment if any label audit trail
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement lblFileAttachAT;

	// file attachment if any value audit trail
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement valFileAttachAT;

	// label preparation
	@FindBy(xpath = "//span[text()='Preparation']")
	WebElement lblPreparationAuditTrails;

	// label revision number
	@FindBy(xpath = "(//span[contains(text(),'Revision No.:')])[2]")
	WebElement lblrevisionNum;

	// label registration
	@FindBy(xpath = "(//span[contains(text(),'0 -  Registration')])[2]")
	WebElement lblRegistration;

	// label unique code
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]")
	WebElement lbluniqCodeAuditTrails;

	// label value unique code
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]/following-sibling::span")
	WebElement valuniqCodeAuditTrails;

	// label document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]")
	WebElement lblDocTitleAuditTrails;

	// value document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]/following-sibling::span")
	WebElement valDocTitleAuditTrails;

	// label change control number
	@FindBy(xpath = "(//label[contains(text(),'Change Control Number')])[2]")
	WebElement lblChnageControlNumAuditTrails;

	// value change control number
	@FindBy(xpath = "(//label[contains(text(),'Change Control Number')])[2]/following-sibling::span")
	WebElement valChnageControlNumAuditTrails;

	// label distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]")
	WebElement lblDistDeptAuditTrails;

	// value distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement valDistDeptAuditTrails;

	// label distribution department
	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[2]")
	WebElement lblDistDeptAuditTrails2;

	// value distribution department
	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')]/following-sibling::span)[2]")
	WebElement valDistDeptAuditTrails2;

	// lable Department
	@FindBy(xpath = "(//th[text()='Department'])[1]")
	WebElement lblDepartmentAuditTrails;

	// value Department
	@FindBy(xpath = "(//th[text()='Department'])[1]/../../following-sibling::tbody/tr/td")
	WebElement valDepartmentAuditTrails;

	// lable no of copies
	@FindBy(xpath = "(//th[text()='Department'])[1]/following-sibling::th[1]")
	WebElement lblnoOfCopiesAuditTrails;

	// value no of copies
	@FindBy(xpath = "(//th[text()='Department'])[1]/../../following-sibling::tbody/tr/td[2]")
	WebElement valnoOfCopiesAuditTrails;

	// lable allow to view
	@FindBy(xpath = "(//th[text()='Department'])[1]/following-sibling::th[2]")
	WebElement lblAllowToViewAuditTrails;

	// value allow to view
	@FindBy(xpath = "(//th[text()='Department'])[1]/../../following-sibling::tbody/tr/td[3]")
	WebElement valAllowToViewAuditTrails;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To ')])[2]")
	WebElement lblApprovalAssinedAssociate;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To ')])[2]/following-sibling::span")
	WebElement valApprovalAssinedAssociate;

	// label margins
	@FindBy(xpath = "//label[text()='Top:']/../../../../../preceding-sibling::label")
	WebElement lblMarginsAuditTrails;

	// label top
	@FindBy(xpath = "//label[text()='Top:']")
	WebElement lblTopAuditTrails;

	// value top
	@FindBy(xpath = "//label[text()='Top:']/../following-sibling::td[1]")
	WebElement valTopAuditTrails;

	// label bottom
	@FindBy(xpath = "//label[text()='Bottom:  ']")
	WebElement lblBottomAuditTrails;

	// value bottom
	@FindBy(xpath = "//label[text()='Bottom:  ']/../following-sibling::td[1]")
	WebElement valBottomAuditTrails;

	// label left
	@FindBy(xpath = "//label[text()='Left:']")
	WebElement lblLeftAuditTrails;

	// value left
	@FindBy(xpath = "//label[text()='Left:']/../following-sibling::td[1]")
	WebElement valLeftAuditTrails;

	// label right
	@FindBy(xpath = "//label[text()='Right:']")
	WebElement lblRightAuditTrails;

	// value right
	@FindBy(xpath = "//label[text()='Right:']/../following-sibling::td[1]")
	WebElement valRightAuditTrails;

	// label head from top
	@FindBy(xpath = "//label[text()='Header From Top:']")
	WebElement lblHeadFromTopAuditTrails;

	// value head from top
	@FindBy(xpath = "//label[text()='Header From Top:']/../following-sibling::td[1]")
	WebElement valHeadFromTopAuditTrails;

	// label footer from bottom
	@FindBy(xpath = "//label[text()='Footer From Bottom:']")
	WebElement lblfooterFromBottomAuditTrails;

	// value footer from bottom
	@FindBy(xpath = "//label[text()='Footer From Bottom:']/../following-sibling::td[1]")
	WebElement valFooterFromBottomAuditTrails;

	// label page size
	@FindBy(xpath = "//label[contains(text(),'Page Size')]")
	WebElement lblPageSizeAuditTrails;

	// value page size
	@FindBy(xpath = "//label[contains(text(),'Page Size')]/following-sibling::span")
	WebElement valPazeSizeAuditTrails;

	// label work flow
	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]")
	WebElement lblWorkFlowAuditTrails;

	// value work flow
	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]/following-sibling::span")
	WebElement valWorkFlowAuditTrails;

	// label approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]")
	WebElement lblApprovalAssignedTo;

	// value approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]/following-sibling::span")
	WebElement valApprovalAssignedTo;

	// label approval assigned to associate
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblapprovalAssignedAssociate;

	// value approval assigned to associate
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valapprovalAssignedToAssociate;

	// label format
	@FindBy(xpath = "//label[contains(text(),'Format')]")
	WebElement lblFormatAuditTrails;

	// value format
	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement valFormatAuditTrails;

	// close button format
	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement btnCloseFormat;

	// label external document
	@FindBy(xpath = "//label[contains(text(),'External Document')]")
	WebElement lblExternalDocAuditTrails;

	// value external document
	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a")
	WebElement valExternalDocAuditTrails;

	@FindBy(xpath = "//div[@style='height:520px']/preceding-sibling::div/span[@id='PreviewCloseBtn']")
	WebElement btnCloseExternalDocAuditTrails;

	// span[@class='list-filter-icons popup-close-button
	// iframe-popup-close-button'][@id='c']
	@FindBy(xpath = "//div[@id='PreviewModal']/div[@role='document']/descendant::span")
	WebElement btnCloseExternalDocAuditTrailsInside;
	// div[@id='PreviewModal']/div[@role='document']/descendant::span

	// label document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lblE_SignedByAuditTrails;

	// valuel document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following-sibling::span")
	WebElement valE_SignedByAuditTrails;

	// label document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lblE_SignedOnAuditTrails;

	// valuel document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]/following-sibling::span")
	WebElement valE_SignedOnAuditTrails;

	// Event label audit trail
	@FindBy(xpath = "(//span[text()='Events'])[2]")
	WebElement AuditTrails;

	// label document publish
	@FindBy(xpath = "//span[text()='Document Publish']/..")
	WebElement lblDocPublish;

	// label revision number
	@FindBy(xpath = "(//span[contains(text(),'Revision No.:')])[3]")
	WebElement lblrevisionNumPublish;

	// label registration
	@FindBy(xpath = "(//span[contains(text(),'0 -  Registration')])[3]")
	WebElement lblRegistrationPublish;

	// label document type
	@FindBy(xpath = "(//label[contains(text(),'Document Type')])[2]")
	WebElement lbldocType;

	// val document type
	@FindBy(xpath = "(//label[contains(text(),'Document Type')])[2]/following-sibling::span")
	WebElement valdoctype;

	// label unique code publish
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[4]")
	WebElement lbluniqcodePub;

	// value unique code publish
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[4]/following-sibling::span")
	WebElement valUniqCodePub;

	// label document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[4]")
	WebElement lbldocTitlePub;

	// value document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[4]/following-sibling::span")
	WebElement valdocTitlePub;

	// label version number
	@FindBy(xpath = "(//label[contains(text(),'Version Number')])[2]")
	WebElement lblVersionNumPub;

	// value version number
	@FindBy(xpath = "(//label[contains(text(),'Version Number')])[2]/following-sibling::span")
	WebElement valVersionNumPub;

	// label effective from
	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement lbleffectiveFromPub;

	// value effective from
	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement valeffectiveFromPub;

	// label review required
	@FindBy(xpath = "//label[contains(text(),'Review Required')]")
	WebElement lblReviewrequiredPub;

	// value review required
	@FindBy(xpath = "//label[contains(text(),'Review Required')]/following-sibling::span")
	WebElement valReviewrequiredPub;

	// lable review before
	@FindBy(xpath = "//label[contains(text(),'Review Before')]")
	WebElement lblReviewBfrPub;

	// value review before
	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement valReviewBfrPub;

	// label auto publish
	@FindBy(xpath = "//label[contains(text(),'Auto Publish Associated ')]")
	WebElement lblAutoPublish;

	// value auto publish
	@FindBy(xpath = "//label[contains(text(),'Auto Publish Associated ')]/following-sibling::span")
	WebElement valAutoPublish;

	// label auto distribution
	@FindBy(xpath = "//label[contains(text(),'Auto Distribute/Auto Print Request After Publish')]")
	WebElement lblAutoDistributionPub;

	// value auto distribution
	@FindBy(xpath = "//label[contains(text(),'Auto Distribute/Auto Print Request After Publish')]/following-sibling::span")
	WebElement valAutoDistributionPub;

	// label distribution department
	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[2]")
	WebElement lblDistDeptPub;

	// value distribution department
	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[2]/following-sibling::span")
	WebElement valDistDeptPub;

	// lable Department
	@FindBy(xpath = "(//th[text()='Department'])[2]")
	WebElement lblDepartmentPub;

	// value Department
	@FindBy(xpath = "(//th[text()='Department'])[2]/../../following-sibling::tbody/tr/td")
	WebElement valDepartmentPub;

	// value Department
	@FindBy(xpath = "(//th[text()='Department'])[2]/../../following-sibling::tbody/tr/td[1]")
	WebElement valDepartmentPub2;

	// lable no of copies
	@FindBy(xpath = "(//th[text()='Department'])[2]/following-sibling::th[1]")
	WebElement lblnoOfCopiesPub;

	// value no of copies
	@FindBy(xpath = "(//th[text()='Department'])[2]/../../following-sibling::tbody/tr/td[2]")
	WebElement valnoOfCopiesPub;

	// lable allow to view
	@FindBy(xpath = "(//th[text()='Department'])[2]/following-sibling::th[2]")
	WebElement lblAllowToViewPub;

	// value allow to view
	@FindBy(xpath = "(//th[text()='Department'])[2]/../../following-sibling::tbody/tr/td[3]")
	WebElement valAllowToViewPub;

	// label approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[3]")
	WebElement lblApprovalAssignedTPub;

	// label approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[3]/following-sibling::span")
	WebElement valApprovalAssignedTPub;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]")
	WebElement lblApprovalAssignedInitiation;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]/following-sibling::span")
	WebElement valApprovalAssignedInitiation;

	// value approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[3]/following-sibling::span")
	WebElement valApprovalAssignedToPub;

	// label print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement lblPrintReason;

	// value print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintReason;

	// label print reqest
	@FindBy(xpath = "//span[text()='Print Request']")
	WebElement lblPrintRequest;

	// label unique code
	@FindBy(xpath = "//th[text()='Unique Code']")
	WebElement lblUniqcodePrintRequest;

	// value unique code
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[1]")
	WebElement valUniqcodePrintRequest;

	// label print type
	@FindBy(xpath = "//th[text()='Print Type']")
	WebElement lblprintType;

	// value print type
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[2]")
	WebElement valprintType;
	// ----------------------------------------------------------------------------------------------------------------------------
	// label audit trails
	@FindBy(xpath = "//th[text()='Audit Trails']")
	WebElement lblAuditTrailsPub;

	// value audit trails
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[3]/a")
	WebElement valAuditTrailsPub;

	// labelPrintRequestAuditTrails
	@FindBy(xpath = "//span[text()='Print Request ']/..")
	WebElement lblPrintRequestAuditTrails;

	// label uniq code print audit trails
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]")
	WebElement lblUniqCodePrintRequestAuditTrails;

	// value uniq code print audit trails
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]/following-sibling::span")
	WebElement valUniqCodePrintRequestAuditTrails;

	// label document uniq code print audit trails
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[2]")
	WebElement lblDocUniqCodePrintRequestAuditTrails;

	// value uniq code print audit trails
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[2]/following-sibling::span")
	WebElement valDocUniqCodePrintRequestAuditTrails;

	// label document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement lbldocTitlePrintRequestAuditTrails;

	// value document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valdocTitlePrintRequestAuditTrails;

	// label auto distribution workflow
	@FindBy(xpath = "//label[contains(text(),'Auto Distribution Workflow')]")
	WebElement lblAutoDistWorkFlowPrintRequestAuditTrails;

	// value auto distribution workflow
	@FindBy(xpath = "//label[contains(text(),'Auto Distribution Workflow')]/following-sibling::span")
	WebElement valAutoDistWorkFlowPrintRequestAuditTrails;

	// lable print type
	@FindBy(xpath = "//label[contains(text(),'Print Type')]")
	WebElement lblPrintTypePrintRequestAuditTrails;

	// value print type
	@FindBy(xpath = "//label[contains(text(),'Print Type')]/following-sibling::div")
	WebElement valPrintTypePrintRequestAuditTrails;

	// label change hiostory required
	@FindBy(xpath = "//label[contains(text(),'Change History Required')]")
	WebElement lblChngHistReqPrintRequestAuditTrails;

	// value change hiostory required
	@FindBy(xpath = "//label[contains(text(),'Change History Required')]/following-sibling::div")
	WebElement valChngHistReqPrintRequestAuditTrails;

	// label Required Copy Count
	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]")
	WebElement lblReqCopyCountPrintRequestAuditTrails;

	// value Required Copy Count
	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]/following-sibling::div")
	WebElement valReqCopyCountPrintRequestAuditTrails;

	// value request for copy to
	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]")
	WebElement lblReqForCopyPrintRequestAuditTrails;

	// value request for copy to
	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]/following-sibling::div")
	WebElement valReqForCopyPrintRequestAuditTrails;

	// label copy to
	@FindBy(xpath = "(//label[contains(text(),'Copy To')])[2]")
	WebElement lblCopyToPrintRequestAuditTrails;

	// value copy to
	@FindBy(xpath = "(//label[contains(text(),'Copy To')]/following-sibling::div)[2]")
	WebElement valCopyToPrintRequestAuditTrails;

	// label departments
	@FindBy(xpath = "//th[contains(text(),'Department(s)')]")
	WebElement lblDepartmentsPrintRequestAuditTrails;

	// label department name
	@FindBy(xpath = "//th[contains(text(),'Department Name')]")
	WebElement lblDepatmentNamePrintRequestAuditTrails;

	// value department name
	@FindBy(xpath = "//th[contains(text(),'Department Name')]/../../following-sibling::tbody/tr/td[1]")
	WebElement valDepatmentNamePrintRequestAuditTrails;

	// label Document
	@FindBy(xpath = "//th[contains(text(),'Document(s)')]")
	WebElement lblDocumentsPrintRequestAuditTrails;

	// value Document
	@FindBy(xpath = "//th[contains(text(),'Department Name')]/../../following-sibling::tbody/tr/td[2]")
	WebElement valDocumentsPrintRequestAuditTrails;

	// label no of copies
	@FindBy(xpath = "//th[contains(text(),'No. of Copies')]")
	WebElement lblNoOfCopiesPrintRequestAuditTrails;

	// value no of copies
	@FindBy(xpath = "//th[contains(text(),'Department Name')]/../../following-sibling::tbody/tr/td[3]")
	WebElement valNoOfCopiesPrintRequestAuditTrails;

	// label preview
	@FindBy(xpath = "//th[contains(text(),'Preview')]")
	WebElement lblPreviewPrintRequestAuditTrails;

	// button preview
	@FindBy(id = "PreviewBtn_173")
	WebElement btnPreviewPrintRequestAuditTrails;

	// close button
	@FindBy(xpath = "(//span[@id='PreviewCloseBtn'])[1]")
	WebElement btnClosePreviewPrintRequestAuditTrails;

	@FindBy(xpath = "//div[@style='height:520px']/../div/span")
	WebElement btnPreviewClose;

	// label print range
	@FindBy(xpath = "//label[contains(text(),'Print Range')]")
	WebElement lblPrintRange;

	// value print range
	@FindBy(xpath = "//label[contains(text(),'Print Range')]/following-sibling::div")
	WebElement valPrintRange;

	// label print rquest valid upto
	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]")
	WebElement lblPrintReqstValidUpto;

	// value print rquest valid upto
	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]/following-sibling::div")
	WebElement valPrintReqstValidUpto;

	// lable print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement lblPrintReasonPrintRequestAuditTrails;

	// value print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintReasonPrintRequestAuditTrails;

	// label events
	@FindBy(xpath = "//span[text()='Events']")
	WebElement lblEventPrintRequestAuditTrails;

	// label initiated
	@FindBy(xpath = "//span[text()='Events']/../following-sibling::table/tbody/tr/td[1]")
	WebElement lblInitiatedPrintRequestAuditTrails;

	// label system manager
	@FindBy(xpath = "//span[text()='Events']/../following-sibling::table/tbody/tr/td[2]")
	WebElement lblSystemManager;

	// label initiatedOn
	@FindBy(xpath = "//span[text()='Events']/../following-sibling::table/tbody/tr/td[3]")
	WebElement lblInitiatedOnPrintRequestAuditTrails;

	// label initiatedOn
	@FindBy(xpath = "//span[text()='Events']/../following-sibling::table/tbody/tr/td[4]")
	WebElement lblInitiatedSuggPrintRequestAuditTrails;

	// label approval status
	@FindBy(xpath = "//span[text()='No. of Approvals Required:']")
	WebElement lblapprovalStatus1;

	// label approval status
	@FindBy(xpath = "//span[text()='No. of Approvals Completed:']")
	WebElement lblapprovalStatus2;

	// back button
	@FindBy(xpath = "//i[@class='ft-arrow-left ft-arrow-left-bkarrow']")
	WebElement btnBackPrintRequestAuditTrails;
	// -------------------------------------------------------------------------------------------------------------
	// label initaiated by
	@FindBy(xpath = "//th[text()='Initiated By']")
	WebElement lblInitiatedByPub;

	// value initaiated by
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[4]")
	WebElement valInitiatedByPub;

	// label initaiated On
	@FindBy(xpath = "//th[text()='Initiated On']")
	WebElement lblInitiatedOnPub2;

	// value initaiated by
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[5]")
	WebElement valInitiatedOnPub;

	// label print log
	@FindBy(xpath = "//th[text()='Print Log']")
	WebElement lblPrintLogPub;

	// value print log
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[6]/a")
	WebElement valPrintLogPub;

	// print log close button
	@FindBy(id = "PrintLogList_CloseBtn")
	WebElement btnClosePrintLog;

	// label report log
	@FindBy(xpath = "//th[text()='Reprint Log']")
	WebElement lblreportLogpub;

	// value report log
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[7]/a")
	WebElement valReportLogPub;

	// button preview
	@FindBy(id = "PreviewBtn")
	WebElement btnPreview;

	// back button at audit trails inside
	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement btnBackInside;

	// label previous version effective date
	@FindBy(xpath = "//label[text()='Previous Version Effective Date']")
	WebElement lblPreviousVersionEffectiveDate;

	// value previous version effective date
	@FindBy(xpath = "//label[text()='Previous Version Effective Date']/../div/label")
	WebElement valPreviousVersionEffectiveDate;

	// label previous version review date
	@FindBy(xpath = "//label[text()='Previous Version Review Date']")
	WebElement lblpreviousVersionReviewDate;

	// value previous version review date
	@FindBy(xpath = "//label[text()='Previous Version Review Date']/../div/label")
	WebElement valpreviousVersionReviewDate;

	// label auto distribution
	@FindBy(xpath = "//label[@for='DocumentPublish_AutoDistributionReq']")
	WebElement lblAutoDistPub;

	// radio button yes at auto distribution
	@FindBy(xpath = "//label[@for='DocumentPublish_AutoDistributionReq']/following-sibling::div/div/div/label[text()='Yes']")
	WebElement rdo_yes_autoDistribution;

	// radio button No at auto distribution
	@FindBy(xpath = "//label[@for='DocumentPublish_AutoDistributionReq']/following-sibling::div/div/div/label[text()='No']")
	WebElement rdo_No_autoDistribution;

	// label distribution department
	@FindBy(xpath = "//label[text()='Distribution - Departments']")
	WebElement lblDistDept_Pub;

	// value Distribution - Departments
	@FindBy(xpath = "//div[@id='DocumentPublish_SelRepDomCodeDiv']/div")
	WebElement valDistDep;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::thead/tr/th[1]")
	WebElement lblDept_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::tbody/tr/td[1]")
	WebElement valDept_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::thead/tr/th[2]")
	WebElement lblNoofCopies_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::tbody/tr/td[2]")
	WebElement valNoofCopies_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::thead/tr/th[3]")
	WebElement lblAllow_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::tbody/tr/td[3]")
	WebElement valAllow_reinitiate;

	// add item button at distribution departments
	@FindBy(id = "btnModal_DocumentPublish_SelRepDom")
	WebElement btnAddItemDistDept;

	@FindBy(xpath = "//span[@id='DocumentPublish_SelRepDomId-error']")
	WebElement selectValerrDistDept;

	@FindBy(xpath = "//span[text()='Department List']")
	WebElement titleDeptList;

	// Search icon
	@FindBy(xpath = "//span[@id='DocumentPublish_SelRepDombtnClientSearch']")
	WebElement iconSearch;

	// Advance Search button

	@FindBy(id = "DocumentPublish_SelRepDombtnAdvSearch")
	WebElement btnDepartmentslist_advanceSearch;

	@FindBy(xpath = "//span[@id='DocumentPublish_SelRepDom_CloseBtn']")
	WebElement btn_Close_Department_List;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox d-block']")
	WebElement txtBoxDeptGlobalsearch;

	@FindBy(xpath = "//select[@id='DocumentPublish_SelRepDom_selectDdl']/preceding-sibling::label")
	WebElement lblSearchBy_deptList;

	@FindBy(xpath = "//span[@id='select2-DocumentPublish_SelRepDom_selectDdl-container']")
	WebElement searchboxDD_Departments;
	// div[@class='col-sm-4']/span/span/span/span[@class='select2-selection__arrow']
	// span[@id='select2-DocumentPublish_SelRepDom_selectDdl-container']
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Department Name')]")
	WebElement dd_DepartmentName; // drop down by Department name in department list

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dd_UniqueCode; // drop down by Unique Code in department list

	// Add button in dept list
	@FindBy(id = "DocumentPublish_SelRepDom_DisplayBtn")
	WebElement btnApplyDeptList;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/thead/child::tr/child::th[1]")
	WebElement labelUniquecode;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/child::tr/child::td[1]")
	WebElement valueUniquecode;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/thead/child::tr/child::th[2]")
	WebElement labelDepartmentName;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/child::tr/child::td[2]")
	WebElement valueDepartmentName;

	@FindBy(xpath = "(//button[text()='Add'])[1]")
	WebElement buttonaddDeptList;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_FindTxt']/../label")
	WebElement lblFind;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_FindTxt']")
	WebElement txtFind;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_RecordLimit']/../label")
	WebElement lblRecordLimit;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_RecordLimit']")
	WebElement txtRcedLimit;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/descendant::td[3]/button")
	WebElement btnAdd;

	@FindBy(xpath = "//button[@class='DocumentPublish_SelRepDomAddRemoveBtn btn btn-sm selected']")
	WebElement btnRemove;

	// selected items
	@FindBy(xpath = "//th[text()=' Selected Items']")
	WebElement lblSelectditems;

	@FindBy(xpath = "//tbody[@id='DocumentPublish_SelRepDom_tblSelectedItems']/child::tr/child::td[1]")
	WebElement valueSelectditems;

	// label clear all
	@FindBy(xpath = "//span[text()='Clear All']/..")
	WebElement lblClrAll;

	@FindBy(xpath = "//tbody[@id='DocumentPublish_SelRepDom_tblSelectedItems']/child::tr/child::td[2]")
	WebElement buttonClrAll;

	// cancel button
	@FindBy(id = "DocumentPublish_SelRepDom_cancelBtn")
	WebElement btnCancel;

	// select button
	@FindBy(id = "DocumentPublish_SelRepDom_selectBtn")
	WebElement btnselect;

	// Department name label
	@FindBy(xpath = "//th[text()='Department']")
	WebElement lblDeptName;

	// value depatment name
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td")
	WebElement valDeptName;

	// label No of Copies
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th")
	WebElement lblNoOfCopies;

	// value no of copies
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[2]")
	WebElement valNoOfCopies;

	// label allow to view
	@FindBy(xpath = "//input[@id='DocumentPublish_selectall']/..")
	WebElement lblAllowToView;

	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[3]")
	WebElement valueAllowToView;

	// label print reason
	@FindBy(xpath = "//label[@for='DocumentPublish_Prtremarks']")
	WebElement lblPrintReason2;

	// textBox print reason
	@FindBy(xpath = "//textarea[@id='DocumentPublish_Prtremarks']")
	WebElement txtBoxPrintReason;

	// textBox print reason
	@FindBy(xpath = "//textarea[@id='DocumentPublish_Prtremarks']")
	WebElement txtBoxPrintReason1;

	// enter value error
	@FindBy(id = "DocumentPublish_Prtremarks-error")
	WebElement errEnterValuePublish;

	// ---------------------------------------------------------------------------------------------------------------------------------------------------
	// label approver assigned to
	@FindBy(xpath = "//label[text()='Approver-1 Assigned To ']")
	WebElement lblApproverAssignedTo;

	@FindBy(id = "DocumentPublish_ToUserToGroup_0CodeDiv")
	WebElement S_Approver;

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_ToUserToGroup_0']")
	WebElement btnAddItemApproverReinitate;

	// select value error
	@FindBy(xpath = "//input[@value='DocumentPublish']/following-sibling::span/span[text()='Select Value']")
	WebElement errAppSelectValue;

	// approver ADD ITEM
	@FindBy(xpath = "//input[@class='tousertogrpcls input-validation-error']/../button")
	WebElement docPrepReqapproverAddItem;

	// work selection label
	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkSelection;

	// approver work Type label
	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeApprover;

	// Approver Assign to user
	@FindBy(xpath = "//label[@for='DocumentPublish_ToUserToGroup_0WorkType_A1_0']")
	WebElement rdoAssignToUserApprover;

	// Approver assign to group
	@FindBy(xpath = "//label[@for='DocumentPublish_ToUserToGroup_0WorkType_A1_1']")
	WebElement rdoAssignToGrpApprover;
	@FindBy(id = "DocumentPublish_ToUserToGroup_0UserGrpDetBtn")
	WebElement approverGroupNameapprover;

	// approver add button
	@FindBy(xpath = "//button[contains(@id,'DocumentPublish_ToUserToGroup') and @class='caliber-button-primary']")
	WebElement btnAddApprover;

	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkFlowSelection;

	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeSubHeading;

	@FindBy(xpath = "//label[text()='Incharge']")
	WebElement lblInchargeSubHeading;

	@FindBy(xpath = "(//span[text()='User List'])[1]")
	WebElement lblUserListHeadingSingleUser;

	@FindBy(xpath = "//div[@id='DocumentPublish_UserList0_filterpanel']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUser;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserList;

	@FindBy(xpath = "//div[@id='ListTab_filter']/label/input[@class='form-control caliber-textbox d-block']")
	WebElement global_SearchArea;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0_CloseBtn']")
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

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_UserList0']")
	WebElement add_ItemSingle_User;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0btnClientSearch']")
	WebElement dd_Search_BoxUserList;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0btnAdvSearch']")
	WebElement btn_AdvanceSearchUserList;

	@FindBy(xpath = "//span[@id='select2-DocumentPublish_UserList0_selectDdl-container']")
	WebElement dropDownapproverAssignedTo;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users Name')]")
	WebElement dd_SelectUserLIst_ByUser;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Role')]")
	WebElement dd_SelectUserLIst_ByRole;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_FindTxt']")
	WebElement txtBox_UserList;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_RecordLimit']/preceding-sibling::label")
	WebElement labelRecordLimit;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_RecordLimit']")
	WebElement textBoxRecordLimit;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_DisplayBtn']")
	WebElement btnApply_UserList;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUserSingle; // select by single user from users

	@FindBy(xpath = "//button[@id='DocumentPublish_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSingle; // select by single user from users add button

	@FindBy(xpath = "//button[@id='DocumentPublish_UserList0_cancelBtn']")
	WebElement btn_cancel;

	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSingle;

	// Final submit
	@FindBy(xpath = "(//input[@id='PreviewBtn']/parent::div/child::input)[1]")
	WebElement finalSubmitPublish;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement groupsubmit;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTex;

	// done button in esign
//		@FindBy(xpath = LocatorsRepository.btnDonePopUp)
//		WebElement btnDonePopUpRevision;

	// close button approver
	@FindBy(xpath = "//span[text()='Workflow Selection']/../following-sibling::span")
	WebElement btnCloseApp;

	// work type label
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_ToUserToGroup_0']/div/div/label[text()=' Work Type ']")
	WebElement lblWorkType;

	// work type Assign to user
	@FindBy(xpath = "//input[contains(@id,'DocumentPublish_ToUserToGroup_0WorkType_A1_0')]/..")
	WebElement rdoAssignToUser;

	// Add button Assign to group
	@FindBy(xpath = "//label[text()='Assign to Group']")
	WebElement btnAddAssignToGroups;

	// label Review/Approver Group
	@FindBy(xpath = "//label[text()='Review/Approver Group']")
	WebElement lblReviewOrApproverGroup;

	// label approver group name
	@FindBy(xpath = "//div[@class='form-group']/button[@class='btn btn-link']")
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
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]/preceding-sibling::tr")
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
	WebElement btnCloseuserGrp;

	// submit button
	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement btnSubmitt;

	@FindBy(xpath = "//span[@id='vcInlineCheckError']")
	WebElement errIncorrectPassword;

	// error message
	@FindBy(xpath = "//span[@id='publishListdata_0__PubBaseId-error']")
	WebElement docPublishInitiationPending1;

	@FindBy(xpath = "//span[@id='publishListdata_1__PubBaseId-error']")
	WebElement docPublishInitiationPending2;

	@FindBy(xpath = "//label[@for='DocumentPublish_Remarks']")
	WebElement lblRemarksReasonsRe_initiation;

	// ----------------------------publish initiation Audit//
	// trails---------------------------------------

	// Audit Trails Menu
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docPrepReviAuditTrails;

	// Document publish---->audit trails
	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0107")
	WebElement docPrepReqSubMenu;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Publish']")
	WebElement docpublishSubMenu;

	// search this page audit Trails
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtbxSearchThisPadeAT;

	// search button Audit trails
	@FindBy(id = "btnClientSearch")
	WebElement btnSearchAT;

	// Advanced search Audit trails
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvSearchAT;

	// Total records Audit trails
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecAT;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecordPublishAuditTrails;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsgPublishAuditTrails;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountClsPublishAuditTrails;

	// records per page label Audit trails
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblRecPerPageATPublishAuditTrails;

	// records per page text box Audit trails
	@FindBy(id = "PageSize")
	WebElement txtRecPerPageAT;

	// page no label Audit trails
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblPageNoAT;

	// page no textbox Audit trails
	@FindBy(name = "PageNo")
	WebElement txtPageNoAT;

	// Search by drop down label Audit trails
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchByAT;

	// search by dropdown button Audit trails
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchByAT;

	// Top 250 Records drop down Audit trails
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddTopRecAT;

	// Document Unique Code drop down Audit trails
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddDocUniqCodeATPublishAuditTrails;

	// Document Title drop down Audit trails
	@FindBy(xpath = "//li[text()='Doc. Title']")
	WebElement ddDocTitleATPublishAuditTrails;

	// Initiated between drop down Audit trails
	@FindBy(xpath = "//li[text()='Preparation Request Initiated Between']")
	WebElement ddInitiateBetweenATPublishAuditTrails;

	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalenderPublishAuditTrails;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='APPLY']")
	WebElement btnApplyCalPublishAuditTrails;

	// cancel button in calender
	@FindBy(xpath = "//button[text()='CANCEL']")
	WebElement btnCancelCalPublishAuditTrails;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCodePublishAuditTrails;// Document Unique Code

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtLikeDocTitlePublishAuditTrails;

	// Like text box Audit trails
	@FindBy(id = "SrhDescription")
	WebElement txtLikeATPublishAuditTrails;

	// apply button Audit trails
	@FindBy(id = "displayBtn")
	WebElement btnApplyATPublishAuditTrails;

	// Selecting Document Audit trails
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;

	// label Document Preparation Request Audit trails
	@FindBy(id = "MainTitle")
	WebElement lblDocprepPublishAuditTrails;

	// label audit trails
	@FindBy(id = "SubTitle")
	WebElement lblAuditTrailsPublishAuditTrails;

	// popup button Audit trails
	@FindBy(className = "popup-close-button")
	WebElement btnPopupATPublishAuditTrails;

	// audit revision title Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevATPublishAuditTrails;

	// registration value Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValuePublishAuditTrails;

	// Document type label audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lblDocTypeATPublishAuditTrails;

	// Document type value audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement valDocTypeATPublishAuditTrails;

	// Document Unique Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement lbldocUniqCodeATPublishAuditTrails;

	// Document Unique Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement valdocUniqCodeATPublishAuditTrails;

	// document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement lblDocumentTitle;

	// document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valDocumentTitle;

	// Document Version Number label audit trail
	@FindBy(xpath = "//label[contains(text(),'Version Number')]")
	WebElement lblDocVerNumATPublishAuditTrails;

	// Document Version Number value audit trail
	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement valDocVerNumATPublishAuditTrails;

	// label distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]")
	WebElement lblDistDeptPublishAuditTrails;

	// value distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement valDistDeptPublishAuditTrails;

	// lable Department
	@FindBy(xpath = "//th[text()='Department']")
	WebElement lblDepartmentPublishAuditTrails;

	// value Department
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td")
	WebElement valDepartmentPublishAuditTrails;

	// lable no of copies
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th[1]")
	WebElement lblnoOfCopiesPublishAuditTrails;

	// value no of copies
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[2]")
	WebElement valnoOfCopiesPublishAuditTrails;

	// lable allow to view
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th[2]")
	WebElement lblAllowToViewPublishAuditTrails;

	// value allow to view
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[3]")
	WebElement valAllowToViewPublishAuditTrails;

	// label approval assigned to
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblApprovalAssignedTPublishAuditTrails;

	// value approval assigned to
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valApprovalAssignedToPublishAuditTrails;

	// label print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement lblPrintReasonlishAuditTrails;

	// value print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintReasonlishAuditTrails;

	// cancel button
	@FindBy(xpath = "//html/body/form/div[2]/div/div/div[1]/span")
	// span[text()='Document Publish ']/../following-sibling::div/span"
	WebElement btnCrossPublishAuditTrails;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement btnCross2;
	//
	@FindBy(id = "PreviewBtn")
	WebElement btnPreviewPublishAuditTrails;

	@FindBy(xpath = "//div[@style='height:500px']/preceding-sibling::div/span[@class='list-filter-icons popup-close-button iframe-popup-close-button']")
	WebElement btnpreviewCloseassociate;

	@FindBy(xpath = "//div[@style='height:500px']/preceding-sibling::div/span")
	WebElement btnCrossPreviewPublishAuditTrails;

	@FindBy(xpath = "//tbody/child::tr/child::td/child::a")
	WebElement mainDocHyperLink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]")
	WebElement documentslistlabel;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement chngHisyHyperLink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[3]/td/a")
	WebElement hyperLinkAssociate;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement chngHisyHyperLinkAssociate;

	// cancel button
	@FindBy(xpath = "//button[text()='Cancle' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
	WebElement initiatedBtwCancelButtonAudit;

	// close preview associate initiate
	@FindBy(xpath = "//div[@style='height:520px']/../div/span[@id='PreviewCloseBtn']")
	WebElement btnCrossPreviewAsspociateInitiate;

	@FindBy(xpath = "//a[@title='Back']")
	WebElement btncloseAssociateinitiation;

	// ................................publish
	// APproval.............................................................................................................

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement myTasklabel;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement labelMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement labelDocumentTasks;

	@FindBy(xpath = "//span[text()='Document Tasks']/parent::span")
	WebElement documentTasksDocumentListlabel;

	// search this page txt box
	// search button
	@FindBy(id = "btnClientSearch")
	WebElement buttonClientSearch;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement textboxClientSearch;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement buttonAdvancedSearch;

	@FindBy(id = "PreviewBtn")
	WebElement buttonPreviewapproval;

	@FindBy(xpath = "(//label[contains(text(),'Approval-1 Assigned To')])[2]")
	WebElement labelApprovalAssignedToApp;

	@FindBy(xpath = "(//label[contains(text(),'Approval-1 Assigned To')])[2]/following-sibling::span")
	WebElement valueApprovalAssignedToApp;

	@FindBy(xpath = "//a[@id='btnModal_DocumentPublish_Remarks']")
	WebElement linkAdd2;

	@FindBy(xpath = "//span[@id='DocumentPublish_RemarksbtnClientSearch']")
	WebElement buttonSearchIcon2;

	// search text box
	@FindBy(xpath = "//span[@id='DocumentPublish_Remarks_CloseBtn']")
	WebElement buttonCloseApproval2;

	// Approved radio button
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement radioApproved;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']/..")
	WebElement labelModified;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']")
	WebElement radioModified;

	// Transferred label
	@FindBy(xpath = "//input[@data-ucode='Transferred']/..")
	WebElement labelTransferred;

	// Transferred radio button
	@FindBy(xpath = "//input[@data-ucode='Transferred']")
	WebElement radioTransferred;

	// (As per client requirement & should be approved) label
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']/..")
	WebElement labelClientReqiAndApprove;

	// (As per client requirement & should be approved) radio button
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']")
	WebElement radioClientReqiAndApprove;

	// (Some changes are required & should be returned) label
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']/..")
	WebElement labelChangesAndReturn;

	// (Some changes are required & should be returned) radio button
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']")
	WebElement radioChangesAndReturn;

	// Init label
	@FindBy(xpath = "//input[@data-ucode='Init']/..")
	WebElement labelInit;

	// Init label radio button
	@FindBy(xpath = "//input[@data-ucode='Init']")
	WebElement radioInit;

	// Done label
	@FindBy(xpath = "//input[@data-ucode='Done ']/..")
	WebElement labelDone;

	// Done label radio button
	@FindBy(xpath = "//input[@data-ucode='Done ']")
	WebElement radioDone;

	// Initiate label
	@FindBy(xpath = "//input[@data-ucode='Initiate']/..")
	WebElement labllInitiate;

	// Initiate label radio button
	@FindBy(xpath = "//input[@data-ucode='Initiate']")
	WebElement radioInitiate;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']/..")
	WebElement labelinactvated;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']")
	WebElement radioinactvated;

	// Remarks cancel button
	@FindBy(xpath = "//button[@id='DocumentPublish_Remarks_cancelBtn']")
	WebElement buttonRemarksCancel2;

	@FindBy(xpath = "//button[@id='DocumentPublish_Remarks_selectBtn']")
	WebElement buttonAddRemarks2;

	// final submit button
	@FindBy(xpath = "//span[@class='field-validation-valid float-left']/following-sibling::button")
	WebElement finalSubmitApproval;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpApproval;
	// drop down by Doc. Unique Code
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Doc. Unique Code']")
	WebElement ddAppDocumentUniqCode;

	@FindBy(id = "SrhDescription")
	WebElement documentTitletextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Initiated Between']")
	WebElement initiatedbetweenlabel;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textboxuniqCode;// Document Unique Code

	@FindBy(id = "btnTtlRcrds")
	WebElement buttonTotalRecord;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement buttonSubmitt;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpRevision;

	@FindBy(xpath = "//th[contains(text(),'Unique Code')]")
	WebElement labelUniqCode;

	@FindBy(xpath = "//th[contains(text(),'Version Type')]")
	WebElement labelVersionType;

	@FindBy(xpath = "//th[contains(text(),'Complete Audit Trails')]")
	WebElement labelCompltAuditTrails;

	@FindBy(id = "cfnMsg_Message")
	WebElement labelconfirmation;

	@FindBy(xpath = "//th[contains(text(),'Complete Audit Trails')]/following-sibling::th")
	WebElement labelSelectall;

	@FindBy(xpath = "//th[contains(text(),'Target Date')]")
	WebElement labelTargetDate;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingRevision;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDone;

	// publish flow//..........................

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement labeldocumentuniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valuedocumentuniquecode1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr[2]/child::td[1]")
	WebElement valuedocumentuniquecode2;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement labeldocumenttitle;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement labeldocumentversionnumber;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement labeldocumentversiontype;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[5]")
	WebElement labeldocumenttargetdate;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[6]")
	WebElement labeldocumenttcompleteaudit;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[7]")
	WebElement labeldocumenttcompleteselectall;

	@FindBy(id = "Remarks")
	WebElement Remarks;

	@FindBy(id = "DocumentTransfer_Remarks")
	WebElement DocumentTransferRemarks;

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_ToUserToGroup_0']")
	WebElement addItem1AssignedTo;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/descendant::tbody/child::tr[1]/child::td[3]/child::button")
	WebElement AddBtn;

	@FindBy(xpath = "//button[@id='DocumentPublish_SelRepDom_selectBtn']")
	WebElement AddBtn2;
	// approver ADD ITEM
	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_ToUserToGroup_0']")
	WebElement publishApproverAddItem;

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_UserList0']")
	WebElement Incharge_Add_Item;

	@FindBy(xpath = "//span[@id='select2-DocumentPublish_UserList0_selectDdl-container']")
	WebElement SearchByDropDown;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users Name')]")
	WebElement usernameSelect;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_FindTxt']")
	WebElement findTextBox;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_DisplayBtn']")
	WebElement applyBtn;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement userNameRadioBtn;

	@FindBy(id = "DocumentPublish_UserList0_selectBtn")
	WebElement userListAddBtn;

	@FindBy(id = "DocumentPublish_ToUserToGroup_0_selectBtn")
	WebElement workFlowSectionAddBtn;

	public void DocumentTransfer_Registration_Initiation(HashMap<String, String> testData) {
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		click2(transactionMenu, "Click on Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
		scrollToViewElement(documentTransferMenu);
		click2(documentTransferMenu, "Click on Document Transfer Menu.",
				"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> ‘Document Transfer Plant List’ screen should be displayed.",
				"Document Transfer Menu.</div><div><b>*</b> ‘Document Transfer Plant List’ screen is displayed.</div>",
				"Document Transfer Menu");
		switchToBodyFrame(driver);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
				CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
				"Search by dropdown");
		
		click2(dropdowndPlantUniquecodelabel, "Click on Plant Unique Code option.",
				"<div><b>*</b> Plant Unique Code option should be clicked.</div><div><b>*</b> Plant Unique Code textbox should be displayed.</div>",
				"Plant Unique Code.</div><div><b>*</b> Plant Unique Code textbox is displayed.</div>",
				"Plant Unique Code option");
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter Valid Plant Code into Plant Code textbox.",
				testData.get("Uniquecode"), "Plant Code should be entered and displayed in Plant Code textbox.",
				"Plant Code", "Plant Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(valuePlantUniquecode, "Click on Plant Unique Code Value.",
				"<div><b>*</b> Plant Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
				"Plant Unique Code Value.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
				"Plant Unique Code Value");
				click2(dropdowndSearchBy, CommonStrings.DocumentTranferSearchby_DC.getValue(),
				CommonStrings.DocumentTranferSearchby_AC.getValue(),
				CommonStrings.DocumentTranferSearchby_AR.getValue(), "Search By Dropdown");
		click2(labelDocumentUniqueCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div><div><b>*</b> Document Unique Code Textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code Textbox is displayed.</div>",
				"Document Unique Code Option");
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.",uniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
				"Document Unique Code Textbox");
		
//		String Uniquecode27 = "Valsartan_M51151-000";
//		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.",Uniquecode27,
//				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
//				"Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(documentUniqueCodevalue2, "Click on Document Unique Code value.",
				"Document Unique Code Value should be clicked.</div><div><b>*</b> Document Transfer Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Document Transfer Registration Initiation screen is displayed.</div>",
				"Document Unique Code value");
		TimeUtil.shortWait();
		sendKeys(valueOtherDetails, "Enter valid Other Details (If Any) into Other Details textbox.",
				testData.get("Otherdetails"),
				"Other Details data should be entered and it should be diplayed in a Other Details textbox.",
				"Other Details.", "Other Details (if Any) Textbox");
		click2(traningCheckBox1, "Click on Select Check box.",
		"Select check box should be clicked.</div><div><b>*</b> Select check box should be clicked.</div>",
		"Select check box should be clicked.</div><div><b>*</b>Select check box should be clicked.</div>",
		"slect check box");

   scrollToViewElement(traningCheckBox2);

click2(traningCheckBox2, "Click on Document Unique Code value.",
		"Document Unique Code Value should be clicked.</div><div><b>*</b> Document Transfer Registration Initiation screen should be displayed.</div>",
		"Document Unique Code value.</div><div><b>*</b> Document Transfer Registration Initiation screen is displayed.</div>",
		"Document Unique Code value");


//	scrollToViewElement(viewExistinglabel);

		


		click2(submit_2label, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed if e-sign is configured.</div>",
				"Submit Button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");

		saveUniqueCode(driver, Confirmationtext);
//		mainDocUniqueCode = ActionEngine.uniqueCode;
//		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		TimeUtil.shortWait();
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
				"Done button");
		TimeUtil.shortWait();
	}
	// ........................................Document Transfer
	// Return................................................................

	public void DocumentTransfer_Registration_Return(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagermenuApproval_AC.getValue(),
				CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
		click2(documentTransferApprovalMenu, CommonStrings.DocumentTranferApproval_DC.getValue(),
				CommonStrings.DocumentTranferApproval_AC.getValue(),
				CommonStrings.DocumentTranferApprpval_AR.getValue(), "Approval Menu");
		click2(documentTransferMenuAproval, "Click on Document Transfer Menu",
				"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Document Transfer Menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		TimeUtil.shortWait();
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code option");
		TimeUtil.shortWait();
		sendKeys(dropdownsearchbyuniquecodetextbox,	
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.",TransferuniqueCode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		
		click2(DocumentTransferUniquecodevalue, "Click on Document Transfer Unique Code value.",
				"<div><b>*</b> Document Transfer Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
				"Document Transfer Unique Code value.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
				"Document Transfer Unique Code value");

		scrollToViewElement(finalstatusinitiatedlabel);
		scrollToViewElement(labelDecision);
		TimeUtil.shortertWait();
		click2(radiobuttonReturn, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		sendKeys(Remarks, "Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
				testData.get("ReturnRemarks"), "Entered value should be displayed for the field.",
				"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");
		click2(submitlabel, "Click Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode1 = ActionEngine.uniqueCode;
		setMainDocUniqueCode(initMainDocUniqueCode1 = mainDocUniqueCode1);
		TimeUtil.shortWait();
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
				"Done button");
		TimeUtil.shortWait();

		switchToDefaultContent(driver);

	}
	// ........................................Document Transfer
	// RE-initation................................................................

	public void DocumentTransfer_Registration_Re_Initiation(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagermenuApproval_AC.getValue(),
				CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
		TimeUtil.shortWait();

		click2(documentTransferReinitiateMenu, CommonStrings.DocumentTranferApproval_DC.getValue(),
				CommonStrings.DocumentTranferApproval_AC.getValue(),
				CommonStrings.DocumentTranferApprpval_AR.getValue(), "Approval Menu");

		click2(documentTransferMenuReinitation, "Click on Document Transfer Menu",
				"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Document Transfer Menu");
			TimeUtil.shortWait();
		switchToBodyFrame(driver);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		TimeUtil.shortWait();
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code option");
		TimeUtil.shortWait();
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.",TransferuniqueCode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(DocumentTransferUniquecodevalue, "Click on Document Transfer Unique Code value.",
				"<div><b>*</b> Document Transfer Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
				"Document Transfer Unique Code value.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
				"Document Transfer Unique Code value");

		TimeUtil.shortWait();
		sendKeys(valueOtherDetails, "Enter valid Other Details (If Any) into Other Details textbox.",
				testData.get("Otherdetails"),
				"Other Details data should be entered and it should be diplayed in a Other Details textbox.",
				"Other Details.", "Other Details (if Any) Textbox");

		scrollToViewElement(DocumentTransferRemarks);

		sendKeys(DocumentTransferRemarks,
				"Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
				testData.get("ReturnRemarks"), "Entered value should be displayed for the field.",
				"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");
		click2(submit_2label, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed if e-sign is configured.</div>",
				"Submit Button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		TimeUtil.shortWait();
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
				"Done button");
	}

	// ........................................Document Transfer
	// Approval................................................................

	public void DocumentTransfer_Registration_Approve(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagermenuApproval_AC.getValue(),
				CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
		click2(documentTransferApprovalMenu, CommonStrings.DocumentTranferApproval_DC.getValue(),
				CommonStrings.DocumentTranferApproval_AC.getValue(),
				CommonStrings.DocumentTranferApprpval_AR.getValue(), "Approval Menu");
		click2(documentTransferMenuAproval, "Click on Document Transfer Menu",
				"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Document Transfer Menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		TimeUtil.shortWait();
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code option");
		TimeUtil.shortWait();
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.",TransferuniqueCode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(DocumentTransferUniquecodevalue, "Click on Document Transfer Unique Code value.",
				"<div><b>*</b> Document Transfer Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
				"Document Transfer Unique Code value.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
				"Document Transfer Unique Code value");
		scrollToViewElement(finalstatusinitiatedlabel);
		scrollToViewElement(labelDecision);
		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		sendKeys(Remarks, "Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
				testData.get("ApproveRemarks"), "Entered value should be displayed for the field.",
				"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");
		click2(submitlabel, "Click Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.shortertWait();
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Done button");
		switchToDefaultContent(driver);

	}
	// ........................................Document Transfer
	// Drop................................................................

	public void DocumentTransfer_Registration_Drop(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagermenuApproval_AC.getValue(),
				CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
		click2(documentTransferApprovalMenu, CommonStrings.DocumentTranferApproval_DC.getValue(),
				CommonStrings.DocumentTranferApproval_AC.getValue(),
				CommonStrings.DocumentTranferApprpval_AR.getValue(), "Approval Menu");
		click2(documentTransferMenuAproval, "Click on Document Transfer Menu",
				"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Document Transfer Menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
			click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		TimeUtil.shortWait();
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code option");
		TimeUtil.shortWait();
		
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.",TransferuniqueCode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(DocumentTransferUniquecodevalue, "Click on Document Transfer Unique Code value.",
				"<div><b>*</b> Document Transfer Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
				"Document Transfer Unique Code value.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
				"Document Transfer Unique Code value");
		scrollToViewElement(finalstatusinitiatedlabel);
		scrollToViewElement(labelDecision);

		click2(radiobuttonDrop, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		sendKeys(Remarks, "Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
				testData.get("ApproveRemarks"), "Entered value should be displayed for the field.",
				"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");
		click2(submitlabel, "Click Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.shortertWait();
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Done button");
		switchToDefaultContent(driver);

	}

	// .....................................Document Transfer AuditTrails............................................................

	public void DocumentTransfer_AuditTrails(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Audit Trails Menu Should be displayed.</div>",
				"Document Manager Menu.</div><div><b>*</b> Audit Trails Menu is displayed.</div>",
				"Document Manager Menu");
		scrollToViewElement(auditTrails);
		click2(auditTrails, CommonStrings.DocumentmanagerAudittrails_DC.getValue(),
				CommonStrings.DocumentmanagerAudittrails_AC.getValue(),
				CommonStrings.DocumentmanagerAudittrails_AR.getValue(), "Audit Trails Menu");
		scrollToViewElement(document_TransferMenu);
		click2(document_TransferMenu, CommonStrings.DocumentTranferMenuAuditTrails_DC.getValue(),
				CommonStrings.DocumentTranferMenuAuditTrails_AC.getValue(),
				CommonStrings.DocumentTranferMenuAuditTrails_AR.getValue(), "Document Transfer Menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
				click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code Option");
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.", TransferuniqueCode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Transfer Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(DocumentTransferUniquecodevalue, "Click on Document Unique Code Value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen should be displayed.</div><div><b>*</b> All the details should be displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen is displayed.</div><div><b>*</b> All the details are displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Transfer Unique Code value");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		scrollToViewElement(finalstatusinitiatedlabel);
		TimeUtil.shortWait();
		scrollToViewElement(closebuttonAuditTrails);
		TimeUtil.shortWait();
		click2(closebuttonAuditTrails, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div><div><b>*</b> Document Transfer Audit Trails screen should be displayed.</div>",
				"Close icon.</div><div><b>*</b> Document Transfer Audit Trails screen is displayed.</div>",
				"Close Icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
	}
	// -------------Document Transfer Modification --------------------------------

		public void DocumentTransfer_Registration_Modification_Initiation(HashMap<String, String> testData) {
			waitForElementVisibile(docsiQIcon);

			click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
					CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
			click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
					CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
			click2(transactionMenu, "Click on Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
					CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
			scrollToViewElement(documentTransferMenu);
			click2(documentTransferMenu, "Click on Document Transfer Menu.",
					"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> ‘Document Transfer Plant List’ screen should be displayed.",
					"Document Transfer Menu.</div><div><b>*</b> ‘Document Transfer Plant List’ screen is displayed.</div>",
					"Document Transfer Menu");
			switchToBodyFrame(driver);
			click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
					CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
					"Search by dropdown");
			click2(dropdowndPlantUniquecodelabel, "Click on Plant Unique Code option.",
					"<div><b>*</b> Plant Unique Code option should be clicked.</div><div><b>*</b> Plant Unique Code textbox should be displayed.</div>",
					"Plant Unique Code.</div><div><b>*</b> Plant Unique Code textbox is displayed.</div>",
					"Plant Unique Code option");
			sendKeys(dropdownsearchbyuniquecodetextbox, "Enter Valid Plant Code into Plant Code textbox.",
					testData.get("Uniquecode"), "Plant Code should be entered and displayed in Plant Code textbox.",
					"Plant Code", "Plant Code Textbox");
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(valuePlantUniquecode, "Click on Plant Unique Code Value.",
					"<div><b>*</b> Plant Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
					"Plant Unique Code Value.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
					"Plant Unique Code Value");
				click2(dropdowndSearchBy, CommonStrings.DocumentTranferSearchby_DC.getValue(),
					CommonStrings.DocumentTranferSearchby_AC.getValue(),
					CommonStrings.DocumentTranferSearchby_AR.getValue(), "Search By Dropdown");
			click2(labelDocumentUniqueCode, "Click on Document Unique Code option.",
					"<div><b>*</b> Document Unique Code option should be clicked.</div><div><b>*</b> Document Unique Code Textbox should be displayed.</div>",
					"Document Unique Code option.</div><div><b>*</b> Document Unique Code Textbox is displayed.</div>",
					"Document Unique Code Option");
			sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.",documentTransferUniqueCode,
					"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
					"Document Unique Code Textbox");
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(documentUniqueCodevalue2, "Click on Document Unique Code value.",
					"Document Unique Code Value should be clicked.</div><div><b>*</b> Document Transfer Registration Initiation screen should be displayed.</div>",
					"Document Unique Code value.</div><div><b>*</b> Document Transfer Registration Initiation screen is displayed.</div>",
					"Document Unique Code value");
			TimeUtil.shortWait();
			sendKeys(valueOtherDetails, "Enter valid Other Details (If Any) into Other Details textbox.",
					testData.get("Otherdetails"),
					"Other Details data should be entered and it should be diplayed in a Other Details textbox.",
					"Other Details.", "Other Details (if Any) Textbox");
			TimeUtil.shortWait();
			click2(deselectAssociateDocument, "Click on checkbox of associated document",
					"Click on checkbox of associated document.</div><div><b>*</b> Click on checkbox of associated document.</div>",
					"Document Click on checkbox of associated document.</div><div><b>*</b> Click on checkbox of associated document.</div>",
					"Document Click on checkbox of associated document");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOf(AddBtn));

			scrollToViewElement(viewExistinglabel);

			click2(submit_2label, "Click on Submit button",
					"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
					"Submit button.</div><div><b>*</b> e-sign popup is displayed if e-sign is configured.</div>",
					"Submit Button");
			TimeUtil.shortWait();
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
			click2(EsignProceed, "Click on Proceed button",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
					"Proceed button");
			saveUniqueCode(driver, Confirmationtext);
			mainDocUniqueCode = ActionEngine.uniqueCode;
			setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
			TimeUtil.shortWait();
			click2(btnDonePopUpRevision, "Click on Done button",
					"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
					"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
					"Done button");
			TimeUtil.shortWait();
		}
		
		
		public void DocumentTransfer_StatusChange_Initiation(HashMap<String, String> testData) {
			waitForElementVisibile(docsiQIcon);

			click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
					CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
			TimeUtil.shortWait();
			
			click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
					CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

			
			scrollToViewElement(StatusMenu);
			
			click2(StatusMenu, "Click on Document Transfer Menu.",
					"<div><b>*</b> Modify Menu should be clicked.</div><div><b>*</b> ‘Document Transfer’ screen should be displayed.",
					"Document Transfer Menu.</div><div><b>*</b> ‘Document Transfer Screen’ is displayed.</div>",
					"Document Transfer Menu");
			
			
			click2(documentTransferStatusChangeMenu, "Click on Document Transfer Menu.",
					"<div><b>*</b> Document Transfer Status Menu should be clicked.</div><div><b>*</b> ‘Document Transfer Status Menu screen should be displayed.",
					"Document Transfer Status Menu.</div><div><b>*</b> ‘Document Transfer Plant List’ screen is displayed.</div>",
					"Document Transfer Change Menu");
			
			switchToBodyFrame(driver);
			
			
			click2(documentTransferInactiveMenu, "Click on Inactive Menu.",
					"<div><b>*</b> Inactive Menu should be clicked.</div><div><b>*</b> ‘Document Transfer Status Change Menu screen should be displayed.",
					"Document Transfer Status Chnage.</div><div><b>*</b> ‘Document Transfer Status Screen’ screen is displayed.</div>",
					"Document Transfer Change Change");
			
			TimeUtil.shortWait();
			
			click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
					CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
					"Search by dropdown");
			
			
			
			click2(ddAppDocTransUniqCode, "Click on Doc. Transfer Unique Code Option.",
					"<div><b>*</b> Doc. Unique Transfer Code option should be cliked.</div><div><b>*</b> Doc. Unique Code textbox should be displayed.",
					"Doc. Unique Code label and Doc. Unique Code textbox is displayed.", "Doc. Transfwe Unique Code");
		
			
		
				
			
			
			sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.",documentTransferUniqueCode,
					"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
					"Document Unique Code Textbox");
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			
			click2(documentUniqueCodevalue2, "Click on Document Unique Code value.",
					"Document Unique Code Value should be clicked.</div><div><b>*</b> Document Transfer Registration Initiation screen should be displayed.</div>",
					"Document Unique Code value.</div><div><b>*</b> Document Transfer Registration Initiation screen is displayed.</div>",
					"Document Unique Code value");
			
			TimeUtil.shortWait();
			
			sendKeys(Remarks, "Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
					testData.get("ApproveRemarks"), "Entered value should be displayed for the field.",
					"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");

			

			click2(buttonSubmitt, "Click on Submit button",
					"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
					"Submit button.</div><div><b>*</b> e-sign popup is displayed if e-sign is configured.</div>",
					"Submit Button");
			
			TimeUtil.shortWait();
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
			click2(EsignProceed, "Click on Proceed button",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
					"Proceed button");
			saveUniqueCode(driver, Confirmationtext);
			mainDocUniqueCode = ActionEngine.uniqueCode;
			setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
			TimeUtil.shortWait();
			click2(btnDonePopUpRevision, "Click on Done button",
					"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
					"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
					"Done button");
			TimeUtil.shortWait();
		}
		

		public void DocumentTransfer_Modification_Initiation(HashMap<String, String> testData) {
			waitForElementVisibile(docsiQIcon);

			click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
					CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
			click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
					CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

			scrollToViewElement(ModifyMenu);
			
			click2(ModifyMenu, "Click on Document Transfer Menu.",
					"<div><b>*</b> Modify Menu should be clicked.</div><div><b>*</b> ‘Document Transfer’ screen should be displayed.",
					"Document Transfer Menu.</div><div><b>*</b> ‘Document Transfer Screen’ is displayed.</div>",
					"Document Transfer Menu");
			
			
			click2(documentTransferModificationMenu, "Click on Document Transfer Menu.",
					"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> ‘Document Transfer Plant List’ screen should be displayed.",
					"Document Transfer Menu.</div><div><b>*</b> ‘Document Transfer Plant List’ screen is displayed.</div>",
					"Document Transfer Menu");
			
			switchToBodyFrame(driver);
			
			click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
					CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
					"Search by dropdown");
			
			
			
			click2(ddAppDocTransUniqCode, "Click on Doc. Transfer Unique Code Option.",
					"<div><b>*</b> Doc. Unique Transfer Code option should be cliked.</div><div><b>*</b> Doc. Unique Code textbox should be displayed.",
					"Doc. Unique Code label and Doc. Unique Code textbox is displayed.", "Doc. Transfwe Unique Code");
					
			
			
			sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.",documentTransferUniqueCode,
					"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
					"Document Unique Code Textbox");
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			
			click2(documentUniqueCodevalue2, "Click on Document Unique Code value.",
					"Document Unique Code Value should be clicked.</div><div><b>*</b> Document Transfer Registration Initiation screen should be displayed.</div>",
					"Document Unique Code value.</div><div><b>*</b> Document Transfer Registration Initiation screen is displayed.</div>",
					"Document Unique Code value");
			
			TimeUtil.shortWait();
			
			sendKeys(valueOtherDetails, "Enter valid Other Details (If Any) into Other Details textbox.",
					testData.get("Otherdetails"),
					"Other Details data should be entered and it should be diplayed in a Other Details textbox.",
					"Other Details.", "Other Details (if Any) Textbox");
			
					
			sendKeys(DocumentTransferRemarks, "Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
					testData.get("ApproveRemarks"), "Entered value should be displayed for the field.",
					"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");

			

			click2(submit_2label, "Click on Submit button",
					"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
					"Submit button.</div><div><b>*</b> e-sign popup is displayed if e-sign is configured.</div>",
					"Submit Button");
			
			TimeUtil.shortWait();
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
			click2(EsignProceed, "Click on Proceed button",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
					"Proceed button");
			saveUniqueCode(driver, Confirmationtext);
			mainDocUniqueCode = ActionEngine.uniqueCode;
			setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
			TimeUtil.shortWait();
			click2(btnDonePopUpRevision, "Click on Done button",
					"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
					"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
					"Done button");
			TimeUtil.shortWait();
		}
		
		// -------------Document Transfer Modification Return--------------------------------

		
		public void DocumentTransfer_Modification_Return(HashMap<String, String> testData) {
			waitForElementVisibile(docsiQIcon);
			TimeUtil.shortWait();
			waitForElementVisibile(docsiQIcon);
			click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
					CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
			click2(documentManagerMenu, "Click on Document Manager Menu.",
					CommonStrings.DocumentManagermenuApproval_AC.getValue(),
					CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
			click2(documentTransferApprovalMenu, CommonStrings.DocumentTranferApproval_DC.getValue(),
					CommonStrings.DocumentTranferApproval_AC.getValue(),
					CommonStrings.DocumentTranferApprpval_AR.getValue(), "Approval Menu");
			click2(documentTransferMenuAproval, "Click on Document Transfer Menu",
					"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
					"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
					"Document Transfer Menu");
			
			switchToBodyFrame(driver);
			
			click2(documentTransferModificationModifyMenu, "Click on Document Transfer Modification Menu",
					"<div><b>*</b> Document Transfer modification Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
					"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
					"Document Transfer Menu");
			
			
			
		
			TimeUtil.shortWait();
		
				
			click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
					CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
					CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
			TimeUtil.shortWait();
			click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
					"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
					"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
					"Document Transfer Unique Code option");
			TimeUtil.shortWait();
			sendKeys(dropdownsearchbyuniquecodetextbox,
					"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.",documentTransferUniqueCode,
					"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
					"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			TimeUtil.shortWait();
			TimeUtil.shortWait();
			TimeUtil.shortWait();
			click2(DocumentTransferUniquecodevalue, "Click on Document Transfer Unique Code value.",
					"<div><b>*</b> Document Transfer Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
					"Document Transfer Unique Code value.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
					"Document Transfer Unique Code value");
			TimeUtil.shortWait();

			scrollToViewElement(finalstatusinitiatedlabel);
			scrollToViewElement(labelDecision);
			TimeUtil.shortertWait();
			TimeUtil.shortWait();
			TimeUtil.shortWait();
			click2(radiobuttonReturn, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
			sendKeys(Remarks, "Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
					testData.get("ReturnRemarks"), "Entered value should be displayed for the field.",
					"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");
			click2(submitlabel, "Click Submit button",
					"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
					"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
			TimeUtil.shortWait();
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
			click2(EsignProceed, "Click on Proceed button.",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
					"Proceed button");
			saveUniqueCode(driver, Confirmationtext);
			mainDocUniqueCode1 = ActionEngine.uniqueCode;
			setMainDocUniqueCode(initMainDocUniqueCode1 = mainDocUniqueCode1);
			TimeUtil.shortWait();
			click2(btnDonePopUpRevision, "Click on Done button",
					"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
					"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
					"Done button");
			TimeUtil.shortWait();

			switchToDefaultContent(driver);

		}

		
		// ........................................Document Transfer Modification
			// RE-initation................................................................

			public void DocumentTransfer_Modification_Re_Initiation(HashMap<String, String> testData) {

				TimeUtil.shortWait();
				waitForElementVisibile(docsiQIcon);
				click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
						CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
				click2(documentManagerMenu, "Click on Document Manager Menu.",
						CommonStrings.DocumentManagermenuApproval_AC.getValue(),
						CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
				TimeUtil.shortWait();

				click2(documentTransferReinitiateMenu, CommonStrings.DocumentTranferApproval_DC.getValue(),
						CommonStrings.DocumentTranferApproval_AC.getValue(),
						CommonStrings.DocumentTranferApprpval_AR.getValue(), "Approval Menu");

				click2(documentTransferMenuReinitation, "Click on Document Transfer Menu",
						"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
						"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
						"Document Transfer Menu");
				switchToBodyFrame(driver);
				click2(documentTransferModificationModifyMenu, "Click on Document Transfer Modification Menu",
						"<div><b>*</b> Document Transfer modification Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
						"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
						"Document Transfer Menu");
				

				TimeUtil.shortWait();
				
					click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
						CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
						CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
				TimeUtil.shortWait();
				click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
						"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
						"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
						"Document Transfer Unique Code option");
				TimeUtil.shortWait();
				sendKeys(dropdownsearchbyuniquecodetextbox,
						"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.",documentTransferUniqueCode,
						"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
						"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
				click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
				click2(DocumentTransferUniquecodevalue, "Click on Document Transfer Unique Code value.",
						"<div><b>*</b> Document Transfer Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
						"Document Transfer Unique Code value.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
						"Document Transfer Unique Code value");

				TimeUtil.shortWait();
				sendKeys(valueOtherDetails, "Enter valid Other Details (If Any) into Other Details textbox.",
						testData.get("Otherdetails"),
						"Other Details data should be entered and it should be diplayed in a Other Details textbox.",
						"Other Details.", "Other Details (if Any) Textbox");

				scrollToViewElement(DocumentTransferRemarks);

				sendKeys(DocumentTransferRemarks,
						"Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
						testData.get("ReturnRemarks"), "Entered value should be displayed for the field.",
						"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");
				click2(submit_2label, "Click on Submit button",
						"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
						"Submit button.</div><div><b>*</b> e-sign popup is displayed if e-sign is configured.</div>",
						"Submit Button");
				TimeUtil.shortWait();
				sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
						CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
				click2(EsignProceed, "Click on Proceed button",
						"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
						"Proceed button.</div>"
								+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
						"Proceed button");
				saveUniqueCode(driver, Confirmationtext);
				mainDocUniqueCode = ActionEngine.uniqueCode;
				setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
				TimeUtil.shortWait();
				click2(btnDonePopUpRevision, "Click on Done button",
						"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
						"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
						"Done button");
			
		
			}
			// -------------Document Transfer Modification Approve--------------------------------

			
			public void DocumentTransfer_Modification_Approve(HashMap<String, String> testData) {
				waitForElementVisibile(docsiQIcon);
				TimeUtil.shortWait();
				waitForElementVisibile(docsiQIcon);
				click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
						CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
				click2(documentManagerMenu, "Click on Document Manager Menu.",
						CommonStrings.DocumentManagermenuApproval_AC.getValue(),
						CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
				click2(documentTransferApprovalMenu, CommonStrings.DocumentTranferApproval_DC.getValue(),
						CommonStrings.DocumentTranferApproval_AC.getValue(),
						CommonStrings.DocumentTranferApprpval_AR.getValue(), "Approval Menu");
				click2(documentTransferMenuAproval, "Click on Document Transfer Menu",
						"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
						"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
						"Document Transfer Menu");
				
				switchToBodyFrame(driver);
				click2(documentTransferModificationModifyMenu, "Click on Document Transfer Modification Menu",
						"<div><b>*</b> Document Transfer modification Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
						"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
						"Document Transfer Menu");
				
				
				
						TimeUtil.shortWait();
			
					
				click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
						CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
						CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
				TimeUtil.shortWait();
				click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
						"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
						"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
						"Document Transfer Unique Code option");
				TimeUtil.shortWait();
				sendKeys(dropdownsearchbyuniquecodetextbox,
						"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.",documentTransferUniqueCode,
						"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
						"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
				click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
				TimeUtil.longwait();
				TimeUtil.longwait();
				
				click2(DocumentTransferUniquecodevalue, "Click on Document Transfer Unique Code value.",
						"<div><b>*</b> Document Transfer Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
						"Document Transfer Unique Code value.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
						"Document Transfer Unique Code value");
				TimeUtil.longwait();
				
				scrollToViewElement(finalstatusinitiatedlabel);
				scrollToViewElement(labelDecision);
				TimeUtil.shortertWait();
				
				click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
						CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
				sendKeys(Remarks, "Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
						testData.get("ReturnRemarks"), "Entered value should be displayed for the field.",
						"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");
				click2(submitlabel, "Click Submit button",
						"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
						"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
				TimeUtil.shortWait();
				sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
						CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
				click2(EsignProceed, "Click on Proceed button.",
						"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
						"Proceed button.</div>"
								+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
						"Proceed button");
				saveUniqueCode(driver, Confirmationtext);
				mainDocUniqueCode1 = ActionEngine.uniqueCode;
				setMainDocUniqueCode(initMainDocUniqueCode1 = mainDocUniqueCode1);
				TimeUtil.shortWait();
				click2(btnDonePopUpRevision, "Click on Done button",
						"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
						"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
						"Done button");
				TimeUtil.shortWait();

				switchToDefaultContent(driver);

			}
			// .....................................Document Transfer modification AuditTrails............................................................

			public void DocumentTransfer_Modification_AuditTrails(HashMap<String, String> testData) {

				TimeUtil.shortWait();
				waitForElementVisibile(docsiQIcon);
				click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
						CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
				click2(documentManagerMenu, "Click on Document Manager Menu.",
						"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Audit Trails Menu Should be displayed.</div>",
						"Document Manager Menu.</div><div><b>*</b> Audit Trails Menu is displayed.</div>",
						"Document Manager Menu");
				scrollToViewElement(auditTrails);
				click2(auditTrails, CommonStrings.DocumentmanagerAudittrails_DC.getValue(),
						CommonStrings.DocumentmanagerAudittrails_AC.getValue(),
						CommonStrings.DocumentmanagerAudittrails_AR.getValue(), "Audit Trails Menu");
				scrollToViewElement(document_TransferMenu);
				click2(document_TransferMenu, CommonStrings.DocumentTranferMenuAuditTrails_DC.getValue(),
						CommonStrings.DocumentTranferMenuAuditTrails_AC.getValue(),
						CommonStrings.DocumentTranferMenuAuditTrails_AR.getValue(), "Document Transfer Menu");
				TimeUtil.shortWait();
				switchToBodyFrame(driver);
		
				click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
						CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
						CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
				TimeUtil.longwait();
				
				click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
						"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
						"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
						"Document Transfer Unique Code Option");
				TimeUtil.longwait();
				
				sendKeys(dropdownsearchbyuniquecodetextbox,
						"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.",documentTransferUniqueCode,
						"Document Transfer Unique Code should be entered and it should be displayed in Document Transfer Unique Code textbox.",
						"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
				click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
				TimeUtil.longwait();
				
				click2(DocumentTransferUniquecodevalue, "Click on Document Unique Code Value.",
						"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen should be displayed.</div><div><b>*</b> All the details should be displayed.</div><div><b>*</b> Verify all the details.</div>",
						"Document Unique Code value.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen is displayed.</div><div><b>*</b> All the details are displayed.</div><div><b>*</b> Verify all the details.</div>",
						"Document Transfer Unique Code value");
			
				TimeUtil.shortWait();
				
				driver.switchTo().frame(0);
					
				click2(DocumentTransferModificationAuditTrails, "Click on Document Unique Code Value.",
						"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen should be displayed.</div><div><b>*</b> All the details should be displayed.</div><div><b>*</b> Verify all the details.</div>",
						"Document Unique Code value.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen is displayed.</div><div><b>*</b> All the details are displayed.</div><div><b>*</b> Verify all the details.</div>",
						"Document Transfer Unique Code value");
				TimeUtil.shortWait();
				
				click2(DocumentTransferModificationAuditTrailsProceedButton, "Click on Document Unique Code Value.",
						"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen should be displayed.</div><div><b>*</b> All the details should be displayed.</div><div><b>*</b> Verify all the details.</div>",
						"Document Unique Code value.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen is displayed.</div><div><b>*</b> All the details are displayed.</div><div><b>*</b> Verify all the details.</div>",
						"Document Transfer Unique Code value");
				
				TimeUtil.shortWait();
				scrollToViewElement(closebuttonAuditTrails);
				TimeUtil.shortWait();
				click2(closebuttonAuditTrails, "Click on Close icon.",
						"<div><b>*</b> Close icon should be clicked.</div><div><b>*</b> Document Transfer Audit Trails screen should be displayed.</div>",
						"Close icon.</div><div><b>*</b> Document Transfer Audit Trails screen is displayed.</div>",
						"Close Icon");
				switchToDefaultContent(driver);
				switchToBodyFrame(driver);
			}

}
