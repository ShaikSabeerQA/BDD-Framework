package com.Automation.Pages.Revision_Flow;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.Document_Preparation_Request_Approval_AuditTrails_320.PR_Request_100MB_Uploaddocument_320;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class DocumentCorrection_DocPreparationRequestReg_Approval extends ActionEngine {
	JavascriptExecutor js = (JavascriptExecutor) driver;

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

	@FindBy(xpath = "//span[text()='Document Tasks']/parent::span")
	WebElement documentTasksDocumentListlabel;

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

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valueDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Doc. Title']")
	WebElement labelDocumentTitle;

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
	@FindBy(xpath = "//span[text()=' Document Preparation Request ']/../..")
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

	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement fileattachmentlable;

	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement fileattachmentvalue;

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

	// label modify
	@FindBy(xpath = "//input[@data-ucode='modify']/.")
	WebElement lblmodify;

	// modify radio button
	@FindBy(xpath = "//input[@data-ucode='modify']")
	WebElement rdoModify;

	// initiated label
	@FindBy(xpath = "//input[@data-ucode='Initiated']/.")
	WebElement lblInitiatedAdd;

	// initiated radiobutton
	@FindBy(xpath = "//input[@data-ucode='Initiated']")
	WebElement rdoInitiated;

	// Returned label
	@FindBy(xpath = "//input[@data-ucode='Returned']/.")
	WebElement lblReturned;

	// Returned radiobutton
	@FindBy(xpath = "//input[@data-ucode='Returned']")
	WebElement rdoReturned;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement lblReIntiated;

	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']/.")
	WebElement rdoReIntiated;

	// Approved label
	@FindBy(xpath = "//input[@data-ucode='Approved']/.")
	WebElement lblapproved;

	// Approved radio button
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement rdoApproved;

	// Dropped label
	@FindBy(xpath = "//input[@data-ucode='Dropped']/.")
	WebElement lblDropped;

	// Dropped radio button
	@FindBy(xpath = "//input[@data-ucode='Dropped']")
	WebElement rdoDropped;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']/.")
	WebElement lblModified;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']")
	WebElement rdoModified;

	// Transferred label
	@FindBy(xpath = "//input[@data-ucode='Transferred']/.")
	WebElement lblTransferred;

	// Transferred radio button
	@FindBy(xpath = "//input[@data-ucode='Transferred']")
	WebElement rdoTransferred;

	// (As per client requirement & should be approved) label
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']/.")
	WebElement lblClientReqiAndApprove;

	// (As per client requirement & should be approved) radio button
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']")
	WebElement rdoClientReqiAndApprove;

	// (Some changes are required & should be returned) label
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']/.")
	WebElement lblChangesAndReturn;

	// (Some changes are required & should be returned) radio button
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']")
	WebElement rdoChangesAndReturn;

	// Init label
	@FindBy(xpath = "//input[@data-ucode='Init']/.")
	WebElement lblInit;

	// Init label radio button
	@FindBy(xpath = "//input[@data-ucode='Init']")
	WebElement rdoInit;

	// Done label
	@FindBy(xpath = "//input[@data-ucode='Done ']/.")
	WebElement lblDone;

	// Done label radio button
	@FindBy(xpath = "//input[@data-ucode='Done ']")
	WebElement rdoDone;

	// Initiate label
	@FindBy(xpath = "//input[@data-ucode='Initiate']/.")
	WebElement lblInitiate;

	// Initiate label radio button
	@FindBy(xpath = "//input[@data-ucode='Initiate']")
	WebElement rdoInitiate;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']/.")
	WebElement lblinactvated;

	// radio inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']")
	WebElement rdoinactvated;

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

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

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

	public void docRevision_docPrepReqReviApproval(HashMap<String, String> testData) {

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

		highLightEle(driver, eleMyTask, "MyTask Label", test);
		click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, lblMyTask, "MyTask Label", test);
		highLightEle(driver, lblDocTasks, "Document Tasks Label", test);
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		highLightEle(driver, documentTasksDocumentListlabel, "Document Tasks Document List Label", test);
		highLightEle(driver, btnSearch, "Search this page icon", test);
		click2(btnSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		String uniquecode = PR_Request_100MB_Uploaddocument_320.mainDocUniqueCode;
		// ------------------------------------------------------------------
		sendKeys(txtBxSearchThisPage, "Enter valid Document Unique code into ‘Search this Page’ search textbox.",
				uniquecode, "<div><b>*</b> Document Unique Code should be entered and displayed into a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, lblRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, lblpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, lblSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		highLightEle(driver, ddAppDocTitle, "Doc. Title Dropdown", test);
		highLightEle(driver, ddAppInitiatedBetween, "Initiated Between Dropdown", test);
		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked and textbox should be displayed.</div>",
				"Doc. Unique Code option and textbox is displayed.", "Doc.Unique Code option");

//		String uniquecode = DocummentRevision_PreparationRequestRegistration.mainDocUniqueCode;
//		String uniquecode="092024116-01-RR1";
		// ------------------------------------------------------------------

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniquecode + "%",
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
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

		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppDocTitle, "Document Title", test);
		click2(ddAppDocTitle, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title textbox should be displayed.",
				"Document Title option.</div><div><b>*</b> Document Title textbox is displayed.</div>",
				"Document Title option");
		highLightEle(driver, txtLikeDocTitle, "Document title Textbox", test);
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("docTitle") + "%",
				"Document Title should be entered into'Document title' textbox and it should be displayed in a textbox.</div>",
				"Document Title", "Document Title Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniquecode + "%",
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblDocumentUniqCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
		highLightEle(driver, labelDocumentType, "Document Type Label", test);
		highLightEle(driver, valueDocumentType, valueDocumentType.getText(), test);
		highLightEle(driver, labelStage, "Stage Label", test);
		highLightEle(driver, valueStage, valueStage.getText(), test);
		highLightEle(driver, labelInchargeGroupUser, "Incharge Group-Users Label", test);
		highLightEle(driver, valueInchargeGroupUser, valueInchargeGroupUser.getText(), test);
		highLightEle(driver, labelStatus, "Status Label", test);
		highLightEle(driver, valueStatus, valueStatus.getText(), test);
		highLightEle(driver, lblDocumentUniqCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		click2(valueDocumentUniqueCode, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		highLightEle(driver, lblDocPrep, "Document Preparation Request Label.", test);
		highLightEle(driver, lblRegApp, "Registration Approval Label.", test);
		highLightEle(driver, lblRevisionTitle, "Revision NO. Label.", test);
		highLightEle(driver, lblRevisionValue, "Revision Value Label.", test);
		highLightEle(driver, lblDocumentType, "Document Type Label.", test);
		highLightEle(driver, valDocumentValue, valDocumentValue.getText(), test);
		highLightEle(driver, lblDeptType, "Department Type Label.", test);
		highLightEle(driver, valDeptType, valDeptType.getText(), test);
		highLightEle(driver, lblDocumentRepoORSec, "Document Repository/Section Label.", test);
		highLightEle(driver, valDocRepoOrSec, valDocRepoOrSec.getText(), test);
		highLightEle(driver, lblDeptName, "Department Name Label.", test);
		highLightEle(driver, valDeptName, valDeptName.getText(), test);
		highLightEle(driver, lblDocVersionType, "Document Version Type Label.", test);
		highLightEle(driver, valDocVersionType, valDocVersionType.getText(), test);
		highLightEle(driver, lblExistingVersionDoc, "Label existing version document", test);
		highLightEle(driver, valExistingVersionDoc, valExistingVersionDoc.getText(), test);
		highLightEle(driver, lblInitialDocTitle, "Initial Document Title Label", test);
		highLightEle(driver, valInitialDocTitle, valInitialDocTitle.getText(), test);
		highLightEle(driver, lblFinalDocTitle, "Final Document Title Label", test);
		highLightEle(driver, valFinalDocTitle, valFinalDocTitle.getText(), test);
		highLightEle(driver, lblUniqCodeDefinition, "Unique Code Definition Label", test);
		highLightEle(driver, valUniqCodeDefinition, valUniqCodeDefinition.getText(), test);
		highLightEle(driver, lblDocBaseCode, "Document Base Code Label", test);
		highLightEle(driver, valDocBaseCode, valDocBaseCode.getText(), test);
		highLightEle(driver, lblDocUniqCode, "Document Unique Code Label", test);
		highLightEle(driver, valDocUniqCode, "valDocUniqCode", test);
		highLightEle(driver, lblDocVersionNum, "Document Version Number Label", test);
		highLightEle(driver, lblInitialDocTitle, "Initial Document Title Label.", test);
		highLightEle(driver, valInitialDocTitle, "docTitle", test);
		highLightEle(driver, lblFinalDocTitle, "Final Document Title Label.", test);
		highLightEle(driver, valFinalDocTitle, "docTitle", test);
		highLightEle(driver, lblUniqCodeDefinition, "Unique Code Definition Label.", test);
		highLightEle(driver, valUniqCodeDefinition, valUniqCodeDefinition.getText(), test);
		highLightEle(driver, lblDocBaseCode, "Document Base Code Label.", test);
		highLightEle(driver, valDocBaseCode, "docTitle", test);
		highLightEle(driver, lblDocUniqCode, "Document Unique Code Label.", test);
		highLightEle(driver, valDocUniqCode, "docTitle", test);
		highLightEle(driver, lblDocVersionNum, "Document Version Number Label.", test);
		highLightEle(driver, valDocVersionNum, valDocVersionNum.getText(), test);
		scrollToViewElement(lblChngCntrlNUmAT);
		highLightEle(driver, lblChngCntrlNUmAT, "Change Control Number Label.", test);
		highLightEle(driver, valChngCntrlNUmAT, valChngCntrlNUmAT.getText(), test);
		scrollToViewElement(valApprovalAssigned);
		highLightEle(driver, lblApprovalAssigned, "Approver-1 Assigned To Label.", test);
		highLightEle(driver, valApprovalAssigned, valApprovalAssigned.getText(), test);
		highLightEle(driver, fileattachmentlable, fileattachmentlable.getText(), test);
		highLightEle(driver, fileattachmentvalue, fileattachmentvalue.getText(), test);
//		click4(fileattachmentvalue,"File Attachement preview should be opend.","File Attachment preview is opened.","File Attachement hyperlink");
//		TimeUtil.longwait();
//		TimeUtil.longwait();
//		TimeUtil.mediumWait();
//		Robot rbt = new Robot();
//        rbt.keyPress(KeyEvent.VK_ALT);
//        rbt.keyPress(KeyEvent.VK_ESCAPE);
//        rbt.keyRelease(KeyEvent.VK_ESCAPE);
//        rbt.keyRelease(KeyEvent.VK_ALT);

		highLightEle(driver, finalstatus, "Final Status : Initiated Label.", test);
		highLightEle(driver, events, "Events.", test);
		highLightEle(driver, lblInitiated, "Initiated.", test);
		highLightEle(driver, lblInitiatedBy, lblInitiatedBy.getText(), test);
		highLightEle(driver, lblInitiatedOn, lblInitiatedOn.getText(), test);
		highLightEle(driver, remarksreasons, "Remarks/Reasons Label.", test);
		highLightEle(driver, remarksreasonstext, remarksreasonstext.getText(), test);
		highLightEle(driver, approverStatus1, approverStatus1.getText(), test);
		highLightEle(driver, approverStatus2, approverStatus2.getText(), test);
		highLightEle(driver, lblDecision, "Decision.", test);
		highLightEle(driver, rdoApprove, "Approve Radio Button.", test);
		highLightEle(driver, rdoReturn, "Return Radio Button.", test);
		highLightEle(driver, rdoDrop, "Drop Radio Button.", test);
		click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, lblReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, txtResonsOrRemarks, "Remark / Reason Textbox", test);
		scrollToViewElement(linkAdd);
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
		js.executeScript("arguments[0].scrollIntoView();", finalSubmit);
		click2(finalSubmit, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		ESign esign = PageFactory.initElements(driver, ESign.class);
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("Approverpwd_320_YD"),
				CommonStrings.confimation_Msg_DocPrepReqApp_Ac.getValue(),
				CommonStrings.confimation_Msg_DocPrepReqApp_AR.getValue());
		// save unique code of confirmation text

		highLightEle(driver, confirmationHeadingApproval, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextApproval, "Confirmation Text Approval.", test);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> <div><b>*</b> Screen should redirect to Document Tasks Document List screen.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to Document Task Document List screen.</div>",
				"Done Button");

		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Preparation Request Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Preparation Request Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");

	}

}