
package com.Automation.Pages.Document_Preparation_Request_Approval_AuditTrails_320;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.TimeUtil;

// verification of Document preparatio request(Revison AuditTrails With Approval) 
public class DocumentPreparationRequestAuditTrails extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	String currentDate = getCurrentDate("yyyy-MM-dd");

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	// Audit Trails Menu
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docPrepReviAuditTrails;

	// Document preparation request---->audit trails
	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0107")
	WebElement docPrepReqSubMenu;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	@FindBy(id = "btnClientSearch")
	WebElement btnSearch;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;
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

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement ddAppTopRec;

	@FindBy(xpath = "//button[text()='Apply']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement ddAppDocUniqCode;

	// drop down by Doc. Title
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement ddAppDocTitle;

	// drop down by Initiated Between
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;

	//
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Preparation']")
	WebElement docPrepSubMenu;

	// Document preparation request audit trails label
	@FindBy(xpath = "//span[text()='Document Preparation Request']/..")
	WebElement lbldocPrepReqAuditTrails;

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
	WebElement btnTotalRecord;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	// records per page label Audit trails
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblRecPerPageAT;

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
	@FindBy(xpath = "//li[text()='Document Unique Code']")
	WebElement ddDocUniqCodeAT;

	// Document Title drop down Audit trails
	@FindBy(xpath = "//li[text()='Document Title']")
	WebElement ddDocTitleAT;

	// Initiated between drop down Audit trails
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddInitiateBetweenAT;

	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	// cancel button in calender
	@FindBy(xpath = "//button[text()='Cancle']")
	WebElement btnCancelCal;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtLikeDocTitle;

	// Like text box Audit trails
	@FindBy(id = "SrhDescription")
	WebElement txtLikeAT;

	// apply button Audit trails
	@FindBy(id = "displayBtn")
	WebElement btnApplyAT;

	// Selecting Document Audit trails
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;

	// label Document Preparation Request Audit trails
	@FindBy(id = "MainTitle")
	WebElement lblDocprep;

	// label audit trails
	@FindBy(id = "SubTitle")
	WebElement lblAuditTrails;

	// popup button Audit trails
	@FindBy(className = "popup-close-button")
	WebElement btnPopupAT;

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

	// document repository/section label audit trail
	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]")
	WebElement lblDocRepoORSEcAT;

	// document repository/section value audit trail
	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]/following-sibling::span")
	WebElement valDocRepoORSEcAT;

	// document version type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lblDocVerTypeAT;

	// document version type value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement valDocVerTypeAT;

	// Initial Document Title label audit trail
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lblIniDocTitleAT;

	// Initial Document Title value audit trail
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement valIniDocTitleAT;

	// Unique Code Definition label audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lblUniqCodeDefAT;

	// Unique Code Definition value audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement valUniqCodeDefAT;

	// Document Unique Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lbldocUniqCodeAT;

	// Document Unique Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valdocUniqCodeAT;

	// Caption Value label audit trail
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]")
	WebElement lblCaptionvalue;

	// Caption Value audit trail
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]/following-sibling::span")
	WebElement valCaptionvalue;

	// file attachment if any label audit trail
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement lblFileAttachAT;

	// file attachment if any value audit trail
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement valFileAttachAT;

	// Department type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lblDeptTypeAT;

	// Department type value audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement valDeptTypeAT;

	// Department Name label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement lblDeptNameAT;

	// Department Name value audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement valDeptNameAT;

	// Existing Version Document label audit trail
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]")
	WebElement lblExiVerDocAT;

	// Existing Version Document value audit trail
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement valExiVerDocAT;

	// final document title label audit trail
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lblFinalDocTitleAT;

	// final document title value audit trail
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement valFinalDocTitleAT;

	// Document Base Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lblDocBaseCodeAT;

	// Document Base Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement valDocBaseCodeAT;

	// Document Version Number label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lblDocVerNumAT;

	// Document Version Number value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement valDocVerNumAT;

	// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChngCntrlNUmAT;

	// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChngCntrlNUmAT;

	// Approval label audit trail
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblApprovalAT;

	// Approval value audit trail
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valApprovalAT;

	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement fileattachmentlable;

	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement fileattachmentvalue;

	@FindBy(xpath = "//h6[contains(text(),'Final Status :')]")
	WebElement lblFinalStatus;

	@FindBy(xpath = "//span[contains(text(),'Events')]")
	WebElement lblEventsAuditTrails;

	// Approve Status label audit trail
	@FindBy(xpath = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:']")
	WebElement lblApproveStatusReviAt1;

	@FindBy(xpath = "//div[@class='approve-status']/span[1]/span[1]")
	WebElement valApproveStatusReviAt1;

	// Approve Status label audit trail
	@FindBy(xpath = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Completed:']")
	WebElement lblApproveStatusReviAt2;

	@FindBy(xpath = "//div[@class='approve-status']/span[2]/span[1]")
	WebElement valApproveStatusReviAt2;

	@FindBy(id = "status-message-1-0")
	WebElement lblInitiated; // Iniiation label

	@FindBy(id = "approve-name-1-0")
	WebElement initiated_By; // Initiator Skumar 5

	@FindBy(id = "approve-date-1-0")
	WebElement initiation_Date; // Initiation Time

	@FindBy(id = "event-text-1-0")
	WebElement lblinitiationRemarks;

	@FindBy(id = "progress-reports-1-0")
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

	@FindBy(id = "status-message-1-1")
	WebElement lblApproved;// Approved label

	@FindBy(id = "approve-name-1-1")
	WebElement approved_By;// Approved By Skumar 4

	@FindBy(id = "approve-date-1-1")
	WebElement approved_Date;//

	@FindBy(id = "event-text-1-1")
	WebElement lblApprovedRemarks;

	@FindBy(id = "progress-reports-1-1")
	WebElement approvedRemarks;//

	@FindBy(xpath = "//div[@id='approve-status']/span[1]")
	WebElement approveStatus1;

	@FindBy(xpath = "//div[@id='approve-status']/span[2]")
	WebElement approveStatus2;

	/*
	 * This Method is for Document Preparation request (REVISION)s with Approval*
	 * transaction*
	 */

	public void documentPreparationRequest_AuditTrails(HashMap<String, String> testData) {
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
//		highLightEle(driver, docsiQIcon, "docsiQIcon.", test);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");

//		highLightEle(driver, docManagerMenu, "Document Manager Menu.", test);

		click2(docManagerMenu, "Click on Document Manager Menu.",

				"<div><b>*</b> Document Manager  Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document Manager Menu");

		click2(docPrepReviAuditTrails, "Click on Audit Trails Menu.",
				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu should be displayed.",
				"Audit Trails Menu." + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu is displayed.",
				"Audit Trails Menu");
//		highLightEle(driver, docPrepReqSubMenu, "Document preparation request", test);
		click2(docPrepReqSubMenu, "Click on Document Preparation Request menu under Audit Trails menu.",
				"<div><b>*</b> Document preparation Request menu should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Request Audit Trails screen should be displayed.</div>",
				"Document Preparation Request menu."
						+ "<div><b>*</b> Document Preparation Request Audit Trails screen is displayed.</div>",
				"Document Preparation Request menu");
		switchToBodyFrame(driver);
		highLightEle(driver, lblSearchByAT, "search by", test);
//		highLightEle(driver, ddSearchByAT, "dropdown searchby", test);
		click2(ddSearchByAT, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 records,Document Unique Code, Document Title, Initiated Between options are displayed.",
				"Search By Dropdown");
		click2(ddTopRecAT, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(btnApplyAT, "Click on Apply button.",

				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",

				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply buttton");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record count icon.");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchByAT, "search by", test);
		click2(ddSearchByAT, "Click on Search By DropDown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options are displayed.",
				"Search By Dropdown");
		click2(ddDocUniqCodeAT, "Click on Document Unique Code option.",
				"Document Unique Code option should be clicked and textbox should be displayed.",
				"Document Unique Code option and textbox is displayed.", "Document Unique Code option");

		String uniquecode = PR_Request_100MB_Uploaddocument_320.mainDocUniqueCode;
		sendKeys(txtBoxuniqCode, "Enter valid Document UniqueCode into the textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		highLightEle(driver, txtBoxuniqCode, "Textbox Unique code", test);
		click2(btnApplyAT, "Click on Apply button.",

				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",

				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply buttton");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchByAT, "search by", test);
		click2(ddSearchByAT, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options are displayed.",
				"Search By Dropdown");
		click2(ddDocTitleAT, "Click on Document Title option.",
				"Document Title option should be clicked and Like textbox should be displayed.",
				"Document Title option and Like textbox is displayed.", "Document Title option");
		// sendText(txtLikeDocTitle, docUniqCode,docUniqCode);
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into the textbox.", testData.get("docUniqCode"),
				"Entered Document Title should be displayed in the textbox.", "Document Title", "Document Title");
		highLightEle(driver, txtBoxuniqCode, "Textbox Unique code", test);
		click2(btnApplyAT, "Click on Apply button.",

				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",

				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply buttton");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchByAT, "Label search by", test);
		click2(ddSearchByAT, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options are displayed.",
				"Search By Dropdown");
		click2(ddInitiateBetweenAT, "Click on Initiate Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiate Between option");
		click2(iconCalender, "Click on calendar Icon .", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calendar Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(btnApplyAT, "Click on Apply button.",

				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",

				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchByAT, "search by", test);
		click2(ddSearchByAT, "Click on Search By Dropdown", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 records, Document Unique Code, Document Title, Initiated Between options are displayed.",
				"Search By Dropdown");
		click2(ddDocUniqCodeAT, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked and textbox should be displayed.</div>",
				"Document Unique Code option and textbox is displayed.", "Document Unique Code option");
		highLightEle(driver, txtBoxuniqCode, "Textbox Unique code", test);
//		highLightEle(driver, txtBoxuniqCode, "Textbox Unique code", test);

		String uniquecode2 = PR_Request_100MB_Uploaddocument_320.mainDocUniqueCode;
		sendKeys(txtBoxuniqCode, "Enter valid Document Unique Code into the textbox.", uniquecode2,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		highLightEle(driver, txtBoxuniqCode, "Textbox Unique code", test);
		click2(btnApplyAT, "Click on Apply button.",

				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",

				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply buttton");
		click2(btnTotalRecord, "Click 'Total Records Count' icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		click2(selectingDocAT, "Click on Unique Code.",
				"<div><b>*</b> Unique Code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Request-Audit Trails screen should be displayed along with all the details.</div>"
						+ "<div><b>*</b> All the details should be verified.",
				"Unique Code"
						+ "<div><b>*</b> Document Preparation Request-Audit Trails screen is displayed along with all the details.</div>",
				"Unique Code");
		driver.switchTo().frame(0);
		highLightEle(driver, lblDocprep, "label document preparation", test);
		highLightEle(driver, lblAuditTrails, "Label audit trails", test);
		highLightEle(driver, btnPopupAT, "close button", test);
		highLightEle(driver, lblAuditRevAT, lblAuditRevAT.getText(), test);
		highLightEle(driver, lblRegValue, lblRegValue.getText(), test);
		highLightEle(driver, lblDocTypeAT, "label document type", test);
		highLightEle(driver, valDocTypeAT, valDocTypeAT.getText(), test);
		highLightEle(driver, lblDeptTypeAT, "Label department type", test);
		highLightEle(driver, valDeptTypeAT, valDeptTypeAT.getText(), test);
		highLightEle(driver, lblDocRepoORSEcAT, "Label document repository or section", test);
		highLightEle(driver, valDocRepoORSEcAT, valDocRepoORSEcAT.getText(), test);
		highLightEle(driver, lblDeptNameAT, "Label department name", test);
		highLightEle(driver, valDeptNameAT, valDeptNameAT.getText(), test);
		highLightEle(driver, lblDocVerTypeAT, "Label document version type", test);
		highLightEle(driver, valDocVerTypeAT, valDocVerTypeAT.getText(), test);
		highLightEle(driver, lblIniDocTitleAT, "Label initial socument title", test);
		highLightEle(driver, valIniDocTitleAT, valIniDocTitleAT.getText(), test);
		highLightEle(driver, lblFinalDocTitleAT, "Label final document title", test);
		highLightEle(driver, valFinalDocTitleAT, valFinalDocTitleAT.getText(), test);
		highLightEle(driver, lblUniqCodeDefAT, "Label unique code definition", test);
		highLightEle(driver, valUniqCodeDefAT, valUniqCodeDefAT.getText(), test);
		highLightEle(driver, lblDocBaseCodeAT, "Label document base code", test);
		js.executeScript("arguments[0].scrollIntoView();", valDocBaseCodeAT);
		highLightEle(driver, valDocBaseCodeAT, valDocBaseCodeAT.getText(), test);
		highLightEle(driver, lbldocUniqCodeAT, "label document unique code", test);
		highLightEle(driver, valdocUniqCodeAT, valdocUniqCodeAT.getText(), test);
		highLightEle(driver, lblDocVerNumAT, "Label document version number", test);
		highLightEle(driver, valDocVerNumAT, valDocVerNumAT.getText(), test);
		highLightEle(driver, lblChngCntrlNUmAT, "label change control number", test);
		highLightEle(driver, valChngCntrlNUmAT, valChngCntrlNUmAT.getText(), test);
		highLightEle(driver, lblApprovalAT, "Label Approval", test);
		highLightEle(driver, valApprovalAT, valApprovalAT.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", lblFinalStatus);
		highLightEle(driver, lblFinalStatus, "Label final status", test);
		highLightEle(driver, lblEventsAuditTrails, "Events", test);
//		highLightEle(driver, lblInitiated, lblInitiated.getText(), test);
		highLightEle(driver, initiated_By, initiated_By.getText(), test);
		highLightEle(driver, initiation_Date, initiation_Date.getText(), test);
		highLightEle(driver, lblinitiationRemarks, lblinitiationRemarks.getText(), test);
		highLightEle(driver, initiationRemarks, initiationRemarks.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", approveStatus1);
		highLightEle(driver, approveStatus1, approveStatus1.getText(), test);
		highLightEle(driver, approveStatus2, approveStatus2.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", btnPopupAT);
		click2(btnPopupAT, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Audit Trails screen.</div>",
				"Close icon"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
				"Close icon");
//		Docsloginpage.docsiqlogout();

	}

	public void documentPreparationRequest_AuditTrails2(HashMap<String, String> testData) {
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon.", test);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager Menu");
		click2(docPrepReviAuditTrails, "Click on Audit Trails Menu.",
				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request Menu should be displayed.",
				"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request Menu is displayed.",
				"Audit Trails Menu");
		click2(docPrepReqSubMenu, "Click on Document Preparation Request menu under Audit Trails menu.",
				"<div><b>*</b> Document Preparation Request menu should be clicked.</div> "
						+ "<div><b>*</b> Document Preparation Request Audit Trails screen should be displayed.</div>",
				"Document Preparation Request menu."
						+ "<div><b>*</b> Document Preparation Request Audit Trails screen is displayed.</div>",
				"Document Preparation Request menu");
		switchToBodyFrame(driver);
		highLightEle(driver, btnSearch, "Search this page icon", test);
		click2(btnSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		String uniquecode = PR_Request_100MB_Uploaddocument_320.mainDocUniqueCode;
//		String uniquecode="07202444-00";
		// ------------------------------------------------------------------
		sendKeys(txtBxSearchThisPage, "Enter valid Document Unique code into 'Search this Page' search textbox.",
				uniquecode, "<div><b>*</b> Document Unique Code should be entered and displayed into a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");
		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniquecode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(selectingDocAT, "Click on Unique Code.",
				"<div><b>*</b> Unique code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Request-Audit Trails screen should be displayed along with all the details.</div>",
				"Unique Code of the document."
						+ "<div><b>*</b> Document Preparation Request-Audit Trails screen is displayed along with all the details.</div>",
				"Unique Code");
		driver.switchTo().frame(0);
		highLightEle(driver, lblDocprep, "label document pre[paration", test);
		highLightEle(driver, lblAuditTrails, "Label audit trails", test);
		highLightEle(driver, btnPopupAT, "close button", test);
		highLightEle(driver, lblAuditRevAT, lblAuditRevAT.getText(), test);
		highLightEle(driver, lblRegValue, lblRegValue.getText(), test);
		highLightEle(driver, lblDocTypeAT, "label document type", test);
		highLightEle(driver, valDocTypeAT, valDocTypeAT.getText(), test);
		highLightEle(driver, lblDeptTypeAT, "Label department type", test);
		js.executeScript("arguments[0].scrollIntoView();", valDeptTypeAT);
		highLightEle(driver, valDeptTypeAT, valDeptTypeAT.getText(), test);
		highLightEle(driver, lblDocRepoORSEcAT, "Label document repository or section", test);
		highLightEle(driver, valDocRepoORSEcAT, valDocRepoORSEcAT.getText(), test);
		highLightEle(driver, lblDeptNameAT, "Label department name", test);
		highLightEle(driver, valDeptNameAT, valDeptNameAT.getText(), test);
		highLightEle(driver, lblDocVerTypeAT, "Label document version type", test);
		highLightEle(driver, valDocVerTypeAT, valDocVerTypeAT.getText(), test);
		highLightEle(driver, lblIniDocTitleAT, "Label initial socument title", test);
		highLightEle(driver, valIniDocTitleAT, valIniDocTitleAT.getText(), test);
		highLightEle(driver, lblFinalDocTitleAT, "Label final document title", test);
		highLightEle(driver, valFinalDocTitleAT, valFinalDocTitleAT.getText(), test);
		highLightEle(driver, lblUniqCodeDefAT, "Label unique code definition", test);
		highLightEle(driver, valUniqCodeDefAT, valUniqCodeDefAT.getText(), test);
		highLightEle(driver, lblDocBaseCodeAT, "Label document base code", test);
		js.executeScript("arguments[0].scrollIntoView();", valDocBaseCodeAT);
		highLightEle(driver, valDocBaseCodeAT, valDocBaseCodeAT.getText(), test);
		highLightEle(driver, lbldocUniqCodeAT, "label document unique code", test);
		highLightEle(driver, valdocUniqCodeAT, valdocUniqCodeAT.getText(), test);
		highLightEle(driver, lblDocVerNumAT, "Label document version number", test);
		highLightEle(driver, valDocVerNumAT, valDocVerNumAT.getText(), test);
		highLightEle(driver, lblChngCntrlNUmAT, "label change control number", test);
		highLightEle(driver, valChngCntrlNUmAT, valChngCntrlNUmAT.getText(), test);
		highLightEle(driver, lblApprovalAT, "Label Approval", test);
		highLightEle(driver, valApprovalAT, valApprovalAT.getText(), test);
		highLightEle(driver, fileattachmentlable, fileattachmentlable.getText(), test);
		highLightEle(driver, fileattachmentvalue, fileattachmentvalue.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", lblFinalStatus);
		highLightEle(driver, lblFinalStatus, "Label final status", test);
		highLightEle(driver, lblEventsAuditTrails, "Events", test);
		highLightEle(driver, lblInitiated, lblInitiated.getText(), test);
		highLightEle(driver, initiated_By, initiated_By.getText(), test);
		highLightEle(driver, initiation_Date, initiation_Date.getText(), test);
		highLightEle(driver, lblinitiationRemarks, lblinitiationRemarks.getText(), test);
		highLightEle(driver, initiationRemarks, initiationRemarks.getText(), test);
		highLightEle(driver, lblApproved, initiationRemarks.getText(), test);
		highLightEle(driver, approved_By, approved_By.getText(), test);
		highLightEle(driver, approved_Date, approved_Date.getText(), test);
		highLightEle(driver, lblApprovedRemarks, lblApprovedRemarks.getText(), test);
		highLightEle(driver, approvedRemarks, approvedRemarks.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", approveStatus1);
		highLightEle(driver, approveStatus1, approveStatus1.getText(), test);
		highLightEle(driver, approveStatus2, approveStatus2.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", btnPopupAT);
		click2(btnPopupAT, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Audit Trails screen.</div>",
				"Close icon."
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
				"Close icon");
	}

}
