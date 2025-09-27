package com.Automation.Pages.Preview_100MB_Uploaded_Parent_Reference_Documents_Different_Stages_320V;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class DocumentPreparationRegistration_Approval_320V extends ActionEngine {

	public static String initAssDocUniqueCode2;

	public static void setMainDocUniqueCode(String assDocUniqueCode2) {// Mutator

		initAssDocUniqueCode2 = assDocUniqueCode2;

	}

	public static String getMainDocUniqueCode2() {// Accessor

		return initAssDocUniqueCode2;

	}

	public static String AssociatedocUniquecode = "";

	public static String getUniqueCode() {
		return AssociatedocUniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		AssociatedocUniquecode = uniquecode;
	}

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

	@FindBy(xpath = "//table[@id='PrevDocListTab']/thead/child::tr[1]")
	WebElement previousvesrionlabel;

	@FindBy(xpath = "//table[@id='PrevDocListTab']/thead/child::tr[2]")
	WebElement Doctypeucodelabel;

	@FindBy(xpath = "//table[@id='PrevDocListTab']/tbody")
	WebElement Doctypeucodevalue;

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

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnSearch;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnClientSearch;

	@FindBy(id = "//div[@id='RepListTab_filter']/child::label/child::input")
	WebElement textboxClientSearch;

	@FindBy(id = "//div[@id='RepListTab_filter']/child::label/child::input")
	WebElement textboxparentClientSearch;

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
	@FindBy(xpath = "//button[text()='CANCEL' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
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
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	// Doc.unique code label
	@FindBy(xpath = "//th[text()='Doc. Unique Code']")
	WebElement lblDocumentUniqCode;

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

	// doc title label
	@FindBy(xpath = "//th[text()='Doc. Title']")
	WebElement lblDocTitle1;

	// doc type label
	@FindBy(xpath = "//th[text()='Doc Type']")
	WebElement lblDocType1;

	// stage label
	@FindBy(xpath = "//th[text()='Stage']")
	WebElement lblStage;

	// incharge group/person label
	@FindBy(xpath = "//th[text()='Incharge Group/User']")
	WebElement lblInchargeGrpOrPer;

	// Status label
	@FindBy(xpath = "//th[text()='Status']")
	WebElement lblStatus;
	// ----------------------------------------------------------------------------
	// MainHeading
	@FindBy(xpath = "//span[text()=' Document Preparation ']")
	WebElement titleHeading;

	// sub heading
	@FindBy(xpath = "//span[text()='Under Preparation Documents List']")
	WebElement subHeading;

	@FindBy(xpath = "//th[text()='Unique Code']")
	WebElement lblUniqCode;

	@FindBy(xpath = "//th[text()='Version Number']")
	WebElement lblVersionNum;

	@FindBy(xpath = "//th[text()='Document Title']")
	WebElement lblDocTitle2;

	@FindBy(xpath = "//th[text()='Document Type']")
	WebElement lblDocType2;

	@FindBy(xpath = "//th[text()='Version Type']")
	WebElement lblVersionType;

	@FindBy(xpath = "//th[text()='Target Date']")
	WebElement lblTargetDate;

	@FindBy(xpath = "//th[text()='Draft Preparation']")
	WebElement lblDraftPrep;

	@FindBy(xpath = "//th[text()='Complete Audit Trails']")
	WebElement lblCompltAuditTrails;

	@FindBy(xpath = "//th[text()='Preparation Status']")
	WebElement lblPrpStatus;

	@FindBy(xpath = "//span[text()=' Document Preparation ']/../..")
	WebElement headingMainPage;

	@FindBy(xpath = "//label[text()='Unique Code']")
	WebElement lbluniqCode;

	@FindBy(id = "Preparation_ECReadWriteCode")
	WebElement valuniqcode;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lblDocTitle;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::input")
	WebElement valDocTitle;

	@FindBy(xpath = "//label[text()='Change Control Number']")
	WebElement lblChangeCntrlNum;

	@FindBy(xpath = "//label[text()='Change Control Number']/following-sibling::input")
	WebElement valChangeCntrlNum;
// ..........................// Reference Documents //.............................
	@FindBy(id = "btnModal_Preparation_RefDoc")
	WebElement addIteamReferenceDocument;

	@FindBy(xpath = "//span[text()='Reference Document(s)']")
	WebElement labelReferenceDocument;

	@FindBy(id = "Preparation_RefDocNoRefTxt")
	WebElement numberofReferenceDocumentstextbox;

	@FindBy(xpath = "//table[@id='Preparation_RefDoc_RefTable']/child::tr[1]")
	WebElement labelDocument1;

	@FindBy(xpath = "//table[@id='Preparation_RefDoc_RefTable']/child::tr[2]/child::td[1]")
	WebElement labelselectdocument;

	@FindBy(id = "Preparation_RefDocrefpop0")
	WebElement selectDocumentAddIteam;

	@FindBy(id = "Preparation_ParentRefDocrefpop0")
	WebElement selectparentDocumentAddIteam;

	@FindBy(xpath = "(//span[text()='Document Repository List '])[1]")
	WebElement labelDocuemntRepositoryList;

	@FindBy(xpath = "//div[@id='Preparation_ParentRefDocRepPopUp']/descendant::span/child::span[text()='Document Repository List ']")
	WebElement labelparentDocuemntRepositoryList;

	@FindBy(id = "Preparation_RefDocRepPopUpbtnClientSearch")
	WebElement iconClientSearch;

	@FindBy(id = "Preparation_ParentRefDocRepPopUpbtnClientSearch")
	WebElement iconparentClientSearch;

	@FindBy(id = "Preparation_RefDocRepPopUpbtnAdvSearch")
	WebElement iconAdvancedSearch;

	@FindBy(id = "Preparation_ParentRefDocRepPopUpbtnAdvSearch")
	WebElement iconparentAdvancedSearch;

	@FindBy(xpath = "//span[@id='select2-Preparation_RefDocRepPopUp_selectDdl-container']")
	WebElement dropdownSearchBy;

	@FindBy(xpath = "//span[@id='select2-Preparation_ParentRefDocRepPopUp_selectDdl-container']")
	WebElement dropdownparentSearchBy;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdownDocumentRepositoryID;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement dropdownTitle;

	@FindBy(id = "Preparation_RefDocRepPopUp_FindTxt")
	WebElement findtextbox;

	@FindBy(id = "Preparation_ParentRefDocRepPopUp_FindTxt")
	WebElement parentfindtextbox;

	@FindBy(id = "Preparation_RefDocDocRefPopUp_FindTxt")
	WebElement doc_findtextbox;

	@FindBy(id = "Preparation_ParentRefDocDocRefPopUp_FindTxt")
	WebElement doc_parentfindtextbox;

	@FindBy(id = "Preparation_RefDocRepPopUp_DisplayBtn")
	WebElement buttonApply;

	@FindBy(id = "Preparation_ParentRefDocRepPopUp_DisplayBtn")
	WebElement buttonApplyparent;

	@FindBy(xpath = "//input[@id='DocRefRad_1']/following-sibling::a")
	WebElement uniquecode_hyperlink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/parent::tr/parent::thead/following-sibling::tbody/tr[1]/td/a")
	WebElement mainDocHyperLink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/parent::tr/parent::thead/following-sibling::tbody/tr[2]/td[1]/a")
	WebElement parentreferenceDocHyperLink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/parent::tr/parent::thead/following-sibling::tbody/tr[3]/td[1]/a")
	WebElement referenceDocHyperLink;

	@FindBy(xpath = "//div[@style='height:520px']/parent::div/div/span")
	WebElement previewCloseicon;

	@FindBy(id = "Preparation_RefDocDocRefPopUp_DisplayBtn")
	WebElement doc_buttonApply;

	@FindBy(id = "Preparation_ParentRefDocDocRefPopUp_DisplayBtn")
	WebElement doc_parentbuttonApply;

	@FindBy(xpath = "//a[@id='Rep_1 callmodal']")
	WebElement valueDocumentRepositoryId;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody")
	WebElement labelsSectionslist;

	@FindBy(xpath = "//a[@id='Sec_1 callmodal']")
	WebElement valueSectionsid;

	@FindBy(id = "Preparation_RefDocDocTypePopUpbtnClientSearch")
	WebElement documenttypelistclienticon;

	@FindBy(id = "Preparation_ParentRefDocDocTypePopUpbtnClientSearch")
	WebElement documenttypeparentlistclienticon;

	@FindBy(id = "//div[@id='DocTypeListTab_filter']/child::label/child::input")
	WebElement documenttypelistclienttextbox;

	@FindBy(id = "//div[@id='DocTypeListTab_filter']/child::label/child::input")
	WebElement documenttypeparentlistclienttextbox;

	@FindBy(xpath = "//table[@id='DocTypeListTab']/child::tbody")
	WebElement valuedocumenttypelist;

	@FindBy(xpath = "//a[@id='DocType_1 callmodal']")
	WebElement documenttypelistvalue;
	
	@FindBy(xpath = "//a[text()='Main DocumentType_S']")
	WebElement valuedocumenttypelistvalue;
	
	@FindBy(id = "Preparation_RefDocDocRefPopUpbtnClientSearch")
	WebElement documentslistClientsearchhicon;

	@FindBy(id = "Preparation_ParentRefDocDocRefPopUpbtnClientSearch")
	WebElement documentslistparentClientsearchhicon;

	@FindBy(xpath = "//div[@id='DocRefListTab_filter']/child::label/child::input")
	WebElement documentslistClientsearchhtextbox;

	@FindBy(id = "Preparation_RefDocDocRefPopUpbtnAdvSearch")
	WebElement documentslistAdvancedSeachIcon;

	@FindBy(id = "Preparation_ParentRefDocDocRefPopUpbtnAdvSearch")
	WebElement documentslistparentAdvancedSeachIcon;

	@FindBy(xpath = "//span[@id='select2-Preparation_RefDocDocRefPopUp_selectDdl-container']")
	WebElement documentslistSearchBydropdown;

	@FindBy(xpath = "//span[@id='select2-Preparation_ParentRefDocDocRefPopUp_selectDdl-container']")
	WebElement documentslistparentSearchBydropdown;

	@FindBy(xpath = "//ul[@id='select2-Preparation_RefDocDocRefPopUp_selectDdl-results']/child::li[text()='Unique Code']")
	WebElement documentslistSearchBydropdownUniquecode;

	@FindBy(xpath = "//ul[@id='select2-Preparation_ParentRefDocDocRefPopUp_selectDdl-results']/child::li[text()='Unique Code']")
	WebElement documentslistParentSearchBydropdownUniquecode;

	@FindBy(xpath = "//ul[@id='select2-Preparation_RefDocDocRefPopUp_selectDdl-results']/child::li[text()='Document Title']")
	WebElement documentslistSearchBydropdownDocumentTitle;

	@FindBy(xpath = "//ul[@id='select2-Preparation_ParentRefDocDocRefPopUp_selectDdl-results']/child::li[text()='Document Title']")
	WebElement documentslistparentSearchBydropdownDocumentTitle;

	// label Distribution - Departments
	@FindBy(xpath = "//label[text()='Distribution - Departments']")
	WebElement lblDistDep;

	// value Distribution - Departments
	@FindBy(xpath = "//button[@id='btnModal_Preparation_SelRepDom']")
	WebElement valDistDep;
	//
	@FindBy(xpath = "//div[@id='Preparation_SelRepDomCodeDiv']")
	WebElement valDist2;

	@FindBy(xpath = "//table[@id='DocRefListTab']/tbody/child::tr/child::td/child::input")
	WebElement documentslist_UniqueCode;

	@FindBy(id = "Preparation_RefDocDocRefPopUp_selectBtn")
	WebElement documentslist_UniqueCodeAddbutton;

	@FindBy(id = "Preparation_ParentRefDocDocRefPopUp_selectBtn")
	WebElement documentslist_parentUniqueCodeAddbutton;

	@FindBy(id = "Preparation_RefDoc_selectBtn")
	WebElement referecedocumentslist_UniqueCodeAddbutton;

	@FindBy(id = "Preparation_ParentRefDoc_selectBtn")
	WebElement parentdocumentslist_UniqueCodeAddbutton;

	@FindBy(id = "btnModal_Preparation_ParentRefDoc")
	WebElement parent_Addbutton;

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

	@FindBy(xpath = "//div[@id='multipopupfilter2_filter']/child::label/child::input")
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

	@FindBy(xpath = "//label[text()=' Department Type ']")
	WebElement lblDeptType;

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
	// ***********************************************************************************************************************************************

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

	@FindBy(xpath = "//div[@id='Preparation_Workflowquick-search-div']/descendant::input")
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

	@FindBy(xpath = "//button[@id='btnModal_Preparation_UserList0']")
	WebElement add_ItemSingle_User;

	@FindBy(xpath = "(//span[text()='User List'])[1]")
	WebElement lblUserListHeadingSingleUser;

	@FindBy(xpath = "//span[@id='Preparation_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserList;

	@FindBy(xpath = "//div[@id='Preparation_UserList0quick-search-div']/descendant::input")
	WebElement global_SearchArea;

	@FindBy(xpath = "//span[@id='Preparation_UserList0_CloseBtn']")
	WebElement btn_Close_User_list;

	@FindBy(xpath = "//span[@id='Preparation_UserList0btnAdvSearch']")
	WebElement btn_AdvanceSearchUserList;

	@FindBy(xpath = "//span[@id='select2-Preparation_UserList0_selectDdl-container']")
	WebElement dropDownapproverAssignedTo;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users Name')]")
	WebElement dd_SelectUserLIst_ByUser;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Role')]")
	WebElement dd_SelectUserLIst_ByRole;

	@FindBy(xpath = "//input[@id='Preparation_UserList0_FindTxt']")
	WebElement txtBox_UserList;

	@FindBy(xpath = "//div[@id='Preparation_UserList0']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUser;

	@FindBy(xpath = "//input[@id='Preparation_UserList0_RecordLimit']/preceding-sibling::label")
	WebElement labelRecordLimit;

	@FindBy(xpath = "//input[@id='Preparation_UserList0_RecordLimit']")
	WebElement textBoxRecordLimit;

	@FindBy(xpath = "//input[@id='Preparation_UserList0_DisplayBtn']")
	WebElement btnApply_UserList;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUserSingle; // select by single user from users

	@FindBy(xpath = "//button[@id='Preparation_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSingle; // select by single user from users add button

	@FindBy(xpath = "//button[@id='Preparation_UserList0_cancelBtn']")
	WebElement btn_cancel;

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

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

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
	@FindBy(id = "Preparation_ToUserToGroup_0UserGrpDetBtn")
	WebElement approverGroupName;

	// label userList
	@FindBy(xpath = "//div[@id='usergrpdet-quickSearch']/../preceding-sibling::span/span")
	WebElement lblUserList;

	// close pop upbutton
	@FindBy(id = "UserGroupDetCloseBtn")
	WebElement btnClosePopUp;

	// label User name
	@FindBy(xpath = "//th[text()='User Name']")
	WebElement lblUserName;

	// label role
	@FindBy(xpath = "//th[text()='Role']")
	WebElement lblRole;

	// Names of approvers
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]/preceding-sibling::tr")
	WebElement name1;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]")
	WebElement name2;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[3]")
	WebElement name3;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[4]")
	WebElement name4;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[5]")
	WebElement name5;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[6]")
	WebElement name6;

	// close button
	@FindBy(id = "UserGroupDetcancelBtn")
	WebElement btnCloseuserGrp;

	// Add button Assign to group
	@FindBy(id = "PreparationRequest_ToUserToGroup_0_selectBtn")
	WebElement btnAddAssignToGroups;

	// review /approve group
	@FindBy(id = "PreparationRequest_ToUserToGroup_0UserGrpDiv")
	WebElement reviewOrApproveGroup;

	// ADD BUTTON (Reviewer assigned to)
	@FindBy(id = "PreparationRequest_ToUserToGroup_0_selectBtn")
	WebElement btnAddReviewerAssignedTo;

	// ------------------------------------------------------------------------------------------------------------------------------------------------------
	// label change upload external document
	@FindBy(xpath = "//label[text()='Change Uploaded External Document']")
	WebElement lblChngUpldExtrnlDoc;

	// radio button yes
	@FindBy(xpath = "//label[text()='Change Uploaded External Document']/following-sibling::div/div/div[1]")
	WebElement rdoYes;

	// radio button no
	@FindBy(xpath = "//label[text()='Change Uploaded External Document']/following-sibling::div/div/div[2]")
	WebElement rdoNo;
	// ------------------------------------------------------------------------------------------------------------------------------------------------------
	// label external document
	@FindBy(xpath = "//label[text()='External Document']")
	WebElement lblExternalDoc;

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

	// RunTimePreview button
	@FindBy(xpath = "//input[@id='RunTimePreviewBtn']")
	WebElement btnRunTimePriew;

	// close button run time preview
	@FindBy(xpath = "//div[@style='height:520px']/preceding-sibling::div/span")
	WebElement btnCloseRunTimePreview;

	// Hyper link view
	@FindBy(xpath = "//a[text()='View']")
	WebElement hyperLinkViewAtSubmit;

	// veiw hyper link associate
	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/tr[2]/td[8]/a")
	WebElement hyperLinkViewAssoiate;

	// final sublit
	@FindBy(id = "btnSubmitTmp")
	WebElement btnSubmitMainDocument;
	// ----------------------------------------------------------Complete AUDIT
	// TRAILS---------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//span[text()='Complete Audit Trails ']/..")
	WebElement auditTrailsHeading;

	@FindBy(xpath = "//span[text()='Preparation Request']")
	WebElement lblPrepRequest;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement btnBack;

	// veiw or comment hyperlink
	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/tr/td[7]/a")
	WebElement viewOrCommentHyperLink1;

	// audit revision title Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;

	// registration value Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;

	// Document type label audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lblDocTypeAT;

	// Document type value audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement valDocTypeAT;

	// Department type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lblDeptTypeAT;

	// Department type value audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement valDeptTypeAT;

	// document repository/section label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]")
	WebElement lblDocRepoORSEcAT;

	// document repository/section value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]/following-sibling::span")
	WebElement valDocRepoORSEcAT;

	// Department Name label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement lblDeptNameAT;

	// Department Name value audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement valDeptNameAT;

	// document version type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lblDocVerTypeAT;

	// document version type value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement valDocVerTypeAT;

	// Existing Version Document label audit trail
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]")
	WebElement lblExiVerDocAT;

	// Existing Version Document value audit trail
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement valExiVerDocAT;

	// initial document title label
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lblIniDocTitleAT;

	// value initial document title
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement valIniDocTitleAT;

	// label final document title
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lblFinalDocTitleAT;

	// value final document title
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement valFinalDocTitleAT;

	// Unique Code Definition label audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lblUniqCodeDefAT;

	// Unique Code Definition value audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement valUniqCodeDefAT;

	// Document Base Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lblDocBaseCodeAT;

	// Document Base Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement valDocBaseCodeAT;

	// Document Unique Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lbldocUniqCodeAT;

	// Document Unique Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valdocUniqCodeAT;

	// Document Version Number label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lblDocVerNumAT;

	// Document Version Number value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement valDocVerNumAT;

	// Caption Value label audit trail
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]")
	WebElement lblCaptionvalue;

	// Caption Value audit trail
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]/following-sibling::span")
	WebElement valCaptionvalue;

	// label change control number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChangrCntrlNum;

	// value change control number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChangrCntrlNum;

	// Approval label audit trail
	@FindBy(xpath = "//label[contains(text(),'Approver')]")
	WebElement lblApprovalAT;

	// Approval value audit trail
	@FindBy(xpath = "//label[contains(text(),'Approver')]/following-sibling::span")
	WebElement valApprovalAT;

	// file attachment if any label audit trail
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement lblFileAttachAT;

	// file attachment if any value audit trail
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement valFileAttachAT;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[1]")
	WebElement lblApproveStatus1;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[1]/following-sibling::span")
	WebElement lblApproveStatus2;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[2]")
	WebElement lblApproveStatus3;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[2]/following-sibling::span")
	WebElement lblApproveStatus4;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[3]")
	WebElement lblApproveStatus5;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[3]/following-sibling::span")
	WebElement lblApproveStatus6;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[1]")
	WebElement lblFinalStatusRe_initiate1;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[2]")
	WebElement lblFinalStatusRe_initiate2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[3]")
	WebElement lblFinalStatusRe_initiate3;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[1]")
	WebElement lblEventsRe_initiate;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[2]")
	WebElement lblEventsRe_initiate2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[3]")
	WebElement lblEventsRe_initiate3;
	// -----------------------------------initiated------------------------------------
	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]")
	WebElement lblInitiatedRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]")
	WebElement lblInitiatedRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]")
	WebElement lblInitiatedRe_initiate3;

	// ----------------------------------initiator---------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate3;
	// -------------------------------Date and
	// Time-----------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[2]")
	WebElement lblDate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[2]")
	WebElement lblDate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[2]")
	WebElement lblDate3;
	// -----------------------------lbl remarks
	// reasons-------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate3;
	// ----------------------------------progress report--------------------------
	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[3]")
	WebElement lblProgressReport1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[3]")
	WebElement lblProgressReport2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[3]")
	WebElement lblProgressReport3;

	// ------------------------------------------------------------------------
	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]")
	WebElement lblApproved_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[1]")
	WebElement lblApproved_By1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[2]")
	WebElement lblTime_approved1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::span")
	WebElement lblRemarks_Approved1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[3]")
	WebElement lblsugg_approved;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]")
	WebElement lblApproved_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[1]")
	WebElement lblApproved_By2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[2]")
	WebElement lblTime_approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::span")
	WebElement lblRemarks_Approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[3]")
	WebElement lblsugg_approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]")
	WebElement lblApproved_3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[1]")
	WebElement lblApproved_By3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[2]")
	WebElement lblTime_approved3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::span")
	WebElement lblRemarks_Approved3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[3]")
	WebElement lblsugg_approved3;

	@FindBy(xpath = "//div[@class='approve-status']/span[1]/span[1]")
	WebElement ApprovalRequiredValue;

	@FindBy(xpath = "//div[@class='approve-status']/span[2]/span[1]")
	WebElement ApprovalCompletedValue;

	// view hyper link
	@FindBy(xpath = "//td[contains(text(),'Under Preparation Initiation')]/preceding-sibling::td[1]")
	WebElement hyperLinkView2;

	// label preparation
	@FindBy(xpath = "//span[text()='Preparation']")
	WebElement lblPreparationAuditTrails;

	// label revision number
	@FindBy(xpath = "(//span[contains(text(),'Revision No.:')])[2]")
	WebElement lblrevisionNum;

	// label registration
	@FindBy(xpath = "(//span[contains(text(),'0 -  Registration')])[2]")
	WebElement lblRegistration;

	// label unique code
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]")
	WebElement lbluniqCodeAuditTrails;

	// label value unique code
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]/following-sibling::span")
	WebElement valuniqCodeAuditTrails;

	// label document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]")
	WebElement lblDocTitleAuditTrails;

	// value document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]/following-sibling::span")
	WebElement valDocTitleAuditTrails;

	// label change control number
	@FindBy(xpath = "(//label[contains(text(),'Change Control Number')])[2]")
	WebElement lblChnageControlNumAuditTrails;

	// value change control number
	@FindBy(xpath = "(//label[contains(text(),'Change Control Number')])[2]/following-sibling::span")
	WebElement valChnageControlNumAuditTrails;

	// label distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]")
	WebElement lblDistDeptAuditTrails;

	// value distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement valDistDeptAuditTrails;

	// lable Department
	@FindBy(xpath = "//th[text()='Department']")
	WebElement lblDepartmentAuditTrails;

	// value Department
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td")
	WebElement valDepartmentAuditTrails;

	// lable no of copies
	@FindBy(xpath = "(//th[text()='Department']/following-sibling::th)[1]")
	WebElement lblnoOfCopiesAuditTrails;

	// value no of copies
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[2]")
	WebElement valnoOfCopiesAuditTrails;

	// lable allow to view
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th[2]")
	WebElement lblAllowToViewAuditTrails;

	// value allow to view
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[3]")
	WebElement valAllowToViewAuditTrails;

	// label margins
	@FindBy(xpath = "//label[text()='Top:']/../../../../../preceding-sibling::label")
	WebElement lblMarginsAuditTrails;

	// label top
	@FindBy(xpath = "//label[text()='Top:']")
	WebElement lblTopAuditTrails;

	// value top
	@FindBy(xpath = "//label[text()='Top:']/../following-sibling::td[1]")
	WebElement valTopAuditTrails;

	// label bottom
	@FindBy(xpath = "//label[text()='Bottom:  ']")
	WebElement lblBottomAuditTrails;

	// value bottom
	@FindBy(xpath = "//label[text()='Bottom:  ']/../following-sibling::td[1]")
	WebElement valBottomAuditTrails;

	// label left
	@FindBy(xpath = "//label[text()='Left:']")
	WebElement lblLeftAuditTrails;

	// value left
	@FindBy(xpath = "//label[text()='Left:']/../following-sibling::td[1]")
	WebElement valLeftAuditTrails;

	// label right
	@FindBy(xpath = "//label[text()='Right:']")
	WebElement lblRightAuditTrails;

	// value right
	@FindBy(xpath = "//label[text()='Right:']/../following-sibling::td[1]")
	WebElement valRightAuditTrails;

	// label head from top
	@FindBy(xpath = "//label[text()='Header From Top:']")
	WebElement lblHeadFromTopAuditTrails;

	// value head from top
	@FindBy(xpath = "//label[text()='Header From Top:']/../following-sibling::td[1]")
	WebElement valHeadFromTopAuditTrails;

	// label footer from bottom
	@FindBy(xpath = "//label[text()='Footer From Bottom:']")
	WebElement lblfooterFromBottomAuditTrails;

	// value footer from bottom
	@FindBy(xpath = "//label[text()='Footer From Bottom:']/../following-sibling::td[1]")
	WebElement valFooterFromBottomAuditTrails;

	// label page size
	@FindBy(xpath = "//label[contains(text(),'Page Size')]")
	WebElement lblPageSizeAuditTrails;

	// value page size
	@FindBy(xpath = "//label[contains(text(),'Page Size')]/following-sibling::span")
	WebElement valPazeSizeAuditTrails;

	// label work flow
	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]")
	WebElement lblWorkFlowAuditTrails;

	// value work flow
	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]/following-sibling::span")
	WebElement valWorkFlowAuditTrails;

	// label approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]")
	WebElement lblApprovalAssignedTo;

	// value approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]/following-sibling::span")
	WebElement valApprovalAssignedTo;

	// label approval assigned to
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblApprovalAssignedToAssociateCA;

	// value approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[1]/following-sibling::span")
	WebElement valApprovalAssignedToAssociateCA;

	// label format
	@FindBy(xpath = "//label[contains(text(),'Format')]")
	WebElement lblFormatAuditTrails;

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

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[1]/div[1]/div[1]/div[1]/span[1]")
	WebElement btnCloseExternalDocAuditTrails2;

	@FindBy(xpath = "//div[@style='height:520px']/preceding-sibling::div/span[@id='PreviewCloseBtn']")
	WebElement btnCloseCmpltAuditTrailsExternal;

	// span[@class='list-filter-icons popup-close-button
	// iframe-popup-close-button'][@id='c']
	@FindBy(xpath = "//div[@id='PreviewModal']/div[@role='document']/descendant::span")
	WebElement btnCloseExternalDocAuditTrailsInside;
	// div[@id='PreviewModal']/div[@role='document']/descendant::span

	// label document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lblE_SignedByAuditTrails;

	// valuel document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following-sibling::span")
	WebElement valE_SignedByAuditTrails;

	// label document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lblE_SignedOnAuditTrails;

	// valuel document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]/following-sibling::span")
	WebElement valE_SignedOnAuditTrails;

	// ---------------------------------------------------initiation audit trails
	// main doc

	// main heading audit trails
	@FindBy(xpath = "//span[text()='Document Preparation ']/..")
	WebElement mainHeadingAuditTrailsMain;

	// audit revision title Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevATPublishAuditTrails;

	// registration value Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValuePublishAuditTrails;

	// label unique code
	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement lbluniqCodeAuditTrailsmain;

	// label value unique code
	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement valuniqCodeAuditTrailsmain;

	// label document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement lblDocTitleAuditTrailsmain;

	// value document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valDocTitleAuditTrailsmain;

	// label change control number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChnageControlNumAuditTrailsmain;

	// value change control number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChnageControlNumAuditTrailsmain;

	// label distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]")
	WebElement lblDistDeptAuditTrailsmain;

	// value distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement valDistDeptAuditTrailsmain;

	// lable Department
	@FindBy(xpath = "//th[text()='Department']")
	WebElement lblDepartmentAuditTrailsmain;

	// value Department
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td")
	WebElement valDepartmentAuditTrailsmain;

	// lable no of copies
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th")
	WebElement lblnoOfCopiesAuditTrailsmain;

	// value no of copies
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[2]")
	WebElement valnoOfCopiesAuditTrailsmain;

	// lable allow to view
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th[2]")
	WebElement lblAllowToViewAuditTrailsmain;

	// value allow to view
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[3]")
	WebElement valAllowToViewAuditTrailsmain;

	// label approval assigned to
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblApprovalAssignedTomain;

	// value approval assigned to
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valApprovalAssignedTomain;

	// cros button in audit trails main
	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement btnCrossAuditTrailsMain;

	// approved
	@FindBy(xpath = "//td[text()='Approved']")
	WebElement lblApprovedPublishAuditTrails;

	// approved by
	@FindBy(xpath = "//td[text()='Approved']/following-sibling::td[1]")
	WebElement lblApprovedByPublishAuditTrails;

	// approved on
	@FindBy(xpath = "//td[text()='Approved']/following-sibling::td[2]")
	WebElement lblApprovedOnPublishAuditTrails;

	// approved sugg
	@FindBy(xpath = "//td[text()='Approved']/following-sibling::td[3]")
	WebElement lblApprovedSuggPublishAuditTrails;

	// -----------------------------------------------------view or
	// comment---------------------------------------
	// viewOrcomment hyper link2
	@FindBy(id = "RvTrackSheetBtn")
	WebElement viewOrCommentHyperLink2;

	// label Review Comments TrackSheet
	@FindBy(xpath = "//span[text()=' Review Comments TrackSheet ']")
	WebElement lblreviewcommentsTrackSheet;

	// close button review comment
	@FindBy(xpath = "//span[@id='ReviewCommentCloseBtn' and @class='list-filter-icons popup-close-button iframe-popup-close-button']")
	WebElement btnCloseReviewComment;

	// label cycle numbers
	@FindBy(xpath = "//label[text()='Cycle No.']")
	WebElement lblCycleNo;

	// drop down cycle numbers
	@FindBy(xpath = "//span[text()='All Cycles']/following-sibling::span")
	WebElement ddCycleNumber;

	// drop down all cycles
	@FindBy(xpath = "//li[text()='All Cycles']")
	WebElement ddAllCycles;

	// drop down cycle0
	@FindBy(xpath = "//li[text()='All Cycles']/following-sibling::li")
	WebElement ddCycle0;

	// label main document
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::th")
	WebElement lblMainDocTitle;

	// label document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tr[2]/th[contains(text(),'Document Unique Code')]")
	WebElement lblDocument_UniqueCode;

	// label document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tr[2]/th[contains(text(),'Document Title')]")
	WebElement lblDocument_Title;

	// value document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tbody[1]/tr/td[1]")
	WebElement valDocument_UniqueCode;

	// value document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tbody[1]/tr/td[2]")
	WebElement valDocument_Title;

	@FindBy(xpath = "//div[@class='auditPanelContainer']/descendant::tbody[1]/tr[2]/td[1]")
	WebElement maindocComments;

	@FindBy(xpath = "//div[@class='auditPanelContainer']/descendant::tbody[2]/tr[2]/td[1]")
	WebElement associateComments;

	// label associate document
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr/th[contains(text(),'Associated Documents')]")
	WebElement lblassociateDocument;

	// label associate document
	// label associate document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr[2]/th[contains(text(),'Document Unique Code')]")
	WebElement lblDocument_UniqueCode_Associate;

	// label associate document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr[2]/th[contains(text(),'Document Title')]")
	WebElement lblDocument_Title_Associate;

	// value associate document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/following-sibling::tbody/tr[1]/td[1]")
	WebElement valDocument_UniqueCode_Associate;

	// value associate document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/following-sibling::tbody/tr[1]/td[2]")
	WebElement valDocument_Title_Associate;

	// export to excel button
	@FindBy(id = "ExportExcelBtn")
	WebElement btnExportToExcel;

	// -----------------------------Approval
	// ------------------------------------------------------------------------------------------------------------

	// veiw hyperlink associate
	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/tr[2]/td[6]/a")
	WebElement viewHyperAssociate;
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
	@FindBy(xpath = "//label[text()='Remark / Reason']")
	WebElement lblReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement txtResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
	WebElement linkAdd;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement btnSearchIcon;

	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnClose;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnCloseApproval;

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
	WebElement lblReturned;

	// Returned radiobutton
	@FindBy(xpath = "//input[@data-ucode='Returned']")
	WebElement rdoReturned;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement lblReIntiated;

	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']/..")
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

	// inactivated label
	@FindBy(xpath = "//input[@data-ucode='Inactivated']/..")
	WebElement lblInactivated;

	// inactivated radio button
	@FindBy(xpath = "//input[@data-ucode='Inactivated']")
	WebElement rdoInactivated;

	// plant label
	@FindBy(xpath = "//input[@data-ucode='plant-1']/..")
	WebElement lblPlant;

	// plant radio button
	@FindBy(xpath = "//input[@data-ucode='plant-1']")
	WebElement rdoPlant;

	// Remarks cancel button
	@FindBy(id = "Remarks_cancelBtn")
	WebElement btnRemarksCancel;

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	// final submit button
	@FindBy(xpath = "//span[@class='float-left field-validation-valid']/following-sibling::button")
	WebElement finalSubmitApproval;

	// final submit button
	@FindBy(xpath = "//input[@id='btnSubmitTmp']/following-sibling::button[@id='btnSubmit']")
	WebElement finalSubmitPreparationApproval;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

	// ------------------------------------Assosiate
	// document---------------------------------------------------------------------
	// Selectind associate and submit
	@FindBy(xpath = "//table[@id='PrevDocListTab']/tbody/tr[1]/td[3]")
	WebElement selectingAssociateSubmission;

	// selecting assosiate document
	@FindBy(xpath = "//table[@id='SubDocListTab']/tbody/tr[1]")
	WebElement selectingAssociateDoc;

	// assosiate document main page heading
	@FindBy(xpath = "//span[text()=' Document Preparation Request ']/../..")
	WebElement lblAssociateDoc;

	@FindBy(xpath = "//table[@id='SubDocListTab']/child::tbody/child::tr")
	WebElement lblAssociate_Document;

	// Document Type
	@FindBy(xpath = "//label[text()=' Document Type ']")
	WebElement lbldocType;

	@FindBy(xpath = "//span[text()=' Document Preparation Request ']/../..")
	WebElement pageTitle;;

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

	@FindBy(xpath = "//div[@id='PreparationRequest_Repositoryquick-search-div']/descendant::input")
	WebElement globalSearchtextBoxAnnexure;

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

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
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

	@FindBy(xpath = "//input[@id='PreparationRequest_DocumentCode']")
	WebElement documentuniquecodetextbox;

	// exisiting version document
	@FindBy(xpath = "//label[text()=' Existing Version Document ']")
	WebElement lblExistingVersionDocAssociate;

	// value existing version docu,ent
	@FindBy(xpath = "//label[text()=' Existing Version Document ']/following-sibling::div")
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

	// Document title Error msg ENTER VALUE
	@FindBy(xpath = "//span[@id='PreparationRequest_DocumentDesc-error' and text()='Enter Value']")
	WebElement errMsgEnterValueDocTitle;

	// submit at associate submission
	@FindBy(xpath = "//input[@id='btnConfirm']")
	WebElement submitAtAssociateSubmission;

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

	// submitt button associate
	@FindBy(id = "btnConfirm")
	WebElement submitAssociate;

	// Final preview
	@FindBy(xpath = "//button[@class='caliber-button-primary d-none']/following-sibling::input")
	WebElement btnFinalPreview;

	// final Submit
	@FindBy(xpath = "//button[@class='caliber-button-primary d-none']/preceding-sibling::input[1]")
	WebElement btnFinalSubmit;

	// ---------------------------------APPROVAL-----------------------------------------------------------------------------
	@FindBy(xpath = "//span[text()=' Document Preparation ']")
	WebElement approvalMainHeading;

	@FindBy(xpath = "//span[text()='Under Approval Documents List']")
	WebElement approvalSubHeading;

	@FindBy(xpath = "//a[text()='View/Comment']")
	WebElement viewOrCommentApproval;

	@FindBy(xpath = "//div[@style='height:500px']/preceding-sibling::div/span")
	WebElement closeviewOrCommentApproval;
	
//.................Uploadfile//.........................

	
	@FindBy(xpath = "//input[@id='Preparation_ExternalFile']")
	WebElement Eternaldoc_Upload;
	
	@FindBy(xpath = "//input[@id='Preparation_SourceDocFile']")
	WebElement Sourcedoc_Upload;
	
	
	
	
	/*
	 * This Method is for Document Preparation (Document Revision) initiatipon
	 * transaction
	 */
	//
	public void documentPreparationRegistration_320(HashMap<String, String> testData) throws Throwable

	{

		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);
		}
		setUniquecode(AssociatedocUniquecode = testData.get("docUniquecode") + s);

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

		String uniquecode = DocumentPreparationRequestRegistration_Approval_320V.mainDocUniqueCode;
//		String uniquecode = "Diprolene_M775-000";
		sendKeys(txtBxSearchThisPage, "Enter valid Document Unique code into 'Search this Page' search textbox.",
				uniquecode, "<div><b>*</b> Document Unique Code should be entered and displayed into a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.", CommonStrings.Top250Records_AC.getValue(),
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
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.", testData.get("docTitle"),
				"Document Title should be entered into'Document title' textbox and it should be displayed in a textbox.</div>",
				"Document Title", "Document Title Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniquecode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		highLightEle(driver, lblDocumentUniqCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");

		click4(lblAssociate_Document,
				"<div><b>*</b> Document Preparation Request Registration Initiation screen shold be displayed.</div>",
				"<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed",
				"Associate Document Type");
		highLightEle(driver, pageTitle, "Document Preparation Request Registration Initiation.", test);
		highLightEle(driver, lbldocType, "Document Type Label.", test);
		highLightEle(driver, docTypeName, "documentType", test);
//			// ------------------------------------------------------department type-----------------------------------------------------------------------------------------
		js.executeScript("arguments[0].scrollIntoView();", lblDeptType);
		highLightEle(driver, lblDeptType, "Department Type Label", test);
//		highLightEle(driver, lblDeptName, "Department Name Label", test);
//			// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		highLightEle(driver, lblRepositoryOrSection, "Repository / Section Label", test);
		click2(btnAddItemrepositoryOrSection, "Click on Repository/Section Add Item button.",
				"<div><b>*</b> Repository/Section Add item button should be clicked.</div>"
						+ "<div><b>*</b> 'Document Repository List' window should be displayed.</div>",
				"Repository/Section Add Item button.</div>"
						+ "<div><b>*</b> 'Document Repository List' window is displayed.</div>",
				"Add Item button");

		highLightEle(driver, advancedSearchRepoOrSect, "Advanced Search.", test);
		highLightEle(driver, btnCrossRepoOrSect, "Cross RepositorySection button.", test);
		try {
			if (driver
					.findElement(By
							.xpath("//div[@id='PreparationRequest_Repository_filterpanel']//label[text()='Search By']"))
					.isDisplayed()) {
				highLightEle(driver, searchbyRepositoryOrSection, "Search By RepositorySection button.", test);
				highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By RepositorySection Dropdown.", test);
			} else {
				click(advancedSearchRepoOrSect, "Advanced Search");
				highLightEle(driver, searchbyRepositoryOrSection, "Search By Repository Section.", test);
				highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Repository Section Dropdown.", test);
			}
		} catch (Exception e) {
		}

		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(ddDocRepoID, "Click on 'Document Repository ID' option.",
				"Document Repository ID option should be clicked.", "Document Repository ID option.",
				"Document Repository ID option");
		highLightEle(driver, lblPrepReq_Repo_find, "Find Label.", test);
		sendKeys(txtBoxfind, "Enter valid Document Repository ID into the Find textbox.",
				testData.get("findRepositorySection"),
				"Entered Document Repository ID should be displayed in the Find textbox.", "Document Repository ID",
				"Document Repository ID");
		click2(btnApplyRepoOrSec, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		highLightEle(driver, lblRecordLimitRepositoryOrSection, "Records Limit Label.", test);
		highLightEle(driver, txtRecordLimit, "Records Limit Textbox.", test);
		highLightEle(driver, btnApplyRepoOrSec, "Apply button.", test);
		highLightEle(driver, lblrepoName, "Document Repository Name.", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The option to search with 'DocumentRepository ID', 'Title' should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(dDTitleRepoOrSec, "Click on 'Title' option.", "Title option should be clicked.", "Title option.",
				"Title option");
		highLightEle(driver, lblPrepReq_Repo_find, "Find Label.", test);
		highLightEle(driver, txtBoxfind, "Find Textbox.", test);
		sendKeys(txtBoxfind, "Enter valid Title into the Find textbox.", testData.get("findRepositorySectionTitle"),
				"Entered Title should be displayed in the Find textbox.", "Title", "Title");
		highLightEle(driver, lblRecordLimitRepositoryOrSection, "Records Limit Label.", test);
		highLightEle(driver, txtRecordLimit, "Records Limit Textbox.", test);
		click2(btnApplyRepoOrSec, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		for (int i = 0; i <= 5; i++)
			try {
				waitForElementVisibile(selectiongRepo);
				click2(selectiongRepo, "Click on required 'Document Repository ID'.",
						"<div><b>*</b> Document Repository Id should be clicked.</div>"
								+ "<div><b>*</b> 'Section List' window should be displayed.</div>",
						"Document Repository ID</div>" + "<div><b>*</b> 'Section List' window is displayed.</div>",
						"Document Repository ID");
				break;
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
			}
		highLightEle(driver, lblSecList, "Select List Label", test);
		highLightEle(driver, btnCrossSecList, "Cross button at Section List", test);
		highLightEle(driver, lblSectionID, " Section ID Label", test);
		highLightEle(driver, lblSectionTitle, " Section Title Label", test);
		highLightEle(driver, rdoRepoOrSec, "Radio button", test);
		click2(rdoRepoOrSec, "Click on required 'Section ID'.",
				"<div><b>*</b> The selected 'Section ID' radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"selected 'Section ID' radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>",
				"Section id radio button");
		highLightEle(driver, btnCancel, " Cancel button", test);
		highLightEle(driver, btnAddSectionList, "Add button in Section List", test);
		click2(btnAddSectionList, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> 'Section List' window should be closed.</div>"
				+ "<div><b>*</b> Screen should redirect to 'Document Preparation Request Registration Initiation' screen.</div>",
				"Add button.</div>" + "<div><b>*</b> 'Section List 'window is closed.</div>"
						+ "<div><b>*</b> Screen redirected to 'Document Preparation Request Registration Initiation' screen.</div>",
				"Add button");
		highLightEle(driver, lblDeptVersionType, "Document Version Type Label", test);
		highLightEle(driver, rdoNewBtn, "Version New Radio button", test);
		highLightEle(driver, rdorevisionbtn, "Vesrion Revision Radio button", test);
		highLightEle(driver, documentCorrectionRdoBtn, "Version Document Currection Radio button", test);
		highLightEle(driver, documentuniquecodetextbox, "document unique code textbox", test);
		sendKeys(documentuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.",
				AssociatedocUniquecode + s, "Unique Code should be entered and displayed in a textbox.", "Unique Code",
				"Unique Code textbox");

		highLightEle(driver, lblDocTitle, "Document Title Label", test);
		sendKeys(docTitleDesc, "Enter valid Document Title into Document Title textbox.", testData.get("docTitle"),
				"Enter Document Title should be entered and dusplayed in a textbox", "Document Title",
				"Document Title textbox");
//		highLightEle(driver, docTitleDesc, documenttitle, test);
		highLightEle(driver, btnPOPUPExiDocTitle, "Existing Document Titles button", test);
		highLightEle(driver, lbldocVersionNum, "Document Version Number Label", test);
		highLightEle(driver, docPrepReqVerNum, docPrepReqVerNum.getText(), test);
		highLightEle(driver, lblChangeContronNum, "Change Control Number Label.", test);
		sendKeys(txtChangeControlNum, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("chngControlNum"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");

		highLightEle(driver, submitAtAssociateSubmission, "Submission", test);
		click2(submitAtAssociateSubmission, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen is displayed.");

		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on Main Document.", "<div><b>*</b> Main Document should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Main Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Main Document");
		highLightEle(driver, headingMainPage, headingMainPage.getText(), test);
		highLightEle(driver, lbluniqCode, "Uniquecode Label", test);
		highLightEle(driver, valuniqcode, valuniqcode.getText(), test);
		highLightEle(driver, lblDocTitle, "Document Title Label", test);
		highLightEle(driver, valDocTitle, valDocTitle.getText(), test);
		highLightEle(driver, lblChangeCntrlNum, "Change Control Numebr Label", test);
		highLightEle(driver, valChangeCntrlNum, valChangeCntrlNum.getText(), test);

//..........................,......... // Parent And Reference Document //,..................................................................		

		click4(addIteamReferenceDocument, "<div><b>*</b> Reference Document(s) window should be displayed.</div>",
				"<div><b>*</b> Reference Document(s) window is displayed.</div>",
				"Reference Document(s) Add Iteam button");

		highLightEle(driver, labelReferenceDocument, "ReferenceDocument Label", test);
		highLightEle(driver, labelReferenceDocument, "ReferenceDocument Label", test);
		TimeUtil.shortWait();
		sendKeys(numberofReferenceDocumentstextbox,
				"<div><b>*</b> Enter valid No. of Reference Document(s) number into the 'No. of Reference Document(s) number' textbox.</div><div><b>*</b> Click somewhere in the Reference Document(s) window.</div> <div><b>*</b> Select Document Add Iteam button should be displayed.</div>",
				testData.get("NoofRefdoc"),
				"Entered No. of Reference Document(s)Number should be displayed in the 'No. of Reference Document(s) number' textbox.</div><div><b>*</b> Click somewhere in the Reference Document(s) window.</div> <div><b>*</b> Select Document Add Iteam button should be displayed.</div>",
				"No. of Reference Document(s) number", "No. of Reference Document(s) number");
		click(labelReferenceDocument, "Click");
		highLightEle(driver, labelDocument1, "Document Label", test);
		highLightEle(driver, labelselectdocument, "Select Document Label", test);
		click4(selectDocumentAddIteam, "<div><b>*</b> Document Repository List window should be displayed.</div>",
				"<div><b>*</b> Document Repository List window is displayed.</div>", "Select Document Add Item button");
		highLightEle(driver, labelDocuemntRepositoryList, "Document Repository Label", test);
//		if(textboxClientSearch.isDisplayed()) {
//			sendKeys(textboxClientSearch, "Enter valid Document Repository ID into 'Search this Page' search textbox.",
//					testData.get("findRepositorySection"),
//					"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
//					"Document Repository ID.</div>", "Search this page textbox");
//		}
//		else {
//		click2(iconClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
//				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
//		sendKeys(textboxClientSearch, "Enter valid Document Repository ID into 'Search this Page' search textbox.",
//				testData.get("findRepositorySection"),
//				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
//				"Document Repository ID.</div>", "Search this page textbox");
//		}
		highLightEle(driver, iconAdvancedSearch, "Advanced Search button", test);
		click2(iconAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(iconAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		click4(dropdownSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownDocumentRepositoryID, "", "", "Document Repository Id option");
		sendKeys(findtextbox, "Enter valid Document Repository ID into 'Find' textbox.",
				testData.get("findRepositorySection"),
				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
				"Document Repository ID.</div>", "Find textbox");
		click4(buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(dropdownSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownTitle, "", "", "Title Id option");
		TimeUtil.shortWait();
		sendKeys(findtextbox, "Enter valid 'Title' into 'Find' textbox.", testData.get("findRepositorySectionTitle"),
				"<div><b>*</b> Title should be entered and displayed into a textbox.</div>", "Title.</div>",
				"Find textbox");
		click4(buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click4(dropdownSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownDocumentRepositoryID, "", "", "Document Repository Id option");
		TimeUtil.shortWait();
		sendKeys(findtextbox, "Enter valid Document Repository ID into 'Find' textbox.",
				testData.get("findRepositorySection"),
				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
				"Document Repository ID.</div>", "Find textbox");
		click4(buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click4(valueDocumentRepositoryId, "<div><b>*</b> Section List window should be displayed.</div>",
				"Section List screen is displayed.</div>", "Document Repository Id value");
		highLightEle(driver, labelsSectionslist, "Sectionslist Label", test);
		click4(valueSectionsid, "<div><b>*</b> Document Type List window should be displayed.</div>",
				"<div><b>*</b> Document Type List window is displayed.</div>", "Section Id value");

//		if(documenttypelistclienttextbox.isDisplayed()) {
//			sendKeys(documenttypelistclienttextbox, "Enter valid Document Type into 'Search this Page' search textbox.",
//					testData.get("document_Type"),
//					"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//					"Document Type.</div>", "Search this page textbox");
//		}
//		else {

//		TimeUtil.shortWait();
//		click2(documenttypelistclienticon, "Click on 'Search this Page' icon.",
//				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//				"Search this page icon");
//		TimeUtil.mediumWait();
//		clearField(documenttypelistclienttextbox, "Clear Field");
//		TimeUtil.mediumWait();
//		sendTextWithouHighlight3(documenttypelistclienttextbox,
//				"Enter valid Document Type into 'Search this Page' search textbox.", testData.get("document_Type"),
//				"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//				"Document Type.</div>");

//		sendKeys(documenttypelistclienttextbox, "Enter valid Document Type into 'Search this Page' search textbox.",
//				testData.get("document_Type"),
//				"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//				"Document Type.</div>", "Search this page textbox");
//		}ss
		highLightEle(driver, valuedocumenttypelistvalue, "DocumentType value", test);
		click4(valuedocumenttypelistvalue, "<div><b>*</b> Documents List(s) window should be displayed.</div>",
				"<div><b>*</b> Documents List(s) window is displayed.</div>", "Document Type value");
		TimeUtil.shortWait();
		click2(documentslistClientsearchhicon, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		TimeUtil.shortWait();
		sendKeys(documentslistClientsearchhtextbox, "Enter valid Unique Code into 'Search this Page' search textbox.",
				testData.get("ExistingUniquecode"),
				"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
				"Document Type.</div>", "Search this page textbox");
		click2(documentslistAdvancedSeachIcon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(documentslistAdvancedSeachIcon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search button");
		click4(documentslistSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistSearchBydropdownUniquecode, "", "", "Document Repository Id option");
		sendKeys(doc_findtextbox, "Enter valid Unique Code into 'Find' textbox.", testData.get("ExistingUniquecode"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Find textbox");
		click4(doc_buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslistSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistSearchBydropdownDocumentTitle, "", "", "Document Repository Id option");
		sendKeys(doc_findtextbox, "Enter valid Document Title into 'Find' textbox.",
				testData.get("ExistingUniquecodeTitle"),
				"<div><b>*</b> Document Title should be entered and displayed into a textbox.</div>",
				"Unique Code.</div>", "Find textbox");
		click4(doc_buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslistSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistSearchBydropdownUniquecode, "", "", "Document Repository Id option");
		sendKeys(doc_findtextbox, "Enter valid Unique Code into 'Find' textbox.", testData.get("ExistingUniquecode"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Find textbox");
		click4(doc_buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");

		click4(uniquecode_hyperlink, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Unique Code hyperlink");

		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();
		click4(mainDocHyperLink, "<div><b>*</b> Main Document preview should be displayed.",
				"<div><b>*</b> Main document preview is displayed.", "Main Document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
//		click4(parentreferenceDocHyperLink, "<div><b>*</b> Parent Reference Document preview should be displayed.",
//				"<div><b>*</b> Parent Reference document preview is displayed.", "Parent Reference Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click4(referenceDocHyperLink, "<div><b>*</b> Reference Document preview should be displayed.",
//				"<div><b>*</b> Reference document preview is displayed.", "Reference Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();

		click4(previewCloseicon,
				"<div><b>*</b> Document preview should be closed.</div><div><b>*</b> Documents List(s) window should be displayed.</div>",
				"<div><b>*</b> Document preview is closed.</div><div><b>*</b> Documents List(s) window is displayed.</div>",
				"Document preview close icon");
		switchToBodyFrame(driver);
		click4(documentslist_UniqueCode, "<div><b>*</b> Add button should be enabled.</div>",
				"Add button is enabled.</div>", "Unique Code value radio button");

		click4(documentslist_UniqueCodeAddbutton,
				"<div><b>*</b> Documents List(s) window should be closed.</div><div><b>*</b> Screen should be redirect to Reference Document(s) window with selected document unique code</div>",
				"<div><b>*</b> Documents List(s) window is closed.</div><div><b>*</b> Screen redirect to Reference Document(s) window with selected document unique code.</div>",
				"Add button");

		click4(referecedocumentslist_UniqueCodeAddbutton,
				"<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div><div><b>*</b> Selected Reference Document(s) should be added.</div>",
				"<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div><div><b>*</b> Selected Reference Document(s) is added.</div>",
				"Add button");

//Parent Document.............................//	

		click4(parent_Addbutton, "<div><b>*</b> Parent Reference Document window should be displayed.</div>",
				"<div><b>*</b> Parent Reference Document window is displayed.</div>",
				"Parent Reference Document Add Iteam button");

//		highLightEle(driver, labelReferenceDocument, "ReferenceDocument Label", test);
//		highLightEle(driver, labelReferenceDocument, "ReferenceDocument Label", test);
//		TimeUtil.shortWait();
//		sendKeys(numberofReferenceDocumentstextbox,
//				"<div><b>*</b> Enter valid No. of Reference Document(s) number into the 'No. of Reference Document(s) number' textbox.</div><div><b>*</b> Click somewhere in the Reference Document(s) window.</div> <div><b>*</b> Select Document Add Iteam button should be displayed.</div>",
//				testData.get("NoofRefdoc"),
//				"Entered No. of Reference Document(s)Number should be displayed in the 'No. of Reference Document(s) number' textbox.</div><div><b>*</b> Click somewhere in the Reference Document(s) window.</div> <div><b>*</b> Select Document Add Iteam button should be displayed.</div>",
//				"No. of Reference Document(s) number", "No. of Reference Document(s) number");
//		click(labelReferenceDocument, "Click");
//		highLightEle(driver, labelDocument1, "Document Label", test);
//		highLightEle(driver, labelselectdocument, "Select Document Label", test);
		click4(selectparentDocumentAddIteam, "<div><b>*</b> Document Repository List window should be displayed.</div>",
				"<div><b>*</b> Document Repository List window is displayed.</div>", "Select Document Add Item button");
		highLightEle(driver, labelparentDocuemntRepositoryList, "Document Repository Label", test);

//		if(textboxparentClientSearch.isDisplayed()) {
//			sendKeys(textboxparentClientSearch,
//					"Enter valid Document Repository ID into 'Search this Page' search textbox.",
//					testData.get("findRepositorySection"),
//					"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
//					"Document Repository ID.</div>", "Search this page textbox");
//		}
//		else {
//		click2(iconparentClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
//				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
//		sendKeys(textboxparentClientSearch,
//				"Enter valid Document Repository ID into 'Search this Page' search textbox.",
//				testData.get("findRepositorySection"),
//				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
//				"Document Repository ID.</div>", "Search this page textbox");
//		}
		highLightEle(driver, iconparentAdvancedSearch, "Advanced Search button", test);
		click2(iconparentAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(iconparentAdvancedSearch, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search button");
		click4(dropdownparentSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownDocumentRepositoryID, "", "", "Document Repository Id option");
		sendKeys(parentfindtextbox, "Enter valid Document Repository ID into 'Find' textbox.",
				testData.get("findRepositorySection"),
				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
				"Document Repository ID.</div>", "Find textbox");
		click4(buttonApplyparent, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(dropdownparentSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownTitle, "", "", "Title Id option");
		TimeUtil.shortWait();
		sendKeys(parentfindtextbox, "Enter valid 'Title' into 'Find' textbox.",
				testData.get("findRepositorySectionTitle"),
				"<div><b>*</b> Title should be entered and displayed into a textbox.</div>", "Title.</div>",
				"Find textbox");
		click4(buttonApplyparent, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click4(dropdownparentSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownDocumentRepositoryID, "", "", "Document Repository Id option");
		TimeUtil.shortWait();
		sendKeys(parentfindtextbox, "Enter valid Document Repository ID into 'Find' textbox.",
				testData.get("findRepositorySection"),
				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
				"Document Repository ID.</div>", "Find textbox");
		click4(buttonApplyparent, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click4(valueDocumentRepositoryId, "<div><b>*</b> Section List window should be displayed.</div>",
				"Section List screen is displayed.</div>", "Document Repository Id value");
		highLightEle(driver, labelsSectionslist, "Sectionslist Label", test);
		click4(valueSectionsid, "<div><b>*</b> Document Type List window should be displayed.</div>",
				"<div><b>*</b> Document Type List window is displayed.</div>", "Section Id value");

//		if(documenttypeparentlistclienttextbox.isDisplayed()) {
//			sendKeys(documenttypeparentlistclienttextbox,
//					"Enter valid Document Type into 'Search this Page' search textbox.", testData.get("document_Type"),
//					"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//					"Document Type.</div>", "Search this page textbox");
//		}
//		else {
//		click2(documenttypeparentlistclienticon, "Click on 'Search this Page' icon.",
//				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//				"Search this page icon");
//		TimeUtil.shortWait();
//		sendKeys(documenttypeparentlistclienttextbox,
//				"Enter valid Document Type into 'Search this Page' search textbox.", testData.get("document_Type"),
//				"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//				"Document Type.</div>", "Search this page textbox");
//		}
//		highLightEle(driver, valuedocumenttypelist, "DocumentType value", test);
		click4(valuedocumenttypelistvalue, "<div><b>*</b> Documents List(s) window should be displayed.</div>",
				"<div><b>*</b> Documents List(s) window is displayed.</div>", "Document Type value");
		click2(documentslistparentClientsearchhicon, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		TimeUtil.shortWait();
		sendKeys(documentslistClientsearchhtextbox, "Enter valid Unique Code into 'Search this Page' search textbox.",
				testData.get("ExistingUniquecode_parent"),
				"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
				"Document Type.</div>", "Search this page textbox");
		click2(documentslistparentAdvancedSeachIcon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(documentslistparentAdvancedSeachIcon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search button");
		click4(documentslistparentSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistParentSearchBydropdownUniquecode, "", "", "Unique Code option");
		sendKeys(doc_parentfindtextbox, "Enter valid Unique Code into 'Find' textbox.",
				testData.get("ExistingUniquecode_parent"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Find textbox");
		click4(doc_parentbuttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslistparentSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistparentSearchBydropdownDocumentTitle, "", "", "Document Title option");
		TimeUtil.shortWait();
		sendKeys(doc_parentfindtextbox, "Enter valid Document Title into 'Find' textbox.",
				testData.get("ExistingUniquecodeTitle_parent"),
				"<div><b>*</b> Document Title should be entered and displayed into a textbox.</div>",
				"Unique Code.</div>", "Find textbox");
		click4(doc_parentbuttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslistparentSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistParentSearchBydropdownUniquecode, "", "", "Unique Code option");
		sendKeys(doc_parentfindtextbox, "Enter valid Unique Code into 'Find' textbox.",
				testData.get("ExistingUniquecode_parent"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Find textbox");
		click4(doc_parentbuttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslist_UniqueCode, "<div><b>*</b> Add button should be enabled.</div>",
				"Add button is enabled.</div>", "Unique Code value radio button");

		click4(uniquecode_hyperlink, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Unique Code hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();
		click4(mainDocHyperLink, "<div><b>*</b> Main Document preview should be displayed.",
				"<div><b>*</b> Main document preview is displayed.", "Main Document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
//		click4(parentreferenceDocHyperLink, "<div><b>*</b> Parent Reference Document preview should be displayed.",
//				"<div><b>*</b> Parent Reference document preview is displayed.", "Parent Reference Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click4(referenceDocHyperLink, "<div><b>*</b> Reference Document preview should be displayed.",
//				"<div><b>*</b> Reference document preview is displayed.", "Reference Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
		click4(previewCloseicon,
				"<div><b>*</b> Document preview should be closed.</div><div><b>*</b> Documents List(s) window should be displayed.</div>",
				"<div><b>*</b> Document preview is closed.</div><div><b>*</b> Documents List(s) window is displayed.</div>",
				"Document preview close icon");
		switchToBodyFrame(driver);

		click4(documentslist_parentUniqueCodeAddbutton,
				"<div><b>*</b> Documents List(s) window should be closed.</div><div><b>*</b> Screen should be redirect to Parent Reference Document window with selected document unique code</div>",
				"<div><b>*</b> Documents List(s) window is closed.</div><div><b>*</b> Screen redirect to Parent Reference Document window with selected document unique code.</div>",
				"Add button");

		click4(parentdocumentslist_UniqueCodeAddbutton,
				"<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div><div><b>*</b> Selected Parent Reference Document should be added.</div>",
				"<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div><div><b>*</b> Selected Parent Reference Document is added.</div>",
				"Add button");

		highLightEle(driver, lblDistDep, "Department Label", test);
		highLightEle(driver, valDistDep, valDistDep.getText(), test);
		highLightEle(driver, btnAddItemDistDept, "Add Item button", test);
		click2(btnAddItemDistDept, "Click Add Item button of Distribution - Departments.",
				"<div><b>*</b> Add Item button of Distribution - Departments should be clicked.</div>"
						+ "<div><b>*</b> Department List window should be displayed.</div>",
				"Add Item button of Distribution - Departments."
						+ "<div><b>*</b> Department List window is displayed.</div>",
				"Add Item button");
		highLightEle(driver, titleDeptList, "Depatment Title List", test);

//			click4(btnRemove,
//					"<div><b>*</b> Add button should be displayed.</div>"
//							+ "<div><b>*</b> Selected Items and Clear All coloums should be disappered.</div>"
//							+ "<div><b>*</b> Add button should be disabled.</div>",
//					"<div><b>*</b> Add button is displayed.</div>"
//							+ "<div><b>*</b> Selected Items and Clear All coloums is disappered.</div>"
//							+ "<div><b>*</b> Add button is disabled.</div>",
//					"Remove button");
		highLightEle(driver, btnDepartmentslist_advanceSearch, "Advanced Search button", test);
		highLightEle(driver, btn_Close_Department_List, "Close button", test);
		click2(btnDepartmentslist_advanceSearch, "Click Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Seach icon");
		click2(btnDepartmentslist_advanceSearch, "Again click Advanced Search icon.",
				"<div><b>*</b> Advanced Search icon should be clicked."
						+ "<div><b>*</b> All the search filter options should be displayed.",
				"Advanced Search icon." + "<div><b>*</b> All the search filter options are displayed.",
				"Advanced Search icon");
		highLightEle(driver, iconSearch, "Search Icon", test);
////			click2(iconSearch, "Click on 'Serach This Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
////					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
//			highLightEle(driver, txtBoxDeptGlobalsearch, "Globel Search Textbox", test);
//			sendKeys(txtBoxDeptGlobalsearch, "Enter valid data into the 'Search This Page' Search textbox.",
//					txtFindDeptList,
		//
//					"Entered data should be displayed in the 'Search This Page' Search textbox.",
		//
//					"Unique code", "Unique code");
		TimeUtil.shortWait();

		try {

			if (driver.findElement(By.xpath("//select[@id='Preparation_SelRepDom_selectDdl']/preceding-sibling::label"))
					.isDisplayed()) {
				highLightEle(driver, lblSearchByDeptList, "Search By", test);
				click2(searchboxDD_Departments, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
						"Search By Dropdown");
			} else {
				click2(btnDepartmentslist_advanceSearch, "Click on Advamced Search icon.",
						CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
						"Advanced Search icon");
				highLightEle(driver, lblSearchByDeptList, "Search By", test);
				click2(searchboxDD_Departments, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
						"Search By Dropdown");
			}
		} catch (Exception e) {

		}

		highLightEle(driver, dd_UniqueCode, "Uniquecode Dropdown", test);
		highLightEle(driver, dd_DepartmentName, "Department Name Dropdown", test);
		click2(dd_UniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed", "Unique Code option");
		highLightEle(driver, lblFind, "Find Label", test);
		highLightEle(driver, txtFind, "Find Textbox", test);
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),

				"Entered Unique Code should be displayed in the Find textbox.",

				"Unique Code", "Unique Code");
		highLightEle(driver, lblRecordLimit, "Record Limit Label", test);
		highLightEle(driver, txtRcedLimit, "Record Limit Text", test);
		highLightEle(driver, btnApplyDeptList, "Apply button", test);
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
				"Search By Dropdown");
		click2(dd_DepartmentName, "Click on Department Name option.",
				"<div><b>*</b> Department Name option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Department Name option." + "<div><b>*</b> Find textbox is displayed", "Department Name option");
		highLightEle(driver, lblFind, "Find Label", test);
		highLightEle(driver, txtFind, "Find Textbox", test);
		sendKeys(txtFind, "Enter valid Department Name into Find textbox.", testData.get("txtFindDeptName"),
				"Entered Department Name should be displayed in the Find textbox.", "Department Name",
				"Department Name");
		highLightEle(driver, lblRecordLimit, "Record Limit Label", test);
		highLightEle(driver, txtRcedLimit, "Record Limit Text", test);
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, btnAdd, "Add button", test);
		click2(btnAdd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Remove button should be displayed.</div>"
						+ "<div><b>*</b> 'Selected Items' and 'Clear All' coloumns should be displayed.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"Add button." + "<div><b>*</b> Remove button is displayed.</div>"
						+ "<div><b>*</b> 'Selected Items' and 'Clear All' coloumns are displayed.</div>"
						+ "<div><b>*</b> Add button is enabled.</div>",
				"Add button");
		highLightEle(driver, btnRemove, "Remove button", test);
		highLightEle(driver, lblSelectditems, "Selected Items Label", test);
		highLightEle(driver, lblClrAll, "Clear All Label", test);
		highLightEle(driver, btnAdd2, "Add button", test);
		highLightEle(driver, btnRemove2, "Remove button", test);
		click2(btnAdd2, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b>  Department List window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b>  Department List is window closed.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, lblDeptName, "Derpartment Name Label", test);
		highLightEle(driver, valDeptName, valDeptName.getText(), test);
		highLightEle(driver, lblNoOfCopies, "No Of Copies Label", test);
		highLightEle(driver, valNoOfCopies, valNoOfCopies.getText(), test);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", lblAllowToView);
		highLightEle(driver, lblAllowToView, "Allow To View Label", test);
		highLightEle(driver, lblMargins, "Margins Label", test);
		highLightEle(driver, lblTop, "Top Label", test);
		highLightEle(driver, valTop, valTop.getText(), test);
		highLightEle(driver, lblBottom, "Buttom Label", test);
		highLightEle(driver, valBottom, valBottom.getText(), test);
		highLightEle(driver, lblLeft, "Left Label", test);
		highLightEle(driver, valLeft, valLeft.getText(), test);
		highLightEle(driver, lblRight, "Right Label", test);
		highLightEle(driver, valRight, valRight.getText(), test);
		highLightEle(driver, lblHeadFromTop, "HeadFromTop Label", test);
		highLightEle(driver, valHeadFromTop, valHeadFromTop.getText(), test);
		highLightEle(driver, lblfooterFromBottom, "Footer From bottom Label", test);
		highLightEle(driver, valFooterFromBottom, valFooterFromBottom.getText(), test);
		highLightEle(driver, lblPageSize, "Page Size Label", test);
		highLightEle(driver, valPazeSize, valPazeSize.getText(), test);
		highLightEle(driver, lblFormat, "Format Label", test);
		highLightEle(driver, valFormat, valFormat.getText(), test);
		click2(valFormat, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		TimeUtil.shortWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
				"Close icon." + "<div><b>*</b> Format Preview window is closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
				"Close icon");
		highLightEle(driver, lblWorkFlow, "WorkFlow Label", test);
		highLightEle(driver, valWorkFlow, valWorkFlow.getText(), test);
		highLightEle(driver, btn_AddItem_Preparation_Workflow, "AddItem_Preparation_Workflow button", test);
		scrollToViewElement(btn_AddItem_Preparation_Workflow);
		click2(btn_AddItem_Preparation_Workflow, "Click on Add Item button of Workflow.",
				"<div><b>*</b> Add Item button of Workflow should be clicked."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"Add Item button of Workflow." + "<div><b>*</b> Workflow List window is displayed.",
				"Add Item button of Workflow");
		highLightEle(driver, lblWorkFlowList, "WorkFlow List Label", test);
		highLightEle(driver, SearchIcon_Workflow_List, "SearchIcon_Workflow_List", test);
		highLightEle(driver, btn_AdvanceSearch_WorkFlowList, "Advanced Search button", test);
		highLightEle(driver, btn_CloseWorkFlowList, "CloseWork FlowList button", test);
		highLightEle(driver, SearchIcon_Workflow_List, "SearchIcon_Workflow_List", test);
		click2(btn_AdvanceSearch_WorkFlowList, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search icon");
		click2(btn_AdvanceSearch_WorkFlowList, "Again click Advanced Search icon.",
				"<div><b>*</b> Advanced Search icon should be clicked."
						+ "<div><b>*</b> All the search filter options should be displayed.",
				"Advanced Search icon." + "<div><b>*</b> All the search filter options are displayed.",
				"Advanced Search icon");
		highLightEle(driver, btn_CloseWorkFlowList, "CloseWork FlowList button", test);
		click2(SearchIcon_Workflow_List, "Click on 'Search This Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		if (global_searchArea_WorkFlow_list.isDisplayed()) {
			sendKeys(global_searchArea_WorkFlow_list, "Enter valid data into 'Search This Page' search textbox.",
					testData.get("likeBoxWorkFlow"),
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");

		} else {
			click2(SearchIcon_Workflow_List, "Click on 'Search This Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search This Page icon");
			TimeUtil.shortWait();
			waitForElementVisibile(global_searchArea_WorkFlow_list);
			sendKeys(global_searchArea_WorkFlow_list, "Enter valid data into 'Search This Page' search textbox.",
					testData.get("likeBoxWorkFlow"),
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");
		}

		try {

			if (driver.findElement(By.xpath(
					"//div[@id='Preparation_Workflow_filterpanel']/div/div/label/following::span/following::span[@class='select2-selection__arrow']"))
					.isDisplayed()) {
				highLightEle(driver, searchboxDD_WorkFlowList, "Searchbox WorkFlowList Dropdown", test);
				click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
						"Search By Dropdown");
			} else {
				click2(btn_AdvanceSearch_WorkFlowList, "Click on Advanced search icon.",
						CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
						"Advanced Search icon");
				click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
						"Search By Dropdown");
			}
		} catch (Exception e) {

		}

		highLightEle(driver, dd_Unique_Code_WorkFlowList, "Unique_Code_WorkFlowList Dropdown", test);
		highLightEle(driver, dd_Title_WorkFlowList, "Title WorkFlow List Dropdown", test);
		highLightEle(driver, dd_Unique_Code_WorkFlowList, "Unique_Code_WorkFlowList Dropdown", test);
		click2(dd_Unique_Code_WorkFlowList, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed.", "Unique Code option");
		highLightEle(driver, lblLikeWorkFlow, "Workflow Like Label", test);
		highLightEle(driver, txtBox_WorkFlowList, "WorkFlow List Textbox", test);
		sendKeys(txtBox_WorkFlowList, "Enter valid  Unique Code into Find textbox.", testData.get("likeBoxWorkFlow"),
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		highLightEle(driver, lblRecordLimitWorkFlow, "RecordLimitWorkFlow Label", test);
		highLightEle(driver, valRecordLimitWorkFlow, valRecordLimitWorkFlow.getText(), test);
		highLightEle(driver, btn_Apply_WorkFlowList, "Apply button", test);
		highLightEle(driver, searchboxDD_WorkFlowList, "Searchbox Dropdown", test);
		click2(btn_Apply_WorkFlowList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
				"Search By Dropdown");
		highLightEle(driver, dd_Title_WorkFlowList, "Title Workflow List Dropdown", test);

		click2(dd_Title_WorkFlowList, "Click on Title option.",
				"<div><b>*</b> Title option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Title option." + "<div><b>*</b> Find textbox is displayed.", "Title option");
		highLightEle(driver, SearchIcon_Workflow_List, "SearchIcon_Workflow_List", test);

		highLightEle(driver, lblLikeWorkFlow, "WorkFlow Like box", test);
		highLightEle(driver, txtBox_WorkFlowList, "Box_WorkFlowList Textbox", test);
		sendKeys(txtBox_WorkFlowList, "Enter valid Title into Find textbox.", testData.get("likeBoxWorkFlow"),
				"Entered Title should be displayed in the Find textbox.", "Title", "Title");
		highLightEle(driver, lblRecordLimitWorkFlow, "RecordLimitWorkFlow Label", test);
		highLightEle(driver, valRecordLimitWorkFlow, valRecordLimitWorkFlow.getText(), test);
		highLightEle(driver, btn_Apply_WorkFlowList, "Apply button", test);
		click2(btn_Apply_WorkFlowList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		highLightEle(driver, rdo_Button_SelectUser_WorkFlow, "SelectUser_WorkFlow button Radio button", test);
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		click2(selectDisplayedRecord_WorkFlowList, "Click on Work Flow hyperlink displayed based on search criteria.",
				"<div><b>*</b> Work Flow hyperlink displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"Work Flow hyperlink");
		highLightEle(driver, lblworkFlowDetails, "WorkFlowDetails Label", test);
		highLightEle(driver, btncrossWorkFlowDetails, "CrossWorkFlowDetails button", test);
		highLightEle(driver, lblNoOfReviews, "NoOfReviews Label", test);
		highLightEle(driver, valNoOfReviews, valNoOfReviews.getText(), test);
		highLightEle(driver, lblNoOfApprovals, "NoOfApprovals Label", test);
		highLightEle(driver, valNoOfApprovals, valNoOfApprovals.getText(), test);
		highLightEle(driver, lblApproverGroupList, "ApproverGroupList Label", test);
		highLightEle(driver, lblUserGroupCode, "UserGroupCode Label", test);
		highLightEle(driver, workFlowDetlblUserName, "WorkFlowDetlblUserName", test);
		highLightEle(driver, workFlowDetlblRole, "WorkFlowDepartmentRole Label", test);
		highLightEle(driver, workFlowDetname1, workFlowDetname1.getText(), test);
		highLightEle(driver, workFlowDetname2, workFlowDetname2.getText(), test);
//			highLightEle(driver, workFlowDetname3, workFlowDetname3.getText(), test);
//				highLightEle(driver, workFlowDetname4, workFlowDetname4.getText(), test);
//				highLightEle(driver, workFlowDetname5, workFlowDetname5.getText(), test);
//				highLightEle(driver, workFlowDetname6, workFlowDetname6.getText(), test);
		highLightEle(driver, btnCancelWorkFlowDet, "CancelWorkFlowDepartment", test);
		click2(btncrossWorkFlowDetails, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");
		click2(rdo_Button_SelectUser_WorkFlow, "click on Radio button of workflow.",
				"Radio button of workflow should be clicked.", "Radio button of workflow is clicked.",
				"Radio button of workflow");
		highLightEle(driver, btn_Cancel_UserWorkFlow, "Cancel_UserWorkFlow button", test);
		highLightEle(driver, btn_Add_UserWorkFlow, "Add button", test);
		click2(btn_Add_UserWorkFlow, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Document Preparation Registration initiation screen is displayed.",
				"Add button");
		scrollToViewElement(docPrepReqapproverAddItem);
		highLightEle(driver, lblApproverTitle, "Approval Title Label", test);
		highLightEle(driver, docPrepReqapproverAddItem, "Add Item", test);
		click2(docPrepReqapproverAddItem, "Click on 'Add Item' button of 'Approver-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(add_ItemSingle_User, "Click on Incharge 'Add Item' button.",
				"<div><b>*</b> Incharge 'Add Item' button should be clicked.</div> "
						+ "<div><b>*</b> Users List window should be displayed.</div>",
				"Incharge 'Add Item' button.</div>" + "<div><b>*</b> Users List window is displayed.</div>",
				"Incharge Add Item button");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightEle(driver, lblUserListHeadingSingleUser, "lblUserListHeadingSingleUser", test);
		waitForElementVisibile(btn_Close_User_list);
		highLightEle(driver, btn_Close_User_list, "btn_Close_User_list", test);
		highLightEle(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
//				highLightEle(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> 'Search by Dropdown' should be clicked.</div>"
						+ "<div><b>*</b> The options to search with 'User Name' and 'Role' should be displayed.</div>",
				"'Search By Dropdown'.</div>" + "<div><b>*</b> The options to search with 'User Name and 'Role' "
						+ "are displayed.",
				"Search By Dropdown");
		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		highLightEle(driver, dd_SelectUserLIst_ByRole, "dd_SelectUserLIst_ByRole", test);
		click2(dd_SelectUserLIst_ByRole, "Click on 'Role' option.",
				"<div><b>*</b> 'Role' option should be clicked." + "<div><b>*</b> Find textbox should be displayed.",
				"'Role' option." + "<div><b>*</b> Find textbox is displayed.", "Role option");
		sendKeys(txtBox_UserList, "Enter valid Role into Find textbox.", Constants.role320_ST,
				"Entered data should be displayed in the Find textbox.", "'Role'.", "Role");
		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.<div><b>*</b> The options to search with "
						+ "'User Name' and 'Role' " + "should be displayed.",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with 'User Name' and 'Role' are displayed.",
				"Search By Dropdown");
//				highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		click2(dd_SelectUserLIst_ByUser, "Click on 'User Name' option.",
				"<div><b>*</b> 'User Name' option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"'User Name' option." + "<div><b>*</b> Find textbox is displayed.", "User Name option");
//				highLightEle(driver, txtBox_UserList, "Userlist textbox", test);
		sendKeys(txtBox_UserList, "Enter valid User Name into the Find textbox.", Constants.users320_ST,
				"Entered User Name should be displayed in the Find textbox.", "User Name.", "User Name");
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
//				click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
//						"<div><b>*</b> Search by Dropdown should be clicked.<div><b>*</b> 'User Name' and 'Role' options should be displayed.",
//						"Search By Dropdown.</div>" + "<div><b>*</b> 'User Name' and 'Role' options are displayed.",
//						"Search By Dropdown");
		waitForElementVisibile(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click2(rdo_Button_SelectUserSingle, "Click on radio button to select the user.",
				"<div><b>*</b> Radio button should be clicked to select the user.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button to select the user." + "<div><b>*</b> Add button is enabled.</div>",
				"Radio button to select the user");
		highLightEle(driver, btn_cancel, "btn_cancel", test);
		highLightEle(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		click2(btn_Close_User_list, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> Workflow Selection window is displayed.</div>", "Close icon");
		TimeUtil.shortWait();
		click2(rdoAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		highLightEle(driver, lblReviewOrApproverGroup, "lblReviewOrApproverGroup", test);
//				highLightEle(driver, approverGroupName, "approverGroupName", test);
		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		highLightEle(driver, lblUserList, "lblUserList.", test);
		highLightEle(driver, btnClosePopUp, "btnClosePopUp.", test);
		highLightEle(driver, lblUserName, "lblUserName.", test);
		highLightEle(driver, lblRole, "lblRole.", test);
		highLightEle(driver, name1, name1.getText(), test);
		highLightEle(driver, name2, name2.getText(), test);

//			highLightEle(driver, name3, name3.getText(), test);
//				highLightEle(driver, name4, name4.getText(), test);
//				highLightEle(driver, name5, name5.getText(), test);
//				highLightEle(driver, name6, name6.getText(), test);
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Add button");
//		highLightEle(driver, lblChngUpldExtrnlDoc, "Change Upload External Document", test);
//		highLightEle(driver, rdoYes, "Yes Radio button", test);
//		highLightEle(driver, rdoNo, "No Radio button", test);
//		click4(rdoYes, "<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
//				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
//				"Yes radio button of Change Upload External Document");
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		scrollToViewElement(choosefileUpldFile);
		FileUploadWithSendKeys(Eternaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages") );
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
				FileUploadWithSendKeys(Sourcedoc_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

//// scroll();
//scrollDownMethodUsingFor();
//scrollUpMethodUsingFor();
//TimeUtil.shortWait();
//scrollDownMethodUsingFor();
//scrollUpMethodUsingFor();

		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();

		highLightEle(driver, btnCloseRunTimePreview, "Close RunTime Preview button", test);
		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil. mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");

//				Selecting Associate document

		highLightEle(driver, selectingSecondDocument, "Selecting SecondDocument", test);
		click2(selectingSecondDocument, "Click on Associate Document.",

				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Associate Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Associate Document");
		highLightEle(driver, headingMainPage, headingMainPage.getText(), test);
		highLightEle(driver, lbluniqCode, "Uniquecode Label", test);
		highLightEle(driver, valuniqcode, valuniqcode.getText(), test);
		highLightEle(driver, lblDocTitle, "Document Title Label", test);
		highLightEle(driver, valDocTitle, valDocTitle.getText(), test);
//				highLightEle(driver, lblChangeContronNum1, "Change Contron Number1 Label", test);
//				sendText(txtChangeControlNum1, chngControlNum, chngControlNum);

		// ..........................,......... // Parent And Reference Document
		// //,..................................................................

		click4(addIteamReferenceDocument, "<div><b>*</b> Reference Document(s) window should be displayed.</div>",
				"<div><b>*</b> Reference Document(s) window is displayed.</div>",
				"Reference Document(s) Add Iteam button");

		highLightEle(driver, labelReferenceDocument, "ReferenceDocument Label", test);
		highLightEle(driver, labelReferenceDocument, "ReferenceDocument Label", test);
		TimeUtil.shortWait();
		sendKeys(numberofReferenceDocumentstextbox,
				"<div><b>*</b> Enter valid No. of Reference Document(s) number into the 'No. of Reference Document(s) number' textbox.</div><div><b>*</b> Click somewhere in the Reference Document(s) window.</div> <div><b>*</b> Select Document Add Iteam button should be displayed.</div>",
				testData.get("NoofRefdoc"),
				"Entered No. of Reference Document(s)Number should be displayed in the 'No. of Reference Document(s) number' textbox.</div><div><b>*</b> Click somewhere in the Reference Document(s) window.</div> <div><b>*</b> Select Document Add Iteam button should be displayed.</div>",
				"No. of Reference Document(s) number", "No. of Reference Document(s) number");
		click(labelReferenceDocument, "Click");
		highLightEle(driver, labelDocument1, "Document Label", test);
		highLightEle(driver, labelselectdocument, "Select Document Label", test);
		click4(selectDocumentAddIteam, "<div><b>*</b> Document Repository List window should be displayed.</div>",
				"<div><b>*</b> Document Repository List window is displayed.</div>", "Select Document Add Item button");
		highLightEle(driver, labelDocuemntRepositoryList, "Document Repository Label", test);
//		TimeUtil.shortWait();
//		if (textboxClientSearch.isDisplayed()) {
//			sendKeys(textboxClientSearch, "Enter valid Document Repository ID into 'Search this Page' search textbox.",
//					testData.get("findRepositorySection"),
//					"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
//					"Document Repository ID.</div>", "Search this page textbox");
//		} else {
//			click2(iconClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
//					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
//			TimeUtil.shortWait();
//			sendKeys(textboxClientSearch, "Enter valid Document Repository ID into 'Search this Page' search textbox.",
//					testData.get("findRepositorySection"),
//					"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
//					"Document Repository ID.</div>", "Search this page textbox");
//		}
		highLightEle(driver, iconAdvancedSearch, "Advanced Search button", test);
		click2(iconAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(iconAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		click4(dropdownSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownDocumentRepositoryID, "", "", "Document Repository Id option");
		sendKeys(findtextbox, "Enter valid Document Repository ID into 'Find' textbox.",
				testData.get("findRepositorySection"),
				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
				"Document Repository ID.</div>", "Find textbox");
		click4(buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(dropdownSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownTitle, "", "", "Title Id option");
		TimeUtil.shortWait();
		sendKeys(findtextbox, "Enter valid 'Title' into 'Find' textbox.", testData.get("findRepositorySectionTitle"),
				"<div><b>*</b> Title should be entered and displayed into a textbox.</div>", "Title.</div>",
				"Find textbox");
		click4(buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click4(dropdownSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownDocumentRepositoryID, "", "", "Document Repository Id option");
		TimeUtil.shortWait();
		sendKeys(findtextbox, "Enter valid Document Repository ID into 'Find' textbox.",
				testData.get("findRepositorySection"),
				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
				"Document Repository ID.</div>", "Find textbox");
		click4(buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();

		click4(valueDocumentRepositoryId, "<div><b>*</b> Section List window should be displayed.</div>",
				"Section List screen is displayed.</div>", "Document Repository Id value");
		highLightEle(driver, labelsSectionslist, "Sectionslist Label", test);
		click4(valueSectionsid, "<div><b>*</b> Document Type List window should be displayed.</div >",
				"<div><b>*</b> Document Type List window is displayed.</div>", "Section Id value");

//		if (documenttypelistclienttextbox.isDisplayed()) {
//			sendKeys(documenttypelistclienttextbox, "Enter valid Document Type into 'Search this Page' search textbox.",
//					testData.get("document_Type"),
//					"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//					"Document Type.</div>", "Search this page textbox");
//		} else {
//			click2(documenttypelistclienticon, "Click on 'Search this Page' icon.",
//					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//					"Search this page icon");
//			TimeUtil.shortWait();
//			sendKeys(documenttypelistclienttextbox, "Enter valid Document Type into 'Search this Page' search textbox.",
//					testData.get("document_Type"),
//					"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//					"Document Type.</div>", "Search this page textbox");
//		}

		highLightEle(driver, valuedocumenttypelist, "DocumentType value", test);
		click4(valuedocumenttypelistvalue, "<div><b>*</b> Documents List(s) window should be displayed.</div>",
				"<div><b>*</b> Documents List(s) window is displayed.</div>", "Document Type value");
		click2(documentslistClientsearchhicon, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		TimeUtil.shortWait();
		sendKeys(documentslistClientsearchhtextbox, "Enter valid Unique Code into 'Search this Page' search textbox.",
				testData.get("ExistingUniquecode"),
				"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
				"Document Type.</div>", "Search this page textbox");
		click2(documentslistAdvancedSeachIcon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(documentslistAdvancedSeachIcon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search button");
		click4(documentslistSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistSearchBydropdownUniquecode, "", "", "Document Repository Id option");
		sendKeys(doc_findtextbox, "Enter valid Unique Code into 'Find' textbox.", testData.get("ExistingUniquecode"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Find textbox");
		click4(doc_buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslistSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistSearchBydropdownDocumentTitle, "", "", "Document Repository Id option");
		sendKeys(doc_findtextbox, "Enter valid Document Title into 'Find' textbox.",
				testData.get("ExistingUniquecodeTitle"),
				"<div><b>*</b> Document Title should be entered and displayed into a textbox.</div>",
				"Unique Code.</div>", "Find textbox");
		click4(doc_buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslistSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistSearchBydropdownUniquecode, "", "", "Document Repository Id option");
		sendKeys(doc_findtextbox, "Enter valid Unique Code into 'Find' textbox.", testData.get("ExistingUniquecode"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Find textbox");
		click4(doc_buttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");

		click4(uniquecode_hyperlink, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Unique Code hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();
		click4(mainDocHyperLink, "<div><b>*</b> Main Document preview should be displayed.",
				"<div><b>*</b> Main document preview is displayed.", "Main Document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
//		click4(parentreferenceDocHyperLink, "<div><b>*</b> Parent Reference Document preview should be displayed.",
//				"<div><b>*</b> Parent Reference document preview is displayed.", "Parent Reference Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click4(referenceDocHyperLink, "<div><b>*</b> Reference Document preview should be displayed.",
//				"<div><b>*</b> Reference document preview is displayed.", "Reference Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
		click4(previewCloseicon,
				"<div><b>*</b> Document preview should be closed.</div><div><b>*</b> Documents List(s) window should be displayed.</div>",
				"<div><b>*</b> Document preview is closed.</div><div><b>*</b> Documents List(s) window is displayed.</div>",
				"Document preview close icon");
		switchToBodyFrame(driver);
		click4(documentslist_UniqueCode, "<div><b>*</b> Add button should be enabled.</div>",
				"Add button is enabled.</div>", "Unique Code value radio button");
		click4(documentslist_UniqueCodeAddbutton,
				"<div><b>*</b> Documents List(s) window should be closed.</div><div><b>*</b> Screen should be redirect to Reference Document(s) window with selected document unique code</div>",
				"<div><b>*</b> Documents List(s) window is closed.</div><div><b>*</b> Screen redirect to Reference Document(s) window with selected document unique code.</div>",
				"Add button");
		click4(referecedocumentslist_UniqueCodeAddbutton,
				"<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div><div><b>*</b> Selected Reference Document(s) should be added.</div>",
				"<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div><div><b>*</b> Selected Reference Document(s) is added.</div>",
				"Add button");

		// Parent Document.............................//

		click4(parent_Addbutton, "<div><b>*</b> Parent Reference Document window should be displayed.</div>",
				"<div><b>*</b> Parent Reference Document window is displayed.</div>",
				"Parent Reference Document Add Iteam button");

//				highLightEle(driver, labelReferenceDocument, "ReferenceDocument Label", test);
//				highLightEle(driver, labelReferenceDocument, "ReferenceDocument Label", test);
//				TimeUtil.shortWait();
//				sendKeys(numberofReferenceDocumentstextbox,
//						"<div><b>*</b> Enter valid No. of Reference Document(s) number into the 'No. of Reference Document(s) number' textbox.</div><div><b>*</b> Click somewhere in the Reference Document(s) window.</div> <div><b>*</b> Select Document Add Iteam button should be displayed.</div>",
//						testData.get("NoofRefdoc"),
//						"Entered No. of Reference Document(s)Number should be displayed in the 'No. of Reference Document(s) number' textbox.</div><div><b>*</b> Click somewhere in the Reference Document(s) window.</div> <div><b>*</b> Select Document Add Iteam button should be displayed.</div>",
//						"No. of Reference Document(s) number", "No. of Reference Document(s) number");
//				click(labelReferenceDocument, "Click");
//				highLightEle(driver, labelDocument1, "Document Label", test);
//				highLightEle(driver, labelselectdocument, "Select Document Label", test);
		click4(selectparentDocumentAddIteam, "<div><b>*</b> Document Repository List window should be displayed.</div>",
				"<div><b>*</b> Document Repository List window is displayed.</div>", "Select Document Add Item button");
		highLightEle(driver, labelparentDocuemntRepositoryList, "Document Repository Label", test);
		TimeUtil.shortertWait();

//		if (textboxparentClientSearch.isDisplayed()) {
//			sendKeys(textboxparentClientSearch,
//					"Enter valid Document Repository ID into 'Search this Page' search textbox.",
//					testData.get("findRepositorySection"),
//					"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
//					"Document Repository ID.</div>", "Search this page textbox");
//		}
//
//		else {
//			click2(iconparentClientSearch, "Click on 'Search this Page' icon.",
//					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//					"Search this page icon");
//			TimeUtil.shortWait();
//			sendKeys(textboxparentClientSearch,
//					"Enter valid Document Repository ID into 'Search this Page' search textbox.",
//					testData.get("findRepositorySection"),
//					"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
//					"Document Repository ID.</div>", "Search this page textbox");
//		}

		highLightEle(driver, iconparentAdvancedSearch, "Advanced Search button", test);
		click2(iconparentAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(iconparentAdvancedSearch, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search button");
		click4(dropdownparentSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownDocumentRepositoryID, "", "", "Document Repository Id option");
		sendKeys(parentfindtextbox, "Enter valid Document Repository ID into 'Find' textbox.",
				testData.get("findRepositorySection"),
				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
				"Document Repository ID.</div>", "Find textbox");
		click4(buttonApplyparent, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(dropdownparentSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownTitle, "", "", "Title Id option");
		TimeUtil.shortWait();
		sendKeys(parentfindtextbox, "Enter valid 'Title' into 'Find' textbox.",
				testData.get("findRepositorySectionTitle"),
				"<div><b>*</b> Title should be entered and displayed into a textbox.</div>", "Title.</div>",
				"Find textbox");
		click4(buttonApplyparent, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click4(dropdownparentSearchBy,
				"<div><b>*</b> Option to select 'Document Repository Id' and 'Title' should be available.</div>",
				"<div><b>*</b> 'Document Repository Id' and 'Title' options are available.</div>",
				"Search By dropdown");
		click4(dropdownDocumentRepositoryID, "", "", "Document Repository Id option");
		TimeUtil.shortWait();
		sendKeys(parentfindtextbox, "Enter valid Document Repository ID into 'Find' textbox.",
				testData.get("findRepositorySection"),
				"<div><b>*</b> Document Repository ID should be entered and displayed into a textbox.</div>",
				"Document Repository ID.</div>", "Find textbox");
		click4(buttonApplyparent, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		TimeUtil.shortWait();
		click4(valueDocumentRepositoryId, "<div><b>*</b> Section List window should be displayed.</div>",
				"Section List screen is displayed.</div>", "Document Repository Id value");
		highLightEle(driver, labelsSectionslist, "Sectionslist Label", test);
		click4(valueSectionsid, "<div><b>*</b> Document Type List window should be displayed.</div>",
				"<div><b>*</b> Document Type List window is displayed.</div>", "Section Id value");

//		if (documenttypeparentlistclienttextbox.isDisplayed()) {
//			sendKeys(documenttypeparentlistclienttextbox,
//					"Enter valid Document Type into 'Search this Page' search textbox.", testData.get("document_Type"),
//					"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//					"Document Type.</div>", "Search this page textbox");
//		} else {
//			click2(documenttypeparentlistclienticon, "Click on 'Search this Page' icon.",
//					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//					"Search this page icon");
//			TimeUtil.shortWait();
//			sendKeys(documenttypeparentlistclienttextbox,
//					"Enter valid Document Type into 'Search this Page' search textbox.", testData.get("document_Type"),
//					"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
//					"Document Type.</div>", "Search this page textbox");
//		}
//				highLightEle(driver, valuedocumenttypelist, "DocumentType value", test);
		click4(valuedocumenttypelistvalue, "<div><b>*</b> Documents List(s) window should be displayed.</div>",
				"<div><b>*</b> Documents List(s) window is displayed.</div>", "Document Type value");
		click2(documentslistparentClientsearchhicon, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		TimeUtil.shortWait();
		sendKeys(documentslistClientsearchhtextbox, "Enter valid Unique Code into 'Search this Page' search textbox.",
				testData.get("ExistingUniquecode_parent"),
				"<div><b>*</b> Document Type should be entered and displayed into a textbox.</div>",
				"Document Type.</div>", "Search this page textbox");
		click2(documentslistparentAdvancedSeachIcon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(documentslistparentAdvancedSeachIcon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search button");
		click4(documentslistparentSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		TimeUtil.shortWait();
		click4(documentslistParentSearchBydropdownUniquecode, "", "", "Document Repository Id option");
		sendKeys(doc_parentfindtextbox, "Enter valid Unique Code into 'Find' textbox.",
				testData.get("ExistingUniquecode_parent"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Find textbox");
		click4(doc_parentbuttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslistparentSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistparentSearchBydropdownDocumentTitle, "", "", "Document Title option");
		sendKeys(doc_parentfindtextbox, "Enter valid Document Title into 'Find' textbox.",
				testData.get("ExistingUniquecodeTitle_parent"),
				"<div><b>*</b> Document Title should be entered and displayed into a textbox.</div>",
				"Unique Code.</div>", "Find textbox");
		click4(doc_parentbuttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		click4(documentslistparentSearchBydropdown,
				"<div><b>*</b> Option to select 'Unique Code' and 'Document Title' should be available.</div>",
				"<div><b>*</b> 'Unique Code' and 'Document Title' options are available.</div>", "Search By dropdown");
		click4(documentslistParentSearchBydropdownUniquecode, "", "", "Unique Code option");
		sendKeys(doc_parentfindtextbox, "Enter valid Unique Code into 'Find' textbox.",
				testData.get("ExistingUniquecode_parent"),
				"<div><b>*</b> Unique Code should be entered and displayed into a textbox.</div>", "Unique Code.</div>",
				"Find textbox");
		click4(doc_parentbuttonApply, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");

		click4(uniquecode_hyperlink, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Unique Code hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();
		click4(mainDocHyperLink, "<div><b>*</b> Main Document preview should be displayed.",
				"<div><b>*</b> Main document preview is displayed.", "Main Document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
//		click4(parentreferenceDocHyperLink, "<div><b>*</b> Parent Reference Document preview should be displayed.",
//				"<div><b>*</b> Parent Reference document preview is displayed.", "Parent Reference Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click4(referenceDocHyperLink, "<div><b>*</b> Reference Document preview should be displayed.",
//				"<div><b>*</b> Reference document preview is displayed.", "Reference Document hyperlink");
//		TimeUtil.mediumWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click4(previewCloseicon,
				"<div><b>*</b> Document preview should be closed.</div><div><b>*</b> Documents List(s) window should be displayed.</div>",
				"<div><b>*</b> Document preview is closed.</div><div><b>*</b> Documents List(s) window is displayed.</div>",
				"Document preview close icon");
		switchToBodyFrame(driver);
		click4(documentslist_UniqueCode, "<div><b>*</b> Add button should be enabled.</div>",
				"Add button is enabled.</div>", "Unique Code value radio button");
		click4(documentslist_parentUniqueCodeAddbutton,
				"<div><b>*</b> Documents List(s) window should be closed.</div><div><b>*</b> Screen should be redirect to Parent Reference Document window with selected document unique code</div>",
				"<div><b>*</b> Documents List(s) window is closed.</div><div><b>*</b> Screen redirect to Parent Reference Document window with selected document unique code.</div>",
				"Add button");

		click4(parentdocumentslist_UniqueCodeAddbutton,
				"<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div><div><b>*</b> Selected Parent Reference Document should be added.</div>",
				"<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div><div><b>*</b> Selected Parent Reference Document is added.</div>",
				"Add button");
		highLightEle(driver, lblDistDep, "Department Label", test);
		highLightEle(driver, valDist2, valDist2.getText(), test);
		highLightEle(driver, lblDeptName, "Department Name Label", test);
		highLightEle(driver, valDeptName, valDeptName.getText(), test);
		highLightEle(driver, lblNoOfCopies, "No Of Copies Label", test);
		highLightEle(driver, valNoOfCopies, valNoOfCopies.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", valAllowToViewAssociate1);
		highLightEle(driver, lblAllowToViewAssociate, "AllowToViewAssociate Label", test);
		highLightEle(driver, valAllowToViewAssociate1, valAllowToViewAssociate1.getText(), test);
		highLightEle(driver, lblMargins, "Margins Label", test);
		highLightEle(driver, lblTop, "Top Lable", test);
		highLightEle(driver, valTop, valTop.getText(), test);
		highLightEle(driver, lblBottom, "Bottom Label", test);
		highLightEle(driver, valBottom, valBottom.getText(), test);
		highLightEle(driver, lblLeft, "Left Label", test);
		highLightEle(driver, valLeft, valLeft.getText(), test);
		highLightEle(driver, lblRight, "Right Label", test);
		highLightEle(driver, valRight, valRight.getText(), test);
		highLightEle(driver, lblHeadFromTop, "Head From Top Label", test);
		highLightEle(driver, valHeadFromTop, valHeadFromTop.getText(), test);
		highLightEle(driver, lblfooterFromBottom, "Footer From Bottom Label", test);
		highLightEle(driver, valFooterFromBottom, valFooterFromBottom.getText(), test);
		highLightEle(driver, lblPageSize, "Page Size Label", test);
		highLightEle(driver, valPazeSize, valPazeSize.getText(), test);
		highLightEle(driver, lblFormat, "Formate Label", test);
		highLightEle(driver, valFormat, valFormat.getText(), test);
		click2(valFormat, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		TimeUtil.shortWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
				"Close icon." + "<div><b>*</b> Format Preview window is closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
				"Close icon");
		highLightEle(driver, lblWorkFlow, "Workflow Label", test);
		highLightEle(driver, valWorkFlowAssociate, valWorkFlowAssociate.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", lblApprovalAssignedToAssociate);
		highLightEle(driver, lblApprovalAssignedToAssociate, "valApprovalAssignedToAssociate Label", test);
		highLightEle(driver, valApprovalAssignedToAssociate, valApprovalAssignedToAssociate.getText(), test);
//		highLightEle(driver, lblChngUpldExtrnlDoc, "Change Upload External Document Label", test);
//		highLightEle(driver, rdoYes, "Yes Radio button", test);
//		highLightEle(driver, rdoNo, "No Radio button", test);
//		click4(rdoYes, "<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
//				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
//				"Yes radio button of Change Upload External Document");
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		scrollToViewElement(choosefileUpldFile);
		FileUploadWithSendKeys(Eternaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages") );
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
				FileUploadWithSendKeys(Sourcedoc_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
//		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		//// scroll();
		// scrollDownMethodUsingFor();
		// scrollUpMethodUsingFor();
		// TimeUtil.shortWait();
		// scrollDownMethodUsingFor();
		// scrollUpMethodUsingFor();

		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		highLightEle(driver, btnCloseRunTimePreview, "Close RunTime Preview button", test);
		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		
		TimeUtil.shortWait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_ST"), "<div><b>*</b> Document Preparation"
				+ " Group Submission Initiated Unique Code:{Unique Code} should be displayed as confirmation message.",
				"<div><b>*</b> Document Preparation"
						+ " Group Submission Initiated Unique Code:{Unique Code} is displayed as confirmation message.");

		Confirmationmsg2(confirmationHeadingApproval, confirmationTextApproval);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",

				"Done button");

	}

	public void DocumentPreparationApproval_320(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		highLightEle(driver, docManagerMenu, "Document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager Menu");
		highLightEle(driver, transMenu, "Transactions menu", test);
		click2(transMenu, "Click On Transactions Menu.",

				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		highLightEle(driver, eleMyTask, "MyTask", test);
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		switchToBodyFrame(driver);
		highLightEle(driver, lblMyTask, "MyTask Label", test);
		TimeUtil.shortWait();
		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");
		TimeUtil.shortWait();
		highLightEle(driver, btnClientSearch, "Client search button", test);
		click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
		waitForElementVisibile(txtBxSearchThisPage);
		String uniquecode = DocumentPreparationRequestRegistration_Approval_320V.mainDocUniqueCode;
//		String uniquecode="Diprolene_M313-000";
		sendKeys(txtBxSearchThisPage, "Enter valid data into the 'Search This Page' search textbox.", uniquecode,
				"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
				"Unique Code ");
		click2(btnAdvancedSearch, "Click on Advanced Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again click on Advanced Search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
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
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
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
		click2(ddAppDocTitle, "Click on Doc. Title option.",
				"<div><b>*</b> Doc. Title option should be clicked."
						+ "<div><b>*</b> Like textbox should be displayed.</div>",
				"Doc. Title option." + "<div><b>*</b> Like textbox is displayed.", "Doc. Title option");
		highLightEle(driver, txtLikeDocTitle, "Textbox Document Title.", test);
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into the Like textbox.", testData.get("docTitle"),
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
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
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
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
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
//			String uniquecode = DocumentPreparationRequest_Approval.mainDocUniqueCode;

		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Record appeared based on search criteria");
		click2(viewOrCommentHyperLink2, "Click on View Review Comment(s) hyperlink.",
				"View Review Comment(s) hyperlink should be clicked."
						+ "<div><b>*</b> Review Comments TrackSheet window should be displayed.",
				"View Review Comment(s) hyperlink."
						+ "<div><b>*</b> Review Comments TrackSheet window should be displayed.",
				"View Review Comment(s) hyperlink");
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, lblreviewcommentsTrackSheet, "Review Comments TrackSheet Label", test);
		highLightEle(driver, lblCycleNo, "Cycle No Label", test);
		highLightEle(driver, ddCycleNumber, "Cycle No Dropdown", test);
		click2(ddCycleNumber, "Click on Cycle No Dropdown.",
				"<div><b>*</b> Cycle No Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'All Cycles' and 'Cycle0' should be displayed.",
				"Cycle No Dropdown."
						+ "<div><b>*</b> The options to search with 'All Cycles' and 'Cycle0' are displayed.",
				"Cycle No Dropdown");
		click2(ddAllCycles, "Click on All Cycles option.",
				"<div><b>*</b> All Cycles option should be clicked."
						+ "<div><b>*</b> Review Comments Details should be displayed.",
				"All Cycles option." + "<div><b>*</b> Review Comments Details are displayed.", "All Cycles option");
		highLightEle(driver, lblMainDocTitle, "Main Document Label", test);
		highLightEle(driver, lblDocument_UniqueCode, "Document Unique Code Label", test);
		highLightEle(driver, valDocument_UniqueCode, valDocument_UniqueCode.getText(), test);
		highLightEle(driver, lblDocument_Title, "Document Title Label", test);
		highLightEle(driver, valDocument_Title, valDocument_Title.getText(), test);
		highLightEle(driver, maindocComments, maindocComments.getText(), test);
		highLightEle(driver, lblassociateDocument, "Associated Documents Label", test);
		highLightEle(driver, lblDocument_UniqueCode_Associate, "Associate Document Unique Code Label", test);
		highLightEle(driver, valDocument_UniqueCode_Associate, valDocument_UniqueCode_Associate.getText(), test);
		highLightEle(driver, lblDocument_Title_Associate, "Associate Document Title Label", test);
		highLightEle(driver, valDocument_Title_Associate, valDocument_Title_Associate.getText(), test);
		highLightEle(driver, associateComments, associateComments.getText(), test);
		highLightEle(driver, btnExportToExcel, "Export To Excel button", test);
		js.executeScript("arguments[0].scrollIntoView();", btnExportToExcel);
		highLightEle(driver, ddCycleNumber, "Cycle No Dropdown", test);
		click2(ddCycleNumber, "Click on Cycle No Dropdown.",
				"<div><b>*</b> Cycle No Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'All Cycles' and 'Cycle0' should be displayed.",
				"Cycle No Dropdown."
						+ "<div><b>*</b> The options to search with 'All Cycles' and 'Cycle0' are displayed.",
				"Cycle No Dropdown");
		click2(ddCycle0, "Click on Cycle0 option.",
				"<div><b>*</b> Cycle0 option should be clicked."
						+ "<div><b>*</b> Review Comments Details should be displayed.",
				"Cycle0 option." + "<div><b>*</b> Review Comments Details are displayed.", "Cycle0 option");
		highLightEle(driver, lblMainDocTitle, "Main Document Label", test);
		highLightEle(driver, lblDocument_UniqueCode, "Document Unique Code Label", test);
		highLightEle(driver, valDocument_UniqueCode, valDocument_UniqueCode.getText(), test);
		highLightEle(driver, lblDocument_Title, "Document Title Label", test);
		highLightEle(driver, valDocument_Title, valDocument_Title.getText(), test);
		highLightEle(driver, maindocComments, maindocComments.getText(), test);
		highLightEle(driver, lblassociateDocument, "Associated Documents Label", test);
		highLightEle(driver, lblDocument_UniqueCode_Associate, "Associate Document Unique Code Label", test);
		highLightEle(driver, valDocument_UniqueCode_Associate, valDocument_UniqueCode_Associate.getText(), test);
		highLightEle(driver, lblDocument_Title_Associate, "Associate Document Title Label", test);
		highLightEle(driver, valDocument_Title_Associate, valDocument_Title_Associate.getText(), test);
		highLightEle(driver, associateComments, associateComments.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", btnExportToExcel);
		highLightEle(driver, btnExportToExcel, "Export To Excel button", test);
		driver.switchTo().parentFrame();
		click2(btnCloseReviewComment, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked."
				+ "<div><b>*</b> Review Comments TrackSheet window should be closed."
				+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Review Comments TrackSheet window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, lblDecision, "Decision Label", test);
		highLightEle(driver, rdoApprove, "Approve Radio button", test);
		highLightEle(driver, rdoReturn, "Return Radio button", test);
		click2(rdoApprove, "Click on Approve Radio button.",

				CommonStrings.ApproveRadiobutton_AC.getValue(), CommonStrings.ApproveRadiobutton_AR.getValue(),
				"Approve Radio button");
//			highLightEle(driver, lblReasonsOrRemarks, "Remark / Reason Label", test);
		highLightEle(driver, txtResonsOrRemarks, "Remark / Reason Textbox", test);
		highLightEle(driver, linkAdd, "Add hyperlink", test);
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		highLightEle(driver, lblStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label", test);
		highLightEle(driver, btnSearchIcon, "Serach Icon button", test);
		highLightEle(driver, btnClose, "Close button", test);
		highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "Remark / Reason Label", test);
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.", CommonStrings.approvedSugg.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(btnSearchIcon, "Search button");
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.", CommonStrings.approvedSugg.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}
			click2(rdoApproved, "Click on Approve radio button.",

				CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
				"Approve Radio button");
//			highLightEle(driver, btnRemarksCancel, "Cancel button.", test);
		click2(btnAddRemarks, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>"
				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");
		click2(finalSubmitPreparationApproval, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();

		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Preparation Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Preparation Registration Approved Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
//		 esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");

	}

}
