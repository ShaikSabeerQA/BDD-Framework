package com.Automation.Pages.DocumentStatusChangeFlows;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class DocumentStatusChangeRegistrationFlow extends ActionEngine {

	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor
		return initMainDocUniqueCode;
	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator
		initMainDocUniqueCode = mainDocUniqueCode;
		// System.out.println("=="+docTitleText);
	}

	String departmentName = "";
	String repositorysection = "";

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Transactions_MENU0110']/parent::li")
	WebElement documentStatusChangeMenu;

	@FindBy(xpath = "//a[text()='Audit Trails']")
	WebElement auditTrailsRevi;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Preparation Request']")
	WebElement docPrepRequest;

	@FindBy(id = "DMS_Document Manager_Transactions_MENU0001")
	WebElement docPreparationRequest;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox' and @placeholder='Search This Page']")
	WebElement searchThisPageTxtBox;

	@FindBy(id = "btnClientSearch")
	WebElement searchThisPagebtn;

	@FindBy(id = "btnAdvSearch")
	WebElement docPrepReqAdvancedSearch;

	@FindBy(id = "btnTtlRcrds")
	WebElement docPrepReqtotalRecordsCountBtn;

	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	@FindBy(xpath = LocatorsRepository.displayedRecord)
	WebElement selectedRecord;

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
	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement lblDocTasks;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Status Change Approval']")
	WebElement myTaskOption_DocumentStatusChangeApproval;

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
	// search by Drop down
	@FindBy(className = "select2-selection__arrow")
	WebElement ddSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddAppDocUniqCode;

	@FindBy(xpath = "//li[text()='Unique Code']")
	WebElement ddUniqueCode;

	@FindBy(xpath = "//li[text()='Document Unique Code']")
	WebElement ddDocumentUniqueCode;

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
	@FindBy(xpath = "//button[@id='displayBtn']")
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

	@FindBy(id = "btnModal_DMSDocStatusChange_AsscDocument")
	WebElement buttonAddItemAssociateDocumentsStatusChange;

	@FindBy(id = "DMSDocStatusChange_AsscDocumentbtnClientSearch")
	WebElement clientSearchIconforDocuemntStatusChange;

	@FindBy(xpath = "//div[@id='multipopupfilter2_filter']/descendant::input")
	WebElement inputFieldSearchThisPage;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/descendant::td[3]/child::button")
	WebElement addButtonforSelectedAssociateDocument;

	@FindBy(xpath = "//button[@id='DMSDocStatusChange_AsscDocument_selectBtn']")
	WebElement mainAddButtonforSelectedAssociateDocument;

	@FindBy(xpath = "//textarea[@id='DMSDocStatusChange_DocStsChangeDesc']")
	WebElement inputFieldRemarksReasons;

	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement inputAreaRemarksReason;

	@FindBy(xpath = "//input[@id='btnConfirm_1']")
	WebElement submitButton;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

//	Approval stage Web Element

	// Approved label
	@FindBy(xpath = "//input[@data-ucode='Approved']/.")
	WebElement lblapproved;

	// Approved radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_2']")
	WebElement radioButtonApproved;

	@FindBy(xpath = "//div[@id='ListTabStd_wrapper']/table/tbody/child::tr/child::td/child::input")
	WebElement returnradiobutton;

//	@FindBy(xpath = "//div[@id='event-div1']/child::h6[@id='status_heading1']")
//	WebElement label_FinalStatus;

	@FindBy(xpath = "//h6[@class='status_heading']")
	WebElement finalstatus;

	@FindBy(xpath = "//span[text()='Events']")
	WebElement events;

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	// final submit button
	@FindBy(xpath = "//span[@class='float-left field-validation-valid']/following-sibling::button")
	WebElement finalSubmit;

	// final submit button
	@FindBy(xpath = "//button[@id='btnSubmit_1']")
	WebElement submitButtonUp;

//	HashMap<String, String> testData

//	public DocumentStatusChangeRegistrationFlow() {
//
//		PageFactory.initElements(driver, this);
//
//	}

	public void documentStatusChangeRegistaration() {
		TimeUtil.shortWait();

		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		click2(documentStatusChangeMenu, "Click On Document Status Change Menu.",
				"Document Status Change Menu should be clicked", CommonStrings.DocumentStatusChange_AR.getValue(),
				"Document Status Change Menu");
		switchToBodyFrame(driver);

		// ------------------------------------------------------------------
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddDocumentUniqueCode, "Click on Document Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(selectedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> "
						+ "'Document Unique Code record should be selected." + "<div><b>*</b> ",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "'Document Unique Code record should be selected." + "<div><b>*</b> ",
				CommonStrings.SelectedRecord_DSC.getValue());

		// select the main document---
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddUniqueCode, "Click on Unique Code Option.",
				"<div><b>*</b> Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.", "Doc. Unique Code");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code' textbox.", uniqueCode,
				"Unique Code should be entered into and it should be displayed in a textbox.", "Unique Code",
				"Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(selectedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> "
						+ "'Document Unique Code record should be selected." + "<div><b>*</b> ",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "'Document Unique Code record should be selected." + "<div><b>*</b> ",
				CommonStrings.SelectedRecord_DSC.getValue());
		// add associate document records--

//		click2(buttonAddItemAssociateDocumentsStatusChange, "click on Add Item Associate Documents Status Change",
//				"Add Item Associate Documents Status Change should be clicked" + "<div><b>*</b> "
//						+ "'Available record should be displayed." + "<div><b>*</b> ",
//				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
//						+ "'Document Unique Code record should be selected." + "<div><b>*</b> ",
//				CommonStrings.SelectedRecord_DSC.getValue());
//
//		click2(clientSearchIconforDocuemntStatusChange, "Click on Client Search Icon",
//				"Client Search Icon should be clicked", "Successffuly Clicked on Client Search Icon",
//				"Client Search Icon");
//
//		sendKeys(inputFieldSearchThisPage, "Enter valid Unique Code into 'Unique Code' textbox.",
//				"Valsartan_A44863-000", "Unique Code should be entered into and it should be displayed in a textbox.",
//				"Unique Code", "Unique Code Textbox");
//
//		click2(addButtonforSelectedAssociateDocument, "Click on Add Button",
//				"Selected document 'Add Button' Should be clicked",
//				"Successffuly Clicked Selected document 'Add Button'.", "Add Button");
//
//		click2(mainAddButtonforSelectedAssociateDocument, "Click on Main Add Button",
//				"Main 'Add Button' Should be clicked", "Successffuly Clicked Main 'Add Button'.", "Main Add Button");

		TimeUtil.shortWait();

		sendKeys(inputFieldRemarksReasons, "Enter valid remarks/reasons textbox.",
				"Document Status change for the record",
				"Enter valid remarks/reasons into and it should be displayed in a textbox.", "remarks/reasons",
				"Remarks/reasons textbox");

		scrollToViewElement(submitButton);
		click2(submitButton, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
//		aproverUser = signedByUsername.getAttribute("value");
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.confimation_Msg_DocumentStatusChange_AC.getValue(),
				CommonStrings.confimation_Msg_DocumentStatusChange_AR.getValue());
		TimeUtil.shortWait();
		// =========== Save UniqueCode ======================
		TimeUtil.shortWait();
		saveUniqueCode(driver, confirmationTextRevision);
		TimeUtil.shortWait();

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");

//		click2(valueDocumentUniqueCode, "Click on 'Doc. Unique Code.",
//				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
//				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
//				"Doc. Unique Code");

	}

	public void documentStatusChangeAproval() {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		switchToBodyFrame(driver);
		click2(myTaskOption_DocumentStatusChangeApproval, "Click on Document Status Change Approval",
				"Document Status Change Approval option should be clicked", "Document Status Change Approval option",
				"Document Tasks");
//		String uniquecode = Document_PreparationRequestFlow_0R1A_310.mainDocUniqueCode;
//			String uniquecode = "Dupixent_M86830-000";
		// ------------------------------------------------------------------
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddUniqueCode, "Click on Unique Code Option.",
				"<div><b>*</b> Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.", "Unique Code");
		TimeUtil.shortWait();
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.",
				documentStatusChangeUniqueCode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(valueDocumentUniqueCode, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		scrollToViewElement(radioButtonApproved);
		TimeUtil.mediumWait();
		click2(radioButtonApproved, "Click on Approved radio button.", "Approved radio button should be clicked",
				"Approved radio button is clicked", "Approved radio Button");
//		scrollToViewElement(linkAdd);
//		highLightEle(driver, linkAdd, "Add hyperlink", test);
//		click2(linkAdd, "Click on +Add button.", CommonStrings.ReturnAddbutton_AC.getValue(),
//				CommonStrings.ReturnAddbutton_AR.getValue(), "+Add hyperlink");
//		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
//				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
//		if (txtSearchBox.isDisplayed()) {
//			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
//					testData.get("return"),
//					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
//					"Remarks/Reasons", "Remarks/Reasons");
//		} else {
//			click(btnSearchIcon, "Search button");
//			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
//					testData.get("return"),
//					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
//					"Remarks/Reasons", "Remarks/Reasons");
//		}

//		click2(returnradiobutton, "Click on Return radio button.", CommonStrings.Returnbutton_AC.getValue(),
//				CommonStrings.Returnbutton_AR.getValue(), "Approve Radio button");
//		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
//				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");

		sendKeys(inputAreaRemarksReason, "Enter valid remarks/reasons textbox.", "Valsartan_M51245-000",
				"Enter valid remarks/reasons into and it should be displayed in a textbox.", "remarks/reasons",
				"Remarks/reasons textbox");
		scrollToViewElement(submitButtonUp);
		click2(submitButtonUp, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");

		TimeUtil.shortWait();
//		aproverUser = signedByUsername.getAttribute("value");
		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.confimation_Msg_DocumentStatusChangeApproved_AC.getValue(),
				CommonStrings.confimation_Msg_DocumentStatusChangeApproved_AR.getValue());

		TimeUtil.mediumWait();

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");
	}

}
