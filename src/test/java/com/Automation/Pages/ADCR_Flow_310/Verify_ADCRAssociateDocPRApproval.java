package com.Automation.Pages.ADCR_Flow_310;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ImportRegistration_Approvaland_AuditTrails_Testcase_310.Import_Registration_Approval_Audit_Trails_310V;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Verify_ADCRAssociateDocPRApproval extends ActionEngine {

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
	WebElement rdoApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_2']/.")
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

	/*
	 * This Method is for Document Preparation request (Document Correction)
	 * Approval transaction
	 */

	public void aDCRpreparationApproval(HashMap<String, String> testData) {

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
		highLightEle(driver, btnSearch, "Client Search button", test);
		click2(btnSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode;
		
//			sendText(textboxSearchThisPage, "importannexure561-000", "uniquecode");
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</div><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "button AdvancedSearch", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, btnTotalRecord, "button TotalRecord", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Rcords CountMessage", test);
		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, lblpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, lblSearchBy, "SearchBy Label.", test);
		click2(ddSearchBy, "Click on Search" + "</br>" + "By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between, options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown.", test);
		highLightEle(driver, ddAppDocUniqCode, "Document UniqCode Dropdown.", test);
		highLightEle(driver, ddAppDocTitle, "Document Title Dropdown.", test);
		highLightEle(driver, ddAppInitiatedBetween, "InitiatedBetween Dropdown.", test);
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Label SearchBy.", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked and textbox should be displayed.</div>",
				"Doc. Unique Code option and textbox is displayed.", "Doc.Unique Code option");

//		String uniquecode = DocumentPreparationrequest_ApprovalAuditTrails_Newflow.mainDocUniqueCode;
		// ------------------------------------------------------------------

		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into textbox.",uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label.", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddAppDocTitle, "Document Title Dropdown.", test);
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
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label.", test);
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
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Label SearchBy.", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"Doc. Unique Code option should be clicked and textbox should be displayed.",
				"Doc. Unique Code option and textbox is displayed.", "Doc.Unique Code option");
		
		sendKeys(txtBoxuniqCode, "Enter valid Document Unique Code in to textbox.",uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>" + CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblDocumentUniqCode, "DocumentUniqCode Label.", test);
		highLightEle(driver, lblDocTitle, "Document Title Lebal.", test);
		highLightEle(driver, lblDocType, "Document Type Label.", test);
		highLightEle(driver, lblStage, "Stage Label.", test);
		highLightEle(driver, lblInchargeGrpOrPer, "Incharge Group/User.", test);
		highLightEle(driver, lblStatus, "Status Label.", test);
		click2(selectingDoc, "Click on Document Unique Code.",

				"<div><b>*</b> Document Unique Code should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Approval screen should be displayed.</div>",

				"Document Unique Code."
						+ "<div><b>*</b> Document Preparation Request Registration Approval screen is displayed.</div>",
				"Document Unique Code");
		highLightEle(driver, approvalMainHeading, "Document Preparation", test);
		highLightEle(driver, approvalSubHeading, "Under Approval Documents List", test);
		highLightEle(driver, documentuniquecodelabel, "Under Approval Documents List", test);
		highLightEle(driver, documentuniquecodevalue, "Under Approval Documents List", test);
		highLightEle(driver, documenttitlelabel, "Under Approval Documents List", test);
		highLightEle(driver, documenttitlevalue, "Under Approval Documents List", test);
		highLightEle(driver, versionnumberlabel, "Under Approval Documents List", test);
		highLightEle(driver, versionnumbervalue, "Under Approval Documents List", test);
		highLightEle(driver, versiontypelabel, "Under Approval Documents List", test);
		highLightEle(driver, versiontypevalue, "Under Approval Documents List", test);
		highLightEle(driver, completeaudittrailslabel, "Under Approval Documents List", test);
		highLightEle(driver, completeaudittrailsvalue, "Under Approval Documents List", test);
		highLightEle(driver, reviewcommentslabel, "Under Approval Documents List", test);
		highLightEle(driver, reviewcommentsvalue, "Under Approval Documents List", test);
		highLightEle(driver, workallocationlabel, "Under Approval Documents List", test);
		highLightEle(driver, workallocationvalue, "Under Approval Documents List", test);
		highLightEle(driver, selectalllabel, "Under Approval Documents List", test);
		highLightEle(driver, selectallvalue, "Under Approval Documents List", test);

		// separate highlight for adcr caption heading.

////		for (int i = 1; i <= 3; i++) {
//			List<WebElement> adcrCaptionNames = driver
//					.findElements(By.xpath("//div[@id='ListTab_wrapper']/descendant::thead/tr"));
//
//			if (!adcrCaptionNames.isEmpty()) {
//
//				int j;
//
//				for (j = 1; j <= adcrCaptionNames.size(); j++) {
//					System.out.println(adcrCaptionNames.size());
//
//					WebElement adcrCaptionNamesSingle = driver
//							.findElement(By.xpath("//div[@id='ListTab_wrapper']/descendant::thead/tr/th[" + j + "]"));
//
//					highLightElement(driver, adcrCaptionNamesSingle, "adcr Caption names Single", test);
//				}
//
//			}
////		}
//
//		// separate highlight for ADCR values.
//
//		// table[@id='ListTab']/descendant::tbody/child::tr
//		TimeUtil.shortertWait();
//		for (int p = 1; p <= 3; p++) {
//			List<WebElement> adcrValuesNames = driver
//					.findElements(By.xpath("//table[@id='ListTab']/descendant::tbody/child::tr"));
//
//			if (!adcrValuesNames.isEmpty()) {
//
//				int q;
//
//				for (q = 1; q <= adcrValuesNames.size(); q++) {
//					System.out.println(adcrValuesNames.size());
//
//					WebElement adcrValuesNamesSingle = driver
//							.findElement(By.xpath("//table[@id='ListTab']/descendant::tbody/child::tr/td[" + q + "]"));
//
//					highLightElement(driver, adcrValuesNamesSingle, "adcr values names Single", test);
//				}
//
//			}
//		}

		highLightEle(driver, viewOrCommentHyperLink2, "View Review Comment(s) hyperlink", test);
		click4(viewOrCommentHyperLink2, "<div><b>*</b> Review Comments TrackSheet screen should be displayed.</div>",
				"<div><b>*</b> Review Comments TrackSheet screen is displayed.</div>",
				"View Review Comment(s) hyperlink");
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, lblreviewcommentsTrackSheet, "Review Comments TrackSheet Label", test);
		highLightEle(driver, lblCycleNo, "Cycle No Label", test);
		highLightEle(driver, ddCycleNumber, "Cycle No Dropdown", test);
		click4(ddCycleNumber, "<div><b>*</b> Option to select 'All Cycles' and 'Cycle0' should be availabel.</div>",
				"<div><b>*</b> Option to select 'All Cycles' and 'Cycle0' is availabel.</div>", "Cycle No dropdown");
		highLightEle(driver, ddAllCycles, "All Cycles Dropdown", test);
		click4(ddAllCycles, "<div><b>*</b> All Cycles data should be displayed.</div>",
				"<div><b>*</b> All Cycles data is displayed.</div>", "All Cycles option");
		highLightEle(driver, lblMainDocTitle, "Main Document Label", test);
		highLightEle(driver, lblDocument_UniqueCode, "Document Unique Code Label", test);
		highLightEle(driver, valDocument_UniqueCode, valDocument_UniqueCode.getText(), test);
		highLightEle(driver, lblDocument_Title, "Document Title Label", test);
		highLightEle(driver, valDocument_Title, valDocument_Title.getText(), test);
		highLightEle(driver, maindocComments, maindocComments.getText(), test);
		highLightEle(driver, lblassociateDocument, "Associated Documents Label", test);
		highLightEle(driver, lblDocument_UniqueCode_Associate, "Associate Document Unique Code Label", test);
		highLightEle(driver, valDocument_UniqueCode_Associate, valDocument_UniqueCode_Associate.getText(), test);
		highLightEle(driver, lblDocument_Title_Associate, "Associate Document Title Label", test);
		highLightEle(driver, valDocument_Title_Associate, valDocument_Title_Associate.getText(), test);
		highLightEle(driver, associateComments, associateComments.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(lblassociateDocument2);
		highLightEle(driver, lblassociateDocument2, "Associated Documents Label", test);
		highLightEle(driver, lblDocument_UniqueCode_Associate2, "Associate Document Unique Code Label", test);
		highLightEle(driver, valDocument_UniqueCode_Associate2, valDocument_UniqueCode_Associate.getText(), test);
		highLightEle(driver, lblDocument_Title_Associate2, "Associate Document Title Label", test);
		highLightEle(driver, valDocument_Title_Associate2, valDocument_Title_Associate.getText(), test);
		highLightEle(driver, associateComments2, associateComments.getText(), test);
		highLightEle(driver, btnExportToExcel, "Export To Excel button", test);
		highLightEle(driver, ddCycleNumber, "Cycle No Dropdown", test);
		
		click(ddCycleNumber, "Cycle No Dropdown");
		
	//	highLightEle(driver, ddCycle0, "Cycle0 Dropdown", test);
		TimeUtil.shortWait();
		
		click4(ddCycle0, "<div><b>*</b> Cycle0 data should be displayed.</div>",
				"<div><b>*</b> Cycle0 data is displayed.</div>", "Cycle0 option");
		
//		highLightEle(driver, lblMainDocTitle, "Main Document Label", test);
//		highLightEle(driver, lblDocument_UniqueCode, "Document Unique Code Label", test);
//		highLightEle(driver, valDocument_UniqueCode, valDocument_UniqueCode.getText(), test);
//		highLightEle(driver, lblDocument_Title, "Document Title Label", test);
//		highLightEle(driver, valDocument_Title, valDocument_Title.getText(), test);
//		highLightEle(driver, maindocComments, maindocComments.getText(), test);
//		highLightEle(driver, lblassociateDocument, "Associated Documents Label", test);
//		highLightEle(driver, lblDocument_UniqueCode_Associate, "Associate Document Unique Code Label", test);
//		highLightEle(driver, valDocument_UniqueCode_Associate, valDocument_UniqueCode_Associate.getText(), test);
//		highLightEle(driver, lblDocument_Title_Associate, "Associate Document Title Label", test);
//		highLightEle(driver, valDocument_Title_Associate, valDocument_Title_Associate.getText(), test);
//		highLightEle(driver, associateComments, associateComments.getText(), test);
     	TimeUtil.shortWait();
		scrollToViewElement(lblassociateDocument2);
		highLightEle(driver, lblassociateDocument2, "Associated Documents Label", test);
		highLightEle(driver, lblDocument_UniqueCode_Associate2, "Associate Document Unique Code Label", test);
		highLightEle(driver, valDocument_UniqueCode_Associate2, valDocument_UniqueCode_Associate.getText(), test);
		highLightEle(driver, lblDocument_Title_Associate2, "Associate Document Title Label", test);
		highLightEle(driver, valDocument_Title_Associate2, valDocument_Title_Associate.getText(), test);
		highLightEle(driver, associateComments2, associateComments.getText(), test);
		highLightEle(driver, btnExportToExcel, "Export To Excel button", test);
		driver.switchTo().parentFrame();
		click4(btnCloseReviewComment,
				"<div><b>*</b> Review Comments TrackSheet screen should be closed.</div><div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.<div>",
				"<div><b>*</b> Review Comments TrackSheet screen is closed.</div><div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.<div>",
				"Review Comments TrackSheet Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		highLightEle(driver, lblDecision, "Decision Label", test);
		highLightEle(driver, rdoApprove, "Approve Radio button", test);
		highLightEle(driver, rdoReturn, "Return Radio button", test);
//		highLightEle(driver, rdoDrop, "Drop Radio Button", test);
		click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, lblReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, txtResonsOrRemarks, "Remark / Reason Textbox", test);
		highLightEle(driver, linkAdd, "Add hyperlink", test);
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		highLightEle(driver, lblStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label", test);
		highLightEle(driver, lblStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label.", test);
		highLightEle(driver, btnSearchIcon, "Serach Icon button.", test);
		highLightEle(driver, btnClose, "Close button.", test);
		highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "Remark / Reason Label.", test);
		highLightEle(driver, rdoApproved, "Approved Radio button.", test);
		highLightEle(driver, lblapproved, "Approved Label.", test);
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");

		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					testData.get("approved"),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(btnSearchIcon, "Search button");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					testData.get("approved"),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}

		click2(rdoApproved, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, btnRemarksCancel, "Cancel button.", test);
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
//		js.executeScript("arguments[0].scrollIntoView();", lblDocPrep);
//		js.executeScript("arguments[0].scrollIntoView();",submitbutton );
		scrollToViewElement(submitbutton);
		click2(submitbutton, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		esign.e_Sign(ConfigsReader.getPropValue("320Approverpwd_SK"));
//		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

	}

}
