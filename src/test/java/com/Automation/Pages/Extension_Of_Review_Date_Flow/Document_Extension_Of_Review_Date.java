package com.Automation.Pages.Extension_Of_Review_Date_Flow;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Base.TestEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

/*
 * This class is for extension of review date initiation ,return , re-initiation,  and 
 * approval flow  with audit trails  
 */

public class Document_Extension_Of_Review_Date extends ActionEngine {

	public static String currentDate = getCurrentDate("dd MMM yyyy");
	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getmainDocUniqueCode() {// Accessor

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

	}

	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// Audit Trails Menu
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docManagerAuditTrails;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_DMS0924']")
	WebElement extensionofReviewDateAudit;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	@FindBy(xpath = "//span[@title='Extension of Review Date Re-Initiation']")
	WebElement extensionOfReviewDate_Reinitiation_Dashboard;

	@FindBy(xpath = "//span[@title='Extension of Review Date Approval']")
	WebElement extensionOfReviewDateApproverMenu;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]")
	WebElement selectingDocument;

	@FindBy(id = "DMS_Document Manager_Transactions_DMS0924")
	WebElement extensionOfReviewDateMenu;

	@FindBy(xpath = "//button[@id='btnModal_ExtensionReviewDate_MainDocType']")
	WebElement addItem_MainDocumentButton;

	@FindBy(xpath = "//span[text()='Main Document Type List']")
	WebElement main_Document_Type_List;

	@FindBy(id = "btnModal_ExtensionReviewDate_Remarks")
	WebElement add_Hyperlink_RemarksReasons;

	@FindBy(xpath = "//div[@id='ExtensionReviewDate_MainDocTypequick-search-div']/following-sibling::span[@id='ExtensionReviewDate_MainDocTypebtnClientSearch']")
	WebElement searchButton;

	@FindBy(xpath = "//span[@id='ExtensionReviewDate_MainDocType_CloseBtn']")
	WebElement crossButton;

	@FindBy(xpath = "//span[@id='select2-ExtensionReviewDate_MainDocType_selectDdl-container']/parent::span")
	WebElement searchBy_MainDocumentTypeList;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement option_mainDocumentType;

	@FindBy(xpath = "//input[@id='ExtensionReviewDate_MainDocType_FindTxt']")
	WebElement likeTextBox_MainDocumentTypeList;

	@FindBy(xpath = "//input[@id='ExtensionReviewDate_MainDocType_DisplayBtn']")
	WebElement applybutton_MainDocumentTypeList;

	@FindBy(xpath = "//table[@id='MainDocTypeListTab']/descendant::a")
	WebElement mainDocument_Hyperlink;

	// ----------------screen after clicking main document---------------
	@FindBy(xpath = "//span[@id='pageTitle' and text()='Main Document(s) List']")
	WebElement mainDocumentList;

	@FindBy(xpath = "//span[@id='ExtensionReviewDate_MainDocType_MainDocPopUp_btnClientSearch']")
	WebElement searchButton_Mdl;

	@FindBy(xpath = "//div[@id='ExtensionReviewDate_MainDocType_MainDocPopUp_quick-search-div']/descendant::input")
	WebElement golbalSearchTextBoxMdl;

	@FindBy(xpath = "//span[@id='ExtensionReviewDate_MainDocType_MainDocPopUp_btnAdvSearch']")
	WebElement advancedSearchButton_Mdl;

	@FindBy(xpath = "//span[@id='ExtensionReviewDate_MainDocType_MainDocPopUp_CloseBtn']")
	WebElement crossButton_Mdl;

	@FindBy(xpath = "//select[@id='ExtensionReviewDate_MainDocType_MainDocPopUp_selectDdl']/preceding-sibling::label")
	WebElement searchByLabel_Mdl;

	@FindBy(xpath = "//span[@id='select2-ExtensionReviewDate_MainDocType_MainDocPopUp_selectDdl-container']/following-sibling::span")
	WebElement searchBy_MainDocumentsList;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/following-sibling::span/child::ul/child::li")
	WebElement option_DocumentUniqueCode;

	@FindBy(xpath = "//input[@id='ExtensionReviewDate_MainDocType_MainDocPopUp_FindTxt']")
	WebElement findTextBox_MainDocumentsList;

	@FindBy(xpath = "//div[@id='multipopupfilter2_wrapper']/child::table[@id='multipopupfilter2']/child::tbody/tr[1]/td[1]")
	WebElement dataToSearchTheMainDocument;

	@FindBy(xpath = "//input[@id='ExtensionReviewDate_MainDocType_MainDocPopUp_DisplayBtn']")
	WebElement applyButton_MainDocumentsList;

	@FindBy(xpath = "//button[@id='maindocs']")
	WebElement addMainDocument_MainDocumentsList;

	@FindBy(xpath = "//button[@id='ExtensionReviewDate_MainDocType_MainDocPopUp_selectBtn']")
	WebElement addButton_MainDocumentsList;

	@FindBy(xpath = "//input[@id='btnConfirm_1']/following-sibling::button[@class='caliber-button-primary d-none']/preceding-sibling::input")
	WebElement submitButton_ExtensionOfReviewDateInitiation;

	@FindBy(xpath = "//span[text()='Extension of Review Date']")
	WebElement labelExtensionOFReviewDate;

	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
	WebElement searchThisPageTxtBox;

	@FindBy(id = "btnClientSearch")
	WebElement searchThisPagebtn;

	@FindBy(id = "btnAdvSearch")
	WebElement docPrepReqAdvancedSearch;

	@FindBy(id = "btnTtlRcrds")
	WebElement docPrepReqtotalRecordsCountBtn;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement ttlRcrdCountMsg;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement btnRcrdsCountCls;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement closeButton;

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

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--below']/descendant::ul/child::li[text()='Top 250 Records']")
	WebElement ddTopRecords;

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--below']/descendant::ul/child::li[text()='Unique Code']")
	WebElement ddDocumentUniqueCode;

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--below']/descendant::ul/child::li[text()='Document Title']")
	WebElement ddDocumentTitle;

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--below']/descendant::ul/child::li[text()='Initiated Between']")
	WebElement ddInitatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//button[text()='CANCEL' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
	WebElement btnCancelCal;

	@FindBy(id = "SrhUniqueCode")
	WebElement docPrepReqLiketxtBox;

	@FindBy(id = "SrhDescription")
	WebElement docTitleTextBox;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement applyButtonAtSearchingDocument;

	@FindBy(xpath = "//span[@class='popup-close-button iframe-popup-close-button']")
	WebElement crossButton2;
	// ----------------------------------------After selecting
	// documents---------------------------

	@FindBy(xpath = "(//a[@class='event-link'])[1]")
	WebElement maindocument1;

	@FindBy(xpath = "(//a[@class='event-link'])[2]")
	WebElement maindocument2;

	@FindBy(xpath = "(//a[@class='event-link'])[3]")
	WebElement maindocument3;

	@FindBy(xpath = "(//table[@class='table'])[1]/descendant::tbody/tr[1]")
	WebElement row1;

	@FindBy(xpath = "(//table[@class='table'])[1]/descendant::tbody/tr[2]")
	WebElement row2;

	@FindBy(xpath = "(//table[@class='table'])[1]/descendant::tbody/tr[3]")
	WebElement row3;

	@FindBy(xpath = "(//div[@class='table'])[1]/descendant::tr/th[1]")
	WebElement label_docUniqueCode;

	@FindBy(xpath = "(//div[@class='table'])[1]/descendant::tr/th[2]")
	WebElement label_docTitle;

	@FindBy(xpath = "(//div[@class='table'])[1]/descendant::tr/th[3]")
	WebElement AutoPublish;

	@FindBy(xpath = "(//div[@class='table'])[1]/descendant::tr/th[4]")
	WebElement review_date;

	@FindBy(xpath = "(//div[@class='table'])[1]/descendant::tr/th[5]")
	WebElement extende_ReviewDate;

	@FindBy(xpath = "(//div[@class='table'])[1]/descendant::tr/th[6]")
	WebElement resonsLabel;

	@FindBy(xpath = "//textarea[@id='selectedListItemdata_0__MainAssDocRemark']")
	WebElement reasonTextBox;

	@FindBy(xpath = "//textarea[@id='selectedListItemdata_1__MainAssDocRemark']")
	WebElement reasonTextBox_Associate;
//
//	@FindBy(xpath = "//textarea[@id='selectedListItemdata_2__MainAssDocRemark']")
//	WebElement reasonTextBox3;

//-------------------Approval screen--------------------------

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement mainHeading_2;

	@FindBy(xpath = "//div[@class='audit-revision-region-main']/child::span[1]")
	WebElement labelRevisionNum;

	@FindBy(xpath = "//div[@class='audit-revision-region-main']/child::span[2]")
	WebElement valueRevisionNum;

	@FindBy(xpath = "(//table[@class='table-responsive'])[1]/descendant::tbody/tr[1]")
	WebElement row1App;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::tbody/tr[2]/td[1]")
	WebElement associateDoc_UniquCode_AuditTrails;

	@FindBy(xpath = "(//table[@class='table-responsive'])[1]/descendant::tbody/tr[2]")
	WebElement row2App;

	@FindBy(xpath = "(//table[@class='table-responsive'])[2]/descendant::tbody/tr[1]")
	WebElement rowApp3;

	@FindBy(xpath = "(//table[@class='table-responsive'])[2]/descendant::tbody/tr[2]")
	WebElement rowApp4;

	@FindBy(xpath = "(//table[@class='table-responsive'])[3]/descendant::tbody/tr[1]")
	WebElement rowApp5;

	@FindBy(xpath = "(//table[@class='table-responsive'])[3]/descendant::tbody/tr[2]")
	WebElement rowApp6;

	@FindBy(xpath = "(//div[@class='table-responsive'])[1]/descendant::tr/th[1]")
	WebElement label_docUniqueCodeApp;

	@FindBy(xpath = "(//div[@class='table-responsive'])[1]/descendant::tr/th[2]")
	WebElement label_docTitleApp;

	@FindBy(xpath = "(//div[@class='table-responsive'])[1]/descendant::tr/th[3]")
	WebElement AutoPublishApp;

	@FindBy(xpath = "(//div[@class='table-responsive'])[1]/descendant::tr/th[4]")
	WebElement review_dateApp;

	@FindBy(xpath = "(//div[@class='table-responsive'])[1]/descendant::tr/th[5]")
	WebElement extende_ReviewDateApp;

	@FindBy(xpath = "(//div[@class='table-responsive'])[1]/descendant::tr/th[6]")
	WebElement resonsLabelApp;

	@FindBy(xpath = "(//div[@class='table-responsive'])[2]/descendant::tr/th[1]")
	WebElement label_docUniqueCodeApp2;

	@FindBy(xpath = "(//div[@class='table-responsive'])[2]/descendant::tr/th[2]")
	WebElement label_docTitleApp2;

	@FindBy(xpath = "(//div[@class='table-responsive'])[2]/descendant::tr/th[3]")
	WebElement AutoPublishApp2;

	@FindBy(xpath = "(//div[@class='table-responsive'])[2]/descendant::tr/th[4]")
	WebElement review_dateApp2;

	@FindBy(xpath = "(//div[@class='table-responsive'])[2]/descendant::tr/th[5]")
	WebElement extende_ReviewDateApp2;

	@FindBy(xpath = "(//div[@class='table-responsive'])[2]/descendant::tr/th[6]")
	WebElement resonsLabelApp2;

	@FindBy(xpath = "(//div[@class='table-responsive'])[3]/descendant::tr/th[1]")
	WebElement label_docUniqueCodeApp3;

	@FindBy(xpath = "(//div[@class='table-responsive'])[3]/descendant::tr/th[2]")
	WebElement label_docTitleApp3;

	@FindBy(xpath = "(//div[@class='table-responsive'])[3]/descendant::tr/th[3]")
	WebElement AutoPublishApp3;

	@FindBy(xpath = "(//div[@class='table-responsive'])[3]/descendant::tr/th[4]")
	WebElement review_dateApp3;

	@FindBy(xpath = "(//div[@class='table-responsive'])[3]/descendant::tr/th[5]")
	WebElement extende_ReviewDateApp3;

	@FindBy(xpath = "(//div[@class='table-responsive'])[3]/descendant::tr/th[6]")
	WebElement resonsLabelApp3;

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
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
	WebElement rdoReturn;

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

	@FindBy(id = "ExtensionReviewDate_RemarksbtnClientSearch")
	WebElement searchButton_RemarksReasons;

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
	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement lblapproved;

	// Approved radio button
	@FindBy(xpath = "//div[@id='ListTabStd_wrapper']/descendant::tbody/tr[1]/td/input")
	WebElement remarksReasons_RadioButton;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]")
	WebElement lblApproved_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[1]")
	WebElement lblApproved_By1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[2]")
	WebElement lblTime_approved1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::span")
	WebElement lblRemarks_Approved1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[3]")
	WebElement lblsugg_approved;

	@FindBy(xpath = "//div[@id='approve-status']/span[1]")
	WebElement approverStatus1;

	@FindBy(xpath = "//div[@id='approve-status']/span[2]")
	WebElement approverStatus2;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement crossButtonAuditTrails;

	// Remarks cancel button
	@FindBy(id = "Remarks_cancelBtn")
	WebElement btnRemarksCancel;

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	@FindBy(id = "ExtensionReviewDate_Remarks_selectBtn")
	WebElement addRemarksReasons_Button;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button")
	WebElement finalSubmit;

	@FindBy(xpath = "(//button[contains(@id,'maindoc')]/span)[1]")
	WebElement calender_ExtendingDate;

	@FindBy(xpath = "//div[@class='calendar-table']/descendant::th[3]")
	WebElement clickon_NextMonth;

	@FindBy(xpath = "(//div[@class='calendar-table']/descendant::tbody/tr[3]/td[5])[1]")
	WebElement extendedDateFor_mainDocument;

	@FindBy(xpath = "//input[@id='maindoc_37867_display']")
	WebElement extendedDate;

	@FindBy(xpath = "//div[@id='MultidocId_27593']/descendant::tbody/tr[1]/td[5]")
	WebElement reviewDate;

	@FindBy(xpath = "//div[@id='MultidocId_27678']/descendant::tbody/child::tr[2]/td[2]")
	WebElement associateDocument_UniqueCode;

	@FindBy(xpath = "//div[@id='MultidocId_27593']/descendant::tbody/child::tr[2]/td[2]")
	WebElement associateDocument_UniqueCode1234;
	// This method is for Extension of review date(Initiation )

	public void extensionOfReviewDateInitiation(HashMap<String, String> testData) {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Extension Of Review Date menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Extension Of Review Date menu is displayed.</div>",
				"Transactions Menu");
		scrollToViewElement(extensionOfReviewDateMenu);
		click2(extensionOfReviewDateMenu, "Click on Extension of review date menu.",
				"<div>* Extension of review date menu sould be clicked.</div>"
						+ "<div>* Extension of Review Date Registration Initiation screen should be displayed.",
				"Extension of review date menu."
						+ "<div>* Extension of Review Date Registration Initiation screen is displayed.",
				"Extension of review date menu");
		switchToBodyFrame(driver);
		click2(addItem_MainDocumentButton, "Click on Add Item button for Main Document Type.",
				"<div>* Add Item button for Main Document Type should be clicked.</div>"
						+ "<div>* Main Document Type List window should be displayed.</div>",
				"Add Item button for Main Document Type."
						+ "<div>* Main Document Type List window shouls is displayed.</div>",
				"Add Item button");
		click2(searchBy_MainDocumentTypeList, "Click on Search By Dropdown.",
				"<div>* Search By Dropdown should be clicked.</div>"
						+ "<div>* The options to search with 'Main Document Type' and 'Description' should be displayed.",
				"Search By Dropdown."
						+ "<div>* The options to search with 'Main Document Type' and 'Description' is displayed.",
				"Search By Dropdown");
		click2(option_mainDocumentType, "Click on Main Document Type option",
				"<div>* Main Document Type option should be clicked.</div>"
						+ "<div>* Find textbox should be displayed.</div>",
				"Main Document Type option." + "<div>* Find textbox is displayed.</div>", "Main Document Type option");
		sendKeys(likeTextBox_MainDocumentTypeList, "Enter valid data into the Find textbox.",
				testData.get("mainDocType"), "Entered data should be displayed in the Find textbox.",
				"Main Document Type ", "Main Document Type");
		TimeUtil.longwait();
		click2(applybutton_MainDocumentTypeList, "click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");	
		TimeUtil.longwait();
		click2(mainDocument_Hyperlink, "Click on Main Document Type Hyperlink.",
				"<div>* Main Document Type Hyperlink should be clicked.</div>"
						+ "<div>* Main Document(s) List window should be displayed.",
				"Main Document Type Hyperlink." + "<div>* Main Document(s) List window is displayed.",
				"Main Document Type Hyperlink");
		TimeUtil.shortWait();
//		String uniquecode = "uniqueCode-03-000";
		// DocumentPreparationRequest_Approval.mainDocUniqueCode;
		click2(searchBy_MainDocumentsList, "Click on Search By Dropdown.",
				"<div>* Search By Dropdown should be clicked.</div>"
						+ "<div>* The option to search with 'Document Unique Code' should be displayed",
				"Search By Dropdown." + "<div>* The option to search with 'Document Unique Code' is displayed",
				"Search By Dropdown");
		click2(option_DocumentUniqueCode, "Click on Document Unique Code option.",
				"<div>* Document Unique Code option should be clicked.</div>"
						+ "<div>* Find textbox should be displayed.",
				"Document Unique Code option." + "<div>* Find textbox is displayed.", "Document Unique Code option");
		sendKeys(findTextBox_MainDocumentsList, "Enter valid data into the Find textbox.", uniqueCode.trim(),
				"Entered data should be displayed in the Find textbox.",
				"Entered data is displayed in the Find textbox.", "Document Unique Code");
		click2(applyButton_MainDocumentsList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(addMainDocument_MainDocumentsList, "Click on Add button.",
				"<div>* Add button should be clicked.</div>" + "<div>* Remove button should be displayed.</div>"
						+ "<div>* 'Selected Items' and 'Clear All' coloumns should be displayed.</div>"
						+ "<div>* Add button should be enabled.</div>",
				"Add button." + "<div>* Remove button is displayed.</div>"
						+ "<div>* 'Selected Items' and 'Clear All' coloumns are displayed.</div>"
						+ "<div>* Add button is enabled.</div>",
				"Add button");
		TimeUtil.mediumWait();
		click2(addButton_MainDocumentsList, "Click on Add button.",
				"<div>* Add button should be clicked.</div>"
						+ "<div>* Main Documents(s) List window should be closed.</div>"
						+ "<div>* Extension of Review Date Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div>* Main Documents(s) List window is closed.</div>"
						+ "<div>* Extension of Review Date Registration Initiation screen is displayed.</div>",
				"Add button");
		TimeUtil.longwait();
		String stableParentXPath = "//div[contains(@id,'MultidocId_')]/descendant::tbody/child::tr";
		List<WebElement> lastElementList = driver.findElements(By.xpath(stableParentXPath + "/td[7]"));

		if (!lastElementList.isEmpty()) {
			int size = lastElementList.size();
			System.out.println("Total elements found: " + size);
			for (int i = 1; i <= size; i++) {
				System.out.println(i);
				WebElement currentElement = driver
						.findElement(By.xpath(stableParentXPath + "[" + i + "]/td[7]/textarea"));
				System.out.println(currentElement);
				if (currentElement.isDisplayed()) {
					currentElement.clear();
					sendKeys(currentElement, "Enter valid data into the Reasons textbox for main document.",
							testData.get("reason"),
							"Entered data should be displayed in the Reasons textbox for main document.", "Reasons",
							"Reasons");
					System.out.println("Entered data into textarea at row: " + i);
				} else {
					System.out.println("Element at row " + i + " is not displayed.");
				}
			}
		} else {
			System.out.println("No elements found.");
		}
//		pageData.put("associateDocumentUniqCode", associateDocument_UniqueCode.getText().trim());
		TimeUtil.mediumWait();
		click2(submitButton_ExtensionOfReviewDateInitiation, "Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.Extensio_Of_ReviewDate_Initiation_Ac.getValue(),
				CommonStrings.Extensio_Of_ReviewDate_Initiation_AR.getValue());
		// save unique code of confirmation text
		TimeUtil.mediumWait();
		saveUniqueCode(driver, confirmationTextRevision);
		TimeUtil.mediumWait();
	}

	// This method is for Extension of review date(Return, approval )
	public void extensionOfReviewDate_Return_Approval(HashMap<String, String> testData) {
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager menu.",

				"<div><b>*</b> Document Manager menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document Manager menu");
		click2(transMenu, "Click on Transactions menu.",

				"<div><b>*</b> Transactions menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(extensionOfReviewDateApproverMenu, "Click on Extension Of Review Date Approval menu.",
				"<div><b>*</b> Extension Of Review Date Approval menu should be clicked.</div>"
						+ "<div><b>*</b> Extension Of Review Date Approval Tasks screen should be displayed",
				"Extension Of Review Date Approval menu."
						+ "<div><b>*</b> Extension Of Review Date Approval Tasks screen is displayed",
				"Extension Of Review Date Approval menu");
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 Records, "
						+ "Unique Code, Document Title and Initiated Between should be displayed.</div>",
				"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, "
						+ "Unique Code, Document Title and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddDocumentUniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option." + "<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");

		sendKeys(docPrepReqLiketxtBox, "Enter valid data into the Unique Code textbox.",
				extensionOfReviewDateUniqueCode,
				// mainDocUniqueCode,
				"Entered data should be displayed in the Unique Code textbox.", "Unique Code", "Unique Code");
		click2(applyButtonAtSearchingDocument, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click2(selectingDoc, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Extension Of Review Date Registration Approval screen should be displayed.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> Extension Of Review Date Registration Approval screen is displayed.</div>",
				"Record appeared based on search criteria");
		TimeUtil.mediumWait();
		scrollToViewElement(approverStatus1);
		String methodName = TestEngine.getTestMethodName().toLowerCase();
		System.out.println(methodName);
		// Fetch the appropriate data based on the method name
		String actionData = "";
		if (methodName.contains("return")) {
			actionData = CommonStrings.RETURN_ACTION_LBL.getValue();
			click4(rdoReturn, "", "", "Return Radio button");
		} else if (methodName.contains("approve")) {
			actionData = CommonStrings.approvedSugg.getValue();
			click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		}
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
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
		click4(remarksReasons_RadioButton, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", actionData + " Radio button");
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButtonExtension_AC1.getValue(),
				CommonStrings.ApproverAddButtonExtension_AR1.getValue(), "Add button");

		scrollToViewElement(finalSubmit);
		click2(finalSubmit, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.Extensio_Of_ReviewDate_Approval_Ac.getValue(),
				CommonStrings.Extensio_Of_ReviewDate_Approval_AR.getValue());
		saveUniqueCode(driver, confirmationTextRevision);

////--------------------Audit Trails-------------------------------------------------------------
//		switchToDefaultContent(driver);
//		waitForElementVisibile(docsiQIcon);
//		click2(docsiQIcon, "Click on docs-iq Icon.",
//				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//		click2(docManagerMenu, "Click on Document Manager Menu.",
//				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Audit Trails menu should be displayed.</div>",
//				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> Audit Trails menu is displayed.</div>",
//				"Document Manager Menu");
//		click2(docManagerAuditTrails, "Click on Audit Trails menu.",
//				"<div><b>*</b> Audit Trails menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Extension Of Review Date menu should be displayed.",
//				"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> Extension Of Review Date menu is displayed.",
//				"AuditTrails menu");
//		scrollToViewElement(extensionofReviewDateAudit);
//		click2(extensionofReviewDateAudit, "Click on Extension Of Review Date menu.",
//				"<div><b>*</b> Extension Of Review Date menu should be clicked.</div>"
//						+ "<div><b>*</b> Extension Of Review Date Audit Trails screen should be displayed.",
//				"Extension Of Review Date menu."
//						+ "<div><b>*</b> Extension Of Review Date Audit Trails screen is displayed.",
//				"Extension Of Review Date menu");
//		switchToBodyFrame(driver);
//		click2(docsearchByDD, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
//						+ "<div><b>*</b> The options to search with Top 250 Records, "
//						+ "Unique Code, Document Title and Initiated Between should be displayed.</div>",
//				"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, "
//						+ "Unique Code, Document Title and Initiated Between are displayed.</div>",
//				"Search By Dropdown");
//		click2(ddDocumentUniqueCode, "Click on Unique Code option.",
//				"<div><b>*</b> Unique Code option should be clicked.</div>"
//						+ "<div><b>*</b> Unique Code textbox should be displayed.</div>",
//				"Unique Code option." + "<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");
//		sendKeys(docPrepReqLiketxtBox, "Enter valid data into the Unique Code textbox.", extensionOfReviewDateUniqueCode,
//				// mainDocUniqueCode,
//				"Entered data should be displayed in the Unique Code textbox.", "Unique Code", "Unique Code");
//		click2(applyButtonAtSearchingDocument, "Click on Apply button.",
//				"<div><b>*</b> Apply button should be clicked.</div>"
//						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
//				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
//				"Apply button");
//		click2(selectingDoc, " Click on record which is displayed based on search criteria.",
//				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//						+ "<div><b>*</b> Extension Of Review Date-Audit Trails screen should be displayed"
//						+ " with all the details.</div>" + "<div><b>*</b> All the details should be verified.</div>",
//				"Record which is displayed based on search criteria."
//						+ "<div><b>*</b> Extension Of Review Date-Audit Trails screen "
//						+ "is displayed with all the details.</div>",
//				"Record appeared based on search criteria");
//		TimeUtil.mediumWait();
//		driver.switchTo().frame(0);
//		System.out.println(pageData.get("associateDocumentUniqCode"));
////		verifyExactCaption(associateDoc_UniquCode_AuditTrails, pageData.get("associateDocumentUniqCode"),
////				"associateDoc_UniquCode_AuditTrails");
//		TimeUtil.longwait();
////		scrollToViewElement(lblInitiated);
//
//		click2(crossButtonAuditTrails, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be closed.</div>"
//						+ "<div><b>*</b> Extension Of Review Date Audit Trails screen should be displayed.</div>",
//				"Close icon." + "<div><b>*</b> Extension Of Review Date Audit Trails screen is displayed.</div>",
//				"Close icon");
//		pageData.clear();
	}

	// This method is for Extension of review date(Re-Initiation )
	public void extensionOfReviewDate_Reinitiation(HashMap<String, String> testData) {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Extension Of Review Date menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Extension Of Review Date menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(extensionOfReviewDate_Reinitiation_Dashboard,
				"Click on Extension Of Review Date Re-initiation dashboard.",
				"<div><b>*</b> Extension Of Review Date Re-initiation dashboard should be clicked.</div>"
						+ "<div><b>*</b> Extension Of Review Date Approval Tasks screen should be displayed",
				"Extension Of Review Date Re-initiation dashboard."
						+ "<div><b>*</b> Extension Of Review Date Approval Tasks screen is displayed",
				"Extension Of Review Date Re-initiation dashboard");
		TimeUtil.shortWait();
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 Records, "
						+ "Unique Code, Document Title and Initiated Between should be displayed.</div>",
				"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, "
						+ "Unique Code, Document Title and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddDocumentUniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option." + "<div><b>*</b> Unique Code textbox is displayed.</div>", "Unique Code option");

		sendKeys(docPrepReqLiketxtBox, "Enter valid data into the Unique Code textbox.",
				extensionOfReviewDateUniqueCode, "Entered data should be displayed in the Unique Code textbox.",
				"Unique Code", "Unique Code");
		click2(applyButtonAtSearchingDocument, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click2(selectingDoc, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Extension Of Review Date Registration Approval screen should be displayed.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> Extension Of Review Date Registration Approval screen is displayed.</div>",
				"Record appeared based on search criteria");
		TimeUtil.longwait();
//		click2(calender_ExtendingDate, "Click on calender icon.",
//				"<div><b>*</b> calender icon should be clicked.</div>"
//						+ "<div><b>*</b> Calender should be displayed along with the dates.</div>",
//				"calender icon.</div>" + "<div><b>*</b> Calender is displayed along with the dates.</div>",
//				"calender icon");
//		click2(clickon_NextMonth, "Click on next moth button.",
//				"<div><b>*</b> Next month button should be clicked.</div>"
//						+ "<div><b>*</b> Next month calender should be displayed along with the dates.</div>",
//				"Next month button.</div>"
//						+ "<div><b>*</b> Next month calender is displayed along with the dates.</div>",
//				"Next month button");
//		click2(extendedDateFor_mainDocument, "Click on the date greater than the cureent date.",
//				"<div><b>*</b> Date greater than the current date should be clicked.</div>",
//				"Date greater than the current date</div>", "Date greater than the current date");		
		TimeUtil.mediumWait();
		String stableParentXPath = "//div[contains(@id,'MultidocId_')]/descendant::tbody/child::tr";
		List<WebElement> lastElementList = driver.findElements(By.xpath(stableParentXPath + "/td[7]"));

		if (!lastElementList.isEmpty()) {
			int size = lastElementList.size();
			System.out.println("Total elements found: " + size);
			for (int i = 1; i <= size; i++) {
				System.out.println(i);
				WebElement currentElement = driver
						.findElement(By.xpath(stableParentXPath + "[" + i + "]/td[7]/textarea"));
				System.out.println(currentElement);
				if (currentElement.isDisplayed()) {
					currentElement.clear();
					sendKeys(currentElement, "Enter valid data into the Reasons textbox for main document.",
							testData.get("reason"),
							"Entered data should be displayed in the Reasons textbox for main document.", "Reasons",
							"Reasons");
					System.out.println("Entered data into textarea at row: " + i);
				} else {
					System.out.println("Element at row " + i + " is not displayed.");
				}
			}
		} else {
			System.out.println("No elements found.");
		}
		scrollToViewElement(add_Hyperlink_RemarksReasons);
		click2(add_Hyperlink_RemarksReasons, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		TimeUtil.mediumWait();

		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.RE_INITIATE_ACTION_LBL.getValue(),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click2(searchButton_RemarksReasons, "Click on Search This Page icon.",

					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search This Page icon");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.RE_INITIATE_ACTION_LBL.getValue(),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}
		click2(remarksReasons_RadioButton, "Click on Approved radio button.",

				CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
				"Approve Radio button");

		click2(addRemarksReasons_Button, "Click on Add button.",
				CommonStrings.ApproverAddButtonExtension_AC1.getValue(),
				CommonStrings.ApproverAddButtonExtension_AR1.getValue(), "Add button");

		click2(submitButton_ExtensionOfReviewDateInitiation, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.Extensio_Of_ReviewDate_Initiation_Ac.getValue(),
				CommonStrings.Extensio_Of_ReviewDate_Initiation_AR.getValue());
	}

}
