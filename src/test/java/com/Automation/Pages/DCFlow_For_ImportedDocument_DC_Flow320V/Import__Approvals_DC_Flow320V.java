package com.Automation.Pages.DCFlow_For_ImportedDocument_DC_Flow320V;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;

public class Import__Approvals_DC_Flow320V extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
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
	WebElement labelMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement labelDocTasks;

	@FindBy(xpath = "//span[text()='Import Approval']")
	WebElement importapprovallabel;

	@FindBy(xpath = "//span[text()='Import']/parent::span")
	WebElement improtapprovaltaskslabel;

	@FindBy(xpath = "//span[text()='Import']/parent::div")
	WebElement label320improtapprovaltasks;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement dropdowndSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdowndAppTopRecords;

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement dropdowndAppDocUniqCode;

	// drop down by Doc. Title
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement dropdownAppDocTitle;

	// drop down by Initiated Between
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropdownAppInitiatedBetween;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textboxuniqCode;// Document Unique Code

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement textLikeDocTitle;

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//div[@id='FromDate_dateRangeSelector']/../preceding-sibling::div[1]/input")
	WebElement txtLike;

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(id = "btnTtlRcrds")
	WebElement TotalRecordbutton;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement totalRecordCountMessage;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement buttonRecordsCountClose;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement textboxRecordPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement textboxPageNo;

	@FindBy(id = "btnClientSearch")
	WebElement clientsearchbutton;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement textboxSearchThisPage;

	@FindBy(id = "btnAdvSearch")
	WebElement AdvancedSearchbutton;

	@FindBy(id = "btnClientSearch")
	WebElement Searchbutton;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement documentUiquecodelabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[1]")
	WebElement documentUiquecodevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement versionnumebrlabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[2]")
	WebElement versionnumebrvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement documentTitlelabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[3]")
	WebElement documentTitlevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement initiatedBylabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[4]")
	WebElement initiatedByvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[5]")
	WebElement initiatedonlabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[5]")
	WebElement initiatedonvalue;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement importregistrationapprovallabel;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement revisionolabel;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/following-sibling::span")
	WebElement registrationlabel;

	@FindBy(xpath = "//label[contains(text(),'Document Category')]")
	WebElement documentcategorylabel;

	@FindBy(xpath = "//label[contains(text(),'Document Category')]/following-sibling::span")
	WebElement documentcategoryvalue;

	@FindBy(xpath = "//div[@id='grid-grp']/child::label")
	WebElement repositorysectiondocumenttypelabel;

	@FindBy(xpath = "//div[@id='grid-grp']/child::span")
	WebElement repositorysectiondocumenttypevalue;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]")
	WebElement labelmaindocument;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]/following-sibling::span")
	WebElement valuemaindocument;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement documentuniquecodelabel;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement documentuniquecodevalue;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement documenttitlelabel;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement documenttitlevalue;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]")
	WebElement referencecodelabel;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]/following-sibling::span")
	WebElement referencecodevalue;

	@FindBy(xpath = "//label[contains(text(),'Previous Document Number')]")
	WebElement previousdocumentnumberlabel;

	@FindBy(xpath = "//label[contains(text(),'Previous Document Number')]/following-sibling::span")
	WebElement previousdocumentnumbervalue;

	@FindBy(xpath = "//label[contains(text(),'Existing Document')]")
	WebElement existingdocumentlabel;

	@FindBy(xpath = "//label[contains(text(),'Existing Document')]/following-sibling::span/a[text()='View']")
	WebElement existingdocumentviewhyperlink;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[1]")
	WebElement documentlistlabel;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td/a")
	WebElement maindocumenthyperlink;

	@FindBy(xpath = "//div[@style='height:520px']/preceding-sibling::div/span[@id='PreviewCloseBtn']")
	WebElement btnCloseExternalDocAuditTrails;

	@FindBy(xpath = "//label[contains(text(),'Source Document')]")
	WebElement sourcedocumentlabel;

	@FindBy(xpath = "//button[@id='sourcedownloadBtn']")
	WebElement sourcedocumentdownloadhyperlink;

	@FindBy(xpath = "//label[contains(text(),'Import WorkFlow')]")
	WebElement importworkflowlabel;

	@FindBy(xpath = "//button[@id='ImportWorkFlowDetBtn']")
	WebElement importworkflowvaluehyperlink;

	@FindBy(xpath = "//span[text()='Workflow Details']/parent::span")
	WebElement workflowdetailslabel;

	@FindBy(xpath = "//span[@id='WorkFlowDetCloseBtn']/parent::div")
	WebElement closebutton;

	@FindBy(xpath = "//tbody/tr/td[text()='No. of Reviews']")
	WebElement noofreviewslabel;

	@FindBy(xpath = "//tbody/tr/td[text()='No. of Reviews']/following-sibling::td")
	WebElement noofreviewsvalue;

	@FindBy(xpath = "//tbody/tr[2]/td[text()='No. of Approvals']")
	WebElement noofapprovalslabel;

	@FindBy(xpath = "//tbody/tr[2]/td[text()='No. of Approvals']/following-sibling::td")
	WebElement noofapprovalsvalue;

	@FindBy(xpath = "//label[contains(text(),'Approvers Group List')]/parent::td")
	WebElement approversgrouplist;

	@FindBy(xpath = "//label[text()='User Group Code']/parent::td")
	WebElement usergroupcodelabel;

	@FindBy(xpath = "//table[@class='table dataTable']/thead/tr/th[text()='User Name']/parent::tr")
	WebElement usernamerolelabel;

	@FindBy(xpath = "(//table[@class='table dataTable'])[2]/child::thead/following-sibling::tbody/child::tr")
	WebElement usernamerolevalue1;

	@FindBy(xpath = "(//table[@class='table dataTable'])[2]/child::thead/following-sibling::tbody/child::tr[2]")
	WebElement usernamerolevalue2;

	@FindBy(id = "WorkFlowDetcancelBtn")
	WebElement buttonclose;

	@FindBy(xpath = "//label[contains(text(),'Import Format')]")
	WebElement importformatlabel;

	@FindBy(xpath = "//a[@id='content-href']")
	WebElement importformatevaluehyperlink;

	@FindBy(xpath = "(//span[@id='PreviewCloseBtn'])[1]")
	WebElement importformateclosebutton;

	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement importformatclosebutton;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]")
	WebElement versionnumberlabel;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement versionnumebrvalue1;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp-vtype']/child::span")
	WebElement docversiontypevalue1;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement effectivefromlabel;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement effectivefromvalue;

	@FindBy(xpath = "//label[contains(text(),'Review Required')]")
	WebElement reviewrequiredlabel;

	@FindBy(xpath = "//label[contains(text(),'Review Required')]/following-sibling::span")
	WebElement reviewrequiredvalue;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]")
	WebElement reviewbeforelabel;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement reviewbeforevalue;

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]")
	WebElement revisionchangedetailslabel;

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]/following-sibling::span")
	WebElement revisionchangedetailsvalue;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement changecontrolnumberlabel;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement changecontrlnumbervalue;

	@FindBy(xpath = "//div[@id='event-div1']/h6[@id='status_heading1']")
	WebElement finalstatusinitiatedlabel;

	@FindBy(xpath = "//span[@id='caliber-sub-title-2']")
	WebElement eventslabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='status-message-1-0']")
	WebElement initiatedlabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-name-1-0']")
	WebElement initiatedvalue;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-0']")
	WebElement initiateddate;

	@FindBy(xpath = "//span[@id='event-text-1-0']")
	WebElement remarksreasonslabel;

	@FindBy(xpath = "//span[@id='event-text-1-0']/following-sibling::p[@id='progress-reports-1-0']")
	WebElement remarksreasonsvalue;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[1]")
	WebElement noofapprovalrequiredlabel;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[2]")
	WebElement noofapprovalcompletedlabel;

	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement labelDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement radiobuttonApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
	WebElement radiobuttonReturn;

	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement rdoDrop;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement labelReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement textboxResonsOrRemarks;

	// Add Hyper Link
	@FindBy(xpath = "//textarea[@id='Remarks']/parent::div/child::div/child::a")
	WebElement linkAdd;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement labelStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement buttonSearchIcon;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement textSearchBox;

	@FindBy(id = "Remarks_CloseBtn")
	WebElement buttonCloseApproval;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement labelResonsOrRemarksStandReasonsOrRemarks;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement radiobuttonApproved;

	// Dropped label
	@FindBy(xpath = "//input[@data-ucode='Dropped']/..")
	WebElement lblDropped;

	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement labelapproved;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement approvedradiobutton;

	@FindBy(id = "Remarks_cancelBtn")
	WebElement buttonRemarksCancel;

	@FindBy(id = "Remarks_selectBtn")
	WebElement buttonAddRemarks;

	@FindBy(xpath = "//input[@id='AppClsJson']/parent::div/child::button")
	WebElement submitbutton;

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

	public void import_Approval(HashMap<String, String> testData) throws Throwable {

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
		highLightEle(driver, importapprovallabel, "Import Approval Label", test);
		click2(importapprovallabel, CommonStrings.ImportApprovalMenu_DC.getValue(),
				CommonStrings.ImportApprovalMenu_AC.getValue(), CommonStrings.ImportApprovalMenu_AR.getValue(),
				"Import Approval Menu");
		if (label320improtapprovaltasks.isDisplayed()) {
			highLightEle(driver, label320improtapprovaltasks, "Import Approval Label", test);
		}

		else {
			highLightEle(driver, improtapprovaltaskslabel, "Import Approval Tasks Label", test);
		}

		highLightEle(driver, Searchbutton, "button Search", test);
		highLightEle(driver, clientsearchbutton, "Client Search button", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = Import_Initiation_DC_Flow320V.mainDocUniqueCode;
//		sendText(textboxSearchThisPage, "importannexure561-000", "uniquecode");
		TimeUtil.shortertWait();
		// Invalid data validation
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter invalid 'Unique Code' into 'Search this Page' textbox.",
				Constants.docUnqiueCodeInvalidData,
				"<div><b>*</b> Unique Code Should be entered.</div><div><b>*</b> 'No Data Available in Table' message should be displayed.</div>",
				"Unique Code.</div>", "Search this page textbox");
		TimeUtil.shortertWait();
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into 'Search this Page' textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</div><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Unique Code.</div>", "Search this page textbox");

		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearchClose_AC.getValue(),
				CommonStrings.ClientSearchIconClose_AR.getValue(), "Search this page icon");

		highLightEle(driver, AdvancedSearchbutton, "button AdvancedSearch", test);
		click2(AdvancedSearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(AdvancedSearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, TotalRecordbutton, "button TotalRecord", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		highLightEle(driver, dropdowndAppDocUniqCode, "Document UniqCode Dropdown", test);
		highLightEle(driver, dropdownAppDocTitle, "Document Title Dropdown", test);
		highLightEle(driver, dropdownAppInitiatedBetween, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppDocUniqCode, "Document UniqCode Dropdown", test);

		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code option");
		highLightEle(driver, textboxuniqCode, "TextBox UniqCode", test);
		// String uniquecode1 = importInitiationFlow.mainDocUniqueCode;
		TimeUtil.shortertWait();
		// Invalid data validation
		sendKeys(textboxuniqCode, "Enter invalid 'Document Unique Code' into 'Document Unique Code' textbox.",
				Constants.docUnqiueCodeInvalidData,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
//		sendText(textboxuniqCode, "importannexure561-000", "uniquecode");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownAppDocTitle, "Document Title Dropdown", test);
		click2(dropdownAppDocTitle, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
		highLightEle(driver, textLikeDocTitle, "Textbox Document Title", test);
//		sendText(textLikeDocTitle, docTitle, docTitle);

		// Invalid Data validations
		sendKeys(textLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.",
				Constants.docTitleInvalidData,
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Inalid Document Title.", "Document Title Textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");

		TimeUtil.shortWait();
		sendKeys(textLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("docTitle"),
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownAppInitiatedBetween, "Initiated Between dropdown", test);
		click2(dropdownAppInitiatedBetween, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		TimeUtil.shortWait();
		selectDateInitiatedBtwn(btnApplyCal);
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, textboxuniqCode, "TextBox UniqCode", test);

//		String uniquecode2 = Import_RegistrationInitiation.mainDocUniqueCode;
		sendKeys(textboxuniqCode, "Enter valid Unique Code into 'Document Unique Code' textbox.", uniquecode + "",
				"Document Unique Code should be entered into 'Document Uniquecode' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

//		sendText(textboxuniqCode, "importannexure561-000", "uniquecode");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, documentUiquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentUiquecodevalue, documentUiquecodevalue.getText(), test);
//		highLightEle(driver, versionnumebrlabel, "Version Number Label", test);
//		highLightEle(driver, versionnumebrvalue, versionnumebrvalue.getText(), test);
		highLightEle(driver, documentTitlelabel, "Document Title Label", test);
		highLightEle(driver, documentTitlevalue, documentTitlevalue.getText(), test);
		highLightEle(driver, initiatedBylabel, "Initiated By Label", test);
		highLightEle(driver, initiatedByvalue, initiatedByvalue.getText(), test);
		highLightEle(driver, initiatedonlabel, "Initiated On Label", test);
		highLightEle(driver, initiatedonvalue, initiatedonvalue.getText(), test);
		highLightEle(driver, documentUiquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentUiquecodevalue, documentUiquecodevalue.getText(), test);
		click2(documentUiquecodevalue, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		highLightEle(driver, importregistrationapprovallabel, "Import Registration Approval Label", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, documentcategorylabel, "Document Category Label", test);
		highLightEle(driver, documentcategoryvalue, documentcategoryvalue.getText(), test);
		highLightEle(driver, repositorysectiondocumenttypelabel, "Repository Section Document Type Label", test);
		highLightEle(driver, repositorysectiondocumenttypevalue, repositorysectiondocumenttypevalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, documenttitlevalue.getText(), test);
//		highLightEle(driver, referencecodelabel, "Reference Code Label", test);
//		highLightEle(driver, referencecodevalue, referencecodevalue.getText(), test);
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, previousdocumentnumbervalue.getText(), test);
		highLightEle(driver, existingdocumentlabel, "Existing Document Label", test);
		highLightEle(driver, existingdocumentviewhyperlink, "Existing Document View Hyperlink", test);
		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentlistlabel, "mainDocHyperLink", test);
		highLightEle(driver, maindocumenthyperlink, maindocumenthyperlink.getText(), test);
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, sourcedocumentlabel, "Source Document Label", test);
//		highLightEle(driver, sourcedocumentdownloadhyperlink, sourcedocumentdownloadhyperlink.getText(), test);
//		click2(sourcedocumentdownloadhyperlink, "Click on Source Document Download hyperlink.",
//				"<div><b>*</b> Source Document Download hyperlink should be cliked.</div><div><b>*</b> Source Document should be downloaded.</div>",
//				"Source Document Download hyperlink.</div><div><b>*</b> Source Document is downloaded.</div>",
//				"Source Document Download hyperlink");
		highLightEle(driver, importworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, importworkflowvaluehyperlink, importworkflowvaluehyperlink.getText(), test);
		click2(importworkflowvaluehyperlink, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformatlabel, "Import format Label", test);
		highLightEle(driver, importformatevaluehyperlink, importformatevaluehyperlink.getText(), test);
		click2(importformatevaluehyperlink, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		// driver.switchTo().frame(0);
		highLightEle(driver, importformateclosebutton, "Import Format Close button", test);
		click2(importformateclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Approval screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Approval screen is dispalyed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		js.executeScript("arguments[0].scrollIntoView();", versionnumebrvalue1);
		highLightEle(driver, versionnumberlabel, "Version Number Label", test);
		highLightEle(driver, versionnumebrvalue1, versionnumebrvalue1.getText(), test);
		highLightEle(driver, docversiontypevalue1, docversiontypevalue1.getText(), test);
		highLightEle(driver, effectivefromlabel, "Effective From Label", test);
		highLightEle(driver, effectivefromvalue, effectivefromvalue.getText(), test);
		highLightEle(driver, reviewrequiredlabel, "Review Required Label", test);
		highLightEle(driver, reviewrequiredvalue, reviewrequiredvalue.getText(), test);
		highLightEle(driver, reviewbeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewbeforevalue, reviewbeforevalue.getText(), test);
		highLightEle(driver, revisionchangedetailslabel, "Revision Change Details Label", test);
		highLightEle(driver, revisionchangedetailsvalue, revisionchangedetailsvalue.getText(), test);
		highLightEle(driver, changecontrolnumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changecontrlnumbervalue, changecontrlnumbervalue.getText(), test);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		scrollToViewElement(remarksreasonsvalue);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", radiobuttonApprove);
		highLightEle(driver, labelDecision, "Decision Label", test);
		highLightEle(driver, radiobuttonApprove, "Approve Radio button", test);
		highLightEle(driver, radiobuttonReturn, "Return Radio button", test);
		highLightEle(driver, rdoDrop, "Drop Radio Button", test);
		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, labelReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, textboxResonsOrRemarks, "Remark / Reason Textbox", test);
//		highLightEle(driver, linkAdd, "Add hyperlink", test);
		TimeUtil.shortWait();
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		highLightEle(driver, labelStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label", test);
		highLightEle(driver, buttonSearchIcon, "Serach Icon button", test);
		highLightEle(driver, buttonCloseApproval, "Close button", test);
		highLightEle(driver, labelResonsOrRemarksStandReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, radiobuttonApproved, "Approved Radio button", test);
		highLightEle(driver, labelapproved, "Approved Label", test);
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into 'Search This Page' textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
		highLightEle(driver, labelapproved, "Approved Radio button", test);
		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, buttonRemarksCancel, "Remarks Cancel button", test);
		highLightEle(driver, buttonAddRemarks, "AddRemarks button", test);
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPswd"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Approved Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Registration Apprpved Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>", "Done button");

//......................................... // Annexure //.......................................................................................................

		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppDocUniqCode, "Document UniqCode Dropdown", test);
		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, textboxuniqCode, "TextBox UniqCode", test);
		String assuniquecode = Import_Initiation_DC_Flow320V.mainDocUniqueCode2;
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
//		sendText(textboxuniqCode, uniquecode, uniquecode);
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, documentUiquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentUiquecodevalue, documentUiquecodevalue.getText(), test);
//		highLightEle(driver, versionnumebrlabel, "Version Number Label", test);
//		highLightEle(driver, versionnumebrvalue, versionnumebrvalue.getText(), test);
		highLightEle(driver, documentTitlelabel, "Document Title Label", test);
		highLightEle(driver, documentTitlevalue, documentTitlevalue.getText(), test);
		highLightEle(driver, initiatedBylabel, "Initiated By Label", test);
		highLightEle(driver, initiatedByvalue, initiatedByvalue.getText(), test);
		highLightEle(driver, initiatedonlabel, "Initiated On Label", test);
		highLightEle(driver, initiatedonvalue, initiatedonvalue.getText(), test);
		highLightEle(driver, documentUiquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentUiquecodevalue, documentUiquecodevalue.getText(), test);
		click2(documentUiquecodevalue, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		highLightEle(driver, importregistrationapprovallabel, "Import Registration Approval Label", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, documentcategorylabel, "Document Category Label", test);
		highLightEle(driver, documentcategoryvalue, documentcategoryvalue.getText(), test);
		highLightEle(driver, repositorysectiondocumenttypelabel, "Repository Section Document Type Label", test);
		highLightEle(driver, repositorysectiondocumenttypevalue, repositorysectiondocumenttypevalue.getText(), test);
		highLightEle(driver, labelmaindocument, "Main Document", test);
		highLightEle(driver, valuemaindocument, valuemaindocument.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, documenttitlevalue.getText(), test);
//		highLightEle(driver, referencecodelabel, "Reference Code Label", test);
//		highLightEle(driver, referencecodevalue, referencecodevalue.getText(), test);
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, previousdocumentnumbervalue.getText(), test);
		highLightEle(driver, existingdocumentlabel, "Existing Document Label", test);
		highLightEle(driver, existingdocumentviewhyperlink, "Existing Document View Hyperlink", test);
		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, documentlistlabel, "mainDocHyperLink", test);
		highLightEle(driver, maindocumenthyperlink, maindocumenthyperlink.getText(), test);
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, sourcedocumentlabel, "Source Document Label", test);
//		highLightEle(driver, sourcedocumentdownloadhyperlink, sourcedocumentdownloadhyperlink.getText(), test);
//		click2(sourcedocumentdownloadhyperlink, "Click on Source Document Download hyperlink.",
//				"<div><b>*</b> Source Document Download hyperlink should be cliked.</div><div><b>*</b> Source Document should be downloaded.</div>",
//				"Source Document Download hyperlink.</div><div><b>*</b> Source Document is downloaded.</div>",
//				"Source Document Download hyperlink");
		highLightEle(driver, importworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, importworkflowvaluehyperlink, importworkflowvaluehyperlink.getText(), test);

		click2(importworkflowvaluehyperlink, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Close button");
		scrollToViewElement(importformatlabel);
		highLightEle(driver, importformatlabel, "Import format Label", test);
		highLightEle(driver, importformatevaluehyperlink, importformatevaluehyperlink.getText(), test);
		click2(importformatevaluehyperlink, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		// driver.switchTo().frame(0);
		highLightEle(driver, importformateclosebutton, "Import Format Close button", test);
		click2(importformateclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Approval screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Approval screen is dispalyed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		js.executeScript("arguments[0].scrollIntoView();", versionnumebrvalue1);
		highLightEle(driver, versionnumberlabel, "Version Number Label", test);
		highLightEle(driver, versionnumebrvalue1, versionnumebrvalue1.getText(), test);
		highLightEle(driver, docversiontypevalue1, docversiontypevalue1.getText(), test);
		highLightEle(driver, effectivefromlabel, "Effective From Label", test);
		highLightEle(driver, effectivefromvalue, effectivefromvalue.getText(), test);
		highLightEle(driver, reviewrequiredlabel, "Review Required Label", test);
		highLightEle(driver, reviewrequiredvalue, reviewrequiredvalue.getText(), test);
		highLightEle(driver, reviewbeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewbeforevalue, reviewbeforevalue.getText(), test);
		highLightEle(driver, revisionchangedetailslabel, "Revision Change Details Label", test);
		highLightEle(driver, revisionchangedetailsvalue, revisionchangedetailsvalue.getText(), test);
		highLightEle(driver, changecontrolnumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changecontrlnumbervalue, changecontrlnumbervalue.getText(), test);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		scrollToViewElement(remarksreasonsvalue);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", labelDecision);
		highLightEle(driver, labelDecision, "Decision Label", test);
		highLightEle(driver, radiobuttonApprove, "Approve Radio button", test);
		highLightEle(driver, radiobuttonReturn, "Return Radio button", test);
		highLightEle(driver, rdoDrop, "Drop Radio Button", test);
		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, labelReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, textboxResonsOrRemarks, "Remark / Reason Textbox", test);
		highLightEle(driver, linkAdd, "Add hyperlink", test);
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		highLightEle(driver, labelStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label", test);
		highLightEle(driver, buttonSearchIcon, "Serach Icon button", test);
		highLightEle(driver, buttonCloseApproval, "Close button", test);
		highLightEle(driver, labelResonsOrRemarksStandReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, radiobuttonApproved, "Approved Radio button", test);
		highLightEle(driver, labelapproved, "Approved Label", test);
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into 'Search This Page' textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
		highLightEle(driver, labelapproved, "Approved Radio button", test);
		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, buttonRemarksCancel, "Remarks Cancel button", test);
		highLightEle(driver, buttonAddRemarks, "AddRemarks button", test);
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPswd"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Approved Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Registration Apprpved Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>", "Done button");

	}
}
