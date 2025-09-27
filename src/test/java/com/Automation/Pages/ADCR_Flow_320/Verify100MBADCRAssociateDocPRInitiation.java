package com.Automation.Pages.ADCR_Flow_320;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Verify100MBADCRAssociateDocPRInitiation extends ActionEngine {

	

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

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement lblDocTasks;

	@FindBy(xpath = "//span[text()='Document Tasks']/parent::span")
	WebElement documentTasksDocumentListlabel;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnSearch;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement txtBoxRecPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement txtBoxPageNo;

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

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;
	/*
	 * // like label
	 *
	 * @FindBy(className = "SrhDescription") WebElement lblLike;
	 */
	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	// cancel button in calender
	@FindBy(xpath = "//button[text()='Cancle' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
	WebElement btnCancelCal;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtLikeDocTitle;

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//div[@id='FromDate_dateRangeSelector']/../preceding-sibling::div[1]/input")
	WebElement txtLike;

	// apply button
	@FindBy(xpath = "//button[text()='Apply']")
	WebElement btnApplyApp;

	// Doc.unique code label
	@FindBy(xpath = "//th[text()='Doc. Unique Code']")
	WebElement lblDocumentUniqCode;

	// doc title label
	@FindBy(xpath = "//th[text()='Doc. Title']")
	WebElement lblDocTitle2;

	// doc type label
	@FindBy(xpath = "//th[text()='Doc Type']")
	WebElement lblDocType;

	// stage label
	@FindBy(xpath = "//th[text()='Stage']")
	WebElement lblStage;

	// incharge group/person label
	@FindBy(xpath = "//th[text()='Incharge Group/User']")
	WebElement lblInchargeGrpOrPer;

	// Status label
	@FindBy(xpath = "//th[text()='Status']")
	WebElement lblStatus;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Doc. Unique Code']")
	WebElement labelDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valueDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Doc. Title']")
	WebElement labelDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement valueDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Doc Type']")
	WebElement labelDocumentType;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[3]")
	WebElement valueDocumentType;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Stage']")
	WebElement labelStage;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement valueStage;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Incharge Group/User']")
	WebElement labelInchargeGroupUser;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[5]")
	WebElement valueInchargeGroupUser;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Status']")
	WebElement labelStatus;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[6]")
	WebElement valueStatus;

	// ------------------------------------------------

	@FindBy(xpath = "//span[text()='Registration Initiation']/parent::span")
	WebElement lblDocumentPreparationRequestRegistrationInitiation;

	@FindBy(xpath = "//th[text()='Unique Code']")
	WebElement lblUniquecode;

	@FindBy(xpath = "//th[text()='Version Number']")
	WebElement lblVersionNumber;

	@FindBy(xpath = "//th[text()='Document Title']")
	WebElement lblDocumentTitle;

	@FindBy(xpath = "//th[text()='Document Type']")
	WebElement lblDocumentType;

	@FindBy(xpath = "//th[text()='Version Type']")
	WebElement lblVersionType;

	@FindBy(xpath = "//th[text()='Status']")
	WebElement lblStatus2;

	@FindBy(xpath = "//th[text()='Partial Revision']")
	WebElement lblPartialRevision;

	@FindBy(xpath = "//tbody/tr[@class='odd']")
	WebElement ValUniquecode;

	@FindBy(xpath = "//tbody/tr[@class='even']")
	WebElement ValUniquecode2;

	@FindBy(xpath = "//tbody/tr[@class='even']/child::td")
	WebElement ValAssoUniquecode;

	@FindBy(xpath = "//a[@id='DocUrl']")
	WebElement revisionhyperlink;

	// Selectind associate and submit
	@FindBy(xpath = "//table[@id='PrevDocListTab']/tbody/tr[1]/td[1]")
	WebElement selectingAssociateSubmission;

	// selecting assosiate document
	@FindBy(xpath = "//table[@id='SubDocListTab']/tbody/tr[1]")
	WebElement selectingAssociateDoc;

	// assosiate document main page heading
	@FindBy(xpath = "//span[text()=' Document Preparation Request ']/../..")
	WebElement lblAssociateDoc;

	// Document Type
	@FindBy(xpath = "//label[text()=' Document Type ']")
	WebElement lbldocType;

	// document type name
	@FindBy(id = "DocumentTypeLbl")
	WebElement docTypeName;

	// Department type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lblDeptTypeAssociate;

	// Department
	@FindBy(xpath = "//label[text()='Department']")
	WebElement valDept;

	// department name
	@FindBy(xpath = "//label[text()=' Department Name ']")
	WebElement lblDeptNameAssociate;

	// value depatment name
	@FindBy(xpath = "//label[text()=' Department Name ']/following-sibling::div")
	WebElement valDeptNameAssociate;

	// label repository/section
	@FindBy(xpath = "//label[text()='Repository / Section']")
	WebElement lblRepositoryOrSection;

	// repository/section ADD ITEM BUTTON
	@FindBy(id = "btnModal_PreparationRequest_Repository")
	WebElement btnAddItemrepositoryOrSection;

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

	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_Repository']/descendant::tbody/tr")
	WebElement selectiongRepo;

	// repository name repository/section
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr")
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

	@FindBy(xpath = "//div[@id='PreparationRequest_FileAttachquickSearch']/following-sibling::span")
	WebElement btnCancelUpldFile;

	@FindBy(id = "PreparationRequest_Repository_Section_cancelBtn")
	WebElement btnCancel;
// add button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_selectBtn")
	WebElement btnAddSectionList;

	// cancel button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_cancelBtn")
	WebElement btnCancelRepoOrSection;

	// add button in section list-->repository/section
	@FindBy(id = "PreparationRequest_Repository_Section_selectBtn")
	WebElement btnAddRepoOrSection;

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

	// exisiting version document
	@FindBy(xpath = "//div[@id='ExistingDocPopDiv']/div/div/child::label")
	WebElement lblExistingVersionDocAssociate;

	// value existing version docu,ent
	@FindBy(id = "PreparationRequest_PrevVerPreReqCodeDiv")
	WebElement valExistingVersionDocAssociate;

	// Document Unique Code
	@FindBy(xpath = "//label[text()=' Document Unique Code ']")
	WebElement lblDocUniqueCode;

	// unique code (Running Number)
	@FindBy(id = "UniqueCodeLbl")
	WebElement docUniqueCodeType;

	// Document Title label
	@FindBy(xpath = "//label[text()='Document Title' and @for='PreparationRequest_DocumentDesc']")
	WebElement lblDocTitleAssociate;

	// document title desctription
	@FindBy(id = "PreparationRequest_DocumentDesc")
	WebElement docTitleDesc;

	// Document Title text box
	@FindBy(id = "PreparationRequest_DocumentDesc")
	WebElement txtFielddocumentTitle;

	// Document Title Existing document title exclamation
	@FindBy(id = "btnModal_PreparationRequest_DocumentTitle")
	WebElement btnPOPUPExiDocTitle;

	@FindBy(xpath = "//span[@id='pageTitle']/span[text()='Existing Document Title List']")
	WebElement headindExistingDocumentTitle;
	@FindBy(id = "PreparationRequest_DocumentTitlebtnClientSearch")
	WebElement buttonSearchExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitlequick-search-div']/descendant::input")
	WebElement globalSearchArea;

	@FindBy(id = "PreparationRequest_DocumentTitlebtnAdvSearch")
	WebElement buttonAdvSearchExiDocTitle;
	@FindBy(id = "PreparationRequest_DocumentTitle_CloseBtn")
	WebElement buttonCrossExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/child::div/child::div/label[1]")
	WebElement labelDocumentTypeExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/child::div/child::div/label[2]")
	WebElement valuedocumentTypeExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/descendant::div[3]/label")
	WebElement labelDocumentTitleExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/descendant::div[3]/input")
	WebElement textBoxdoctitleExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/descendant::div[4]/label")
	WebElement labelrecordlimitExiDocTitle;
	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitle_filterpanel']/descendant::div[4]/input")
	WebElement valrecordlimitExiDocTitle;
	@FindBy(id = "PreparationRequest_DocumentTitle_DisplayBtn")
	WebElement applyButtonExiDocTitle;

	// Document title Error msg ENTER VALUE
	@FindBy(xpath = "//span[@id='PreparationRequest_DocumentDesc-error' and text()='Enter Value']")
	WebElement errMsgEnterValueDocTitle;

	// submit at associate submission
	@FindBy(xpath = "//input[@id='btnConfirm']")
	WebElement submitAtAssociateSubmission;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	// Document Version Number
	@FindBy(xpath = "//label[text()='Document Version Number']")
	WebElement lbldocVersionNum;

	// document version number value
	@FindBy(xpath = "//label[text()='Document Version Number']/following-sibling::input")
	WebElement valDocVersionNum;

	// Chnage control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']")
	WebElement lblChangeContronNum;

	// text box change control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']/following-sibling::input")
	WebElement txtChangeControlNum;

	@FindBy(xpath = "//label[text()='Change Control Number']")
	WebElement lblChangeContronNum1;

	@FindBy(xpath = "//input[@id='PrepCCnumber']")
	WebElement txtChangeControlNum1;

	// enter value error
	@FindBy(id = "PreparationRequest_CcNo-error")
	WebElement errEnterValChnangeCntrlNum;

	// PreparationRequestVersionNo
	@FindBy(id = "PreparationRequest_VersionNo")
	WebElement docPrepReqVerNum;

	@FindBy(xpath = "//textarea[@id='PreparationRequest_RemarksReasons']")
	WebElement adcrRemarksReasons;

	// submitt button associate
	@FindBy(id = "btnConfirm")
	WebElement submitAssociate;

	// final Submit
	@FindBy(xpath = "//button[@class='caliber-button-primary d-none']/preceding-sibling::input[1]")
	WebElement btnFinalSubmit;

	@FindBy(id = "Presbpglyhdttl")
	WebElement labeldocumenpreparation;

	@FindBy(id = "Pretblhd")
	WebElement uniquecodeversionnumberlabels;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr[1]")
	WebElement lablevalues1;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr[2]")
	WebElement lablevalues2;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr[3]")
	WebElement lablevalues3;

	@FindBy(xpath = "(//tbody/tr[@class='odd'])[2]")
	WebElement associatedocumentvalue;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr[3]/td[1]")
	WebElement valAssociatedocument2;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement submitbtn;

	@FindBy(xpath = "//span[text()=' Document Preparation ']/../..")
	WebElement headingMainPage;

	@FindBy(xpath = "//label[text()='Unique Code']")
	WebElement lbluniqCode;

	@FindBy(id = "Preparation_ECReadWriteCode")
	WebElement valuniqcode;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lblDocTitle3;

	@FindBy(xpath = "//label[@for='PreparationRequest_DocumentDesc']")
	WebElement lblDocTitle;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::input")
	WebElement valDocTitle;

	@FindBy(xpath = "//textarea[@id='Preparation_RevisionChangeDetails']")
	WebElement inputField_RevisionChangeDetails;

	@FindBy(xpath = "//label[text()='Change Control Number']")
	WebElement lblChangeCntrlNum;

	@FindBy(xpath = "//label[text()='Change Control Number']/following-sibling::input")
	WebElement valChangeCntrlNum;

	// label Distribution - Departments
	@FindBy(xpath = "//label[text()='Distribution - Departments']")
	WebElement lblDistDep;

	// value Distribution - Departments
	@FindBy(xpath = "//div[@id='Preparation_SelRepDomCodeDiv']/div")
	WebElement valDistDep;
	//
	@FindBy(xpath = "//div[@id='Preparation_SelRepDomCodeDiv']")
	WebElement valDist2;

	// add item button at distribution departments
	@FindBy(id = "btnModal_Preparation_SelRepDom")
	WebElement btnAddItemDistDept;

	@FindBy(xpath = "//span[text()='Department List']")
	WebElement titleDeptList;

	// Search icon
	@FindBy(xpath = "//span[@id='Preparation_SelRepDombtnClientSearch']")
	WebElement iconSearch;

	// Advance Search button

	@FindBy(id = "Preparation_SelRepDombtnAdvSearch")

	WebElement btnDepartmentslist_advanceSearch;

	@FindBy(xpath = "//span[@id='Preparation_SelRepDom_CloseBtn']")

	WebElement btn_Close_Department_List;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox d-block']")
	WebElement txtBoxDeptGlobalsearch;

	@FindBy(xpath = "//select[@id='PreparationRequest_Repository_selectDdl']/preceding-sibling::label")
	WebElement lblSearchBy_deptList;

	@FindBy(xpath = "//select[@id='Preparation_SelRepDom_selectDdl']/preceding-sibling::label")
	WebElement lblSearchByDeptList;

	@FindBy(xpath = "//div[@class='col-sm-4']/span/span/span/span[@class='select2-selection__arrow']")
	WebElement searchboxDD_Departments;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Department Name')]")
	WebElement dd_DepartmentName; // drop down by Department name in department list

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dd_UniqueCode; // drop down by Unique Code in department list

	// Add button in dept list
	@FindBy(id = "Preparation_SelRepDom_DisplayBtn")
	WebElement btnApplyDeptList;

	@FindBy(xpath = "//input[@id='Preparation_SelRepDom_FindTxt']/../label")
	WebElement lblFind;

	@FindBy(xpath = "//input[@id='Preparation_SelRepDom_FindTxt']")
	WebElement txtFind;

	@FindBy(xpath = "//input[@id='Preparation_SelRepDom_RecordLimit']/../label")
	WebElement lblRecordLimit;

	@FindBy(xpath = "//input[@id='Preparation_SelRepDom_RecordLimit']")
	WebElement txtRcedLimit;

	@FindBy(xpath = "//button[@class='Preparation_SelRepDomAddRemoveBtn btn btn-sm  notselected']")
	WebElement btnAdd;

	@FindBy(id = "Preparation_SelRepDom_selectBtn")
	WebElement btnAdd2;

	@FindBy(xpath = "//button[@class='Preparation_SelRepDomAddRemoveBtn btn btn-sm selected']")
	WebElement btnRemove;

	@FindBy(id = "Preparation_SelRepDom_cancelBtn")
	WebElement btnRemove2;

	// selected items
	@FindBy(xpath = "//th[text()=' Selected Items']")
	WebElement lblSelectditems;

	// label clear all
	@FindBy(xpath = "//span[text()='Clear All']/..")
	WebElement lblClrAll;

	// Department name label
	@FindBy(xpath = "//th[text()='Department']")
	WebElement lblDeptName;

	// value depatment name
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td")
	WebElement valDeptName;

	// label No of Copies
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th")
	WebElement lblNoOfCopies;

	// value no of copies
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[2]")
	WebElement valNoOfCopies;

	// label allow to view
	@FindBy(xpath = "//input[@id='Preparation_selectall']/..")
	WebElement lblAllowToView;

	// label allow to view associate
	@FindBy(xpath = "//table[@id='RepoDomainTbl']/descendant::th[3]")
	WebElement lblAllowToViewAssociate;

	// label allow to view associate
	@FindBy(xpath = "//input[@id='RepoDomainCls_0__AllowtoView']")
	WebElement valAllowToViewAssociate;

	@FindBy(xpath = "//table[@id='RepoDomainTbl']/descendant::tbody/tr/td[3]")
	WebElement valAllowToViewAssociate1;

	// label margins
	@FindBy(xpath = "//label[text()='Margins (Inches):']")
	WebElement lblMargins;

	// label top
	@FindBy(xpath = "//label[@for='Preparation_TopMrgn']/..")
	WebElement lblTop;

	// value top
	@FindBy(id = "Preparation_TopMrgn")
	WebElement valTop;

	// label left
	@FindBy(xpath = "//label[@for='Preparation_LeftMrgn']/..")
	WebElement lblLeft;

	// value left
	@FindBy(id = "Preparation_LeftMrgn")
	WebElement valLeft;

	// label head from top
	@FindBy(xpath = "//label[@for='Preparation_HeaderFromTop']/..")
	WebElement lblHeadFromTop;

	// value head from top
	@FindBy(id = "Preparation_HeaderFromTop")
	WebElement valHeadFromTop;

	// label bottom
	@FindBy(xpath = "//label[@for='Preparation_BottomMrgn']/..")
	WebElement lblBottom;

	// value bottom
	@FindBy(id = "Preparation_BottomMrgn")
	WebElement valBottom;

	// label right
	@FindBy(xpath = "//label[@for='Preparation_RightMrgn']/..")
	WebElement lblRight;

	// value right
	@FindBy(id = "Preparation_RightMrgn")
	WebElement valRight;

	// label footer from bottom
	@FindBy(xpath = "//label[@for='Preparation_FooterFromBtm']/..")
	WebElement lblfooterFromBottom;

	// value footer from bottom
	@FindBy(id = "Preparation_FooterFromBtm")
	WebElement valFooterFromBottom;

	// label page size
	@FindBy(xpath = "//label[@for='Preparation_PageTypeSize']/..")
	WebElement lblPageSize;

	// value page size
	@FindBy(xpath = "//input[@id='Preparation_PageTypeSize']/..")
	WebElement valPazeSize;

	// label format
	@FindBy(xpath = "//label[text()='Format']")
	WebElement lblFormat;

	// value format
	@FindBy(xpath = "//label[text()='Format']/following-sibling::div/a")
	WebElement valFormat;

	// value fromat approval
	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement valFormatApproval;
	//
	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement btnCrossFormat;

	// format preview close button

	/*
	 *
	 * // Elements for Departments list selections
	 *
	 */

	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following::button[@class='btn btn-popup'][1]")
	WebElement btnDistributionDepartments;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='Preparation_SelRepDombtnClientSearch']")
	WebElement btnGlobalSearchIcon;
//***********************************************************************************************************************************************

	// Workflow List Element--------------------------------------------------------

	@FindBy(xpath = "//span[@id='Preparation_WorkflowBaseId-error']")
	WebElement slcktValueErrWorkFlow;

	// label workflow
	@FindBy(xpath = "//label[text()='WorkFlow']")
	WebElement lblWorkFlow;

	// value work flow
	@FindBy(id = "Preparation_WorkflowCodeDiv")
	WebElement valWorkFlow;

	// value work flow associate
	@FindBy(xpath = "//input[@id='Preparation_WorkflowCode']/preceding-sibling::label")
	WebElement valWorkFlowAssociate;

	// Yam_1App_0Rev

	// approval assigned to
	@FindBy(xpath = "//label[text()='Approver-1 Assigned To ']")
	WebElement lblApprovalAssignedToAssociate;

	// val approval assigned to
	@FindBy(xpath = "//label[text()='Approver-1 Assigned To ']/following-sibling::div")
	WebElement valApprovalAssignedToAssociate;

	// label workflow list
	@FindBy(xpath = "//span[text()='Workflow List']")
	WebElement lblWorkFlowList;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_Workflow']")
	WebElement btn_AddItem_Preparation_Workflow;

	@FindBy(xpath = "//span[@id='Preparation_WorkflowbtnClientSearch']")
	WebElement SearchIcon_Workflow_List;

	@FindBy(xpath = "//parent::label/input[@class='form-control caliber-textbox']")
	WebElement global_searchArea_WorkFlow_list;

	@FindBy(xpath = "//span[@id='Preparation_WorkflowbtnAdvSearch']")
	WebElement btn_AdvanceSearch_WorkFlowList;

	@FindBy(xpath = "//span[@id='Preparation_Workflow_CloseBtn']")
	WebElement btn_CloseWorkFlowList;

	@FindBy(xpath = "//div[@id='Preparation_Workflow_filterpanel']/div/div/label/following::span/following::span[@class='select2-selection__arrow']")
	WebElement searchboxDD_WorkFlowList;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dd_Unique_Code_WorkFlowList;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Title')]")
	WebElement dd_Title_WorkFlowList;

	@FindBy(xpath = "//input[@id='Preparation_Workflow_FindTxt']/preceding-sibling::label")
	WebElement lblLikeWorkFlow;

	@FindBy(xpath = "//input[@id='Preparation_Workflow_FindTxt']")
	WebElement txtBox_WorkFlowList;

	@FindBy(xpath = "//input[@id='Preparation_Workflow_RecordLimit']/preceding-sibling::label")
	WebElement lblRecordLimitWorkFlow;

	@FindBy(xpath = "//input[@id='Preparation_Workflow_RecordLimit']")
	WebElement valRecordLimitWorkFlow;

	@FindBy(xpath = "//input[@id='Preparation_Workflow_DisplayBtn']")
	WebElement btn_Apply_WorkFlowList;

	@FindBy(xpath = "//input[@name='recordSelection']/following-sibling::a")
	WebElement selectDisplayedRecord_WorkFlowList;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUser_WorkFlow;

	@FindBy(xpath = "//span[text()='Workflow Details']")
	WebElement lblworkFlowDetails;

	@FindBy(id = "WorkFlowDetCloseBtn")
	WebElement btncrossWorkFlowDetails;

	@FindBy(xpath = "//td[text()='No. of Reviews']")
	WebElement lblNoOfReviews;

	@FindBy(xpath = "//td[text()='No. of Reviews']/following-sibling::td")
	WebElement valNoOfReviews;

	@FindBy(xpath = "//td[text()='No. of Approvals']")
	WebElement lblNoOfApprovals;

	@FindBy(xpath = "//td[text()='No. of Approvals']/following-sibling::td")
	WebElement valNoOfApprovals;

	@FindBy(xpath = "//label[contains(text(),'Approvers Group List')]")
	WebElement lblApproverGroupList;

	@FindBy(xpath = "//label[text()='User Group Code']/..")
	WebElement lblUserGroupCode;

	// label User name
	@FindBy(xpath = "//th[text()='User Name']")
	WebElement workFlowDetlblUserName;

	// label role
	@FindBy(xpath = "//th[text()='Role']")
	WebElement workFlowDetlblRole;

	// Names of approvers
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]/preceding-sibling::tr")
	WebElement workFlowDetname1;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]")
	WebElement workFlowDetname2;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[3]")
	WebElement workFlowDetname3;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[4]")
	WebElement workFlowDetname4;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[5]")
	WebElement workFlowDetname5;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[6]")
	WebElement workFlowDetname6;

	@FindBy(id = "WorkFlowDetcancelBtn")
	WebElement btnCancelWorkFlowDet;

	@FindBy(id = "Preparation_Workflow_cancelBtn")
	WebElement btn_Cancel_UserWorkFlow;

	@FindBy(xpath = "//button[@id='Preparation_Workflow_selectBtn' and @class='caliber-button-primary']")

	WebElement btn_Add_UserWorkFlow;

	// ------------------------------------------------------REVIEW/APPROVE ASSIGNED
	// TO--------------------------------------------------------------------------------------------------------

	// approver title label
	@FindBy(xpath = "//div[@id='UserGroupDetailsModal']/../descendant::div[3]/label")
	WebElement lblApproverTitle;

	// select value error
	@FindBy(xpath = "//input[@value='Preparation']/following-sibling::span/span[text()='Select Value']")
	WebElement errAppSelectValue;

	// approver ADD ITEM
	@FindBy(id = "btnModal_Preparation_ToUserToGroup_0")
	WebElement docPrepReqapproverAddItem;

	// approver work Type label
	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeApprover;

	// Approver Assign to user
	@FindBy(xpath = "//label[@for='Preparation_ToUserToGroup_0WorkType_A1_0']")
	WebElement rdoAssignToUserApprover;

	// Approver assign to group
	@FindBy(xpath = "//label[@for='Preparation_ToUserToGroup_0WorkType_A1_1']")
	WebElement rdoAssignToGrpApprover;

	// approver add button
	@FindBy(xpath = "//button[contains(@id,'Preparation_ToUserToGroup') and @class='caliber-button-primary']")
	WebElement btnAddApprover;

	// Final submit
	@FindBy(id = "btnConfirm_1")
	WebElement finalSubmitRevision;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingRevision;

	// Reviewer assigned to
	@FindBy(xpath = "//label[text()='Reviewer-1 Assigned To ']")
	WebElement reviewerAssignedTo;

	// Error Message(Select Value)
	@FindBy(id = "PreparationRequest_ToUserToGroup_0Code-error")
	WebElement reviewerAssignedToErrMsg;

	// Add item button (Reviewer assigned to)
	@FindBy(id = "btnModal_PreparationRequest_ToUserToGroup_0")
	WebElement btnAddItemReviewerAssignedTo;

	// work selection label
	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkSelection;

	// close button approver
	@FindBy(xpath = "//span[text()='Workflow Selection']/../following-sibling::span")
	WebElement btnCloseApp;

	// work type label
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_ToUserToGroup_0']/div/div/label[text()=' Work Type ']")
	WebElement lblWorkType;

	// work type Assign to user
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_R1_0']/..")
	WebElement rdoAssignToUser;

	// Work type Assign to group
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_R1_1']/..")
	WebElement rdoAssignToGroups;

	// label Review/Approver Group
	@FindBy(xpath = "//label[text()='Review/Approver Group']")
	WebElement lblReviewOrApproverGroup;

	// label approver group name
	@FindBy(xpath = "//div[@class='form-group']/button[@class='btn btn-link']")
	WebElement approverGroupName;

	// label userList
	@FindBy(xpath = "//div[@id='usergrpdet-quickSearch']/../preceding-sibling::span/span")
	WebElement lblUserList;

	@FindBy(xpath = "//label[text()='Change Uploaded External Document']")
	WebElement lblChngUpldExtrnlDoc;

	// radio button yes
	@FindBy(xpath = "//label[text()='Change Uploaded External Document']/following-sibling::div/div/div[1]")
	WebElement rdoYes;

	// radio button no
	@FindBy(xpath = "//label[text()='Change Uploaded External Document']/following-sibling::div/div/div[2]")
	WebElement rdoNo;
//------------------------------------------------------------------------------------------------------------------------------------------------------
	// label external document
	@FindBy(xpath = "//label[text()='External Document']")
	WebElement lblExternalDoc;

	@FindBy(xpath = "//label[text()='External Document']")
	WebElement lblExternalDocument;//

	@FindBy(xpath = "//div[@id='SourceDocDiv']/descendant::label[text()='Source Document']")
	WebElement lblSourceDocument;//

	@FindBy(xpath = "//label[text()='External Document']/following::label[@for='Preparation_ExternalFile']")
	WebElement selectExternalDocumentfile;// upload word document

	@FindBy(xpath = "//div[@id='SourceDocDiv']/descendant::label[text()='Choose File']")
	WebElement selectSourceDocumentfile;

	@FindBy(xpath = "//input[@id='RunTimePreviewBtn']")
	WebElement Btn_RunTimePreview;

	@FindBy(xpath = "//div[@id='app-content']/div/div[@id='PreviewModal']//span[@id='PreviewCloseBtn']")
	WebElement Btn_Close_RunTimePreview;// word preview close btn

	@FindBy(xpath = "//input[@id='btnSubmitTmp' or @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown;

	@FindBy(xpath = "//input[@id='btnSubmitTmp' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown_1;

	@FindBy(xpath = "//input[@id='btnSubmitTmp_1' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignTop;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;
	// ----------------------------------------------------------------------

	@FindBy(xpath = "//input[@id='WordPreviewBtn']")
	WebElement wordPreview_Button;// word document Preview button

	// input[@id='WordPreviewBtn']

	@FindBy(xpath = "//input[@id='RunTimePreviewBtn']")
	WebElement Btn_Preview;// word document Preview button

	@FindBy(xpath = "//div[@style='height:520px']/../div/span") // apply this close btn everywhere not easily get xpath
	WebElement btnClosePreview;

	// select value error
	@FindBy(xpath = "//span[@id='Preparation_ExternalFile-error']")
	WebElement errselectValue;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "//label[text()='Choose File']")
	WebElement choosefileUpldFile;

	// label source document main
	@FindBy(xpath = "//label[text()='Source Document']")
	WebElement sourceDocumentMain;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "(//label[text()='Choose File'])[2]")
	WebElement choosefileUpldFile2;

	// label previous version document
	@FindBy(xpath = "//label[text()='Previous Version Document']")
	WebElement lblPrevVerDoc;

	// view hyper link
	@FindBy(xpath = "//label[text()='Previous Version Document']/following-sibling::div/a")
	WebElement viewHyperLink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[3]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAuditAssociate;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/descendant::td[2]/a")
	WebElement hyperlinkMainDocApproval;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/descendant::td[3]/a")
	WebElement hyperlinkMainDocChngHistApproval;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/descendant::td[5]/a")
	WebElement hyperlinkassociateDocApproval;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/descendant::td[6]/a")
	WebElement hyperlinkassociateDocChngHistApproval;

	// cancel button
	@FindBy(xpath = "//span[@id='PreviewCloseBtn']")
	// "//div[@style='height:500px']/preceding-sibling::div/span")
	WebElement btnCancelPrevVersDoc;

	@FindBy(xpath = "//span[@id='FormatPreviewCloseBtn']")
	WebElement btn_FormatPreviewClose;

	// word pre view button
	@FindBy(xpath = "//input[@id='WordPreviewBtn']")
	WebElement btnWrdPreView;

	@FindBy(xpath = "//input[@id='btnSubmitTmp']")
	WebElement btnSubmitMainDocument1;

	@FindBy(xpath = "//input[@id='btnSubmitTmp']")
	WebElement btnSubmitMain;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;
	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

	public void associateDocumentchangeRequestPreparationRequest(HashMap<String, String> testData) throws Throwable {
//		String docUniqCode, String docTitle,
//		String findRepositorySection, String chngControlNum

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
		highLightEle(driver, lblMyTask, "MyTask Label", test);
		highLightEle(driver, lblDocTasks, "Document Tasks Label", test);
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		highLightEle(driver, documentTasksDocumentListlabel, "Document Tasks Document List Label", test);
		highLightEle(driver, btnSearch, "Search this page icon", test);
		click2(btnSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(txtBxSearchThisPage, "Enter valid Document Unique code into ‘Search this Page’ search textbox.",
				testData.get("documentUniqueCode"),
				"<div><b>*</b> Document Unique Code should be entered and displayed into a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, lblRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, lblpageNo, "PageNo", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo", test);
		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		highLightEle(driver, ddAppDocTitle, "Doc. Title Dropdown", test);
		highLightEle(driver, ddAppInitiatedBetween, "Initiated Between Dropdown", test);
		highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");
		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.",
				testData.get("documentUniqueCode"),
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppDocTitle, "Document Title", test);
		click2(ddAppDocTitle, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title textbox should be displayed.",
				"Document Title option.</div><div><b>*</b> Document Title textbox is displayed.</div>",
				"Document Title option");
		highLightEle(driver, txtLikeDocTitle, "Document title Textbox", test);
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("documentTitle"),
				"Document Title should be entered into'Document title' textbox and it should be displayed in a textbox.</div>",
				"Document Title", "Document Title Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.",
				testData.get("documentUniqueCode"),
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblDocumentUniqCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
		highLightEle(driver, labelDocumentType, "Document Type Label", test);
		highLightEle(driver, valueDocumentType, valueDocumentType.getText(), test);
		highLightEle(driver, labelStage, "Stage Label", test);
		highLightEle(driver, valueStage, valueStage.getText(), test);
		highLightEle(driver, labelInchargeGroupUser, "Incharge Group-Users Label", test);
		highLightEle(driver, valueInchargeGroupUser, valueInchargeGroupUser.getText(), test);
		highLightEle(driver, labelStatus, "Status Label", test);
		highLightEle(driver, valueStatus, valueStatus.getText(), test);
		highLightEle(driver, labelDocumentUniqueCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		highLightEle(driver, lblDocumentPreparationRequestRegistrationInitiation,
				"DocumentPreparation Request Registration Initiation Label", test);
		highLightEle(driver, lblUniquecode, "Unique Code Label", test);
		highLightEle(driver, lblVersionNumber, "Verstion Numebr Label", test);
		highLightEle(driver, lblDocumentTitle, "Document Title Label", test);
		highLightEle(driver, lblDocumentType, "Document Type Label", test);
		highLightEle(driver, lblVersionType, "Version Type Label", test);
		highLightEle(driver, lblStatus2, "Status", test);
		highLightEle(driver, lblPartialRevision, "Partial Revision Label", test);
		highLightEle(driver, ValUniquecode, ValUniquecode.getText(), test);
		highLightEle(driver, ValUniquecode2, ValUniquecode2.getText(), test);
		highLightEle(driver, ValAssoUniquecode, ValAssoUniquecode.getText(), test);

		click4(revisionhyperlink,
				"<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Partial Revision Revision hyperlink");
		// Selecting Annexure document
		TimeUtil.shortWait();
		highLightEle(driver, lblAssociateDoc, "Associate Document Label", test);
		highLightEle(driver, lbldocType, "Document Type Label", test);
		highLightEle(driver, docTypeName, docTypeName.getText(), test);
		highLightEle(driver, lblDeptTypeAssociate, "Associate Document Type Label", test);
		highLightEle(driver, valDept, valDept.getText(), test);
		highLightEle(driver, lblDeptNameAssociate, "Department Name Associate Label", test);
		highLightEle(driver, valDeptNameAssociate, valDeptNameAssociate.getText(), test);
		highLightEle(driver, lblRepositoryOrSection, "Repository/Section Label", test);
		highLightEle(driver, btnAddItemrepositoryOrSection, "Add button", test);
		highLightEle(driver, btnCrossRepoOrSect, "Cross RepositorySection button.", test);
		highLightEle(driver, lblDeptVersionType, "Document Version Type Label.", test);
		highLightEle(driver, rdoNewBtn, "Version New Radio button.", test);
		highLightEle(driver, rdorevisionbtn, "Vesrion Revision Radio button.", test);
		highLightEle(driver, documentCorrectionRdoBtn, "Version Document Currection Radio button.", test);
		highLightEle(driver, lblExistingVersionDocAssociate, "lblExistingVersionDocAssociate", test);
		highLightEle(driver, valExistingVersionDocAssociate, "valExistingVersionDocAssociate.", test);
		highLightEle(driver, lblDocUniqueCode, "Document Unique Code Label.", test);
		highLightEle(driver, docUniqueCodeType, docUniqueCodeType.getText(), test);
// -----------------------------------------Document title----------------------------------------------------------------------------------------------------------
		highLightEle(driver, lblDocTitle, "Document Title Label.", test);
//		highLightEle(driver, txtFielddocumentTitle, "Document title textBox .", test);
		sendKeys(txtFielddocumentTitle, "Enter Document Title into the Document Title textbox.",
				testData.get("documentTitle"),
				"Entered Document Title should be displayed in the Document Title textbox.", "Document Title",
				"Document Title");
//		highLightEle(driver, btnPOPUPExiDocTitle, "Existing Document Titles button.", test);
		click2(btnPOPUPExiDocTitle, "Click on Existing Document Titles pop-up button.",
				"<div><b>*</b> 'Existing Document Titles' pop-up button should be clicked.</div>"
						+ "<div><b>*</b> 'Existing Document Titles List' window should be displayed.</div>",
				"'Existing Document Titles' Pop-up button.</div>"
						+ "<div><b>*</b> 'Existing Document Titles List' window is displayed.</div>",
				"Existing Document Titles Pop-up button");
		TimeUtil.mediumWait();
		highLightEle(driver, headindExistingDocumentTitle, headindExistingDocumentTitle.getText(), test);
//		highLightEle(driver, buttonSearchExiDocTitle, "Search button.", test);
		click2(buttonSearchExiDocTitle, "Click on Search This Page icon.",
				"<div><b>*</b> 'Search This Page 'icon should be clicked.</div>"
						+ "<div><b>*</b> Search This Page search textbox should be displayed.</div>",
				"'Search This Page' Icon.</div>"
						+ "<div><b>*</b> 'Search This Page' search textbox is displayed.</div>",
				"Search This Page icon");
		sendKeys(globalSearchArea, "Enter valid Document Title into the 'search This Page' textbox.",
				Constants.documentTitle2,
				"Entered Document Title should be displayed in the 'search This Page' textbox.", "Document Title",
				"Document Title");
		highLightEle(driver, buttonAdvSearchExiDocTitle, "Advance search button.", test);
		highLightEle(driver, buttonCrossExiDocTitle, "cross button.", test);
		highLightEle(driver, labelDocumentTypeExiDocTitle, "Document type.", test);
		highLightEle(driver, valuedocumentTypeExiDocTitle, "Value document type.", test);
		highLightEle(driver, labelDocumentTitleExiDocTitle, "documentTitle.", test);
//		highLightEle(driver, textBoxdoctitleExiDocTitle, "DocumentTitle textbox.", test);
		sendKeys(textBoxdoctitleExiDocTitle, "Enter valid Title into the 'Document Title' textbox.",
				Constants.documentTitle2, "Entered Document Title should be displayed in the 'Document Title' textbox.",
				"Document Title", "Document Title");
		highLightEle(driver, labelrecordlimitExiDocTitle, "Label record limit.", test);
		highLightEle(driver, valrecordlimitExiDocTitle, "Record limit textbox.", test);
		click2(applyButtonExiDocTitle, "Click on Apply button.",
				"<div><b>*</b> 'Apply button’ should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"'Apply button'.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(buttonCrossExiDocTitle, "Click on Close icon.", "<div><b>*</b> 'Close icon' should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"'Close icon'.</div>"
						+ "<div><b>*</b> Screen redirected to the Document Preparation Request Registration Initiation screen.</div>",
				"Close icon");
		TimeUtil.shortWait();
		highLightEle(driver, lbldocVersionNum, "Document Version Number Label.", test);
		highLightEle(driver, docPrepReqVerNum, docPrepReqVerNum.getText(), test);
		sendKeys(adcrRemarksReasons, "Enter 'reamrks' into textbox.", testData.get("remarks"),
				"Reamrks should be entered into and it should be displayed in a textbox.", "Reamrks",
				"Reamrks/reasons");

		click2(submitAtAssociateSubmission, "Click Main Document submit button.",
				"<div><b>*</b> Main document Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit Button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();

		click2(submitbtn, "Click Main Document at group submit button.",
				"<div><b>*</b> Main document group Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
				"Group Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Group Submit Button");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.",
				testData.get("documentUniqueCode"),
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, lblDocumentUniqCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
		highLightEle(driver, labelDocumentType, "Document Type Label", test);
		highLightEle(driver, valueDocumentType, valueDocumentType.getText(), test);
		highLightEle(driver, labelStage, "Stage Label", test);
		highLightEle(driver, valueStage, valueStage.getText(), test);
		highLightEle(driver, labelInchargeGroupUser, "Incharge Group-Users Label", test);
		highLightEle(driver, valueInchargeGroupUser, valueInchargeGroupUser.getText(), test);
		highLightEle(driver, labelStatus, "Status Label", test);
		highLightEle(driver, valueStatus, valueStatus.getText(), test);
		highLightEle(driver, labelDocumentUniqueCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Under Preparation Documents List screen is displayed.",
				"Doc. Unique Code");
		highLightEle(driver, labeldocumenpreparation, labeldocumenpreparation.getText(), test);
		highLightEle(driver, uniquecodeversionnumberlabels, uniquecodeversionnumberlabels.getText(), test);
		highLightEle(driver, lablevalues1, lablevalues1.getText(), test);
		highLightEle(driver, lablevalues2, lablevalues2.getText(), test);
		highLightEle(driver, lablevalues3, lablevalues3.getText(), test);
		highLightEle(driver, valAssociatedocument2, valAssociatedocument2.getText(), test);
		click4(valAssociatedocument2,
				"<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Under Preparation Initiation Unique Code");
		highLightEle(driver, headingMainPage, headingMainPage.getText(), test);
		highLightEle(driver, lbluniqCode, "Uniquecode Label", test);
		highLightEle(driver, valuniqcode, valuniqcode.getText(), test);
		highLightEle(driver, lblDocTitle3, "Document Title Label", test);
		highLightEle(driver, valDocTitle, valDocTitle.getText(), test);

		sendKeys(inputField_RevisionChangeDetails, "Enter 'Revision-Change Details' into the textbox.",
				testData.get("revisionChangeDetails"),
				"Entered 'Revision-Change Details' should be displayed in the 'Revision-Change Details' textbox.",
				"Document Title", "Document Title");
		highLightEle(driver, lblDistDep, "Department Label", test);
		highLightEle(driver, valDist2, valDist2.getText(), test);
//		highLightEle(driver, lblDeptName, "Department Name Label", test);
//		highLightEle(driver, valDeptName, valDeptName.getText(), test);
//		highLightEle(driver, lblNoOfCopies, "No Of Copies Label", test);
//		highLightEle(driver, valNoOfCopies, valNoOfCopies.getText(), test);
//		JavascriptExecutor js3 = (JavascriptExecutor) driver;
//		js3.executeScript("arguments[0].scrollIntoView();", lblMargins);
//		highLightEle(driver, lblAllowToViewAssociate, "AllowToViewAssociate Label", test);
//		highLightEle(driver, valAllowToViewAssociate1, valAllowToViewAssociate1.getText(), test);
		scrollToViewElement(lblTop);
		highLightEle(driver, lblMargins, "Margins Label", test);
		highLightEle(driver, lblTop, "Top Lable", test);
		highLightEle(driver, valTop, valTop.getText(), test);
		highLightEle(driver, lblBottom, "Bottom Label", test);
		highLightEle(driver, valBottom, valBottom.getText(), test);
		highLightEle(driver, lblLeft, "Left Label", test);
		scrollToViewElement(valLeft);
		highLightEle(driver, valLeft, valLeft.getText(), test);
		highLightEle(driver, lblRight, "Right Label", test);
		highLightEle(driver, valRight, valRight.getText(), test);
		highLightEle(driver, lblHeadFromTop, "Head From Top Label", test);
		highLightEle(driver, valHeadFromTop, valHeadFromTop.getText(), test);
		highLightEle(driver, lblfooterFromBottom, "Footer From Bottom Label", test);
		scrollToViewElement(valFooterFromBottom);
		highLightEle(driver, valFooterFromBottom, valFooterFromBottom.getText(), test);
		highLightEle(driver, lblPageSize, "Page Size Label", test);
		highLightEle(driver, valPazeSize, valPazeSize.getText(), test);
		highLightEle(driver, lblFormat, "Formate Label", test);
		scrollToViewElement(valFormat);
		highLightEle(driver, valFormat, valFormat.getText(), test);

		click(valFormat, "View button For Format");
		TimeUtil.mediumWait();
		click(btnCrossFormat, "Cross button At Format");
		highLightEle(driver, lblWorkFlow, "Workflow Label", test);
		highLightEle(driver, valWorkFlowAssociate, valWorkFlowAssociate.getText(), test);
		scrollToViewElement(lblChngUpldExtrnlDoc);
		highLightEle(driver, lblChngUpldExtrnlDoc, "Change Upload External Document Label", test);
		highLightEle(driver, rdoYes, "Yes Radio button", test);
		highLightEle(driver, rdoNo, "No Radio button", test);
		click4(rdoYes, "<div><b>*</b> External Document chhoise file filed should be displayed.</div>",
				"<div><b>*</b> External Document chhoise file filed is displayed.</div>",
				"Change Uploaded External Document Yes Radio button");
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		// upload external and source document
		scrollToViewElement(selectExternalDocumentfile);
//		waitForElementVisibile(lblExternalDocument);
//		highLightElement(driver, lblExternalDocument, "lblExternalDocument", test);
		click3(selectExternalDocumentfile, "select External Document file from local system",
				"select External Document file from local system", "select External Document file from local system",
				"External Document");// upload PDF external document.
		// document
		TimeUtil.mediumWait();
		Runtime.getRuntime().exec(ConfigsReader.getPropValue("PDFUpload100MB"));
		
		TimeUtil.mediumWait();
		highLightElement(driver, lblSourceDocument, "lblSourceDocument", test);
		highLightElement(driver, selectSourceDocumentfile, "selectSourceDocumentfile", test);
		click3(selectSourceDocumentfile, "select Source Document file from local system",
				"select Source Document file from local system", "select Source Document file from local system",
				"Source Document");
		// document
		TimeUtil.mediumWait();
		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload100MB"));
		TimeUtil.mediumWait();
		highLightEle(driver, lblPrevVerDoc, "Previous Version Document", test);
		highLightEle(driver, viewHyperLink, "View Hyperlink", test);
		highLightEle(driver, viewHyperLink, "Existing Document View Hyperlink", test);
		scrollToViewElement(viewHyperLink);
		click4(viewHyperLink, "<div><b>*</b> Previous Version Document preview should be displayed.</div>",
				"<div><b>*</b> Previous Version Document preview is displayed.</div>",
				"Previous Version Document 'View' hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper Link MainDocument Preview Approval Audit",
				test);
		click4(hyperLinkMainDocPreviewApprovalAudit,
				"<div><b>*</b> Asscoiate Document Preview should be displayed.</div>",
				"<div><b>*</b> Associate Document Preview is displayed.</div>", "Associate Document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();

		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		highLightEle(driver, btnCancelPrevVersDoc, "Cancel Previous Version Document", test);
		click4(btnCancelPrevVersDoc,
				"<div><b>*</b> Preview should be closed.</div><div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Preview is closed.</div><div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Previous Version Document Preview close(X) button");

//		jsClick(btnCancelPrevVersDoc, "cancel button in previous version document");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		scrollToViewElement(Btn_Preview);
		click3(Btn_Preview, "Preview button", "Preview button", "Preview button", "Preview button");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue(), CommonStrings.ClosePreviewButton_Str.getValue(),
				CommonStrings.ClosePreviewButton_Str.getValue());
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		click4(btnSubmitMainDocument1, "<div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"<div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		click4(btnSubmitMain, "<div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"<div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.longwait();
		TimeUtil.longwait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

	}

}
