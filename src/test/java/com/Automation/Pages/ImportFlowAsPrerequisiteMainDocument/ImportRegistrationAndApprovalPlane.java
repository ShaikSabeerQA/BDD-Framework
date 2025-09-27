package com.Automation.Pages.ImportFlowAsPrerequisiteMainDocument;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class ImportRegistrationAndApprovalPlane extends ActionEngine {
// - main Document Code

	public static String initMainImportUniqueCode = null;
	public static String mainImportUniqueCode = null;

	public static String getMainDocUniqueCode() {

		return initMainImportUniqueCode;
	}

	public static void setMainDocUniqueCode(String mainImportUniqueCode) {// Mutator

		initMainImportUniqueCode = mainImportUniqueCode;
	}

//	// - main Document Code
//
//	public static String initMainDocUniqueCode = "";
//	public static String initMainDocUniqueCode2 = "";
//
//	public static String mainDocUniqueCode;
//	public static String mainDocUniqueCode2;
//
//	public static String getMainDocUniqueCode() {
//
//		return initMainDocUniqueCode;
//
//	}
//
//	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator
//
//		initMainDocUniqueCode = mainDocUniqueCode;
//
////        System.out.println("=="+docTitleText);
//
//	}
//
//	public static String getMainDocUniqueCode2() {// Accessor
//
//		return initMainDocUniqueCode2;
//
//	}
//
//	public static void setMainDocUniqueCode2(String mainDocUniqueCode2) {// Mutator
//
//		initMainDocUniqueCode2 = mainDocUniqueCode2;
//
////        System.out.println("=="+docTitleText);
//
//	}

////	String a ;
//	JavascriptExecutor js = (JavascriptExecutor) driver;

	public static String initReffImportUniqueCode = "";
	public static String associateImportUniqueCode;

//	public static String AssociateUniquecode = "";

	public static String getAssociateUniquecode() {
		return associateImportUniqueCode;
	}

	public static void setAssociateUniquecode(String associateUniqueCode) {
		initReffImportUniqueCode = associateImportUniqueCode;
	}

//	public static String Uniquecode = "";
//
//	public static String getUniqueCode() {
//		return Uniquecode;
//	}
//
//	public static void setUniquecode(String uniquecode) {
//		Uniquecode = uniquecode;
//	}

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Transactions_MENU0123']")
	WebElement Importmenu;

	@FindBy(xpath = "//span[text()='Registration Initiation']/parent::div/parent::div")
	WebElement ImporRegistartionInitiationlabel;

	@FindBy(xpath = "//label[text()='Document Category']")
	WebElement DocumentCategorylabel;

	@FindBy(xpath = "//label[text()='Main Document Type']")
	WebElement MainDocumentTypelabel;

	@FindBy(xpath = "//input[@id='DoctypeCategory_0']")
	WebElement MainDocumentTypeRadiobutton;

	@FindBy(xpath = "//label[text()='Associated Document Type']")
	WebElement AssociateDocumentTypelabel;

	@FindBy(xpath = "//input[@id='DoctypeCategory_1']")
	WebElement AssociateDocumentTypeRadiobutton;

	@FindBy(xpath = "(//label[text()='Main Document Type'])[2]")
	WebElement LabelMainDocumentType;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	@FindBy(xpath = "//span[text()='Import Approval']")
	WebElement importapprovallabel;

	@FindBy(xpath = "//span[text()='Import']/parent::span")
	WebElement improtapprovaltaskslabel;

	// ====================================================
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

	@FindBy(xpath = LocatorsRepository.displayedRecord)
	WebElement displayedRecord;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement textboxRecordPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

//	// search by Drop down
//	@FindBy(id = "select2-SearchType-container")
//	WebElement dropdowndSearchBy;

	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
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

	// ====================================================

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

	@FindBy(xpath = "//div[@id='grid-grp']/child::span")
	WebElement repositorysectiondocumenttypevalue;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]")
	WebElement labelmaindocument;

	@FindBy(xpath = "//a[@id='content-href']")
	WebElement importformatevaluehyperlink;

	@FindBy(xpath = "(//span[@id='PreviewCloseBtn'])[1]")
	WebElement importformateclosebutton;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement versionnumebrvalue1;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp-vtype']/child::span")
	WebElement docversiontypevalue1;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement effectivefromvalue;

	@FindBy(xpath = "//label[contains(text(),'Import Format')]")
	WebElement importformatlabel;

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

	@FindBy(xpath = "//label[contains(text(),'Main Document')]/following-sibling::span")
	WebElement valuemaindocument;

	// ============================================================

	@FindBy(xpath = "//span[text()='Import']/parent::div")
	WebElement label320improtapprovaltasks;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	// label repository/section
	@FindBy(xpath = "//label[text()='Repository / Section']")
	WebElement RepositoryOrSectionLabel;

	// repository/section ADD ITEM BUTTON
	@FindBy(id = "btnModal_Import_MainDocType")
	WebElement AddItemrepositoryOrSectionlabel;

	@FindBy(id = "//span[@id='pageTitle']/child::span[text()='Main Document Type List']")
	WebElement MainDocumentTypeListlabel;

	// Document Repository List
	@FindBy(xpath = "//span[text()='Repository List']/parent::span")
	WebElement DocumentRepositoryList;

	// Search Button repository/section
	@FindBy(id = "Import_MainDocTypebtnClientSearch")
	WebElement Searchrepositorysectionbutton;

	@FindBy(xpath = "//span[@id='Import_MainDocType_RepPopUp_btnClientSearch']")
	WebElement Searchthispageicon;

	@FindBy(xpath = "//span[@id='Import_MainDocType_RepPopUp_btnAdvSearch']")
	WebElement advancedSearchicon;

	@FindBy(xpath = "//span[@id='Import_MainDocType_RepPopUp_CloseBtn']")
	WebElement closeicon;

	@FindBy(id = "Import_MainDocType_RepPopUp_quick-search-div")
	WebElement searchthispagetextbox;

	// advanced search repository/section
	@FindBy(id = "Import_MainDocTypebtnAdvSearch")
	WebElement advancedSearchRepoOrSection;

	// Cross button repository/section
	@FindBy(id = "Import_MainDocType_CloseBtn")
	WebElement CrossRepositoryOrSectionbutton;

	@FindBy(id = "Import_MainDocumentbtnClientSearch")
	WebElement maindocumentserchthispageicon;

	@FindBy(id = "//div[@id='Import_MainDocumentquick-search-div']/div/label/child::input")
//	@FindBy(id = "//div[@id='MainDocListTab_filter']/label/child::input")
	WebElement maindocumentserchthispagetextbox;

	@FindBy(id = "Import_MainDocumentbtnAdvSearch")
	WebElement maindocumentAdvancedsearchicon;

	@FindBy(id = "Import_MainDocument_CloseBtn")
	WebElement maindocumentCloseicon;

	@FindBy(xpath = "(//label[text()='Search By'])[2]")
	WebElement searchbylabel;

	@FindBy(xpath = "(//label[text()='Search By'])")
	WebElement searchbylabel1;

	@FindBy(id = "select2-Import_MainDocType_selectDdl-container")
	WebElement searchbydropdown;

	@FindBy(xpath = "//span[@id='select2-Import_MainDocument_selectDdl-container']")
	WebElement searchbydropdown1;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement searchtextbox;

	@FindBy(xpath = "//div[@id='MainDocTypeListTab_filter']/child::label/child::input")
	WebElement searchtextboxdata;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement documentuniquecodelabel1;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement documenttitlelabel1;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul")
	WebElement documentselect;

	@FindBy(xpath = "//li[text()='Main Document Type']")
	WebElement selectmaindocumenttype;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='Document Repository ID']")
	WebElement documentRepositoryID;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='Title']")
	WebElement title;

	@FindBy(xpath = "//li[text()='Description']")
	WebElement selectdescription1;

	@FindBy(xpath = "(//label[text()='Find'])[2]")
	WebElement findlabel;

	@FindBy(xpath = "(//label[text()='Find'])[3]")
	WebElement findlabel2;

	@FindBy(xpath = "//label[text()='Find']")
	WebElement findlabel3;

	@FindBy(id = "Import_MainDocument_FindTxt")
	WebElement findtextbox3;

	@FindBy(xpath = "//label[text()='Records Limit']")
	WebElement recordslimitlabel3;

	@FindBy(id = "Import_MainDocument_RecordLimit")
	WebElement recordslimitvalue3;

	@FindBy(id = "Import_MainDocType_RepPopUp_FindTxt")
	WebElement findtextbox2;

	@FindBy(xpath = "(//label[text()='Records Limit'])[3]")
	WebElement recordslimitlabel2;

	@FindBy(id = "Import_MainDocType_RepPopUp_RecordLimit")
	WebElement recordslimitvalue2;

	@FindBy(id = "Import_MainDocType_RepPopUp_DisplayBtn")
	WebElement repositoryapplybutton;

	@FindBy(id = "Import_MainDocType_FindTxt")
	WebElement findtextbox;

	@FindBy(xpath = "//input[@id='Import_MainDocType_RepPopUp_FindTxt']/parent::div/child::label")
	WebElement repofindlabel;

	@FindBy(xpath = "//input[@id='Import_MainDocType_RepPopUp_FindTxt']")
	WebElement repofindtextbox;

	@FindBy(xpath = "(//label[text()='Records Limit'])[2]")
	WebElement recordslimitlabel;

	@FindBy(id = "Import_MainDocType_RecordLimit")
	WebElement recordslimittextbox;

	@FindBy(id = "Import_MainDocType_DisplayBtn")
	WebElement maindocumentttypeapplybutton;

	@FindBy(id = "Import_MainDocType_RepPopUp_DisplayBtn")
	WebElement labelapplybutton;

	@FindBy(xpath = "//input[@id='Import_MainDocType_RepPopUp_RecordLimit']")
	WebElement limitrecordtextbox;

	@FindBy(xpath = "//input[@id='Import_MainDocType_RepPopUp_RecordLimit']/parent::div/child::label")
	WebElement recordslimitfield;

	@FindBy(id = "Import_MainDocument_DisplayBtn")
	WebElement maindocumentttypeapplybutton1;

	@FindBy(xpath = "(//th[@class='sorting'])[1]")
	WebElement documentTypelabel;

	@FindBy(xpath = "(//th[@class='sorting'])[2]")
	WebElement documenttypedescriptionlabel;

	@FindBy(xpath = "//tbody/tr[@class='odd']/td/child::a")
	WebElement documenttypevalue;

	// Search by in repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_filterpanel']//label[text()='Search By']")
	WebElement searchbyRepositoryOrSection;

	// Search by drop down in repository/section
	@FindBy(id = "select2-Import_MainDocType_RepPopUp_selectDdl-container")
	WebElement dDSearchbyRepositoryOrSection;

	// textBox For Title Search repository/section
	@FindBy(className = "select2-search__field")
	WebElement textTItlerepositorysection;

	// Document Repository ID repository/section
	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/following-sibling::span/child::ul/li")
	WebElement ddDocRepoID1;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dropdowntextbox;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/following-sibling::span/child::ul/li[2]")
	WebElement dDTitleRepoOrSec;

	// FIND label in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_FindTxt']/../label")
	WebElement labelPrepReq_Repo_find;

	// find by text box
	@FindBy(id = "PreparationRequest_Repository_FindTxt")
	WebElement textBoxfind;

	// record limit in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_RecordLimit']/preceding-sibling::label")
	WebElement labelRecordLimitRepositoryOrSection;

	// record limit text box in repository/section
	@FindBy(id = "PreparationRequest_Repository_RecordLimit")
	WebElement textRecordLimit;

	// apply button
	@FindBy(id = "PreparationRequest_Repository_DisplayBtn")
	WebElement buttonApplyRepoOrSec;

	// label document repository id
	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[1]")
	WebElement labelDocumentRepositoryId;

	// label title repository/section
	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[2]")
	WebElement labelTitle;

	// repository name repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_filterpanel']/following-sibling::div/descendant::tbody/tr/td")
	WebElement labelrepositoryName;

	@FindBy(xpath = "//th[text()='Document Repository ID']")
	WebElement documentrepostoryid;

	@FindBy(xpath = "//th[text()='Title']")
	WebElement repositorytitle;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td/a")
	WebElement selectrepository;

	// Section list repository/section
	@FindBy(xpath = "//span[text()='Section List']")
	WebElement labelSectionList;

	// section list cross button
	@FindBy(id = "Import_MainDocType_SecPopUp_CloseBtn")
	WebElement buttonCrossSecList;

	// section id label repository/section
	@FindBy(xpath = "//table/thead/tr/th[text()='Section ID']")
	WebElement labelSectionID;

	// section title repository/section
	@FindBy(xpath = "//table/thead/tr/th[text()='Section Title']")
	WebElement labelSectionTitle;

	@FindBy(xpath = "(//input[@name='recordSelection'])[1]/parent::td")
	WebElement sectionidvalue;

	@FindBy(xpath = "(//input[@name='recordSelection'])[1]/parent::td/following-sibling::td")
	WebElement sectiontitleval;

	@FindBy(xpath = "(//input[@name='recordSelection'])[2]/parent::td")
	WebElement sectionidvalue2;

	@FindBy(xpath = "(//input[@name='recordSelection'])[2]/parent::td/following-sibling::td")
	WebElement sectiontitleval2;

	// radio button repository/section
	@FindBy(xpath = "(//div[@id='modalBody_Import_MainDocType_SecPopUp']//table/tbody/tr/td/input[@type='radio'])[1]")
	WebElement mainDocTypeRadioRepoOrSec;

	// cancel button in section list-->repository/section
	@FindBy(id = "Import_MainDocType_SecPopUp_cancelBtn")
	WebElement buttonCancel;

	// add button in section list-->repository/section
	@FindBy(id = "Import_MainDocType_SecPopUp_selectBtn")
	WebElement buttonAddSectionList;

	@FindBy(xpath = "//label[text()='Unique Code Definition']")
	WebElement uniquecodedefinationlabel;

	// New Radio Button
	@FindBy(id = "userdefined")
	WebElement uniquecodedefinationlabelvalue;

	// revision radio button
	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement documentuniquecodelabel;

	@FindBy(xpath = "//input[@id='Import_MassUploadCode']")
	WebElement documentuniquecodevalue;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement documenttitlelabel;

	@FindBy(xpath = "//input[@class='form-control caliber-textarea']")
	WebElement documenttitlevalue;

	@FindBy(xpath = "//label[text()='Previous Document Number']")
	WebElement previousdocumentnumberlabel;

	@FindBy(xpath = "(//input[@class='form-control caliber-textbox'])[1]")
	WebElement previousdocumentnumbervalue;

	@FindBy(xpath = "//label[text()='Document Version Type']")
	WebElement documentversiontypelabel;

	@FindBy(xpath = "//label[text()='Document Version Type']/following-sibling::div/label")
	WebElement documentversiontypevalue;

	@FindBy(xpath = "//label[text()='Existing Document']")
	WebElement lblExternalDoc;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "//label[text()='Choose File']")
	WebElement choosefileUpldFile;

	// File Upload Input xpath

	@FindBy(xpath = "//input[@id='Import_ExternalFile']")
	WebElement fileUploadElemnt;

	// label source document main
	@FindBy(xpath = "//label[text()='Source Document (Only Word Doc.)']")
	WebElement sourceDocumentMain;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "(//label[text()='Choose File'])[2]")
	WebElement choosefileUpldFile2;

	@FindBy(xpath = "//label[text()='Import WorkFlow']")
	WebElement imortworkflowlabel;

	@FindBy(id = "WorkFlowDetBtn")
	WebElement imortworkflowvalue;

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

	@FindBy(xpath = "//label[text()='Import Format']")
	WebElement importformat;

	@FindBy(xpath = "//label[text()='Import Format']/following-sibling::div/child::a")
	WebElement importformatvalue;

	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement importformatclosebutton;

	@FindBy(xpath = "//label[text()='Version Number']")
	WebElement versionnumberlabel;

	@FindBy(xpath = "//label[text()='Version Number']/following-sibling::div/child::input")
	WebElement versionnumbervalue;

	// label effective form
	@FindBy(xpath = "//label[@for='Import_EffectiveDate']")
	WebElement effectivefromlabel;

	// text box effective frome
	@FindBy(id = "Import_EffectiveDate_display")
	WebElement effectivefromtextbox;

	@FindBy(xpath = "//label[@for='Import_ReviewRequired']")
	WebElement labelReviewRequired;

	@FindBy(xpath = "//input[@id='RevReqRBL_0']/following-sibling::label")
	WebElement reviewRequiredYESlabel;

	@FindBy(xpath = "//input[@id='RevReqRBL_1']/following-sibling::label")
	WebElement reviewRequiredNOlabel;

	// review required radio button yes
	@FindBy(id = "RevReqRBL_0")
	WebElement radio_Yes_ReviewRequiredPublish;

	// review required radio button No
	@FindBy(id = "RevReqRBL_1")
	WebElement radio_No_ReviewRequiredPublish;

	// label review before
	@FindBy(xpath = "//label[@for='Import_ReviewDate']")
	WebElement labelReviewbefore;

	// review befor textBox
	@FindBy(id = "Import_ReviewDate_display")
	WebElement textBoxReviewBfrPublish;

	// calender icon review befor
	@FindBy(id = "Import_ReviewDate_btn")
	WebElement iconCalReviewbeforePublish;

	// calender icon at effective from
	@FindBy(id = "Import_EffectiveDate_btn")
	WebElement effectiveformcalendericon;

	@FindBy(xpath = "//div[@class='daterangepicker ltr auto-apply show-ranges single openscenter show-calendar']")
	WebElement datePickerId;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/child::div/child::ul/child::li[text()='TODAY'])[1]")
	WebElement todaybutton;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/child::div/child::ul/child::li[text()='YESTERDAY'])[1]")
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

	@FindBy(xpath = "//label[@for='Import_RevisionChangeDetailss']")
	WebElement revisionchnagedetailslabel;

	@FindBy(xpath = "//label[@for='Import_RevisionChangeDetailss']/following-sibling::div/child::textarea")
	WebElement revisionchnagedetailsvalue;

	@FindBy(xpath = "//label[@for='Import_ChangeControlNumber']")
	WebElement changecontrolnumberlabel;

	@FindBy(xpath = "//label[@for='Import_ChangeControlNumber']/following-sibling::div/child::input")
	WebElement changecontrolnumbervalue;

	@FindBy(xpath = "//button[@id='RefreshBtn']/following-sibling::button")
	WebElement submitbutton;

	@FindBy(xpath = "//button[@id='btnSubmit_1']")
	WebElement submitButtonUpSide;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;
	// ----------------------------------------------------------------------------

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	// Annexure..............................................................................................

	@FindBy(xpath = "//label[@for='Import_MainDocumentBaseId']")
	WebElement maindocumentlabel;

	@FindBy(id = "btnModal_Import_MainDocument")
	WebElement mainDocumentAddButton;

	@FindBy(xpath = "//span[text()='Main Document(s) List']/parent::span")
	WebElement maindocumentslistlabel;

	@FindBy(xpath = "//tbody/tr[@class='odd']")
	WebElement documentuniquecodeandtitlevalue;

	@FindBy(xpath = "//table[@id='MainDocListTab']/child::tbody/child::tr[1]/child::td[1]/child::input")
	WebElement documentuniquecoderadiobutton;

	@FindBy(id = "Import_MainDocument_cancelBtn")
	WebElement buttoncancel;

	@FindBy(id = "Import_MainDocument_selectBtn")
	WebElement buttonadd;

	@FindBy(xpath = "//label[@for='Import_AssDocTypeBaseId']")
	WebElement associatedocumenttype;

	@FindBy(id = "btnModal_Import_AssDocType")
	WebElement associatedocumenttypeaddbutton;

	@FindBy(xpath = "//span[text()='Associated Document Type List ']/parent::span")
	WebElement associatedocumenttypelistlabel;

	@FindBy(id = "Import_AssDocTypebtnClientSearch")
	WebElement associatedocumenttypesearchthispage;

	@FindBy(xpath = "//div[@id='MainDocTypeListTab_filter']/label/child::input")
	WebElement associatedocumenttypesearchthispagetextbox;

	@FindBy(id = "Import_AssDocTypebtnAdvSearch")
	WebElement associatedocumenttypeAdvancedsearchicon;

	@FindBy(id = "Import_AssDocType_CloseBtn")
	WebElement associatedocumenttypecloseicon;

	@FindBy(xpath = "//select[@id='Import_AssDocType_selectDdl']/parent::div/child::label")
	WebElement labelsearchby;

	@FindBy(xpath = "//span[@id='select2-Import_AssDocType_selectDdl-container']")
	WebElement dropdownsearchby;

	@FindBy(xpath = "//span[@id='select2-Import_AssDocType_selectDdl-container']/following-sibling::span")
	WebElement dropdownsearchby1;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement dropdowntextboxsearchby;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement labelassociatedocumenttype;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement labeldescription;

	@FindBy(xpath = "(//label[text()='Find'])[4]")
	WebElement labelfind5;

	@FindBy(id = "Import_AssDocType_FindTxt")
	WebElement findtextbox5;

	@FindBy(xpath = "//input[@id='Import_AssDocType_RecordLimit']/parent::div/child::label")
	WebElement labelrecordlimit5;

	@FindBy(xpath = "//input[@id='Import_AssDocType_RecordLimit']")
	WebElement valuerecordlimit5;

	@FindBy(id = "Import_AssDocType_DisplayBtn")
	WebElement applybutton;

	@FindBy(xpath = "//table[@id='MainDocTypeListTab']/thead/tr/child::th")
	WebElement labelassociatedocumenttype2;

	@FindBy(xpath = "//table[@id='MainDocTypeListTab']/thead/tr/child::th[2]")
	WebElement labelassociatedescription;

	@FindBy(xpath = "//table[@id='MainDocTypeListTab']/tbody/child::tr/child::td/child::a")
	WebElement valueassociatedocumenttype2;

	@FindBy(xpath = "//span[@id='select2-Import_AssDocType_RepPopUp_selectDdl-container']")
	WebElement repositorylistsearchbydropdown;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement repositorylistsearchbytextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li")
	WebElement documentrepositoryidvalue;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement documentrepositorytitle;

	@FindBy(id = "Import_AssDocType_RepPopUp_FindTxt")
	WebElement findtextboxvalue;

	@FindBy(xpath = "//input[@id='Import_AssDocType_RepPopUp_RecordLimit']/parent::div/label")
	WebElement assrecordlimitlabel;

	@FindBy(xpath = "//input[@id='Import_AssDocType_RepPopUp_RecordLimit']")
	WebElement assrecordlimittextbox;

	@FindBy(id = "Import_AssDocType_RepPopUp_DisplayBtn")
	WebElement buttonapply;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th")
	WebElement docrepolabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[2]")
	WebElement titlelabel;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr/td/a[text()]")
	WebElement repositoryvalue;

	@FindBy(xpath = "//table[@class='table dataTable no-footer']/thead/following-sibling::tbody/child::tr/child::td")
	WebElement documentrepositoryidvalue1;

	@FindBy(xpath = "(//span[text()='Section List'])[2]")
	WebElement sectionlabel;

	@FindBy(xpath = "//table[@class='table dataTable']/child::thead")
	WebElement sectionidandtitlelabel;

	@FindBy(xpath = "//table[@class='table dataTable']/thead/following-sibling::tbody/child::tr/child::td")
	WebElement valuesectionid;

	@FindBy(xpath = "(//div[@id='modalBody_Import_AssDocType_SecPopUp']//table/tbody/tr/td/input[@type='radio'])[1]")
	WebElement sectionidradiobutton;

	@FindBy(id = "Import_AssDocType_SecPopUp_cancelBtn")
	WebElement sectioncancelbutton;

	@FindBy(id = "Import_AssDocType_SecPopUp_selectBtn")
	WebElement sectionaddbutton;

	String s = "";

	// ====================E-sign save Unique Code Declaration===============

	public static String submitE_signMainIpmortRecordTitle = "";

	public static String submitE_signReffIpmortRecordTitle = "";

	public void ImportRegistrationPlane(HashMap<String, String> testData) throws IOException {

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = com.Automation.Utils.TextUtils.randomvalue(3);
		}

		setMainDocUniqueCode(initMainImportUniqueCode = testData.get("documentUniqueCode") + s);

		TimeUtil.shortWait();

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");

		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");

		switchToBodyFrame(driver);

		// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------

		click2(AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.",
				"<div><b>*</b> Main Document Type Add Item button should be clicked.</div><div><b>*</b> Main Document Type List window should be displayed.</div>",
				"Main Document Type Add Item button.</div><div><b>*</b> Main Document Type List window is displayed.</div>",
				"Main Document Type Add Item button");

		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");

		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");

		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

		click2(selectdescription1, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");

		sendKeys(findtextbox, "Enter valid Description into Find textbox.", testData.get("description"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");

		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(documenttypevalue, "Click on Main Document Type hyperlink.",
				"<div><b>*</b> Main Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Main Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Main Document Type value");

		TimeUtil.shortWait();

		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");

		click2(title, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");

		sendKeys(repofindtextbox, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");

		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");

		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");

		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("documentRepositioryID"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");

		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(repositoryvalue, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");

		TimeUtil.mediumWait();

		click2(mainDocTypeRadioRepoOrSec, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button should be enabled.</div>", "Section ID radio button");

		TimeUtil.mediumWait();

		click2(buttonAddSectionList, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");

		scrollToViewElement(documenttitlevalue);

		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", initMainImportUniqueCode,
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");

		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.",
				initMainImportUniqueCode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");

		scrollToViewElement(choosefileUpldFile);

		TimeUtil.mediumWait();

		TimeUtil.mediumWait();

		if (testClassName.equals("Flow310DocumentRevisionFlowPlane_TC")) {
			FileUploadWithSendKeys(fileUploadElemnt, ConfigsReader.getPropValue("PDFUpload10Pages"));

		} else if (testClassName.equals("Flow310DocumentCorrectionFlowPlane_TC")) {
			FileUploadWithSendKeys(fileUploadElemnt, ConfigsReader.getPropValue("PDFUpload10Pages"));

		} else if (testClassName
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			FileUploadWithSendKeys(fileUploadElemnt, ConfigsReader.getPropValue("PDFUpload10Pages"));

		} else if (testClassName
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			FileUploadWithSendKeys(fileUploadElemnt, ConfigsReader.getPropValue("PDFUpload10Pages"));

		} else {

			FileUploadWithSendKeys(fileUploadElemnt, ConfigsReader.getPropValue("PDFUpload50MB"));

		}

		TimeUtil.mediumWait();

		TimeUtil.mediumWait();

		scrollToViewElement(revisionchnagedetailsvalue);

		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");

		TimeUtil.shortWait();

		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");

		TimeUtil.shortWait();

		scrollToViewElement(submitbutton);

		click3(submitbutton, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());

		TimeUtil.shortWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();

		saveUniqueCode(driver, Confirmationtext);

		TimeUtil.mediumWait();

		mainImportUniqueCode = uniqueCode;

		setMainDocUniqueCode(mainImportUniqueCode);

		submitE_signMainIpmortRecordTitle = initMainImportUniqueCode.substring(0,
				initMainImportUniqueCode.length() - 4);

		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		TimeUtil.mediumWait();

		switchToDefaultContent(driver);

//========================// Annexure  document import Registration//===========================

		setMainDocUniqueCode(initReffImportUniqueCode = testData.get("associateDocUniqueCode") + s);

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");

		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");

		TimeUtil.shortWait();

		switchToBodyFrame(driver);

		if (AssociateDocumentTypeRadiobutton.isDisplayed()) {

			click2(AssociateDocumentTypeRadiobutton, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");
		} else {

			click2(AssociateDocumentTypelabel, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");
		}

		click2(mainDocumentAddButton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");

		TimeUtil.mediumWait();

		// ----Main Doc Title dropdown---------------------------

		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");

		click2(documenttitlelabel1, "Click on Documnt Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div>", "Document Title Option.</div>",
				"Document Title option");

		sendKeys(findtextbox3, "Enter valid Document Title into the Find textbox.", submitE_signMainIpmortRecordTitle,
				"Document Title should be entered and displayed in a textbox.", "Document Title.</div>",
				"Find textbox");

		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		// -----Main Doc Unique Code dropdown----- //

		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");

		click2(documentuniquecodelabel1, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");

		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainImportUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");

		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		TimeUtil.mediumWait();

		click2(documentuniquecoderadiobutton, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Add button is enabled.</div>",
				" Document Unique Code value radio button");

		TimeUtil.mediumWait();

		click2(buttonadd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Main Documents List window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Main Documents List window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");

		click2(associatedocumenttypeaddbutton, "Click on Associate Document Type Add Item button.",
				"<div><b>*</b> Associate Document Type Add Item button should be clicked.</div><div><b>*</b> Associate Document Type List window should be displayed.</div>",
				"Associate Document Type Add Item button.</div><div><b>*</b> Associate Document Type List window is displayed.</div>",
				"Associate Document Type Add Item button");

		// --select dropdown by description---------------------

		TimeUtil.mediumWait();

		click2(dropdownsearchby1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

		click2(labeldescription, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");

		sendKeys(findtextbox5, "Enter valid Description into Find textbox.", testData.get("AnnexureDocumentType"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");

		TimeUtil.mediumWait();

		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		// --select dropdown by Document Type---------------------

		TimeUtil.shortWait();

		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");

		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.",
				testData.get("AnnexureDocumentType"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");

		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		TimeUtil.mediumWait();

		click2(valueassociatedocumenttype2, "Click on Associate Document Type hyperlink.",
				"<div><b>*</b> Associate Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Associate Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Associate Document Type hyperlink");

		// =========Repository selection flow================

		// -----Dropdown by Repository Title----- //

		TimeUtil.mediumWait();

		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");

		click2(documentrepositorytitle, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");

		sendKeys(findtextboxvalue, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");

		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		// ---Dropdown by Repository ID------------

		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");

		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");

		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("documentRepositioryID"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");

		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(repositoryvalue, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");

		TimeUtil.mediumWait();

		click2(sectionidradiobutton, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button is enabled.</div>", "Section ID radio button");

		click2(sectionaddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Section list windown should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Section list windown is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");

		scrollToViewElement(documentuniquecodevalue);

		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.",
				initReffImportUniqueCode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");

		TimeUtil.shortWait();

		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", initReffImportUniqueCode,
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");

		scrollToViewElement(choosefileUpldFile);

		TimeUtil.mediumWait();

		TimeUtil.mediumWait();

		FileUploadWithSendKeys(fileUploadElemnt, ConfigsReader.getPropValue("PDFUpload50MB"));

		TimeUtil.mediumWait();

		TimeUtil.mediumWait();

		scrollToViewElement(versionnumbervalue);

		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);

		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");

		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");

		TimeUtil.shortWait();

		scrollToViewElement(submitbutton);

		click3(submitbutton, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());

		TimeUtil.mediumWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);

		associateImportUniqueCode = ActionEngine.uniqueCode;

		setMainDocUniqueCode(initReffImportUniqueCode = associateImportUniqueCode);

		submitE_signReffIpmortRecordTitle = initReffImportUniqueCode.substring(0,
				initReffImportUniqueCode.length() - 4);

		TimeUtil.mediumWait();

		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
	}

	public void importApprovalPlane(HashMap<String, String> testData) throws Throwable {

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

		click2(importapprovallabel, CommonStrings.ImportApprovalMenu_DC.getValue(),
				CommonStrings.ImportApprovalMenu_AC.getValue(), CommonStrings.ImportApprovalMenu_AR.getValue(),
				"Import Approval Menu");

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code option");

		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				mainImportUniqueCode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> " + "Selected record should be Clicked.",
				CommonStrings.SelectedRecord_AR.getValue() + "Selected record should is Clicked.",
				CommonStrings.SelectedRecord_DSC.getValue());

		scrollToViewElement(radiobuttonApprove);

		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");

		sendKeys(textboxResonsOrRemarks, "Enter valid Remarks/Reasons into 'Search This Page' textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		TimeUtil.shortWait();

		click3(submitButtonUpSide, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());

		TimeUtil.shortWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));

		TimeUtil.mediumWait();

		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		TimeUtil.mediumWait();

		// =========================// Annexure Approval//==========

		TimeUtil.mediumWait();

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code option");

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				associateImportUniqueCode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> " + "Selected record should be Clicked.",
				CommonStrings.SelectedRecord_AR.getValue() + "Selected record should is Clicked.",
				CommonStrings.SelectedRecord_DSC.getValue());

		scrollToViewElement(radiobuttonApprove);

		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");

		sendKeys(textboxResonsOrRemarks, "Enter valid Remarks/Reasons into 'Search This Page' textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		TimeUtil.shortWait();

		scrollToViewElement(submitButtonUpSide);

		click3(submitButtonUpSide, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());

		TimeUtil.shortWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));

		TimeUtil.mediumWait();

		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		TimeUtil.mediumWait();
	}
}
