package com.Automation.Pages.PreparationRequestWithApprovalFlow;

import java.time.Duration;
import java.util.HashMap;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ImportFlowAsPrerequisiteMainDocument.ImportRegistrationAndApprovalPlane;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

/*
 * Verifying of Document Preparation Request registration, Approval and Audit
 * Trails
 */
public class DocumentPreparationRequestRegistrationApprovalAuditTrails extends ActionEngine {

	String s;

	String N = "-000";

	String documentTitleUniqueCodeval;
	public static String valueVersionNumber = "";

	public static String initUniquecode = "";

	public static String getUniqueCode() {
		return initUniquecode;
	}

	public static void setUniquecode(String documentTitleUniqueCodeval) {
		initUniquecode = documentTitleUniqueCodeval;
	}

	WebElement Ele;
	// ====================E-sign save Unique Code Declaration===============
	public static String submitE_signUniqueCode = "";
	public static String submitE_signRecordTitle = "";

	public static String esignUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor
		return submitE_signUniqueCode;
	}

	public static void setMainDocUniqueCode(String esignUniqueCode) {// Mutator
		submitE_signUniqueCode = esignUniqueCode;
	}

	// ========================================================================

// These all common methods.

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement documentManagerAuditTrails;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0107']")
	WebElement auditTrailsPreReq;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = LocatorsRepository.documentPreparationRequest)
	WebElement documentPreparationRequestMenu;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement btnCalendar_Icon;

	@FindBy(xpath = "//button[@class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApply_Calendar_Date;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement globalSearch_Area;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span")
	WebElement btnSearchIcon;

	@FindBy(xpath = "//i[@class='total-records']/parent::span")
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = "//span[@class='Advanced Search' or @id='btnAdvSearch']")
	WebElement btnAdvanceSearch;

	@FindBy(className = "select2-selection__arrow")
	WebElement searchArea;

	@FindBy(className = "select2-search__field")
	WebElement searchBox;

	@FindBy(xpath = LocatorsRepository.ddSelect_Top250Records)
	WebElement ddSelect_Top250Records;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Unique_Code)
	WebElement ddSelect_Document_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Unique_Code)
	WebElement ddSelect_Doc_Unique_Code;// Doc. Unique Code for my tasks

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Title)
	WebElement ddSelect_Doc_Title;// Doc. Title for My Tasks

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Title)
	WebElement ddSelect_Document_Title;

	@FindBy(xpath = LocatorsRepository.ddSelect_Initiated_Between)
	WebElement ddSelect_Initiated_Between;

	@FindBy(xpath = LocatorsRepository.ddSelect_MainDocumentType)
	WebElement ddSelect_MainDocumentType;

	@FindBy(xpath = LocatorsRepository.ddSelect_Description)
	WebElement ddSelect_Description;

	// verify dropdown date with all option----
	@FindBy(xpath = LocatorsRepository.searchFilter)
	WebElement searchFilter;

	@FindBy(xpath = LocatorsRepository.searchByNew)
	WebElement searchByNew;

	@FindBy(xpath = LocatorsRepository.commonGlobalSearch)
	WebElement commonGlobalSearch;

	@FindBy(xpath = LocatorsRepository.globalSearchTextEnter)
	WebElement globalSearchTextEnter;

	@FindBy(xpath = LocatorsRepository.displayedRecord)
	WebElement displayedRecord;

	@FindBy(xpath = LocatorsRepository.searchFilterApplyBtn)
	WebElement searchFilterApplyBtn;

	@FindBy(xpath = LocatorsRepository.searchByInitiatedBetweenDropdown)
	WebElement searchByInitiatedBetweenDropdown;

	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Document Repository ID')]")
	WebElement ddSelect_Document_Repository_ID; // Select Document_Repository by ID

	@FindBy(xpath = "//li[text()='Document Repository ID']")
	WebElement ddSelect_Document_Repository_ID1; // Select Document_Repository by ID

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Title')]")
	WebElement ddSelect_Repository_Title; //// Select Document_Repository by Title

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxDescription;// Document Title

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxMainDocType;// Document Unique Code
	// ----------------------------------------------------------------------------------------------

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr")
	WebElement displayedRecordRepo_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;// Highlight

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement displayedRecord_2;// Highlight

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[3]")
	WebElement displayedRecord_3;// Highlight / click

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[4]")
	WebElement displayedRecord_4;// Highlight

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[5]")
	WebElement displayedRecord_5;// Highlight

	@FindBy(xpath = "//td[@class='applyBtn']")
	WebElement buttonApply;

	@FindBy(xpath = "//input[@id='VersionType_0']")
	WebElement rdoBtnNew;

	@FindBy(xpath = "//input[@id='VersionType_1']")
	WebElement rdoBtnRevision;

	@FindBy(xpath = "//input[@id='VersionType_6']")
	WebElement rdoBtnDocumentCorrection;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::input[@id='PreparationRequest_DocumentDesc']")
	WebElement txtBoxDocumentTitle;

	@FindBy(xpath = "//span[text()='Existing Document Titles']/parent::button")
	WebElement linkExisting_Document_Title;

	@FindBy(xpath = "//span[text()='Existing Document Title List']")
	WebElement lblExistingDocumentTitleList;

	@FindBy(xpath = "//th[text()='Document Title']")
	WebElement lblExisting_DocumentTitle;

	@FindBy(xpath = "//th[text()='Document Number']")
	WebElement lblExisting_DocumentTitleNumber;
	// ---------------------------------------------------------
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

	@FindBy(xpath = "//span[text()='Document Title']")
	WebElement ddSearchByExiVerDoc2;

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

	// label Document title
	@FindBy(xpath = "//th[text()='Document Title']")
	WebElement lblDocTitleExiVerDoc;

	// label Version No
	@FindBy(xpath = "//th[text()='Version No.']")
	WebElement lblVersionNOExiVerDoc;

	// label Effective Form
	@FindBy(xpath = "//th[text()='Effective From']")
	WebElement lblEffectiveFormExiVerDoc;

	// label review before
	@FindBy(xpath = "//th[text()='Review Before']")
	WebElement lblRevwBfrExiVerDoc;

	// record limit in Existing version document
	@FindBy(xpath = "//input[@id='PreparationRequest_PrevVerPreReq_RecordLimit']/preceding-sibling::label")
	WebElement recordLimitExiVerDoc;

	// record in limit text box Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_RecordLimit")
	WebElement txtRecordLimitExiVerDoc;

	/*
	 * // Existing version Document -->drop down
	 *
	 * @FindBy(id = "select2-PreparationRequest_PrevVerPreReq_selectDdl-container")
	 * WebElement existingVerDocDropDown;
	 *
	 * // Existing version Document -->find text
	 *
	 * @FindBy(id = "PreparationRequest_PrevVerPreReq_FindTxt") // sop28 WebElement
	 * existingVerDocFindTxt;
	 */
	// radio button
	@FindBy(xpath = "//input[@name='recordSelection']")
	WebElement rdoExiVerDoc;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::tbody/descendant::td[1]/child::input")
	WebElement rdoExiVerDocument;

	// Existing version Document-->apply button
	@FindBy(id = "PreparationRequest_PrevVerPreReq_DisplayBtn")
	WebElement existingVerDocApplyBtn;

	// cancel button Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_cancelBtn")
	WebElement btnCancelExiVerDoc;

	// Existing version Document -->add button
	@FindBy(xpath = "//button[@id='PreparationRequest_PrevVerPreReq_selectBtn']")
	WebElement existingVerDocAddBtn;

	// -----------------------------------------------------------

	@FindBy(xpath = "//span[@id='PreparationRequest_DocumentTitle_CloseBtn']")
	WebElement closeBtnDocumentTitleList;

	@FindBy(xpath = "//div[@class='form-group']/child::input[@id='PreparationRequest_DocumentCode']")
	WebElement txtBoxDocumentUniqueCode;
	// ---------------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement btnTotalRecordCountMsg;

	@FindBy(xpath = "//div[@class='d-inline-block']/following::span[@id='btnClientSearch']")
	WebElement btnSearchFilterIcon;

	@FindBy(xpath = "//div[@class='dataTables_filter']/label/child::input")
	WebElement textGlobalSearchFilter;

	// ---------------------------------------------------------------------------------------------------------------------
	// label repository/section

	@FindBy(xpath = "//th[text()='Document Repository ID']")
	WebElement lblDocument_RepositoryID;

	@FindBy(xpath = "//th[text()='Title']")
	WebElement lbl_TitleRepo;

	@FindBy(xpath = "//select[@id='PreparationRequest_Repository_selectDdl']/parent::div/child::label")
	WebElement lblSearchByRepoSection;

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[text()='Document Repository List']")
	WebElement lblDocumentRepositoryList;

	@FindBy(xpath = "//button[@id='btnModal_PreparationRequest_Repository']")
	WebElement btnAddItemrepositoryOrSection;

	@FindBy(xpath = "//label[text()='Repository / Section']")
	WebElement lbl_RepositoryOrSection;

	@FindBy(id = "PreparationRequest_RepositorybtnAdvSearch")
	WebElement btnAdvanceSearchRepoOrSect;

	@FindBy(id = "PreparationRequest_Repository_CloseBtn")
	WebElement btnCloseRepoOrSect;

	@FindBy(xpath = "//span[text()='Document Repository ID']")
	WebElement ddRepositoryListSearchBox;

	@FindBy(id = "PreparationRequest_Repository_FindTxt")
	WebElement DDRepositoryTextBox;

	@FindBy(id = "PreparationRequest_Repository_DisplayBtn")
	WebElement btnApplyRepoOrSec;// apply btn for selecting Drop Down repo list.

	@FindBy(xpath = "//input[@name='recordSelection']")
	WebElement rdoBtnRepo_Section_selection;

	@FindBy(xpath = "//span[text()='Section List']")
	WebElement lbl_SectionList;

	@FindBy(xpath = "//table[@class='table']/child::thead/child::tr/child::th[1]")
	WebElement lbl_SectionID;

	@FindBy(xpath = "//table[@class='table']/child::thead/child::tr/child::th[2]")
	WebElement lbl_SectionTitle;

	// add button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_selectBtn")
	WebElement btnAdd_Section_List;

	// Add product element
	// -------------------------------------------------------------------------------------------------------

	@FindBy(xpath = "//button[@id='btnModal_PreparationRequest_Product']")
	WebElement btnAddProduct;

	@FindBy(xpath = "//button[@id='PreparationRequest_Product_selectBtn']")
	WebElement btnAddProductWindow;

	@FindBy(xpath = "//span[@id='PreparationRequest_ProductbtnClientSearch']")
	WebElement btnProductSearchFilterIcon;

	@FindBy(xpath = "//span[@class='Advanced Search' or  @id='PreparationRequest_ProductbtnAdvSearch']")
	WebElement btnAdvanceSearchProduct;

	@FindBy(xpath = "//span[@id='PreparationRequest_Product_CloseBtn']")
	WebElement closeBtnSearchProduct;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement select_product_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement select_product_2;

	@FindBy(xpath = "//span[@class='select2-selection select2-selection--single']/"
			+ "child::span[@id='select2-PreparationRequest_Product_selectDdl-container']")
	WebElement DDProductSearchBox;

	@FindBy(xpath = "//li[text()='Unique Code']")
	WebElement ddProduchUniqueCodeSelect;

	@FindBy(xpath = "//li[text()='Generic Name']")
	WebElement ddProduchGenericNameSelect;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='PreparationRequest_ProductbtnClientSearch']")
	WebElement searchIconProduct;

	@FindBy(xpath = "//input[@id='PreparationRequest_Product_FindTxt']")
	WebElement ddProduchtextBox;

	@FindBy(id = "PreparationRequest_Product_DisplayBtn")
	WebElement btnApplyProduct;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/child::td/child::input[@name='recordSelection']")
	WebElement displayRecordproduct;

	@FindBy(xpath = "//input[@data-ucode='Metformin']")
	WebElement displayRecordproduct1;

	@FindBy(xpath = "//button[@id='PreparationRequest_Product_selectBtn' and @class='caliber-button-primary']")
	WebElement btnAddproduct;

	@FindBy(xpath = "//span[@class='popup-value-item-close PreparationRequest_Productremove-singlepopup']")
	WebElement btnClose_Added_Product;

//----------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = "//a[contains(@id, 'btnModal_')]/parent::div/preceding-sibling::textarea[contains(@id, 'Remarks')]")
	WebElement txtAreaRemarks;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::input[@id='btnConfirm_1']")
	WebElement btnSubmitEsign;

	@FindBy(xpath = "//div[@class='sub-page-layout-footer-actions']/following::button[@id='btnSubmit']")
	WebElement btnSubmitEsign1;

	@FindBy(xpath = "//div[@class='sub-page-layout-footer-actions']/child::input[@id='btnConfirm']")
	WebElement btnSubmitEsign_ReInitiation;

	@FindBy(xpath = "//label[@class='esign_label']/following::input[@id='txtESignPassword']")
	WebElement txtPasswordEsign;

	@FindBy(xpath = "//div[@class='modal-footer esign-footer d-flex justify-content-around']"
			+ "/child::button[@id='Submit_Esign']")
	WebElement btnProceedEsign;

	// Element for Document Preparation Request Registration and Approval for
	// review/approval purpose

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Transactions']//a[@id='DMS_Document Manager_Transactions_MENU0041']")
	WebElement btnMytasks;

	@FindBy(xpath = "//span[text()='Document Tasks']//parent::li")
	WebElement btnDocumentTasks;

	@FindBy(id = "SrhUniqueCode")
	WebElement txtArea;

	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddUniqueCodeSearch;
//-- Common Elements

	@FindBy(xpath = "//div[@class='d-inline-block mr-1' and @id='decisiondiv_2']")
	WebElement lblRdoButtonApprove;

	@FindBy(xpath = "//input[@id='SelectedDecision_2']")
	WebElement rdoButtonApprove;

	@FindBy(xpath = "//div[@class='d-inline-block mr-1' and @id='decisiondiv_3']")
	WebElement lblRdoButtonReturn;

	@FindBy(xpath = "//div[@class='d-inline-block mr-1']/child::input[@id='SelectedDecision_3']")
	WebElement rdoButtonReturn;

	@FindBy(xpath = "//div[@class='d-inline-block mr-1' and @id='decisiondiv_4']")
	WebElement lblRdoButtonDrop;

	@FindBy(xpath = "//div[@class='d-inline-block mr-1']/child::input[@id='SelectedDecision_4']")
	WebElement rdoButtonDrop;

	@FindBy(xpath = "//textarea[@id='Remarks']/self::textarea")
	WebElement txtRemarksArea;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;
	// --------------------------------------------------------------------------------------------------------------
	// Re-Initiation Elements
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement lbl_RemarkReason_Re_Initiation;

	@FindBy(xpath = "//a[@id='btnModal_PreparationRequest_Remarks']")
	WebElement linkAddRemarks_ReInitiation;

	@FindBy(xpath = "//a[@id='btnModal_Remarks' or text()='+ Add']")
	WebElement linkAddRemarksReasons_Standard;

	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement rdoBtnRe_Initiated_Reason;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement rdoBtnApproved_Reason;

	@FindBy(xpath = "//button[@id='Remarks_selectBtn' or text()='Add']")
	WebElement btnAddApproved_Reason;

	@FindBy(xpath = "//input[@data-ucode='Dropped']")
	WebElement rdoBtnDropped_Reason;

	@FindBy(xpath = "//button[@id='PreparationRequest_Remarks_selectBtn']")
	WebElement btnAddRe_Initiated_Reason;

	@FindBy(xpath = "//label[text()='Repository / Section']")
	WebElement lblRepositiorySection;

	@FindBy(xpath = "//div[@id='PreparationRequest_RepositoryCodeDiv']")
	WebElement val_RepositiorySection;

	@FindBy(xpath = "//label[@class='title-heading' and @for='PreparationRequest_VersionType']")
	WebElement lblDocumentVersionType;

	// Elements for Audit Trails
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement lblAuditTrailsHeading;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement lblAuditTrailsSubHeading;

	@FindBy(xpath = "//li[text()='Document Unique Code']")
	WebElement ddDocumentUniqueCodeSearch;

	// Audit Trails header Top
	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[1]")
	WebElement lblUniqueCodeAT;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[2]")
	WebElement lblVersionNumberAT;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[3]")
	WebElement lblDocumentTitleAT;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[4]")
	WebElement lblTargetDateAT;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[5]")
	WebElement lblInitiatedByAT;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[6]")
	WebElement lblInitiatedOnAT;

	// Audit trails validation Element
	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lblDocumentTypeName;

	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement documentTypename;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lblDepartment;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement Department;

	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]")
	WebElement lbldocument_Repository_Section;

	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]/following-sibling::span")
	WebElement document_Repository_Section;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement lblDepartment_Name;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement department_Name;

	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lblDocument_Version_Type;

	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement document_Version_Type;

	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lblinitial_Document_Title;

	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement initial_Document_Title;

	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lblfinal_Document_Title;

	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement final_Document_Title;

	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement Existing_Version_DocumentCode;

	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lblUnique_Code_Definition;

	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement unique_Code_Definition;

	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lbldocument_base_Code;

	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement document_base_Code;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lbldocument_Unique_Code;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement document_Unique_Code;

	@FindBy(xpath = "//label[contains(text(),'Product')]")
	WebElement lblProductName;

	@FindBy(xpath = "//label[contains(text(),'Product')]/following-sibling::span")
	WebElement product_Name;

	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lblDocument_Version_Number;

	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement document_Version_Number;

	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement documentChangeControlNumberAT;

	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valueApprover_1AssignedTo;

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]")
	WebElement lblRemarksReasons;

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]/following-sibling::span")
	WebElement remarksReasonsAT;

	@FindBy(xpath = "//span[contains(text(),'Remarks/Reason')]")
	WebElement lblRemarksReasonsEvents; // for All Audit trails event

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]/following-sibling::span")
	WebElement Remarks_Reasons; // for text box remarks field

	@FindBy(xpath = "//h6[contains(text(),'Final Status :')]")
	WebElement lblFinalStatus;

	@FindBy(xpath = "//span[contains(text(),'Events')]")
	WebElement lblEventsAuditTrails;

	@FindBy(xpath = "//div[@class='approve-status']/child::span[1]")
	WebElement lbl_ValNoOfApprovalRequird_1;

	@FindBy(xpath = "//div[@class='approve-status']/child::span[2]")
	WebElement lblValNoOfApprovalCompleted_0;

	@FindBy(xpath = "//div[@class='approve-status']/child::span[2]")
	WebElement lblValNoOfApprovalCompleted_1;

	@FindBy(xpath = "//p[text()='Initiated']")
	WebElement lblInitiated; // Iniiation label

	@FindBy(xpath = "//p[text()='Initiated']/following-sibling::p[1]")
	WebElement initiated_By; // Initiator Skumar 5

	@FindBy(xpath = "//p[text()='Initiated']/following-sibling::p[2]")
	WebElement initiation_Date; // Initiation Time

	@FindBy(xpath = "//p[text()='Initiated']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblinitiationRemarks;

	@FindBy(xpath = "//p[text()='Initiated']/following-sibling::p[3]")
	WebElement initiationRemarks;

	@FindBy(xpath = "//p[text()='Returned']")
	WebElement lblReturned; // ruturned Label

	@FindBy(xpath = "//p[text()='Returned']/following-sibling::p[1]")
	WebElement returned_By;// returned By skumar4

	@FindBy(xpath = "//p[text()='Returned']/following-sibling::p[2]")
	WebElement returned_Date;

	@FindBy(xpath = "//p[text()='Returned']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblReturnedRemarks;

	@FindBy(xpath = "//p[text()='Returned']/following-sibling::p[3]")
	WebElement returnedRemarks;

	@FindBy(xpath = "//p[text()='Re-Initiated' and @id='status-message-1-2']")
	WebElement lblRe_Initiated;// Re-initiated label

	@FindBy(xpath = "//p[text()='Re-Initiated' and @id='status-message-1-2']/following-sibling::p[1]")
	WebElement reinitiated_By;// reinitiaed_By Skumar 5

	@FindBy(xpath = "//p[text()='Re-Initiated' and @id='status-message-1-2']/following-sibling::p[2]")
	WebElement reinitiated_Date;

	@FindBy(xpath = "//p[text()='Re-Initiated' and @id='status-message-1-2']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblRe_initiatedRemarks;

	@FindBy(xpath = "//p[text()='Re-Initiated' and @id='status-message-1-2']/following-sibling::p[3]")
	WebElement reInitiatedRemarks;

	@FindBy(xpath = "//p[text()='Approved']")
	WebElement lblApproved;// Approved label

	@FindBy(xpath = "//p[text()='Approved']/following-sibling::p[1]")
	WebElement approved_By;// Approved By Skumar 4

	@FindBy(xpath = "//p[text()='Approved']/following-sibling::p[2]")
	WebElement approved_Date;//

	@FindBy(xpath = "//p[text()='Approved']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblApprovedRemarks;

	@FindBy(xpath = "//p[text()='Approved']/following-sibling::p[3]")
	WebElement approvedRemarks;//

	@FindBy(xpath = "//p[text()='Dropped']")
	WebElement lblDropped;// Re-initiated label

	@FindBy(xpath = "//p[text()='Dropped']/following-sibling::p[1]")
	WebElement dropped_By;// reinitiaed_By Skumar 5

	@FindBy(xpath = "//p[text()='Dropped']/following-sibling::p[2]")
	WebElement dropped_Date;

	@FindBy(xpath = "//p[text()='Dropped']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblDroppedRemarks;

	@FindBy(xpath = "//p[text()='Dropped']/following-sibling::p[3]")
	WebElement droppedRemarks;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']/child::span")
	WebElement btnClose_AuditTrails;

	@FindBy(xpath = "//span[text()='Audit Trails']/parent::div")
	WebElement lbl_AuditTrailsDocumentStageHeading;

	@FindBy(xpath = "//span[text()='Audit Trails']/parent::span")
	WebElement lbl_310AuditTrailsDocumentStageHeading;

	// --------------------------------------------------------------------------------------
	// Highlight Element for My document task header top table names

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[1]")
	WebElement lblDocUniqueCodeMyTasks;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[2]")
	WebElement lblDocTitleMyTasks;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[3]")
	WebElement lblDocTypeMyTasks;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[4]")
	WebElement lblStageMyTasks;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[5]")
	WebElement lblInchargeGroup_UserTasks;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::thead/tr/th[6]")
	WebElement lblStatusMyTasks;

//--------------------------------------------------------------------------------------	
	// Highlight Element for Prep Req init page

	@FindBy(xpath = "//span[@id='MainTitle' or text()=' Document Preparation Request']")
	WebElement lblPageHeading;

	@FindBy(xpath = "//span[@id='SubTitle' or text()='Registration Initiation']")
	WebElement lblPage_SubHeading;

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[text()='Main Document Type List']")
	WebElement lblMain_DocumentTypeList;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblDocRecordPerPage;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr/child::td[@class='dataTables_empty']")
	WebElement msgDisplayNoDataAvailable;

	// Records per page
	@FindBy(xpath = "//td[@class='recPerPage']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage;
	// page number label
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblDocPageNumBoxtxt;

	@FindBy(xpath = "//label[text()='Page No.']/following::input[@id='PageNo']")
	WebElement inputTxtPageNumBox;

	@FindBy(xpath = "//td[@class='recPerPage']/child::span[ @class='field-validation-error' or @id='PageSize-error']")
	WebElement errMsgRecordPerPage;

	@FindBy(xpath = "//td[@class='pageNo']/child::span[ @class='field-validation-error' or @id='PageNo-error']")
	WebElement errMsgPageNumber;

	@FindBy(xpath = "//span[@id='PageNo-error']") // for 99999 max no validation
	WebElement errMsgMaxPageNumber;

	// label searchby
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// main document type label
	@FindBy(xpath = "//th[text()='Main Document Type']")
	WebElement lblmainDocType;

	// description label
	@FindBy(xpath = "//th[text()='Description']")
	WebElement lblDescription;

	// Document Type
	@FindBy(xpath = "//label[text()=' Document Type ']")
	WebElement lblDocType;

	// document type name
	@FindBy(xpath = "//label[@id='DocumentTypeLbl']")
	WebElement val_DocTypeName;

	// label department name
	@FindBy(xpath = "//label[text()=' Department Name ']")
	WebElement lblDeptName;

	@FindBy(xpath = "//label[@id='RepDomainNameLbl']")
	WebElement val_DeptName;

	@FindBy(xpath = "//label[text()=' Department Type ']")
	WebElement lblDepartmentType;

	@FindBy(xpath = "//label[@id='DomainTypeLbl']")
	WebElement val_DepartmentType;

	// document Version type
	@FindBy(xpath = "//label[@for='PreparationRequest_VersionType']")
	WebElement lblDeptVersionType;

	// Document New radio button
	@FindBy(xpath = "//input[@id='VersionType_0']/..")
	WebElement lblRdoBtndocumentNew;

	// Document Revision radio button
	@FindBy(xpath = "//input[@id='VersionType_1']/..")
	WebElement lblRdoBtndocumentRevision;

	// Document Correction radio button
	@FindBy(xpath = "//input[@id='VersionType_6']/..")
	WebElement lblRdoBtndocumentCorrection;

	// Document Unique Code
	@FindBy(xpath = "//label[text()=' Document Unique Code ']") //
	WebElement lblDocUniqueCode;

	@FindBy(xpath = "//input[@id='PreparationRequest_DocumentCode']") //
	WebElement valDocUniqueCode;

	@FindBy(xpath = "//label[text()='Document Title' and @for='PreparationRequest_DocumentDesc']")
	WebElement lblDocumentTitle;

	@FindBy(xpath = "//span[text()='Enter Value' or @id='PreparationRequest_DocumentDesc-error']/parent::span")
	WebElement errMsg_EnterValue_DocumentTitle;

	@FindBy(xpath = "//span[text()='Enter Value' and @id='PreparationRequest_DocumentCode-error']/parent::span")
	WebElement errMsg_EnterValue_DocUniqueCode;

	@FindBy(xpath = "//span[text()='Enter Value' and @id='PreparationRequest_RemarksReasons-error']/parent::span")
	WebElement errMsg_EnterValue_Remarks_Reason;

	@FindBy(xpath = "//div/child::input[@id='PreparationRequest_DocumentDesc']")
	WebElement valDocumentTitle;

	// Document Version Number
	@FindBy(xpath = "//label[text()='Document Version Number']")
	WebElement lbldocVersionNum;

	// PreparationRequestVersionNo
	@FindBy(xpath = "//input[@id='PreparationRequest_VersionNo']")
	WebElement valVersionNumber;

	// Chnage control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']")
	WebElement labelChangeContronNumber;
	// textbox change control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']/following-sibling::input")
	WebElement textChangeContronNumber;

	@FindBy(xpath = "//label[contains(text(), 'Remarks')] ")
	WebElement remarksReasonsField;

	@FindBy(id = "PreparationRequest_RemarksReasons")
	WebElement remarksReasonsTextbox;

	@FindBy(xpath = "//label[text()='Product']")
	WebElement lblProductCaption;

	@FindBy(xpath = "//label[text()='Product']/./following::div/child::span[@class='popup-value-item-text']/parent::div")
	WebElement valProductCaption;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-title']/child::span[@id='pageTitle']/child::span[text()='Product List']")
	WebElement lblProductListInFrame;

	@FindBy(xpath = "//span[@id='PreparationRequest_ProductBaseId-error']")
	WebElement errMsgProduct;// select Value

	@FindBy(xpath = "//label[@for='PreparationRequest_RemarksReasons' or text()=' Remark / Reason ']")
	WebElement lblRemarks_Reason;

	@FindBy(xpath = "//label[@for='PreparationRequest_RemarksReasons' or text()=' Remark / Reason ']/following-sibling::textarea")
	WebElement lblTextArea_Remarks_Reason;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-main']/child::div/child::span/child::span[text()='Standard Remarks/Reasons']")
	WebElement lblRemarks_ReasonHeading;// for standard reason change list

	@FindBy(xpath = "//table[@id='ListTabStd']/child::thead/child::tr")
	WebElement lblRemarks_Reason_SubHeading;// for standard reason change list

	@FindBy(xpath = "//span[text()='Enter Value']/parent::span")
	WebElement lblErrorMsg_EnterValue;

	@FindBy(xpath = "//span[text()='Select Value']/parent::span")
	WebElement lblErrorMsg_SelectValue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Generic Name']")
	WebElement lblGenericName;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Unique Code']")
	WebElement lblUniqueCode;

	@FindBy(xpath = "//button[@id='PreparationRequest_Product_cancelBtn']")
	WebElement lblCancelButton;// Product window

	@FindBy(xpath = "//span[text()='Document Repository List']")
	WebElement lblDocumentRepositoryListHeading;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Document Repository ID']")
	WebElement lblDocumentRepositoryID;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Title']")
	WebElement lblTitle;

	@FindBy(xpath = "//button[@id='PreparationRequest_Repository_Section_cancelBtn']")
	WebElement lblCancelButton_Repository;// Product window
	// ---------------------------------------------------------------------------------

	// =================================================================
	// Approver 1 assigned to user group Preparation Request--------------

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']/preceding::label[contains(text(),'Approver-1 Assigned To ')]")
	WebElement label_Approver_1Assigned;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement button_Add_Approver_1Assigned;

	@FindBy(xpath = "//button[@id='btnModal_PreparationRequest_ToUserToGroup_0']")
	WebElement button_Add_Approver_1AssignedAtPreprationRequest;

	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkFlowSelection;

	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeSubHeading;

	@FindBy(xpath = "//label[text()='Incharge']")
	WebElement lblInchargeSubHeading;

	@FindBy(xpath = "(//span[text()='User List'])[1]")
	WebElement lblUserListHeadingSingleUser;

	@FindBy(xpath = "//div[@id='Preparation_UserList0_filterpanel']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUser;

	@FindBy(xpath = "//div[@id='PreparationRequest_UserList0_filterpanel']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUserPrepReq;

	@FindBy(xpath = "//span[@id='Preparation_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserList;

	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserListPrepReq;

	@FindBy(xpath = "//div[@id='ListTab_filter']/label/input[@class='form-control caliber-textbox']")
	WebElement global_SearchArea;

	@FindBy(id = "Preparation_UserList0_CloseBtn")
	WebElement btn_Close_User_list;

	@FindBy(id = "PreparationRequest_UserList0_CloseBtn")
	WebElement btn_Close_User_listPrepReq;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement btn_Add_AssignedtoUserApproval;

	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_0']/parent::div")
	WebElement rdoBtn_AssignToUser;

	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_A1_0']")
	WebElement rdoBtn_AssignToUserPrepRequest;

	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_A1_0']/parent::div")
	WebElement rdoBtn_AssignToUserPrepRequest320;

//	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_A1_1']/parent::div")
//	WebElement rdoBtn_AssignToUserGroupPrepRequest320;
	@FindBy(xpath = "//input[@type='radio']/following-sibling::label[text()='Assign To Group']")
	WebElement rdoBtn_AssignToUserGroupPrepRequest320;

	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_A1_1']")
	WebElement rdoBtn_AssignToUserGroupPrepRequest;

	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0UserGrpDetBtn']")
	WebElement link_review_ApprovalGroup;

	@FindBy(xpath = "//button[@id='PreparationRequest_ToUserToGroup_0UserGrpDetBtn']")
	WebElement link_review_ApprovalGroupPrepReq;

	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement btn_Cancel_ApprovalGroup;

	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement btn_Cancel_ApprovalGroupPrepReq;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_UserList0']")
	WebElement add_ItemSingle_User;

	@FindBy(xpath = "//button[@id='btnModal_PreparationRequest_UserList0']")
	WebElement add_ItemSingle_UserPrepRequest;

	@FindBy(xpath = "//div[@id='Preparation_UserList0_filterpanel']/div/div/label/following::span[@class='select2-selection__arrow']")
	WebElement dd_Search_BoxUserList;

	@FindBy(xpath = "//span[@id='select2-PreparationRequest_UserList0_selectDdl-container']")
	WebElement dd_Search_BoxUserListPrepReq;

	@FindBy(xpath = "//span[@id='Preparation_UserList0btnAdvSearch']")
	WebElement btn_AdvanceSearchUserList;

	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0btnAdvSearch']")
	WebElement btn_AdvanceSearchUserListPrepReq;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users')]")
	WebElement dd_SelectUserLIst_ByUser;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Role')]")
	WebElement dd_SelectUserLIst_ByRole;

	@FindBy(xpath = "//input[@id='Preparation_UserList0_FindTxt']")
	WebElement txtBox_UserList;

	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_FindTxt']")
	WebElement txtBox_UserListPrepReq;

	@FindBy(xpath = "//input[@id='Preparation_UserList0_DisplayBtn']")
	WebElement btnApply_UserList;

	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_DisplayBtn']")
	WebElement btnApply_UserListPrepReq;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUserSingle; // select by single user from users

	@FindBy(xpath = "//button[@id='Preparation_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSingle; // select by single user from users add button

	@FindBy(xpath = "//button[@id='PreparationRequest_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSinglePrepReq; // select by single user from users add button

	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSingle;

	@FindBy(xpath = "//button[@id='PreparationRequest_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSinglePrepReq;

	// --------------------------------------------------------------------------------

	// Approval stage elements

	@FindBy(xpath = "//span[@id='MainTitle']")
	WebElement lblApprovalPageHeading;

	@FindBy(xpath = "//span[@id='SubTitle']")
	WebElement lblApprovalPage_SubHeading;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement lblRevision_Registration; // At approval page

	// -------------------------------------------------------------------------------

//-------------------------------------------------------------------------------

	public DocumentPreparationRequestRegistrationApprovalAuditTrails() {

		PageFactory.initElements(driver, this);

	}

	/*
	 * This Method is for Document Preparation request from the Document type to
	 * prepare document
	 */
	public void newFlowdocumentPreparationRequestRegistrationWithAuditTrails(HashMap<String, String> testData) {

		s = "";
		N = "-000";

		prop = com.Automation.Utils.ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

			s = TextUtils.randomvalue(3);

		}
		documentTitleUniqueCodeval = "QA-Prod-";
		setUniquecode(initUniquecode = documentTitleUniqueCodeval + s);

		// s = TextUtils.randomvalue(3);

		waitForElementVisibile(docsiqIcon);
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		waitForElementVisibile(transactionMenu);
		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				CommonStrings.TransactionMenu_DSC.getValue());
		click3(documentPreparationRequestMenu, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clickd." + "</div>" + "<div><b>*</b> "
						+ "'Main Document Type List' screen should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain 'Main Document Type' and 'Description' columns.",
				"'Document Preparation Request' menu is clickd." + "</div>" + "<div><b>*</b> "
						+ "'Main Document Type List' screen is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains 'Main Document Type' and 'Description' columns.",
				"'Document Preparation Request' menu.");
		switchToBodyFrame(driver);
		// TimeUtil.shortWait();

		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					testData.get("documentType"), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					testData.get("documentType"), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// --------------------------------------------------------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_MainDocumentType, "'Main Document Type' option",
				"'Main Document Type' option should be clicked.", "'Main Document Type' option", "Main Document Type");
		sendKeys(txtBoxMainDocType, "Enter with valid 'Main Document Type'", testData.get("documentTypeVal"),
				"should be enter with valid 'Main Document Type'", "valid <b>'Main Document Type'</b>",
				"Main Document Type");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// ---------------------------------------------------------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Description, "'Description' option", "'Description' option should be clicked.",
				"'Main Document Type' option", "Description");
		sendKeys(txtBoxDescription, "Enter with valid 'Description'", testData.get("documentType"),
				"should be enter with valid 'Description'", "valid <b>'Description'</b>", "Description");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		highlightElement(driver, lblmainDocType);
		highlightElement(driver, lblDescription);
		click2(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> "
						+ "'Main Document Type List' screen should be displayed." + "<div><b>*</b> "
						+ "The screen should contain 'Main Document Type' and 'Description' columns.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "'Main Document Type List' screen is displayed." + "<div><b>*</b> "
						+ "The screen contains 'Main Document Type' and 'Description' columns.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// ------------------------------------------------------------
		waitForElementVisibile(lblPageHeading);

		waitForElementVisibile(lblPage_SubHeading);

		// ------------------------------------------------------------------
//       Add Repository section--------------------------------------------
//
		TimeUtil.mediumWait();
		click3(btnAddItemrepositoryOrSection, "'Repository/ Section' button.",
				"'Repository/ Section' button should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Repository List' window should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain 'Document Repository ID' and 'Title' should be as header columns.",
				"'Repository/ Section' button is clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Repository List' window is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains 'Document Repository ID' and 'Title' be as header columns.",
				"'Repository/ Section' button.");

		waitForElementVisibile(btnCloseRepoOrSect);

		// TimeUtil.shortWait();
		// --- select Repo by Document Repository ID----
		waitForElementVisibile(lblDocumentRepositoryList);

		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
//		click(searchBox, "searchBox");
		click3(ddSelect_Document_Repository_ID, "'Document Repository ID' option.",
				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option.",
				"'Document Repository ID' option.");
		sendKeys(DDRepositoryTextBox, "Enter with valid 'Document Repository ID'", testData.get("documentRepositoryID"),
				"should be enter with valid 'Document Repository ID'", "valid <b>'Document Repository ID'</b>",
				"Document Repository ID");
		TimeUtil.mediumWait();
		for (int i = 0; i <= 5; i++)

			try {
				TimeUtil.shortWait();
				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();

				break;

			} catch (Exception e) {

			}
		waitForElementVisibile(lblDocument_RepositoryID);
		TimeUtil.shortWait();

		waitForElementVisibile(lbl_TitleRepo);

		waitForElementVisibile(displayedRecord_1);

		// TimeUtil.shortWait();
		// --- select Repo by Title---

		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());

		click3(ddSelect_Repository_Title, "'Title' option.", "'Title' option should be clicked.", "'Title' option.",
				"'Title' option.");

		sendKeys(DDRepositoryTextBox, "Enter with valid 'Title'", testData.get("repositoryTitle"),
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");

		waitForElementVisibile(btnApplyRepoOrSec);

		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		TimeUtil.mediumWait();

		waitForElementVisibile(lbl_TitleRepo);

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		TimeUtil.shortWait();

		for (int i = 0; i <= 5; i++)

			try {
				TimeUtil.shortWait();
				click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
						CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
						CommonStrings.SelectedRecord_DSC.getValue());

				break;

			} catch (Exception e) {

			}

		waitForElementVisibile(lbl_SectionList);

		waitForElementVisibile(lbl_SectionID);

		waitForElementVisibile(lbl_SectionTitle);

		TimeUtil.shortWait();
		click3(rdoBtnRepo_Section_selection, "Selected section.", "Selected section should be clicked.",
				"Selected section.", "Selected section.");
		click3(btnAdd_Section_List, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + "Should be cliked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Initiation' screen should be displayed.",
				CommonStrings.Addbutton_Str.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Initiation' screen is displayed.",
				CommonStrings.Addbutton_Str.getValue());

		scrollToViewElement(val_DocTypeName);

		highLightElement(driver, val_DocTypeName, val_DocTypeName.getText(), test);

		highLightElement(driver, val_DeptName, val_DeptName.getText(), test);

		highLightElement(driver, val_DepartmentType, val_DepartmentType.getText(), test);
		TimeUtil.shortWait();

		click3(rdoBtnRevision, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();

		click3(rdoBtnDocumentCorrection, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();

		TimeUtil.shortWait();
		click3(rdoBtnNew, "Selected radio button", "Selected radio button should be clicked.", "Selected radio button.",
				"Selected radio button");

		// ===============New Document request initiation flow=========
		scrollToViewElement(lblRdoBtndocumentNew);

		TimeUtil.shortWait();
		click3(rdoBtnNew, "Selected radio button", "Selected radio button should be clicked.", "Selected radio button.",
				"Selected radio button");
		TimeUtil.shortWait();
		click3(linkExisting_Document_Title, "'Existing Documents Titles' button.",
				"'Existing Documents Titles' button should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Existing Document Title list' window screen should be displayed.",
				"'Existing Documents Titles' button." + "</div>" + "<div><b>*</b> "
						+ "'Existing Document Title list' window screen is displayed.",
				"Existing document button");
		TimeUtil.mediumWait();
		waitForElementVisibile(lblExistingDocumentTitleList);

		waitForElementVisibile(lblExisting_DocumentTitle);

		waitForElementVisibile(lblExisting_DocumentTitleNumber);

		click3(closeBtnDocumentTitleList, "close button", "close button", "close button should be clicked.",
				"close button.");
		TimeUtil.shortWait();

		sendKeys(txtBoxDocumentTitle, "Enter with valid 'Unique Code'", initUniquecode,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();

		sendKeys(txtBoxDocumentUniqueCode, "Enter with valid 'Unique Code'", initUniquecode,
				"Should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");

		WebElement versionNo = driver.findElement(By.xpath("//input[@id='PreparationRequest_VersionNo']"));

		valueVersionNumber = versionNo.getAttribute("value");

		System.out.println("value Version Number-" + valueVersionNumber);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//
		sendKeys(textChangeContronNumber, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("changeControlNumber"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");

		try {
			if (remarksReasonsField.isDisplayed()) {
				sendKeys(remarksReasonsTextbox, "Enter 'Remarks/Reasons' into the 'Remarks/Reasons' textbox.",
						testData.get("RemarksReasons"), "Entered 'Remarks/Reasons' into the 'Remarks/Reasons' textbox.",
						"Remarks/Reasons", "Remarks/Reasons");
			} else {
				System.out.println("Remarks/Reasons element is not found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			// ===============Approver-1 Assigned To flow==========
			TimeUtil.mediumWait();
			scrollToViewElement(button_Add_Approver_1AssignedAtPreprationRequest);
			click3(button_Add_Approver_1AssignedAtPreprationRequest, "Add button Approver-1 Assigned",
					"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
			highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

			waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
			TimeUtil.shortWait();
			click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button Assigned to UserGroup",
					"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
			waitForElementVisibile(rdoBtn_AssignToUserPrepRequest);
			TimeUtil.shortWait();
			click3(rdoBtn_AssignToUserPrepRequest, "Radio button Assigned to User", "Radio button Assigned to User",
					"Radio button Assigned to User", "Radio button");
			click3(add_ItemSingle_UserPrepRequest, "Add item single User ", "Add item single User ",
					"Add item single User ", "Add item single User ");
			waitForElementVisibile(lblUserListHeadingSingleUser);
			highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
			click3(global_searchIcon_UserListPrepReq, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Search this page Icon");
			waitForElementVisibile(btn_Close_User_listPrepReq);
			highLightElement(driver, btn_Close_User_listPrepReq, btn_Close_User_listPrepReq.getText(), test);
			// By role-------------------

			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

			click3(dd_Search_BoxUserListPrepReq, "Dropdown User List", "Dropdown User List", "Dropdown User List",
					"Dropdown User List");
			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

			click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
			sendKeys(txtBox_UserListPrepReq, "Enter valid Role", testData.get("role") + "%",
					"Should be Enter valid User Role", " valid User Role", "User Role");
			click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
					CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
					CommonStrings.ApplyButton_DSC.getValue());
			TimeUtil.shortWait();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
			click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
					"Radio button singleuser", "Radio button single user");
			waitForElementVisibile(displayedRecord_1);
			TimeUtil.shortWait();

			TimeUtil.shortWait();
			// By Users--------------------------------------------
			TimeUtil.shortWait();
			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

			click3(dd_Search_BoxUserListPrepReq, "Drop Down User List", "Drop Down User List", "Drop Down User List",
					"Drop Down User List");
			click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
					"User List");
			sendKeys(txtBox_UserListPrepReq, "Enter valid user", testData.get("users") + "%",
					"Should be Enter valid user", "valid user", "User List");
			click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
					CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
					CommonStrings.ApplyButton_DSC.getValue());
			TimeUtil.mediumWait();
			waitForClickability(rdo_Button_SelectUserSingle);
			TimeUtil.shortWait();
			click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
					"Radio button single user", "Radio button   single user");
			waitForElementVisibile(displayedRecord_1);

			click3(btn_AddSelected_UserSinglePrepReq, "Add button for Single user", "Add button for Single user",
					"Add button for Single user", "Add button");

			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			// Assign to user group-----------
			waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
			click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button for assign user Group",
					"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(link_review_ApprovalGroupPrepReq, "review approval group", "review approval group",
					"review approval group", "HyperLink");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(btn_Cancel_ApprovalGroupPrepReq, "Cancel button approval group", "Cancel button approval group",
					"Cancel button approval group", "Cancel button");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(btn_Main_AddSelected_UserSinglePrepReq, "main add button", "main add button", "main add button",
					"add button");
			// ======================================================================

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			// ============Approver-1 Assigned To flow for 320==========
			TimeUtil.mediumWait();
			scrollToViewElement(button_Add_Approver_1AssignedAtPreprationRequest);
			click3(button_Add_Approver_1AssignedAtPreprationRequest, "Add button Approver-1 Assigned",
					"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
			highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

			waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest320);
			TimeUtil.shortWait();
			click3(rdoBtn_AssignToUserGroupPrepRequest320, "Radio button Assigned to UserGroup",
					"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
			waitForElementVisibile(rdoBtn_AssignToUserPrepRequest320);
			TimeUtil.shortWait();
			click3(rdoBtn_AssignToUserPrepRequest320, "Radio button Assigned to User", "Radio button Assigned to User",
					"Radio button Assigned to User", "Radio button");
			click3(add_ItemSingle_UserPrepRequest, "Add item single User ", "Add item single User ",
					"Add item single User ", "Add item single User ");
			waitForElementVisibile(lblUserListHeadingSingleUser);
			highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
			click3(global_searchIcon_UserListPrepReq, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Search this page Icon");
			waitForElementVisibile(btn_Close_User_listPrepReq);
			highLightElement(driver, btn_Close_User_listPrepReq, btn_Close_User_listPrepReq.getText(), test);
			// By role-------------------

			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

			click3(dd_Search_BoxUserListPrepReq, "Dropdown User List", "Dropdown User List", "Dropdown User List",
					"Dropdown User List");
			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

			click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
			sendKeys(txtBox_UserListPrepReq, "Enter valid Role", testData.get("role") + "%",
					"Should be Enter valid User Role", " valid User Role", "User Role");
			click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
					CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
					CommonStrings.ApplyButton_DSC.getValue());
			TimeUtil.shortWait();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
			click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
					"Radio button singleuser", "Radio button single user");
			waitForElementVisibile(displayedRecord_1);
			TimeUtil.shortWait();

			TimeUtil.shortWait();
			// By Users--------------------------------------------
			TimeUtil.shortWait();
			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

			click3(dd_Search_BoxUserListPrepReq, "Drop Down User List", "Drop Down User List", "Drop Down User List",
					"Drop Down User List");
			click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
					"User List");
			sendKeys(txtBox_UserListPrepReq, "Enter valid user", testData.get("users"), "Should be Enter valid user",
					"valid user", "User List");
			click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
					CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
					CommonStrings.ApplyButton_DSC.getValue());
			TimeUtil.mediumWait();
			waitForClickability(rdo_Button_SelectUserSingle);
			TimeUtil.shortWait();
			click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
					"Radio button single user", "Radio button   single user");
			waitForElementVisibile(displayedRecord_1);

			click3(btn_AddSelected_UserSinglePrepReq, "Add button for Single user", "Add button for Single user",
					"Add button for Single user", "Add button");

			TimeUtil.mediumWait();
			// Assign to user group-----------
			waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest320);
			click3(rdoBtn_AssignToUserGroupPrepRequest320, "Radio button for assign user Group",
					"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
			click3(link_review_ApprovalGroupPrepReq, "review approval group", "review approval group",
					"review approval group", "HyperLink");
			click3(btn_Cancel_ApprovalGroupPrepReq, "Cancel button approval group", "Cancel button approval group",
					"Cancel button approval group", "Cancel button");
			click3(btn_Main_AddSelected_UserSinglePrepReq, "main add button", "main add button", "main add button",
					"add button");
			// ======================================================================
		}

//		// ======Add Product flow=====================================
//		TimeUtil.shortWait();
//		scrollToViewElement(btnAddProduct);
//		click3(btnAddProduct, "'Product' Add Item button.", "'Product' Add Item button should be clicked." + "</div>"
//				+ "<div><b>*</b> " + "'Product List' window should be displayed." + "</div>" + "<div><b>*</b> "
//				+ "The screen  should contain list of all active 'Products' with 'Unique Code' and 'Generic Name' as column headers.",
//				"'Product' Add Item button." + "</div>" + "<div><b>*</b> " + "'Product List' window is displayed."
//						+ "</div>" + "<div><b>*</b> "
//						+ "The screen contains list of all active 'Products' with 'Unique Code' and 'Generic Name' as column headers.",
//				"'Product' Add Item button.");
//		click3(btnProductSearchFilterIcon, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
//
//		sendKeys(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//				testData.get("findProductNameVal"), CommonStrings.ClientSearchInputField_AC.getValue(),
//				CommonStrings.ClientSearchInputField_AR.getValue(),
//				CommonStrings.ClientSearchInputField_DSC.getValue());
//
//
//
//
//
//		click3(displayRecordproduct, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		TimeUtil.shortWait();
//		click3(btnAddProductWindow, "selected required 'Product' and click 'Add' button.",
//				"Selected required 'Product' and click 'Add' button should be clicked." + "</div>" + "<div><b>*</b> "
//						+ "The selected 'Product' should be displayed against the 'Product' field.",
//				"Selected required 'Product' and click 'Add' button is clicked." + "</div>" + "<div><b>*</b> "
//						+ "The selected 'Product' is displayed against the 'Product' field.",
//				"'Add' button");
//		click3(btnClose_Added_Product, "remove product", "remove product should be clicked.", "remove product.",
//				"remove product.");
//		TimeUtil.shortWait();
//		scrollToViewElement(btnAddProduct);
//		click3(btnAddProduct, "'Product' Add Item button.", "'Product' Add Item button should be clicked." + "</div>"
//				+ "<div><b>*</b> " + "'Product List' window should be displayed." + "</div>" + "<div><b>*</b> "
//				+ "The screen  should contain list of all active 'Products' with 'Unique Code' and 'Generic Name' as column headers.",
//				"'Product' Add Item button." + "</div>" + "<div><b>*</b> " + "'Product List' window is displayed."
//						+ "</div>" + "<div><b>*</b> "
//						+ "The screen contains list of all active 'Products' with 'Unique Code' and 'Generic Name' as column headers.",
//				"'Product' Add Item button.");
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
//		click3(searchBox, "input serach box", "input serach box should be cliked.", "input serach box",
//				"input serach box");
//		click3(ddProduchUniqueCodeSelect, "'Unique Code' option.", "'Unique Code' opstion should be clicked.",
//				"'Unique Code' option.", "'Unique Code' option.");
//		sendKeys(ddProduchtextBox, "Enter with valid 'Unique Code'", testData.get("findProductNameVal"),
//				"Should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		TimeUtil.shortWait();
//
//		waitForElementVisibile(lblGenericName);
//		TimeUtil.shortWait();
//
//		waitForElementVisibile(displayRecordproduct);
//		click3(displayRecordproduct, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		TimeUtil.shortWait();
//
//
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
//		click3(searchBox, "input serach box", "input serach box should be cliked.", "input serach box",
//				"input serach box");
//		click3(ddProduchGenericNameSelect, "'Generic Name' option.", "'Generic Name' option should be clicked.",
//				"'Generic Name' option.", "'Generic Name' option.");
//		sendKeys(ddProduchtextBox, "Enter with valid 'Generic Name'", testData.get("findProductGenericName"),
//				"Should be enter with valid 'Generic Name'", "valid <b>'Generic Name'</b>", "Generic Name");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		click3(displayRecordproduct, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		// Search Product with generic name
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		waitForElementVisibile(btnAddProductWindow);
//		click3(btnAddProductWindow, "selected required 'Product' and click 'Add' button.",
//				"Selected required 'Product' and click 'Add' button should be clicked." + "</div>" + "<div><b>*</b> "
//						+ "The selected 'Product' should be displayed against the 'Product' field.",
//				"Selected required 'Product' and click 'Add' button is clicked." + "</div>" + "<div><b>*</b> "
//						+ "The selected 'Product' is displayed against the 'Product' field.",
//				"'Add' button");
//
//		sendKeys(txtAreaRemarks, "enter with 'Remarks/Reasons'", testData.get("remarksInit"),
//				"should be enter with 'Remarks/Reasons'", "valid <b>'Remarks/Reasons'</b>", "Remarks/Reasons.");
		TimeUtil.shortWait();
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		}

		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//		submitE_signUniqueCode = esignUniqueCode
		saveUniqueCode(driver, txtConfirmationEsignText);
		esignUniqueCode = ActionEngine.uniqueCode;
		System.out.println("Unique Code after esign submition=" + esignUniqueCode);
		setMainDocUniqueCode(submitE_signUniqueCode = esignUniqueCode);
		System.out.println("submitE_signUniqueCode=" + submitE_signUniqueCode);
		submitE_signRecordTitle = submitE_signUniqueCode.substring(0, submitE_signUniqueCode.length() - 4);
		System.out.println("submitE_signRecordTitle-- " + submitE_signRecordTitle);

		// ==================================================
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

//=========Audit trails for preparation request initiation==================		
		TimeUtil.mediumWait();
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsPreReq, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen should be displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' should be displayed.",
				"'Document Preparation Request' menu." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen is displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' is displayed.",
				"'Document Preparation Request' menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.shortWait();

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			highLightElement(driver, lbl_310AuditTrailsDocumentStageHeading, "lbl_310AuditTrailsDocumentStageHeading",
					test);

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {

		}
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					submitE_signUniqueCode, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					submitE_signUniqueCode, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}
		// ---Select By Dropdown advance search button Top 250 Records---------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Unique Code-------

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Document_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Document_Title, "'Title' option", "'Title' option should be clicked.", "'Title' option",
				"Title");
		sendKeys(txtBoxDescription, "search with valid 'Unique Code'", submitE_signRecordTitle,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		waitForElementVisibile(displayedRecord_1);

		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		// ------------------------------------------------------------------------------------------
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Document_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		// TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);

		verifyCaptionContains(documentTypename, testData.get("documentType"), testData.get("documentType"));
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			verifyCaptionContains(Department, testData.get("domainType"), testData.get("domainType"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			verifyCaptionContains(Department, testData.get("departmentType"), testData.get("departmentType"));
		}

		TimeUtil.shortWait();

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			verifyCaptionContains(department_Name, testData.get("departmentName"), testData.get("departmentName"));

			verifyCaptionContains(document_Repository_Section, testData.get("documentRepositorySection"),
					testData.get("documentRepositorySection"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			verifyCaptionContains(department_Name, testData.get("departmentName"), testData.get("departmentName"));

			verifyCaptionContains(document_Repository_Section, testData.get("documentRepositorySection"),
					testData.get("documentRepositorySection"));
		}

		verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
				testData.get("documentVersionType"));

		verifyCaptionContains(initial_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);

		verifyCaptionContains(final_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);

		verifyCaptionContains(unique_Code_Definition, testData.get("uniqueCodeDefinition"),
				testData.get("uniqueCodeDefinition"));

		scrollToViewElement(document_base_Code);
		verifyCaptionContains(document_base_Code, submitE_signRecordTitle, submitE_signRecordTitle);

		verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode, submitE_signUniqueCode);

//		scrollToViewElement(product_Name);
//		verifyCaptionContains(product_Name, testData.get("product"), testData.get("product"));

		verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);
//		verifyCaptionContains(document_Version_Number, testData.get("documentVersionNumber"),
//				testData.get("documentVersionNumber"));

		verifyCaptionContains(documentChangeControlNumberAT, testData.get("changeControlNumber"),
				testData.get("changeControlNumber"));

		try {
			if (remarksReasonsField.isDisplayed()) {
				verifyCaptionContains(remarksReasonsAT, testData.get("RemarksReasons"), testData.get("RemarksReasons"));
			}
		} catch (NoSuchElementException e) {
			e.printStackTrace();
		}

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

		TimeUtil.shortWait();

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());
	}

	// Prepartion Request Return flow

	public void newFlowdocumentPreparationRequestApprovalReturnWithAuditTrails(HashMap<String, String> testData) {

		TimeUtil.shortertWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");

		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);

		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");

		TimeUtil.shortWait();

		if (globalSearch_Area.isDisplayed()) {

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());

			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
		} else {
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());

			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
		}

		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");

		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
				"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>", "Doc. Unique Code");

		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Approval' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Approval' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());

		// Approval page element
		waitForElementVisibile(lblApprovalPageHeading);

		waitForElementVisibile(lblApprovalPage_SubHeading);

		waitForElementVisibile(lblRevision_Registration);

		// Elements

		scrollToViewElement(document_Unique_Code);

		verifyExactCaption(documentChangeControlNumberAT, testData.get("changeControlNumber"), "Change Control Number");

		try {
			if (remarksReasonsAT.isDisplayed()) {

				verifyExactCaption(remarksReasonsAT, testData.get("RemarksReasons"), "Remarks/Reasons");
			}
		} catch (NoSuchElementException e) {
			e.printStackTrace();
		}

		TimeUtil.shortWait();
		scrollToViewElement(lblFinalStatus);

		TimeUtil.shortWait();

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		// -------------------------------------------
		TimeUtil.shortWait();

		click3(rdoButtonReturn, "Select 'Return' radio button for the field 'Decision'",
				"Select 'Return' radio button for the field 'Decision' should be clicked.",
				"Select 'Return' radio button for the field 'Decision'.", "Select 'Return'.");

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		sendKeys(txtAreaRemarks, "enter with 'Remarks/Reasons'", testData.get("ReturnRemarksReasons"),
				"should be enter with 'Remarks/Reasons'", "valid <b>'Remarks/Reasons'</b>", "Remarks/Reasons.");

		TimeUtil.shortWait();

		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("310Approverpwd_SSD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Approverpwd_SSD"));
		}

		TimeUtil.shortWait();

		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// Return Audit Trail

		switchToDefaultContent(driver);

		TimeUtil.mediumWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");

		TimeUtil.shortWait();

		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");

		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());

		click3(auditTrailsPreReq, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen should be displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' should be displayed.",
				"'Document Preparation Request' menu." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen is displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' is displayed.",
				"'Document Preparation Request' menu.");

		switchToBodyFrame(driver);

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			highLightElement(driver, lbl_310AuditTrailsDocumentStageHeading, "lbl_310AuditTrailsDocumentStageHeading",
					test);

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {

		}

		TimeUtil.shortWait();

		if (globalSearch_Area.isDisplayed()) {

			waitForElementVisibile(globalSearch_Area);

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
		} else {

			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();

			waitForElementVisibile(globalSearch_Area);

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
		}

		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(ddSelect_Document_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");

		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");

		TimeUtil.shortWait();

		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		TimeUtil.shortWait();

		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());

		// Change to ChildFrame.
		driver.switchTo().frame(0);

		verifyCaptionContains(documentTypename, testData.get("documentType"), testData.get("documentType"));

		TimeUtil.shortWait();

		verifyCaptionContains(Department, testData.get("domainType"), testData.get("domainType"));

		verifyCaptionContains(document_Repository_Section, testData.get("documentRepositorySection"),
				testData.get("documentRepositorySection"));

		verifyCaptionContains(department_Name, testData.get("departmentName"), testData.get("departmentName"));

		verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
				testData.get("documentVersionType"));

		verifyCaptionContains(initial_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);

		verifyCaptionContains(final_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);

		scrollToViewElement(document_base_Code);

		verifyCaptionContains(document_base_Code, submitE_signRecordTitle, submitE_signRecordTitle);

		verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode, submitE_signUniqueCode);

		scrollToViewElement(document_Version_Number);

		verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);

		verifyCaptionContains(documentChangeControlNumberAT, testData.get("changeControlNumber"),
				testData.get("changeControlNumber"));

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

		try {
			if (remarksReasonsAT.isDisplayed()) {
				// remarksReasonsAT
				verifyExactCaption(remarksReasonsAT, testData.get("RemarksReasons"), "RemarksReasons");
			}
		} catch (NoSuchElementException e) {
			e.printStackTrace();
		}

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		auditTrailApproval(lblReturned, returned_By, returned_Date, lblReturnedRemarks, returnedRemarks);

		verifyExactCaption(returnedRemarks, testData.get("RemarksReasons"), "Return");

		TimeUtil.shortWait();

		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		scrollToViewElement(btnClose_AuditTrails);

		highlightElement(driver, btnClose_AuditTrails);

		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
	}

	// Prepartion Request ReInitiation flow

	@FindBy(xpath = "//div[@class='sub-page-layout-footer-actions']/following::input[@id='btnConfirm']")
	WebElement btnSubmitEsign2;

	public void newFlowdocumentPreparationRequestReInitiationWithAuditTrails(HashMap<String, String> testData) {

		TimeUtil.shortertWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");

		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);

		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");

		TimeUtil.shortWait();

		if (globalSearch_Area.isDisplayed()) {

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());

			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
		} else {
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());

			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
		}

		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");

		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
				"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>", "Doc. Unique Code");

		TimeUtil.shortWait();

		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		TimeUtil.shortWait();

		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Approval' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Approval' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());

		waitForElementVisibile(lblApprovalPageHeading);

		waitForElementVisibile(lblApprovalPage_SubHeading);

		scrollToViewElement(lblDocumentTitle);

		sendKeys(textChangeContronNumber, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("changeControlNumber"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");

		try {
			if (remarksReasonsField.isDisplayed()) {
				sendKeys(remarksReasonsTextbox, "Enter 'Remarks/Reasons' into the 'Remarks/Reasons' textbox.",
						testData.get("RemarksReasons"), "Entered 'Remarks/Reasons' into the 'Remarks/Reasons' textbox.",
						"Remarks/Reasons", "Remarks/Reasons");
			} else {
				System.out.println("Remarks/Reasons element is not found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		TimeUtil.shortWait();
		scrollToViewElement(lblFinalStatus);

		TimeUtil.shortWait();

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		auditTrailInitiation(lblReturned, returned_By, returned_Date, lblReturnedRemarks, returnedRemarks);

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		sendKeys(txtAreaRemarks, "enter with 'Remarks/Reasons'", testData.get("ReInitiationRemarksReasons"),
				"should be enter with 'Remarks/Reasons'", "valid <b>'Remarks/Reasons'</b>", "Remarks/Reasons.");

		click3(btnSubmitEsign2, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("310Initiatorpwd_SSD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		}

		TimeUtil.shortWait();

		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// ReInitiation Audit Trail

		switchToDefaultContent(driver);

		TimeUtil.mediumWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");

		TimeUtil.shortWait();

		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");

		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());

		click3(auditTrailsPreReq, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen should be displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' should be displayed.",
				"'Document Preparation Request' menu." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen is displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' is displayed.",
				"'Document Preparation Request' menu.");

		switchToBodyFrame(driver);

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			highLightElement(driver, lbl_310AuditTrailsDocumentStageHeading, "lbl_310AuditTrailsDocumentStageHeading",
					test);

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {

		}

		TimeUtil.shortWait();

		if (globalSearch_Area.isDisplayed()) {

			waitForElementVisibile(globalSearch_Area);

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
		} else {

			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();

			waitForElementVisibile(globalSearch_Area);

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
		}

		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(ddSelect_Document_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");

		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");

		TimeUtil.shortWait();

		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		TimeUtil.shortWait();

		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());

		// Change to ChildFrame.
		driver.switchTo().frame(0);

		scrollToViewElement(document_Unique_Code);

		verifyCaptionContains(documentChangeControlNumberAT, testData.get("changeControlNumber"),
				testData.get("changeControlNumber"));

		try {
			if (remarksReasonsAT.isDisplayed()) {
				// remarksReasonsAT
				verifyExactCaption(remarksReasonsAT, testData.get("RemarksReasons"), "RemarksReasons");
			}
		} catch (NoSuchElementException e) {
			e.printStackTrace();
		}

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		auditTrailInitiation(lblReturned, returned_By, returned_Date, lblReturnedRemarks, returnedRemarks);

		auditTrailInitiation(lblRe_Initiated, reinitiated_By, reinitiated_Date, lblRe_initiatedRemarks,
				reInitiatedRemarks);

		verifyExactCaption(returnedRemarks, testData.get("RemarksReasons"), "Return");

		TimeUtil.shortWait();

		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		scrollToViewElement(btnClose_AuditTrails);

		highlightElement(driver, btnClose_AuditTrails);

		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
	}

	public void newFlowdocumentPreparationRequestApprovedWithAuditTrails(HashMap<String, String> testData) {

		TimeUtil.shortertWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");

		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);

		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");

		TimeUtil.shortWait();

		if (globalSearch_Area.isDisplayed()) {

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());

			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
		} else {
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());

			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
		}

		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");

		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
				"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>", "Doc. Unique Code");

		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Approval' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Approval' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());

		// Approval page element
		waitForElementVisibile(lblApprovalPageHeading);

		waitForElementVisibile(lblApprovalPage_SubHeading);

		waitForElementVisibile(lblRevision_Registration);

		// Elements

		scrollToViewElement(document_Unique_Code);

		verifyExactCaption(documentChangeControlNumberAT, testData.get("changeControlNumber"), "Change Control Number");

		try {
			if (remarksReasonsAT.isDisplayed()) {

				verifyExactCaption(remarksReasonsAT, testData.get("RemarksReasons"), "Remarks/Reasons");
			}
		} catch (NoSuchElementException e) {
			e.printStackTrace();
		}

		TimeUtil.shortWait();
		scrollToViewElement(lblFinalStatus);

		TimeUtil.shortWait();

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		auditTrailInitiation(lblReturned, returned_By, returned_Date, lblReturnedRemarks, returnedRemarks);

		auditTrailInitiation(lblRe_Initiated, reinitiated_By, reinitiated_Date, lblRe_initiatedRemarks,
				reInitiatedRemarks);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		// -------------------------------------------
		TimeUtil.shortWait();

		click3(rdoButtonApprove, "Select 'Approve' radio button for the field 'Decision'",
				"Select 'Approve' radio button for the field 'Decision' should be clicked.",
				"Select 'Approve' radio button for the field 'Decision'.", "Select 'Approve'.");

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		sendKeys(txtAreaRemarks, "enter with 'Remarks/Reasons'", testData.get("ApprovedRemarksReasons"),
				"should be enter with 'Remarks/Reasons'", "valid <b>'Remarks/Reasons'</b>", "Remarks/Reasons.");

		TimeUtil.shortWait();

		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("310Approverpwd_SSD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Approverpwd_SSD"));
		}

		TimeUtil.shortWait();

		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// Approve Audit Trail

		switchToDefaultContent(driver);

		TimeUtil.mediumWait();

		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");

		TimeUtil.shortWait();

		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");

		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());

		click3(auditTrailsPreReq, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen should be displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' should be displayed.",
				"'Document Preparation Request' menu." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen is displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' is displayed.",
				"'Document Preparation Request' menu.");

		switchToBodyFrame(driver);

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			highLightElement(driver, lbl_310AuditTrailsDocumentStageHeading, "lbl_310AuditTrailsDocumentStageHeading",
					test);

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {

		}

		TimeUtil.shortWait();

		if (globalSearch_Area.isDisplayed()) {

			waitForElementVisibile(globalSearch_Area);

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
		} else {

			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();

			waitForElementVisibile(globalSearch_Area);

			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
		}

		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(ddSelect_Document_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");

		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");

		TimeUtil.shortWait();

		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		TimeUtil.shortWait();

		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());

		// Change to ChildFrame.
		driver.switchTo().frame(0);

		verifyCaptionContains(documentTypename, testData.get("documentType"), testData.get("documentType"));

		TimeUtil.shortWait();

		verifyCaptionContains(Department, testData.get("domainType"), testData.get("domainType"));

		verifyCaptionContains(document_Repository_Section, testData.get("documentRepositorySection"),
				testData.get("documentRepositorySection"));

		verifyCaptionContains(department_Name, testData.get("departmentName"), testData.get("departmentName"));

		verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
				testData.get("documentVersionType"));

		verifyCaptionContains(initial_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);

		verifyCaptionContains(final_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);

		scrollToViewElement(document_base_Code);

		verifyCaptionContains(document_base_Code, submitE_signRecordTitle, submitE_signRecordTitle);

		verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode, submitE_signUniqueCode);

		scrollToViewElement(document_Version_Number);

		verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);

		verifyCaptionContains(documentChangeControlNumberAT, testData.get("changeControlNumber"),
				testData.get("changeControlNumber"));

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

		try {
			if (remarksReasonsAT.isDisplayed()) {
				// remarksReasonsAT
				verifyExactCaption(remarksReasonsAT, testData.get("RemarksReasons"), "RemarksReasons");
			}
		} catch (NoSuchElementException e) {
			e.printStackTrace();
		}

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		auditTrailApproval(lblReturned, returned_By, returned_Date, lblReturnedRemarks, returnedRemarks);

		verifyExactCaption(returnedRemarks, testData.get("RemarksReasons"), "Return");

		TimeUtil.shortWait();

		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_1, Constants.NoOF_APPROVALS_COMPLETEDAS1,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		scrollToViewElement(btnClose_AuditTrails);

		highlightElement(driver, btnClose_AuditTrails);

		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
	}

//	// Associate Preparation Request
//
//	@FindBy(xpath = "//table[@id='SubDocListTab']/thead/tr/th[contains(text(), 'S. No.')]")
//	WebElement associateSrNo;
//
//	@FindBy(xpath = "//table[@id='SubDocListTab']/tbody/tr/td[1]")
//	WebElement associateSrNoValue;
//
//	@FindBy(xpath = "//table[@id='SubDocListTab']/thead/tr/th[contains(text(), 'Document Type')]")
//	WebElement associateDocumentType;
//
//	@FindBy(xpath = "//table[@id='SubDocListTab']/tbody/tr/td[2]")
//	WebElement associateDocumentTypeValue;
//
//	@FindBy(xpath = "//table[@id='SubDocListTab']/tbody/tr/td[3]")
//	WebElement associatePreparationRequestValue;
//
//	public void newFlowAssociateDocPreparationRequestRegWithAuditTrails(HashMap<String, String> testData) {
//
//		TimeUtil.shortertWait();
//
//		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
//				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
//
//		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
//				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
//				"Document managerMenu");
//
//		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
//				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
//				"Transaction Menu");
//
//		TimeUtil.shortWait();
//		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
//				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");
//
//		switchToBodyFrame(driver);
//
//		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
//				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
//				"Document Tasks menu");
//
//		TimeUtil.shortWait();
//
//		if (globalSearch_Area.isDisplayed()) {
//
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
//					CommonStrings.ClientSearchInputField_AR.getValue());
//
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
//		} else {
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
//					CommonStrings.ClientSearchInputField_AR.getValue());
//
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
//		}
//
//		// ---Select By Dropdown advance search button Document Unique Code------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//
//		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
//				"'Doc. Unique Code' option", "Doc. Unique Code");
//
//		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
//				"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>", "Doc. Unique Code");
//
//		TimeUtil.shortWait();
//		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//
//		TimeUtil.shortWait();
//
//		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
//						+ "'Document Preparation Request Registration Approval' screen should be displayed.",
//				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
//						+ "'Document Preparation Request Registration Approval' screen is displayed.",
//				CommonStrings.SelectedRecord_DSC.getValue());
//
//
//
//
//
//
//
//
//
//
//
//		click3(associateDocumentTypeValue, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
//						+ "'Document Preparation Request Registration Initiation' screen should be displayed.",
//				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
//						+ "'Document Preparation Request Registration Initiation' screen is displayed.",
//				CommonStrings.SelectedRecord_DSC.getValue());
//
//		switchToDefaultContent(driver);
//
//		switchToBodyFrame(driver);
//
//		// --- select Repo by Document Repository ID----
//		waitForElementVisibile(lblDocumentRepositoryList);
//
//
//
//
//
//		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
//
//		click3(ddSelect_Document_Repository_ID, "'Document Repository ID' option.",
//				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option.",
//				"'Document Repository ID' option.");
//
//		sendKeys(DDRepositoryTextBox, "Enter with valid 'Document Repository ID'", testData.get("documentRepositoryID"),
//				"should be enter with valid 'Document Repository ID'", "valid <b>'Document Repository ID'</b>",
//				"Document Repository ID");
//
//		TimeUtil.mediumWait();
//
//		for (int i = 0; i <= 5; i++)
//
//			try {
//				TimeUtil.shortWait();
//				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();
//				break;
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//
//		waitForElementVisibile(lblDocument_RepositoryID);
//
//		TimeUtil.shortWait();
//
//
//
//		waitForElementVisibile(lbl_TitleRepo);
//
//
//
//		waitForElementVisibile(displayedRecord_1);
//
//
//
//		// --- select Repo by Title---
//
//
//		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
//
//		click3(ddSelect_Repository_Title, "'Title' option.", "'Title' option should be clicked.", "'Title' option.",
//				"'Title' option.");
//
//		sendKeys(DDRepositoryTextBox, "Enter with valid 'Title'", testData.get("repositoryTitle"),
//				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");
//
//		waitForElementVisibile(btnApplyRepoOrSec);
//
//		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		TimeUtil.mediumWait();
//
//		waitForElementVisibile(lbl_TitleRepo);
//
//
//
//		TimeUtil.shortWait();
//
//		TimeUtil.shortWait();
//
//		TimeUtil.shortWait();
//
//		for (int i = 0; i <= 5; i++)
//
//			try {
//				TimeUtil.shortWait();
//				click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
//						CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//						CommonStrings.SelectedRecord_DSC.getValue());
//				break;
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//
//		waitForElementVisibile(lbl_SectionList);
//
//
//
//		waitForElementVisibile(lbl_SectionID);
//
//
//
//		waitForElementVisibile(lbl_SectionTitle);
//
//
//
//		TimeUtil.shortWait();
//
//		click3(rdoBtnRepo_Section_selection, "Selected section.", "Selected section should be clicked.",
//				"Selected section.", "Selected section.");
//
//		click3(btnAdd_Section_List, CommonStrings.Addbutton_Str.getValue(),
//				CommonStrings.Addbutton_Str.getValue() + "Should be cliked." + "</div>" + "<div><b>*</b> "
//						+ "'Document Preparation Request Registration Initiation' screen should be displayed.",
//				CommonStrings.Addbutton_Str.getValue() + "</div>" + "<div><b>*</b> "
//						+ "'Document Preparation Request Registration Initiation' screen is displayed.",
//				CommonStrings.Addbutton_Str.getValue());
//
//		sendKeys(txtBoxDocumentUniqueCode, "Enter valid 'Document Unique Code'", initUniquecode,
//				"Should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
//
//		sendKeys(txtBoxDocumentTitle, "Enter valid 'Document Title'", initUniquecode,
//				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
//
//		sendKeys(textChangeContronNumber, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
//				testData.get("changeControlNumber"),
//				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
//				"Change Control Number", "Change Control Number");
//
//		TimeUtil.shortWait();
//
//		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
//				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
//
//		TimeUtil.shortWait();
//
//		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
//			E_sign.e_Sign(ConfigsReader.getPropValue("310Initiatorpwd_SSD"));
//
//		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
//			E_sign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
//		}
//
//		// ====================E-sign save Unique Code================
//		TimeUtil.mediumWait();
//
//		TimeUtil.mediumWait();
//
//		saveUniqueCode(driver, txtConfirmationEsignText);
//
//		esignUniqueCode = ActionEngine.uniqueCode;
//
//		System.out.println("Unique Code after esign submition=" + esignUniqueCode);
//
//		setMainDocUniqueCode(submitE_signUniqueCode = esignUniqueCode);
//
//		System.out.println("submitE_signUniqueCode=" + submitE_signUniqueCode);
//
//		submitE_signRecordTitle = submitE_signUniqueCode.substring(0, submitE_signUniqueCode.length() - 4);
//
//		System.out.println("submitE_signRecordTitle-- " + submitE_signRecordTitle);
//
//		// ==================================================
//		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
//	}

	// Document Preparation request registration positive flow
	public void documentPreparationRequestRegNewFlow(HashMap<String, String> testData) {

		s = "";
		N = "-000";

		prop = com.Automation.Utils.ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

			s = TextUtils.randomvalue(3);

		}
		documentTitleUniqueCodeval = "QA-Prod-";
		setUniquecode(initUniquecode = documentTitleUniqueCodeval + s);

		waitForElementVisibile(docsiqIcon);
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		waitForElementVisibile(transactionMenu);
		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				CommonStrings.TransactionMenu_DSC.getValue());
		click3(documentPreparationRequestMenu, "'Document Preparation Request’ menu.",
				"'Document Preparation Request’ menu should be clickd." + "</div>" + "<div><b>*</b> "
						+ "‘Main Document Type List’ screen should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain ‘Main Document Type’ and ‘Description’ columns.",
				"'Document Preparation Request’ menu is clickd." + "</div>" + "<div><b>*</b> "
						+ "‘Main Document Type List’ screen is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains ‘Main Document Type’ and ‘Description’ columns.",
				"'Document Preparation Request’ menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();

		// ---------------------------------------------------------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Description, "'Description' option", "'Description' option should be clicked.",
				"'Main Document Type' option", "Description");
		sendKeys(txtBoxDescription, "Enter with valid 'Description'", testData.get("documentType"),
				"should be enter with valid 'Description'", "valid <b>'Description'</b>", "Description");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		highlightElement(driver, lblmainDocType);
		highlightElement(driver, lblDescription);
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> "
						+ "‘Main Document Type List’ screen should be displayed." + "<div><b>*</b> "
						+ "The screen should contain ‘Main Document Type’ and ‘Description’ columns.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "‘Main Document Type List’ screen is displayed." + "<div><b>*</b> "
						+ "The screen contains ‘Main Document Type’ and ‘Description’ columns.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// ------------------------------------------------------------
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
		// ------------------------------------------------------------------
//       Add Repository section--------------------------------------------
//		highLightElement(driver, lbl_RepositoryOrSection, "lbl_RepositoryOrSection", test);
		TimeUtil.mediumWait();
		click3(btnAddItemrepositoryOrSection, "‘Repository/ Section’ button.",
				"‘Repository/ Section’ button should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Repository List’ window should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain ‘Document Repository ID’ and ‘Title‘ should be as header columns.",
				"‘Repository/ Section’ button is clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Repository List’ window is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains ‘Document Repository ID’ and ‘Title‘ be as header columns.",
				"‘Repository/ Section’ button.");
//		highLightElement(driver, btnSearchIcon, "btnSearchIcon", test);
//		highLightElement(driver, btnAdvanceSearchRepoOrSect, "btnAdvanceSearchRepoOrSect", test);
//		waitForElementVisibile(btnCloseRepoOrSect);
//		highLightElement(driver, btnCloseRepoOrSect, "btnCloseRepoOrSect", test);
		// TimeUtil.shortWait();
		// --- select Repo by Document Repository ID----
//		waitForElementVisibile(lblDocumentRepositoryList);
//		highLightElement(driver, lblDocumentRepositoryList, "lblDocument Repository List", test);
//		highLightElement(driver, lblSearchByRepoSection, "lblSearchByRepoSection caption", test);
//		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
////		click(searchBox, "searchBox");
//		click3(ddSelect_Document_Repository_ID, "'Document Repository ID' option.",
//				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option.",
//				"'Document Repository ID' option.");
//		sendKeys(DDRepositoryTextBox, "Enter with valid 'Document Repository ID'", testData.get("documentRepositoryID"),
//				"should be enter with valid 'Document Repository ID'", "valid <b>'Document Repository ID'</b>",
//				"Document Repository ID");
//		TimeUtil.mediumWait();
//		for (int i = 0; i <= 5; i++)
//
//			try {
//				TimeUtil.shortWait();
//				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();
//
//				break;
//
//			} catch (Exception e) {
//
//			}
//		waitForElementVisibile(lblDocument_RepositoryID);
//		TimeUtil.shortWait();
//		highLightElement(driver, lblDocument_RepositoryID, "lblDocument_RepositoryID", test);
//		waitForElementVisibile(lbl_TitleRepo);
//		highLightElement(driver, lbl_TitleRepo, "lbl_TitleRepo", test);
//		waitForElementVisibile(displayedRecord_1);
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// TimeUtil.shortWait();
		// --- select Repo by Title---
		highLightElement(driver, lblSearchByRepoSection, "lblSearchByRepoSection caption", test);

		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Repository_Title, "'Title' option.", "'Title' option should be clicked.", "'Title' option.",
				"'Title' option.");
		sendKeys(DDRepositoryTextBox, "Enter with valid 'Title'", testData.get("repositoryTitle"),
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");
		waitForElementVisibile(btnApplyRepoOrSec);
		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		waitForElementVisibile(lbl_TitleRepo);
		highLightElement(driver, lbl_TitleRepo, "lbl_TitleRepo", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		TimeUtil.shortWait();

		for (int i = 0; i <= 5; i++)

			try {
				TimeUtil.shortWait();
				click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
						CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
						CommonStrings.SelectedRecord_DSC.getValue());
//				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();

				break;

			} catch (Exception e) {

			}
		TimeUtil.shortWait();
		click3(rdoBtnRepo_Section_selection, "Selected section.", "Selected section should be clicked.",
				"Selected section.", "Selected section.");
		click3(btnAdd_Section_List, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + "Should be cliked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Preparation Request Registration Initiation’ screen should be displayed.",
				CommonStrings.Addbutton_Str.getValue() + "</div>" + "<div><b>*</b> "
						+ "‘Document Preparation Request Registration Initiation’ screen is displayed.",
				CommonStrings.Addbutton_Str.getValue());
		scrollToViewElement(val_DocTypeName);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		click3(rdoBtnRevision, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentCorrection, "lblRdoBtndocumentCorrection", test);
		click3(rdoBtnDocumentCorrection, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
		click3(rdoBtnNew, "Selected radio button", "Selected radio button should be clicked.", "Selected radio button.",
				"Selected radio button");

		// ===============New Document request initiation flow=========
		scrollToViewElement(lblRdoBtndocumentNew);
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
		click3(rdoBtnNew, "Selected radio button", "Selected radio button should be clicked.", "Selected radio button.",
				"Selected radio button");
		TimeUtil.shortWait();
		highLightElement(driver, lblDocumentTitle, "lblDocumentTitle", test);
		sendKeys(txtBoxDocumentTitle, "Enter with valid 'Unique Code'", initUniquecode,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		highLightElement(driver, lblDocUniqueCode, "lblDocUniqueCode", test);
		sendKeys(txtBoxDocumentUniqueCode, "Enter with valid 'Unique Code'", initUniquecode,
				"Should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		highLightElement(driver, lbldocVersionNum, "lbldocVersionNum", test);
		highLightElement(driver, valVersionNumber, "valVersionNumber", test);

		WebElement versionNo = driver.findElement(By.xpath("//input[@id='PreparationRequest_VersionNo']"));

		valueVersionNumber = versionNo.getAttribute("value");

		System.out.println("value Version Number-" + valueVersionNumber);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//		highLightEle(driver, labelChangeContronNumber, "Change Control Number Label.", test);
		sendKeys(textChangeContronNumber, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("changeControlNumber"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			// ===============Approver-1 Assigned To flow==========
			TimeUtil.mediumWait();
			scrollToViewElement(button_Add_Approver_1AssignedAtPreprationRequest);
			click3(button_Add_Approver_1AssignedAtPreprationRequest, "Add button Approver-1 Assigned",
					"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
			highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

//			waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
//			TimeUtil.shortWait();
//			click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button Assigned to UserGroup",
//					"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
//			waitForElementVisibile(rdoBtn_AssignToUserPrepRequest);
//			TimeUtil.shortWait();
//			click3(rdoBtn_AssignToUserPrepRequest, "Radio button Assigned to User", "Radio button Assigned to User",
//					"Radio button Assigned to User", "Radio button");
//			click3(add_ItemSingle_UserPrepRequest, "Add item single User ", "Add item single User ",
//					"Add item single User ", "Add item single User ");
//			waitForElementVisibile(lblUserListHeadingSingleUser);
//			highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
//			click3(global_searchIcon_UserListPrepReq, CommonStrings.ClientSearchIcon_DSC.getValue(),
//					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//					"Search this page Icon");
//			waitForElementVisibile(btn_Close_User_listPrepReq);
//			highLightElement(driver, btn_Close_User_listPrepReq, btn_Close_User_listPrepReq.getText(), test);
//			// By role-------------------
//			highLightElement(driver, btn_AdvanceSearchUserListPrepReq, "btn_AdvanceSearchUserListPrepReq", test);
//			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);
//			highLightElement(driver, lblSearchByWorkflowUserPrepReq, "lblSearchByWorkflowUserPrepReq", test);
//			click3(dd_Search_BoxUserListPrepReq, "Dropdown User List", "Dropdown User List", "Dropdown User List",
//					"Dropdown User List");
//			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);
//			highLightElement(driver, lblSearchByWorkflowUserPrepReq, "lblSearchByWorkflowUser", test);
//			click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
//			sendKeys(txtBox_UserListPrepReq, "Enter valid Role", testData.get("role") + "%",
//					"Should be Enter valid User Role", " valid User Role", "User Role");
//			click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
//					CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//					CommonStrings.ApplyButton_DSC.getValue());
//			TimeUtil.shortWait();
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//			wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
//			click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
//					"Radio button singleuser", "Radio button single user");
//			waitForElementVisibile(displayedRecord_1);
//			TimeUtil.shortWait();
//			highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//			highLightElement(driver, btn_AddSelected_UserSinglePrepReq, "btn_AddSelected_UserSinglePrepReq", test);
//			TimeUtil.shortWait();
//			// By Users--------------------------------------------
//			TimeUtil.shortWait();
//			waitForElementVisibile(lblSearchByWorkflowUserPrepReq);
//			highLightElement(driver, lblSearchByWorkflowUserPrepReq, "lblSearchByWorkflowUser", test);
//			click3(dd_Search_BoxUserListPrepReq, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//					"Drop Down User List");
//			click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//					"User List");
//			sendKeys(txtBox_UserListPrepReq, "Enter valid user", testData.get("users"), "Should be Enter valid user",
//					"valid user", "User List");
//			click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
//					CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//					CommonStrings.ApplyButton_DSC.getValue());
//			TimeUtil.mediumWait();
//			waitForClickability(rdo_Button_SelectUserSingle);
//			TimeUtil.shortWait();
//			click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
//					"Radio button single user", "Radio button   single user");
//			waitForElementVisibile(displayedRecord_1);
//			highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//			click3(btn_AddSelected_UserSinglePrepReq, "Add button for Single user", "Add button for Single user",
//					"Add button for Single user", "Add button");
//			highLightElement(driver, btn_Main_AddSelected_UserSinglePrepReq, "btn_Main_AddSelected_UserSingle", test);
//			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			// Assign to user group-----------
			waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
			click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button for assign user Group",
					"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(link_review_ApprovalGroupPrepReq, "review approval group", "review approval group",
					"review approval group", "HyperLink");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(btn_Cancel_ApprovalGroupPrepReq, "Cancel button approval group", "Cancel button approval group",
					"Cancel button approval group", "Cancel button");
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click3(btn_Main_AddSelected_UserSinglePrepReq, "main add button", "main add button", "main add button",
					"add button");
		}
		TimeUtil.shortWait();
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		}

		// ====================E-sign save Unique Code===================
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//		submitE_signUniqueCode = esignUniqueCode
		saveUniqueCode(driver, txtConfirmationEsignText);
		esignUniqueCode = ActionEngine.uniqueCode;
		System.out.println("Unique Code after esign submition=" + esignUniqueCode);
		setMainDocUniqueCode(submitE_signUniqueCode = esignUniqueCode);
		System.out.println("submitE_signUniqueCode=" + submitE_signUniqueCode);
		submitE_signRecordTitle = submitE_signUniqueCode.substring(0, submitE_signUniqueCode.length() - 4);
		System.out.println("submitE_signRecordTitle-- " + submitE_signRecordTitle);

		// ==================================================
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

	}

	// Document Preparation request registration Approval positive flow

	public void documentPreparationRequestRegPlaneFlowApproval(HashMap<String, String> testData) {
//		initExistingRevisionUniqueCode = testData.get("existingVersionRevisionDocUniqueCode").trim();
		TimeUtil.shortertWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");

//		TestEngine.testClassName.equals("Verifying310DocumentNewFlowPlane_TC")

		if (testClassName.equals("Verifying310DocumentNewFlowPlane_TC")) {

			System.out.println("Document New Flow Plane in 310 page level:-"
					+ testClassName.equals("Verifying310DocumentNewFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
		} else if (testClassName.equals("Flow310DocumentRevisionFlowPlane_TC")) {
			System.out.println("Document Revision Flow Plane in 310 page level:-"
					+ testClassName.equals("Flow310DocumentRevisionFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
		}

//		// New Flow for 320 Test build
//		if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
//				.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
//			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
//					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
//					"Doc. Unique Code");
//
//			// New Flow
//		} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
//					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
//					"Doc. Unique Code");
//
//			// Revision Flow
//		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode.trim(),
//					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
//					"Doc. Unique Code");
//
//			// Correction Flow
//		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode.trim(),
//					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
//					"Doc. Unique Code");
//			TimeUtil.shortWait();
//		}
		TimeUtil.shortWait();

		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "‘Document Preparation Request Registration Approval’ screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "‘Document Preparation Request Registration Approval’ screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// -------------------------------------------
		// Approval page element
		waitForElementVisibile(lblApprovalPageHeading);
		highLightElement(driver, lblApprovalPageHeading, "lblApprovalPageHeading", test);
		waitForElementVisibile(lblApprovalPage_SubHeading);
		highLightElement(driver, lblApprovalPage_SubHeading, "lblApprovalPage_SubHeading", test);
		waitForElementVisibile(lblRevision_Registration);
		highLightElement(driver, lblRevision_Registration, "lblRevision_Registration", test);
		TimeUtil.shortWait();
		scrollToViewElement(lblFinalStatus);
		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

//		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		// -------------------------------------------
		TimeUtil.shortWait();
		scrollToViewElement(lblRdoButtonReturn);
		highLightElement(driver, lblRdoButtonReturn, "lblRdoButtonReturn", test);
		highLightElement(driver, lblRdoButtonDrop, "lblRdoButtonDrop", test);
		highLightElement(driver, lblRdoButtonApprove, "lblRdoButtonApprove", test);
		click3(rdoButtonApprove, "Select ‘Approve’ radio button for the field ‘Decision’",
				"Select ‘Approve’ radio button for the field ‘Decision’ should be clicked.",
				"Select ‘Approve’ radio button for the field ‘Decision'.", " select 'Approve'.");

		TimeUtil.shortWait();
		sendKeys(txtAreaRemarks, "enter with 'Remarks/Reasons'", testData.get("remarksApprove"),
				"should be enter with 'Remarks/Reasons'", "valid <b>'Remarks/Reasons'</b>", "Remarks/Reasons.");
		TimeUtil.shortWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Approverpwd_SSD"));
		}
		TimeUtil.shortWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

	}

//	/*
//	 * This Method is for Document Preparation request from the Document type to
//	 * prepare document
//	 */
	public static String initsubmitE_signUniqueCodeTitle = "";

	public static String initExistingRevisionUniqueCode = ImportRegistrationAndApprovalPlane.mainImportUniqueCode;

	public void revisionFlowdocumentPreparationRequestRegistrationWithAuditTrails(HashMap<String, String> testData) {
//		initExistingRevisionUniqueCode = testData.get("existingVersionRevisionDocUniqueCode").trim();

		waitForElementVisibile(docsiqIcon);
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		waitForElementVisibile(transactionMenu);
		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				CommonStrings.TransactionMenu_DSC.getValue());
		click3(documentPreparationRequestMenu, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clickd." + "</div>" + "<div><b>*</b> "
						+ "'Main Document Type List' screen should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain 'Main Document Type' and 'Description' columns.",
				"'Document Preparation Request' menu is clickd." + "</div>" + "<div><b>*</b> "
						+ "'Main Document Type List' screen is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains 'Main Document Type' and 'Description' columns.",
				"'Document Preparation Request' menu.");
		switchToBodyFrame(driver);
		// TimeUtil.shortWait()

		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					testData.get("documentType"), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					testData.get("documentType"), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// --------------------------------------------------------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_MainDocumentType, "'Main Document Type' option",
				"'Main Document Type' option should be clicked.", "'Main Document Type' option", "Main Document Type");
		sendKeys(txtBoxMainDocType, "Enter with valid 'Main Document Type'", testData.get("documentTypeVal"),
				"should be enter with valid 'Main Document Type'", "valid <b>'Main Document Type'</b>",
				"Main Document Type");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// ---------------------------------------------------------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Description, "'Description' option", "'Description' option should be clicked.",
				"'Main Document Type' option", "Description");
		sendKeys(txtBoxDescription, "Enter with valid 'Description'", testData.get("documentType"),
				"should be enter with valid 'Description'", "valid <b>'Description'</b>", "Description");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		highlightElement(driver, lblmainDocType);
		highlightElement(driver, lblDescription);
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> "
						+ "'Main Document Type List' screen should be displayed." + "<div><b>*</b> "
						+ "The screen should contain 'Main Document Type' and 'Description' columns.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "'Main Document Type List' screen is displayed." + "<div><b>*</b> "
						+ "The screen contains 'Main Document Type' and 'Description' columns.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// ------------------------------------------------------------
		waitForElementVisibile(lblPageHeading);

		waitForElementVisibile(lblPage_SubHeading);

		// ------------------------------------------------------------------
//       Add Repository section--------------------------------------------
		TimeUtil.mediumWait();
		click3(btnAddItemrepositoryOrSection, "'Repository/ Section' button.",
				"'Repository/ Section' button should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Repository List' window should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain 'Document Repository ID' and 'Title' should be as header columns.",
				"'Repository/ Section' button is clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Repository List' window is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains 'Document Repository ID' and 'Title' be as header columns.",
				"'Repository/ Section' button.");

		waitForElementVisibile(btnCloseRepoOrSect);

		// TimeUtil.shortWait();
		// --- select Repo by Document Repository ID----
		waitForElementVisibile(lblDocumentRepositoryList);

		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
//		click(searchBox, "searchBox");
		click3(ddSelect_Document_Repository_ID, "'Document Repository ID' option.",
				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option.",
				"'Document Repository ID' option.");
		sendKeys(DDRepositoryTextBox, "Enter with valid 'Document Repository ID'", testData.get("documentRepositoryID"),
				"should be enter with valid 'Document Repository ID'", "valid <b>'Document Repository ID'</b>",
				"Document Repository ID");
		TimeUtil.mediumWait();
		for (int i = 0; i <= 5; i++)

			try {
				TimeUtil.shortWait();
				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();

				break;

			} catch (StaleElementReferenceException e) {

			}
		waitForElementVisibile(lblDocument_RepositoryID);
		TimeUtil.shortWait();

		waitForElementVisibile(lbl_TitleRepo);

		waitForElementVisibile(displayedRecord_1);

		// TimeUtil.shortWait();
		// --- select Repo by Title---

		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Repository_Title, "'Title' option.", "'Title' option should be clicked.", "'Title' option.",
				"'Title' option.");
		sendKeys(DDRepositoryTextBox, "Enter with valid 'Title'", testData.get("repositoryTitle"),
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");
		waitForElementVisibile(btnApplyRepoOrSec);
		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		waitForElementVisibile(lblDocument_RepositoryID);
//
		waitForElementVisibile(lbl_TitleRepo);

//
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		TimeUtil.shortWait();

		for (int i = 0; i <= 5; i++)

			try {
				TimeUtil.shortWait();
				click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
						CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
						CommonStrings.SelectedRecord_DSC.getValue());
//				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();

				break;

			} catch (StaleElementReferenceException e) {

			}

		waitForElementVisibile(lbl_SectionList);

		waitForElementVisibile(lbl_SectionID);

		waitForElementVisibile(lbl_SectionTitle);

		TimeUtil.shortWait();
		click3(rdoBtnRepo_Section_selection, "Selected section.", "Selected section should be clicked.",
				"Selected section.", "Selected section.");
		click3(btnAdd_Section_List, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + "Should be cliked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Initiation' screen should be displayed.",
				CommonStrings.Addbutton_Str.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Initiation' screen is displayed.",
				CommonStrings.Addbutton_Str.getValue());
		scrollToViewElement(val_DocTypeName);
		highLightElement(driver, val_DocTypeName, val_DocTypeName.getText(), test);

		highLightElement(driver, val_DeptName, val_DeptName.getText(), test);

		highLightElement(driver, val_DepartmentType, val_DepartmentType.getText(), test);
		TimeUtil.shortWait();

		click3(rdoBtnRevision, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();

		click3(rdoBtnDocumentCorrection, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();

		TimeUtil.shortWait();
		click3(rdoBtnNew, "Selected radio button", "Selected radio button should be clicked.", "Selected radio button.",
				"Selected radio button");
		// ===============Document request initiation Revision flow===============
		scrollToViewElement(lblRdoBtndocumentRevision);
		TimeUtil.shortWait();

		click3(rdoBtnRevision, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.mediumWait();

		click4(existingVersionDocumentAddItem, "<div><b>*</b> Document List window should be displayed.",
				"<div><b>*</b> Document List is displayed.", "Existing Version Document Add Item");
		// -------------------------------------------------------------
		TimeUtil.mediumWait();

		TimeUtil.mediumWait();

		click4(ddSearchByExiVerDoc,
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");

		click4(ddDocTitleExiVerDoc, "", "", "Document Title option");

//		testData.get("existingVersionRevisionDocumentTitle").trim
		sendKeys(txtFindByExiVerDoc, "Enter valid Document Title into the Find textbox.",
				ImportRegistrationAndApprovalPlane.submitE_signMainIpmortRecordTitle,
				"Entered Document Title should be displayed in the Find textbox.", "Document Title", "Document Title");
		click4(existingVerDocApplyBtn, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are displayed based on the search criteria.</div>", "Apply button");
		TimeUtil.shortWait();
		click4(ddSearchByExiVerDoc2,
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");
		click4(ddDocUniqCodeExiVerDoc, "Document Uniquecode option", "Document Uniquecode option",
				"Document Uniquecode option");

//		testData.get("existingVersionRevisionDocUniqueCode").trim()

		sendKeys(txtFindByExiVerDoc, "Enter valid Document Unique Code into the Find textbox.",
				ImportRegistrationAndApprovalPlane.mainImportUniqueCode,
				"Entered Document Unique Code should be displayed in the Find textbox.", "Document Unique Code",
				"Document Unique Code");
//		}
//
//
//
		TimeUtil.mediumWait();
		click4(existingVerDocApplyBtn, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are displayed based on the search criteria.</div>", "Apply button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
//
		click4(rdoExiVerDocument, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of record displayed based on seach criteria");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click4(existingVerDocAddBtn, "Add button", "Add button", "Add button");
		TimeUtil.mediumWait();
		WebElement getExistingRevisionUniqueCode = driver
				.findElement(By.xpath("//div[@id='PreparationRequest_PrevVerPreReqCodeDiv']/descendant::span[1]"));

		initExistingRevisionUniqueCode = getExistingRevisionUniqueCode.getText();
		System.out.println("initExistingRevisionUniqueCode revision-" + initExistingRevisionUniqueCode);

//					--------------------------------------------------------------------
		click3(linkExisting_Document_Title, "'Existing Documents Titles' button.",
				"'Existing Documents Titles' button should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Existing Document Title list' window screen should be displayed.",
				"'Existing Documents Titles' button." + "</div>" + "<div><b>*</b> "
						+ "'Existing Document Title list' window screen is displayed.",
				"Existing document button");
		TimeUtil.mediumWait();
		waitForElementVisibile(lblExistingDocumentTitleList);

		waitForElementVisibile(lblExisting_DocumentTitle);

		waitForElementVisibile(lblExisting_DocumentTitleNumber);

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		waitForClickability(closeBtnDocumentTitleList);
		click3(closeBtnDocumentTitleList, "close button", "close button", "close button should be clicked.",
				"close button.");
		TimeUtil.shortWait();

		TimeUtil.shortWait();

		WebElement versionNo = driver.findElement(By.xpath("//input[@id='PreparationRequest_VersionNo']"));

		valueVersionNumber = versionNo.getAttribute("value");

		System.out.println("value Version Number-" + valueVersionNumber);

//
		sendKeys(textChangeContronNumber, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("changeControlNumber"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");

		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1AssignedAtPreprationRequest);
		click3(button_Add_Approver_1AssignedAtPreprationRequest, "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUserPrepRequest);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserPrepRequest, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_UserPrepRequest, "Add item single User ", "Add item single User ",
				"Add item single User ", "Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserListPrepReq, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_listPrepReq);
		highLightElement(driver, btn_Close_User_listPrepReq, btn_Close_User_listPrepReq.getText(), test);
		// By role-------------------

		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

		click3(dd_Search_BoxUserListPrepReq, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		sendKeys(txtBox_UserListPrepReq, "Enter valid Role", testData.get("role") + "%",
				"Should be Enter valid User Role", " valid User Role", "User Role");
		click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();

		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

		click3(dd_Search_BoxUserListPrepReq, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserListPrepReq, "Enter valid user", testData.get("users"), "Should be Enter valid user",
				"valid user", "User List");
		click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);

		click3(btn_AddSelected_UserSinglePrepReq, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
		click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroupPrepReq, "review approval group", "review approval group",
				"review approval group", "HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroupPrepReq, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSinglePrepReq, "main add button", "main add button", "main add button",
				"add button");
		// ======================================================================
		TimeUtil.shortWait();
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		}
		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//		submitE_signUniqueCode = esignUniqueCode
		saveUniqueCode(driver, txtConfirmationEsignText);
		esignUniqueCode = ActionEngine.uniqueCode;
		System.out.println("Unique Code after esign submition=" + esignUniqueCode);
		setMainDocUniqueCode(submitE_signUniqueCode = esignUniqueCode);
		System.out.println("submitE_signUniqueCode=" + submitE_signUniqueCode);
		initsubmitE_signUniqueCodeTitle = submitE_signUniqueCode.substring(0, submitE_signUniqueCode.length() - 8);

		System.out.println("initsubmitE_signUniqueCodeTitle--" + initsubmitE_signUniqueCodeTitle);
		// ==================================================
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

//=========Audit trails for preparation request initiation revision flow==================
		TimeUtil.mediumWait();
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsPreReq, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen should be displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' should be displayed.",
				"'Document Preparation Request' menu." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen is displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' is displayed.",
				"'Document Preparation Request' menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.shortWait();

//		waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			highLightElement(driver, lbl_310AuditTrailsDocumentStageHeading, "lbl_310AuditTrailsDocumentStageHeading",
					test);

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {

		}
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);

			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
			}
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");
//			initUniquecode
			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
			}

			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}
		// ---Select By Dropdown advance search button Top 250 Records---------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Document_Title, "'Title' option", "'Title' option should be clicked.", "'Title' option",
				"Title");
		// Revision Flow
		sendKeys(txtBoxDescription, "search with valid 'Unique Code'", initsubmitE_signUniqueCodeTitle,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		waitForElementVisibile(displayedRecord_1);

		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		// ------------------------------------------------------------------------------------------
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Document_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode.trim(),
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		// TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);

		verifyCaptionContains(documentTypename, testData.get("documentType"), testData.get("documentType"));

		verifyCaptionContains(Department, testData.get("domainType"), testData.get("domainType"));

		verifyCaptionContains(document_Repository_Section, testData.get("documentRepositorySection"),
				testData.get("documentRepositorySection"));

		verifyCaptionContains(department_Name, testData.get("departmentName"), testData.get("departmentName"));

		verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
				testData.get("documentVersionType"));

		verifyCaptionContains(Existing_Version_DocumentCode, ImportRegistrationAndApprovalPlane.mainImportUniqueCode,
				initExistingRevisionUniqueCode);

		verifyCaptionContains(initial_Document_Title, initsubmitE_signUniqueCodeTitle, initsubmitE_signUniqueCodeTitle);

		verifyCaptionContains(final_Document_Title, initsubmitE_signUniqueCodeTitle, initsubmitE_signUniqueCodeTitle);

		verifyCaptionContains(unique_Code_Definition, testData.get("uniqueCodeDefinition"),
				testData.get("uniqueCodeDefinition"));

		scrollToViewElement(document_base_Code);
		verifyCaptionContains(document_base_Code, initsubmitE_signUniqueCodeTitle, initsubmitE_signUniqueCodeTitle);

		verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode.trim(), submitE_signUniqueCode.trim());

		verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);
//		verifyCaptionContains(document_Version_Number, testData.get("documentVersionNumber"),
//				testData.get("documentVersionNumber"));

		verifyCaptionContains(documentChangeControlNumberAT, testData.get("changeControlNumber"),
				testData.get("changeControlNumber"));

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

//		scrollToViewElement(product_Name);
//		verifyCaptionContains(product_Name, testData.get("product"), testData.get("product"));
//
//		verifyCaptionContains(document_Version_Number, testData.get("documentVersionNumber"),
//				testData.get("documentVersionNumber"));
//
//		highlightElement(driver, lblRemarksReasons);
//		verifyCaptionContains(Remarks_Reasons, testData.get("remarksInit"), testData.get("remarksInit"));

		TimeUtil.shortWait();

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());
	}

	public void documentPreparationRequestRegRevisionFlow(HashMap<String, String> testData) {
//		initExistingRevisionUniqueCode = testData.get("existingVersionRevisionDocUniqueCode").trim();

		waitForElementVisibile(docsiqIcon);
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		waitForElementVisibile(transactionMenu);
		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				CommonStrings.TransactionMenu_DSC.getValue());
		click3(documentPreparationRequestMenu, "'Document Preparation Request’ menu.",
				"'Document Preparation Request’ menu should be clickd." + "</div>" + "<div><b>*</b> "
						+ "‘Main Document Type List’ screen should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain ‘Main Document Type’ and ‘Description’ columns.",
				"'Document Preparation Request’ menu is clickd." + "</div>" + "<div><b>*</b> "
						+ "‘Main Document Type List’ screen is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains ‘Main Document Type’ and ‘Description’ columns.",
				"'Document Preparation Request’ menu.");
		switchToBodyFrame(driver);
		// TimeUtil.shortWait()

//		TimeUtil.shortWait();
//		if (globalSearch_Area.isDisplayed()) {
//			waitForElementVisibile(globalSearch_Area);
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					testData.get("documentType"), CommonStrings.ClientSearchInputField_AC.getValue(),
//					CommonStrings.ClientSearchInputField_AR.getValue());
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
//
//		} else {
//			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//					"Client Search Icon");
//
//			TimeUtil.shortWait();
//			waitForElementVisibile(globalSearch_Area);
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					testData.get("documentType"), CommonStrings.ClientSearchInputField_AC.getValue(),
//					CommonStrings.ClientSearchInputField_AR.getValue());
//			TimeUtil.shortWait();
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);
//
//		}

//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
//				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
//		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		// --------------------------------------------------------------------------------------------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_MainDocumentType, "'Main Document Type' option",
//				"'Main Document Type' option should be clicked.", "'Main Document Type' option", "Main Document Type");
//		sendKeys(txtBoxMainDocType, "Enter with valid 'Main Document Type'", testData.get("documentTypeVal"),
//				"should be enter with valid 'Main Document Type'", "valid <b>'Main Document Type'</b>",
//				"Main Document Type");
//		TimeUtil.shortWait();
//		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//				CommonStrings.TotalRecordCountButton_DSC.getValue());
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---------------------------------------------------------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Description, "'Description' option", "'Description' option should be clicked.",
				"'Main Document Type' option", "Description");
		sendKeys(txtBoxDescription, "Enter with valid 'Description'", testData.get("documentType"),
				"should be enter with valid 'Description'", "valid <b>'Description'</b>", "Description");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		highlightElement(driver, lblmainDocType);
		highlightElement(driver, lblDescription);
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> "
						+ "‘Main Document Type List’ screen should be displayed." + "<div><b>*</b> "
						+ "The screen should contain ‘Main Document Type’ and ‘Description’ columns.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "‘Main Document Type List’ screen is displayed." + "<div><b>*</b> "
						+ "The screen contains ‘Main Document Type’ and ‘Description’ columns.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// ------------------------------------------------------------
		waitForElementVisibile(lblPageHeading);
		highLightElement(driver, lblPageHeading, "lblPageHeading", test);
		waitForElementVisibile(lblPage_SubHeading);
		highLightElement(driver, lblPage_SubHeading, "lblPage_SubHeading", test);
		// ------------------------------------------------------------------
//       Add Repository section--------------------------------------------
		TimeUtil.mediumWait();
		click3(btnAddItemrepositoryOrSection, "‘Repository/ Section’ button.",
				"‘Repository/ Section’ button should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Repository List’ window should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain ‘Document Repository ID’ and ‘Title‘ should be as header columns.",
				"‘Repository/ Section’ button is clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Repository List’ window is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains ‘Document Repository ID’ and ‘Title‘ be as header columns.",
				"‘Repository/ Section’ button.");
		// TimeUtil.shortWait();
		// --- select Repo by Document Repository ID----
		highLightElement(driver, lblDocumentRepositoryList, "lblDocument Repository List", test);
//		highLightElement(driver, lblSearchByRepoSection, "lblSearchByRepoSection caption", test);
//		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
////		click(searchBox, "searchBox");
//		click3(ddSelect_Document_Repository_ID, "'Document Repository ID' option.",
//				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option.",
//				"'Document Repository ID' option.");
//		sendKeys(DDRepositoryTextBox, "Enter with valid 'Document Repository ID'", testData.get("documentRepositoryID"),
//				"should be enter with valid 'Document Repository ID'", "valid <b>'Document Repository ID'</b>",
//				"Document Repository ID");
//		TimeUtil.mediumWait();
//		for (int i = 0; i <= 5; i++)
//
//			try {
//				TimeUtil.shortWait();
//				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();
//
//				break;
//
//			} catch (StaleElementReferenceException e) {
//
//			}
		// TimeUtil.shortWait();
		// --- select Repo by Title---
		highLightElement(driver, lblSearchByRepoSection, "lblSearchByRepoSection caption", test);

		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Repository_Title, "'Title' option.", "'Title' option should be clicked.", "'Title' option.",
				"'Title' option.");
		sendKeys(DDRepositoryTextBox, "Enter with valid 'Title'", testData.get("repositoryTitle"),
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");
		waitForElementVisibile(btnApplyRepoOrSec);
		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		TimeUtil.shortWait();

		for (int i = 0; i <= 5; i++)

			try {
				TimeUtil.shortWait();
				click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
						CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
						CommonStrings.SelectedRecord_DSC.getValue());
//				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();

				break;

			} catch (StaleElementReferenceException e) {

			}
		TimeUtil.shortWait();
		click3(rdoBtnRepo_Section_selection, "Selected section.", "Selected section should be clicked.",
				"Selected section.", "Selected section.");
		click3(btnAdd_Section_List, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + "Should be cliked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Preparation Request Registration Initiation’ screen should be displayed.",
				CommonStrings.Addbutton_Str.getValue() + "</div>" + "<div><b>*</b> "
						+ "‘Document Preparation Request Registration Initiation’ screen is displayed.",
				CommonStrings.Addbutton_Str.getValue());
//		scrollToViewElement(val_DocTypeName);
//		highLightElement(driver, val_DocTypeName, val_DocTypeName.getText(), test);
//
//		highLightElement(driver, val_DeptName, val_DeptName.getText(), test);
//
//		highLightElement(driver, val_DepartmentType, val_DepartmentType.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		click3(rdoBtnRevision, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentCorrection, "lblRdoBtndocumentCorrection", test);
		click3(rdoBtnDocumentCorrection, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentNew, "lblRdoBtndocumentNew", test);
		TimeUtil.shortWait();
		click3(rdoBtnNew, "Selected radio button", "Selected radio button should be clicked.", "Selected radio button.",
				"Selected radio button");
		// ===============Document request initiation Revision flow===============
		scrollToViewElement(lblRdoBtndocumentRevision);
		TimeUtil.shortWait();
		highLightElement(driver, lblRdoBtndocumentRevision, "lblRdoBtndocumentRevision", test);
		click3(rdoBtnRevision, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.mediumWait();
		highLightEle(driver, lblExtDocVersion, "Existing Version Document Label", test);
		highLightEle(driver, existingVersionDocumentAddItem, "Existing Version Document Add Item", test);
		click4(existingVersionDocumentAddItem, "<div><b>*</b> Document List window should be displayed.",
				"<div><b>*</b> Document List is displayed.", "Existing Version Document Add Item");
		// -------------------------------------------------------------
		TimeUtil.mediumWait();

//		highLightEle(driver, searchBYExiVerDoc, "Search By Existing Vesrion Document", test);
//		highLightEle(driver, ddSearchByExiVerDoc, "Search By Existing Vesrion Document Dropdown", test);
		click4(ddSearchByExiVerDoc,
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");
//		highLightEle(driver, ddDocTitleExiVerDoc, "Document Title Existing Vesrsion Document Dropdown", test);
		click4(ddDocTitleExiVerDoc, "", "", "Document Title option");
//		highLightEle(driver, lblfndInExiVerDoc, "Find Label", test);
//		highLightEle(driver, txtFindByExiVerDoc, "Find Textbox Label", test);
//		testData.get("existingVersionRevisionDocumentTitle").trim
		sendKeys(txtFindByExiVerDoc, "Enter valid Document Title into the Find textbox.",
				ImportRegistrationAndApprovalPlane.submitE_signMainIpmortRecordTitle,
				"Entered Document Title should be displayed in the Find textbox.", "Document Title", "Document Title");
		click4(existingVerDocApplyBtn, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are displayed based on the search criteria.</div>", "Apply button");
		TimeUtil.shortWait();
		click4(ddSearchByExiVerDoc2,
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");
		click4(ddDocUniqCodeExiVerDoc, "Document Uniquecode option", "Document Uniquecode option",
				"Document Uniquecode option");
//		highLightEle(driver, lblfndInExiVerDoc, "Find Label", test);
//		testData.get("existingVersionRevisionDocUniqueCode").trim()
//		highLightEle(driver, txtFindByExiVerDoc, "Find Textbox Label", test);
		sendKeys(txtFindByExiVerDoc, "Enter valid Document Unique Code into the Find textbox.",
				ImportRegistrationAndApprovalPlane.mainImportUniqueCode,
				"Entered Document Unique Code should be displayed in the Find textbox.", "Document Unique Code",
				"Document Unique Code");

		TimeUtil.mediumWait();
		click4(existingVerDocApplyBtn, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are displayed based on the search criteria.</div>", "Apply button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
//		highLightEle(driver, rdoExiVerDoc, "Existing Version Document Radio button", test);
		click4(rdoExiVerDocument, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of record displayed based on seach criteria");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click4(existingVerDocAddBtn, "Add button", "Add button", "Add button");
		TimeUtil.mediumWait();
		WebElement getExistingRevisionUniqueCode = driver
				.findElement(By.xpath("//div[@id='PreparationRequest_PrevVerPreReqCodeDiv']/descendant::span[1]"));
		highLightEle(driver, getExistingRevisionUniqueCode, "get Existing Revision UniqueCode", test);
		initExistingRevisionUniqueCode = getExistingRevisionUniqueCode.getText();
		System.out.println("initExistingRevisionUniqueCode revision-" + initExistingRevisionUniqueCode);

//					--------------------------------------------------------------------
//		click3(linkExisting_Document_Title, "'Existing Documents Titles' button.",
//				"'Existing Documents Titles' button should be clicked." + "</div>" + "<div><b>*</b> "
//						+ "‘Existing Document Title list’ window screen should be displayed.",
//				"'Existing Documents Titles' button." + "</div>" + "<div><b>*</b> "
//						+ "‘Existing Document Title list’ window screen is displayed.",
//				"Existing document button");
//		TimeUtil.mediumWait();
//		waitForElementVisibile(lblExistingDocumentTitleList);
//		highLightElement(driver, lblExistingDocumentTitleList, "lblExistingDocumentTitleList", test);
//		waitForElementVisibile(lblExisting_DocumentTitle);
//		highLightElement(driver, lblExisting_DocumentTitle, "lblExisting_DocumentTitle", test);
//		waitForElementVisibile(lblExisting_DocumentTitleNumber);
//		highLightElement(driver, lblExisting_DocumentTitleNumber, "lblExisting_DocumentTitleNumber", test);
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		waitForClickability(closeBtnDocumentTitleList);
//		click3(closeBtnDocumentTitleList, "close button", "close button", "close button should be clicked.",
//				"close button.");
		TimeUtil.shortWait();
		highLightElement(driver, lblDocumentTitle, "lblDocumentTitle", test);
		highLightElement(driver, txtBoxDocumentTitle, "txtBoxDocumentTitle", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocUniqueCode, "lblDocUniqueCode", test);
		highLightElement(driver, txtBoxDocumentUniqueCode, "txtBoxDocumentUniqueCode", test);
		highLightElement(driver, lbldocVersionNum, "lbldocVersionNum", test);
		highLightElement(driver, valVersionNumber, "valVersionNumber", test);

		WebElement versionNo = driver.findElement(By.xpath("//input[@id='PreparationRequest_VersionNo']"));

		valueVersionNumber = versionNo.getAttribute("value");

		System.out.println("value Version Number-" + valueVersionNumber);

		highLightEle(driver, labelChangeContronNumber, "Change Control Number Label.", test);
//		highLightEle(driver, txtChangeControlNum, "Change Control Number Textbox.", test);
		sendKeys(textChangeContronNumber, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("changeControlNumber"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");

		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1AssignedAtPreprationRequest);
		click3(button_Add_Approver_1AssignedAtPreprationRequest, "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

//		waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button Assigned to UserGroup",
//				"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
//		waitForElementVisibile(rdoBtn_AssignToUserPrepRequest);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUserPrepRequest, "Radio button Assigned to User", "Radio button Assigned to User",
//				"Radio button Assigned to User", "Radio button");
//		click3(add_ItemSingle_UserPrepRequest, "Add item single User ", "Add item single User ",
//				"Add item single User ", "Add item single User ");
//		waitForElementVisibile(lblUserListHeadingSingleUser);
//		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
//		click3(global_searchIcon_UserListPrepReq, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search this page Icon");
//		waitForElementVisibile(btn_Close_User_listPrepReq);
//		highLightElement(driver, btn_Close_User_listPrepReq, btn_Close_User_listPrepReq.getText(), test);
//		// By role-------------------
//		highLightElement(driver, btn_AdvanceSearchUserListPrepReq, "btn_AdvanceSearchUserListPrepReq", test);
//		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);
//		highLightElement(driver, lblSearchByWorkflowUserPrepReq, "lblSearchByWorkflowUserPrepReq", test);
//		click3(dd_Search_BoxUserListPrepReq, "Dropdown User List", "Dropdown User List", "Dropdown User List",
//				"Dropdown User List");
//		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);
//		highLightElement(driver, lblSearchByWorkflowUserPrepReq, "lblSearchByWorkflowUser", test);
//		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
//		sendKeys(txtBox_UserListPrepReq, "Enter valid Role", testData.get("role") + "%",
//				"Should be Enter valid User Role", " valid User Role", "User Role");
//		click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
//		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
//				"Radio button singleuser", "Radio button single user");
//		waitForElementVisibile(displayedRecord_1);
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		highLightElement(driver, btn_AddSelected_UserSinglePrepReq, "btn_AddSelected_UserSinglePrepReq", test);
//		TimeUtil.shortWait();
//		// By Users--------------------------------------------
//		TimeUtil.shortWait();
//		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);
//		highLightElement(driver, lblSearchByWorkflowUserPrepReq, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserListPrepReq, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"Drop Down User List");
//		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"User List");
//		sendKeys(txtBox_UserListPrepReq, "Enter valid user", testData.get("users"), "Should be Enter valid user",
//				"valid user", "User List");
//		click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		waitForClickability(rdo_Button_SelectUserSingle);
//		TimeUtil.shortWait();
//		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
//				"Radio button single user", "Radio button   single user");
//		waitForElementVisibile(displayedRecord_1);
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		click3(btn_AddSelected_UserSinglePrepReq, "Add button for Single user", "Add button for Single user",
//				"Add button for Single user", "Add button");
//		highLightElement(driver, btn_Main_AddSelected_UserSinglePrepReq, "btn_Main_AddSelected_UserSingle", test);
//		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
		click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroupPrepReq, "review approval group", "review approval group",
				"review approval group", "HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroupPrepReq, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSinglePrepReq, "main add button", "main add button", "main add button",
				"add button");
		// ======================================================================
		TimeUtil.shortWait();
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		}
		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//		submitE_signUniqueCode = esignUniqueCode
		saveUniqueCode(driver, txtConfirmationEsignText);
		esignUniqueCode = ActionEngine.uniqueCode;
		System.out.println("Unique Code after esign submition=" + esignUniqueCode);
		setMainDocUniqueCode(submitE_signUniqueCode = esignUniqueCode);
		System.out.println("submitE_signUniqueCode=" + submitE_signUniqueCode);
		initsubmitE_signUniqueCodeTitle = submitE_signUniqueCode.substring(0, submitE_signUniqueCode.length() - 8);

		System.out.println("initsubmitE_signUniqueCodeTitle--" + initsubmitE_signUniqueCodeTitle);
		// ==================================================
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
	}

	/*
	 * This Method is for Document Preparation request from the Document type to
	 * prepare document
	 */
	public static String initExistingCorrectionUniqueCode = "";

	public void correctionFlowdocumentPreparationRequestRegistrationWithAuditTrails(HashMap<String, String> testData) {

		TimeUtil.mediumWait();
		waitForElementVisibile(docsiqIcon);
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		waitForElementVisibile(transactionMenu);
		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				CommonStrings.TransactionMenu_DSC.getValue());
		click3(documentPreparationRequestMenu, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clickd." + "</div>" + "<div><b>*</b> "
						+ "'Main Document Type List' screen should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain 'Main Document Type' and 'Description' columns.",
				"'Document Preparation Request' menu is clickd." + "</div>" + "<div><b>*</b> "
						+ "'Main Document Type List' screen is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains 'Main Document Type' and 'Description' columns.",
				"'Document Preparation Request' menu.");
		switchToBodyFrame(driver);
		// TimeUtil.shortWait();

		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					testData.get("documentType"), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					testData.get("documentType"), CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// --------------------------------------------------------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_MainDocumentType, "'Main Document Type' option",
				"'Main Document Type' option should be clicked.", "'Main Document Type' option", "Main Document Type");
		sendKeys(txtBoxMainDocType, "Enter with valid 'Main Document Type'", testData.get("documentTypeVal"),
				"should be enter with valid 'Main Document Type'", "valid <b>'Main Document Type'</b>",
				"Main Document Type");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// ---------------------------------------------------------------------------------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Description, "'Description' option", "'Description' option should be clicked.",
				"'Main Document Type' option", "Description");
		sendKeys(txtBoxDescription, "Enter with valid 'Description'", testData.get("documentType"),
				"should be enter with valid 'Description'", "valid <b>'Description'</b>", "Description");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		highlightElement(driver, lblmainDocType);
		highlightElement(driver, lblDescription);
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "<div><b>*</b> "
						+ "'Main Document Type List' screen should be displayed." + "<div><b>*</b> "
						+ "The screen should contain 'Main Document Type' and 'Description' columns.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "'Main Document Type List' screen is displayed." + "<div><b>*</b> "
						+ "The screen contains 'Main Document Type' and 'Description' columns.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// ------------------------------------------------------------
		waitForElementVisibile(lblPageHeading);

		waitForElementVisibile(lblPage_SubHeading);

		// ----------------------------------------------------------------
//       Add Repository section--------------------------------------------
//
		TimeUtil.mediumWait();
		click3(btnAddItemrepositoryOrSection, "'Repository/ Section' button.",
				"'Repository/ Section' button should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Repository List' window should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain 'Document Repository ID' and 'Title' should be as header columns.",
				"'Repository/ Section' button is clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Repository List' window is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains 'Document Repository ID' and 'Title' be as header columns.",
				"'Repository/ Section' button.");

		waitForElementVisibile(btnCloseRepoOrSect);

		// TimeUtil.shortWait();
		// --- select Repo by Document Repository ID--------
		waitForElementVisibile(lblDocumentRepositoryList);

		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
//		click(searchBox, "searchBox");
		click3(ddSelect_Document_Repository_ID, "'Document Repository ID' option.",
				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option.",
				"'Document Repository ID' option.");
		sendKeys(DDRepositoryTextBox, "Enter with valid 'Document Repository ID'", testData.get("documentRepositoryID"),
				"should be enter with valid 'Document Repository ID'", "valid <b>'Document Repository ID'</b>",
				"Document Repository ID");
		TimeUtil.mediumWait();
		for (int i = 0; i <= 5; i++)

			try {
				TimeUtil.shortWait();
				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();

				break;

			} catch (StaleElementReferenceException e) {

			}
		waitForElementVisibile(lblDocument_RepositoryID);
		TimeUtil.shortWait();

		waitForElementVisibile(lbl_TitleRepo);

		waitForElementVisibile(displayedRecord_1);

		// TimeUtil.shortWait();
		// --- select Repo by Title---

		click3(ddRepositoryListSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Repository_Title, "'Title' option.", "'Title' option should be clicked.", "'Title' option.",
				"'Title' option.");
		sendKeys(DDRepositoryTextBox, "Enter with valid 'Title'", testData.get("repositoryTitle"),
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");
		waitForElementVisibile(btnApplyRepoOrSec);
		click3(btnApplyRepoOrSec, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		waitForElementVisibile(lblDocument_RepositoryID);
//
		waitForElementVisibile(lbl_TitleRepo);

//
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		TimeUtil.shortWait();

		for (int i = 0; i <= 5; i++)

			try {
				TimeUtil.shortWait();
				click3(displayedRecordRepo_1, CommonStrings.SelectedRecord_DSC.getValue(),
						CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
						CommonStrings.SelectedRecord_DSC.getValue());
//				driver.findElement(By.id("PreparationRequest_Repository_DisplayBtn")).click();

				break;

			} catch (StaleElementReferenceException e) {

			}

		waitForElementVisibile(lbl_SectionList);

		waitForElementVisibile(lbl_SectionID);

		waitForElementVisibile(lbl_SectionTitle);

		TimeUtil.shortWait();
		click3(rdoBtnRepo_Section_selection, "Selected section.", "Selected section should be clicked.",
				"Selected section.", "Selected section.");
		click3(btnAdd_Section_List, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + "Should be cliked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Initiation' screen should be displayed.",
				CommonStrings.Addbutton_Str.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Initiation' screen is displayed.",
				CommonStrings.Addbutton_Str.getValue());
		scrollToViewElement(val_DocTypeName);
		highLightElement(driver, val_DocTypeName, val_DocTypeName.getText(), test);

		highLightElement(driver, val_DeptName, val_DeptName.getText(), test);

		highLightElement(driver, val_DepartmentType, val_DepartmentType.getText(), test);
		TimeUtil.shortWait();

		click3(rdoBtnRevision, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();

		click3(rdoBtnDocumentCorrection, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.shortWait();

		TimeUtil.shortWait();
		click3(rdoBtnNew, "Selected radio button", "Selected radio button should be clicked.", "Selected radio button.",
				"Selected radio button");

		// =====Document request initiation Correction flow===============
		scrollToViewElement(lblRdoBtndocumentCorrection);

		click3(rdoBtnDocumentCorrection, "Selected radio button", "Selected radio button should be clicked.",
				"Selected radio button.", "Selected radio button");
		TimeUtil.mediumWait();

		click4(existingVersionDocumentAddItem, "<div><b>*</b> Document List window should be displayed.",
				"<div><b>*</b> Document List is displayed.", "Existing Version Document Add Item");
		// -------------------------------------------------------------
		TimeUtil.mediumWait();

		TimeUtil.mediumWait();
//		try {
//
//			if (driver.findElement(By.xpath("//select[@id='PreparationRequest_PrevVerPreReq_selectDdl']/../label"))
//					.isDisplayed()) {
//
//
//			} else {
//				click(btnAdvancedExiVerDoc, "Addvanced Search in Existing Document Version");
//
//
//			}
//		} catch (Exception e) {
//
//		}

//

		click4(ddSearchByExiVerDoc,
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");
//
		click4(ddDocTitleExiVerDoc, "", "", "Document Title option");

		sendKeys(txtFindByExiVerDoc, "Enter valid Document Title into the Find textbox.",
				ImportRegistrationAndApprovalPlane.submitE_signMainIpmortRecordTitle,
				"Entered Document Title should be displayed in the Find textbox.", "Document Title", "Document Title");
//
//
//
		click4(existingVerDocApplyBtn, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are displayed based on the search criteria.</div>", "Apply button");
		TimeUtil.shortWait();
		click4(ddSearchByExiVerDoc2,
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");
//
		click4(ddDocUniqCodeExiVerDoc, "Document Uniquecode option", "Document Uniquecode option",
				"Document Uniquecode option");
//
//
		sendKeys(txtFindByExiVerDoc, "Enter valid Document Unique Code into the Find textbox.",
				ImportRegistrationAndApprovalPlane.mainImportUniqueCode,
				"Entered Document Unique Code should be displayed in the Find textbox.", "Document Unique Code",
				"Document Unique Code");
		TimeUtil.mediumWait();
//
//
//
		click4(existingVerDocApplyBtn, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are displayed based on the search criteria.</div>", "Apply button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//
		click4(rdoExiVerDoc, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of record displayed based on seach criteria");
//
//
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click4(existingVerDocAddBtn, "Add button", "Add button", "Add button");
		TimeUtil.mediumWait();
		WebElement getExistingCorrectionUniqueCode = driver
				.findElement(By.xpath("//div[@id='PreparationRequest_PrevVerPreReqCodeDiv']/descendant::span[1]"));

		initExistingCorrectionUniqueCode = getExistingCorrectionUniqueCode.getText();
		System.out.println("initExistingCorrectionUniqueCode revision-" + initExistingCorrectionUniqueCode);

//							--------------------------------------------------------------------
		click3(linkExisting_Document_Title, "'Existing Documents Titles' button.",
				"'Existing Documents Titles' button should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Existing Document Title list' window screen should be displayed.",
				"'Existing Documents Titles' button." + "</div>" + "<div><b>*</b> "
						+ "'Existing Document Title list' window screen is displayed.",
				"Existing document button");
		TimeUtil.mediumWait();
		waitForElementVisibile(lblExistingDocumentTitleList);

		waitForElementVisibile(lblExisting_DocumentTitle);

		waitForElementVisibile(lblExisting_DocumentTitleNumber);

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(closeBtnDocumentTitleList, "close button", "close button", "close button should be clicked.",
				"close button.");
		TimeUtil.shortWait();

		TimeUtil.shortWait();

		WebElement versionNo = driver.findElement(By.xpath("//input[@id='PreparationRequest_VersionNo']"));

		valueVersionNumber = versionNo.getAttribute("value");

		System.out.println("value Version Number-" + valueVersionNumber);

//
		sendKeys(textChangeContronNumber, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("changeControlNumber"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");

		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1AssignedAtPreprationRequest);
		click3(button_Add_Approver_1AssignedAtPreprationRequest, "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUserPrepRequest);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserPrepRequest, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_UserPrepRequest, "Add item single User ", "Add item single User ",
				"Add item single User ", "Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserListPrepReq, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_listPrepReq);
		highLightElement(driver, btn_Close_User_listPrepReq, btn_Close_User_listPrepReq.getText(), test);
		// By role-------------------

		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

		click3(dd_Search_BoxUserListPrepReq, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		sendKeys(txtBox_UserListPrepReq, "Enter valid Role", testData.get("role") + "%",
				"Should be Enter valid User Role", " valid User Role", "User Role");
		click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSingle));
		click3(rdo_Button_SelectUserSingle, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();

		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUserPrepReq);

		click3(dd_Search_BoxUserListPrepReq, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserListPrepReq, "Enter valid user", testData.get("users"), "Should be Enter valid user",
				"valid user", "User List");
		click3(btnApply_UserListPrepReq, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSingle, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);

		click3(btn_AddSelected_UserSinglePrepReq, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroupPrepRequest);
		click3(rdoBtn_AssignToUserGroupPrepRequest, "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroupPrepReq, "review approval group", "review approval group",
				"review approval group", "HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroupPrepReq, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSinglePrepReq, "main add button", "main add button", "main add button",
				"add button");
		// ======================================================================

		// -----------------------------------------------------------------------------------------------------------------
//		// ======Add Product flow=====================================
//		TimeUtil.shortWait();
//		scrollToViewElement(btnAddProduct);
//		click3(btnAddProduct, "'Product' Add Item button.", "'Product' Add Item button should be clicked." + "</div>"
//				+ "<div><b>*</b> " + "'Product List' window should be displayed." + "</div>" + "<div><b>*</b> "
//				+ "The screen  should contain list of all active 'Products' with 'Unique Code' and 'Generic Name' as column headers.",
//				"'Product' Add Item button." + "</div>" + "<div><b>*</b> " + "'Product List' window is displayed."
//						+ "</div>" + "<div><b>*</b> "
//						+ "The screen contains list of all active 'Products' with 'Unique Code' and 'Generic Name' as column headers.",
//				"'Product' Add Item button.");
//		click3(btnProductSearchFilterIcon, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
//
//		sendKeys(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//				testData.get("findProductNameVal"), CommonStrings.ClientSearchInputField_AC.getValue(),
//				CommonStrings.ClientSearchInputField_AR.getValue(),
//				CommonStrings.ClientSearchInputField_DSC.getValue());
//
//
//
//
//
//		click3(displayRecordproduct, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		TimeUtil.shortWait();
//		click3(btnAddProductWindow, "selected required 'Product' and click 'Add' button.",
//				"Selected required 'Product' and click 'Add' button should be clicked." + "</div>" + "<div><b>*</b> "
//						+ "The selected 'Product' should be displayed against the 'Product' field.",
//				"Selected required 'Product' and click 'Add' button is clicked." + "</div>" + "<div><b>*</b> "
//						+ "The selected 'Product' is displayed against the 'Product' field.",
//				"'Add' button");
//		click3(btnClose_Added_Product, "remove product", "remove product should be clicked.", "remove product.",
//				"remove product.");
//		TimeUtil.shortWait();
//		scrollToViewElement(btnAddProduct);
//		click3(btnAddProduct, "'Product' Add Item button.", "'Product' Add Item button should be clicked." + "</div>"
//				+ "<div><b>*</b> " + "'Product List' window should be displayed." + "</div>" + "<div><b>*</b> "
//				+ "The screen  should contain list of all active 'Products' with 'Unique Code' and 'Generic Name' as column headers.",
//				"'Product' Add Item button." + "</div>" + "<div><b>*</b> " + "'Product List' window is displayed."
//						+ "</div>" + "<div><b>*</b> "
//						+ "The screen contains list of all active 'Products' with 'Unique Code' and 'Generic Name' as column headers.",
//				"'Product' Add Item button.");
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
//		click3(searchBox, "input serach box", "input serach box should be cliked.", "input serach box",
//				"input serach box");
//		click3(ddProduchUniqueCodeSelect, "'Unique Code' option.", "'Unique Code' opstion should be clicked.",
//				"'Unique Code' option.", "'Unique Code' option.");
//		sendKeys(ddProduchtextBox, "Enter with valid 'Unique Code'", testData.get("findProductNameVal"),
//				"Should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//
//		TimeUtil.shortWait();
//
//		waitForElementVisibile(lblGenericName);
//		TimeUtil.shortWait();
//
//		waitForElementVisibile(displayRecordproduct);
//		click3(displayRecordproduct, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		TimeUtil.shortWait();
//
//
//		click3(DDProductSearchBox, CommonStrings.searchByDropdown_DSC.getValue(),
//				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
//				CommonStrings.searchByDropdown_String.getValue());
//		click3(searchBox, "input serach box", "input serach box should be cliked.", "input serach box",
//				"input serach box");
//		click3(ddProduchGenericNameSelect, "'Generic Name' option.", "'Generic Name' option should be clicked.",
//				"'Generic Name' option.", "'Generic Name' option.");
//		sendKeys(ddProduchtextBox, "Enter with valid 'Generic Name'", testData.get("findProductGenericName"),
//				"Should be enter with valid 'Generic Name'", "valid <b>'Generic Name'</b>", "Generic Name");
//		click3(btnApplyProduct, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		click3(displayRecordproduct, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		// Search Product with generic name
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		waitForElementVisibile(btnAddProductWindow);
//		click3(btnAddProductWindow, "selected required 'Product' and click 'Add' button.",
//				"Selected required 'Product' and click 'Add' button should be clicked." + "</div>" + "<div><b>*</b> "
//						+ "The selected 'Product' should be displayed against the 'Product' field.",
//				"Selected required 'Product' and click 'Add' button is clicked." + "</div>" + "<div><b>*</b> "
//						+ "The selected 'Product' is displayed against the 'Product' field.",
//				"'Add' button");
//
//		sendKeys(txtAreaRemarks, "enter with 'Remarks/Reasons'", testData.get("remarksInit"),
//				"should be enter with 'Remarks/Reasons'", "valid <b>'Remarks/Reasons'</b>", "Remarks/Reasons.");
		TimeUtil.shortWait();
		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		}
		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//				submitE_signUniqueCode = esignUniqueCode
		saveUniqueCode(driver, txtConfirmationEsignText);
		esignUniqueCode = ActionEngine.uniqueCode;
		System.out.println("Unique Code after esign submition=" + esignUniqueCode);
		setMainDocUniqueCode(submitE_signUniqueCode = esignUniqueCode);
		System.out.println("submitE_signUniqueCode=" + submitE_signUniqueCode);
		initsubmitE_signUniqueCodeTitle = submitE_signUniqueCode.substring(0, submitE_signUniqueCode.length() - 8);
		System.out.println("initsubmitE_signUniqueCodeTitle--" + initsubmitE_signUniqueCodeTitle);
		// =============================================================
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// =========Audit trails for preparation request initiation Correction flow ===
		TimeUtil.mediumWait();
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsPreReq, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen should be displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' should be displayed.",
				"'Document Preparation Request' menu." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen is displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' is displayed.",
				"'Document Preparation Request' menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.shortWait();

//				waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			highLightElement(driver, lbl_310AuditTrailsDocumentStageHeading, "lbl_310AuditTrailsDocumentStageHeading",
					test);

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {

		}
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			// Correction Flow
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");
//			initUniquecode
			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}
		// ---Select By Dropdown advance search button Top 250 Records---------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Document_Title, "'Title' option", "'Title' option should be clicked.", "'Title' option",
				"Title");
		// Correction Flow
		sendKeys(txtBoxDescription, "search with valid 'Unique Code'", initsubmitE_signUniqueCodeTitle,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		waitForElementVisibile(displayedRecord_1);

		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		// ------------------------------------------------------------------------------------------
		TimeUtil.shortWait();
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Document_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode.trim(),
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		// TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);

		verifyCaptionContains(documentTypename, testData.get("documentType"), testData.get("documentType"));

		verifyCaptionContains(Department, testData.get("domainType"), testData.get("domainType"));

		verifyCaptionContains(document_Repository_Section, testData.get("documentRepositorySection"),
				testData.get("documentRepositorySection"));

		verifyCaptionContains(department_Name, testData.get("departmentName"), testData.get("departmentName"));

		verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
				testData.get("documentVersionType"));

//		verifyCaptionContains(Existing_Version_DocumentCode, initsubmitE_signUniqueCodeTitle + N,
//				initsubmitE_signUniqueCodeTitle + N);

		verifyCaptionContains(initial_Document_Title, initsubmitE_signUniqueCodeTitle, initsubmitE_signUniqueCodeTitle);

		verifyCaptionContains(final_Document_Title, initsubmitE_signUniqueCodeTitle, initsubmitE_signUniqueCodeTitle);

		verifyCaptionContains(unique_Code_Definition, testData.get("uniqueCodeDefinition"),
				testData.get("uniqueCodeDefinition"));

		scrollToViewElement(document_base_Code);
		verifyCaptionContains(document_base_Code, initsubmitE_signUniqueCodeTitle, initsubmitE_signUniqueCodeTitle);

		verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode.trim(), submitE_signUniqueCode.trim());

		verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);

		verifyCaptionContains(documentChangeControlNumberAT, testData.get("changeControlNumber"),
				testData.get("changeControlNumber"));

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

//		verifyCaptionContains(document_Version_Number, testData.get("documentVersionNumber"),
//				testData.get("documentVersionNumber"));
//
//		highlightElement(driver, lblRemarksReasons);
//		verifyCaptionContains(Remarks_Reasons, testData.get("remarksInit"), testData.get("remarksInit"));

		TimeUtil.shortWait();

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());
	}

	/*
	 * Method is for Document Preparation request registration,with approval with
	 * audit trails with proper field validation.
	 * 
	 */

	public void documentPreparationRequestRegistrationAuditTrails_Approval(HashMap<String, String> testData) {
//		initExistingRevisionUniqueCode = testData.get("existingVersionRevisionDocUniqueCode").trim();
		TimeUtil.shortertWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		click3(btnDocumentTasks, CommonStrings.DocumentTaskMenu_DSC.getValue(),
				CommonStrings.DocumentTaskMenu_AC.getValue(), CommonStrings.DocumentTaskMenu_AR.getValue(),
				"Document Tasks menu");
		TimeUtil.shortWait();

		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			// New Flow for 320 Test build
			if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
					.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// New Flow
			} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flows
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
			}
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			// New Flow for 320 Test build
			if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
					.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// New Flow
			} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initUniquecode, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
				TimeUtil.shortWait();
				click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
				highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

			}
		}

		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");

		// New Flow for 320 Test build
		if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
				.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");

			// New Flow
		} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");

			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");

			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			TimeUtil.shortWait();
		}
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Approval' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Registration Approval' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// -------------------------------------------
		// Approval page element
		waitForElementVisibile(lblApprovalPageHeading);

		waitForElementVisibile(lblApprovalPage_SubHeading);

		waitForElementVisibile(lblRevision_Registration);

		// Elements
//

//

//

//

//

//

//

//

//

//
		scrollToViewElement(document_Unique_Code);

		TimeUtil.shortWait();
		scrollToViewElement(lblFinalStatus);

		TimeUtil.shortWait();

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		// -------------------------------------------
		TimeUtil.shortWait();
//		click(displayedRecord, " displayedRecord");

//		click(rdoButtonReturn, "rdoButtonReturn");

//		click(rdoButtonDrop, "rdoButtonDrop");

		click3(rdoButtonApprove, "Select 'Approve' radio button for the field 'Decision'",
				"Select 'Approve' radio button for the field 'Decision' should be clicked.",
				"Select 'Approve' radio button for the field 'Decision'.", " select 'Approve'.");

		jsClick(linkAddRemarksReasons_Standard, "linkAddRemarksReasons_Standard add hyperlink");
		waitForElementVisibile(lblRemarks_ReasonHeading);

		waitForElementVisibile(lblRemarks_Reason_SubHeading);
		highLightElement(driver, lblRemarks_Reason_SubHeading, "lblRemarks_Reason_SubHeading in standard remarks",
				test);
		TimeUtil.shortWait();
		click3(rdoBtnApproved_Reason, "selected 'Approved' remarks.", "selected 'Approved' remarks should be clicked.",
				"selected 'Approved' remarks", "selected 'Approved' remarks");
//		click(rdoBtnApproved_Reason, "rdoBtnApproved_Reason");
		click3(btnAddApproved_Reason, CommonStrings.Addbutton_Str.getValue() + ".",
				CommonStrings.Addbutton_Str.getValue() + "should be clicked.",
				CommonStrings.Addbutton_Str.getValue() + ".", CommonStrings.Addbutton_Str.getValue() + ".");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		sendKeys(txtAreaRemarks, "enter with 'Remarks/Reasons'", testData.get("remarksApprove"),
				"should be enter with 'Remarks/Reasons'", "valid <b>'Remarks/Reasons'</b>", "Remarks/Reasons.");
//		sendText(txtAreaRemarks, remarksApprove, remarksApprove);
		TimeUtil.shortWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));
		}
		TimeUtil.shortWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// Registration Audit trails for approval with New,Revision,Document Correction-
		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(auditTrailsPreReq, "'Document Preparation Request' menu.",
				"'Document Preparation Request' menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen should be displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' should be displayed.",
				"'Document Preparation Request' menu." + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request Audit Trails' screen is displayed. " + "</div>"
						+ "<div><b>*</b> " + "All the registered 'Document Preparation Requests' is displayed.",
				"'Document Preparation Request' menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			highLightElement(driver, lbl_310AuditTrailsDocumentStageHeading, "lbl_310AuditTrailsDocumentStageHeading",
					test);

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {

		}
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);

			// New Flow for 320 Test build
			if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
					.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());

				// New Flow
			} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
				click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
				highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button",
						test);

			} else {
				click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
						CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
						"Client Search Icon");
				TimeUtil.shortWait();
				waitForElementVisibile(globalSearch_Area);
				// New Flow for 320 Test build
				if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
						.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
					sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
							initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
							CommonStrings.ClientSearchInputField_AR.getValue());

					// New Flow
				} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
						"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
					sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
							initsubmitE_signUniqueCodeTitle.trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
							CommonStrings.ClientSearchInputField_AR.getValue());
					// Revision Flow
				} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
						.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
					sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
							initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
							CommonStrings.ClientSearchInputField_AR.getValue());
					// Correction Flow
				} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
						.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
					sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
							initsubmitE_signUniqueCodeTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
							CommonStrings.ClientSearchInputField_AR.getValue());
					TimeUtil.shortWait();
					click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
							CommonStrings.TotalRecordCountButton_AC.getValue(),
							CommonStrings.TotalRecordCountButton_AR.getValue(),
							CommonStrings.TotalRecordCountButton_DSC.getValue());
					click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
							CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
							CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
							CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
					highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);
				}
			}
		}
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Document_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		// New Flow for 320 Test build
		if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
				.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
					"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");

			// New Flow
		} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
					"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {

			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
					"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", submitE_signUniqueCode,
					"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
			TimeUtil.shortWait();
		}
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		// TimeUtil.shortWait();

//		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "'Document Preparation Request- Audit Trails' screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());
//		jsClick(displayedRecord, " displayedRecord");
		// Change to ChildFrame.
		driver.switchTo().frame(0);

		verifyCaptionContains(documentTypename, testData.get("documentType"), testData.get("documentType"));

		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			verifyCaptionContains(Department, testData.get("domainType"), testData.get("domainType"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			verifyCaptionContains(Department, testData.get("departmentType"), testData.get("departmentType"));
		}

		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {

			verifyCaptionContains(document_Repository_Section, testData.get("documentRepositorySection"),
					testData.get("documentRepositorySection"));

			verifyCaptionContains(department_Name, testData.get("departmentName"), testData.get("departmentName"));

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			verifyCaptionContains(document_Repository_Section, testData.get("documentRepositorySection"),
					testData.get("documentRepositorySection"));

			verifyCaptionContains(department_Name, testData.get("departmentName"), testData.get("departmentName"));
		}
		// New Flow for 320 Test build
		if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
				.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
			verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
					testData.get("documentVersionType"));

			// New Flow
		} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
					testData.get("documentVersionType"));
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {

			verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
					testData.get("documentVersionType"));
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			verifyCaptionContains(document_Version_Type, testData.get("documentVersionType"),
					testData.get("documentVersionType"));
			TimeUtil.shortWait();
		}

		// Revision Flow
		if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {

			verifyCaptionContains(Existing_Version_DocumentCode, initExistingRevisionUniqueCode,
					initExistingRevisionUniqueCode);
			// Correction Flow

		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			verifyCaptionContains(Existing_Version_DocumentCode, initExistingCorrectionUniqueCode,
					initExistingCorrectionUniqueCode);

		}
		// New Flow for 320 Test build
		if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
				.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
			verifyCaptionContains(initial_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);

			verifyCaptionContains(final_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);
			// New Flow
		} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName")
				.equals("Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC"))

		{
			verifyCaptionContains(initial_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);

			verifyCaptionContains(final_Document_Title, submitE_signRecordTitle, submitE_signRecordTitle);
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {

			verifyCaptionContains(initial_Document_Title, initsubmitE_signUniqueCodeTitle,
					initsubmitE_signUniqueCodeTitle);

			verifyCaptionContains(final_Document_Title, initsubmitE_signUniqueCodeTitle,
					initsubmitE_signUniqueCodeTitle);
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			verifyCaptionContains(initial_Document_Title, initsubmitE_signUniqueCodeTitle,
					initsubmitE_signUniqueCodeTitle);

			verifyCaptionContains(final_Document_Title, initsubmitE_signUniqueCodeTitle,
					initsubmitE_signUniqueCodeTitle);
			TimeUtil.shortWait();
		}

		verifyCaptionContains(unique_Code_Definition, testData.get("uniqueCodeDefinition"),
				testData.get("uniqueCodeDefinition"));

		// New Flow for 320 Test build
		if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
				.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
			scrollToViewElement(document_base_Code);
			verifyCaptionContains(document_base_Code, submitE_signRecordTitle, submitE_signRecordTitle);

			verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode, submitE_signUniqueCode);

			// New Flow
		} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			scrollToViewElement(document_base_Code);
			verifyCaptionContains(document_base_Code, submitE_signRecordTitle, submitE_signRecordTitle);

			verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode, submitE_signUniqueCode);
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {

			scrollToViewElement(document_base_Code);
			verifyCaptionContains(document_base_Code, initsubmitE_signUniqueCodeTitle, initsubmitE_signUniqueCodeTitle);

			verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode.trim(), submitE_signUniqueCode.trim());
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			scrollToViewElement(document_base_Code);
			verifyCaptionContains(document_base_Code, initsubmitE_signUniqueCodeTitle, initsubmitE_signUniqueCodeTitle);

			verifyCaptionContains(document_Unique_Code, submitE_signUniqueCode.trim(), submitE_signUniqueCode.trim());
			TimeUtil.shortWait();
		}
		// New Flow for 320 Test build
		if (testData.get("new_320FlowTestClassName") != null && testData.get("new_320FlowTestClassName")
				.equals("VerifyUploadAndEditingOfLargeWordDocumentWithAdditionalData_TC")) {
			scrollToViewElement(document_Version_Number);
			verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);
			// New Flow
		} else if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			scrollToViewElement(document_Version_Number);
			verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);

			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			scrollToViewElement(document_Version_Number);
			verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			scrollToViewElement(document_Version_Number);
			verifyCaptionContains(document_Version_Number, valueVersionNumber, valueVersionNumber);
			TimeUtil.shortWait();
		}

		verifyCaptionContains(documentChangeControlNumberAT, testData.get("changeControlNumber"),
				testData.get("changeControlNumber"));

		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
				testData.get("valueApprover_1AssignedTo"));

//		verifyCaptionContains(documentChangeControlNumberAT, testData.get("changeControlNumber"),
//				testData.get("changeControlNumber"));
//
//		verifyCaptionContains(valueApprover_1AssignedTo, testData.get("valueApprover_1AssignedTo"),
//				testData.get("valueApprover_1AssignedTo"));
//
//		highlightElement(driver, lblRemarksReasons);
//		verifyCaptionContains(Remarks_Reasons, testData.get("remarksInit"), testData.get("remarksInit"));

		TimeUtil.shortWait();

		TimeUtil.shortWait();
		auditTrailApproval(lblApproved, approved_By, approved_Date, lblApprovedRemarks, approvedRemarks);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS1,
				Constants.NoOF_APPROVALS_COMPLETEDAS1);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

	}
}
