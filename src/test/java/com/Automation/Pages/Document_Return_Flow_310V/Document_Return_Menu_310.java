package com.Automation.Pages.Document_Return_Flow_310V;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class Document_Return_Menu_310 extends ActionEngine {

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
	
	@FindBy(xpath = "//label[text()='Existing Document']/parent::div/div/child::a")
	WebElement Existingdocumenthyperlink;

	@FindBy(xpath = "/html/body/form/div[1]/div/div/div[1]/span")
	WebElement Viewedit_closebutton;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr/child::td/a[text()='View/Comment']")
	WebElement view_comment;

	@FindBy(xpath = "//div[@id='ReviewCommentModal']/../div//span[@id='PreviewCloseBtn']")
	WebElement view_comment_close;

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

//		@FindBy(xpath = "//div[@id='SrhDiv2' and contains(text(),'Like')]")
//		WebElement docPrepReqLiketxtBox2;

	@FindBy(id = "SrhDescription")
	WebElement docTitleTextBox;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement applyButtonAtSearchingDocument;

	// -----------------------Main page------------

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
	// final sublit
	@FindBy(id = "btnSubmitTmp")
	WebElement btnSubmitMainDocument;

	@FindBy(xpath = "//button[@id='DPTAlertOkBtn1']")
	WebElement reviewerOKButtonPopUp;

	// -----------view existing page-----------------

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement crossButton;

	@FindBy(xpath = "//span[@class='popup-close-button iframe-popup-close-button']")
	WebElement crossButton2;

	@FindBy(xpath = "//textarea[@id='DMSDocReturn_RetDocDesc']")
	WebElement textbox_Reasons;

	// --------------Audit trails menu-------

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
	@FindBy(xpath = LocatorsRepository.selectingSecondDoc)
	WebElement selectingSecondDocument;
	// drop down by Doc. Unique Code
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddAppDocUniqCode;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	// final Submit
	@FindBy(xpath = "//button[@class='caliber-button-primary d-none']/preceding-sibling::input[1]")
	WebElement btnFinalSubmit;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	// Add Hyper Link
	@FindBy(id = "btnModal_Preparation_Remarks")
	WebElement linkAddReturnremarks;

	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement rdoReIntiated;
	// Remarks ADD button
	@FindBy(id = "Preparation_Remarks_selectBtn")
	WebElement returnbtnAddRemarks;

	@FindBy(xpath = "//label[@for = 'Preparation_Remarks']/following-sibling::textarea")
	WebElement Remarks;

//
	public void DocumentReturnMenuFlow_310(HashMap<String, String> testData) {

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
		sendKeys(docPrepReqLiketxtBox, "Enter valid Document Unique code into textbox.", uniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(selectingDoc, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Return Registration Initiation screen should be "
						+ "displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Return Registration Initiation screen is displayed.</div>",
				"Record appeared based on search criteria");

		sendKeys(textBoxReasons, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Entered data should be displayed in the Reason(s) textbox.", "Reason(s)", "Reason(s)");
		click2(btnSubmit, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
				CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		TimeUtil.mediumWait();
		HighlightUniqueCode(confirmationHeadingApproval, confirmationTextApproval, btnDonePopUpApproval);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Return Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Return Document List screen is displayed.</div>",

				"Done button");

	}
	// ============ Preparation Return Re-Initiation ==================//

	public void Document_Preparation_Registration_Return_ReInitaition_310(HashMap<String, String> testData)
			throws Throwable

	{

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
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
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
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		TimeUtil.shortWait();
		click2(selectingDocument, "Click on Main Document.", "<div><b>*</b> Main Document should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Main Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Main Document");

		TimeUtil.mediumWait();

		scrollToViewElement(Existingdocumenthyperlink);
		click4(Existingdocumenthyperlink,
				"<div><b>*</b> Existing Document hyperlink should be clicked.</div><div><b>*</b> Existing document preview should be displayed.</div>",
				"<div><b>*</b> Existing Document hyperlink is clicked.</div><div><b>*</b> Existing document preview is displayed.</div></div>",
				"Existingdocumenthyperlink");
		TimeUtil.mediumWait();
		click4(Viewedit_closebutton,
				"<div><b>*</b> Preview Close icon should be clicked.</div><div><b>*</b> Document Preparation Registration Re-initiation screen should be displayed.</div>",
				"<div><b>*</b> Preview Close icon is clicked.</div><div><b>*</b> Document Preparation Registration Re-initiation screen is displayed.</div>",
				"Preview Close Icon.");
		TimeUtil.shortWait();

		click2(linkAddReturnremarks, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");

		click2(rdoReIntiated, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");

		click2(returnbtnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");

		sendKeys(Remarks, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Entered data should be displayed in the Reason(s) textbox.", "Reason(s)", "Reason(s)");

		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		try {
			if (reviewerOKButtonPopUp.isDisplayed()) {
				click2(reviewerOKButtonPopUp, "Reviewer OK Button Pop-Up.",
						"<div><b>*</b> Reviewer OK Button Pop-Up should be clicked."
								+ "<div><b>*</b> Esign window should be displayed.",
						"Reviewer OK Button Pop-Up.", "Reviewer OK Button Pop-Up.");
			}
		} catch (Exception e) {
			System.out.println("Alert Not Present");
		}
		TimeUtil.shortWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		click2(selectingSecondDocument, "Click on Associate Document.",
				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Associate Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Associate Document");
		TimeUtil.shortWait();
		scrollToViewElement(Existingdocumenthyperlink);
		click4(Existingdocumenthyperlink,
				"<div><b>*</b> Existing Document hyperlink should be clicked.</div><div><b>*</b> Existing document preview should be displayed.</div>",
				"<div><b>*</b> Existing Document hyperlink is clicked.</div><div><b>*</b> Existing document preview is displayed.</div></div>",
				"Existingdocumenthyperlink");
		TimeUtil.mediumWait();
		click4(Viewedit_closebutton,
				"<div><b>*</b> Preview Close icon should be clicked.</div><div><b>*</b> Document Preparation Registration Re-initiation screen should be displayed.</div>",
				"<div><b>*</b> Preview Close icon is clicked.</div><div><b>*</b> Document Preparation Registration Re-initiation screen is displayed.</div>",
				"Preview Close Icon.");
		TimeUtil.shortWait();
		scrollToViewElement(Remarks);
		click2(linkAddReturnremarks, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		click2(rdoReIntiated, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		click2(returnbtnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
		sendKeys(Remarks, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Entered data should be displayed in the Reason(s) textbox.", "Reason(s)", "Reason(s)");

		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		try {
			if (reviewerOKButtonPopUp.isDisplayed()) {
				click2(reviewerOKButtonPopUp, "Reviewer OK Button Pop-Up.",
						"<div><b>*</b> Reviewer OK Button Pop-Up should be clicked."
								+ "<div><b>*</b> Esign window should be displayed.",
						"Reviewer OK Button Pop-Up.", "Reviewer OK Button Pop-Up.");
			}
		} catch (Exception e) {
			System.out.println("Alert Not Present");
		}
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
				CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		TimeUtil.mediumWait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
				CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
				"Done button");
	}

}
