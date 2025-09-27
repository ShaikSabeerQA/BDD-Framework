package com.Automation.Pages.DocumentTransfer_Registration_Approval_AuditTrails320V;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ImportRegistration_Approvaland_AuditTrails320V.Import_RegistrationInitiation;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Document_Transfer_Registration_Approve extends ActionEngine {

	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

	}

	JavascriptExecutor js = (JavascriptExecutor) driver;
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

//	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
//	WebElement iconCalender;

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

//...................Document Transfer AuditTrails......................................................................
	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0111")
	WebElement document_TransferMenu;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement labelDocumentTransferAuditTrails;

	@FindBy(xpath = "//span[text()='Document Transfer ']/parent::div")
	WebElement documentTransferAuditTrailsLabel;

	public void DocumentTransfer_Registration(HashMap<String, String> testData)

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
		js.executeScript("arguments[0].scrollIntoView();", documentTransferMenu);
		highLightEle(driver, documentTransferMenu, "Document Transfer Menu", test);
		click2(documentTransferMenu, "Click on Document Transfer Menu.",
				"<div><b>*</b> Document Transfer Menu should be clicked.</div><div><b>*</b> 'Document Transfer Plant List' screen should be displayed.",
				"Document Transfer Menu.</div><div><b>*</b> 'Document Transfer Plant List' screen is displayed.</div>",
				"Document Transfer Menu");

		switchToBodyFrame(driver);
		highLightEle(driver, documentTransferPlantListlabel, "Document Transfer Plant List Label", test);
		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		sendKeys(textboxSearchThisPage, "Enter valid Plant Unique code into 'Search this Page' textbox.",
				testData.get("Uniquecode"), "<div><b>*</b> Plant Unique Code should be entered.</div>",
				"Plant Unique Code.</div>", "Search this page textbox");

		highLightEle(driver, advancesearchbutton, "button TotalRecord", test);
		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");

		highLightEle(driver, totalrecordcount, "Total Records button ", test);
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

		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
//		highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
				CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
				"Search by dropdown");
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("PlantUniqueCode"), testData.get("PlantUniqueCode"));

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

		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
//		highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.DocumentTranfer_DC.getValue(),
				CommonStrings.DocumentTranfer_AC.getValue(), CommonStrings.DocumentTranfer_AR.getValue(),
				"Search by dropdown");
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("PlantNameLabel"), testData.get("PlantNameLabel"));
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

		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
//		highLightEle(driver, AdvancedSearchbutton, "Advanced Search button", test);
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

		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("PlantUniqueCode"), testData.get("PlantUniqueCode"));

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

		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);

//		String uniquecode = Import_RegistrationInitiation.mainDocUniqueCode;
		sendKeys(textboxSearchThisPage, "Enter valid Document Unique code into 'Search this Page' textbox.", Import_RegistrationInitiation.mainDocUniqueCode,
				"<div><b>*</b> Document Unique Code should be entered.</div>", "Document Unique Code.</div>",
				"Search this page textbox");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		sendText(dropdownsearchbytextbox, testData.get("DocumentUniquecodelabel"),
//				testData.get("DocumentUniquecodelabel"));
		highLightEle(driver, labelDocumentUniqueCode, "SearchBy Dropdown Uniquecode", test);
		click2(labelDocumentUniqueCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div><div><b>*</b> Document Unique Code Textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code Textbox is displayed.</div>",
				"Document Unique Code Option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.",
				Import_RegistrationInitiation.mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
				"Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		sendText(dropdownsearchbytextbox, testData.get("DocumentTitlelabel"), testData.get("DocumentTitlelabel"));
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		sendText(dropdownsearchbytextbox, testData.get("DocumentUniquecodelabel"),
//				testData.get("DocumentUniquecodelabel"));
		highLightEle(driver, labelDocumentUniqueCode, "SearchBy Dropdown Uniquecode", test);
		click2(labelDocumentUniqueCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div><div><b>*</b> Document Unique Code Textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code Textbox is displayed.</div>",
				"Document Unique Code Option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Document Unique Code into textbox.",
				Import_RegistrationInitiation.mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.",
				"Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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

		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Initiated along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");

//		ESign esign2 = PageFactory.initElements(driver, ESign.class);
//		TimeUtil.shortWait();
//		esign2.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1"));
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

//........................................Document Transfer Approval................................................................

	public void DocumentTransfer_Registration_Approval(HashMap<String, String> testData) {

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
		highLightEle(driver, labelDocumentTransferApprovalTasks, "Document Transfer Approval Tasks Label", test);
		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		String uniquecode = Document_Transfer_Registration_Approve.mainDocUniqueCode;
		sendKeys(textboxSearchThisPage, "Enter valid Document Transfer Unique code into 'Search this Page' textbox.",
				uniquecode, "<div><b>*</b> Document Transfer Unique Code should be entered.</div>",
				"Document Transfer Unique Code.</div>", "Search this page textbox");

		highLightEle(driver, advancesearchbutton, "button TotalRecord", test);
		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");

		highLightEle(driver, totalrecordcount, "Total Records button ", test);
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("DocumentTransferUniquecodeLabel"),
//				testData.get("DocumentTransferUniquecodeLabel"));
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("DocumentTitleLabel"), testData.get("DocumentTitleLabel"));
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("DocumentTransferUniquecodeLabel"),
//				testData.get("DocumentTransferUniquecodeLabel"));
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into 'Search This Page' textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered.</div><div><b>*</b> Remarks/Reasons should be displayed into Remarks/Reasons textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
//		click(buttonSearchIcon, "Search Icon");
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
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Transfer Registration Approved along with Document Transfer Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.shortertWait();
//		esign2.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		TimeUtil.shortWait();
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Done button");

	}

//.....................................Document Transfer AuditTrails............................................................

	public void Document_Transfer_AuditTarils(HashMap<String, String> testData) {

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
		js.executeScript("arguments[0].scrollIntoView();", auditTrails);
		highLightEle(driver, auditTrails, "Audit Trails Menu", test);
		click2(auditTrails, CommonStrings.DocumentmanagerAudittrails_DC.getValue(),
				CommonStrings.DocumentmanagerAudittrails_AC.getValue(),
				CommonStrings.DocumentmanagerAudittrails_AR.getValue(), "Audit Trails Menu");
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", document_TransferMenu);
		highLightEle(driver, document_TransferMenu, "Document Transfer Menu", test);
		click2(document_TransferMenu, CommonStrings.DocumentTranferMenuAuditTrails_DC.getValue(),
				CommonStrings.DocumentTranferMenuAuditTrails_AC.getValue(),
				CommonStrings.DocumentTranferMenuAuditTrails_AR.getValue(), "Document Transfer Menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		highLightEle(driver, labelDocumentTransferAuditTrails, "Document Transfer Audit Trails Label", test);

		highLightEle(driver, clientsearchbutton, "Search this page icon", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		String uniquecode = Document_Transfer_Registration_Approve.mainDocUniqueCode;

		sendKeys(textboxSearchThisPage, "Enter valid Document Transfer Unique code into 'Search this Page' textbox.",
				uniquecode, "<div><b>*</b> Document Transfer Unique Code should be entered.</div>",
				"Document Transfer Unique Code.</div>", "Search this page textbox");

		highLightEle(driver, advancesearchbutton, "button TotalRecord", test);
		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("DocumentTransferUniquecodeLabel"),
//				testData.get("DocumentTransferUniquecodeLabel"));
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("DocumentTitleLabel"), testData.get("DocumentTitleLabel"));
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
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
//		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
//		sendText(dropdownsearchbytextbox, testData.get("DocumentTransferUniquecodeLabel"),
//				testData.get("DocumentTransferUniquecodeLabel"));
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
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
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
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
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
		js.executeScript("arguments[0].scrollIntoView();", closebuttonAuditTrails);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		click2(closebuttonAuditTrails, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div><div><b>*</b> Document Transfer Audit Trails screen should be displayed.</div>",
				"Close icon.</div><div><b>*</b> Document Transfer Audit Trails screen is displayed.</div>",
				"Close Icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
	}

}
