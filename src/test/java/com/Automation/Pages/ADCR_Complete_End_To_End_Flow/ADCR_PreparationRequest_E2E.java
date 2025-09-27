package com.Automation.Pages.ADCR_Complete_End_To_End_Flow;

import java.util.HashMap;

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

public class ADCR_PreparationRequest_E2E extends ActionEngine {
	public static String associateUniqueCode;
	public static String initMainDocUniqueCode = "";

	String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor
		return initMainDocUniqueCode;
	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator
		initMainDocUniqueCode = mainDocUniqueCode;
//				System.out.println("=="+docTitleText);
	}

	ESign esign = PageFactory.initElements(driver, ESign.class);
	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[2]")
	WebElement getDocument_titleValue;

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

	@FindBy(id = "CCnumber")
	WebElement changecontroltextbox;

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
	
	@FindBy(xpath = "//label[text()='Existing Document']/parent::div/div/child::a")
	WebElement Existingdocumenthyperlink;

	@FindBy(xpath = "/html/body/form/div[1]/div/div/div[1]/span")
	WebElement Viewedit_closebutton;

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

	@FindBy(id = "Preparation_ECReadWriteDesc']")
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

	// value format
	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement valFormatAuditTrails;

	// label external document
	@FindBy(xpath = "//label[contains(text(),'External Document')]")
	WebElement lblExternalDocAuditTrails;

	// value external document
	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a")
	WebElement valExternalDocAuditTrails;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[3]/div[1]/div[1]/div[1]/span[1]")
	WebElement btnCloseExternalDocAuditTrails;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/parent::tr/parent::thead/following-sibling::tbody/tr[1]/td/a")
	WebElement mainDocHyperLink;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement btnCloseAudit;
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

	@FindBy(xpath = "//input[@id='Preparation_ExternalFile']")
	WebElement fileInputExistingDocument;
	@FindBy(xpath = "//input[@id= 'Preparation_SourceDocFile']")
	WebElement fileInputSourceDocument;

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

	@FindBy(xpath = "//button[@id='DPTAlertOkBtn1']")
	WebElement reviewerOKButtonPopUp;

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

	// Add Hyper Link
	@FindBy(id = "btnModal_Preparation_Remarks")
	WebElement linkAdd;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "Preparation_RemarksbtnClientSearch")
	WebElement btnSearchIcon;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement rdoReIntiated;

	// Remarks ADD button
	@FindBy(id = "Preparation_Remarks_selectBtn")
	WebElement btnAddRemarks;

	@FindBy(id = "Preparation_Remarks")
	WebElement textAreaRemarks;

	// cross button in remarks
	@FindBy(id = "Preparation_Remarks_CloseBtn")
	WebElement btnClose;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement lblResonsOrRemarksStandReasonsOrRemarks;

	@FindBy(xpath = "//div[@id='SourceDocDiv']/following-sibling::div/descendant::th[contains(text(),'Work Items List')]")
	WebElement Workiteamtype;

	@FindBy(id = "Preparation_PreWorkItemTaskList_0__Selected")
	WebElement Trainingtask_Checkbox;

	// =====Preparation Audit Trails==========
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docPreparationAuditTrails;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0106")
	WebElement docPreparationSubMenu;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[text()='Document Unique Code']")
	WebElement label_DocumentUniquecode;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[text()='Doc. Unique Code']")
	WebElement labelAudit_DocumentUniquecode;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[text()='Document Title']")
	WebElement label_Documenttitle;

	@FindBy(xpath = "//label[@id='RepDomainNameLbl']")
	WebElement label_DepartmentName;

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span")
	WebElement hyperlink_Format;

	@FindBy(xpath = "//span[@id='FormatPreviewCloseBtn']")
	WebElement format_CloseIcon;

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span")
	WebElement hyperlink_View;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement value_MaindocUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr[3]/child::td[1]")
	WebElement value_AssociatedocUniqueCode_ADCR;

	@FindBy(xpath = "//thead[@id='Pretblhd']/following-sibling::tbody/child::tr[2]/td[1]")
	WebElement lbl_AssociateDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;

	public void associateDocumentchangeRequestPreparationRequest(HashMap<String, String> testData,
			String TrainingTaskReq) throws Throwable {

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
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.shortWait();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();

		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		click4(revisionhyperlink,
				"<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Partial Revision Revision hyperlink");
		// Selecting Annexure document
		TimeUtil.shortWait();
// -----------------------------------------Document title----------------------------------------------------------------------------------------------------------
		sendKeys(txtFielddocumentTitle, "Enter Document Title into the Document Title textbox.",
				testData.get("documentTitle"),
				"Entered Document Title should be displayed in the Document Title textbox.", "Document Title",
				"Document Title");
		click2(btnPOPUPExiDocTitle, "Click on Existing Document Titles pop-up button.",
				"<div><b>*</b> 'Existing Document Titles' pop-up button should be clicked.</div>"
						+ "<div><b>*</b> 'Existing Document Titles List' window should be displayed.</div>",
				"'Existing Document Titles' Pop-up button.</div>"
						+ "<div><b>*</b> 'Existing Document Titles List' window is displayed.</div>",
				"Existing Document Titles Pop-up button");
		TimeUtil.mediumWait();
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
		sendKeys(textBoxdoctitleExiDocTitle, "Enter valid Title into the 'Document Title' textbox.",
				Constants.documentTitle2, "Entered Document Title should be displayed in the 'Document Title' textbox.",
				"Document Title", "Document Title");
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
		sendKeys(changecontroltextbox, "Enter 'reamrks' into textbox.", testData.get("ChangeControlNum"),
				"Reamrks should be entered into and it should be displayed in a textbox.", "Reamrks",
				"changecontrolnumber");
		click2(submitAtAssociateSubmission, "Click Main Document submit button.",
				"<div><b>*</b> Main document Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit Button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation Request Registration Initiation Screen should be displayed.",
				"<div><b>*</b> Document Preparation Request Registration Initiation Screen is displayed.");

		TimeUtil.shortWait();
		TimeUtil.shortWait();

		click2(submitbtn, "Click Main Document at group submit button.",
				"<div><b>*</b> Main document group Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
				"Group Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Group Submit Button");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Under Preparation Documents List screen is displayed.",
				"Doc. Unique Code");
		associateUniqueCode = valAssociatedocument2.getText();
		click4(valAssociatedocument2,
				"<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Under Preparation Initiation Unique Code");

		TimeUtil.shortWait();
		scrollToViewElement(lblTop);
		scrollToViewElement(valLeft);
		scrollToViewElement(valFooterFromBottom);
		scrollToViewElement(valFormat);
		click(valFormat, "View button For Format");
		TimeUtil.mediumWait();
		click(btnCrossFormat, "Cross button At Format");
		scrollToViewElement(lblChngUpldExtrnlDoc);
		click4(rdoYes, "<div><b>*</b> External Document chhoise file filed should be displayed.</div>",
				"<div><b>*</b> External Document chhoise file filed is displayed.</div>",
				"Change Uploaded External Document Yes Radio button");
		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(fileInputExistingDocument, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		TimeUtil.mediumWait();
		FileUploadWithSendKeys(fileInputSourceDocument, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();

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

		click4(btnCancelPrevVersDoc,
				"<div><b>*</b> Preview should be closed.</div><div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Preview is closed.</div><div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Previous Version Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		checkIsElemetPresent(Workiteamtype);
		if (isElemetPresent) {
			boolean tariningTask = Trainingtask_Checkbox.isSelected();
			if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_YES)) {

				click2(Btn_Preview, "Click on Preview button.",
						"<div><b>*</b> Preview button should be clicked.</div>"
								+ "<div><b>*</b> Document preview should be displayed.",
						"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			} else {
				if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_NO)) {
					click2(Trainingtask_Checkbox, "Click on 'Iteam Description Select' check box button.",
							"<div><b>*</b> Iteam Description Select checkbox should be Unselected.</div>"
									+ "<div><b>*</b> Checkbox is Unselected.",
							"Iteam Description Select checkbox.", "Iteam Description Select checkbox");
					click2(Btn_Preview, "Click on Preview button.",
							"<div><b>*</b> Preview button should be clicked.</div>"
									+ "<div><b>*</b> Document preview should be displayed.",
							"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
				}
			}
		} else {
			click2(Btn_Preview, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		}
		scrollToViewElement(Btn_Preview);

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

		try {
			if (reviewerOKButtonPopUp.isDisplayed()) {
				click2(reviewerOKButtonPopUp, "Reviewer OK Button Pop-Up.",
						"<div><b>*</b> Reviewer OK Button Pop-Up should be clicked."
								+ "<div><b>*</b> Esign window should be displayed.",
						"Reviewer OK Button Pop-Up.", "Reviewer OK Button Pop-Up.");
			}
		} catch (Exception e) {
			System.out.println("No Alert Is displayed");
		}
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen is displayed.");
		TimeUtil.longwait();
		click4(btnSubmitMain, "<div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"<div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.longwait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"), "<div><b>*</b> Document Preparation"
				+ " Group Submission Initiated Unique Code:{Unique Code} should be displayed as confirmation message.",
				"<div><b>*</b> Document Preparation"
						+ " Group Submission Initiated Unique Code:{Unique Code} is displayed as confirmation message.");

		TimeUtil.longwait();
		saveUniqueCode(driver, txtConfirmationEsignText);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		click2(btnDonePopUp, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b>  Document Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks is displayed.</div>", "Done button");

	}

	public void associateDocumentPreparationReinitiation(String TrainingTaskReq) throws Throwable {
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
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", mainDocUniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Under Preparation Documents List screen is displayed.",
				"Doc. Unique Code");
		TimeUtil.mediumWait();
		click4(valAssociatedocument2,
				"<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Under Preparation Initiation Unique Code");		
		TimeUtil.shortWait();
		scrollToViewElement(Existingdocumenthyperlink);
		click4(Existingdocumenthyperlink,
				"<div><b>*</b> Existing Document hyperlink should be clicked.</div><div><b>*</b> Existing document preview should be displayed.</div>",
				"<div><b>*</b> Existing Document hyperlink is clicked.</div><div><b>*</b> Existing document preview is displayed.</div></div>",
				"Existingdocumenthyperlink");
		TimeUtil.mediumWait();
		click4(Viewedit_closebutton,
				"<div><b>*</b> Preview Close icon should be clicked.</div><div><b>*</b> Document Preparation Registration Re-initiation screen should be displayed.</div>",
				"<div><b>*</b> Preview Close icon is clicked.</div><div><b>*</b> Document Preparation Registration Re-initiation screen is displayed.</div>",
				"Preview Close Icon.");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(lblTop);
		scrollToViewElement(valLeft);
		scrollToViewElement(valFooterFromBottom);
		scrollToViewElement(valFormat);
		click(valFormat, "View button For Format");
		TimeUtil.mediumWait();
		click(btnCrossFormat, "Cross button At Format");
		scrollToViewElement(lblChngUpldExtrnlDoc);
		click4(rdoYes, "<div><b>*</b> External Document chhoise file filed should be displayed.</div>",
				"<div><b>*</b> External Document chhoise file filed is displayed.</div>",
				"Change Uploaded External Document Yes Radio button");
		scrollToViewElement(selectExternalDocumentfile);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(fileInputExistingDocument, ConfigsReader.getPropValue("PDFUpload10Pages"));
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(fileInputSourceDocument, ConfigsReader.getPropValue("WordUpload400KB"));
		scrollToViewElement(viewHyperLink);
		click4(viewHyperLink, "<div><b>*</b> Previous Version Document preview should be displayed.</div>",
				"<div><b>*</b> Previous Version Document preview is displayed.</div>",
				"Previous Version Document 'View' hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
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
		click4(btnCancelPrevVersDoc,
				"<div><b>*</b> Preview should be closed.</div><div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Preview is closed.</div><div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Previous Version Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
//		click2(linkAdd, "Click on +Add hyperlink.",
//				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
//
//				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
//				"+Add hyperlink");
//		TimeUtil.mediumWait();
//		click2(btnSearchIcon, "Click on Search This Page icon.",
//
//				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//				"Search This Page icon");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		if (txtSearchBox.isDisplayed()) {
//			TimeUtil.mediumWait();
//			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
//					CommonStrings.reinitiation.getValue(),
//
//					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
//
//					"Remarks/Reasons", "Remarks/Reasons");
//		} else {
//			TimeUtil.mediumWait();
//			click2(btnSearchIcon, "Click on Search This Page icon.",
//
//					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//					"Search This Page icon");
//			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
//					CommonStrings.reinitiation.getValue(),
//
//					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
//
//					"Remarks/Reasons", "Remarks/Reasons");
//		}
//		TimeUtil.mediumWait();
//		click2(rdoReIntiated, "Click on Re-Initiated Radio button.",
//				"<div><b>*</b> Re-Initiated Radio button should be clicked.</div>"
//						+ "<div><b>*</b> Add button should be enabled.",
//				"Re-Initiated Radio button.</div>" + "<div><b>*</b> Add button is enabled.",
//				"Re-Initiated Radio button");
//		TimeUtil.mediumWait();
//		click2(btnAddRemarks, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
//				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
//				+ "<div><b>*</b> Document Preparation Registration Re-initiation screen should be displayed.</div>"
//				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
//				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
//						+ "<div><b>*</b> Document Preparation Registration Re-initiation screen is displayed.</div>"
//						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
//				"Add button");

		TimeUtil.mediumWait();
//		scrollToViewElement(viewHyperLink);
//		click4(viewHyperLink, "<div><b>*</b> Previous Version Document preview should be displayed.</div>",
//				"<div><b>*</b> Previous Version Document preview is displayed.</div>",
//				"Previous Version Document 'View' hyperlink");
//		TimeUtil.longwait();
//		TimeUtil.longwait();
//		TimeUtil.longwait();
//		TimeUtil.mediumWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		click4(hyperLinkMainDocPreviewApprovalAudit,
//				"<div><b>*</b> Asscoiate Document Preview should be displayed.</div>",
//				"<div><b>*</b> Associate Document Preview is displayed.</div>", "Associate Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.mediumWait();
//		TimeUtil.shortWait();
//
//		driver.switchTo().parentFrame();
//		TimeUtil.shortWait();
//		click4(btnCancelPrevVersDoc,
//				"<div><b>*</b> Preview should be closed.</div><div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
//				"<div><b>*</b> Preview is closed.</div><div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
//				"Previous Version Document Preview close(X) button");
//
////		jsClick(btnCancelPrevVersDoc, "cancel button in previous version document");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.shortWait();

		sendKeys(textAreaRemarks, "Enter valid data into the ‘Remarks’ textbox.", CommonStrings.reinitiation.getValue(),

				"<div><b>*</b> Entered data should be displayed in the 'Remarks' textbox.</div>",

				"Remarks/Reasons", "Remarks/Reasons");
		TimeUtil.shortWait();
		scrollToViewElement(Btn_Preview);
		checkIsElemetPresent(Workiteamtype);
		if (isElemetPresent) {
			boolean tariningTask = Trainingtask_Checkbox.isSelected();
			if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_YES)) {
				click2(Btn_Preview, "Click on Preview button.",
						"<div><b>*</b> Preview button should be clicked.</div>"
								+ "<div><b>*</b> Document preview should be displayed.",
						"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			} else {
				if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_NO)) {
					click2(Trainingtask_Checkbox, "Click on 'Iteam Description Select' check box button.",
							"<div><b>*</b> Iteam Description Select checkbox should be Unselected.</div>"
									+ "<div><b>*</b> Checkbox is Unselected.",
							"Iteam Description Select checkbox.", "Iteam Description Select checkbox");

					click2(Btn_Preview, "Click on Preview button.",
							"<div><b>*</b> Preview button should be clicked.</div>"
									+ "<div><b>*</b> Document preview should be displayed.",
							"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");

				}
			}
		} else {

			click2(Btn_Preview, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		}
		click2(Btn_Preview, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.</div>",
				"Preview button." + "<div><b>*</b> Document preview is displayed.</div>", "Preview button");
		TimeUtil.mediumWait();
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
		click4(btnSubmitMainDocument1, "<div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"<div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();

		try {
			if (reviewerOKButtonPopUp.isDisplayed()) {
				click2(reviewerOKButtonPopUp, "Reviewer OK Button Pop-Up.",
						"<div><b>*</b> Reviewer OK Button Pop-Up should be clicked."
								+ "<div><b>*</b> Esign window should be displayed.",
						"Reviewer OK Button Pop-Up.", "Reviewer OK Button Pop-Up.");
			}

		}

		catch (Exception e) {
			System.out.println("Alert is not displayed");
		}

		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen is displayed.");

		TimeUtil.longwait();
		click4(btnSubmitMain, "<div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"<div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.longwait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"), "<div><b>*</b> Document Preparation"
				+ " Group Submission Initiated Unique Code:{Unique Code} should be displayed as confirmation message.",
				"<div><b>*</b> Document Preparation"
						+ " Group Submission Initiated Unique Code:{Unique Code} is displayed as confirmation message.");
		saveUniqueCode(driver, txtConfirmationEsignText);
		TimeUtil.longwait();
		click2(btnDonePopUp, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b>  Document Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks is displayed.</div>", "Done button");
	}

	public void preparation_AuditTrails_ADCR() {
		TimeUtil.mediumWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon.", test);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager Menu");
		click2(docPreparationAuditTrails, "Click on Audit Trails Menu.",
				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request Menu should be displayed.",
				"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request Menu is displayed.",
				"Audit Trails Menu");
		click2(docPreparationSubMenu, "Click on Document Preparation menu under Audit Trails menu.",
				"<div><b>*</b> Document Preparation menu should be clicked.</div> "
						+ "<div><b>*</b> Document Preparation Document List screen should be displayed.</div>",
				"Document Preparation menu."
						+ "<div><b>*</b> Document Preparation Document List Audit screen is displayed.</div>",
				"Document Preparation menu");
		switchToBodyFrame(driver);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(labelAudit_DocumentUniquecode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocAT, "Click on Unique Code.",
				"<div><b>*</b> Unique code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be displayed.</div>",
				"Unique Code of the document."
						+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed.</div>",
				"Unique Code");
		TimeUtil.mediumWait();

		// ===========Associate Document======================//

		click2(value_AssociatedocUniqueCode_ADCR, "Click on Unique Code.",
				"<div><b>*</b> Unique code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation - Audit Trails screen should be displayed along with all the details.</div>",
				"Unique Code of the document."
						+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed along with all the details.</div>",
				"Unique Code value");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		scrollToViewElement(valFormatAuditTrails);
		click2(valFormatApproval, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
				"Close icon." + "<div><b>*</b> Format Preview window is closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
				"Close icon");
		driver.switchTo().frame(0);
		TimeUtil.mediumWait();
		click2(valExternalDocAuditTrails, "Click on External Document View hyperlink.",
				"<div><b>*</b> External Document View hyperlink should be clicked.</div><div><b>*</b> Document preview should be displayed.</div>",
				"External Document View hyperlink.</div><div><b>*</b> Document preview is displayed.</div>",
				"External Document View hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click2(mainDocHyperLink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document preview should be displayed.</div>",
				"Associate Document hyperlink.</div><div><b>*</b> Associate Document preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
				"Preview close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		scrollToViewElement(btnCloseAudit);
		click2(btnCloseAudit, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to Document Preparation Audit Trails screen.</div>",
				"Close icon."
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
				"Close icon");
//		scrollToViewElement(ApprovalCompletedValue);
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

	}

}
