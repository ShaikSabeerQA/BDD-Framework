package com.Automation.Pages.Import_Throubleshoot_Approval_AudiTrails_TestCase_310V;

import java.util.HashMap;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ImportRegistration_Approvaland_AuditTrails_Testcase_310.Import_Registration_Approval_Audit_Trails_310V;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class ImportTroubleshoot_Reg_Approval_Audit_310V extends ActionEngine {
	public static String initMainDocUniqueCode = "";
	public static String initAssociateDocUniqueCode = "";
	public static String mainDocUniqueCode;
	public static String AssociateDocUniqueCode;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

	}

	public static String getMainDocUniqueCode2() {// Accessor

		return AssociateDocUniqueCode;

	}

	public static void setAssociateDocUniqueCode2(String AssociateDocUniqueCode) {// Mutator

		initAssociateDocUniqueCode = AssociateDocUniqueCode;

	}

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = LocatorsRepository.DM_ReInitiate)
	WebElement ReInitiationMenu;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0125")
	WebElement import_TroubleshootMenu;

	@FindBy(id = "DMS_Document Manager_Transactions_MENU0125")
	WebElement import_TroubleshootMenutransctions;

	// ....................................................Import Troubleshoot
	// Registration.......................................................................

	@FindBy(xpath = "//span[text()='Import Troubleshoot']/parent::span")
	WebElement labelImportTroubleshootDocumentList;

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

	// Total Records Count close button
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

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Document Unique Code']")
	WebElement documentUniquecodeLabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[1]")
	WebElement documentUniquecodeValue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Document Title']")
	WebElement documentTitleLabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[2]")
	WebElement documentTitleValue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Document Type']")
	WebElement documentTypeLabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[3]")
	WebElement documentTypeValue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[text()='Version Number']")
	WebElement versionNumberLabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[4]")
	WebElement versionNumberValue;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement importTroubleshootRegistrationinitiationLabel;

	@FindBy(xpath = "//button[@id='btnSubmit_1']/following-sibling::button")
	WebElement importTroubleshootViewexistingbutton;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button[@id='btnSubmit_1']")
	WebElement importTroubleshootSubmitgbutton;

	@FindBy(xpath = "//label[@class='title-heading' and text()='Unique Code']")
	WebElement labelUniquecode;

	@FindBy(xpath = "//label[@class='title-heading' and text()='Unique Code']/following-sibling::span/following-sibling::input")
	WebElement valueUniquecode;

	@FindBy(xpath = "//label[text()='Document Category']")
	WebElement DocumentCategorylabel;

	@FindBy(xpath = "//label[text()='Main Document Type']")
	WebElement MainDocumentTypelabel;

	@FindBy(xpath = "//label[text()='Associated Document Type']")
	WebElement AssociateDocumentTypelabel;

	@FindBy(xpath = "//label[text()='Unique Code Definition']")
	WebElement uniquecodedefinationlabel;

	@FindBy(xpath = "(//label[text()='Main Document Type'])[2]")
	WebElement mainDocumentTypelabel;

	@FindBy(xpath = "//label[@id='MainDocumentType']")
	WebElement mainDocumentTypeValue;

	@FindBy(xpath = "//label[text()='Main Document']")
	WebElement labelMainDocument;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocumentCodeDiv")
	WebElement valueMainDocument;

	@FindBy(id = "btnModal_ImportTroubleShoot_Imp1_MainDocument")
	WebElement mainDocumentAddbutton;

	@FindBy(xpath = "//span[text()='Main Document(s) List']/parent::span")
	WebElement labelMainDocumentslist;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocumentbtnClientSearch")
	WebElement buttonClientsearch;

	@FindBy(xpath = "//div[@id='MainDocListTab_filter']/child::label/child::input")
	WebElement textboxClientsearch;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocumentbtnAdvSearch")
	WebElement buttonAdvancesearch;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocument_CloseBtn")
	WebElement buttonCross;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchby;

	@FindBy(xpath = "//span[@class='select2-selection__rendered']")
	WebElement dropdownSearchby;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dropdownSearchbytextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[@class='select2-results__option']")
	WebElement dropdownSearchbyDocumentTitle;

	@FindBy(xpath = "//span[@class='select2-results']/descendant::li[1]")
	WebElement dropdownSearchbyDocumentUniqueCode;

	@FindBy(xpath = "//label[text()='Find']")
	WebElement labelFind;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocument_FindTxt")
	WebElement findTextbox;

	@FindBy(xpath = "//label[text()='Records Limit']")
	WebElement labelRecords;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocument_RecordLimit")
	WebElement recordsTextbox;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocument_DisplayBtn")
	WebElement buttonApply;

	@FindBy(xpath = "//table[@id='MainDocListTab']/thead/child::tr/child::th[1]")
	WebElement labelDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='MainDocListTab']/thead/child::tr/child::th[2]")
	WebElement labelDocumentTitle;

	@FindBy(xpath = "//tbody/child::tr/child::td[1]")
	WebElement valueDocumentUniqueCode;

	@FindBy(xpath = "//tbody/child::tr/child::td/child::input")
	WebElement radiobuttonDocumentUniqueCode;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocument_cancelBtn")
	WebElement cancelbutton;

	@FindBy(id = "ImportTroubleShoot_Imp1_MainDocument_selectBtn")
	WebElement addbutton;

	@FindBy(xpath = "//div[@class='grid-stack-item-content']/child::label[text()='Associated Document Type']")
	WebElement labelAssociateDocumentType;

	@FindBy(id = "AssDocumnetType")
	WebElement valueAssociateDocumentType;

	// New Radio Button
	@FindBy(id = "userdefined")
	WebElement uniquecodedefinationlabelvalue;

	@FindBy(xpath = "//label[text()='Document']")
	WebElement labelDocument;

	@FindBy(xpath = "//label[text()='Document']/following-sibling::div/child::a")
	WebElement hyperlinkView;

	@FindBy(xpath = "//label[text()='Document Version Type']")
	WebElement documentversiontypelabel;

	@FindBy(xpath = "//label[text()='Document Version Type']/following-sibling::div/label")
	WebElement documentversiontypevalue;

	@FindBy(xpath = "//label[text()='Existing Document']")
	WebElement lblExternalDoc;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "//label[text()='Choose File']")
	WebElement choosefileUpldFile;

	// label source document main
	@FindBy(xpath = "//label[text()='Source Document (Only Word Doc.)']")
	WebElement sourceDocumentMain;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "(//label[text()='Choose File'])[2]")
	WebElement choosefileUpldFile2;

	@FindBy(xpath = "//label[@for='ImportTroubleShoot_Imp1_ExtraFieldList_0__CaptionValue']")
	WebElement labelParameters;

	@FindBy(xpath = "//input[@id='ImportTroubleShoot_Imp1_ExtraFieldList_0__CaptionValue']")
	WebElement valueParameters;

	// label effective form
	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement effectivefromlabel;

	// text box effective frome
	@FindBy(id = "ImportTroubleShoot_Imp1_EffectiveDate_display")
	WebElement effectivefromtextbox;

	@FindBy(xpath = "//label[@for='ImportTroubleShoot_Imp1_ReviewRequired']")
	WebElement labelReviewRequired;

	@FindBy(xpath = "//input[@id='RevReqRBL_0']/following-sibling::label")
	WebElement reviewRequiredYESlabel;

	@FindBy(xpath = "//input[@id='RevReqRBL_1']/following-sibling::label")
	WebElement reviewRequiredNOlabel;

	// review required radio button yes
	@FindBy(xpath = "//input[@id='RevReqRBL_0']/parent::div")
	WebElement radio_Yes_ReviewRequiredPublish;

	// review required radio button No
	@FindBy(xpath = "//input[@id='RevReqRBL_1']/parent::div")
	WebElement radio_No_ReviewRequiredPublish;

	// label review before
	@FindBy(xpath = "//label[@for='ImportTroubleShoot_Imp1_ReviewDate']")
	WebElement labelReviewbefore;

	// review befor textBox
	@FindBy(id = "ImportTroubleShoot_Imp1_ReviewDate_display")
	WebElement textBoxReviewBfrPublish;

	// calender icon review befor
	@FindBy(id = "ImportTroubleShoot_Imp1_ReviewDate_btn")
	WebElement iconCalReviewbeforePublish;

	// calender icon at effective from
	@FindBy(id = "ImportTroubleShoot_Imp1_EffectiveDate_btn")
	WebElement effectiveformcalendericon;

	@FindBy(xpath = "//div[@class='daterangepicker ltr auto-apply show-ranges single openscenter show-calendar']")
	WebElement datePickerId;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li[text()='Today'])[1]")
	WebElement todaybutton;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li/following-sibling::li[text()='Yesterday'])[1]")
	WebElement yesterdaybutton;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li[text()='Today'])[2]")
	WebElement todaybutton2;

	@FindBy(xpath = "(//div[@class='ranges'])[2]/ul/li[text()='Yesterday']")
	WebElement yesterdaybutton2;

	@FindBy(xpath = "(//td[@data-title='r3c1'])[3]")
	WebElement nextDayDate;

	@FindBy(xpath = "(//td[@data-title='r3c2'])[3]")
	WebElement dateBeyondSRBfr;

	@FindBy(xpath = "(//th[@class='next available'])[3]")
	WebElement nextMonth;

	@FindBy(xpath = "(//div[@class='ranges'])[2]/child::ul/child::li[2]")
	WebElement reviewyesterdaybutton2;

	@FindBy(xpath = "(//div[@class='ranges'])[2]/child::ul/child::li")
	WebElement reviewtoday;

	@FindBy(xpath = "//label[@for='ImportTroubleShoot_Imp1_RevisionChangeDetailss']")
	WebElement revisionchnagedetailslabel;

	@FindBy(xpath = "//label[@for='ImportTroubleShoot_Imp1_RevisionChangeDetailss']/following-sibling::div/child::textarea")
	WebElement revisionchnagedetailsvalue;

	@FindBy(xpath = "//label[@for='ImportTroubleShoot_Imp1_ChangeControlNumber']/following-sibling::div/child::input")
	WebElement changecontrolnumbervalue;

	@FindBy(xpath = "//label[@for='ImportTroubleShoot_Reasons']")
	WebElement labelReasons;

	@FindBy(id = "ImportTroubleShoot_Reasons")
	WebElement valueReasons;

	// ..........................Approval...........................................................................

	@FindBy(xpath = "//a[text()='Approval']")
	WebElement importTroubleshootApprovalMenu;

	@FindBy(id = "DMS_Document Manager_Approval_MENU0125")
	WebElement importTroubleshootMenu;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement labelImportTroubleshootApprovalTasks;

	@FindBy(xpath = "//span[text()='Import Troubleshoot']/parent::div")
	WebElement ImportTroubleshootApprovalTasks320label;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement labelImportTroubleshootApprovalUniquecode;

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

	@FindBy(xpath = "//textarea[@id='ImportTroubleShoot_Remarks']")
	WebElement ReInitRemarks;

	@FindBy(xpath = "//label[contains(text(),'Main Document Type')]/following-sibling::span")
	WebElement valuemaindocumenttype;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]")
	WebElement labelmaindocument;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]/following-sibling::span")
	WebElement valuemaindocument;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement documentuniquecodelabel;

	@FindBy(xpath = "//*[@id='DMS_Document Manager_Re-initiate']/li/a[text()='Import Troubleshoot']")
	WebElement ReIni_import_TroubleshootMenu;
	
	
	
	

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
	WebElement valuedocumenttitle2;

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

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/child::a[text()='View'][1]")
	WebElement viewHyperlink;

	@FindBy(xpath = "//*[@id='CompareTRN']/div[2]/div/div[7]/div/div/div/span/a")
	WebElement viewHyperlink2;

	@FindBy(xpath = "//*[@id='CompareTRN']/div[2]/div/div[8]/div/div/div/span/a")
	WebElement viewHyperlink3;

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

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[2]/div[1]/div[1]/div[1]/span[1]")
	WebElement btnCloseExternalDocAudit;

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

	@FindBy(xpath = "//label[contains(text(),'Import Format')]/following-sibling::span/a[text()='PTC_Format']")
	WebElement importformatevaluehyperlink;

	@FindBy(xpath = "(//span[@id='PreviewCloseBtn'])[1]")
	WebElement importformateclosebutton;

	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement importformatclosebutton;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]")
	WebElement versionnumberlabel;

	@FindBy(xpath = "//label[text()='Version Number']/following-sibling::div/child::input")
	WebElement versionnumbervalue;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement versionnumbervalueMain;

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

	@FindBy(xpath = "//label[@for='ImportTroubleShoot_Remarks']")
	WebElement labelReInitRemarks;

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
	@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea")
	WebElement textboxResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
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

	@FindBy(xpath = "//*[@id='ListTabStd']/tbody/tr[1]/td/input")
	WebElement approvedradiobutton;

	@FindBy(id = "Remarks_cancelBtn")
	WebElement buttonRemarksCancel;

	@FindBy(id = "Remarks_selectBtn")
	WebElement buttonAddRemarks;

	@FindBy(xpath = "(//div[@class='sub-page-layout-footer-actions'])[2]/child::button")
	WebElement submitbutton;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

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

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-name-1-1']")
	WebElement valueapproved;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-1']")
	WebElement dateapproved;

	@FindBy(xpath = "//span[@id='event-text-1-1']")
	WebElement labelapproverremarksreasons;

	@FindBy(xpath = "//span[@id='event-text-1-1']/following-sibling::p[@id='progress-reports-1-1']")
	WebElement valueapproverremarksreasons;

	@FindBy(xpath = "//input[@id='ImportTroubleShoot_ExternalFile']")
	WebElement externaldoc_Upload;

	@FindBy(xpath = "//input[@id='ImportTroubleShoot_SourceFile']")
	WebElement sourcefile_Upload;

	@FindBy(xpath = "//span[@class='float-left  field-validation-valid']//following-sibling::button")
	WebElement ReInitSubmitBtn;

	@FindBy(xpath = "//*[@id='ImportTroubleShoot_Imp1_EffectiveDate_display']")
	WebElement getEffectiveDate;

	public ImportTroubleshoot_Reg_Approval_Audit_310V() {
		PageFactory.initElements(driver, this);
	}

	// ...................................................Import Troubleshoot
	// Registration.....................................................................................

	public void ImportTroubleshoot_RegistrationMain_310(HashMap<String, String> testData) throws Throwable {

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(transactionMenu, "Click on Transactions Menu.",
				"<div><b>*</b> Transaction Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Transaction Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Transaction Menu");
		scrollToViewElement(import_TroubleshootMenutransctions);

		click2(import_TroubleshootMenutransctions, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Document List screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		// ..............................................Main
		// Document.........................................................................................................//

		String uniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode;

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");

		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code' textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(documentUniquecodeValue, "Click on 'Document Unique Code value.",
				"<div><b>*</b> Document Unique value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen is displayed.</div>",
				"Document Unique Code value");

		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("changeUcode"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");

		sendKeys(previousdocumentnumbervalue, "Enter valid data into Previous Document Number textbox.",
				testData.get("changeUcode"),
				"Valid data should be entered and displayed in Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(hyperlinkView);

		click2(hyperlinkView, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));

		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();

		TimeUtil.shortWait();
		scrollToViewElement(versionnumbervalue);

		TimeUtil.shortWait();
		click2(effectiveformcalendericon, "Click on effective from calender icon.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");

		scrollToViewElement(radio_Yes_ReviewRequiredPublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextMonth, "Click on NextMonth button.",
				"<div><b>*</b> NextMonth button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth button.</div><div>* NextMonth date is selected.", "Next Month button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");

		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");

		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in Change Control Number textbox.", "Change Control Number",
				"Change Control Number textbox");

		sendKeys(valueReasons, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Valid data should be entered and displayed in Reason(s) textbox.", "Reason(s)", "Reason(s) textbox");

		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		TimeUtil.shortWait();
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");

		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*<b> Import Troubleshoot Document List screen is displayed.</div>",
				"Done button");
	}

	// ...................................................// Import Troubleshoot
	// Registration Approval
	// //.....................................................................................

	public void ImportTroubleshoot_RegistrationApprovalMain_310(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Approval Menu should be displayed.</div>",
				"<div><b>*</b> Document Manager Menu.</div><div><b>*</b> Approval Menu is displayed.</div>",
				"Document Manager Menu");

		click2(importTroubleshootApprovalMenu, "Click on Approval Menu.",
				"<div><b>*</b> Approval Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Approval Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Approval Menu");

		click2(importTroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.<div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		// ..............................Main
		// Document......................................................................

		String uniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.mainDocUniqueCode;
		// String uniquecode = "Imbruvica_M7377-000-T1";
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(valueImportTroubleshootApprovalUniquecode, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registrtion Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");

		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		scrollToViewElement(versionnumberlabel);

		scrollToViewElement(revisionchangedetailsvalue);

		scrollToViewElement(finalstatusinitiatedlabel);

		scrollToViewElement(radiobuttonApprove);

		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");

		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");

		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");

		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");

		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		TimeUtil.shortWait();

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Done button");
		TimeUtil.mediumWait();
	}

	// .................................................// Annexure Registration
	// //......................................................................................................//

	public void ImportTroubleshoot_RegistrationAssociate_310(HashMap<String, String> testData) throws Throwable {

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(transactionMenu, "Click on Transactions Menu.",
				"<div><b>*</b> Transaction Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Transaction Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Transaction Menu");
		scrollToViewElement(import_TroubleshootMenutransctions);

		click2(import_TroubleshootMenutransctions, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Document List screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");

		String assuniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode2;
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code'textbox.",
				assuniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(documentUniquecodeValue, "Click on 'Document Unique Code value.",
				"<div><b>*</b> Document Unique value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen is displayed.</div>",
				"Document Unique Code value");

		click2(mainDocumentAddbutton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");

		click2(dropdownSearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Option to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Option to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");

		click2(dropdownSearchbyDocumentUniqueCode, "Click on Documnt Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");

		String uniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode;
		sendKeys(findTextbox, "Enter valid Document Unique Code into Find textbox.", uniquecode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");

		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(radiobuttonDocumentUniqueCode, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Radio button should be Selected.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Radio button is Selected.</div><div><b>*</b> Add button is enabled.</div>",
				"Document Unique Code value radio button.");

		click2(addbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Troubleshoot Registration initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Troubleshoot Registration initiation screen is displayed.</div>",
				"Add button");

		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("changeUcode"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");

		sendKeys(previousdocumentnumbervalue, "Enter valid data into Previous Document Number textbox.",
				testData.get("changeUcode"),
				"Valid data should be entered and displayed in Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(hyperlinkView);

		click2(hyperlinkView, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));

		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		scrollToViewElement(versionnumebrvalue1);

		TimeUtil.shortWait();
		click2(effectiveformcalendericon, "Click on effective from calender icon.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");

		scrollToViewElement(radio_Yes_ReviewRequiredPublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextMonth, "Click on NextMonth button.",
				"<div><b>*</b> NextMonth button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth button.</div><div>* NextMonth date is selected.", "Next Month button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");

		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");

		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in Change Control Number textbox.", "Change Control Number",
				"Change Control Number textbox");

		sendKeys(valueReasons, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Valid data should be entered and displayed in Reason(s) textbox.", "Reason(s)", "Reason(s) textbox");

		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		TimeUtil.shortWait();
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} Along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} Along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		AssociateDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + AssociateDocUniqueCode);
		setMainDocUniqueCode(initAssociateDocUniqueCode = AssociateDocUniqueCode);
		System.out.println("initAssociateDocUniqueCode=" + AssociateDocUniqueCode);

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*<b> Import Troubleshoot Document List screen is displayed.</div>",
				"Done button");
	}
	// ...................................................// Import Troubleshoot
	// Registration Approval
	// //.....................................................................................

	public void ImportTroubleshoot_RegistrationApprovalAssociate_310(HashMap<String, String> testData)
			throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Approval Menu should be displayed.</div>",
				"<div><b>*</b> Document Manager Menu.</div><div><b>*</b> Approval Menu is displayed.</div>",
				"Document Manager Menu");

		click2(importTroubleshootApprovalMenu, "Click on Approval Menu.",
				"<div><b>*</b> Approval Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Approval Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Approval Menu");

		click2(importTroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.<div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);
		String assuniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.AssociateDocUniqueCode;

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(valueImportTroubleshootApprovalUniquecode, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registrtion Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");

		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		scrollToViewElement(versionnumebrvalue2);

		scrollToViewElement(revisionchangedetailsvalue);

		scrollToViewElement(finalstatusinitiatedlabel);

		scrollToViewElement(radiobuttonApprove);

		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");

		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");

		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");

		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");

		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		TimeUtil.shortWait();

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Done button");
	}

//......................Import Troubleshoot AuditTrails......................................................................//		
	public void ImportThroubleshoot_AuditTrails_310(HashMap<String, String> testData) throws Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagerAuditTrailsmenu_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrailsmenu_AR.getValue(), "document Manager Menu");
		scrollToViewElement(auditTrails);

		click2(auditTrails, "Click on Audit Trails Menu.",
				"Audit Trails Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Audit Trails Menu.</div><div><b>*</b> List of Menus is displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Audit Trails Menu");
		scrollToViewElement(import_TroubleshootMenu);

		click2(import_TroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		String uniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.mainDocUniqueCode;

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(valueImportTroubleshootAuditUniquecode, "Click on Document Unique Code value",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value");
		driver.switchTo().frame(0);

		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAudit, "Click on Document Preview close(X) button.",
				"<div><b>*</b> Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAudit, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		scrollToViewElement(versionnumberlabel);
		scrollToViewElement(finalstatusinitiatedlabel);

		scrollToViewElement(closebuttonAuditTrails);

		click2(closebuttonAuditTrails, "Click on Close(X)icon.",
				"<div><b>*</b> Close(X)icon should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.</div>",
				"Close(X)icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

//............................................// Annexure Audit Trails //....................................................................
		TimeUtil.shortWait();

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		String assuniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.AssociateDocUniqueCode;
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(valueImportTroubleshootAuditUniquecode, "Click on Document Unique Code value",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value");
		driver.switchTo().frame(0);

		scrollToViewElement(documentlabel);

		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAudit, "Click on Document Preview close(X) button.",
				"<div><b>*</b> Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAudit, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		scrollToViewElement(versionnumberlabel);

		scrollToViewElement(finalstatusinitiatedlabel);

		scrollToViewElement(closebuttonAuditTrails);

		click2(closebuttonAuditTrails, "Click on Close(X)icon.",
				"<div><b>*</b> Close(X)icon should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.</div>",
				"Close(X)icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

	}
	// ............50Mb upload document
	// method//...................................................................

	public void Upload50MB_ImportTroubleshoot_RegistrationMain_310(HashMap<String, String> testData) throws Throwable {

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(transactionMenu, "Click on Transactions Menu.",
				"<div><b>*</b> Transaction Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Transaction Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Transaction Menu");
		scrollToViewElement(import_TroubleshootMenutransctions);

		click2(import_TroubleshootMenutransctions, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Document List screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		// ..............................................Main
		// Document.........................................................................................................//

		String uniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode;

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");

		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code' textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(documentUniquecodeValue, "Click on 'Document Unique Code value.",
				"<div><b>*</b> Document Unique value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen is displayed.</div>",
				"Document Unique Code value");

		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("changeUcode"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");

		sendKeys(previousdocumentnumbervalue, "Enter valid data into Previous Document Number textbox.",
				testData.get("changeUcode"),
				"Valid data should be entered and displayed in Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");

		scrollToViewElement(labelDocument);

		click2(hyperlinkView, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload50MB"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(versionnumbervalue);

		TimeUtil.shortWait();
		click2(effectiveformcalendericon, "Click on effective from calender icon.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");

		scrollToViewElement(radio_Yes_ReviewRequiredPublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextMonth, "Click on NextMonth button.",
				"<div><b>*</b> NextMonth button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth button.</div><div>* NextMonth date is selected.", "Next Month button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");

		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");

		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in Change Control Number textbox.", "Change Control Number",
				"Change Control Number textbox");

		sendKeys(valueReasons, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Valid data should be entered and displayed in Reason(s) textbox.", "Reason(s)", "Reason(s) textbox");

		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");

		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*<b> Import Troubleshoot Document List screen is displayed.</div>",
				"Done button");
	}

	public void Upload50MB_ImportTroubleshoot_RegistrationAssociate_310(HashMap<String, String> testData)
			throws Throwable {

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(transactionMenu, "Click on Transactions Menu.",
				"<div><b>*</b> Transaction Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Transaction Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Transaction Menu");
		scrollToViewElement(import_TroubleshootMenutransctions);

		click2(import_TroubleshootMenutransctions, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Document List screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");

		String assuniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode2;
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code'textbox.",
				assuniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(documentUniquecodeValue, "Click on 'Document Unique Code value.",
				"<div><b>*</b> Document Unique value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen is displayed.</div>",
				"Document Unique Code value");

		click2(mainDocumentAddbutton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");

		click2(dropdownSearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Option to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Option to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");

		click2(dropdownSearchbyDocumentUniqueCode, "Click on Documnt Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");

		String uniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode;
		sendKeys(findTextbox, "Enter valid Document Unique Code into Find textbox.", uniquecode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");

		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(radiobuttonDocumentUniqueCode, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Radio button should be Selected.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Radio button is Selected.</div><div><b>*</b> Add button is enabled.</div>",
				"Document Unique Code value radio button.");

		click2(addbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Troubleshoot Registration initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Troubleshoot Registration initiation screen is displayed.</div>",
				"Add button");

		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("changeUcode"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");

		sendKeys(previousdocumentnumbervalue, "Enter valid data into Previous Document Number textbox.",
				testData.get("changeUcode"),
				"Valid data should be entered and displayed in Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(labelDocument);

		click2(hyperlinkView, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload50MB"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		scrollToViewElement(versionnumebrvalue1);

		TimeUtil.shortWait();
		click2(effectiveformcalendericon, "Click on effective from calender icon.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");

		scrollToViewElement(radio_Yes_ReviewRequiredPublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextMonth, "Click on NextMonth button.",
				"<div><b>*</b> NextMonth button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth button.</div><div>* NextMonth date is selected.", "Next Month button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");

		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");

		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in Change Control Number textbox.", "Change Control Number",
				"Change Control Number textbox");

		sendKeys(valueReasons, "Enter valid data into Reason(s) textbox.", testData.get("reasons"),
				"Valid data should be entered and displayed in Reason(s) textbox.", "Reason(s)", "Reason(s) textbox");

		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} Along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} Along with Done button.</div>",
				"Proceed button");

		saveUniqueCode(driver, Confirmationtext);
		AssociateDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + AssociateDocUniqueCode);
		setMainDocUniqueCode(initAssociateDocUniqueCode = AssociateDocUniqueCode);
		System.out.println("initAssociateDocUniqueCode=" + AssociateDocUniqueCode);

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*<b> Import Troubleshoot Document List screen is displayed.</div>",
				"Done button");

	}

	// Import Troubleshoot Registration Return

	public void ImportTroubleshoot_Registration_Return_Main_310(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Approval Menu should be displayed.</div>",
				"<div><b>*</b> Document Manager Menu.</div><div><b>*</b> Approval Menu is displayed.</div>",
				"Document Manager Menu");

		click2(importTroubleshootApprovalMenu, "Click on Approval Menu.",
				"<div><b>*</b> Approval Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Approval Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Approval Menu");

		click2(importTroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.<div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		// ..............................Main
		// Document......................................................................

		String uniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.mainDocUniqueCode;

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(valueImportTroubleshootApprovalUniquecode, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registrtion Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");

		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		scrollToViewElement(versionnumberlabel);

		scrollToViewElement(revisionchangedetailsvalue);

		scrollToViewElement(finalstatusinitiatedlabel);

		scrollToViewElement(radiobuttonApprove);

		click2(radiobuttonReturn, "Click on Return radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Return Radio button");

		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");

		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.", "Returned",
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");

		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");

		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Done button");
		TimeUtil.mediumWait();
	}

	public void ImportTroubleshoot_Registration_Re_Initiation_Main_310(HashMap<String, String> testData)
			throws Throwable {

		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(ReInitiationMenu, "Click on Re-initiate Menu.",
				"<div><b>*</b> Re-initiate Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Re-initiate Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Re-initiate Menu");
		scrollToViewElement(ReIni_import_TroubleshootMenu);
		click2(ReIni_import_TroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot  Re-initiation Tasks screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot  Re-initiation Tasks screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		// ..............................................Main
		// Document.........................................................................................................//

		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.getMainDocUniqueCode();
		// String uniquecode = "Imbruvica_M7377-000-T1";
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code'textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(documentUniquecodeValue, "Click on 'Document Unique Code value.",
				"<div><b>*</b> Document Unique value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registration Re-initiation screen is displayed.</div>",
				"Document Unique Code value");
		sendKeys2(documenttitlevalue, "Enter valid data into Document Title textbox.",
				testData.get("ReInitDocumentTitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		sendKeys(previousdocumentnumbervalue, "Enter valid data into Previous Document Number textbox.",
				testData.get("ReInitPreviousDocNum"),
				"Valid data should be entered and displayed in Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");

		scrollToViewElement(labelDocument);
		click2(hyperlinkView, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload50MB"));

		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		scrollToViewElement(radio_Yes_ReviewRequiredPublish);
		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextMonth, "Click on NextMonth button.",
				"<div><b>*</b> NextMonth button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth button.</div><div>* NextMonth date is selected.", "Next Month button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("ReIniRevisionChangedDetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("ReInitchangecontrolnumber"),
				"Valid data should be entered and displayed in Change Control Number textbox.", "Change Control Number",
				"Change Control Number textbox");
		sendKeys(valueReasons, "Enter valid data into Reason(s) textbox.", testData.get("ReInitreasons"),
				"Valid data should be entered and displayed in Reason(s) textbox.", "Reason(s)", "Reason(s) textbox");

		scrollToViewElement(finalstatusinitiatedlabel);
		sendKeys(ReInitRemarks, "Enter valid data intoRemarks/Reasons textbox.", testData.get("ReInitreasons"),
				"Valid data should be entered and displayed in Reason(s) textbox.", "Reason(s)", "Reason(s) textbox");
		TimeUtil.mediumWait();
		click2(ReInitSubmitBtn, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		TimeUtil.shortWait();
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);

		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*<b> Import Troubleshoot Document List screen is displayed.</div>",
				"Done button");
		TimeUtil.mediumWait();
	}

	public void ImportTroubleshoot_Registration_ReInitition_Approval_Main_310(HashMap<String, String> testData)
			throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Approval Menu should be displayed.</div>",
				"<div><b>*</b> Document Manager Menu.</div><div><b>*</b> Approval Menu is displayed.</div>",
				"Document Manager Menu");

		highLightEle(driver, importTroubleshootApprovalMenu, "Import Troubleshoot Approval Menu", test);
		click2(importTroubleshootApprovalMenu, "Click on Approval Menu.",
				"<div><b>*</b> Approval Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Approval Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Approval Menu");
		highLightEle(driver, importTroubleshootMenu, "Import Troubleshoot Menu", test);
		click2(importTroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.<div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);
//						highLightEle(driver, labelImportTroubleshootApprovalTasks, "Import Troubleshoot Menu", test);

		// ..............................Main
		// Document......................................................................

		highLightEle(driver, clientsearchbutton, "Client Search button", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		// String uniquecode =
		// ImportTroubleshoot_Reg_Approval_Audit_310V.mainDocUniqueCode;
		String uniquecode = "Imbruvica_M32278-000-T1";
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</div><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Unique Code.</div><div><b>*</b> Records are displayed based onthe search criteria.</div>",
				"Search this page textbox");
//				sendText(textboxSearchThisPage, "DOLO65_1-000-T1", "DOLO65_1-000-T1");
		click2(AdvancedSearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(AdvancedSearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, totalrecordcount, "button TotalRecord", test);
		click2(totalrecordcount, "Click on ‘Total Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Total Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Total Records Count Close icon");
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
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘Total Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Total Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Total Records Count Close icon");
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
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
//				sendText(dropdownsearchbyuniquecodetextbox, "importtroubleshootfinalexe-000-T1", "importtroubleshootfinalexe-000-T1");

		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘Total Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Total Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Total Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndocumentTitlelabel, "Document Title Label", test);
		click2(dropdowndocumentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
		highLightEle(driver, dropdowndDocumenttitletextbox, "Textbox Document Title", test);
//				sendText(textLikeDocTitle, docTitle, docTitle);
		sendKeys(dropdowndDocumenttitletextbox, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("doctitleapp"),
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘Total Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Total Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Total Records Count Close icon");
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
		click2(totalrecordcount, "Click on ‘Total Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Total Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Total Records Count Close icon");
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
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
//				sendText(dropdownsearchbyuniquecodetextbox, "importtroubleshootfinalexe-000-T1", "importtroubleshootfinalexe-000-T1");
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘Total Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Total Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Total Records Count Close icon");
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootApprovalUniquecode,
				valueImportTroubleshootApprovalUniquecode.getText(), test);
		highLightEle(driver, labelImportTroubleshootApprovalDocumentTitle, "Document Title Label", test);
		TimeUtil.shortWait();
		highLightEle(driver, valueImportTroubleshootApprovalDocumentTitle,
				valueImportTroubleshootApprovalDocumentTitle.getText(), test);
		highLightEle(driver, labelImportTroubleshootApprovalInitiatedBy, "Initiated By Label", test);
		highLightEle(driver, valueImportTroubleshootApprovalInitiatedBy,
				valueImportTroubleshootApprovalInitiatedBy.getText(), test);
		highLightEle(driver, labelImportTroubleshootApprovalInitiatedOn, "Initiated On Label", test);
		highLightEle(driver, valueImportTroubleshootApprovalInitiatedOn,
				valueImportTroubleshootApprovalInitiatedOn.getText(), test);
		highLightEle(driver, labelImportTroubleshootApprovalUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueImportTroubleshootApprovalUniquecode,
				valueImportTroubleshootApprovalUniquecode.getText(), test);
		click2(valueImportTroubleshootApprovalUniquecode, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registrtion Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		highLightEle(driver, labelImportTroubleshootRegistrationApproval,
				"Import Troubleshoot Registration Approval Label", test);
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
//				highLightEle(driver, referencecodelabel, "Reference Code Label", test);
//				highLightEle(driver, referencecodevalue, referencecodevalue.getText(), test);
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue1, previousdocumentnumbervalue1.getText(), test);
		highLightEle(driver, previousdocumentnumbervalue2, previousdocumentnumbervalue2.getText(), test);
		highLightEle(driver, documentlabel, "Document Label", test);
		highLightEle(driver, viewHyperlink, "Document View Hyperlink", test);
		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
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
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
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
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		scrollToViewElement(versionnumberlabel);
		highLightEle(driver, versionnumberlabel, "Version Number Label", test);
		highLightEle(driver, versionnumebrvalue2, versionnumebrvalue2.getText(), test);
		highLightEle(driver, effectivefromlabel, "Effective From Label", test);
		highLightEle(driver, effectivefromvalue, effectivefromvalue.getText(), test);
		// highLightEle(driver, effectivefromvalue2, effectivefromvalue2.getText(),
		// test);
		highLightEle(driver, labelreviewrequired, "Review Required Label", test);
		highLightEle(driver, reviewrequiredvalue, reviewrequiredvalue.getText(), test);
		highLightEle(driver, reviewbeforelabel, "Review Before Label", test);
		highLightEle(driver, reviewbeforevalue, reviewbeforevalue.getText(), test);
//			highLightEle(driver, reviewbeforevalue2, reviewbeforevalue2.getText(), test);
		scrollToViewElement(revisionchangedetailsvalue);
		highLightEle(driver, revisionchangedetailslabel, "Revision Change Details Label", test);
		highLightEle(driver, revisionchangedetailsvalue, revisionchangedetailsvalue.getText(), test);

		highLightEle(driver, revisionchangedetailsvalue2, revisionchangedetailsvalue2.getText(), test);
		highLightEle(driver, changecontrolnumberlabel, "Change Control Number Label", test);
		highLightEle(driver, changecontrlnumbervalue, changecontrlnumbervalue.getText(), test);
		highLightEle(driver, changecontrlnumbervalue2, changecontrlnumbervalue2.getText(), test);
		highLightEle(driver, labelReasonss, "Reason(s) Label", test);
		highLightEle(driver, valueReasonsss, valueReasonsss.getText(), test);
		scrollToViewElement(finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		scrollToViewElement(radiobuttonApprove);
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
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",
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
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Approverpwd_VJ"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Done button");
	}

	public void ImportTroubleshoot_Registration_Return_Associate_310(HashMap<String, String> testData)
			throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Approval Menu should be displayed.</div>",
				"<div><b>*</b> Document Manager Menu.</div><div><b>*</b> Approval Menu is displayed.</div>",
				"Document Manager Menu");

		click2(importTroubleshootApprovalMenu, "Click on Approval Menu.",
				"<div><b>*</b> Approval Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Approval Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Approval Menu");

		click2(importTroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.<div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);
		String assuniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.AssociateDocUniqueCode;

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(valueImportTroubleshootApprovalUniquecode, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registrtion Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");

		click2(viewHyperlink, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		scrollToViewElement(versionnumebrvalue2);

		scrollToViewElement(revisionchangedetailsvalue);

		scrollToViewElement(finalstatusinitiatedlabel);

		scrollToViewElement(radiobuttonApprove);

		click2(radiobuttonReturn, "Click on Return radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Return Radio button");

		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");

		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.", "Returned",
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");

		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");

		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Troubleshoot Approval Tasks screen is displayed.</div>",
				"Done button");
	}

	public void ImportTroubleshoot_Registration_ReInitiation_Associate_310(HashMap<String, String> testData)
			throws Throwable {

		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(ReInitiationMenu, "Click on Re-initiate Menu.",
				"<div><b>*</b> Re-initiate Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Re-initiate Menu.</div><div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Re-initiate Menu");
		scrollToViewElement(ReIni_import_TroubleshootMenu);
		click2(ReIni_import_TroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot  Re-initiation Tasks screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot  Re-initiation Tasks screen is displayed.</div>",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);
		String assuniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.AssociateDocUniqueCode;

		// String assuniquecode ="Imbruvica_A53847-000-T1";

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Documet Unique Code option should be clicked.</div><div><b>*</b> Document Uniquecode textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.</div>",
				"Document Unique Code option");
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into 'Document Unique Code'textbox.",
				assuniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed in a Document Unique Code textbox.</div>",
				"Document Unique Code", "Document Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(documentUniquecodeValue, "Click on 'Document Unique Code value.",
				"<div><b>*</b> Document Unique value should be clicked.</div><div><b>*</b> Import Troubleshoot Registration Initiation screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot Registration Re-initiation screen is displayed.</div>",
				"Document Unique Code value");


		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.",
				testData.get("ReInit_Assc_DocTitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");

		sendKeys(previousdocumentnumbervalue, "Enter valid data into Previous Document Number textbox.",
				testData.get("ReInit_Assc_PreviousDocNum"),
				"Valid data should be entered and displayed in Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(hyperlinkView);

		click2(hyperlinkView, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troulbesoot Registration Initiation screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload50MB"));

		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		click2(effectiveformcalendericon, "Click on effective from calender icon.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");

		scrollToViewElement(radio_Yes_ReviewRequiredPublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextMonth, "Click on NextMonth button.",
				"<div><b>*</b> NextMonth button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth button.</div><div>* NextMonth date is selected.", "Next Month button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");

		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("ReIni_Assc_Rev_ChangedDetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");

		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("ReInit_Assc_changecontrolnumber"),
				"Valid data should be entered and displayed in Change Control Number textbox.", "Change Control Number",
				"Change Control Number textbox");


		sendKeys(valueReasons, "Enter valid data into Reason(s) textbox.", testData.get("ReInitreasons"),
				"Valid data should be entered and displayed in Reason(s) textbox.", "Reason(s)", "Reason(s) textbox");

		scrollToViewElement(finalstatusinitiatedlabel);
		sendKeys(ReInitRemarks, "Enter valid data intoRemarks/Reasons textbox.", testData.get("ReInitreasons"),
				"Valid data should be entered and displayed in Reason(s) textbox.", "Reason(s)", "Reason(s) textbox");

		click2(ReInitSubmitBtn, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		TimeUtil.shortWait();
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Troubleshoot Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");

		saveUniqueCode(driver, Confirmationtext);
		AssociateDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + AssociateDocUniqueCode);
		setMainDocUniqueCode(initAssociateDocUniqueCode = AssociateDocUniqueCode);
		System.out.println("initAssociateDocUniqueCode=" + AssociateDocUniqueCode);

		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Import Troubleshoot Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*<b> Import Troubleshoot Document List screen is displayed.</div>",
				"Done button");
		TimeUtil.mediumWait();
	}

	// Audit Trails with Validations
	public void ImportThroubleshoot_AuditTrails_310_WithValidations(HashMap<String, String> testData) throws Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagerAuditTrailsmenu_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrailsmenu_AR.getValue(), "document Manager Menu");
		scrollToViewElement(auditTrails);

		click2(auditTrails, "Click on Audit Trails Menu.",
				"Audit Trails Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Troubleshoot Menu should be available.</div>",
				"Audit Trails Menu.</div><div><b>*</b> List of Menus is displayed.</div><div><b>*</b> Import Troubleshoot Menu is available.</div>",
				"Audit Trails Menu");
		scrollToViewElement(import_TroubleshootMenu);

		click2(import_TroubleshootMenu, "Click on Import Troubleshoot Menu.",
				"<div><b>*</b> Import Troubleshoot Menu should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Import Troubleshoot Menu.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.",
				"Import Troubleshoot Menu");
		switchToBodyFrame(driver);

		String uniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.mainDocUniqueCode;
		// String uniquecode = "Imbruvica_M70627-000-T1";

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(valueImportTroubleshootAuditUniquecode, "Click on Document Unique Code value",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value");
		driver.switchTo().frame(0);

		verifyExactCaption(uniquecodevalue, uniquecode, "Unique Code");
		verifyExactCaption(documentcategoryvalue, testData.get("MainDocumentCategory"), "Document Category");
		verifyExactCaption(documentuniquecodevalue2, Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode,
				"Main Document Unique Code");
		verifyExactCaption(valuedocumenttitle2, testData.get("ReInitDocumentTitle"), "Document Title");
		verifyExactCaption(previousdocumentnumbervalue2, testData.get("ReInitPreviousDocNum"),
				"Previous Document Number");

		TimeUtil.mediumWait();
		waitForElementVisibile(viewHyperlink2);
		click2(viewHyperlink2, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAudit, "Click on Document Preview close(X) button.",
				"<div><b>*</b> Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAudit, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);

		scrollToViewElement(versionnumberlabel);
		verifyExactCaption(versionnumbervalueMain, "000", "Version Number ");
		verifyExactCaption(reviewrequiredvalue, testData.get("ReviewRequired"), "Revision/Changes");
		verifyExactCaption(changecontrlnumbervalue2, testData.get("ReInitchangecontrolnumber"),
				"Change Control Number");
		verifyExactCaption(valueReasonsss, testData.get("ReInitreasons"), "reasons");

		scrollToViewElement(finalstatusinitiatedlabel);

		scrollToViewElement(closebuttonAuditTrails);

		click2(closebuttonAuditTrails, "Click on Close(X)icon.",
				"<div><b>*</b> Close(X)icon should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.</div>",
				"Close(X)icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

//............................................// Annexure Audit Trails //....................................................................
		TimeUtil.shortWait();

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndUniqCodelabel, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique Code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		String assuniquecode = ImportTroubleshoot_Reg_Approval_Audit_310V.AssociateDocUniqueCode;
		sendKeys(dropdownsearchbyuniquecodetextbox,
				"Enter valid Document Unique Code into 'Document Unique Code' textbox.", assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(valueImportTroubleshootAuditUniquecode, "Click on Document Unique Code value",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Document Unique Code value");
		driver.switchTo().frame(0);

		verifyExactCaption(uniquecodevalue, assuniquecode, "Unique Code");
		verifyExactCaption(documentcategoryvalue, testData.get("AssociatedDocumentCategory"), "Document Category");
		verifyExactCaption(valuemaindocumenttype, Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode,
				"Main Document Unique Code");
		verifyExactCaption(documentuniquecodevalue2, Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode2,
				"Associate Document Unique Code");
		verifyExactCaption(valuedocumenttitle2, testData.get("ReInit_Assc_DocTitle"), "Document Title");
		verifyExactCaption(previousdocumentnumbervalue2, testData.get("ReInit_Assc_PreviousDocNum"),
				"Previous Document Number");
		scrollToViewElement(viewHyperlink3);
		waitForElementVisibile(viewHyperlink3);
		scrollToViewElement(viewHyperlink3);

		click2(viewHyperlink3, "Click on Document 'View' hyperlink.",
				"<div><b>*</b> Document 'View' hyperlink should be clicked.</div><div><b>*</b> Documents preview should be displayed.</div>",
				"Document 'View' hyperlink.</div><div><b>*</b> Documents preview is displayed.</div>",
				"Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAudit, "Click on Document Preview close(X) button.",
				"<div><b>*</b> Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAudit, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Troubleshoot - Audit Trails Revision No.: 0 - Registration screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		scrollToViewElement(versionnumberlabel);
		verifyExactCaption(versionnumbervalueMain, "000", "Version Number ");
		verifyExactCaption(reviewrequiredvalue, testData.get("ReviewRequired"), "Revision/Changes");
		verifyExactCaption(changecontrlnumbervalue2, testData.get("ReInit_Assc_changecontrolnumber"),
				"Change Control Number");
		verifyExactCaption(valueReasonsss, testData.get("ReInitreasons"), "reasons");
		scrollToViewElement(finalstatusinitiatedlabel);
		scrollToViewElement(closebuttonAuditTrails);
		click2(closebuttonAuditTrails, "Click on Close(X)icon.",
				"<div><b>*</b> Close(X)icon should be clicked.</div><div><b>*</b> Import Troubleshoot Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Troubleshoot Audit Trails screen is displayed.</div>",
				"Close(X)icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
	}
}