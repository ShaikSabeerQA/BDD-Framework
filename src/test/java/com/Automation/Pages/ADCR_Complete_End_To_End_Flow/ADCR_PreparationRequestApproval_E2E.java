package com.Automation.Pages.ADCR_Complete_End_To_End_Flow;

import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Base.TestEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class ADCR_PreparationRequestApproval_E2E extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);

	// - main Document Code

	public static String initMainDocUniqueCode = "";

	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

//        System.out.println("=="+docTitleText);

	}

	// Selecting Document Audit trails
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;
	
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr/child::td/a[text()='View/Comment']")
	WebElement view_comment;

	@FindBy(xpath = "//div[@id='ReviewCommentModal']/../div//span[@id='PreviewCloseBtn']")
	WebElement view_comment_close;

	@FindBy(xpath = "//span[text()=' Document Preparation ']")
	WebElement approvalMainHeading;

	@FindBy(xpath = LocatorsRepository.company)
	WebElement epiqcompany;

	@FindBy(xpath = "//span[text()='Under Approval Documents List']")
	WebElement approvalSubHeading;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Document Unique Code')]")
	WebElement documentuniquecodelabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[1]")
	WebElement documentuniquecodevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Document Title')]")
	WebElement documenttitlelabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[2]")
	WebElement documenttitlevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Version Number')]")
	WebElement versionnumberlabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[3]")
	WebElement versionnumbervalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Version Type')]")
	WebElement versiontypelabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[4]")
	WebElement versiontypevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Target Date')]")
	WebElement targetdatelabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[5]")
	WebElement targetdatevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Complete Audit Trails')]")
	WebElement completeaudittrailslabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[6]")
	WebElement completeaudittrailsvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Review Comments')]")
	WebElement reviewcommentslabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[7]")
	WebElement reviewcommentsvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Work Allocation For Others Review')]")
	WebElement workallocationlabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[8]")
	WebElement workallocationvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[contains(text(),'Select All')]")
	WebElement selectalllabel;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[9]")
	WebElement selectallvalue;

	@FindBy(id = "RvTrackSheetBtn")
	WebElement viewOrCommentHyperLink2;

	// label Review Comments TrackSheet
	@FindBy(xpath = "//span[text()=' Review Comments TrackSheet ']")
	WebElement lblreviewcommentsTrackSheet;

	// close button review comment
	@FindBy(xpath = "//span[@id='ReviewCommentCloseBtn' and @class='list-filter-icons popup-close-button iframe-popup-close-button']")
	WebElement btnCloseReviewComment;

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

	@FindBy(xpath = "//span[text()='Cycle0']/following-sibling::span")
	WebElement ddcycleNum2;

	@FindBy(xpath = "//li[text()='All Cycles']/following-sibling::li[2]")
	WebElement ddCycle1;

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

	@FindBy(xpath = "//div[@class='auditPanelContainer']/descendant::tbody[1]/tr[2]/td[1]")
	WebElement maindocComments;

	@FindBy(xpath = "//div[@class='auditPanelContainer']/descendant::tbody[2]/tr[2]/td[1]")
	WebElement associateComments;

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

	// label associate document
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[3]/tr/th[contains(text(),'Associated Documents')]")
	WebElement lblassociateDocument2;

	// label associate document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[3]/tr/th[contains(text(),'Document Unique Code')]")
	WebElement lblDocument_UniqueCode_Associate2;

	// label associate document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[3]/tr[2]/th[contains(text(),'Document Title')]")
	WebElement lblDocument_Title_Associate2;

	// value associate document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[3]/following-sibling::tbody/tr[1]/td[1]")
	WebElement valDocument_UniqueCode_Associate2;

	// value associate document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[3]/following-sibling::tbody/tr[1]/td[2]")
	WebElement valDocument_Title_Associate2;

	@FindBy(xpath = "//div[@class='auditPanelContainer']/descendant::tbody[3]/tr[2]/td[1]")
	WebElement associateComments2;
	// export to excel button
	@FindBy(id = "ExportExcelBtn")
	WebElement btnExportToExcel;

//-----------------------------Approval ------------------------------------------------------------------------------------------------------------

	// veiw hyperlink associate
	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/tr[2]/td[6]/a")
	WebElement viewHyperAssociate;

	@FindBy(xpath = "//a[text()='View/Comment']")
	WebElement viewOrCommentApproval;

	@FindBy(xpath = "//div[@style='height:500px']/preceding-sibling::div/span")
	WebElement closeviewOrCommentApproval;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;
	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement lblDocTasks;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnSearch;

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
	@FindBy(id = "PageSize")
	WebElement txtBoxRecPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement txtBoxPageNo;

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
	/*
	 * // like label
	 *
	 * @FindBy(className = "SrhDescription") WebElement lblLike;
	 */
	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	// cancel button in calender
	@FindBy(xpath = "//button[text()='Cancle' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
	WebElement btnCancelCal;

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
	@FindBy(xpath = "//button[text()='Apply']")
	WebElement btnApplyApp;

	// Doc.unique code label
	@FindBy(xpath = "//th[text()='Doc. Unique Code']")
	WebElement lblDocumentUniqCode;

	// doc title label
	@FindBy(xpath = "//th[text()='Doc. Title']")
	WebElement lblDocTitle;

	// doc type label
	@FindBy(xpath = "//th[text()='Doc Type']")
	WebElement lblDocType;

	// stage label
	@FindBy(xpath = "//th[text()='Stage']")
	WebElement lblStage;

	// incharge group/person label
	@FindBy(xpath = "//th[text()='Incharge Group/User']")
	WebElement lblInchargeGrpOrPer;

	// Status label
	@FindBy(xpath = "//th[text()='Status']")
	WebElement lblStatus;

	/*
	 * // Selecting Document
	 *
	 * @FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]") WebElement
	 * selectingDocApproval;
	 */

	// label document preparation request
	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement lblDocPrep;

	// label registration approval
	@FindBy(id = "SubTitle")
	WebElement lblRegApp;

	// Revision title lable
	@FindBy(className = "audit-revision-region-title")
	WebElement lblRevisionTitle;

	// Revision value label
	@FindBy(className = "audit-revision-region-value")
	WebElement lblRevisionValue;

	// document type label
	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lblDocumentType;

	// Document value label
	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement valDocumentValue;

	// label document Repository / section
	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]")
	WebElement lblDocumentRepoORSec;

	// document Repository / section value
	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]/following-sibling::span")
	WebElement valDocRepoOrSec;

	// Document version type label
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lblDocVersionType;

	// Document version type value
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement valDocVersionType;

	// Initial Document Title label
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lblInitialDocTitle;

	// Initial Document Title value
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement valInitialDocTitle;

	// Unique Code Definition label
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lblUniqCodeDefinition;

	// Unique Code Definition value
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement valUniqCodeDefinition;

	// Document unique code label
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lblDocUniqCode;

	// Document unique code value
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valDocUniqCode;

	// Caption value label
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]")
	WebElement lblCaptionValue;

	// Caption value value
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]/following-sibling::span")
	WebElement valCaptionValue;

	// File attachment if any label
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement lblFileAttIfAny;

	// File attachment if any value
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement valFileAttIfAny;

	// Department Type Label
	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lblDeptType;

	// Department Type value
	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement valDeptType;

	// Department name label
	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement lblDeptName;

	// Department name value
	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement valDeptName;

	// Existing version document label
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]")
	WebElement lblExistingVersionDoc;

	// Existing version document value
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement valExistingVersionDoc;

	// Final Document Title Label
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lblFinalDocTitle;

	// Final Document Title value
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement valFinalDocTitle;

	// Document Based code label
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lblDocBaseCode;

	// Document Based code value
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement valDocBaseCode;

	// document version number Label
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lblDocVersionNum;

	// document version number value
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement valDocVersionNum;

	// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChngCntrlNUmAT;

	// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChngCntrlNUmAT;

	// Approval assigned to label
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblApprovalAssigned;

	// Approval assigned to value
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valApprovalAssigned;

	// Events Label
	@FindBy(xpath = "//span[text()='Events']")
	WebElement lblEvents;

	// Approve Status label audit trail
	@FindBy(xpath = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:']")
	WebElement lblApproveStatusReviAt1;

	// Approve Status label audit trail
	@FindBy(xpath = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Completed:']")
	WebElement lblApproveStatusReviAt2;

	// Approve Status
	@FindBy(className = "approve-status")
	WebElement lblApproveStatus;

	@FindBy(xpath = "//h6[@class='status_heading']")
	WebElement finalstatus;

	@FindBy(xpath = "//span[text()='Events']")
	WebElement events;
	// initiated label
	@FindBy(xpath = "//span[@class='roundcolor']/following-sibling::p")
	WebElement lblInitiated;

	// initiated by (name) label
	@FindBy(xpath = "//p[@class='status-message']/following-sibling::p[1]")
	WebElement lblInitiatedBy;

	// initiated on (date and time) label
	@FindBy(xpath = "//p[@class='status-message']/following-sibling::p[2]")
	WebElement lblInitiatedOn;

	@FindBy(xpath = "//span[@class='event-span event-text']")
	WebElement remarksreasons;

	@FindBy(xpath = "//span[@class='event-span event-text']/following-sibling::p")
	WebElement remarksreasonstext;

	// label decision
	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement lblDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement rdoApprovebtn;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_2']/.")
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
	WebElement btnSearchIcon;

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

	@FindBy(xpath = "//input[@id='UsrsDDLList']/parent::div/child::button")
	WebElement submitbutton;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;
	// ----------------------------------------------------------------------

	@FindBy(xpath = "//span[@class='float-left  field-validation-valid']/following-sibling::button[2]")
	WebElement viewExistingbutton;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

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

	@FindBy(xpath = "//div[@id='modalBody_Remarks']/descendant::tbody/tr[1]/td[1]/input")
	WebElement selectingTheFirstRadioButton;

//---------------------------Task type mapping--------------------------------

	@FindBy(xpath = "//button[@id='btnModal_WorkAlloc_34130']")
	WebElement hyperlink_WorkAllocation;

	@FindBy(xpath = "//span[@id='select2-WrkTypeDDl-container']/following-sibling::span")
	WebElement workTypeDropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement workType_SrchTxtBx;

	@FindBy(xpath = "//ul[@id='select2-WrkTypeDDl-results']/child::li")
	WebElement workType_Option;

	@FindBy(xpath = "//button[@id='btnModal_EformIssuance_Eform']")
	WebElement addItem_ActivityDetailsFrom;

	@FindBy(xpath = "//span[@id='EformIssuance_EformbtnClientSearch']")
	WebElement srchThisPg_ActivityDetailsFrom;

	@FindBy(xpath = "//div[@id='eformListTab_filter']/child::label/child::input")
	WebElement srchThisPgTxtBx_ActivityDetailsFrom;

	@FindBy(xpath = "//span[@id='EformIssuance_EformbtnAdvSearch']")
	WebElement advncdSrch_ActivityDetailsFrom;

	@FindBy(xpath = "//span[@id='select2-EformIssuance_Eform_selectDdl-container']")
	WebElement searchByDropDown_ActivityDetailsFrom;

	@FindBy(xpath = "//ul[@id='select2-EformIssuance_Eform_selectDdl-results']/child::li[1]")
	WebElement option_ActivityDetailsFrom;

	@FindBy(xpath = "//ul[@id='select2-EformIssuance_Eform_selectDdl-results']/child::li[2]")
	WebElement option_Review_Approval_Workflow;

	@FindBy(xpath = "//input[@id='EformIssuance_Eform_FindTxt']")
	WebElement findTextBox_ActivityDetailsFrom;

	@FindBy(xpath = "//input[@id='EformIssuance_Eform_DisplayBtn']")
	WebElement applyBtn_ActivityDetailsFrom;

	@FindBy(xpath = "//button[@id='WorkFlowDetBtn_1178']")
	WebElement hyperlink_Review_Approval_Workflow;

	@FindBy(xpath = "//span[@id='WorkFlowDetCloseBtn']")
	WebElement closeIcon_workFlowDetails;

	@FindBy(xpath = "//div[@id='eformListTab_wrapper']/descendant::td/child::input")
	WebElement radioBtn_ActivityDetailsFrom;

	@FindBy(xpath = "//button[@id='EformIssuance_Eform_selectBtn']")
	WebElement addBtn_ActivityDetailsFrom;

	@FindBy(xpath = "//input[@id='WrkAllType_2']/following-sibling::label")
	WebElement radioBtn_AssignToGroup;

	@FindBy(xpath = "//button[@id='btnModal_EformIssuance_InchargeGrp']")
	WebElement inchargeGroup_AddItemButton;

	@FindBy(xpath = "//span[@id='EformIssuance_InchargeGrpbtnClientSearch']")
	WebElement srchThisPageIcon_inchargeGroup;

	@FindBy(xpath = "//div[@id='EformIssuance_InchargeGrpUserDetListTab_filter']/child::label/child::input")
	WebElement srchThisPageTxtBx_inchargeGroup;

	@FindBy(xpath = "//span[@id='EformIssuance_InchargeGrpbtnAdvSearch']")
	WebElement advancedSrchIcon_inchargeGroup;

	@FindBy(xpath = "//span[@id='select2-EformIssuance_InchargeGrp_selectDdl-container']")
	WebElement searchByDropdown_inchargeGroup;

	@FindBy(xpath = "//ul[@id='select2-EformIssuance_InchargeGrp_selectDdl-results']/child::li[1]")
	WebElement optionUniqCode_inchargeGroup;

	@FindBy(xpath = "//ul[@id='select2-EformIssuance_InchargeGrp_selectDdl-results']/child::li[2]")
	WebElement optionName_inchargeGroup;

	@FindBy(xpath = "//input[@id='EformIssuance_InchargeGrp_FindTxt']")
	WebElement findTxtBx_inchargeGroup;

	@FindBy(xpath = "//input[@id='EformIssuance_InchargeGrp_DisplayBtn']")
	WebElement applyBtn_inchargeGroup;

	@FindBy(xpath = "//input[@name='recordSelection']/following-sibling::a[@id='UserGrpDetBtn_0']")
	WebElement hyperlinkUserGrp_inchargeGroup;

	@FindBy(xpath = "//span[@id='UserGroupDetCloseBtn']")
	WebElement closeIcon_inchargeGroup;

	@FindBy(xpath = "//div[@id='EformIssuance_InchargeGrpUserDetListTab_wrapper']/descendant::a[@id='UserGrpDetBtn_0']/preceding-sibling::input")
	WebElement radioBtn_inchargeGroup;

	@FindBy(xpath = "//button[@id='EformIssuance_InchargeGrp_selectBtn']")
	WebElement addButton_inchargeGroup;

	@FindBy(xpath = "//button[@id='EformIssuance_StartDate_btn']")
	WebElement calenderIcon_StartDate;

	@FindBy(xpath = "(//div[@class='ranges']/ul/li[2])[2]")
	WebElement btnYesterday_StartDateCalender;

	@FindBy(xpath = "(//div[@class='ranges']/ul/li[1])[2]")
	WebElement btnToday_StartDateCalender;

	@FindBy(xpath = "//button[@id='EformIssuance_TargetDate_btn']")
	WebElement calenderIcon_TargetDate;

	@FindBy(xpath = "(//div[@class='calendar-table']/descendant::th[@class='next available'])[1]")
	WebElement nextmoth_TargetDate;

	@FindBy(xpath = "(//div[@class='calendar-table'])[1]/descendant::tbody/tr[4]/td[5]")
	WebElement nextDate_TargetDate;

	@FindBy(xpath = "//textarea[@id='EformIssuance_WorkItemDesc']")
	WebElement workDescription_TextBx;

	@FindBy(xpath = "//input[@id='btnConfirm']")
	WebElement submitButton_WorkAllocation;

//-------------------------work allocation initiation and approval--------------------------

	@FindBy(xpath = "//ul[@id='menuSection']/descendant::li/child::span[@title='CFT_DY_1 Initiation']")
	WebElement workAllocationInitiation_menu;

	@FindBy(xpath = "//ul[@id='menuSection']/descendant::li/child::span[@title='CFT_DY_1 Approval']")
	WebElement workAllocationApproval_menu;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement searchThisPgIcon_workAllocationInitiaton;

	@FindBy(xpath = "//input[@placeholder='Search This Page']")
	WebElement searchThisPgTxtBx_workAllocationInitiaton;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement advancedSrch_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[1]")
	WebElement topRecords250_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[2]")
	WebElement WorkItemId_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[3]")
	WebElement reviewORApproval_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[4]")
	WebElement targetDate_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[5]")
	WebElement uniqueCode_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[6]")
	WebElement title_workAllocationInitiaton;

	@FindBy(xpath = "//input[@id='SrhWorkItemId']")
	WebElement workItemID_TextBox;

	@FindBy(xpath = "//input[@id='SrhWorkFlowUcode']")
	WebElement reviewORApproval_LikeTextBox;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement uniqCode_TextBox;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement title_TextBox;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement applyButton;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tr[2]/td[2]")
	WebElement getWorkDescription;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tr[2]/td[4]")
	WebElement getTitle;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tr[2]/td[6]")
	WebElement getTargetDate;

	@FindBy(xpath = "//a[text()='View / Comments']")
	WebElement externalDocument_HyperLink;

	@FindBy(xpath = "//div[@class='table-responsive left-navgation']/descendant::tr[3]/td[1]/a")
	WebElement mainDocHyperlink;

	@FindBy(xpath = "//div[@class='table-responsive left-navgation']/descendant::tr[5]/td[1]/a")
	WebElement associate1_DocHyperLink;

	@FindBy(xpath = "//div[@class='table-responsive left-navgation']/descendant::tr[7]/td[1]/a")
	WebElement associate2_DocHyperLink;

	@FindBy(xpath = "//div[@class='table-responsive left-navgation']/descendant::tr[8]/td[1]/a")
	WebElement associate2_ChngHistoryHyperLink;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/section[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[11]/div[1]/div[1]/div[1]/span[1]")
	WebElement closeIcon_externalDocument;

	@FindBy(xpath = "//p[text()='Task Details']/parent::div/parent::div/following-sibling::div/descendant::label[1]/following-sibling::div/textarea")
	WebElement textbox_TaskDetails;

	@FindBy(xpath = "(//button[@Id='btnSubmit_1'])[1]")
	WebElement submitButton;

	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBoxtxt;

	@FindBy(id = "RemarksbtnClientSearch")
	WebElement SearchIconbtn;

	@FindBy(xpath = "//div[@id='ListTabStd_wrapper']/table/tbody/child::tr/child::td/child::input")
	WebElement returnradiobutton;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnCloseApproval;

	@FindBy(xpath = "//div[@id='ListTabStd_wrapper']/descendant::tbody/tr[1]/td/input")
	WebElement selectRemarks_RadioButton;

	@FindBy(xpath = "//input[@id='AppClsJson']/preceding-sibling::button")
	WebElement footerSubmit_CFTApproval;

	/*
	 * This Method is for Document Preparation request (Document Correction)
	 * Approval transaction
	 */

	public void aDCRpreparationApproval() {
		
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.",

				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>" + "<div><b>*</b> Transactions"
						+ "</br>" + "menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document" + "</br>" + "Manager Menu");
		click2(transMenu, "Click On Transactions Menu.",

				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu should be displayed.</div>" + "</br>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.shortWait();
		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");

		click2(btnSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",uniqueCode,
				"<div><b>*</b> Unique Code Should be entered.</div><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Unique Code.</div>", "Search this page textbox");

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked and textbox should be displayed.</div>",
				"Doc. Unique Code option and textbox is displayed.", "Doc.Unique Code option");

		// ------------------------------------------------------------------

		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into textbox.", uniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(selectingDoc, "Click on Document Unique Code.",

				"<div><b>*</b> Document Unique Code should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Approval screen should be displayed.</div>",

				"Document Unique Code."
						+ "<div><b>*</b> Document Preparation Request Registration Approval screen is displayed.</div>",
				"Document Unique Code");
		TimeUtil.shortWait();
		
		// ==================View/Comment code=====================//

		click2(view_comment, "Click on View/Comment hyperlink.",
				"View/Comment hyperlink should be clicked." + "<div><b>*</b> Preview should be displayed.",
				"View/Comment hyperlink." + "<div><b>*</b> Preview is dispalyed.", "View/Comment hyperlink");

		click2(view_comment_close, "Click on View/Comment close icon.", "View/Comment icon clicked."
				+ "<div><b>*</b> Preview should be closed.</div><div><b>*</b> document Preparation Under Approval Documents List screen should be displayed.</div>",
				"View/Comment icon."
						+ "<div><b>*</b> Preview is closed.</div><div><b>*</b> document Preparation Under Approval Documents List screen is displayed.</div>",
				"View/Comment hyperlink");
		TimeUtil.shortWait();

		click4(viewOrCommentHyperLink2, "<div><b>*</b> Review Comments TrackSheet screen should be displayed.</div>",
				"<div><b>*</b> Review Comments TrackSheet screen is displayed.</div>",
				"View Review Comment(s) hyperlink");
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click4(ddCycleNumber, "<div><b>*</b> Option to select 'All Cycles' and 'Cycle0' should be availabel.</div>",
				"<div><b>*</b> Option to select 'All Cycles' and 'Cycle0' is availabel.</div>", "Cycle No dropdown");
		TimeUtil.mediumWait();
		click4(ddAllCycles, "<div><b>*</b> All Cycles data should be displayed.</div>",
				"<div><b>*</b> All Cycles data is displayed.</div>", "All Cycles option");
		TimeUtil.shortWait();
		scrollToViewElement(lblassociateDocument2);
		click(ddCycleNumber, "Cycle No Dropdown");
		checkIsElemetPresent(ddCycle1);
		TimeUtil.shortWait();
		click4(ddCycle0, "<div><b>*</b> Cycle0 data should be displayed.</div>",
				"<div><b>*</b> Cycle0 data is displayed.</div>", "Cycle0 option");
		TimeUtil.mediumWait();

		if (isElemetPresent) {
			click2(ddcycleNum2, "Click on Cycle No Dropdown.",
					"<div><b>*</b> Cycle No Dropdown should be clicked."
							+ "<div><b>*</b> The options to search with 'All Cycles' , 'Cycle0' and 'Cycle1'"
							+ " should be displayed.",
					"Cycle No Dropdown."
							+ "<div><b>*</b> The options to search with 'All Cycles' , 'Cycle0' and 'Cycle1' "
							+ "are displayed.",
					"Cycle No Dropdown");

			click2(ddCycle1, "Click on Cycle1 option.",
					"<div><b>*</b> Cycle1 option should be clicked."
							+ "<div><b>*</b> Review Comments Details should be displayed.",
					"Cycle1 option." + "<div><b>*</b> Review Comments Details are displayed.", "Cycle1 option");
		}
		TimeUtil.shortWait();
		scrollToViewElement(lblassociateDocument2);
		driver.switchTo().parentFrame();
		click4(btnCloseReviewComment,
				"<div><b>*</b> Review Comments TrackSheet screen should be closed.</div><div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.<div>",
				"<div><b>*</b> Review Comments TrackSheet screen is closed.</div><div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.<div>",
				"Review Comments TrackSheet Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		String methodName = TestEngine.getTestMethodName();
		// .toLowerCase();
		System.out.println(methodName);
		// Fetch the appropriate data based on the method name
		String actionData = "";
		String confirmationMessage_Ac = "";
		String confirmationMessage_Ar = "";
		if (Pattern.compile("Return").matcher(methodName).find()
//				&& Pattern.compile("reviewer1|reviewer2|approver$").matcher(methodName).find()
		) {
			actionData = CommonStrings.RETURN_ACTION_LBL.getValue();
			click4(rdoReturn, "", "", "Return Radio button");
			confirmationMessage_Ac = "<div><b>*</b> Document Preparation Registration Returned for Re-Initiation"
					+ "Unique Code:{Unique Code} should be displayed as confirmation message";
			confirmationMessage_Ar = "<div><b>*</b> Document Preparation Registration Returned for Re-Initiation"
					+ "Unique Code:{Unique Code} is displayed as confirmation message";
		} else if (Pattern.compile("Approve").matcher(methodName).find()
//				&& Pattern.compile("reviewer1|reviewer2|").matcher(methodName).find()
		) {
			actionData = CommonStrings.approvedSugg.getValue();
			click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
			confirmationMessage_Ac = "<div><b>*</b> Document Preparation Registration Approved "
					+ "Unique Code:{Unique Code} should be displayed as confirmation message";
			confirmationMessage_Ar = "<div><b>*</b> Document Preparation Registration Approved "
					+ "Unique Code:{Unique Code} is displayed as confirmation message";
		}
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		TimeUtil.mediumWait();
		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.", actionData,

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.", actionData,

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}

		click4(selectingTheFirstRadioButton, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", actionData + " Radio button");
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
		scrollToViewElement(submitbutton);
		click2(submitbutton, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		// Extract role from methodName
		Matcher roleMatcher = Pattern.compile("reviewer1$|reviewer2$|approver$").matcher(methodName);
		String role = "";
		if (roleMatcher.find()) {
			role = roleMatcher.group();
		}

		// Determine the password and confirmation message based on the role
		String password = "";

		switch (role) {
		case "reviewer1":
			password = ConfigsReader.getPropValue("Reviewer1PWD");

			break;
		case "reviewer2":
			password = ConfigsReader.getPropValue("Reviewer2PWD");
			break;
		case "approver":
			password = ConfigsReader.getPropValue("ApproverPWD");
			break;
		default:
			// Handle the case where no role is matched, if necessary
			break;
		}
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		E_sign.e_Sign(password, confirmationMessage_Ac, confirmationMessage_Ar);
		TimeUtil.mediumWait();
		saveUniqueCode(driver, Confirmationtext);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",

				"Done button");

	}

	public void worrkAllocation_CFTTask(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.",

				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>" + "<div><b>*</b> Transactions"
						+ "</br>" + "menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document" + "</br>" + "Manager Menu");
		click2(transMenu, "Click On Transactions Menu.",

				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu should be displayed.</div>" + "</br>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");

		click2(btnSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = "";
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</div><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Unique Code.</div>", "Search this page textbox");

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		click2(ddSearchBy, "Click on Search" + "</br>" + "By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between, options are displayed.</div>",
				"Search By Dropdown");

		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked and textbox should be displayed.</div>",
				"Doc. Unique Code option and textbox is displayed.", "Doc.Unique Code option");

//			String uniquecode = DocumentPreparationrequest_ApprovalAuditTrails_Newflow.mainDocUniqueCode;
		// ------------------------------------------------------------------

		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocTitle, "Click on Doc. Title option.",
				"<div><b>*</b> Doc. Title option should be clicked and Like textbox should be displayed.</div>",
				"Doc. Title option and Like textbox is displayed.", "Doc. Title option");
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into the textbox.", testData.get("docTitle"),
				"Entered Document" + "</br>" + "Title should be displayed in the textbox.", "Document Title",
				"Document Title");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"Doc. Unique Code option should be clicked and textbox should be displayed.",
				"Doc. Unique Code option and textbox is displayed.", "Doc.Unique Code option");

		sendKeys(txtBoxuniqCode, "Enter valid Document Unique Code in to textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>" + CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(selectingDoc, "Click on Document Unique Code.",

				"<div><b>*</b> Document Unique Code should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Approval screen should be displayed.</div>",

				"Document Unique Code."
						+ "<div><b>*</b> Document Preparation Request Registration Approval screen is displayed.</div>",
				"Document Unique Code");

		click4(hyperlink_WorkAllocation, "<div><b>*</b> Work Item Registration window should be displayed.",
				"<div><b>*</b> Work Item Registration window is displayed.", "Work Allocation Hyperlink");
		click4(workTypeDropdown, "<div><b>*</b> The options under the dropdown should be displayed.",
				"<div><b>*</b> The options under the dropdown is displayed.", "Work Type Dropdown");
		sendKeys(workType_SrchTxtBx, "Enter valid data into the Work Type search textbox.", testData.get("workType"),
				"<div><b>*</b> Entered data should be displayed in the Work Type search textbox.</div>", "Work Type",
				"Work Type");
		click4(workType_Option, "<div><b>*</b> The selected option should be displayed against the Work Type dropdown.",
				"<div><b>*</b> The selected option is displayed against the Work Type dropdown.",
				"Option based on the search criteria");
		click4(addItem_ActivityDetailsFrom, "<div><b>*</b> Activity Details Form List window should be displayed.",
				"<div><b>*</b> Activity Details Form List window is displayed.",
				"Add Item button of Activity Details Form");
		if (txtSearchBox.isDisplayed()) {
			sendKeys(srchThisPgTxtBx_ActivityDetailsFrom,
					"Enter valid data into the ‘Search This Page’ search textbox.", testData.get("activtyDetailsFrom"),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click2(srchThisPg_ActivityDetailsFrom, "Click on Search This Page icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search This Page icon");
			sendKeys(srchThisPgTxtBx_ActivityDetailsFrom,
					"Enter valid data into the ‘Search This Page’ search textbox.",
					testData.get("reviewOrApprovalWrkFlw"),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}
		click4(advncdSrch_ActivityDetailsFrom, "<div><b>*</b> All the appeared search filters should be disappeared.",
				"<div><b>*</b> All the appeared search filters are disappeared.", "Advanced search filter");
		click2(advncdSrch_ActivityDetailsFrom, "Again click on Advanced search button.",
				"<div><b>*</b> Adavanced search button should be clicked."
						+ "<div><b>*</b> All the appeared search filters should be disappeared.",
				"Advanced search button." + "<div><b>*</b> All the appeared search filters are disappeared.",
				"Advanced search filter");
		click4(searchByDropDown_ActivityDetailsFrom,
				"<div><b>*</b> The options to search with Activity Details Form and"
						+ " Review/Approval Workflow should be displayed.",
				"<div><b>*</b> The options to search with Activity Details Form and"
						+ " Review/Approval Workflow are displayed.",
				"Search by dropdown");
		click4(option_ActivityDetailsFrom, "", "", "Activity Details Form option");
		sendKeys(findTextBox_ActivityDetailsFrom, "Enter valid data into the Find textbox.",
				testData.get("activtyDetailsFrom"),
				"<div><b>*</b> Entered data should be displayed in the Find textbox.</div>", "Activity Details Form",
				"Activity Details Form");
		click4(applyBtn_ActivityDetailsFrom, "<div><b>*</b> The records based on search criteria should be dislayed.",
				"<div><b>*</b> The records based on search criteria are dislayed.", "Apply button");
		click4(searchByDropDown_ActivityDetailsFrom,
				"<div><b>*</b> The options to search with Activity Details Form and"
						+ " Review/Approval Workflow should be displayed.",
				"<div><b>*</b> The options to search with Activity Details Form and"
						+ " Review/Approval Workflow are displayed.",
				"Search by dropdown");
		click4(option_Review_Approval_Workflow, "", "", "Review/Approval Workflow option");
		sendKeys(findTextBox_ActivityDetailsFrom, "Enter valid data into the Find textbox.",
				testData.get("reviewOrApprovalWrkFlw"),
				"<div><b>*</b> Entered data should be displayed in the Find textbox.</div>", "Review/Approval Workflow",
				"Review/Approval Workflow");
		click4(applyBtn_ActivityDetailsFrom, "<div><b>*</b> The records based on search criteria should be dislayed.",
				"<div><b>*</b> The records based on search criteria are dislayed.", "Apply button");
		click4(hyperlink_Review_Approval_Workflow, "<div><b>*</b> Workflow Details window should be displayed.",
				"<div><b>*</b> Workflow Details window is displayed.", "Review/Approval Workflow hyperlink");
		click4(closeIcon_workFlowDetails,
				"<div><b>*</b> Workflow Details window should be closed."
						+ "<div><b>*</b> Activity Details Form List window should be displayed.",
				"<div><b>*</b> Workflow Details window is closed."
						+ "<div><b>*</b> Activity Details Form List window is displayed.",
				"Workflow Details window close icon");
		click4(radioBtn_ActivityDetailsFrom,
				"<div><b>*</b> The radio button of appeared record should be clicked."
						+ "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> The radio button of appeared record is clicked."
						+ "<div><b>*</b> Add button is enabled.",
				"Radio button of record appeared");
		click4(addBtn_ActivityDetailsFrom,
				"<div><b>*</b> Activity Details Form List window should be closed."
						+ "<div><b>*</b> Work Item Registration screen should be displayed.",
				"<div><b>*</b> Activity Details Form List window is closed."
						+ "<div><b>*</b> Work Item Registration screen is displayed.",
				"Add button");
		click4(radioBtn_AssignToGroup,
				"<div><b>*</b> Incharge Group label along with Add item field should be displayed.",
				"<div><b>*</b> Incharge Group label along with Add item field is displayed.",
				"Assign To Group radio button");
		click4(inchargeGroup_AddItemButton, "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User Group List window is displayed.", "Add item button of Inchare group");
		if (srchThisPageTxtBx_inchargeGroup.isDisplayed()) {
			sendKeys(srchThisPageTxtBx_inchargeGroup, "Enter valid data into the ‘Search This Page’ search textbox.",
					testData.get("inchargGroupUniquCode"),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click2(srchThisPageIcon_inchargeGroup, "Click on Search This Page icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search This Page icon");
			sendKeys(srchThisPageTxtBx_inchargeGroup, "Enter valid data into the ‘Search This Page’ search textbox.",
					testData.get("inchargGroupUniquCode"),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}
		click4(advancedSrchIcon_inchargeGroup, "<div><b>*</b> All the appeared search filters should be disappeared.",
				"<div><b>*</b> All the appeared search filters are disappeared.", "Advanced search filter");
		click2(advancedSrchIcon_inchargeGroup, "Again click on Advanced search button.",
				"<div><b>*</b> Adavanced search button should be clicked."
						+ "<div><b>*</b> All the appeared search filters should be disappeared.",
				"Advanced search button." + "<div><b>*</b> All the appeared search filters are disappeared.",
				"Advanced search filter");
		click4(searchByDropdown_inchargeGroup,
				"<div><b>*</b> The options to search with Unique Code and" + " Name should be displayed.",
				"<div><b>*</b> The options to search with Unique Code and" + " Name are displayed.",
				"Search by dropdown");
		click4(optionUniqCode_inchargeGroup, "", "", "Unique Code option");
		sendKeys(findTxtBx_inchargeGroup, "Enter valid data into the Find textbox.",
				testData.get("inchargGroupUniquCode"),
				"<div><b>*</b> Entered data should be displayed in the Find textbox.</div>", "Unique Code",
				"Unique Code");
		click4(applyBtn_inchargeGroup, "<div><b>*</b> The records based on search criteria should be dislayed.",
				"<div><b>*</b> The records based on search criteria are dislayed.", "Apply button");
		click4(searchByDropdown_inchargeGroup,
				"<div><b>*</b> The options to search with Unique Code and" + " Name should be displayed.",
				"<div><b>*</b> The options to search with Unique Code and" + " Name are displayed.",
				"Search by dropdown");
		click4(optionName_inchargeGroup, "", "", "Name option");
		sendKeys(findTxtBx_inchargeGroup, "Enter valid data into the Find textbox.", testData.get("inchargGroupName"),
				"<div><b>*</b> Entered data should be displayed in the Find textbox.</div>", "Name", "Name");
		click4(applyBtn_inchargeGroup, "<div><b>*</b> The records based on search criteria should be dislayed.",
				"<div><b>*</b> The records based on search criteria are dislayed.", "Apply button");
		click4(hyperlinkUserGrp_inchargeGroup, "<div><b>*</b> User List window should be displayed.",
				"<div><b>*</b> User List window is displayed.", "Incharge Group hyperlink");
		click4(closeIcon_workFlowDetails,
				"<div><b>*</b> User List window should be closed."
						+ "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User List window is closed." + "<div><b>*</b> User Group List window is displayed.",
				"User List window close icon");
		click4(radioBtn_inchargeGroup,
				"<div><b>*</b> The radio button of appeared record should be clicked."
						+ "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> The radio button of appeared record is clicked."
						+ "<div><b>*</b> Add button is enabled.",
				"Radio button of record appeared");
		click4(addButton_inchargeGroup,
				"<div><b>*</b> User Group List window should be closed."
						+ "<div><b>*</b> Work Item Registration screen should be displayed.",
				"<div><b>*</b> User Group List window is closed."
						+ "<div><b>*</b> Work Item Registration screen is displayed.",
				"Add button");
		click4(calenderIcon_StartDate, "<div><b>*</b> Start Date calender should be displayed.",
				"<div><b>*</b> Start Date calender is displayed.", "Start Date Calender Icon");
		click4(btnYesterday_StartDateCalender,
				"</div><div><b>*</b> Date should be selected." + "</div><div><b>*</b> Calender should be closed.",
				"</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.", "Yesterday button");
		click4(calenderIcon_StartDate, "<div><b>*</b> Start Date calender should be displayed.",
				"<div><b>*</b> Start Date calender is displayed.", "Start Date Calender Icon");
		click4(btnToday_StartDateCalender,
				"</div><div><b>*</b> Date should be selected." + "<div><div><b>*</b> Calender should be closed.",
				"</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.", "Today button");
		scrollToViewElement(calenderIcon_TargetDate);
		click4(calenderIcon_TargetDate,
				"<div><b>*</b> Target Date calender icon should be clicked."
						+ "</div><div><b>*</b> Target Date calender should be displayed.</div>",
				"</div><div><b>*</b> Target Date calender is displayed.</div>", "Target Date calender Icon");
		click4(nextmoth_TargetDate, "</div><div>* NextMonth date should be selected.",
				"</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click4(nextDate_TargetDate,
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"<div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.", "Target Date.");
		sendKeys(workDescription_TextBx, "Enter valid data into the Work Description textbox.",
				testData.get("workDescription"),
				"<div><b>*</b> Entered data should be displayed in the Work Description textbox.</div>",
				"Work Description", "Work Description");
		click4(submitButton_WorkAllocation, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd_YD"),
				"<div><b>*</b> Work Item Generated Successfully alert should be displayed.",
				"<div><b>*</b> Work Item Generated Successfully alert is displayed.");

	}

}
