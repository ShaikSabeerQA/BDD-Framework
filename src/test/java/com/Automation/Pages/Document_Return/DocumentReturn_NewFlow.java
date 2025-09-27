package com.Automation.Pages.Document_Return;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.PreparationRequest_Flows.DocumentPreparationRequest_Approval;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class DocumentReturn_NewFlow extends ActionEngine {

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[2]")
	WebElement selectingDoc2;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]")
	WebElement selectingDocument;

	@FindBy(id = "DMS_Document Manager_Transactions_MENU0109")
	WebElement documentReturnMenu;

	@FindBy(xpath = "//span[text()='Document Return']/parent::span")
	WebElement pageTitledocumentReturn;

	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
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

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--below']/descendant::ul/child::li[text()='Document Unique Code']")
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

//	@FindBy(xpath = "//div[@id='SrhDiv2' and contains(text(),'Like')]")
//	WebElement docPrepReqLiketxtBox2;

	@FindBy(id = "SrhDescription")
	WebElement docTitleTextBox;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement applyButtonAtSearchingDocument;

//-----------------------Main page------------	

	@FindBy(xpath = "//span[text()=' Document Return ']/parent::div/parent::div")
	WebElement mainPageHeading;

	@FindBy(xpath = "//label[@for='DMSDocReturn_RetDocCode']")
	WebElement labelUniqueCode;

	@FindBy(xpath = "//label[@for='DMSDocReturn_RetDocCode']/following-sibling::input")
	WebElement valueUniqueCode;

	@FindBy(xpath = "//label[@for='DMSDocReturn_DocUniqueCode']")
	WebElement labelDocumentUniqueCode;

	@FindBy(xpath = "//label[@for='DMSDocReturn_DocUniqueCode']/following-sibling::div/child::label")
	WebElement valueDocumentUniqueCode;

	@FindBy(xpath = "//label[@for='DMSDocReturn_Title']")
	WebElement labelDocumentTitle;

	@FindBy(xpath = "//label[@for='DMSDocReturn_Title']/following-sibling::div/child::label")
	WebElement valueDocumentTitle;

	@FindBy(xpath = "//label[@for='DMSDocReturn_RetDocDesc']")
	WebElement labelReasons;

	@FindBy(xpath = "//label[@for='DMSDocReturn_RetDocDesc']/following-sibling::div/child::textarea")
	WebElement textBoxReasons;

	@FindBy(xpath = "//input[@id='DMSDocReturn_MultiDocsBaseId']/preceding-sibling::button[1]")
	WebElement btnViewExisting;

	@FindBy(xpath = "//input[@id='DMSDocReturn_MultiDocsBaseId']/preceding-sibling::button[2]")
	WebElement btnSubmit;

//-----------view existing page-----------------

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement crossButton;

	@FindBy(xpath = "//span[@class='popup-close-button iframe-popup-close-button']")
	WebElement crossButton2;

//--------------Audit trails menu-------

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docManagerAuditTrails;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0109")
	WebElement documentReturnAuditTrails;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement mainHeadingAt;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement btnCrossAuditTrails;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;

	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]")
	WebElement labelUniquecode;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]/following-sibling::span")
	WebElement valueUniqueCodeAT;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[2]")
	WebElement labelDocUniquecode;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[2]/following-sibling::span")
	WebElement valueDocUniqueCodeAT;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement labelDocumentTitleAT;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valueDocumentTitleAT;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]")
	WebElement labelreasonsAt;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]/following-sibling::span")
	WebElement valuereasonsAt;

	@FindBy(xpath = "//h6[contains(text(),'Final Status :')]")
	WebElement lblFinalStatus;

	@FindBy(xpath = "//span[contains(text(),'Events')]")
	WebElement lblEventsAuditTrails;

	@FindBy(xpath = "//div[@id='approve-status']/span[1]")
	WebElement approveStatus1;

	@FindBy(xpath = "//div[@id='approve-status']/span[2]")
	WebElement approveStatus2;

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']")
	WebElement lblInitiated; // Iniiation label

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[1]")
	WebElement initiated_By; // Initiator Skumar 5

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[2]")
	WebElement initiation_Date; // Initiation Time

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblinitiationRemarks;

	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[3]")
	WebElement initiationRemarks;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement lblDocTasks;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddAppDocUniqCode;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	public void documentReturnFlow(HashMap<String, String> testData) {

//		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("InitiatorId_YD"), ConfigsReader.getPropValue("Initiatorpwd_YD"));
//			plantSelection.plant1();
//		} else {
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company").trim(),
//					ConfigsReader.getPropValue("InitiatorId1_320_YD"),
//					ConfigsReader.getPropValue("Initiatorpwd1_320_YD"));
//			plantSelection.plant1_320();
//		}

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("InitiatorID"), ConfigsReader.getPropValue("InitiatorPWD"));

		plantSelection.plant1();

		TimeUtil.mediumWait();

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.",

				"<div><b>*</b> Document Manager  Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.",

				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");

		String uniquecode = DocumentPreparationRequest_Approval.initMainDocUniqueCode;

		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");

		switchToBodyFrame(driver);

		waitForElementVisibile(lblMyTask);

		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");

		click2(ddSearchBy, "Click Search By Dropdown.",
				CommonStrings.searchByDropdown_AR.getValue()
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between "
						+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");

		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.",
				CommonStrings.ApplyButton_AC.getValue()
						+ "<div><b>*</b> Status of the displayed Record should be 'Under Publish Initiation'.",
				CommonStrings.ApplyButton_AR.getValue()
						+ "<div><b>*</b> Status of the displayed Record is 'Under Publish Initiation'.",
				"Apply button");

		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		Docsloginpage.docsiqlogout();

//		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
//			TimeUtil.longwait();
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
//					ConfigsReader.getPropValue("ApproverId_YD"), ConfigsReader.getPropValue("Approverpwd_YD"));
//			plantSelection.plant1();
//		} else {
//			TimeUtil.longwait();
//			Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
//					ConfigsReader.getPropValue("ApproverId_320_YD"), ConfigsReader.getPropValue("Approverpwd_320_YD"));
//			plantSelection.plant1_320();
//		}

		TimeUtil.longwait();

		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("310Company"),
				ConfigsReader.getPropValue("ApproverID"), ConfigsReader.getPropValue("ApproverPWD"));

		plantSelection.plant1();

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager  Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.",

				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Return menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Return menu is displayed.</div>",
				"Transactions Menu");

		click2(documentReturnMenu, "Click on Document Return menu.",
				"<div><b>*</b> Document Return menu should be clicked."
						+ "<div><b>*</b> Document Return Document List screen should be displayed.",
				"Document Return menu.</div>" + "<div><b>*</b> Document Return Document List screen is displayed.",
				"Document Return menu");

		switchToBodyFrame(driver);

		click2(docsearchByDD, "Click Search By Dropdown.",
				CommonStrings.searchByDropdown_AR.getValue()
						+ "<div><b>*</b> Top 250 Records, Document Unique Code, Document Title and Initiated Between "
						+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>* </b>Top 250 Records,  Document Unique Code, Document Title and Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");

		click2(ddDocumentUniqueCode, "Click on Document unique Code option.",
				"<div><b>*</b> Document unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Document unique Code textbox should be displayed.</div>",
				"Document unique Code option.</div> "
						+ "<div><b>*</b> Document unique Code textbox is displayed.</div>",
				"Document unique Code option");

		sendKeys(docPrepReqLiketxtBox, "Enter valid Document Unique code into textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(selectingDoc, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Return Registration Initiation screen should be "
						+ "displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Return Registration Initiation screen is displayed.</div>",
				"Record appeared based on search criteria");

		sendKeys(textBoxReasons, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Entered data should be displayed in the Reason(s) textbox.", "Reason(s)", "Reason(s)");

		click2(btnViewExisting, "Click on View Existing button.",
				"<div><b>*</b> View Existing button should be clicked."
						+ "<div><b>*</b> Document Return screen should be displayed.</div>",
				"View Existing button.</div>" + "<div><b>*</b> Document Return screen is displayed.</div>",
				"View Existing button");

		TimeUtil.shortWait();

		driver.switchTo().frame(0);

		String selectingDocument = selectingDoc.getText();

		click2(docsearchByDD, "Click Search By Dropdown.",
				CommonStrings.searchByDropdown_AR.getValue()
						+ "<div><b>*</b> Top 250 Records, Document Unique Code, Document Title and Initiated Between "
						+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>* </b>Top 250 Records,  Document Unique Code, Document Title and Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");

		click2(ddDocumentUniqueCode, "Click on Document unique Code option.",
				"<div><b>*</b> Document unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Document unique Code textbox should be displayed.</div>",
				"Document unique Code option.</div> "
						+ "<div><b>*</b> Document unique Code textbox is displayed.</div>",
				"Document unique Code option");

		sendKeys(docPrepReqLiketxtBox, "Enter valid Document Unique code into textbox.", selectingDocument,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(selectingDoc, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Return-Particulars window should be " + "displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Return-Particulars window is displayed.</div>",
				"Record appeared based on search criteria");

		TimeUtil.mediumWait();

		click2(crossButton2, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Document Return Registration Initiation screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Document Return Registration Initiation screen is displayed.</div>",
				"Close icon");

		switchToDefaultContent(driver);

		switchToBodyFrame(driver);

		TimeUtil.shortWait();

		click2(btnSubmit, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");

		TimeUtil.mediumWait();

//		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
//			E_sign.e_Sign(ConfigsReader.getPropValue("Approverpwd_YD"),
//					"<div><b>*</b> Document Return Registration Initiated Unique Code:{Unique Code} should"
//							+ " be displayed as confirmation message.</div>",
//					"<div><b>*</b> Document Return Registration Initiated Unique Code:{Unique Code}"
//							+ " is displayed as confirmation message.</div>");
//		} else {
//			E_sign.e_Sign(ConfigsReader.getPropValue("Approverpwd_320_YD"),
//					"<div><b>*</b> Document Return Registration Initiated Unique Code:{Unique Code} should"
//							+ " be displayed as confirmation message.</div>",
//					"<div><b>*</b> Document Return Registration Initiated Unique Code:{Unique Code}"
//							+ " is displayed as confirmation message.</div>");
//		}

		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				"<div><b>*</b> Document Return Registration Initiated Unique Code:{Unique Code} should"
						+ " be displayed as confirmation message.</div>",
				"<div><b>*</b> Document Return Registration Initiated Unique Code:{Unique Code}"
						+ " is displayed as confirmation message.</div>");

		TimeUtil.mediumWait();

		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Return Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Return Document List screen is displayed.</div>",

				"Done button");

		TimeUtil.mediumWait();

		switchToDefaultContent(driver);

//--------------------Audit trails-----------------------------------
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager  Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Audit Trails should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Audit Trails is displayed.</div>",

				"Document Manager Menu");

		click2(docManagerAuditTrails, "Click on Audit Trails Menu.",
				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Return menu should be displayed.",
				"Audit Trails Menu." + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Return menu is displayed.",
				"Audit Trails Menu");

		scrollToViewElement(documentReturnAuditTrails);

		click2(documentReturnAuditTrails, "Click on Document Return menu.",
				"<div><b>*</b> Document Return menu should be clicked.</div>"
						+ "<div><b>*</b> Document Return Audit Trails menu should be clicked.</div>",
				"Document Return menu.</div>" + "<div><b>*</b> Document Return Audit Trails menu is clicked.</div>",
				"Document Return menu");

		switchToBodyFrame(driver);

		click2(docsearchByDD, "Click Search By Dropdown.",
				CommonStrings.searchByDropdown_AR.getValue()
						+ "<div><b>*</b> Top 250 Records, Document Unique Code, Document Title and Initiated Between "
						+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>* </b>Top 250 Records,  Document Unique Code, Document Title and Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");

		click2(ddDocumentUniqueCode, "Click on Document unique Code option.",
				"<div><b>*</b> Document unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Document unique Code textbox should be displayed.</div>",
				"Document unique Code option.</div> "
						+ "<div><b>*</b> Document unique Code textbox is displayed.</div>",
				"Document unique Code option");

		String UCodeAuditTrails = uniquecode + "-RC1";

		sendKeys(docPrepReqLiketxtBox, "Enter valid Document Unique code into textbox.", UCodeAuditTrails,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(selectingDoc, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Return-Audit Trails window should be "
						+ "displayed with all the details.</div>"
						+ "<div><b>*</b> All the details should be verified.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Return-Audit Trails window is displayed with all the details.</div>",
				"Record appeared based on search criteria");

		driver.switchTo().frame(0);

		scrollToViewElement(lblFinalStatus);

		scrollToViewElement(approveStatus1);

		scrollToViewElement(btnCrossAuditTrails);

		click2(btnCrossAuditTrails, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Document Return Audit Trails screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Document Return Audit Trails screen is displayed.</div>", "Close icon");

		switchToDefaultContent(driver);

		switchToBodyFrame(driver);
	}
}
