package com.Automation.Pages.Import_Throubleshoot_Approval_AudiTrails_TestCase320V;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.TimeUtil;

public class ImportTroubleshoot_AuditTrails extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0125")
	WebElement import_TroubleshootMenu;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement import_Troubleshootaudittrailslabel;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement clientsearchbutton;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement clientsearchtextbox;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement advancesearchbutton;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']")
	WebElement totalrecordcount;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement totalRecordCountMessage;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement buttonRecordsCountClose;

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

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement textboxSearchThisPage;

	@FindBy(id = "btnAdvSearch")
	WebElement AdvancedSearchbutton;

	@FindBy(id = "btnClientSearch")
	WebElement Searchbutton;
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	// search by Drop down
	@FindBy(id = "SrhDescription")
	WebElement dropdowndDocumenttitletextbox;

	@FindBy(id = "select2-SearchType-container")
	WebElement dropdowndSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdowndAppTopRecords;

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Document Unique Code']")
	WebElement dropdowndUniqCodelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Document Title']")
	WebElement dropdowndocumentTitlelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[text()='Initiated Between']")
	WebElement dropdownInitiatedBetweenlabel;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dropdownsearchbytextbox;

	@FindBy(xpath = "//span[@class='select2-results']")
	WebElement dropdownsearchbyuniquecode;

	@FindBy(id = "SrhUniqueCode")
	WebElement dropdownsearchbyuniquecodetextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropdownInitiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement buttonApplyCal;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement labelImportTroubleshootApprovalUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valueImportTroubleshootAuditUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement labelImportTroubleshootAuditDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement valueImportTroubleshootAuditDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement labelImportTroubleshootAuditInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[3]")
	WebElement valueImportTroubleshootAuditInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement labelImportTroubleshootAuditInitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement valueImportTroubleshootAuditInitiatedOn;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement labelImportTroubleshootAuditTrailslabel;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement closebuttonAuditTrails;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement revisionolabel;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/following-sibling::span")
	WebElement registrationlabel;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement uniquecodelabel;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement uniquecodevalue;

	@FindBy(xpath = "//label[contains(text(),'Document Category')]")
	WebElement documentcategorylabel;

	@FindBy(xpath = "//label[contains(text(),'Document Category')]/following-sibling::span")
	WebElement documentcategoryvalue;

	@FindBy(xpath = "//label[contains(text(),'Repository/Section/Document Type')]")
	WebElement repositorysectiondocumenttypelabel;

	@FindBy(xpath = "//label[contains(text(),'Repository/Section/Document Type')]/following-sibling::span")
	WebElement repositorysectiondocumenttypevalue;

	@FindBy(xpath = "//label[contains(text(),'Main Document Type')]")
	WebElement labelmaindocumenttype;

	@FindBy(xpath = "//label[contains(text(),'Main Document Type')]/following-sibling::span")
	WebElement valuemaindocumenttype;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]")
	WebElement labelmaindocument;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]/following-sibling::span")
	WebElement valuemaindocument;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement documentuniquecodelabel;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::div/child::label")
	WebElement documentuniquecodevalue;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement documentuniquecodevalue2;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement appdocumentuniquecodevalue;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement documenttitlelabel;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::div/child::input")
	WebElement documenttitlevalue;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valuedocumenttitle;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span[2]")
	WebElement documenttitlevalue2;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]")
	WebElement referencecodelabel;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]/following-sibling::span")
	WebElement referencecodevalue;

	@FindBy(xpath = "//label[contains(text(),'Previous Document Number')]")
	WebElement previousdocumentnumberlabel;

	@FindBy(xpath = "//label[contains(text(),'Previous Document Number')]/following-sibling::div/child::input")
	WebElement previousdocumentnumbervalue;

	@FindBy(xpath = "//label[contains(text(),'Previous Document Number')]/following-sibling::span[1]")
	WebElement previousdocumentnumbervalue1;

	@FindBy(xpath = "//label[contains(text(),'Previous Document Number')]/following-sibling::span[2]")
	WebElement previousdocumentnumbervalue2;

	@FindBy(xpath = "(//span[@class='audit-value NOChangeOldValCls']/child::a/parent::span/parent::div/child::label)[1]")
	WebElement documentlabel;

	@FindBy(xpath = "(//span[@class='audit-value NOChangeOldValCls']/child::a[text()='View'])[1]")
	WebElement viewHyperlink;

	@FindBy(xpath = "//label[contains(text(),'Existing Document')]")
	WebElement existingdocumentlabel;

	@FindBy(xpath = "//label[contains(text(),'Existing Document')]/following-sibling::span/a[text()='View']")
	WebElement existingdocumentviewhyperlink;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[1]")
	WebElement documentlistlabel;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td/a")
	WebElement maindocumenthyperlink;

	@FindBy(xpath = "//div[@id='AuditDetailsModal']/following-sibling::div[@id='PreviewModal']/descendant::span")
	WebElement btnCloseExternalDocAuditTrails;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]")
	WebElement versionnumberlabel;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::div/child::input")
	WebElement versionnumebrvalue1;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement versionnumebrvalue2;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement effectivefromvalue;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span[2]")
	WebElement effectivefromvalue2;

	@FindBy(xpath = "//label[contains(text(),'Review Required')]")
	WebElement labelreviewrequired;

	@FindBy(xpath = "//label[contains(text(),'Review Required')]/following-sibling::span")
	WebElement reviewrequiredvalue;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]")
	WebElement reviewbeforelabel;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement reviewbeforevalue;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span[2]")
	WebElement reviewbeforevalue2;

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]")
	WebElement revisionchangedetailslabel;

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]/following-sibling::span")
	WebElement revisionchangedetailsvalue;

	@FindBy(xpath = "//label[contains(text(),'Revision/Change Details')]/following-sibling::span[2]")
	WebElement revisionchangedetailsvalue2;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement changecontrolnumberlabel;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement changecontrlnumbervalue;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span[2]")
	WebElement changecontrlnumbervalue2;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]")
	WebElement labelReasonss;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]/following-sibling::span")
	WebElement valueReasonsss;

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

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='status-message-1-1']")
	WebElement labelapproved;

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

	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement effectivefromlabel;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valueImportTroubleshootApprovalUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement labelImportTroubleshootApprovalDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement valueImportTroubleshootApprovalDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement labelImportTroubleshootApprovalInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[3]")
	WebElement valueImportTroubleshootApprovalInitiatedBy;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement labelImportTroubleshootApprovalInitiatedOn;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement valueImportTroubleshootApprovalInitiatedOn;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement labelImportTroubleshootRegistrationApproval;

	public void Throubleshoot_AuditTrails(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagerAuditTrailsmenu_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrailsmenu_AR.getValue(), "document Manager Menu");
		js.executeScript("arguments[0].scrollIntoView();", auditTrails);
		highLightEle(driver, auditTrails, "Audit Trails Menu", test);
		click2(auditTrails, "Click on Audit Trails Menu.",
				"Audit Trails Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Audit Trails Menu.</div><div><b>*</b> List of Menus is displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Audit Trails Menu");
		scrollToViewElement(import_TroubleshootMenu);
		highLightEle(driver, import_TroubleshootMenu, "Import Troubleshoot Menu", test);
		click2(import_TroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, import_Troubleshootaudittrailslabel, "Import Troubleshoot Audit Trails Label", test);
		highLightEle(driver, clientsearchbutton, "Client Search button", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
//		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
//				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = ImportTroubleshoot_Reg_Approval_Audit.mainDocUniqueCode;
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into 'Search this Page' search textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered and displayed into the 'Search this Page' search textbox.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "'Search this page' serach textbox");
//	sendText(textboxSearchThisPage, "document troubleshoot-000-T1", "document troubleshoot-000-T1");
		highLightEle(driver, advancesearchbutton, "button AdvancedSearch", test);
		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, dropdowndUniqCodelabel, "Document UniqCode Label", test);
		highLightEle(driver, dropdowndocumentTitlelabel, "Document Title Label", test);
		highLightEle(driver, dropdownInitiatedBetweenlabel, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		// sendText(dropdownsearchbyuniquecodetextbox, "document troubleshoot-000-T1",
		// "document troubleshoot-000-T1");

		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndocumentTitlelabel, "Document Title Label", test);
		click2(dropdowndocumentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Document Title Textbox", test);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("doctitleapp"),
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownInitiatedBetweenlabel, "Initiated Between dropdown", test);
		click2(dropdownInitiatedBetweenlabel, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", "Pepcid_M416-000-T1",
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		// sendText(dropdownsearchbyuniquecodetextbox, "document troubleshoot-000-T1",
		// "document troubleshoot-000-T1");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootAuditUniquecode, valueImportTroubleshootAuditUniquecode.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootAuditDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueImportTroubleshootAuditDocumentTitle,
				valueImportTroubleshootAuditDocumentTitle.getText(), test);
		highLightEle(driver, labelImportTroubleshootAuditInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueImportTroubleshootAuditInitiatedBy, valueImportTroubleshootAuditInitiatedBy.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootAuditInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueImportTroubleshootAuditInitiatedOn, valueImportTroubleshootAuditInitiatedOn.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootAuditUniquecode, valueImportTroubleshootAuditUniquecode.getText(),
				test);
		click2(valueImportTroubleshootAuditUniquecode, "Click on Document Unique Code value",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value");
		driver.switchTo().frame(0);
		highLightEle(driver, labelImportTroubleshootAuditTrailslabel, "Import Troubleshoot AuditTrails Label", test);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, uniquecodelabel, "Uniquecode Label", test);
		highLightEle(driver, uniquecodevalue, uniquecodevalue.getText(), test);
		highLightEle(driver, documentcategorylabel, "Document Category Label", test);
		highLightEle(driver, documentcategoryvalue, documentcategoryvalue.getText(), test);
		highLightEle(driver, repositorysectiondocumenttypelabel, "Repository Section Document Type Label", test);
		highLightEle(driver, repositorysectiondocumenttypevalue, repositorysectiondocumenttypevalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, appdocumentuniquecodevalue, appdocumentuniquecodevalue.getText(), test);
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, valuedocumenttitle, valuedocumenttitle.getText(), test);
		highLightEle(driver, documenttitlevalue2, documenttitlevalue2.getText(), test);
//	highLightEle(driver, referencecodelabel, "Reference Code Label", test);
//	highLightEle(driver, referencecodevalue, referencecodevalue.getText(), test);
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue1, previousdocumentnumbervalue1.getText(), test);
		highLightEle(driver, previousdocumentnumbervalue2, previousdocumentnumbervalue2.getText(), test);
		highLightEle(driver, documentlabel, "Document Label", test);
		highLightEle(driver, viewHyperlink, "Document View Hyperlink", test);
		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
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
		click2(btnCloseExternalDocAuditTrails, "Click on Document Preview close(X) button.",
				"<div><b>*</b> Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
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
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		js.executeScript("arguments[0].scrollIntoView();", versionnumberlabel);
		highLightEle(driver, versionnumberlabel, "Version Number Label", test);
		highLightEle(driver, versionnumebrvalue2, versionnumebrvalue2.getText(), test);
		highLightEle(driver, effectivefromlabel, "Effective From Label", test);
		highLightEle(driver, effectivefromvalue, effectivefromvalue.getText(), test);
//		highLightEle(driver, effectivefromvalue2, effectivefromvalue2.getText(), test);
		highLightEle(driver, labelreviewrequired, "Review Required Label", test);
		highLightEle(driver, reviewrequiredvalue, reviewrequiredvalue.getText(), test);
		highLightEle(driver, reviewbeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewbeforevalue, reviewbeforevalue.getText(), test);
//		highLightEle(driver, reviewbeforevalue2, reviewbeforevalue2.getText(), test);
		highLightEle(driver, revisionchangedetailslabel, "Revision Change Details Label", test);
		highLightEle(driver, revisionchangedetailsvalue, revisionchangedetailsvalue.getText(), test);
		highLightEle(driver, revisionchangedetailsvalue2, revisionchangedetailsvalue2.getText(), test);
		highLightEle(driver, changecontrolnumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changecontrlnumbervalue, changecontrlnumbervalue.getText(), test);
		highLightEle(driver, changecontrlnumbervalue2, changecontrlnumbervalue2.getText(), test);
		highLightEle(driver, labelReasonss, "Reason(s) Label", test);
		highLightEle(driver, valueReasonsss, valueReasonsss.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, labelapproved, "Approved Label", test);
		highLightEle(driver, valueapproved, valueapproved.getText(), test);
		highLightEle(driver, dateapproved, remarksreasonsvalue.getText(), test);
		highLightEle(driver, labelapproverremarksreasons, "Remarkes/Reasons Label", test);
		highLightEle(driver, valueapproverremarksreasons, valueapproverremarksreasons.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", closebuttonAuditTrails);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		click2(closebuttonAuditTrails, "Click on Close(X)icon.",
				"<div><b>*</b> Close(X)icon should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.</div>",
				"Close(X)icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

//............................................// Annexure Audit Trails //....................................................................

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		String assuniquecode = ImportTroubleshoot_Reg_Approval_Audit.AssociateDocUniqueCode;
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		// sendText(dropdownsearchbyuniquecodetextbox, "document troubleshoot-000-T1",
		// "document troubleshoot-000-T1");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootAuditUniquecode, valueImportTroubleshootAuditUniquecode.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootAuditDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueImportTroubleshootAuditDocumentTitle,
				valueImportTroubleshootAuditDocumentTitle.getText(), test);
		highLightEle(driver, labelImportTroubleshootAuditInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueImportTroubleshootAuditInitiatedBy, valueImportTroubleshootAuditInitiatedBy.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootAuditInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueImportTroubleshootAuditInitiatedOn, valueImportTroubleshootAuditInitiatedOn.getText(),
				test);
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootAuditUniquecode, valueImportTroubleshootAuditUniquecode.getText(),
				test);
		click2(valueImportTroubleshootAuditUniquecode, "Click on Document Unique Code value",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value");
		driver.switchTo().frame(0);
		highLightEle(driver, labelImportTroubleshootAuditTrailslabel, "Import Troubleshoot AuditTrails Label", test);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, uniquecodelabel, "Uniquecode Label", test);
		highLightEle(driver, uniquecodevalue, uniquecodevalue.getText(), test);
		highLightEle(driver, documentcategorylabel, "Document Category Label", test);
		highLightEle(driver, documentcategoryvalue, documentcategoryvalue.getText(), test);
		highLightEle(driver, repositorysectiondocumenttypelabel, "Repository Section Document Type Label", test);
		highLightEle(driver, repositorysectiondocumenttypevalue, repositorysectiondocumenttypevalue.getText(), test);
		highLightEle(driver, labelmaindocumenttype, "Main Document Type Label", test);
		highLightEle(driver, valuemaindocumenttype, valuemaindocumenttype.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, appdocumentuniquecodevalue, appdocumentuniquecodevalue.getText(), test);
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, valuedocumenttitle, valuedocumenttitle.getText(), test);
		highLightEle(driver, documenttitlevalue2, documenttitlevalue2.getText(), test);
//		highLightEle(driver, referencecodelabel, "Reference Code Label", test);
//		highLightEle(driver, referencecodevalue, referencecodevalue.getText(), test);
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue1, previousdocumentnumbervalue1.getText(), test);
		highLightEle(driver, previousdocumentnumbervalue2, previousdocumentnumbervalue2.getText(), test);
		scrollToViewElement(documentlabel);
		highLightEle(driver, documentlabel, "Document Label", test);
		highLightEle(driver, viewHyperlink, "Document View Hyperlink", test);
		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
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
		click2(btnCloseExternalDocAuditTrails, "Click on Document Preview close(X) button.",
				"<div><b>*</b> Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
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
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		js.executeScript("arguments[0].scrollIntoView();", versionnumberlabel);
		highLightEle(driver, versionnumberlabel, "Version Number Label", test);
		highLightEle(driver, versionnumebrvalue2, versionnumebrvalue2.getText(), test);
		highLightEle(driver, effectivefromlabel, "Effective From Label", test);
		highLightEle(driver, effectivefromvalue, effectivefromvalue.getText(), test);
//		highLightEle(driver, effectivefromvalue2, effectivefromvalue2.getText(), test);
		highLightEle(driver, labelreviewrequired, "Review Required Label", test);
		highLightEle(driver, reviewrequiredvalue, reviewrequiredvalue.getText(), test);
		highLightEle(driver, reviewbeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewbeforevalue, reviewbeforevalue.getText(), test);
//		highLightEle(driver, reviewbeforevalue2, reviewbeforevalue2.getText(), test);
		highLightEle(driver, revisionchangedetailslabel, "Revision Change Details Label", test);
		highLightEle(driver, revisionchangedetailsvalue, revisionchangedetailsvalue.getText(), test);
		highLightEle(driver, revisionchangedetailsvalue2, revisionchangedetailsvalue2.getText(), test);
		highLightEle(driver, changecontrolnumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changecontrlnumbervalue, changecontrlnumbervalue.getText(), test);
		highLightEle(driver, changecontrlnumbervalue2, changecontrlnumbervalue2.getText(), test);
		highLightEle(driver, labelReasonss, "Reason(s) Label", test);
		highLightEle(driver, valueReasonsss, valueReasonsss.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, labelapproved, "Approved Label", test);
		highLightEle(driver, valueapproved, valueapproved.getText(), test);
		highLightEle(driver, dateapproved, remarksreasonsvalue.getText(), test);
		highLightEle(driver, labelapproverremarksreasons, "Remarkes/Reasons Label", test);
		highLightEle(driver, valueapproverremarksreasons, valueapproverremarksreasons.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", closebuttonAuditTrails);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		click2(closebuttonAuditTrails, "Click on Close(X)icon.",
				"<div><b>*</b> Close(X)icon should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.</div>",
				"Close(X)icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

	}

}
