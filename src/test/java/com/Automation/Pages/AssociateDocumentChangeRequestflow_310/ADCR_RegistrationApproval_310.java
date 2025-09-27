package com.Automation.Pages.AssociateDocumentChangeRequestflow_310;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class ADCR_RegistrationApproval_310 extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);
	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = LocatorsRepository.selectingSecondDoc)
	WebElement selectingSecondDocument;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	@FindBy(xpath = "//span[text()='Associated Document Change Request Approval']")
	WebElement lblAssociatedDcoumentChangeRequest;

	@FindBy(xpath = "//span[text()='Associated Document Change Request']/parent::span")
	WebElement lblAssociatedDcoumentChangeRequestApprovalTask;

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

	@FindBy(xpath = "//th[text()='Doc. Unique Code']")
	WebElement lblDocUniquecode;

	@FindBy(xpath = "//th[text()='Doc. Title']")
	WebElement lblDoctitle;

	@FindBy(xpath = "//th[text()='Doc Type']")
	WebElement lblDocType;

	@FindBy(xpath = "//th[text()='Stage']")
	WebElement lblStage;

	@FindBy(xpath = "//th[text()='Status']")
	WebElement lblStatus;

	/*
	 * // Document preparation request-->search by-->arrow
	 *
	 * @FindBy(id = "select2-SearchType-container") WebElement docsearchByDD;
	 *
	 * //
	 */

	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddPreparationRequestInitiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddTopRec;

	@FindBy(xpath = "//td[contains(text(),'Yam_MainDoc')]")
	WebElement searchByTopRec;

	@FindBy(xpath = "//li[text()='Unique Code']")
	WebElement ddDocsearchByUcode;

	@FindBy(id = "SrhUniqueCode")
	WebElement docPrepReqLiketxtBox;

	@FindBy(xpath = "//div[@id='SrhDiv2' and contains(text(),'Like')]")
	WebElement docPrepReqLiketxtBox2;

	@FindBy(id = "SrhDescription")
	WebElement docLikeTextBox;

	@FindBy(id = "displayBtn")
	WebElement docPrepReqApplyBtn;

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement lblAssociateDocumentChangeRequestRegistration;

	@FindBy(xpath = "//button[@id='btnSubmit_1']/following-sibling::button")
	WebElement lblviewexistinghyperlink;

	@FindBy(xpath = "//label[text()='Unique Code']")
	WebElement lbluniquecode;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lblDocumentUniquecode;

	@FindBy(xpath = "//label[text()='Document Unique Code']/following-sibling::div")
	WebElement valDocumentUniquecode;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lbldocumentTitle;

	@FindBy(id = "select2-SearchType-result-b0t3-2")
	WebElement doctitlelabel;

	@FindBy(id = "SrhDescription")
	WebElement doctitletextbox;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::div")
	WebElement valdocumentTitle;

	@FindBy(xpath = "//th[contains(text(),'Unique Code')]")
	WebElement lblassdocUniquecode;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td")
	WebElement valuniquecode;

	@FindBy(xpath = "//th[contains(text(),'Reason(s)')]")
	WebElement lblreasons;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[2]")
	WebElement valreasons;

	@FindBy(xpath = "//th[contains(text(),'Initiated By')]")
	WebElement lblinitiatedby;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[3]")
	WebElement valinitiatedby;

	@FindBy(xpath = "//th[contains(text(),'Initiated On')]")
	WebElement lblinitiatedon;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[4]")
	WebElement valinitiatedon;

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement lblAssociatedDocumentChangeRequestRegistrationApproval;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]")
	WebElement lblRevisionno;

	@FindBy(xpath = "//span[contains(text(),'0 -  Registration')]")
	WebElement lblRegistration;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]")
	WebElement lblUniquecode;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]/following-sibling::span")
	WebElement valUniquecode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lbldocumentuniquecode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valdocumentuniquecode;

	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[1]")
	WebElement lbldocumenttitle;

	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[1]//following-sibling::span")
	WebElement valdocumenttitle;

	@FindBy(xpath = "(//label[contains(text(),'Document Version Type')])[1]")
	WebElement lbldocumenttypeversion;

	@FindBy(xpath = "(//label[contains(text(),'Document Version Type')])[1]/following-sibling::span")
	WebElement valdocumenttyepversion;

	@FindBy(xpath = "(//label[contains(text(),'Reason(s)')])[1]")
	WebElement lblreason;

	@FindBy(xpath = "(//label[contains(text(),'Reason(s)')])[1]/following-sibling::span")
	WebElement valreason;

	@FindBy(xpath = "//h6[@id='status_heading-1']")
	WebElement finalstatus;

	@FindBy(xpath = "//span[@id='caliber-sub-title-2']")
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
	@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea")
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

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement approvedradiobutton;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnClose;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement lblResonsOrRemarksStandReasonsOrRemarks;

	// label modify
	@FindBy(xpath = "//input[@data-ucode='modify']/..")
	WebElement lblmodify;

	// modify radio button
	@FindBy(xpath = "//input[@data-ucode='modify']")
	WebElement rdoModify;

	// initiated label
	@FindBy(xpath = "//input[@data-ucode='Initiated']/..")
	WebElement lblInitiatedAdd;

	// initiated radiobutton
	@FindBy(xpath = "//input[@data-ucode='Initiated']")
	WebElement rdoInitiated;

	// Returned label
	@FindBy(xpath = "//input[@data-ucode='Returned']/..")
	WebElement lblReturned;

	// Returned radiobutton
	@FindBy(xpath = "//input[@data-ucode='Returned']")
	WebElement rdoReturned;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement lblReIntiated;

	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']/..")
	WebElement rdoReIntiated;

	// Approved label
	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement lblapproved;

	// Approved radio button
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement rdoApproved;

	// Dropped label
	@FindBy(xpath = "//input[@data-ucode='Dropped']/..")
	WebElement lblDropped;

	@FindBy(xpath = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:']")
	WebElement lblApproveStatusReviAt1;

	@FindBy(xpath = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Completed:']")
	WebElement lblApproveStatusReviAt2;

	@FindBy(id = "Remarks_cancelBtn")
	WebElement btnRemarksCancel;

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement btnsubmit;

	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement labelapproved;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = "//h1[@id='cfnMsg_Message']/following-sibling::span")
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDone;

	// ...................// Audit Trails
	// //...................................................................................

	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0102']")
	WebElement associatedocumentchangerequestmenu;

	@FindBy(xpath = "//span[text()='Associated Document Change Request']/parent::span[@id='pageTitle']")
	WebElement associatedocumentchangerequestaudittarils;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement adcraudittrailsclosebutton;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main']/child::span)[1]")
	WebElement adcraudittrailsrevisionnumber;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main']/child::span)[2]")
	WebElement adcraudittrailsregistrationnumber;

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

	@FindBy(xpath = "//div[@id='approve-status']/child::span[1]")
	WebElement noofapprovalrequiredlabel;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[2]")
	WebElement noofapprovalcompletedlabel;

	@FindBy(xpath = "//tbody/tr[@class='clickRow odd']/child::td[1]")
	WebElement uniquecodevalue;

	@FindBy(xpath = "//tbody/tr[@class='clickRow odd']/child::td[2]")
	WebElement reasonsvalue;

	@FindBy(xpath = "//tbody/tr[@class='clickRow odd']/child::td[3]")
	WebElement initiatedbyvalue;

	@FindBy(xpath = "//tbody/tr[@class='clickRow odd']/child::td[4]")
	WebElement initiatedonvalue;

	public void associateDocumentChangeRequestApproval(HashMap<String, String> testData) {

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

		click4(lblAssociatedDcoumentChangeRequest,
				"<div><b>*</b> Associated Document Change Request Approval Tasks screen should be displayed.</div>",
				"<div><b>*</b> Associated Document Change Request Approval Tasks screen is displayed.</div>",
				"Associated Document Change Request Approval");

		String uniquecode = ADCR_RegistrationInitiation_310.mainDocUniqueCode;

		click2(docsearchByDD, "Click on Search By Dropdown.", CommonStrings.ADCRApprovalsearchByDropdown_AC.getValue(),
				CommonStrings.ADCRApprovalsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click4(ddDocsearchByUcode, "<div><b>*</b> Unique Code textbox should be displayed.</div>",
				"<div><b>*</b> Unique Code textbox is displayed.", "Unique Code option");

		sendKeys(docPrepReqLiketxtBox, "Enter valid Unique Code into 'Unique Code' textbox.", uniquecode,
				"Unique Code should be entered into 'Unique Code' textbox and it should be displayed in a textbox.",
				"Unique Code.", "Unique Code textbox");

		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(valuniquecode,
				"<div><b>*</b> Associated Document Change Request Registration Approval screen should be displayed.</div>",
				"<div><b>*</b> Associated Document Change Request Registration Approval screen is displayed.</div>",
				"Unique Code value");

		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", lbldocumenttitle);

		TimeUtil.shortWait();

		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("arguments[0].scrollIntoView();", lblDecision);

		click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");

		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");

		click2(btnSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(txtSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.", testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");

		click2(btnAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Associated Document Change Request Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Associated Document Change Request Registration Approval screen is displayed.</div>",
				"Add button");

		click2(btnsubmit, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Associated Document Change Request Registration Approved Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Associated Document Change Request Registration Apprpved Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Associated Document Change Request Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Associated Document Change Request Approval Tasks screen is displayed.</div>",
				"Done button");

	}

//...........................................// Audit Trails //..............................................................................

	public void ADCR_Audit_Trails() {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagerAuditTrailsmenu_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrailsmenu_AR.getValue(), "document Manager Menu");
		js.executeScript("arguments[0].scrollIntoView();", auditTrails);

		click4(auditTrails,
				"<div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Associated Document Change Request Menu should be available.</div>",
				"Audit Trails Menu.</div><div><b>*</b> List of Menus is displayed.</div><div><b>*</b> Associated Document Change Request Menu is available.</div>",
				"Audit Trails Menu");
		scrollToViewElement(associatedocumentchangerequestmenu);
		click4(associatedocumentchangerequestmenu,
				"<div><b>*</b> Associated Document Change Request Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Associated Document Change Request Audit Trails screen is displayed.</div>",
				"Associated Document Change Request Menu");
		switchToBodyFrame(driver);

		String uniquecode = ADCR_RegistrationInitiation_310.mainDocUniqueCode;

		click2(docsearchByDD, "Click on Search By Dropdown.", CommonStrings.ADCRApprovalsearchByDropdown_AC.getValue(),
				CommonStrings.ADCRApprovalsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click4(ddDocsearchByUcode, "<div><b>*</b> Unique Code textbox should be displayed.</div>",
				"<div><b>*</b> Unique Code textbox is displayed.", "Unique Code option");

		sendKeys(docPrepReqLiketxtBox, "Enter valid Unique Code into 'Unique Code' textbox.", uniquecode,
				"Unique Code should be entered into 'Unique Code' textbox and it should be displayed in a textbox.",
				"Unique Code", "Unique Code textbox");

		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");


		click4(uniquecodevalue,
				"<div><b>*</b> Associated Document Change Request - Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Associated Document Change Request - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Unique Code value");
		driver.switchTo().frame(0);

		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", lbldocumenttitle);

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollIntoView();", approvedlabel);

		js.executeScript("arguments[0].scrollIntoView();", adcraudittrailsclosebutton);

		click2(adcraudittrailsclosebutton, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Associated Document Change Request Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Associated Document Change Request Audit Trails screen is displayed.</div>",
				"Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

	}

}
