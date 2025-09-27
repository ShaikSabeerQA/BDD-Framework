package com.Automation.Pages.Import_Document_Termination_Approval_AuditTrails320V;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.Import_Throubleshoot_Approval_AudiTrails_TestCase320V.ImportTroubleshoot_Reg_Approval_Audit;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.TimeUtil;

public class Import_Termination_AuditTrails extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0124")
	WebElement import_TerminateMenu;

	@FindBy(xpath = "//span[text()='Import Document Termination']/parent::span")
	WebElement import_DocumentTermination_AuditTrailslabel;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement clientsearchbutton;

	@FindBy(id = "PreparationRequest_RepositorybtnClientSearch")
	WebElement buttonClientsearch;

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

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Unique Code']")
	WebElement dropdowndUniqCodelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Reference Code']")
	WebElement dropdowndReferenceCodelabel;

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

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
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
	WebElement referenceCodelabel;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement referenceCodevalue;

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
	WebElement revisionolabel1;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/following-sibling::span")
	WebElement registrationlabel1;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement revisionolabel;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/following-sibling::span")
	WebElement registrationlabel;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]")
	WebElement labeluniquecode;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')]/following-sibling::span)[1]")
	WebElement valueuniquecode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement labelDocumentuniquecode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valueDocumentuniquecode;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement labelDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valueDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]")
	WebElement labelReferenceCode;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]/following-sibling::span")
	WebElement valueReferenceCode;

	@FindBy(xpath = "//label[contains(text(),'Existing Document')]")
	WebElement labelExistingDocument;

	@FindBy(xpath = "//label[contains(text(),'Existing Document')]/following-sibling::span/a")
	WebElement valueExistingDocument;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[1]")
	WebElement documentlistlabel;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td/a")
	WebElement maindocumenthyperlink;

	@FindBy(xpath = "//div[@class='modal-content']/child::div/child::span")
	WebElement buttonCloseExternalDocument;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement labelEffectiveFrom;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement valueEffectiveFrom;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]")
	WebElement reviewBeforelabel;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement reviewBeforevalue;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement changeControlNumberlabel;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement changeControlNumbervalue;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]")
	WebElement reasonslabel;

	@FindBy(xpath = "//label[contains(text(),'Reason(s)')]/following-sibling::span")
	WebElement reasonsvalue;

	@FindBy(xpath = "//div[@id='status-change-events']/h6[@id='status_heading1']")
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

	/*
	 * // Document preparation request-->search by-->arrow
	 *
	 * @FindBy(id = "select2-SearchType-container") WebElement docsearchByDD;
	 *
	 * //
	 */

	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddTopRec;

	@FindBy(xpath = "//td[contains(text(),'Yam_MainDoc')]")
	WebElement searchByTopRec;

	@FindBy(xpath = "//li[text()='Main Document Type']")
	WebElement ddDocsearchBymainDoc;

	@FindBy(xpath = "//li[text()='Description']")
	WebElement ddDescription;

	@FindBy(id = "SrhUniqueCode")
	WebElement docPrepReqLiketxtBox;

	@FindBy(xpath = "//div[@id='SrhDiv2' and contains(text(),'Like')]")
	WebElement docPrepReqLiketxtBox2;

	@FindBy(id = "SrhDescription")
	WebElement docLikeTextBox;

	@FindBy(id = "displayBtn")
	WebElement docPrepReqApplyBtn;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

	@FindBy(xpath = "//th[text()='Main Document Type']")
	WebElement lblmainDocType;

	@FindBy(xpath = "//th[text()='Description']")
	WebElement lbldescription;

	// Document Type
	@FindBy(xpath = "//label[text()=' Document Type ']")
	WebElement lbldocType;

	// document type name
	@FindBy(id = "DocumentTypeLbl")
	WebElement docTypeName;

	// department name
	@FindBy(xpath = "//label[text()=' Department Name ']")
	WebElement lblDeptName;

	// document Version type
	@FindBy(xpath = "//label[@for='PreparationRequest_VersionType']")
	WebElement lblDeptVersionType;

	// New Radio Button
	@FindBy(xpath = "//input[@id='VersionType_0']/..")
	WebElement rdoNewBtn;

	// revision radio button
	@FindBy(xpath = "//label[text()='Revision']")
	WebElement rdorevisionbtn;

	// Document Correction radio button
	@FindBy(xpath = "//input[@id='VersionType_6']/..")
	WebElement documentCorrectionRdoBtn;

	// page Title
	@FindBy(xpath = "//span[text()=' Document Preparation Request ']/../..")
	WebElement pageTitle;;

	// Document Unique Code
	@FindBy(xpath = "//label[text()=' Document Unique Code ']")
	WebElement lblDocUniqueCode;

	// unique code (Running Number)
	@FindBy(id = "UniqueCodeLbl")
	WebElement docUniqueCodeType;

	// Department type label
	@FindBy(xpath = "//label[text()=' Department Type ']")
	WebElement lblDeptType;

	// Department
	@FindBy(xpath = "//label[text()='Department']")
	WebElement deptname;
	// --------------------------------------------------REPOSITORY/SECTION---------------------------------------------------------------------------------------------
	// label repository/section
	@FindBy(xpath = "//label[text()='Repository / Section']")
	WebElement lblRepositoryOrSection;

	// repository/section ADD ITEM BUTTON
	@FindBy(id = "btnModal_PreparationRequest_Repository")
	WebElement btnAddItemrepositoryOrSection;

	// Select value error at repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_Section']/preceding-sibling::span")
	WebElement errSelectValrepositorysection;

	// Document Repository List
	@FindBy(xpath = "//span[text()='Document Repository List']")
	WebElement lblDocRepoList;

	// Search Button repository/section
	@FindBy(id = "PreparationRequest_RepositorybtnClientSearch")
	WebElement btnSearchrepositorysection;

	// advanced search repository/section
	@FindBy(id = "PreparationRequest_RepositorybtnAdvSearch")
	WebElement advancedSearchRepoOrSect;

	// Cross button repository/section
	@FindBy(id = "PreparationRequest_Repository_CloseBtn")
	WebElement btnCrossRepoOrSect;

	// Search by in repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_filterpanel']//label[text()='Search By']")
	WebElement searchbyRepositoryOrSection;

	// Search by drop down in repository/section
	@FindBy(id = "select2-PreparationRequest_Repository_selectDdl-container")
	WebElement dDSearchbyRepositoryOrSection;

	// textBox For Title Search repository/section
	@FindBy(className = "select2-search__field")
	WebElement txtTItlerepositorysection;

	// Document Repository ID repository/section
	@FindBy(xpath = "//li[text()='Document Repository ID']")
	WebElement ddDocRepoID;

	// TITLE in repository/section
	// @FindBy(xpath = "//li[@class='select2-results__option
	// select2-results__option--highlighted' and text()='Title']")
	@FindBy(xpath = "//ul[@id='select2-PreparationRequest_Repository_selectDdl-results']/li[text()='Title']")
	WebElement dDTitleRepoOrSec;

	// FIND label in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_FindTxt']/../label")
	WebElement lblPrepReq_Repo_find;

	// find by text box
	@FindBy(id = "PreparationRequest_Repository_FindTxt")
	WebElement txtBoxfind;

	// record limit in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_RecordLimit']/preceding-sibling::label")
	WebElement lblRecordLimitRepositoryOrSection;

	// record limit text box in repository/section
	@FindBy(id = "PreparationRequest_Repository_RecordLimit")
	WebElement txtRecordLimit;

	// apply button
	@FindBy(id = "PreparationRequest_Repository_DisplayBtn")
	WebElement btnApplyRepoOrSec;

	// label document repository id
	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[1]")
	WebElement lblDocumentRepositoryId;

	// label title repository/section
	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[2]")
	WebElement lblTitle;

	// repository name repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_filterpanel']/following-sibling::div/descendant::tbody/tr/td")
	WebElement lblrepoName;

	// Section list repository/section
	@FindBy(xpath = "//span[text()='Section List']")
	WebElement lblSecList;

	// section list cross button
	@FindBy(id = "PreparationRequest_Repository_Section_CloseBtn")
	WebElement btnCrossSecList;

	// section id label repository/section
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_Repository_Section']/div/table/thead/tr/th[text()='Section ID']")
	WebElement lblSectionID;

	// section title repository/section
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_Repository_Section']/div/table/thead/tr/th[text()='Section Title']")

	WebElement lblSectionTitle;

	// radio button repository/section
	@FindBy(xpath = "(//input[@name='recordSelection'])[1]")
	WebElement rdoRepoOrSec;

	// cancel button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_cancelBtn")
	WebElement btnCancel;

	// add button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_selectBtn")
	WebElement btnAddSectionList;

	// --------------------------------------------EXISTING VERSION
	// DOCUMENT-------------------------------------------------------------------------------------------------------------------------------------------------------

	// Existing version document label
	@FindBy(xpath = "//label[text()=' Existing Version Document ']")
	WebElement lblExtDocVersion;

	// Existing version Document---->ADD Item
	@FindBy(id = "btnModal_PreparationRequest_PrevVerPreReq")
	WebElement existingVersionDocumentAddItem;

	// existing version document SELECT VALUE ERROR
	@FindBy(xpath = "//span[@id='PreparationRequest_PrevVerPreReqAulId-error' and text()='Select Value']")
	WebElement selectVluErrExistingVersionDocument;

	// ERROR MESSAGE : when we not select repository/section before going into
	// existing version document(MODIFICATION REQUIRED)
	@FindBy(xpath = "//span[text()='Select Value For: Repository / Section']")
	WebElement errMsg;

	// Document list label Existing version document
	@FindBy(xpath = "//span[text()='Document List']")
	WebElement lblDocListExiVerDoc;

	// search button Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReqbtnClientSearch")
	WebElement btnSearchExiVerDoc;

	// Advanced search Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReqbtnAdvSearch")
	WebElement btnAdvancedExiVerDoc;

	// close button Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_CloseBtn")
	WebElement btnCloseExiVerDoc;

	// Search by in Existing version document
	@FindBy(xpath = "//select[@id='PreparationRequest_PrevVerPreReq_selectDdl']/../label")
	WebElement searchBYExiVerDoc;

	// search by drop down Existing version document
	@FindBy(xpath = "//span[text()='Document Unique Code']")
	WebElement ddSearchByExiVerDoc;

	// drop down document unique code Existing version document
	@FindBy(xpath = "//li[text()='Document Unique Code']")
	WebElement ddDocUniqCodeExiVerDoc;

	// drop down document title Existing version document
	@FindBy(xpath = "//li[text()='Document Title']")
	WebElement ddDocTitleExiVerDoc;

	// find label in Existing version document
	@FindBy(xpath = "//input[@id='PreparationRequest_PrevVerPreReq_FindTxt']/preceding-sibling::label")
	WebElement lblfndInExiVerDoc;

	// find text box Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_FindTxt")
	WebElement txtFindByExiVerDoc;

	// Document Unique code label
	@FindBy(xpath = "//th[text()='Document Unique Code']")
	WebElement lblDocUniqCodeExiVerDoc;

	@FindBy(xpath = "//input[@id='PreparationRequest_PrevVerPreReq_RecordLimit']/preceding-sibling::label")
	WebElement recordLimitExiVerDoc;

	// record in limit text box Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_RecordLimit")
	WebElement txtRecordLimitExiVerDoc;

	@FindBy(id = "PreparationRequest_PrevVerPreReq_DisplayBtn")
	WebElement existingVerDocApplyBtn;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/child::tr/child::td[text()='No Data Available in Table']")
	WebElement NoDataAvailableinTablelabel;

	@FindBy(id = "PreparationRequest_PrevVerPreReq_cancelBtn")
	WebElement buttonCancel;

	public void ImportTerminationAuditTrials(String UniquecodeLabelapp, String docTitlelabelapp, String doctitleapp)
			throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Audit Trails Menu should be displayed.</div>",
				"<div><b>*</b> Document Manager Menu.</div><div><b>*</b> Audit Trails Menu is displayed.</div>",
				"Document Manager Menu");
		js.executeScript("arguments[0].scrollIntoView();", auditTrails);
		highLightEle(driver, auditTrails, "Audit Trails Menu", test);
		click2(auditTrails, "Click on Audit Trails Menu.",
				"<div><b>*<b> Audit Trails Menu should be clicked.</div><div><b>*</b> List of menus should be displayed.</div><div><b>*</b> Import Document Termination Menu should be available.</div>",
				"Audit Trails Menu.</div><div><b>*</b> List of menus are displayed.</div><div><b>*</b> Import Document Termination Menu is available.</div>",
				"Import Document Termination Menu");
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", import_TerminateMenu);
		highLightEle(driver, import_TerminateMenu, "Import Troubleshoot Menu", test);
		click2(import_TerminateMenu, "Click on Import Document Termination Menu.",
				"<div><b>*</b> Import Document Termination Menu should be clicked.</div><div><b>*</b> Import Document Termination Audit Trails screen should be displayed.</div>",
				"Audit Trails Menu.</div><div><b>*</b> Import Document Termination Audit Trails screen is displayed.</div>",
				"Import Document Termination Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, import_DocumentTermination_AuditTrailslabel,
				"Import Document Termination Audit Trails Label", test);
		highLightEle(driver, clientsearchbutton, "Client Search button", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		String uniquecode = ImportTroubleshoot_Reg_Approval_Audit.mainDocUniqueCode;
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered and displayed in a textbox.</div>",
				"Unique Code.</div>", "Search this page textbox");

		click2(advancesearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(advancesearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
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
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Label", test);
		highLightEle(driver, dropdowndUniqCodelabel, "Document UniqCode Label", test);
		highLightEle(driver, dropdowndocumentTitlelabel, "Document Title Label", test);
		highLightEle(driver, dropdownInitiatedBetweenlabel, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);

		click2(dropdowndAppTopRecords, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);

		String uniquecode1 = ImportTroubleshoot_Reg_Approval_Audit.mainDocUniqueCode;
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode1,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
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
		click2(dropdowndocumentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option.</div><div><b>*</b> Document Title textbox is displayed.</div>",
				"Document Title option");
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Title into 'Document Title' textbox.",
				doctitleapp,
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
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
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);

//		String uniquecode2 = ImportTermination_Reg_Approval_Audit.mainDocUniqueCode;
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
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
		click2(valueImportTroubleshootAuditUniquecode, "Click on Unique Code value.",
				"<div><b>*</b> Unique Code value should be clicked.</div><div><b>*</b> Import Document Termination - Audit Trails screen should be displayed.</div>",
				"Unique Code value.</div><div><b>*</b> Import Document Termination - Audit Trails screen is displayed.</div>",
				"Unique Code value.");
		driver.switchTo().frame(0);
		highLightEle(driver, labelImportTroubleshootAuditTrailslabel, "Import Troubleshoot AuditTrails Label", test);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, labeluniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueuniquecode, valueuniquecode.getText(), test);
		highLightEle(driver, labelDocumentuniquecode, "Document Unique Code Label", test);
		highLightEle(driver, valueDocumentuniquecode, valueDocumentuniquecode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
//		highLightEle(driver, labelReferenceCode, "Reference Code Label", test);
//		highLightEle(driver, valueReferenceCode, valueReferenceCode.getText(), test);
		highLightEle(driver, labelExistingDocument, "Existing Document Label", test);
		highLightEle(driver, valueExistingDocument, "Existing Document View Hyperlink", test);
		TimeUtil.shortWait();
		click2(valueExistingDocument, "Click on Existing Document 'View' hyperlink.",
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
		click2(buttonCloseExternalDocument, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Document Termination - Audit Trails screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Document Termination - Audit Trails screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		highLightEle(driver, labelEffectiveFrom, "Effective From Label", test);
		highLightEle(driver, valueEffectiveFrom, valueEffectiveFrom.getText(), test);
		highLightEle(driver, reviewBeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewBeforevalue, reviewBeforevalue.getText(), test);
		highLightEle(driver, changeControlNumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changeControlNumbervalue, changeControlNumbervalue.getText(), test);
		highLightEle(driver, reasonslabel, "Reason(s) Label", test);
		highLightEle(driver, reasonsvalue, reasonsvalue.getText(), test);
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
		click2(closebuttonAuditTrails, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Document Termination Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Document Termination Audit Trails screen is displayed.</div>",
				"Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

//...........................Annexure Audit Trails..........................................................................................................

		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndUniqCodelabel, "SearchBy Dropdown Uniquecode", test);
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);

		String AssociateDocUniqueCode = ImportTroubleshoot_Reg_Approval_Audit.AssociateDocUniqueCode;
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", AssociateDocUniqueCode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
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
//		highLightEle(driver, referenceCodelabel, "Reference Code Label", test);
//		highLightEle(driver, referenceCodevalue, referenceCodevalue.getText(), test);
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
		click2(valueImportTroubleshootAuditUniquecode, "Click on Unique Code value.",
				"<div><b>*</b> Unique Code value should be clicked.</div><div><b>*</b> Import Document Termination - Audit Trails screen should be displayed.</div>",
				"Unique Code value.</div><div><b>*</b> Import Document Termination - Audit Trails screen is displayed.</div>",
				"Unique Code value.");
		driver.switchTo().frame(0);
		highLightEle(driver, labelImportTroubleshootAuditTrailslabel, "Import Troubleshoot AuditTrails Label", test);
		highLightEle(driver, closebuttonAuditTrails, "Close button", test);
		highLightEle(driver, revisionolabel, "Revision Number Label", test);
		highLightEle(driver, registrationlabel, registrationlabel.getText(), test);
		highLightEle(driver, labeluniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueuniquecode, valueuniquecode.getText(), test);
		highLightEle(driver, labelDocumentuniquecode, "Document Unique Code Label", test);
		highLightEle(driver, valueDocumentuniquecode, valueDocumentuniquecode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
		highLightEle(driver, labelExistingDocument, "Existing Document Label", test);
		highLightEle(driver, valueExistingDocument, "Existing Document View Hyperlink", test);
		TimeUtil.shortWait();
		click2(valueExistingDocument, "Click on Existing Document 'View' hyperlink.",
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
		click2(buttonCloseExternalDocument, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Document Termination - Audit Trails screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Document Termination - Audit Trails screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		highLightEle(driver, labelEffectiveFrom, "Effective From Label", test);
		highLightEle(driver, valueEffectiveFrom, valueEffectiveFrom.getText(), test);
		highLightEle(driver, reviewBeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewBeforevalue, reviewBeforevalue.getText(), test);
		highLightEle(driver, changeControlNumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changeControlNumbervalue, changeControlNumbervalue.getText(), test);
		highLightEle(driver, reasonslabel, "Reason(s) Label", test);
		highLightEle(driver, reasonsvalue, reasonsvalue.getText(), test);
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
		click2(closebuttonAuditTrails, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Document Termination Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Document Termination Audit Trails screen is displayed.</div>",
				"Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

	}

}
