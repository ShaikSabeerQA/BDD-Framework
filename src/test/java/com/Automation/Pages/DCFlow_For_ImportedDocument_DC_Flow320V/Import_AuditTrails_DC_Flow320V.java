
package com.Automation.Pages.DCFlow_For_ImportedDocument_DC_Flow320V;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;

public class Import_AuditTrails_DC_Flow320V extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]/following-sibling::ul/child::li/child::a[@id='DMS_Document Manager_Audit Trails_MENU0123']")
	WebElement importauditTrails;

	@FindBy(xpath = "//span[@id='ImpMnHdrTtlid']/parent::span")
	WebElement importauditTrailslabel;

	@FindBy(id = "btnClientSearch")
	WebElement Searchrepositorysectionbutton;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement clientsearchbuttontextbox;

	// advanced search repository/section
	@FindBy(id = "btnAdvSearch")
	WebElement advancedSearchRepoOrSection;

	@FindBy(id = "btnTtlRcrds")
	WebElement recordcountbutton;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement textboxRecordPerPage;

	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement textboxPageNo;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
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

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement docTitleliketextbox;

	// drop down by Initiated Between
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropdownAppInitiatedBetween;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textboxuniqCode;// Document Unique Code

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

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement searchbylabel;

	@FindBy(id = "select2-Import_MainDocType_selectDdl-container")
	WebElement searchbydropdown;

	@FindBy(id = "select2-Import_MainDocument_selectDdl-container")
	WebElement searchbydropdown1;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement searchtextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li")
	WebElement documentuniquecodelabel1;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement documenttitlelabel1;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul")
	WebElement documentselect;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement documentuniquecodedropdown;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement referencecodedropdown;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement documenttitledropdown;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[5]")
	WebElement initiatedbetweendropdown;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/li")
	WebElement selectdocumentuniquecode;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/li[2]")
	WebElement auditDocumentUniquecodelabl;

	@FindBy(xpath = "//div[@id='SrhDiv1']/child::input[@id='SrhUniqueCode']")
	WebElement selectdocumentuniquecodetextbox;

	@FindBy(xpath = "(//label[text()='Records Limit'])[2]")
	WebElement recordslimitlabel;

	@FindBy(id = "Import_MainDocType_RecordLimit")
	WebElement recordslimittextbox;

	@FindBy(id = "displayBtn")
	WebElement applybutton;

	// ...........................................................

	@FindBy(xpath = "//th[@id='ImpHlnkColCaptid']")
	WebElement documentuniquecodelabel;

	@FindBy(xpath = "//tbody/tr[@id='row_0']/child::td[@id='MassUploadCode_0']")
	WebElement documentuniquecodevalue;

	@FindBy(xpath = "(//th[@id='ImpGetCaptid'])[1]")
	WebElement referencecodelabel;

	@FindBy(xpath = "//tbody/tr[@id='row_0']/child::td[@id='MassUploadCode_0']")
	WebElement referencecodevalue;

	@FindBy(xpath = "(//th[@id='ImpGetCaptid'])[1]")
	WebElement versionnumberlabel;

	@FindBy(xpath = "//tbody/tr[@id='row_0']/child::td[@id='VersionNo_0']")
	WebElement versionnumbervalue;

	@FindBy(xpath = "(//th[@id='ImpGetCaptid'])[2]")
	WebElement documenttitlelabel;

	@FindBy(xpath = "//tbody/tr[@id='row_0']/child::td[@id='MassUploadDesc_0']")
	WebElement documenttitlevalue;

	@FindBy(xpath = "(//th[@id='ImpGetCaptid'])[3]")
	WebElement initiatedbylabel;

	@FindBy(xpath = "//tbody/tr[@id='row_0']/child::td[@id='InitBy_0']")
	WebElement initiatedbyvalue;

	@FindBy(xpath = "(//th[@id='ImpGetCaptid'])[4]")
	WebElement initiatedonlabel;

	@FindBy(xpath = "//tbody/tr[@id='row_0']/child::td[@id='InitOn_0']")
	WebElement initiatedonvalue;

	@FindBy(xpath = "(//th[@id='ImpGetCaptid'])[5]")
	WebElement revisionnumberlabel;

	@FindBy(xpath = "//tbody/tr[@id='row_0']/child::td[@id='RevisionNo_0']")
	WebElement revisionnumbervalue;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement importaudittrailslabel;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement importaudittrailsclosebutton;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main']/child::span)[1]")
	WebElement importaudittrailsrevisionnumber;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main']/child::span)[2]")
	WebElement importaudittrailsregistrationnumber;

	// ........................................................................

	@FindBy(xpath = "//label[contains(text(),'Document Category')]")
	WebElement documentcategorylabel;

	@FindBy(xpath = "//label[contains(text(),'Document Category')]/following-sibling::span")
	WebElement documentcategoryvalue;

	@FindBy(xpath = "//div[@id='grid-grp']/child::label")
	WebElement repositorysectiondocumenttypelabel;

	@FindBy(xpath = "//div[@id='grid-grp']/child::span")
	WebElement repositorysectiondocumenttypevalue;

	@FindBy(xpath = "//div[@id='grid-cntrlfrm']/child::label")
	WebElement labelmaindocument;

	@FindBy(xpath = "//div[@id='grid-cntrlfrm']/child::label/following-sibling::span")
	WebElement valuemaindocument;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement documentuniquecodelabel2;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span[@class='audit-value NOChangeOldValCls']")
	WebElement uniquecodevalue2;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement labledocumenttitel;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valuedocumenttitle;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]")
	WebElement labelreferencecode;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]/following-sibling::span")
	WebElement valuereferencecode;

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

	@FindBy(xpath = "//div[@id='ImpPopupClsBtnid']/child::span")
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

	@FindBy(xpath = "//div[@id='ImpPopupClsBtnid']/child::span")
	WebElement importformateclosebutton;

	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement importformatclosebutton;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]")
	WebElement labelversionnumber;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement valueversionnumebr;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp-vtype']/child::label")
	WebElement documentVersionTypelabel;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp-vtype']/child::label/following-sibling::span")
	WebElement documentVersionTypevalue;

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

	public void import_audittrials(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagerAuditTrailsmenu_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrailsmenu_AR.getValue(), "document Manager Menu");

		js.executeScript("arguments[0].scrollIntoView();", auditTrails);
		highLightEle(driver, auditTrails, "Audit Trails Menu", test);
		click2(auditTrails, "Click on Audit Trails Menu.",
				"Audit Trails Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Menu should be available.</div>",
				"Audit Trails Menu.</div><div><b>*</b> List of Menus is displayed.</div><div><b>*</b> Import Menu is available.</div>",
				"Audit Trails Menu");

		js.executeScript("arguments[0].scrollIntoView();", importauditTrails);
		highLightEle(driver, importauditTrails, "Import Audit Trails Menu", test);
		click2(importauditTrails, "Click on Import Audit Trails Menu.",
				"<div><b>*</b> Import Audit Trails Menu should be clicked.</div><div><b>*</b> Import Audit Trails screen should be displayed.</div>",
				"Import Audit Trails Menu.</div><div><b>*</b> Import Audit Trails screen is displayed.</div>",
				"Import Audit Trails Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, importauditTrailslabel, "Import Audit Trails Label", test);
		highLightEle(driver, Searchrepositorysectionbutton, "Client Search  button", test);
		click2(Searchrepositorysectionbutton, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		// highLightEle(driver, clientsearchbuttontextbox, "Client Search Textbox",
		// test);

		String uniquecode = Import_Initiation_DC_Flow320V.mainDocUniqueCode;
		// Invalid data validations
		sendKeys(clientsearchbuttontextbox, "<div><b>*</b> Enter valid Unique Code into 'Search this Page' textbox.",
				Constants.docUnqiueCodeInvalidData,
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> 'No records available in table' message should be displayed.</div>",
				"Invalid Uniquecode.</div>", "Search this page textbox");
		TimeUtil.shortWait();
		sendKeys(clientsearchbuttontextbox, "<div><b>*</b> Enter valid Unique Code into 'Search this Page' textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");

//		sendText(clientsearchbuttontextbox, uniquecode, uniquecode);
		click2(Searchrepositorysectionbutton, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearchClose_AC.getValue(), CommonStrings.ClientSearchClose_AR.getValue(),
				"Search this page icon");
		highLightEle(driver, advancedSearchRepoOrSection, "button AdvancedSearch", test);
		click2(advancedSearchRepoOrSection, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(advancedSearchRepoOrSection, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search icon");
		highLightEle(driver, recordcountbutton, "button TotalRecord", test);
		click2(recordcountbutton, "Click on 'TotalRecords Count' icon.",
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
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		highLightEle(driver, dropdowndAppDocUniqCode, "Document UniqCode Dropdown", test);
//		highLightEle(driver, referencecodedropdown, "Document Referencecode Dropdown", test);
		highLightEle(driver, dropdownAppDocTitle, "Document Title Dropdown", test);
		highLightEle(driver, dropdownAppInitiatedBetween, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on  Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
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
				"Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, auditDocumentUniquecodelabl, "Document UniqCode Dropdown", test);
		click2(auditDocumentUniquecodelabl, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		String uniquecode2 = Import_Initiation_DC_Flow320V.mainDocUniqueCode;

		sendKeys(textboxuniqCode, "Enter invalid 'Document Unique Code' into 'Document Unique Code' textbox.",
				Constants.docUnqiueCodeInvalidData,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Invalid Document Unique Code.", "Document Unique Code textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode2,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

//		sendText(textboxuniqCode, uniquecode, uniquecode);

		// sendText(selectdocumentuniquecodetextbox, documentuniquecodeducode,
		// documentuniquecodeducode);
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
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownAppDocTitle, "Document Title Dropdown", test);
		click2(dropdownAppDocTitle, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
		highLightEle(driver, docTitleliketextbox, "Textbox Document Title", test);
//		sendText(textLikeDocTitle, docTitle, docTitle);

		sendKeys(docTitleliketextbox, "Enter invalid Document Title into 'Document Title' textbox.",
				Constants.docTitleInvalidData,
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Invalid Document Title.", "Document Title Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		sendKeys(docTitleliketextbox, "Enter valid Document Title into 'Document Title' textbox.",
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
		selectDateInitiatedBtwn(buttonApplyApp);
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
		highLightEle(driver, auditDocumentUniquecodelabl, "Document UniqCode Dropdown", test);
		click2(auditDocumentUniquecodelabl, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

//		String uniquecode3 = Import_Initiation_DC_Flow320V.mainDocUniqueCode;
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode2,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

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
		TimeUtil.mediumWait();
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
//		highLightEle(driver, referencecodelabel, "Reference Code Label", test);
//		highLightEle(driver, referencecodevalue, referencecodevalue.getText(), test);
		highLightEle(driver, versionnumberlabel, "Version Number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, documenttitlevalue.getText(), test);
		highLightEle(driver, initiatedbylabel, "Initiated By Label", test);
		highLightEle(driver, initiatedbyvalue, initiatedbyvalue.getText(), test);
		highLightEle(driver, initiatedonlabel, "Initiated On Label", test);
		highLightEle(driver, initiatedonvalue, initiatedonvalue.getText(), test);
		highLightEle(driver, revisionnumberlabel, "Revision Number Label", test);
		highLightEle(driver, revisionnumbervalue, revisionnumbervalue.getText(), test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		click2(documentuniquecodevalue, "Click on Document Unique Code value",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value");
		driver.switchTo().frame(0);
		highLightEle(driver, importaudittrailslabel, importaudittrailslabel.getText(), test);
		highLightEle(driver, importaudittrailsclosebutton, "Close Cross button", test);
		highLightEle(driver, importaudittrailsrevisionnumber, importaudittrailsrevisionnumber.getText(), test);
		highLightEle(driver, importaudittrailsregistrationnumber, importaudittrailsregistrationnumber.getText(), test);
		highLightEle(driver, documentcategorylabel, "Document Category Label", test);
		highLightEle(driver, documentcategoryvalue, documentcategoryvalue.getText(), test);
		highLightEle(driver, repositorysectiondocumenttypelabel, "Repository Section Document Type Label", test);
		highLightEle(driver, repositorysectiondocumenttypevalue, repositorysectiondocumenttypevalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel2, "Document Uniquecode Label", test);
		highLightEle(driver, uniquecodevalue2, uniquecodevalue2.getText(), test);
		highLightEle(driver, labledocumenttitel, "Document Title Label", test);
		highLightEle(driver, valuedocumenttitle, valuedocumenttitle.getText(), test);
//		highLightEle(driver, labelreferencecode, "Reference Code Label", test);
//		highLightEle(driver, valuereferencecode, valuereferencecode.getText(), test);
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
		// TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
//		highLightEle(driver, sourcedocumentlabel, "Source Document Label", test);
//		highLightEle(driver, sourcedocumentdownloadhyperlink, sourcedocumentdownloadhyperlink.getText(), test);
//		
//		// click(sourcedocumentdownloadhyperlink, "Clicking Source Document Download
//		// Hyperlink");
		highLightEle(driver, importworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, importworkflowvaluehyperlink, importworkflowvaluehyperlink.getText(), test);
		click2(importworkflowvaluehyperlink, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
//		click(importworkflowvaluehyperlink, "Clicking Import Workflow Hyperlink");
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
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen should displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Close button");
		js.executeScript("arguments[0].scrollIntoView();", importformatevaluehyperlink);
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
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		highLightEle(driver, labelversionnumber, "Version Number Label", test);
		highLightEle(driver, valueversionnumebr, valueversionnumebr.getText(), test);
		highLightEle(driver, documentVersionTypelabel, documentVersionTypelabel.getText(), test);
		scrollToViewElement(documentVersionTypevalue);
		highLightEle(driver, documentVersionTypevalue, documentVersionTypevalue.getText(), test);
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
		highLightEle(driver, labelapproved, "Approved Label", test);
		highLightEle(driver, valueapproved, valueapproved.getText(), test);
		highLightEle(driver, dateapproved, remarksreasonsvalue.getText(), test);
		highLightEle(driver, labelapproverremarksreasons, "Remarkes/Reasons Label", test);
		highLightEle(driver, valueapproverremarksreasons, valueapproverremarksreasons.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", importaudittrailslabel);
		highLightEle(driver, importaudittrailsclosebutton, "Import Audit Trails Close button", test);
		click2(importaudittrailsclosebutton, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Audit Trails screen is displayed.</div>", "Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

//........................................// Annexure //...........................................................................................................................................................

		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, auditDocumentUniquecodelabl, "Document UniqCode Dropdown", test);
		click2(auditDocumentUniquecodelabl, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		String assuniquecode = Import_Initiation_DC_Flow320V.mainDocUniqueCode2;
//		sendText(textboxuniqCode, assuniquecode, assuniquecode);
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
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
		TimeUtil.mediumWait();
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
//		highLightEle(driver, referencecodelabel, "Reference Code Label", test);
//		highLightEle(driver, referencecodevalue, referencecodevalue.getText(), test);
		highLightEle(driver, versionnumberlabel, "Version Number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, documenttitlevalue.getText(), test);
		highLightEle(driver, initiatedbylabel, "Initiated By Label", test);
		highLightEle(driver, initiatedbyvalue, initiatedbyvalue.getText(), test);
		highLightEle(driver, initiatedonlabel, "Initiated On Label", test);
		highLightEle(driver, initiatedonvalue, initiatedonvalue.getText(), test);
		highLightEle(driver, revisionnumberlabel, "Revision Number Label", test);
		highLightEle(driver, revisionnumbervalue, revisionnumbervalue.getText(), test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		click2(documentuniquecodevalue, "Click on Document Unique Code value",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value");
		driver.switchTo().frame(0);
		highLightEle(driver, importaudittrailslabel, importaudittrailslabel.getText(), test);
		highLightEle(driver, importaudittrailsclosebutton, "Close Cross button", test);
		highLightEle(driver, importaudittrailsrevisionnumber, importaudittrailsrevisionnumber.getText(), test);
		highLightEle(driver, importaudittrailsregistrationnumber, importaudittrailsregistrationnumber.getText(), test);
		highLightEle(driver, documentcategorylabel, "Document Category Label", test);
		highLightEle(driver, documentcategoryvalue, documentcategoryvalue.getText(), test);
		highLightEle(driver, repositorysectiondocumenttypelabel, "Repository Section Document Type Label", test);
		highLightEle(driver, repositorysectiondocumenttypevalue, repositorysectiondocumenttypevalue.getText(), test);
		highLightEle(driver, labelmaindocument, labelmaindocument.getText(), test);
		highLightEle(driver, valuemaindocument, valuemaindocument.getText(), test);
		highLightEle(driver, documentuniquecodelabel2, "Document Uniquecode Label", test);
		highLightEle(driver, uniquecodevalue2, uniquecodevalue2.getText(), test);
		highLightEle(driver, labledocumenttitel, "Document Title Label", test);
		highLightEle(driver, valuedocumenttitle, valuedocumenttitle.getText(), test);
//		highLightEle(driver, labelreferencecode, "Reference Code Label", test);
//		highLightEle(driver, valuereferencecode, valuereferencecode.getText(), test);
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
		click2(maindocumenthyperlink, "Click on Asspcoate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		// TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen should be displayed</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
//		highLightEle(driver, sourcedocumentlabel, "Source Document Label", test);
//		highLightEle(driver, sourcedocumentdownloadhyperlink, sourcedocumentdownloadhyperlink.getText(), test);
//		
//		// click(sourcedocumentdownloadhyperlink, "Clicking Source Document Download
//		// Hyperlink");
		highLightEle(driver, importworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, importworkflowvaluehyperlink, importworkflowvaluehyperlink.getText(), test);
		click2(importworkflowvaluehyperlink, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
//		click(importworkflowvaluehyperlink, "Clicking Import Workflow Hyperlink");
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
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen should displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Close button");
		js.executeScript("arguments[0].scrollIntoView();", importformatevaluehyperlink);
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
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen Should be displayed</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		highLightEle(driver, labelversionnumber, "Version Number Label", test);
		highLightEle(driver, valueversionnumebr, valueversionnumebr.getText(), test);
		highLightEle(driver, documentVersionTypelabel, documentVersionTypelabel.getText(), test);
		scrollToViewElement(documentVersionTypevalue);
		highLightEle(driver, documentVersionTypevalue, documentVersionTypevalue.getText(), test);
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
		js.executeScript("arguments[0].scrollIntoView();", valueapproved);
		highLightEle(driver, labelapproved, "Approved Label", test);
		highLightEle(driver, valueapproved, valueapproved.getText(), test);
		highLightEle(driver, dateapproved, remarksreasonsvalue.getText(), test);
		highLightEle(driver, labelapproverremarksreasons, "Remarkes/Reasons Label", test);
		highLightEle(driver, valueapproverremarksreasons, valueapproverremarksreasons.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", importaudittrailslabel);
		highLightEle(driver, importaudittrailsclosebutton, "Import Audit Trails Close button", test);
		click2(importaudittrailsclosebutton, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Audit Trails screen is displayed.</div>", "Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

	}
}
