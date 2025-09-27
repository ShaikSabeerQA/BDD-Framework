package com.Automation.Pages.Document_Transfer_Flows_310V;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ImportRegistration_Approvaland_AuditTrails_Testcase_310.Import_Registration_Approval_Audit_Trails_310V;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Document_Transfer_Flow_310V_DT extends ActionEngine {

	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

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

	@FindBy(id = "DMS_Document Manager_Transactions_MENU0111")
	WebElement documentTransferMenu;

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

	@FindBy(id = "DMS_Document Manager_Approval_MENU0111")
	WebElement documentTransferMenuAproval;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement labelDocumentTransferApprovalTasks;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Document Transfer Unique Code ']")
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

	public void DocumentTransfer_Registration_310V(HashMap<String, String> testData)
//		(String Uniquecode,String	PlantUniqueCode	,String PlantNameLabel	,
//				String PlantName,String	DocumentUniquecode	,String DocumentUniquecodelabel
//				,String DocumentTitlelabel,String DocumentTitle	,String Otherdetails
	{
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transactionMenu, "Transaction Menu", test);
		click2(transactionMenu, "Click on Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
		scrollToViewElement(documentTransferMenu);
		highLightEle(driver, documentTransferMenu, "Document Transfer Menu", test);
		click2(documentTransferMenu, "Click on Document Transfer Menu.",
				"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> ‘Document Transfer Plant List’ screen should be displayed.",
				"Document Transfer Menu.</div><div><b>*</b> ‘Document Transfer Plant List’ screen is displayed.</div>",
				"Document Transfer Menu");

		switchToBodyFrame(driver);
		highLightEle(driver, documentTransferPlantListlabel, "Document Transfer Plant List Label", test);
		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
//			sendText(textboxSearchThisPage, Uniquecode, Uniquecode);

		sendKeys(textboxSearchThisPage, "Enter valid Plant Unique code into ‘Search this Page’ textbox.",
				testData.get("Uniquecode"), "<div><b>*</b> Plant Unique Code should be entered.</div>",
				"Plant Unique Code.</div>", "Search this page textbox");

		highLightEle(driver, advancesearchbutton, "button TotalRecord", test);
		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");

		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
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
		click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
				CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
				"Search by dropdown");

		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, dropdowndPlantUniquecodelabel, "Plant UniqCode Label", test);
		highLightEle(driver, dropdownPlantNamelabel, "Plant Name Label", test);
		highLightEle(driver, dropdownInitiatedBetweenlabel, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, totalrecordcount, "Total Records button", test);

		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
//			highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
				CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
				"Search by dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("PlantUniqueCode"), testData.get("PlantUniqueCode"));

		highLightEle(driver, dropdowndPlantUniquecodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndPlantUniquecodelabel, "Click on Plant Unique Code option.",
				"<div><b>*</b> Plant Unique Code option should be clicked.</div><div><b>*</b> Plant Unique Code textbox should be displayed.</div>",
				"Plant Unique Code.</div><div><b>*</b> Plant Unique Code textbox is displayed.</div>",
				"Plant Unique Code option");

		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);

		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter Valid Plant Code intoPlant Code textbox.",
				testData.get("Uniquecode"), "Plant Code should be entered and displayed in Plant Code textbox.",
				"Plant Code", "Plant Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();

		highLightEle(driver, totalrecordcount, "Total Records button", test);

		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
//			highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
				CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
				"Search by dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("PlantNameLabel"), testData.get("PlantNameLabel"));
		highLightEle(driver, dropdownPlantNamelabel, "Document Title Label", test);
		click2(dropdownPlantNamelabel, "Click on Plant Name option.",
				"<div><b>*</b> Plant Name option should be clicked.</div><div><b>*</b> Plant Name Like textbox should be displayed.</div>",
				"Plant Name.</div><div><b>*</b> Plant Name Like textbox is displayed.</div>", "Plant Name Option");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Document Title Textbox", test);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Plant Name into textbox.", testData.get("PlantName"),
				"Plant Name should be entered and displayed in textbox.", "Plant Name.", "Plant Name Textbox.");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, totalrecordcount, "Total Records button", test);

		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
//			highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
				CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
				"Search by dropdown");
		highLightEle(driver, dropdownInitiatedBetweenlabel, "Initiated Between dropdown", test);
		click2(dropdownInitiatedBetweenlabel, "Click on Initiated Date option.",
				"<div><b>*</b> Initiated Date option should be clicked.</div><div><b>*</b> Current dates and calender icon should be displayed.</div>",
				"Initiated Date option.</div><div><b>*</b> Current dates and calender icon is displayed.</div>",
				"Initiated Date Option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on Calender Icon.",
				"<div><b>*</b> Calender Icon should be clicked.</div><div><b>*</b> Calenders should be displayed.</div>",
				"Calender Icon.</div><div><b>*</b> Calenders are displayed.</div>", "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, totalrecordcount, "Total Records button", test);

		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		TimeUtil.shortWait();
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
				CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
				"Search by dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("PlantUniqueCode"), testData.get("PlantUniqueCode"));

		highLightEle(driver, dropdowndPlantUniquecodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndPlantUniquecodelabel, "Click on Plant Unique Code option.",
				"<div><b>*</b> Plant Unique Code option should be clicked.</div><div><b>*</b> Plant Unique Code textbox should be displayed.</div>",
				"Plant Unique Code.</div><div><b>*</b> Plant Unique Code textbox is displayed.</div>",
				"Plant Unique Code option");

		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);

		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter Valid Plant Code into Plant Code textbox.",
				testData.get("Uniquecode"), "Plant Code should be entered and displayed in Plant Code textbox.",
				"Plant Code", "Plant Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, totalrecordcount, "Total Records button", test);

		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelPlantUniquecode, "Plant UniqueCode Label", test);
		highLightEle(driver, valuePlantUniquecode, valuePlantUniquecode.getText(), test);
		highLightEle(driver, labelPlantName, "Plant Name Label", test);
		highLightEle(driver, valuePlantName, valuePlantName.getText(), test);
		highLightEle(driver, valuePlantUniquecode, valuePlantUniquecode.getText(), test);
		click2(valuePlantUniquecode, "Click on Plant Unique Code Value.",
				"<div><b>*</b> Plant Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
				"Plant Unique Code Value.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
				"Plant Unique Code Value");
		highLightEle(driver, labelDocumentTransferDocumentList, "Document Transfer Document List Label", test);
		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
//			sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		String uniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode;
		sendKeys(textboxSearchThisPage, "Enter valid Document Unique code into ‘Search this Page’ textbox.", uniquecode,
				"<div><b>*</b> Document Unique Code should be entered.</div>", "Document Unique Code.</div>",
				"Search this page textbox");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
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
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferSearchby_DC.getValue(),
				CommonStrings.DocumentTranferSearchby_AC.getValue(),
				CommonStrings.DocumentTranferSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, labelDocumentUniqueCode, "Plant UniqCode Label", test);
		highLightEle(driver, labelDocumentTitle, "Plant Name Label", test);
		highLightEle(driver, labelInitiatedbetween, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferSearchby_DC.getValue(),
				CommonStrings.DocumentTranferSearchby_AC.getValue(),
				CommonStrings.DocumentTranferSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentUniquecodelabel"),
//					testData.get("DocumentUniquecodelabel"));
		highLightEle(driver, labelDocumentUniqueCode, "SearchBy Dropdown Uniquecode", test);
		click2(labelDocumentUniqueCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div><div><b>*</b> Document Unique Code Textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code Textbox is displayed.</div>",
				"Document Unique Code Option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.", uniquecode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
				"Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferSearchby_DC.getValue(),
				CommonStrings.DocumentTranferSearchby_AC.getValue(),
				CommonStrings.DocumentTranferSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentTitlelabel"), testData.get("DocumentTitlelabel"));
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		click2(labelDocumentTitle, "Click on Document Title Option.",
				"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title Like textbox should be displayed.</div>",
				"Document Title Option.</div><div><b>*</b> Document Title Like textbox is displayed.</div>",
				"Document Title Option");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Document Title Like Textbox", test);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Title into Document Title Like textbox.",
				testData.get("DocumentTitle"),
				"Document Title should be entered and it should be displayed in Document Title Like textbox.</div>",
				"Document Title.", "Document Title Like Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferSearchby_DC.getValue(),
				CommonStrings.DocumentTranferSearchby_AC.getValue(),
				CommonStrings.DocumentTranferSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, labelInitiatedbetween, "Initiated Between dropdown", test);
		click2(labelInitiatedbetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option.");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on Calender Icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferSearchby_DC.getValue(),
				CommonStrings.DocumentTranferSearchby_AC.getValue(),
				CommonStrings.DocumentTranferSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentUniquecodelabel"),
//					testData.get("DocumentUniquecodelabel"));
		highLightEle(driver, labelDocumentUniqueCode, "SearchBy Dropdown Uniquecode", test);
		click2(labelDocumentUniqueCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div><div><b>*</b> Document Unique Code Textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code Textbox is displayed.</div>",
				"Document Unique Code Option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.", uniquecode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
				"Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, documentUniqueCodelabel2, "Document Uniquecode Label", test);
		highLightEle(driver, documentUniqueCodevalue2, documentUniqueCodevalue2.getText(), test);
		highLightEle(driver, documentTitlelabel2, "Document Title Label", test);
		highLightEle(driver, documentTitlevalue2, documentTitlevalue2.getText(), test);
		highLightEle(driver, labelEffectiveDate, "Effective Date Label", test);
		highLightEle(driver, valueEffectiveDate, valueEffectiveDate.getText(), test);
		highLightEle(driver, labelReviewefore, "Review Before Label", test);
		highLightEle(driver, valueReviewefore, valueReviewefore.getText(), test);
		highLightEle(driver, labelVersionNumber, "Version Number Label", test);
		highLightEle(driver, valueVersionNumber, valueVersionNumber.getText(), test);
		highLightEle(driver, documentUniqueCodelabel2, "Document Uniquecode Label", test);
		highLightEle(driver, documentUniqueCodevalue2, documentUniqueCodevalue2.getText(), test);
		click2(documentUniqueCodevalue2, "Click on Document Unique Code value.",
				"Document Unique Code Value should be clicked.</div><div><b>*</b> Document Transfer Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Document Transfer Registration Initiation screen is displayed.</div>",
				"Document Unique Code value");
		TimeUtil.shortWait();
		highLightEle(driver, labelDocumentTransferRegistrationInitiation,
				"Document Transfer Registration Initiation Label", test);
		highLightEle(driver, viewExistingbutton, viewExistingbutton.getText(), test);
		highLightEle(driver, buttonSubmit, "Submit button Label", test);
		highLightEle(driver, labelDocumentTransferUniqueCode, "Document Transfer UniqueCode", test);
		highLightEle(driver, valueDocumentTransferUniqueCode, valueDocumentTransferUniqueCode.getText(), test);
		highLightEle(driver, labelDocumentUCode, "Document UniqueCode", test);
		highLightEle(driver, valueDocumentUCode, valueDocumentUCode.getText(), test);
		highLightEle(driver, labelDocumentTitle2, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle2, valueDocumentTitle2.getText(), test);
		highLightEle(driver, labelSelectedPlant, "Selected Plant Label", test);
		highLightEle(driver, valueSelectedPlant, valueSelectedPlant.getText(), test);
		highLightEle(driver, labelOtherDetails, "Other Details (If Any) Label", test);
		highLightEle(driver, valueOtherDetails, "Other Details Textbox", test);
		sendKeys(valueOtherDetails, "Enter valid Other Details (If Any) into Other Details textbox.",
				testData.get("Otherdetails"),
				"Other Details data should be entered and it should be diplayed in a Other Details textbox.",
				"Other Details.", "Other Details (if Any) Textbox");
		highLightEle(driver, labelAssociatedDocumentsList, "Associated Documents List Label", test);
		highLightEle(driver, labelAssociatedDocumentsUniquecode, "Document Unique Label Code", test);
		highLightEle(driver, valueAssociatedDocumentsUniquecode, valueAssociatedDocumentsUniquecode.getText(), test);
		highLightEle(driver, labelAssociatedDocumentsTitle, "Document Title Label", test);
		highLightEle(driver, valueAssociatedDocumentsTitle, valueAssociatedDocumentsTitle.getText(), test);
		highLightEle(driver, labelAssociatedDocumentsEffectiveDate, "Effective Date Label", test);
		highLightEle(driver, valueAssociatedDocumentsEffectiveDate, valueAssociatedDocumentsEffectiveDate.getText(),
				test);
		highLightEle(driver, labelAssociatedDocumentsReviewBefore, "Review Before Label", test);
		highLightEle(driver, valueAssociatedDocumentsReviewBefore, valueAssociatedDocumentsReviewBefore.getText(),
				test);
		highLightEle(driver, labelAssociatedDocumentsVersionNumber, "Version Number Label", test);
		highLightEle(driver, valueAssociatedDocumentsVersionNumber, valueAssociatedDocumentsVersionNumber.getText(),
				test);
		highLightEle(driver, labelAssociatedDocumentsTransferSatus, "Transfer Status Label", test);
		highLightEle(driver, valueAssociatedDocumentsTransferSatus, valueAssociatedDocumentsTransferSatus.getText(),
				test);
		highLightEle(driver, labelAssociatedDocumentsSelect, "Select Label", test);
		TimeUtil.shortWait();
		highLightEle(driver, associatedDocumentsSelectCheckbox, "Check Box", test);
		TimeUtil.shortWait();
		click2(SelectCheckbox, "Click on Associate Document List 'Select' Check Box.",
				"<div><b>*</b> Associate Document List 'Select' Check Box should be clicked.</div><div><b>*</b> Check box should be unchecked",
				"Associate Document List 'Select' Check Box.</div><div><b>*</b> Check box is unchecked.</div>",
				"Select Check Box");
		TimeUtil.shortWait();
		highLightEle(driver, associatedDocumentsSelectCheckbox, "Check Box", test);
		TimeUtil.shortWait();
		click2(SelectCheckbox, "Again Click on Associate Document List 'Select' Check Box.",
				"<div><b>*</b> Associate Document List 'Select' Check Box should be clicked.</div><div><b>*</b> Check Box should be checked.",
				"Associate Document List 'Select' Check Box.</div><div><b>*</b> Check Box is Checked.",
				"Select Check Box");
		scrollToViewElement(viewExistinglabel);
		highLightEle(driver, viewExistinglabel, "View Existing button Label", test);
		highLightEle(driver, submit_2label, "Submit button", test);
		click2(submit_2label, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed if e-sign is configured.</div>",
				"Submit Button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Initiatorpwd1_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");

//			ESign esign2 = PageFactory.initElements(driver, ESign.class);
//			TimeUtil.shortWait();
//			esign2.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1"));
		//
		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Document List screen is displayed.</div>",
				"Done button");
		TimeUtil.shortWait();
	}

	// ........................................Document Transfer
	// Approval................................................................

	public void DocumentTransfer_Registration_Approval_310V(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagermenuApproval_AC.getValue(),
				CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
		highLightEle(driver, documentTransferApprovalMenu, "Approval Menu", test);
		click2(documentTransferApprovalMenu, CommonStrings.DocumentTranferApproval_DC.getValue(),
				CommonStrings.DocumentTranferApproval_AC.getValue(),
				CommonStrings.DocumentTranferApprpval_AR.getValue(), "Approval Menu");
		highLightEle(driver, documentTransferMenuAproval, "Document Transfer Menu", test);
		click2(documentTransferMenuAproval, "Click on Document Transfer Menu",
				"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Document Transfer Menu.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Document Transfer Menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
//		highLightEle(driver, labelDocumentTransferApprovalTasks, "Document Transfer Approval Tasks Label", test);
		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
//			sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		String uniquecode = Document_Transfer_Flow_310V_DT.mainDocUniqueCode;
		sendKeys(textboxSearchThisPage, "Enter valid Document Transfer Unique code into ‘Search this Page’ textbox.",
				uniquecode, "<div><b>*</b> Document Transfer Unique Code should be entered.</div>",
				"Document Transfer Unique Code.</div>", "Search this page textbox");

		highLightEle(driver, advancesearchbutton, "button TotalRecord", test);
		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");

		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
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
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, labelDocumentTransferUniquecode, "Doucument Transfer Uniquecode Label", test);
		highLightEle(driver, documentTitlelabel, "Document Title Label", test);
		highLightEle(driver, initiatedBetweenlabel, "Initiated Between Label", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentTransferUniquecodeLabel"),
//					testData.get("DocumentTransferUniquecodeLabel"));
		highLightEle(driver, labelDocumentTransferUniquecode, "SearchBy Dropdown Uniquecode", test);
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code Option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.", uniquecode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentTitleLabel"), testData.get("DocumentTitleLabel"));
		highLightEle(driver, documentTitlelabel, "Document Title Label", test);
		click2(documentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option.</div><div><b>*</b> Document Title textbox is displayed.</div>",
				"Document Title option");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Document Title Textbox", test);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Tilte into Document Title textbox.",
				testData.get("DocumentTitle"),
				"Document Title should be entered and it should be displayed in to Document Title textbox.",
				"Documrnt Title", "Document Title Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, initiatedBetweenlabel, "Initiated Between dropdown", test);

		click2(initiatedBetweenlabel, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option.");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on Calender Icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);

		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentTransferUniquecodeLabel"),
//					testData.get("DocumentTransferUniquecodeLabel"));
		highLightEle(driver, labelDocumentTransferUniquecode, "SearchBy Dropdown Uniquecode", test);
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.", uniquecode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, tabRegistration, "Registration Tab", test);
		highLightEle(driver, tabModification, "Modification Tab", test);
		highLightEle(driver, tabStatusChange, "Status Change Tab", test);
		highLightEle(driver, DocumentTransferUniquecodelabel, "Document Transfer UniqueCode Label", test);
		highLightEle(driver, DocumentTransferUniquecodevalue, DocumentTransferUniquecodevalue.getText(), test);
		highLightEle(driver, DocumentTitlelabel, "Document Title Label", test);
		highLightEle(driver, DocumentTitlevalue, DocumentTitlevalue.getText(), test);
		highLightEle(driver, labelInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueInitiated, valueInitiated.getText(), test);
		highLightEle(driver, labelInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueInitiatedOn, valueInitiatedOn.getText(), test);
		highLightEle(driver, DocumentTransferUniquecodelabel, "Document Transfer UniqueCode Label", test);
		highLightEle(driver, DocumentTransferUniquecodevalue, DocumentTransferUniquecodevalue.getText(), test);
		click2(DocumentTransferUniquecodevalue, "Click on Document Transfer Unique Code value.",
				"<div><b>*</b> Document Transfer Unique Code value should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
				"Document Transfer Unique Code value.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
				"Document Transfer Unique Code value");
		highLightEle(driver, labelDocumentTrasferRegistrationApproval, "Document Transfer Registration Approval Label",
				test);
		highLightEle(driver, submitbutton, "Submit button", test);
		highLightEle(driver, labelRevisionNumber, "Revision Number Label", test);
		highLightEle(driver, labelRegistration, labelRegistration.getText(), test);
		highLightEle(driver, labelDocument_Transfer_Uniquecode, "Document Transfer Uniquecode Label", test);
		highLightEle(driver, valueDocument_Transfer_Uniquecode, valueDocument_Transfer_Uniquecode.getText(), test);
		highLightEle(driver, labelDocument_Uniquecode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocument_Uniquecode, valueDocument_Uniquecode.getText(), test);
		highLightEle(driver, labelDocument_Title, "Document Title Label", test);
		highLightEle(driver, valueDocument_Title, valueDocument_Title.getText(), test);
		highLightEle(driver, labelSelect_Plant, "Select Plant Label", test);
		highLightEle(driver, valueSelect_Plant, valueSelect_Plant.getText(), test);
		highLightEle(driver, labelOther_Details, "Other Detrails (If Any)", test);
		highLightEle(driver, valueOther_Details, valueOther_Details.getText(), test);
		highLightEle(driver, labelAssociated_Documents_List, "Associated Documents List Label", test);
		highLightEle(driver, labelAssociated_Document_Uniquecode, "Associate Document Uniquecode Label", test);
		highLightEle(driver, valueAssociated_Document_Uniquecode, valueAssociated_Document_Uniquecode.getText(), test);
		highLightEle(driver, labelAssociated_Document_Title, "Associate Document Title Label", test);
		highLightEle(driver, valueAssociated_Document_Title, valueAssociated_Document_Title.getText(), test);
		highLightEle(driver, labelAssociated_Document_EffectiveDate, "Associate Document Effective Date Label", test);
		highLightEle(driver, valueAssociated_Document_EffectiveDate, valueAssociated_Document_EffectiveDate.getText(),
				test);
		highLightEle(driver, labelAssociated_Document_ReviweBefore, "Associate Document Review Before Label", test);
		highLightEle(driver, valueAssociated_Document_ReviweBefore, valueAssociated_Document_ReviweBefore.getText(),
				test);
		highLightEle(driver, labelAssociated_Document_VersionNumber, "Associate Document Version Number Label", test);
		highLightEle(driver, valueAssociated_Document_VersionNumber, valueAssociated_Document_VersionNumber.getText(),
				test);
		highLightEle(driver, labelAssociated_Document_TransferStatus, "Associate Docuemnt Transfer Status Label", test);
		highLightEle(driver, valueAssociated_Document_TransferStatus, valueAssociated_Document_TransferStatus.getText(),
				test);
		highLightEle(driver, labelAssociated_Document_Select, "Associate Document Select Label", test);
		highLightEle(driver, valueAssociated_Document_Select, "Select Check Box", test);
		highLightEle(driver, Associated_Document_Selectcheckbox, "Select Check Box", test);
		scrollToViewElement(finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		scrollToViewElement(labelDecision);
		highLightEle(driver, labelDecision, "Decision Label", test);
		highLightEle(driver, radiobuttonApprove, "Approve Radio button", test);
		highLightEle(driver, radiobuttonReturn, "Return Radio button", test);
		highLightEle(driver, rdoDrop, "Drop Radio Button", test);

		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		// click(rdoReturn, "clicking return button");
		highLightEle(driver, labelReasonsOrRemarks, "ReasonsOrRemarks Label", test);
		highLightEle(driver, textboxResonsOrRemarks, "ResonsOrRemarks Textbox", test);
		highLightEle(driver, linkAdd, "linkAdd", test);
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		highLightEle(driver, labelStandReasonsOrRemarks, "Standard ReasonsOrRemarks Label", test);
		highLightEle(driver, buttonSearchIcon, "SearchIcon button", test);
		highLightEle(driver, buttonCloseApproval, "Approval Close button", test);
		highLightEle(driver, labelResonsOrRemarksStandReasonsOrRemarks,
				labelResonsOrRemarksStandReasonsOrRemarks.getText(), test);
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered.</div><div><b>*</b> Remarks/Reasons should be displayed into Remarks/Reasons textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
//			click(buttonSearchIcon, "Search Icon");
		highLightEle(driver, labelapproved, "Approved Radio button", test);
		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, buttonRemarksCancel, "Remarks Cancel button", test);
		highLightEle(driver, buttonAddRemarks, "AddRemarks button", test);
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Document Transfer Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Document Transfer Registration Approval screen is displayed.</div>",
				"Add button");
		highLightEle(driver, ApproverSubmitbutton, "Submitt button", test);
		click2(submitlabel, "Click Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		highLightEle(driver, Esign, "e-sign Textbox", test);
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.shortertWait();
//			esign2.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		TimeUtil.shortWait();
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Done button");

	}

	// .....................................Document Transfer
	// AuditTrails............................................................

	public void Document_Transfer_AuditTarils_310V(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Audit Trails Menu Should be displayed.</div>",
				"Document Manager Menu.</div><div><b>*</b> Audit Trails Menu is displayed.</div>",
				"Document Manager Menu");
		scrollToViewElement(auditTrails);
		highLightEle(driver, auditTrails, "Audit Trails Menu", test);
		click2(auditTrails, CommonStrings.DocumentmanagerAudittrails_DC.getValue(),
				CommonStrings.DocumentmanagerAudittrails_AC.getValue(),
				CommonStrings.DocumentmanagerAudittrails_AR.getValue(), "Audit Trails Menu");

		scrollToViewElement(document_TransferMenu);
		highLightEle(driver, document_TransferMenu, "Document Transfer Menu", test);
		click2(document_TransferMenu, CommonStrings.DocumentTranferMenuAuditTrails_DC.getValue(),
				CommonStrings.DocumentTranferMenuAuditTrails_AC.getValue(),
				CommonStrings.DocumentTranferMenuAuditTrails_AR.getValue(), "Document Transfer Menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
//		highLightEle(driver, labelDocumentTransferAuditTrails, "Document Transfer Audit Trails Label", test);

		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
//			sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		String uniquecode = Document_Transfer_Flow_310V_DT.mainDocUniqueCode;

		sendKeys(textboxSearchThisPage, "Enter valid Document Transfer Unique code into ‘Search this Page’ textbox.",
				uniquecode, "<div><b>*</b> Document Transfer Unique Code should be entered.</div>",
				"Document Transfer Unique Code.</div>", "Search this page textbox");

		highLightEle(driver, advancesearchbutton, "button TotalRecord", test);
		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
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
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, labelDocumentTransferUniquecode, "Doucument Transfer Uniquecode Label", test);
		highLightEle(driver, documentTitlelabel, "Document Title Label", test);
		highLightEle(driver, initiatedBetweenlabel, "Initiated Between Label", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentTransferUniquecodeLabel"),
//					testData.get("DocumentTransferUniquecodeLabel"));
		highLightEle(driver, labelDocumentTransferUniquecode, "SearchBy Dropdown Uniquecode", test);
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code Option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.", uniquecode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Transfer Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentTitleLabel"), testData.get("DocumentTitleLabel"));
		highLightEle(driver, documentTitlelabel, "Document Title Label", test);
		click2(documentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title Like textbox should be displayed.</div>",
				"Document Title option.</div><div><b>*</b> Document Title Like textbox is displayed.</div>",
				"Document Title Option");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Document Title Textbox", test);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Tilte into Document Title Like textbox.",
				testData.get("DocumentTitle"),
				"Document Title should be entered and it should be displayed in to Document Title Like textbox.",
				"Documrnt Title", "Document Title Like Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, initiatedBetweenlabel, "Initiated Between dropdown", test);

		click2(initiatedBetweenlabel, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option.");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on Calender Icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);

		click2(dropdowndSearchBy, CommonStrings.DocumentTranferApprovalSearchby_DC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AC.getValue(),
				CommonStrings.DocumentTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
//			highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//			sendText(dropdownsearchbytextbox, testData.get("DocumentTransferUniquecodeLabel"),
//					testData.get("DocumentTransferUniquecodeLabel"));
		highLightEle(driver, labelDocumentTransferUniquecode, "SearchBy Dropdown Uniquecode", test);
		click2(labelDocumentTransferUniquecode, "Click on Document Transfer Unique Code option.",
				"<div><b>*</b> Document Transfer Unique Code option should be clicked.</div><div><b>*</b> Document Transfer Unique Code textbox should be displayed.</div>",
				"Document Transfer Unique Code option.</div><div><b>*</b> Document Transfer Unique Code textbox is displayed.</div>",
				"Document Transfer Unique Code Option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Transfer Unique Code into Document Transfer Unique Code textbox.", uniquecode,
				"Document Transfer Unique Code should be entered and it should be displayed in Document Transfer Unique Code textbox.",
				"Document Transfer Unique Code.", "Document Transfer Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, DocumentTransferUniquecodelabel, "Document Transfer UniqueCode Label", test);
		highLightEle(driver, DocumentTransferUniquecodevalue, DocumentTransferUniquecodevalue.getText(), test);
		highLightEle(driver, DocumentTitlelabel, "Document Title Label", test);
		highLightEle(driver, DocumentTitlevalue, DocumentTitlevalue.getText(), test);
		highLightEle(driver, labelInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueInitiated, valueInitiated.getText(), test);
		highLightEle(driver, labelInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueInitiatedOn, valueInitiatedOn.getText(), test);
		highLightEle(driver, revisionNumberLabel, "Revision Number Label", test);
		highLightEle(driver, revisionNumbervalue, revisionNumbervalue.getText(), test);
		highLightEle(driver, DocumentTransferUniquecodelabel, "Document Transfer UniqueCode Label", test);
		highLightEle(driver, DocumentTransferUniquecodevalue, DocumentTransferUniquecodevalue.getText(), test);
		click2(DocumentTransferUniquecodevalue, "Click on Document Unique Code Value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen should be displayed.</div><div><b>*</b> All the details should be displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value.</div><div><b>*</b> Document Transfer - Audit Trails Revision.:0 - Registration screen is displayed.</div><div><b>*</b> All the details are displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Transfer Unique Code value");
		driver.switchTo().frame(0);
		highLightEle(driver, documentTransferAuditTrailsLabel, "Document Transfer AuditTrails Label", test);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		highLightEle(driver, labelRevisionNumber, "Revision Number Label", test);
		highLightEle(driver, labelRegistration, labelRegistration.getText(), test);
		highLightEle(driver, labelDocument_Transfer_Uniquecode, "Document Transfer Uniquecode Label", test);
		highLightEle(driver, valueDocument_Transfer_Uniquecode, valueDocument_Transfer_Uniquecode.getText(), test);
		highLightEle(driver, labelDocument_Uniquecode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocument_Uniquecode, valueDocument_Uniquecode.getText(), test);
		highLightEle(driver, labelDocument_Title, "Document Title Label", test);
		highLightEle(driver, valueDocument_Title, valueDocument_Title.getText(), test);
		highLightEle(driver, labelSelect_Plant, "Select Plant Label", test);
		highLightEle(driver, valueSelect_Plant, valueSelect_Plant.getText(), test);
		highLightEle(driver, labelOther_Details, "Other Detrails (If Any)", test);
		highLightEle(driver, valueOther_Details, valueOther_Details.getText(), test);
		highLightEle(driver, labelAssociated_Documents_List, "Associated Documents List Label", test);
		highLightEle(driver, labelAssociated_Document_Uniquecode, "Associate Document Uniquecode Label", test);
		highLightEle(driver, valueAssociated_Document_Uniquecode, valueAssociated_Document_Uniquecode.getText(), test);
		highLightEle(driver, labelAssociated_Document_Title, "Associate Document Title Label", test);
		highLightEle(driver, valueAssociated_Document_Title, valueAssociated_Document_Title.getText(), test);
		highLightEle(driver, labelAssociated_Document_EffectiveDate, "Associate Document Effective Date Label", test);
		highLightEle(driver, valueAssociated_Document_EffectiveDate, valueAssociated_Document_EffectiveDate.getText(),
				test);
		highLightEle(driver, labelAssociated_Document_ReviweBefore, "Associate Document Review Before Label", test);
		highLightEle(driver, valueAssociated_Document_ReviweBefore, valueAssociated_Document_ReviweBefore.getText(),
				test);
		highLightEle(driver, labelAssociated_Document_VersionNumber, "Associate Document Version Number Label", test);
		highLightEle(driver, valueAssociated_Document_VersionNumber, valueAssociated_Document_VersionNumber.getText(),
				test);
		highLightEle(driver, labelAssociated_Document_TransferStatus, "Associate Docuemnt Transfer Status Label", test);
		highLightEle(driver, valueAssociated_Document_TransferStatus, valueAssociated_Document_TransferStatus.getText(),
				test);
		highLightEle(driver, labelAssociated_Document_Select, "Associate Document Select Label", test);
		highLightEle(driver, valueAssociated_Document_Select, "Select Check Box", test);
		highLightEle(driver, Associated_Document_Selectcheckbox, "Select Check Box", test);
		scrollToViewElement(finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, approvedlabel, "Approved Label", test);
		highLightEle(driver, valueapproved, valueapproved.getText(), test);
		highLightEle(driver, dateapproved, remarksreasonsvalue.getText(), test);
		highLightEle(driver, labelapproverremarksreasons, "Remarkes/Reasons Label", test);
		highLightEle(driver, valueapproverremarksreasons, valueapproverremarksreasons.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		scrollToViewElement(closebuttonAuditTrails);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		click2(closebuttonAuditTrails, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div><div><b>*</b> Document Transfer Audit Trails screen should be displayed.</div>",
				"Close icon.</div><div><b>*</b> Document Transfer Audit Trails screen is displayed.</div>",
				"Close Icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
	}

	// .......................Publish Registration
	// initiation//................................................

	public void Publish_Registration_Initiation_310V(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		highLightEle(driver, docManagerMenu, "document Manager Menu", test);

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		highLightEle(driver, myTasklabel, "MyTask Label", test);
		click2(myTasklabel, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, labelMyTask, "MyTask Label", test);
		highLightEle(driver, labelDocumentTasks, "Document Tasks Label", test);
		click2(labelDocumentTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		highLightEle(driver, documentTasksDocumentListlabel, "Document Tasks Document List Label", test);
		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

//		String uniquecode = DocumentTransfer_Registration_Approval_AuditTrails_310V.mainDocUniqueCode;

		String unique_code = Document_Transfer_Flow_310V_DT.mainDocUniqueCode;
		String uniquecode = unique_code.substring(0, unique_code.length() - 5);

		sendKeys(txtBxSearchThisPage, "Enter valid Document Unique code into ‘Search this Page’ textbox.", uniquecode,
				"<div><b>*</b> Document Unique Code should be entered.</div><div>* Records should be displayed based on the search criteria.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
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
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		highLightEle(driver, ddAppDocTitle, "Doc. Title Dropdown", test);
		highLightEle(driver, ddAppInitiatedBetween, "Initiated Between Dropdown", test);
		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);

		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div><div><b>*</b> Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocTitle, "Document Title", test);

		click2(ddAppDocTitle, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title textbox should be displayed.",
				"Document Title option.</div><div><b>*</b> Document Title textbox is displayed.</div>",
				"Document Title option");
		highLightEle(driver, txtLikeDocTitle, "Document title Textbox", test);
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.", testData.get("docTitle"),
				"Document Title should be entered into 'Document title' textbox and it should be displayed in a textbox.</div>",
				"Document Title", "Document Title Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(initiatedbetweenlabel, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div><div><b>*</b> Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniquecode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelDocumentUniqueCodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		highLightEle(driver, labelDocumenttitlelabel, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
		highLightEle(driver, labelDocumenttypelabel, "Document Type Label", test);
		highLightEle(driver, valueDocumentType, valueDocumentType.getText(), test);
		highLightEle(driver, labelstagelabel, "Stage Label", test);
		highLightEle(driver, valueStage, valueStage.getText(), test);
		highLightEle(driver, labelinchargegroupuser, "Incharge Group-Users Label", test);
		highLightEle(driver, valueInchargeGroupUser, valueInchargeGroupUser.getText(), test);
		highLightEle(driver, labelstatuslabel, "Status Label", test);
		highLightEle(driver, valueStatus, valueStatus.getText(), test);
		highLightEle(driver, labelDocumentUniqueCodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document publish under documents list screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document publish under documents list screen is displayed.</div>",
				"Doc. Unique Code");

		highLightEle(driver, labelDocumentPublishUnderPublishDocumentsList,
				"label Document Publish Under Publish DocumentsList", test);
		highLightEle(driver, lblUniqCode, "lblUniqCode", test);
		highLightEle(driver, lblVersionNum, "lblVersionNum", test);
		highLightEle(driver, lblDocTitle2, "lblDocTitle2", test);
		highLightEle(driver, lblVersionType, "lblVersionType", test);
		highLightEle(driver, lblDocumentType, "lblDocumentType", test);
		highLightEle(driver, lblCompltAuditTrails, "lblCompltAuditTrails", test);
		highLightEle(driver, lblPublishStatus, "lblPublishStatus", test);
		highLightEle(driver, lblTargetDate, "lblTargetDate", test);
		highLightEle(driver, selectingDocument, selectingDocument.getText(), test);

		click2(selectingDocument, "Click on 'Unique Code' of the Main Document.",
				"<div><b>*</b> Main Document Unique Code should be clicked.</div><div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Main Document Unique Code.</div><div><b>*</b> Document Publish Registration Initiation screen should be displayed.",
				"Main Document Unique Code");

		highLightEle(driver, initiatorpageHeadingPublish, "initiatorpageHeadingPublish", test);
		highLightEle(driver, lblUniqCodePublish, "lblUniqCodePublish", test);
		highLightEle(driver, valuniqcodePublish, "valuniqcodePublish", test);
		highLightEle(driver, lbldocTitlePublish, "lbldocTitlePublish", test);
		highLightEle(driver, valDocTitlePublish, "valDocTitlePublish", test);
		highLightEle(driver, lblVersionNumPunlish, "lblVersionNumPunlish", test);
		highLightEle(driver, valVersionNumPublish, "valVersionNumPublish", test);
		highLightEle(driver, lbleffectiveFromPublish, "lbleffectiveFromPublish", test);
		highLightEle(driver, txtBoxEffectiveFromPublish, "txtBoxEffectiveFromPublish", test);
		highLightEle(driver, iconCalEffectiveFromPublish, "iconCalEffectiveFromPublish", test);
		click2(iconCalEffectiveFromPublish, "Click on effective  from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, btnYesterday, "btnYesterday", test);
		click2(btnYesterday, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalEffectiveFromPublish, "iconCalEffectiveFromPublish", test);
		click2(iconCalEffectiveFromPublish, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, btnToday, "btnToday", test);
		click2(btnToday, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, txtBoxEffectiveFromPublish, "txtBoxEffectiveFromPublish", test);
		highLightEle(driver, lblReviewRequired, "lblReviewRequired", test);
		highLightEle(driver, rdo_Yes_ReviewRequiredPublish, "rdo_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, rdo_No_ReviewRequiredPublish, "rdo_No_ReviewRequiredPublish", test);
		highLightEle(driver, lblReviewbefore, "lblReviewbefore", test);
		highLightEle(driver, txtBoxReviewBfrPublish, "txtBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

//		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
//				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
//				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
//		highLightEle(driver, btnYesterday2, "btnYesterday", test);
//		click2(btnYesterday2, "Click on Yesterday button.", "Yesterday button should be clicked.", "Yesterday button.",
//				"Yesterday button");
//		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
//
//		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
//				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
//				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
//		highLightEle(driver, btnToday2, "btnToday", test);
//
//		click2(btnToday2, "Click on Today button.",
//				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
//				"Today button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
//				"Today button.");
//
//		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
//
//		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
//				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
//				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
//
//		click2(nextMonth, "Click on NextMonth button.",
//				"<div><b>*</b> NextMonth button should be clicked.</div><div>* Date should be selected.",
//				"NextMonth button.</div><div>* Date is selected.", "Next Month button");
//		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
//				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
//				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
//				"Review Before beyond date.");
//
//		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
//
//		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
//				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
//				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
//
//		click2(nextDayDate, "Click on Nextday date.",
//				"<div><b>*</b> Nextday date shouldbe clicked, date should be selected and calender should be closed.",
//				"Nextday date.", "Nextday date");

		highLightEle(driver, lblautoPublish, "lblautoPublish", test);
		highLightEle(driver, rdo_Yes_AutoDistributionPublish, "rdo_Yes_AutoDistributionPublish", test);
		highLightEle(driver, rdo_No_AutoDistributionPublish, "rdo_No_AutoDistributionPublish", test);
		highLightEle(driver, lblAutoDistPub, "lblautoPublish", test);
		highLightEle(driver, rdo_yes_autoDistribution, "rdo_Yes_AutoDistributionPublish", test);
		highLightEle(driver, rdo_No_autoDistribution, "rdo_No_AutoDistributionPublish", test);
		highLightEle(driver, lblDistDept_Pub, "lblDistDept_Pub", test);
//		highLightEle(driver, valDistDep, "valDistDep", test);
		highLightEle(driver, btnAddItemDistDept, "btnAddItemDistDept", test);

		click2(btnAddItemDistDept, "Click on Add Item button against ‘Distribution-Departments’.",
				"<div><b>*</b> Add Item button against 'Distribution-Departments’ should  be clicked.</div><div><b>*</b> Department list window should be displayed.",
				"Add Item button against‘Distribution-Departments’.</div><div><b>*</b> Department list window is displayed.",
				"Distribution-Department Add Item button");

		highLightEle(driver, titleDeptList, "titleDeptList", test);
		// click(btnRemove, "remove button");
		highLightEle(driver, iconSearch, "iconSearch", test);
		highLightEle(driver, btnDepartmentslist_advanceSearch, "btnDepartmentslist_advanceSearch", test);
		highLightEle(driver, btn_Close_Department_List, "btn_Close_Department_List", test);
		highLightEle(driver, btnCloseuserGrp, "btnCloseuserGrp", test);
		// highLightEle(driver, iconSearch, "iconSearch", test);

//		click2(iconSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
//				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
//
//		sendKeys(searchThisPagetextbox, "Enter valid Document Unique code into ‘Search this Page’ textbox.",
//			testData.get("txtFindDeptList"),
//				"<div><b>*</b> Unique Code should be entered.</div><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//				"Unique Code.</div><div><b>*</b> Records are displayed  based on the search criteria.",
//				"Search this page textbox");

//		TimeUtil.shortWait();
//		highLightEle(driver, txtBoxDeptGlobalsearch, "txtBoxDeptGlobalsearch", test);
//		waitForElementVisibile(txtBoxDeptGlobalsearch);

//		sendKeys(txtBoxDeptGlobalsearch,
//				"Enter valid data into ‘Search This ’Page text box.",
//				txtFindDeptList,
//				"Records should bedisplayed based on the search criteria.",
//				"Uniquecode and Records are displayed based on the search
//						+ " criteria.","Search This Page Textbox");

//		click2(btnApplyDeptList, "Click on Distribution department Add button.",
//				"Distribution department Add button should be clicked.", "Distribution  department Add button.",
//				"Distribution department Add button");

		click2(btnDepartmentslist_advanceSearch, "Click on Advanced search icon.",
				"<div><b>*</b> Advanced search filter should be clicked.</div><div><b>*</b> The available search filter options should  be disappeared.</div>",
				"Advanced Search filter icon.</div><div><b>*</b> The available search filter options are disappeared.</div>",
				"Advanced Search Icon");
		click2(btnDepartmentslist_advanceSearch, "Again Click onAdvanced search icon.",
				"<div><b>*</b> ‘Advanced Search’ Icon should be clicked.</div><div><b>*</b> The option to search with ‘Unique Code',‘Find’ and‘Record Limit’ should be displayed.</div>",
				"‘Advanced Search’  Icon.</div><div><b>*</b> The option to search with ‘Unique Code',‘Find’ and‘Record Limit’ are displayed.</div>",
				"Advanced Search Icon");

		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div><b>*</b> The option to search with ‘Unique Code’, ‘Department name’ should be available.</div>",
				"Search By Dropdown.</div><div><b>*</b> The option to search with ‘Unique Code’, ‘Department name’ are available.</div>",
				"Search By Dropdown");

		highLightEle(driver, dd_UniqueCode, "dd_UniqueCode", test);
		highLightEle(driver, dd_DepartmentName, "dd_DepartmentName", test);

		click2(dd_UniqueCode, "Click on Unique Code option.", "Unique Code option should be clicked.",
				"Unique Code option.", "Unique Code option");

		highLightEle(driver, lblFind, "lblFind", test);
		highLightEle(driver, txtFind, "txtFind", test);

		sendKeys(txtFind, "Enter valid Unique Code into ‘Find’ text box.", testData.get("txtFindDeptList"),
				"Unique Code should be entered and it should be displayed in the Find textbox.",
				"Unique Code and it is displayed", "Unique Code Textbox");

		highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
		highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
		highLightEle(driver, btnApplyDeptList, "btnApplyDeptList", test);
		highLightEle(driver, labelUniquecode, "UniqueCode Label", test);
		highLightEle(driver, valueUniquecode, valueUniquecode.getText(), test);
		highLightEle(driver, labelDepartmentName, "Department Name Label", test);
		highLightEle(driver, valueDepartmentName, valueDepartmentName.getText(), test);

		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, lblSearchBy_deptList, "lblSearchBy_deptList", test);

		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be cliked.<div><b>*</b> The option to searchwith ‘Unique Code’, ‘Department name’ should be available.</div>",
				"Search By Dropdown.</div><div><b>*</b> The option to search with ‘Unique Code, ‘Deparment  Name’ are available.</div>",
				"Search By Dropdown");

		click2(dd_DepartmentName, "Click on Department Name option.", "Department Name option should be clicked.",
				"Department option.", "Department Name option");

		highLightEle(driver, lblFind, "lblFind", test);
		highLightEle(driver, txtFind, "txtFind", test);

		sendKeys(txtFind, "Enter valid Department Name into find text box.", testData.get("txtFindDeptName"),
				"Entered Department Name should be dipslayed in the Find textbox.", "Department Name",
				"Department Name Textbox");

		highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
		highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
		highLightEle(driver, btnApplyDeptList, "btnApplyDeptList", test);
		highLightEle(driver, buttonaddDeptList, "add button Distribution department", test);

		click2(buttonaddDeptList, "Click on department Add button.",
				"<div><b>*</b> Department Add button should be clicked.</div><div><b>*</b> Department should be added.</div><div><b>*</b> Remove button should be displayed.</div><div><b>*</b> Selected items, Claer All columns should be displayed and Add button should be enabled.</div>",
				"Department Add button.</div><div><b>*</b> Department is added.</div><div><b>*</b> Remove button is displayed.</div><div><b>*</b> Selected items, Claer All columns are displayed and Add button is enabled.</div>",
				"Department Add button");

		TimeUtil.shortWait();
		highLightEle(driver, btnRemove, "btnRemove", test);
		highLightEle(driver, lblSelectditems, "lblSelectditems", test);
		highLightEle(driver, valueSelectditems, valueSelectditems.getText(), test);
		highLightEle(driver, lblClrAll, "Clear All Label", test);
		highLightEle(driver, buttonClrAll, "Clearr All button", test);
		highLightEle(driver, btnCancel, "btnCancel", test);
		highLightEle(driver, btnselect, "btnselect", test);

		click2(btnselect, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Document Publish  Registration Initiation  screen should be dipalyed.</div>",
				"Add button.</div><div><b>*</b> Document Publish  Registration Initiation  screen is dipalyed.</div>",
				"Add button");
		scrollToViewElement(valDistDep);
		highLightEle(driver, valDistDep, "valDistDep", test);
		highLightEle(driver, lblDeptName, "Department", test);
		highLightEle(driver, valDeptName, "Departmentvalue", test);
		highLightEle(driver, lblNoOfCopies, "No .of Copies", test);
		highLightEle(driver, valNoOfCopies, "No .of Copies value", test);
		highLightEle(driver, lblAllowToView, "Allow To View", test);
		highLightEle(driver, valueAllowToView, "Allow To Viewcheckbox", test);
		scrollToViewElement(lblPrintReason2);
		highLightEle(driver, lblPrintReason2, "Print Reason", test);
		highLightEle(driver, txtBoxPrintReason, "txtBoxPrintReason", test);

		sendKeys(txtBoxPrintReason, "Enter Print Reason into Print Reason textbox.", testData.get("printReason"),
				"Print Reason should be entered and displayed in the Print Reason textbox.", "Print Reason.",
				"Print Reason Textbox");

		highLightEle(driver, lblApproverAssignedTo, "lblApproverAssignedTo", test);
		highLightEle(driver, btnAddItemApproverReinitate, "btnAddItemApproverReinitate", test);

		click2(btnAddItemApproverReinitate, "Click Add Item button againest the‘Approver-1 Assigned To’ field.",
				"<div><b>*</b> Add Item button againest the 'Approver-1 Assigned  To' filed should be clicked.</div><div><b>*</b> Workflow Selection window should be displayed.</div>",
				"Add Item againest the 'Approver-1 Assigned To' filed.</div><div><b>*</b> Workflow Selection window is displayed.</div>",
				"Add Item button");

		highLightEle(driver, lblWorkSelection, "lblWorkSelection", test);
		highLightEle(driver, btnCloseApp, "btnCloseApp", test);
		highLightEle(driver, lblWorkTypeApprover, "lblWorkTypeApprover", test);
		highLightEle(driver, rdoAssignToUserApprover, "rdoAssignToUserApprover", test);
		highLightEle(driver, rdoAssignToGrpApprover, "rdoAssignToGrpApprover", test);

		click2(add_ItemSingle_User, "Click on Incharge Add Item button.",
				"<div><b>*</b> Incharge Add Item button should be clicked.</div><div><b>*</b> Users List window should be displayed.</div>",
				"Incharge Add Item button.</div><div><b>*</b> Users List window is displayed.</div>",
				"Incharge Add Item button");

		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightEle(driver, lblUserListHeadingSingleUser, "lblUserListHeadingSingleUser", test);
		waitForElementVisibile(btn_Close_User_list);
		highLightEle(driver, btn_Close_User_list, "btn_Close_User_list", test);
		highLightEle(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		highLightEle(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);

		click2(dropDownapproverAssignedTo, "Click on Search by dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div><b>*</b> 'UserName' and 'Role' options should be displayed.</div>",
				"Serach by dropdown.</div><div><b>*</b> 'UserName and 'Role' options are displayed'.</div>",
				"Search By Dropdown");
		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);

		highLightEle(driver, dd_SelectUserLIst_ByRole, "dd_SelectUserLIst_ByRole", test);
		click2(dd_SelectUserLIst_ByRole, "Click on Role option.", "Role option should be clicked.", "Role option.",
				"Role option");
		highLightEle(driver, txtBox_UserList, "Userlist textbox", test);

		sendKeys(txtBox_UserList, "Enter valid Role into find textbox.", Constants.role_ST,
				"Role should be entered and displayed in find textbox", "Role", "Find Textbox");

		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);

		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(dropDownapproverAssignedTo, "Click on Search by dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div><b>*</b> 'UserName' and 'Role' options should be displayed.</div>",
				"Serach by dropdown.<div><div><b>*</b> 'UserName and 'Role' options are displayed.</div>",
				"Search By Dropdown");

		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);

		click2(dd_SelectUserLIst_ByUser, "Click on UserName option.", "UserName option should be clicked.",
				"UserName option.", "UserName option");

		highLightEle(driver, txtBox_UserList, "Userlist textbox", test);

		sendKeys(txtBox_UserList, "Enter valid UserName into find textbox.", Constants.users_ST,
				"UserName should be entered and displayed  into find textbox.", "UserName", "Find Textbox");

		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);

//		click2(btnApply_UserList, "Click on Apply button.",
//				"Apply button should be clicked and Records should be dipslayed
//						+ "Based on the searchcriteria.",
//				"Apply button and Records are dipslayedBased on the search
//						+ "criteria.","Apply button");

		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		waitForElementVisibile(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();

		click2(rdo_Button_SelectUserSingle, "Click on UserName radio button.",
				"<div><b>*</b> UserName radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div><div><b>*</b> Add button is enabled.</div>", "UserName Radio button");

		highLightEle(driver, btn_cancel, "btn_cancel", test);
		highLightEle(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);

		click2(btn_Close_User_list, "Click on Close button.",
				"<div><b>*</b> Close button should  be clicked.</div><div><b>*</b> Workflow Selection window should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Selection window is displayed.</div>", "Close button");

		TimeUtil.shortWait();

		click2(rdoAssignToGrpApprover, "Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div><div><b>*</b> 'Reviewer/Approver’ Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div><div><b>*</b> 'Reviewer/Approver’ Group hyperlink is displayed.</div>",
				"Assign To Group Radio button");

		highLightEle(driver, lblReviewOrApproverGroup, "lblReviewOrApproverGroup", test);
		highLightEle(driver, approverGroupName, "approverGroupName", test);

		click2(approverGroupName, "Click on ‘Reviewer/Approver Group’ hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group’ hyperlink should be clicked.</div><div><b>*</b> User List screen should be displayed.</div>",
				"‘Reviewer/Approver Group’ hyperlink.</div><div><b>*</b> User List screen is displayed.</div>",
				"‘Reviewer/Approver Group’ hyperlink");

		highLightEle(driver, lblUserList, "lblUserList", test);
		highLightEle(driver, btnClosePopUp, "btnClosePopUp", test);
		highLightEle(driver, lblUserName, "lblUserName", test);
		highLightEle(driver, lblRole, "lblRole", test);
		highLightEle(driver, name1, name1.getText(), test);
		highLightEle(driver, name2, name2.getText(), test);
//			highLightEle(driver, name3, name3.getText(), test);
//			highLightEle(driver, name4, name4.getText(), test);
//			highLightEle(driver, name5, name5.getText(), test);
//			highLightEle(driver, name6, name6.getText(), test);
		highLightEle(driver, btnCloseuserGrp, "btnCloseuserGrp", test);

		click2(btnClosePopUp, "Click on close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> WorkFlow selection screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> WorkFlow selection screen should be displayed.</div>",
				"Close button");
		click2(btnAddApprover, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Add button");

		TimeUtil.shortWait();
		scrollToViewElement(btnPreview);
		highLightEle(driver, btnPreview, "btnPreview", test);

		click2(btnPreview, "Click on preview button.",
				"<div><b>*</b> Preview button should be clicked.</div><div><b>*</b> Document preview should be diplayed.",
				"Preview button.</div><div><b>*</b> Document preview is displayed.</div>", "Preview button");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentslistlabel, "Document List Label", test);
		highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);

		click2(mainDocHyperLink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperlink");

		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
//		highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
//		click(chngHisyHyperLink, "chngHisyHyperLink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		highLightEle(driver, btnPreviewClose, "btnPreviewClose", test);

		click2(btnPreviewClose, "Click on Document preview close icon.",
				"<div><b>*</b> Document preview close icon should be clicked.</div><div><b>*</b> Document preview should be closed.</div><div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Document preview button.</div><div><b>*</b> Document preview is closed.</div><div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Close(X) button");

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, finalSubmitPublish, "finalSubmitPublish", test);

		click2(finalSubmitPublish, "Click Main Document submit button.",
				"<div><b>*</b> Main document Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit Button");
		TimeUtil.shortWait();
		highLightEle(driver, Esign, "e-sign Textbox", test);
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Initiatorpwd1_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Document Publish Under Publish Documents List screen should be diplayed.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Document Publish Under Publish Documents List screen is displayed.</div>",
				"Proceed button");
//		click2(groupsubmit, "Click on Group submit button.",
//				"<div><b>*</b> Group submit button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
//				"Group submit button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
//				"Group submit button");

		click2(groupsubmit, "Click on Group Submit button.",
				"<div><b>*</b> Group Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
				"Group Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Group Submit Button");
		TimeUtil.shortWait();
		highLightEle(driver, Esign, "e-sign Textbox", test);
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Initiatorpwd1_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be diplayed.</div>",
				"Proceed button.</div>" + "<div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Proceed button");

		TimeUtil.mediumWait();
//		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1"));

	}

	// ........................................Publish
	// Approval.......................................................................................................

	public void Publish_Registration_Approval_310(HashMap<String, String> testData) throws Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, myTasklabel, "MyTask Label", test);
		click2(myTasklabel, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, labelMyTask, "MyTask Label", test);
		highLightEle(driver, labelDocumentTasks, "Document Tasks Label", test);
		click2(labelDocumentTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		highLightEle(driver, documentTasksDocumentListlabel, "Document Tasks Document List Label", test);
		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

//		String uniquecode = Document_Transfer_Registration_Approve.mainDocUniqueCode;
		String unique_code = Document_Transfer_Flow_310V_DT.mainDocUniqueCode;
		String uniquecode = unique_code.substring(0, unique_code.length() - 5);
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

//		click2(btnAdvancedSearch, "Enter valid data in the ‘Search This Page’ text box.",
//				"Valid data should be entered into the Search this text box and Records should be displayed based on the search criteria.",
//				"entered invalid data into the Search this page text box and ’No Data Available in Table’ is displayed.");

//		click(btnAdvancedSearch, "Click on Advanced search icon");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		highLightEle(driver, ddAppDocTitle, "Doc. Title Dropdown", test);
		highLightEle(driver, ddAppInitiatedBetween, "Initiated Between Dropdown", test);
		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);

		click2(dropdowndAppTopRecords, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniquecode,
				"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
				"Doc. Unique Code.", "Doc. Unique Code Textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocTitle, "Document Title", test);

		click2(ddAppDocTitle, "Click on Doc. Title option.",
				"<div><b>*</b> Doc. title option should be clicked </div>"
						+ "<div><b>*</b> Doc. Title textbox should be displayed.</div>",
				"Doc. Title option,</div><div><b>*</b> Doc. Title textbox is displayed.", "Doc. Title");

		highLightEle(driver, txtLikeDocTitle, "Document title Textbox", test);

		sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Doc. Title' textbox.",
				testData.get("documenttitle"),
				"Doc. Title should be entered into 'Doc. Title' textbox and it should be displayed in a textbox.",
				"Doc. Title.", "Doc. Title Textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records Count icon", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(initiatedbetweenlabel, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between");

		highLightEle(driver, iconCalender, "Calender Icon", test);

		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");

		selectDateInitiatedBtwn(btnApplyCal);
		highLightEle(driver, btnApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique Code option should be cliked.</div><div><b>*</b> Doc. Unique Code textbox should be displayed.",
				"Doc. Unique Code label and Doc. Unique Code textbox is displayed.", "Doc. Unique Code");

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Uniquecode' textbox.", uniquecode,
				"Doc. Unique Code should be entered into 'Doc. Unique Code' textbox and it should be displayed in a textbox.",
				"Doc. Unique Code.", "Doc. Unique Code Textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, selectingDocument, "Selecting Document", test);
		click2(selectingDocument, "Click on Doc. Unique Code value.",
				"<div><b>*</b> Doc. Unique Code value should be clicked.</div><div><b>*</b> Document publish under Approval Documents list screen should be displayed.</div>",
				"Doc. Unique Code value.</div><div><b>*</b> Document publish under Approval Documents list screen is displayed.</div>",
				"Doc. Unique Code value.");

		highLightEle(driver, titleHeading, "Title Heading", test);
		highLightEle(driver, labeldocumentuniquecode, labeldocumentuniquecode.getText(), test);
		highLightEle(driver, labeldocumenttitle, labeldocumenttitle.getText(), test);

		highLightEle(driver, labeldocumentversionnumber, labeldocumentversionnumber.getText(), test);
		highLightEle(driver, labeldocumentversiontype, labeldocumentversiontype.getText(), test);
		highLightEle(driver, labeldocumenttargetdate, labeldocumenttargetdate.getText(), test);
		highLightEle(driver, labeldocumenttcompleteaudit, "Complete AuditTrails Label", test);
		highLightEle(driver, labeldocumenttcompleteselectall, "Select All", test);
		highLightEle(driver, valuedocumentuniquecode1, valuedocumentuniquecode1.getText(), test);
		highLightEle(driver, valuedocumentuniquecode2, valuedocumentuniquecode2.getText(), test);
		highLightEle(driver, labelDecision, "Decision Label", test);
		highLightEle(driver, radiobuttonApprove, "Approve Radio button", test);
		highLightEle(driver, radiobuttonReturn, "Return Radio button", test);

		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		// click(rdoReturn, "clicking return button");
		highLightEle(driver, labelReasonsOrRemarks, "ReasonsOrRemarks Label", test);
		highLightEle(driver, textboxResonsOrRemarks, "ResonsOrRemarks Textbox", test);
		highLightEle(driver, linkAdd, "linkAdd", test);
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		highLightEle(driver, labelStandReasonsOrRemarks, "Standard ReasonsOrRemarks Label", test);
		highLightEle(driver, buttonSearchIcon, "SearchIcon button", test);
		highLightEle(driver, buttonCloseApproval, "Approval Close button", test);
		highLightEle(driver, labelResonsOrRemarksStandReasonsOrRemarks,
				labelResonsOrRemarksStandReasonsOrRemarks.getText(), test);
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
//		click(buttonSearchIcon, "Search Icon");
		highLightEle(driver, labelapproved, "Approved Radio button", test);
		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, buttonRemarksCancel, "Remarks Cancel button", test);
		highLightEle(driver, buttonAddRemarks, "AddRemarks button", test);
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>",
				"Add button");
		highLightEle(driver, buttonSubmitt, "Submitt button", test);

		click2(buttonSubmitt, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		highLightEle(driver, Esign, "e-sign Textbox", test);
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(labelconfirmation, Confirmationtext);

		highLightEle(driver, buttonDonePopUpRevision, "Done button", test);

		click2(buttonDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");

	}

}
