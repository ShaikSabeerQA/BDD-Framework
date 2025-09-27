package com.Automation.Pages.DocumentCorrection_Flow;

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

public class DocumentCorrection_documentPublish_Approval extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);
	String SkipThisFieldText = "null";
	WebElement Ele;
	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[1]")
	WebElement slectingSecondDoc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[6]/a")
	WebElement hyperLinkViewAssociate;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]/a")
	WebElement hyperLinkViewMain;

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
	WebElement btnClientSearch;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBoxClientSearch;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;

	@FindBy(id = "PreviewBtn")
	WebElement btnPreviewapproval;

	@FindBy(xpath = "(//label[contains(text(),'Approval-1 Assigned To')])[2]")
	WebElement lblApprovalAssignedToApp;

	@FindBy(xpath = "(//label[contains(text(),'Approval-1 Assigned To')])[2]/following-sibling::span")
	WebElement valApprovalAssignedToApp;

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

	@FindBy(xpath = "//a[@id='btnModal_DocumentPublish_Remarks']")
	WebElement linkAdd2;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement btnSearchIcon;

	@FindBy(xpath = "//span[@id='DocumentPublish_RemarksbtnClientSearch']")
	WebElement btnSearchIcon2;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	@FindBy(xpath = "//td[text()='No Data Available in Table']")
	WebElement nodataErrReturnscreen;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnCloseApproval;

	@FindBy(xpath = "//span[@id='DocumentPublish_Remarks_CloseBtn']")
	WebElement btnCloseApproval2;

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
	WebElement lblReturned2;

	// Returned radiobutton
	@FindBy(xpath = "//input[@data-ucode='Returned']")
	WebElement rdoReturned;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']/..")
	WebElement lblReIntiated;

	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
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

	// Dropped radio button
	@FindBy(xpath = "//input[@data-ucode='Dropped']")
	WebElement rdoDropped;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']/..")
	WebElement lblModified;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']")
	WebElement rdoModified;

	// Transferred label
	@FindBy(xpath = "//input[@data-ucode='Transferred']/..")
	WebElement lblTransferred;

	// Transferred radio button
	@FindBy(xpath = "//input[@data-ucode='Transferred']")
	WebElement rdoTransferred;

	// (As per client requirement & should be approved) label
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']/..")
	WebElement lblClientReqiAndApprove;

	// (As per client requirement & should be approved) radio button
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']")
	WebElement rdoClientReqiAndApprove;

	// (Some changes are required & should be returned) label
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']/..")
	WebElement lblChangesAndReturn;

	// (Some changes are required & should be returned) radio button
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']")
	WebElement rdoChangesAndReturn;

	// Init label
	@FindBy(xpath = "//input[@data-ucode='Init']/..")
	WebElement lblInit;

	// Init label radio button
	@FindBy(xpath = "//input[@data-ucode='Init']")
	WebElement rdoInit;

	// Done label
	@FindBy(xpath = "//input[@data-ucode='Done ']/..")
	WebElement lblDone;

	// Done label radio button
	@FindBy(xpath = "//input[@data-ucode='Done ']")
	WebElement rdoDone;

	// Initiate label
	@FindBy(xpath = "//input[@data-ucode='Initiate']/..")
	WebElement lblInitiate;

	// Initiate label radio button
	@FindBy(xpath = "//input[@data-ucode='Initiate']")
	WebElement rdoInitiate;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']/..")
	WebElement lblinactvated;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']")
	WebElement rdoinactvated;

	// Remarks cancel button
	@FindBy(id = "Remarks_cancelBtn")
	WebElement btnRemarksCancel;

	@FindBy(xpath = "//button[@id='DocumentPublish_Remarks_cancelBtn']")
	WebElement btnRemarksCancel2;

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	@FindBy(xpath = "//button[@id='DocumentPublish_Remarks_selectBtn']")
	WebElement btnAddRemarks2;

	// final submit button
	@FindBy(xpath = "//span[@class='field-validation-valid float-left']/following-sibling::button")
	WebElement finalSubmitApproval;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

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
	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtLikeDocTitle;

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;

	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement btnSubmitt;
	
	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;
	
	@FindBy(id = "cfnMsg_Message")
	WebElement labelconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;
	
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpRevision;

	@FindBy(xpath = "//span[text()='Document Publish']/..")
	WebElement titleHeading;

	@FindBy(xpath = "//th[contains(text(),'Unique Code')]")
	WebElement lblUniqCode;

	@FindBy(xpath = "//th[contains(text(),'Version Number')]")
	WebElement lblVersionNum;

	@FindBy(xpath = "//th[contains(text(),'Document Title')]")
	WebElement lblDocTitle2;

	@FindBy(xpath = "//th[contains(text(),'Version Type')]")
	WebElement lblVersionType;

	@FindBy(xpath = "//th[contains(text(),'Complete Audit Trails')]")
	WebElement lblCompltAuditTrails;

	@FindBy(xpath = "//th[contains(text(),'Complete Audit Trails')]/following-sibling::th")
	WebElement lblSelectall;

	@FindBy(xpath = "//th[contains(text(),'Target Date')]")
	WebElement lblTargetDate;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingRevision;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDone;

	public void DC_publishApproval(String docUniqCode, String docTitle,
			String approved) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");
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
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		switchToBodyFrame(driver);
		highLightEle(driver, lblMyTask, "lblMyTask", test);
		highLightEle(driver, lblDocTasks, "lblDocTasks", test);
		jsClick(lblDocTasks, "clicking Document task");
		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");
		click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
		waitForElementVisibile(txtBxSearchThisPage);
		
		String uniquecode = DocumentCorrection_DocPreparationRequestReg.mainDocUniqueCode;

		sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.", uniquecode,
				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
				"Unique Code ");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced search icon");
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced search icon");
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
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

		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocTitle, "Click on Doc. Title option.",
				"<div><b>*</b> Doc. Title option should be clicked."
						+ "<div><b>*</b> Like textbox should be displayed.</div>",
				"Doc. Title option." + "<div><b>*</b> Like textbox is displayed.", "Doc. Title option");
		highLightEle(driver, txtLikeDocTitle, "Textbox Document Title.", test);
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into the Like textbox.", docTitle,
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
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
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
//		String uniquecode = DocumentPreparationRequest_Approval.mainDocUniqueCode;
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		highLightEle(driver, selectingDocument, "selectingDocument", test);
		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>",
				"Record appeared based on search criteria");
		highLightEle(driver, titleHeading, "titleHeading", test);
		highLightEle(driver, lblUniqCode, "lblUniqCode", test);
		highLightEle(driver, lblDocTitle2, "lblDocTitle2", test);
		highLightEle(driver, lblVersionNum, "lblVersionNum", test);
		highLightEle(driver, lblVersionType, "lblVersionType", test);
		highLightEle(driver, lblTargetDate, "lblTargetDate", test);
		highLightEle(driver, lblCompltAuditTrails, "lblCompltAuditTrails", test);
		highLightEle(driver, lblSelectall, "Select All", test);
		highLightEle(driver, selectingDocument, "selectingDocument", test);
		highLightEle(driver, slectingSecondDoc, "Associatedocument", test);
		highLightEle(driver, lblDecision, "lblDecision", test);
		highLightEle(driver, rdoApprove, "rdoApprove", test);
		highLightEle(driver, rdoReturn, "rdoReturn", test);
		click2(rdoApprove, "Click on Approve Radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, lblReasonsOrRemarks, "lblReasonsOrRemarks", test);
		highLightEle(driver, txtResonsOrRemarks, "txtResonsOrRemarks", test);
		highLightEle(driver, linkAdd, "linkAdd", test);
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		highLightEle(driver, lblStandReasonsOrRemarks, "lblStandReasonsOrRemarks", test);
		highLightEle(driver, btnSearchIcon, "btnSearchIcon", test);
		highLightEle(driver, btnCloseApproval, "btnCloseApproval", test);
		highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "lblResonsOrRemarksStandReasonsOrRemarks", test);
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		TimeUtil.shortWait();
		sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
				ConfigsReader.getPropValue("approved"),
				"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
				"Remarks/Reasons", "Remarks/Reasons");
		highLightEle(driver, lblapproved, "rdoApproved", test);
		click2(rdoApproved, "Click on Approve radio button.",

				CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
				"Approve Radio button");
		highLightEle(driver, btnRemarksCancel, "btnRemarksCancel", test);
		highLightEle(driver, btnAddRemarks, "btnAddRemarks", test);
		click2(btnAddRemarks, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
				+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>"
				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");
		highLightEle(driver, btnSubmitt, "btnSubmitt", test);
		click2(btnSubmitt, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(labelconfirmation, Confirmationtext);

		highLightEle(driver, buttonDonePopUpRevision, "Done button", test);

		click2(buttonDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");

	}

}
