package com.Automation.Pages.Upload_100MB_document_at_correction_flow_320V;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.PreparationRequest_Flows.DocumentPreparationrequest_ApprovalAuditTrails_Newflow;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class DocumentPreparationRequest_Approval extends ActionEngine {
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
	@FindBy(xpath = "//div[@id='Remarksquick-search-div']/descendant::label/child::input")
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

	@FindBy(id = "RemarksbtnClientSearch")
	WebElement buttonSearchIcon;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement textSearchBox;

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

	public void documentPreparationRequestApproval(HashMap<String, String> testData) {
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
		highLightEle(driver, txtBxSearchThisPage, "TextBox SearchThisPage.", test);
		highLightEle(driver, btnSearch, "button Search.", test);
		highLightEle(driver, btnAdvancedSearch, "button AdvancedSearch.", test);
		highLightEle(driver, btnTotalRecord, "button TotalRecord.", test);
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

		String uniquecode = DocumentPreparationrequest_ApprovalAuditTrails_Newflow.initMainDocUniqueCode;
//		String uniquecode="Prov-022024510-00";
		// ------------------------------------------------------------------

		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into textbox.", uniquecode,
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

		sendKeys(txtBoxuniqCode, "Enter valid Document Unique Code in to textbox.", uniquecode,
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
		highLightEle(driver, lblInitialDocTitle, "Initial Document Title Label.", test);
		highLightEle(driver, valInitialDocTitle, valInitialDocTitle.getText(), test);
		highLightEle(driver, lblFinalDocTitle, "Final Document Title Label.", test);
		highLightEle(driver, valFinalDocTitle, valFinalDocTitle.getText(), test);
		highLightEle(driver, lblUniqCodeDefinition, "Unique Code Definition Label.", test);
		highLightEle(driver, valUniqCodeDefinition, valUniqCodeDefinition.getText(), test);
		highLightEle(driver, lblDocBaseCode, "Document Base Code Label.", test);
		highLightEle(driver, valDocBaseCode, valDocBaseCode.getText(), test);
		highLightEle(driver, lblDocUniqCode, "Document Unique Code Label.", test);
		highLightEle(driver, valDocUniqCode, valDocUniqCode.getText(), test);
		highLightEle(driver, lblDocVersionNum, "Document Version Number Label.", test);
		highLightEle(driver, valDocVersionNum, valDocVersionNum.getText(), test);
		scrollToViewElement(lblChngCntrlNUmAT);
		highLightEle(driver, lblChngCntrlNUmAT, "Change Control Number Label.", test);
		highLightEle(driver, valChngCntrlNUmAT, valChngCntrlNUmAT.getText(), test);
		highLightEle(driver, lblApprovalAssigned, "Approver-1 Assigned To Label.", test);
		highLightEle(driver, valApprovalAssigned, valApprovalAssigned.getText(), test);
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
		click2(rdoApprove, "Click on Approve Radio button.",

				CommonStrings.ApproveRadiobutton_AC.getValue(), CommonStrings.ApproveRadiobutton_AR.getValue(),
				"Approve Radio button");

		highLightEle(driver, lblReasonsOrRemarks, "Remark / Reason Label.", test);
		highLightEle(driver, txtResonsOrRemarks, "Remark / Reason Description Textbox.", test);
		js.executeScript("arguments[0].scrollIntoView();", linkAdd);
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		highLightEle(driver, lblStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label.", test);
		highLightEle(driver, btnSearchIcon, "Serach Icon button.", test);
		highLightEle(driver, btnClose, "Close button.", test);
		highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "Remark / Reason Label.", test);
		highLightEle(driver, rdoApproved, "Approved Radio button.", test);
		highLightEle(driver, lblapproved, "Approved Label.", test);
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into 'Search This Page' textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		click2(rdoApproved, "Click on Approve" + "</br>" + "radio button.",

				CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
				"Approve Radio button");
		highLightEle(driver, btnRemarksCancel, "Cancel button.", test);
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
		js.executeScript("arguments[0].scrollIntoView();", lblDocPrep);
		js.executeScript("arguments[0].scrollIntoView();", finalSubmit);

		click2(finalSubmit, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		ESign esign = PageFactory.initElements(driver, ESign.class);
		TimeUtil.mediumWait();

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("applicationUrl"))) {
			esign.e_Sign(ConfigsReader.getPropValue("Approverpwd_YD"),
					CommonStrings.confimation_Msg_DocPrepReqApp_Ac.getValue(),
					CommonStrings.confimation_Msg_DocPrepReqApp_AR.getValue());
		} else {
			esign.e_Sign(ConfigsReader.getPropValue("Approverpwd_320_YD"),
					CommonStrings.confimation_Msg_DocPrepReqApp_Ac.getValue(),
					CommonStrings.confimation_Msg_DocPrepReqApp_AR.getValue());
		}
		// save unique code of confirmation text
		saveUniqueCode(driver, confirmationTextApproval);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
//			verifyeSignUniqueCode(confirmationHeadingApproval, confirmationTextApproval, btnDonePopUpApproval);
		highLightEle(driver, confirmationHeadingApproval, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextApproval, "Confirmation Text Approval.", test);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> <div><b>*</b> Screen should redirect to Document Tasks Document List screen.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to Document Task Document List screen.</div>",

				"Done button");
//		Docsloginpage.docsiqlogout();

	}

}
