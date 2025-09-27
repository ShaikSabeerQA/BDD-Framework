package com.Automation.Pages.DocumentInitaitialRevisionCorrectionFlows_310;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

public class Document_PreparationFlow_2R1A_310 extends ActionEngine {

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

//	public static String cftWorkItemID = "WIT08240389";

	public static String cftWorkItemID = null;

	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "//table[@id='PrevDocListTab']/tbody/child::tr")
	WebElement Previous_Ass_Doc;

	@FindBy(xpath = LocatorsRepository.selectingSecondDoc)
	WebElement selectingSecondDocument;

	@FindBy(xpath = "//table[@id='PrevDocListTab']/thead/child::tr[1]")
	WebElement previousvesrionlabel;

	@FindBy(xpath = "//table[@id='PrevDocListTab']/thead/child::tr[2]")
	WebElement Doctypeucodelabel;

	@FindBy(xpath = "//table[@id='PrevDocListTab']/tbody")
	WebElement Doctypeucodevalue;

	@FindBy(xpath = "//div[@id='ModuleId']/child::span[@data-ucode='docs-iq']/child::*[@class='record-count']")
	WebElement doscIQRecords;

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

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;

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
	// ..........................// Reference Documents
	// //.............................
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

	@FindBy(xpath = "//a[@id='DocType_5 callmodal']")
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

	@FindBy(xpath = "//input[@id='ChangeExtDoc_0']")
	WebElement externaldocumentyes;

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

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement docPrepReqReviewerAddItem;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_1']")
	WebElement docPrepReqReviewer2AddItem;

	// approver ADD ITEM
	@FindBy(id = "btnModal_Preparation_ToUserToGroup_0")
	WebElement docPrepReqapproverAddItem;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_UserList0']")
	WebElement add_ItemSingle_User;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_UserList1']")
	WebElement add_ItemSingle_User2;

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

	@FindBy(xpath = "//label[contains(text(),'Assign To Group')]")
	WebElement tabAssignToGrpApprover;

	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_1WorkType_R2_1']")
	WebElement tabAssignToGrpApprover2;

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

	@FindBy(xpath = "//div[@id='SourceDocDiv']/following-sibling::div/descendant::th[contains(text(),'Work Items List')]")
	WebElement Workiteamtype;

	// close button run time preview
	@FindBy(xpath = "//div[@style='height:520px']/preceding-sibling::div/span")
	WebElement btnCloseRunTimePreview;

	@FindBy(xpath = "//textarea[@id='Preparation_Remarks']")
	WebElement Remarks_Reasons;

	// Hyper link view
	@FindBy(xpath = "//a[text()='View']")
	WebElement hyperLinkViewAtSubmit;

	// veiw hyper link associate
	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/tr[2]/td[8]/a")
	WebElement hyperLinkViewAssoiate;

	// final sublit
	@FindBy(id = "btnSubmitTmp")
	WebElement btnSubmitMainDocument;

	@FindBy(xpath = "/html/body/form/div[1]/div/div/div[1]/span")
	WebElement reviewCommentsClose;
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

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement btnCloseAudit;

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

	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBoxtxt;

	@FindBy(id = "RemarksbtnClientSearch")
	WebElement SearchIconbtn;

	@FindBy(xpath = "//input[contains(@name,'recordSelection')]")
	WebElement returnradiobutton;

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

	@FindBy(xpath = "//table[@id='PrevDocListTab']/child::tbody/child::tr")
	WebElement previousVersionAssociate_Document;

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

	@FindBy(id = "UserESignUName")
	WebElement signedByUsername;

	// =================================// APPROVAL
	// //============================================
	@FindBy(xpath = "//span[text()=' Document Preparation ']")
	WebElement approvalMainHeading;

	@FindBy(xpath = "//span[text()='Under Approval Documents List']")
	WebElement approvalSubHeading;

	@FindBy(xpath = "//a[text()='View/Comment']")
	WebElement viewOrCommentApproval;

	@FindBy(xpath = "//div[@style='height:500px']/preceding-sibling::div/span")
	WebElement closeviewOrCommentApproval;

	@FindBy(xpath = "//input[@id='Preparation_ExternalFile']")
	WebElement external_docupload;

	@FindBy(xpath = "//input[@id='Preparation_SourceDocFile']")
	WebElement sourcedoc_upload;

	// Reviewrer and Approver
	@FindBy(xpath = "//span[@id='select2-Preparation_UserList1_selectDdl-container']")
	WebElement reviewer2_Dropdown;

	@FindBy(xpath = "//ul[@id='select2-Preparation_UserList1_selectDdl-results']/child::li[1]")
	WebElement reviewer2_UserName;

	@FindBy(xpath = "//ul[@id='select2-Preparation_UserList1_selectDdl-results']/child::li[2]")
	WebElement reviewer2_Role;

	@FindBy(id = "Preparation_UserList1_FindTxt")
	WebElement reviewer2_FindTextbox;

	@FindBy(id = "Preparation_UserList1_DisplayBtn")
	WebElement reviewer2_displaybutton;

	@FindBy(id = "Preparation_UserList1_CloseBtn")
	WebElement reviewer2_closebutton;

	@FindBy(id = "Preparation_ToUserToGroup_1UserGrpDetBtn")
	WebElement reviewer2_Reviewapprovegrouphyperlink;

	@FindBy(id = "UserGroupDetcancelBtn")
	WebElement reviewer2_Reviewapprovegroupclosebutton;

	@FindBy(id = "Preparation_ToUserToGroup_1_selectBtn")
	WebElement reviewer2_Addbutton;

	@FindBy(id = "btnModal_Preparation_ToUserToGroup_2")
	WebElement Approver_AddItembutton;

	@FindBy(id = "btnModal_Preparation_UserList2")
	WebElement Approver_InchargeAddItembutton;

	@FindBy(id = "Preparation_UserList2btnClientSearch")
	WebElement Approver_SearchClient;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement Approver_SearchClienttextbox;

	@FindBy(id = "Preparation_UserList2btnAdvSearch")
	WebElement Approver_AdvanceSearch;

	@FindBy(xpath = "//span[@id='select2-Preparation_UserList2_selectDdl-container']")
	WebElement Approver_Dropdown;

	@FindBy(xpath = "//ul[@id='select2-Preparation_UserList2_selectDdl-results']/child::li[1]")
	WebElement Approver_UserName;

	@FindBy(xpath = "//ul[@id='select2-Preparation_UserList2_selectDdl-results']/child::li[2]")
	WebElement Approver_Role;

	@FindBy(id = "Preparation_UserList2_FindTxt")
	WebElement Approver_FindTextbox;

	@FindBy(id = "Preparation_UserList2_DisplayBtn")
	WebElement Approver_Displaybutton;

	@FindBy(id = "Preparation_UserList2_CloseBtn")
	WebElement Approver_Closebutton;

	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_2WorkType_A1_1']")
	WebElement Approver_Assigntogrouprediobutton;

	@FindBy(id = "Preparation_ToUserToGroup_2UserGrpDetBtn")
	WebElement Approver_Assigntogrouphyperlink;

	@FindBy(id = "Preparation_ToUserToGroup_2_selectBtn")
	WebElement Approver_Addbutton;

	@FindBy(xpath = "//label[text()='Existing Document']/parent::div/div/child::a")
	WebElement Existingdocumenthyperlink;
	@FindBy(xpath = "/html/body/form/div[1]/div/div/div[1]/span")
	WebElement Viewedit_closebutton;

	@FindBy(id = "Preparation_PreWorkItemTaskList_0__Selected")
	WebElement Trainingtask_Checkbox;

	// ==============================================// Eventts
	// //==================================================================

	@FindBy(xpath = "//div[@id='event-div1']/child::h6")
	WebElement label_FinalStatus;

	@FindBy(xpath = "//span[@id='status_heading1']")
	WebElement label_Events;

	@FindBy(id = "status-message-1-0")
	WebElement Initiated;

	@FindBy(id = "approve-name-1-0")
	WebElement InitiatedBY;

	@FindBy(id = "approve-date-1-0")
	WebElement InitiatedDate;

	@FindBy(id = "event-text-1-0")
	WebElement InitiatedRemarks;

	@FindBy(id = "progress-reports-1-0")
	WebElement InitiatedRemarksvalue;

	@FindBy(id = "status-message-1-1")
	WebElement Reviewew1;

	@FindBy(id = "approve-name-1-1")
	WebElement Reviewew1BY;

	@FindBy(id = "approve-date-1-1")
	WebElement Reviewew1Date;

	@FindBy(id = "event-text-1-1")
	WebElement Reviewew1Remarks;

	@FindBy(id = "progress-reports-1-1")
	WebElement Reviewew1Remarksvalue;

	@FindBy(id = "status-message-1-2")
	WebElement Reviewew2;

	@FindBy(id = "approve-name-1-2")
	WebElement Reviewew2BY;

	@FindBy(id = "approve-date-1-2")
	WebElement Reviewew2Date;

	@FindBy(id = "event-text-1-2")
	WebElement Reviewew2Remarks;

	@FindBy(id = "progress-reports-1-2")
	WebElement Reviewew2Remarksvalue;

	@FindBy(id = "status-message-1-3")
	WebElement Approved;

	@FindBy(id = "approve-name-1-3")
	WebElement ApprovedBY;

	@FindBy(id = "approve-date-1-3")
	WebElement ApprovedDate;

	@FindBy(id = "event-text-1-3")
	WebElement ApprovedRemarks;

	@FindBy(id = "progress-reports-1-3")
	WebElement ApprovedRemarksvalue;

	@FindBy(id = "status-message-1-4")
	WebElement Returned;

	@FindBy(id = "approve-name-1-4")
	WebElement ReturnedBY;

	@FindBy(id = "approve-date-1-4")
	WebElement ReturnedDate;

	@FindBy(id = "event-text-1-4")
	WebElement ReturnedRemarks;

	@FindBy(id = "progress-reports-1-4")
	WebElement ReturnedRemarksvalue;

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

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr[2]/child::td[1]")
	WebElement value_AssociatedocUniqueCode;

	@FindBy(xpath = "//thead[@id='Pretblhd']/following-sibling::tbody/child::tr[2]/td[1]")
	WebElement lbl_AssociateDocumentUniqueCode;

	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement document_Tasks;

	@FindBy(xpath = "//ul[@id='menuSection']/li")
	List<WebElement> myTaskList;

	@FindBy(xpath = "//a[@id='disableanchor']")
	WebElement reviewComments;

	@FindBy(xpath = "//td[normalize-space(text())='Main Document']/parent::tr/following-sibling::tr[1]/descendant::a")
	WebElement mainDocHyperlink;

	@FindBy(xpath = "//td[normalize-space(text())='Main Document']/parent::tr/following-sibling::tr[4]/descendant::a")
	WebElement associateDocHyperlink;

	@FindBy(xpath = "// div[@id='ListTabStd_wrapper']/descendant::tbody/tr/descendant::input")
	WebElement remarksRadioBtn;

	@FindBy(xpath = "//a[contains(text(),'View/Comments Accept/Reject')]")
	WebElement viewEditHyperlink;
	
	@FindBy(xpath = "//a[contains(text(),'View/Edit')]")
	WebElement viewEditHyperlink2;

	@FindBy(xpath = "//i[@id='HideViewCmnt']")
	WebElement hideViewCommentsBtn;

	@FindBy(xpath = "//textArea[contains(@id,'AppRejComTxt-jStickyNote')]")
	WebElement textAreaReviewComment;

	@FindBy(xpath = "//button[contains(@id,'acceptbtn_jStickyNote')]")
	WebElement acceptReviewCommentBtn;

	public static String associateUniqueCode = "";

	// =======Document Preparation (Document New Flow)initiation ================//

	public void Document_Preparation_Registration_Initaition_310(HashMap<String, String> testData,
			String TrainingTaskReq) throws Throwable {

		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);
		}
		setUniquecode(AssociatedocUniquecode = testData.get("assdocUniquecode") + s);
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
		//switchToBodyFrame(driver);
		
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
//		String uniquecode1 = "20252364-000";
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
//		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.",uniquecode1,
//				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
//				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.longwait();
		TimeUtil.longwait();
		
//		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		List<WebElement> previousVersionAssociateDoc = driver
				.findElements(By.xpath("//table[@id='PrevDocListTab']/tbody/child::tr"));
		if (!previousVersionAssociateDoc.isEmpty()) {
			click4(Previous_Ass_Doc,
					"<div><b>*</b> Document Preparation Request Registration Initiation screen shold be displayed.</div>",
					"<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed",
					"Associate Document Type");
		} else {
			click4(lblAssociate_Document,
					"<div><b>*</b> Document Preparation Request Registration Initiation screen shold be displayed.</div>",
					"<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed",
					"Associate Document Type");
		}
		// ------------ repository/section---------------

		if (btnAddItemrepositoryOrSection.isEnabled()) {
			click2(btnAddItemrepositoryOrSection, "Click on Repository/Section Add Item button.",
					"<div><b>*</b> Repository/Section Add item button should be clicked.</div>"
							+ "<div><b>*</b> 'Document Repository List' window should be displayed.</div>",
					"Repository/Section Add Item button.</div>"
							+ "<div><b>*</b> 'Document Repository List' window is displayed.</div>",
					"Add Item button");
			click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
					"<div><b>*</b> Search by Dropdown should be clicked.</div>"
							+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' should be available.</div>",
					"Search By Dropdown.</div>"
							+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' are displayed.</div>",
					"Search By Dropdown");
			click2(ddDocRepoID, "Click on 'Document Repository ID' option.",
					"Document Repository ID option should be clicked.", "Document Repository ID option.",
					"Document Repository ID option");
			sendKeys(txtBoxfind, "Enter valid Document Repository ID into the Find textbox.",
					testData.get("findRepositorySection"),
					"Entered Document Repository ID should be displayed in the Find textbox.", "Document Repository ID",
					"Document Repository ID");
			click2(btnApplyRepoOrSec, "Click on Apply button.",
					"<div><b>*</b> Apply button should be clicked.</div>"
							+ "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
					"Apply button");
			TimeUtil.shortWait();
			click2(selectiongRepo, "Click on required 'Document Repository ID'.",
					"<div><b>*</b> Document Repository Id should be clicked.</div>"
							+ "<div><b>*</b> 'Section List' window should be displayed.</div>",
					"Document Repository ID</div>" + "<div><b>*</b> 'Section List' window is displayed.</div>",
					"Document Repository ID");
			TimeUtil.shortWait();
			click2(rdoRepoOrSec, "Click on required 'Section ID'.",
					"<div><b>*</b> The selected 'Section ID' radio button should be clicked.</div>"
							+ "<div><b>*</b> Add button should be enabled.</div>",
					"selected 'Section ID' radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>",
					"Section id radio button");
			TimeUtil.shortWait();
			click2(btnAddSectionList, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
					+ "<div><b>*</b> 'Section List' window should be closed.</div>"
					+ "<div><b>*</b> Screen should redirect to 'Document Preparation Request Registration Initiation' screen.</div>",
					"Add button.</div>" + "<div><b>*</b> 'Section List 'window is closed.</div>"
							+ "<div><b>*</b> Screen redirected to 'Document Preparation Request Registration Initiation' screen.</div>",
					"Add button");
		}
		try {
			if (documentuniquecodetextbox.isEnabled() && documentuniquecodetextbox.isDisplayed()) {
				sendKeys(documentuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.",
						AssociatedocUniquecode, "Unique Code should be entered and displayed in a textbox.",
						"Unique Code", "Unique Code textbox");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		sendKeys(docTitleDesc, "Enter valid Document Title into Document Title textbox.", testData.get("AssdocTitle"),
				"Enter Document Title should be entered and dusplayed in a textbox", "Document Title",
				"Document Title textbox");
		sendKeys(txtChangeControlNum, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("chngControlNum"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");
		TimeUtil.mediumWait();
		click2(submitAtAssociateSubmission, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen is displayed.");
		
		
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on Main Document.", "<div><b>*</b> Main Document should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Main Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Main Document");
		click2(btnAddItemDistDept, "Click Add Item button of Distribution - Departments.",
				"<div><b>*</b> Add Item button of Distribution - Departments should be clicked.</div>"
						+ "<div><b>*</b> Department List window should be displayed.</div>",
				"Add Item button of Distribution - Departments."
						+ "<div><b>*</b> Department List window is displayed.</div>",
				"Add Item button");
		TimeUtil.shortWait();
		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
				"Search By Dropdown");
		TimeUtil.shortWait();
		click2(dd_UniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed", "Unique Code option");
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),
				"Entered Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		TimeUtil.shortWait();
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		try {
			boolean status = btnAdd.isDisplayed();
			if (status == true) {
				click2(btnAdd, "Click on Add button.",
						"<div><b>*</b> Add button should be clicked.</div>"
								+ "<div><b>*</b> Remove button should be displayed.</div>"
								+ "<div><b>*</b> 'Selected Items' and 'Clear All' coloumns should be displayed.</div>"
								+ "<div><b>*</b> Add button should be enabled.</div>",
						"Add button." + "<div><b>*</b> Remove button is displayed.</div>"
								+ "<div><b>*</b> 'Selected Items' and 'Clear All' coloumns are displayed.</div>"
								+ "<div><b>*</b> Add button is enabled.</div>",
						"Add button");
				TimeUtil.mediumWait();
				click2(btnAdd2, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
						"Add button." + "<div><b>*</b>  Department List is window closed.</div>"
								+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
						"Add button");
			}

		} catch (Exception e) {
			TimeUtil.mediumWait();
			click2(btnAdd2, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
					+ "<div><b>*</b>  Department List window should be closed.</div>"
					+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
					"Add button." + "<div><b>*</b>  Department List is window closed.</div>"
							+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
					"Add button");
		}

		TimeUtil.mediumWait();
		scrollToViewElement(valFormat);
		click2(valFormat, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		TimeUtil.mediumWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
				"Close icon." + "<div><b>*</b> Format Preview window is closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
				"Close icon");

		// =============Workflow selection=================//

		scrollToViewElement(btn_AddItem_Preparation_Workflow);
		click2(btn_AddItem_Preparation_Workflow, "Click on Add Item button of Workflow.",
				"<div><b>*</b> Add Item button of Workflow should be clicked."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"Add Item button of Workflow." + "<div><b>*</b> Workflow List window is displayed.",
				"Add Item button of Workflow");
		click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
				"Search By Dropdown");
		click2(dd_Unique_Code_WorkFlowList, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed.", "Unique Code option");
		sendKeys(txtBox_WorkFlowList, "Enter valid  Unique Code into Find textbox.", testData.get("WorkFlow"),
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btn_Apply_WorkFlowList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		TimeUtil.mediumWait();
		click2(selectDisplayedRecord_WorkFlowList, "Click on Work Flow hyperlink displayed based on search criteria.",
				"<div><b>*</b> Work Flow hyperlink displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"Work Flow hyperlink");
		TimeUtil.mediumWait();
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
		click2(btn_Add_UserWorkFlow, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Document Preparation Registration initiation screen is displayed.",
				"Add button");

		// =================== reviewer-1==============================//
		click2(docPrepReqReviewerAddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		TimeUtil.mediumWait();
		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.mediumWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// ======== reviewer-2=================================//
		click2(docPrepReqReviewer2AddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover2, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(reviewer2_Reviewapprovegrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.mediumWait();
		click2(reviewer2_Reviewapprovegroupclosebutton, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		TimeUtil.mediumWait();
		click2(reviewer2_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// ============ Approver=======================//
		scrollToViewElement(Approver_AddItembutton);
		click2(Approver_AddItembutton, "Click on 'Add Item' button of 'Approver-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(Approver_Assigntogrouprediobutton, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		TimeUtil.mediumWait();
		click2(Approver_Assigntogrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.mediumWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		click2(Approver_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Add button");
		scrollToViewElement(choosefileUpldFile);

		// ======================Upload Document =====================================//
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();

		
		
//		// Word Document
//		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("WordUpload400KB"));
//		click2(btnWrdPreView, "Click on 'Word Preview' button.",
//				"<div><b>*</b> Word Preview button should be clicked.</div>",
//				"<div><b>*</b> Document Preview should be displayed.</div>", "Word Preview button");
//
//		CaliberClientWindowHandle();

		// =====================Training Task=================================
		checkIsElemetPresent(Workiteamtype);
		if (isElemetPresent) {
			boolean tariningTask = Trainingtask_Checkbox.isSelected();
			if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_YES)) {

//					Trainingtask_Checkbox.click();

				click2(btnRunTimePriew, "Click on Preview button.",
						"<div><b>*</b> Preview button should be clicked.</div>"
								+ "<div><b>*</b> Document preview should be displayed.",
						"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			} else {
				if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_NO)) {
					click2(Trainingtask_Checkbox, "Click on 'Iteam Description Select' check box button.",
							"<div><b>*</b> Iteam Description Select checkbox should be Unselected.</div>"
									+ "<div><b>*</b> Checkbox is Unselected.",
							"Iteam Description Select checkbox.", "Iteam Description Select checkbox");

					click2(btnRunTimePriew, "Click on Preview button.",
							"<div><b>*</b> Preview button should be clicked.</div>"
									+ "<div><b>*</b> Document preview should be displayed.",
							"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
				}
			}
		} else {
			click2(btnRunTimePriew, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");

		}

		ScrollRunTimePreview();
		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		TimeUtil.shortWait();

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("workTransferInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("workTransferInitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
//			saveUniqueCode(driver, confirmationTextRevision);
		}
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(selectingSecondDocument, "Click on Associate Document.",
				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Associate Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Associate Document");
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
		scrollToViewElement(external_docupload);

		// =============== Upload Document ======================================//
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();

		// Word Document
//		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("WordUpload400KB"));
//		click2(btnWrdPreView, "Click on 'Word Preview' button.",
//				"<div><b>*</b> Word Preview button should be clicked.</div>",
//				"<div><b>*</b> Document Preview should be displayed.</div>", "Word Preview button");
//
//		CaliberClientWindowHandle();
		// =====================Training Task=================================
		checkIsElemetPresent(Workiteamtype);
		if (isElemetPresent) {
			boolean tariningTask = Trainingtask_Checkbox.isSelected();
			if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_YES)) {

//					Trainingtask_Checkbox.click();

				click2(btnRunTimePriew, "Click on Preview button.",
						"<div><b>*</b> Preview button should be clicked.</div>"
								+ "<div><b>*</b> Document preview should be displayed.",
						"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			} else {
				if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_NO)) {
					click2(Trainingtask_Checkbox, "Click on 'Iteam Description Select' check box button.",
							"<div><b>*</b> Iteam Description Select checkbox should be Unselected.</div>"
									+ "<div><b>*</b> Checkbox is Unselected.",
							"Iteam Description Select checkbox.", "Iteam Description Select checkbox");

					click2(btnRunTimePriew, "Click on Preview button.",
							"<div><b>*</b> Preview button should be clicked.</div>"
									+ "<div><b>*</b> Document preview should be displayed.",
							"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
				}
			}
		} else {
			click2(btnRunTimePriew, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		}
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");

		ScrollRunTimePreview();

		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");

		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("workTransferInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("workTransferInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		}
		TimeUtil.mediumWait();
		associateUniqueCode = lbl_AssociateDocumentUniqueCode.getText().trim();
		System.out.println("Asscociate Document Unique Code" + associateUniqueCode);
		TimeUtil.mediumWait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		initiatorUser = signedByUsername.getAttribute("value");
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("workTransferInitiatorID"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("workTransferInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		}
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		waitForElementVisibile(btnDonePopUpApproval);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
				"Done button");

	}

//===================================================// Preparation Reviewer-1 Return //===============================================================

	public void Document_Preparation_Registration_Reviewer1_Return_310(HashMap<String, String> testData,
			String CFT_Task) throws Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		switchToBodyFrame(driver);
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		TimeUtil.shortWait();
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
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniqueCode.trim(),
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Total Records Count Close icon");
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
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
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
		scrollToViewElement(btnExportToExcel);
		driver.switchTo().parentFrame();
		click2(btnCloseReviewComment, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked."
				+ "<div><b>*</b> Review Comments TrackSheet window should be closed."
				+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Review Comments TrackSheet window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		
		click2(reviewComments, "Click on Review/Comments hyperlink.",
				"<div><b>*</b> Review/Comments hyperlink should be clicked.</div>",
				"<div><b>*</b> DOcument preview should be displayed.</div>", "Review/Comments hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//		scrollToViewElement(returnradiobutton);
		
		// =================CFT Work Allocation================//
		if (CFT_Task.equals(Constants.CFT_TASK_YES)) {
			CFTTaskInitiation310V.workAllocation_CFTTask(testData);
			scrollToViewElement(rdoReturn);
			click2(rdoReturn, "Click on Return Radio button.", CommonStrings.PreparationReturnRadiobutton_AC.getValue(),
					CommonStrings.PreparationReturnRadiobutton_AR.getValue(), "Return Radio button");
		} else {
			scrollToViewElement(rdoReturn);
			click2(rdoReturn, "Click on Return Radio button.", CommonStrings.PreparationReturnRadiobutton_AC.getValue(),
					CommonStrings.PreparationReturnRadiobutton_AR.getValue(), "Return Radio button");
		}
		click2(linkAdd, "Click on +Add button.", CommonStrings.ReturnAddbutton_AC.getValue(),
				CommonStrings.ReturnAddbutton_AR.getValue(), "+Add hyperlink");
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("return"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(btnSearchIcon, "Search button");
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("return"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		}
		TimeUtil.mediumWait();
		click2(returnradiobutton, "Click on Return radio button.", CommonStrings.Returnbutton_AC.getValue(),
				CommonStrings.Returnbutton_AR.getValue(), "Return Radio button");
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
		TimeUtil.shortertWait();
		click2(finalSubmitPreparationApproval, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("Reviewer1PWD"),
				CommonStrings.confimation_Msg_RETURNDocPreparation_Ac1.getValue(),
				CommonStrings.confimation_Msg_RETURNDocPreparation_AR1.getValue());
		TimeUtil.mediumWait();
		waitForElementVisibile(btnDonePopUpRevision);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");
	}

	// ================= Preparation Reviewer-2 Return =======================//

	public void Document_Preparation_Registration_Reviewer2_Return_310(HashMap<String, String> testData)
			throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		switchToBodyFrame(driver);
//		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		TimeUtil.shortWait();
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
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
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
		scrollToViewElement(btnExportToExcel);
		driver.switchTo().parentFrame();
		click2(btnCloseReviewComment, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked."
				+ "<div><b>*</b> Review Comments TrackSheet window should be closed."
				+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Review Comments TrackSheet window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click2(reviewComments, "Click on Review/Comments hyperlink.",
				"<div><b>*</b> Review/Comments hyperlink should be clicked.</div>",
				"<div><b>*</b> DOcument preview should be displayed.</div>", "Review/Comments hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(rdoReturn);
		click2(rdoReturn, "Click on Return Radio button.", CommonStrings.PreparationReturnRadiobutton_AC.getValue(),
				CommonStrings.PreparationReturnRadiobutton_AR.getValue(), "Return Radio button");
		click2(linkAdd, "Click on +Add button.", CommonStrings.ReturnAddbutton_AC.getValue(),
				CommonStrings.ReturnAddbutton_AR.getValue(), "+Add hyperlink");
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("return"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(btnSearchIcon, "Search button");
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("return"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		}
		click2(returnradiobutton, "Click on Return radio button.", CommonStrings.Returnbutton_AC.getValue(),
				CommonStrings.Returnbutton_AR.getValue(), "Return Radio button");
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
		TimeUtil.shortertWait();
		click2(finalSubmitPreparationApproval, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("Reviewer2PWD"),
				CommonStrings.confimation_Msg_RETURNDocPreparation_Ac1.getValue(),
				CommonStrings.confimation_Msg_RETURNDocPreparation_AR1.getValue());
		waitForElementVisibile(btnDonePopUpRevision);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");
	}

	// ================== Preparation Reviewer-1 Approve =========================//

	public void Document_Preparation_Registration_Reviwer1_Approve_310(HashMap<String, String> testData)
			throws Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
//		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		switchToBodyFrame(driver);
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		TimeUtil.shortWait();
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
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		TimeUtil.shortWait();
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Total Records Count Close icon");
		
		TimeUtil.longwait();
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
		scrollToViewElement(btnExportToExcel);
		driver.switchTo().parentFrame();
		click2(btnCloseReviewComment, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked."
				+ "<div><b>*</b> Review Comments TrackSheet window should be closed."
				+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Review Comments TrackSheet window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		///////////////////
		click2(reviewComments, "Click on Review/Comments hyperlink.",
				"<div><b>*</b> Review/Comments hyperlink should be clicked.</div>",
				"<div><b>*</b> DOcument preview should be displayed.</div>", "Review/Comments hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(rdoApprove);
		//////////////////////
		click2(rdoApprove, "Click on Approve Radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		if (txtSearchBoxtxt.isDisplayed()) {
			sendKeys(txtSearchBoxtxt, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("approved"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(SearchIconbtn, "Search button");
			sendKeys(txtSearchBoxtxt, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("approved"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		}
		TimeUtil.mediumWait();
		click2(rdoApproved, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		TimeUtil.mediumWait();
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
		TimeUtil.mediumWait();
		click2(finalSubmitPreparationApproval, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("Reviewer1PWD"),
				CommonStrings.confimation_Msg_ApproveDocPreparation_Ac1.getValue(),
				CommonStrings.confimation_Msg_ApproveDocPreparation_AR1.getValue());
		waitForElementVisibile(btnDonePopUpRevision);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");
	}

	// ================ Preparation Reviewer-2 Approve ======================//

	public void Document_Preparation_Registration_Reviwer2_Approve_310(HashMap<String, String> testData)
			throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		
		switchToBodyFrame(driver);
		TimeUtil.longwait();
		TimeUtil.longwait();
//		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		TimeUtil.shortWait();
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
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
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
		scrollToViewElement(btnExportToExcel);
		driver.switchTo().parentFrame();
		click2(btnCloseReviewComment, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked."
				+ "<div><b>*</b> Review Comments TrackSheet window should be closed."
				+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Review Comments TrackSheet window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
///////////////////
		click2(reviewComments, "Click on Review/Comments hyperlink.",
				"<div><b>*</b> Review/Comments hyperlink should be clicked.</div>",
				"<div><b>*</b> DOcument preview should be displayed.</div>", "Review/Comments hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(rdoApprove);
//////////////////////
		click2(rdoApprove, "Click on Approve Radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		if (txtSearchBoxtxt.isDisplayed()) {
			sendKeys(txtSearchBoxtxt, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("approved"),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(SearchIconbtn, "Search button");
			sendKeys(txtSearchBoxtxt, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("approved"),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}
		TimeUtil.mediumWait();
		click2(rdoApproved, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		TimeUtil.mediumWait();
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
		TimeUtil.mediumWait();
		click2(finalSubmitPreparationApproval, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("Reviewer2PWD"),
				CommonStrings.confimation_Msg_ApproveDocPreparation_Ac1.getValue(),
				CommonStrings.confimation_Msg_ApproveDocPreparation_AR1.getValue());
		TimeUtil.shortWait();
		waitForElementVisibile(btnDonePopUpRevision);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");

	}

	// ================ Preparation Approver Approve =========================//

	public void Document_Preparation_Registration_Approver_Approve_AuditTrails_310(HashMap<String, String> testData)
			throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		TimeUtil.longwait();
	//	switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		TimeUtil.shortWait();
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
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
//		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Total Records Count Close icon");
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
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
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
		scrollToViewElement(btnExportToExcel);
		driver.switchTo().parentFrame();
		click2(btnCloseReviewComment, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked."
				+ "<div><b>*</b> Review Comments TrackSheet window should be closed."
				+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Review Comments TrackSheet window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

///////////////////
		click2(reviewComments, "Click on Review/Comments hyperlink.",
				"<div><b>*</b> Review/Comments hyperlink should be clicked.</div>",
				"<div><b>*</b> DOcument preview should be displayed.</div>", "Review/Comments hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(rdoApprove);
//////////////////////
		click2(rdoApprove, "Click on Approve Radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		if (txtSearchBoxtxt.isDisplayed()) {
			sendKeys(txtSearchBoxtxt, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("approved"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(SearchIconbtn, "Search button");
			sendKeys(txtSearchBoxtxt, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("approved"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		}
		TimeUtil.mediumWait();
		click2(rdoApproved, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		TimeUtil.mediumWait();
		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
		TimeUtil.mediumWait();
		click2(finalSubmitPreparationApproval, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();

		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("workTransferInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("workTransferInitiatorPWD"),
					CommonStrings.confimation_Msg_ApproveDocPreparation_Ac1.getValue(),
					CommonStrings.confimation_Msg_ApproveDocPreparation_AR1.getValue());
		} else {

			E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
					CommonStrings.confimation_Msg_ApproveDocPreparation_Ac1.getValue(),
					CommonStrings.confimation_Msg_ApproveDocPreparation_AR1.getValue());
		}
		TimeUtil.shortWait();
		waitForElementVisibile(btnDonePopUpRevision);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");

		// ==================Audit Trails========================//

		switchToDefaultContent(driver);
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
//		String uniqueCode = "SOP_Main_Doc59724-000";
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
		TimeUtil.mediumWait();
		click2(selectingDocAT, "Click on Unique Code.",
				"<div><b>*</b> Unique code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be displayed.</div>",
				"Unique Code of the document."
						+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed.</div>",
				"Unique Code");
		click2(value_MaindocUniqueCode, "Click on Unique Code.",
				"<div><b>*</b> Unique code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation - Audit Trails screen should be displayed along with all the details.</div>",
				"Unique Code of the document."
						+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed along with all the details.</div>",
				"Unique Code value");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);

		TimeUtil.shortWait();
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
		click2(mainDocHyperLink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
				"Main Document hyperlink");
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

		// ===========Associate Document======================//

		click2(value_AssociatedocUniqueCode, "Click on Unique Code.",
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

	// ============ Preparation Re-Initiation ==================//

	public void Document_Preparation_Registration_ReInitaition_310(HashMap<String, String> testData) throws Throwable {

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
//		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
//		String Unique = "SOP_Main_Doc83093-001-RR1";
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on Main Document.", "<div><b>*</b> Main Document should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Main Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Main Document");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(viewEditHyperlink);
		TimeUtil.mediumWait();
		click2(viewEditHyperlink, "Click on 'View/Edit' button.",
				"<div><b>*</b> 'View/Edit' button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"'View/Edit' button." + "<div><b>*</b> Document preview is displayed.", "'View/Edit' button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");
		
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(btnAddItemDistDept);
		click2(btnAddItemDistDept, "Click Add Item button of Distribution - Departments.",
				"<div><b>*</b> Add Item button of Distribution - Departments should be clicked.</div>"
						+ "<div><b>*</b> Department List window should be displayed.</div>",
				"Add Item button of Distribution - Departments."
						+ "<div><b>*</b> Department List window is displayed.</div>",
				"Add Item button");
		TimeUtil.shortWait();
		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
				"Search By Dropdown");
		click2(dd_UniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed", "Unique Code option");
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),
				"Entered Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		try {
			if (btnAdd.isDisplayed()) {

				click2(btnAdd, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
						"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
								+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
						"Add button");
			}
		} catch (Exception e) {
		}
		click2(btnAdd2, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Add button");
		TimeUtil.mediumWait();
		scrollToViewElement(valFormat);
		click2(valFormat, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		TimeUtil.mediumWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
				"Close icon." + "<div><b>*</b> Format Preview window is closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
				"Close icon");
		click2(btn_AddItem_Preparation_Workflow, "Click on Add Item button of Workflow.",
				"<div><b>*</b> Add Item button of Workflow should be clicked."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"Add Item button of Workflow." + "<div><b>*</b> Workflow List window is displayed.",
				"Add Item button of Workflow");
		click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
				"Search By Dropdown");
		click2(dd_Unique_Code_WorkFlowList, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed.", "Unique Code option");
		sendKeys(txtBox_WorkFlowList, "Enter valid  Unique Code into Find textbox.", testData.get("WorkFlow"),
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btn_Apply_WorkFlowList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		click2(selectDisplayedRecord_WorkFlowList, "Click on Work Flow hyperlink displayed based on search criteria.",
				"<div><b>*</b> Work Flow hyperlink displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"Work Flow hyperlink");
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
		click2(btn_Add_UserWorkFlow, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Document Preparation Registration initiation screen is displayed.",
				"Add button");
		// ============= reviewer-1===========================//
		click2(docPrepReqReviewerAddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// =========== reviewer-2 ==========================//
		click2(docPrepReqReviewer2AddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		TimeUtil.shortWait();
		click2(tabAssignToGrpApprover2, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");

		click2(reviewer2_Reviewapprovegrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(reviewer2_Reviewapprovegroupclosebutton, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(reviewer2_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// ==================== Approver===============================//

		scrollToViewElement(Approver_AddItembutton);
		click2(Approver_AddItembutton, "Click on 'Add Item' button of 'Approver-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		TimeUtil.shortWait();
		click2(Approver_Assigntogrouprediobutton, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(Approver_Assigntogrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		click2(Approver_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Add button");
		scrollToViewElement(externaldocumentyes);
		click4(externaldocumentyes, "<div><b>*</b> External Document Choose file field should be displayed.</div>",
				"<div><b>*</b> External Document Choose file field is displayed.</div>",
				"Change Uploaded External Document radio button");
		TimeUtil.shortWait();

		// ============== Upload File ====================//
		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
		sendKeys(Remarks_Reasons, "Enter valid data into Remarks/Reasons textbox.", testData.get("remarksReasons"),
				"Data should be entered and displayed in a textbox.", "Remarks/Reasons", "Remarks/Reasons textbox");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();

		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		TimeUtil.shortWait();

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();

		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		}
		click2(selectingSecondDocument, "Click on Associate Document.",
				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Associate Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Associate Document");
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
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(viewEditHyperlink);
		click2(viewEditHyperlink, "Click on 'View/Edit' button.",
				"<div><b>*</b> 'View/Edit' button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"'View/Edit' button." + "<div><b>*</b> Document preview is displayed.", "'View/Edit' button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(externaldocumentyes);
		TimeUtil.shortWait();
		click4(externaldocumentyes, "<div><b>*</b> External Document Choose file field should be displayed.</div>",
				"<div><b>*</b> External Document Choose file field is displayed.</div>",
				"Change Uploaded External Document radio button");

		// =============== Upload File ===================//
		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
		sendKeys(Remarks_Reasons, "Enter valid data into Remarks/Reasons textbox.", testData.get("remarksReasons"),
				"Data should be entered and displayed in a textbox.", "Remarks/Reasons", "Remarks/Reasons textbox");
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();

		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		}
		TimeUtil.mediumWait();
		associateUniqueCode = lbl_AssociateDocumentUniqueCode.getText().trim();
		System.out.println("Asscociate Document Unique Code" + associateUniqueCode);
		TimeUtil.mediumWait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		}
		waitForElementVisibile(btnDonePopUpApproval);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
				"Done button");
	}

	public void documentPreparationInitiation_RevisionFlow(HashMap<String, String> testData, String TrainingTaskReq)
			throws Exception {
//		int s = 0;
//		prop = ConfigsReader.readProperties("./configs/configuration.properties");
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s = TextUtils.randomNumber(3);
//		}
//		setUniquecode(AssociatedocUniquecode = testData.get("assdocUniquecode") + s);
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
//		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode.trim(),
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		TimeUtil.shortWait();
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		// Associate Document
		String AnnexureValue = selectingAssociateSubmission.getText();
		TimeUtil.mediumWait();
		click2(selectingAssociateSubmission, "Click on " + AnnexureValue + ".", "<div><b>*</b> " + AnnexureValue
				+ "should be clicked.</div>"
				+ "<div><b>*</b>  Document Preparation Request Registration Initiation screen should be displayed.</div>",
				AnnexureValue + "."
						+ "<div><b>*</b> Document Preparation Request Registration Initiation Screen is displayed.</div>",
				AnnexureValue);
		scrollToViewElement(txtChangeControlNum);
		TimeUtil.mediumWait();
		sendKeys(txtChangeControlNum, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("chngControlNum"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");
		click2(submitAtAssociateSubmission, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen is displayed.");
		TimeUtil.mediumWait();
		// Main Doc preparation
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on Main Document.", "<div><b>*</b> Main Document should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Main Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Main Document");
		click2(btnAddItemDistDept, "Click Add Item button of Distribution - Departments.",
				"<div><b>*</b> Add Item button of Distribution - Departments should be clicked.</div>"
						+ "<div><b>*</b> Department List window should be displayed.</div>",
				"Add Item button of Distribution - Departments."
						+ "<div><b>*</b> Department List window is displayed.</div>",
				"Add Item button");
		TimeUtil.shortWait();
		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
				"Search By Dropdown");
		click2(dd_UniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed", "Unique Code option");
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),
				"Entered Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		click2(btnAdd2, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b>  Department List window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b>  Department List is window closed.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Add button");
		TimeUtil.shortWait();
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

		// =============Workflow selection=================//

		scrollToViewElement(btn_AddItem_Preparation_Workflow);
		click2(btn_AddItem_Preparation_Workflow, "Click on Add Item button of Workflow.",
				"<div><b>*</b> Add Item button of Workflow should be clicked."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"Add Item button of Workflow." + "<div><b>*</b> Workflow List window is displayed.",
				"Add Item button of Workflow");
		click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
				"Search By Dropdown");
		click2(dd_Unique_Code_WorkFlowList, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed.", "Unique Code option");
		sendKeys(txtBox_WorkFlowList, "Enter valid  Unique Code into Find textbox.", testData.get("WorkFlow"),
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btn_Apply_WorkFlowList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		click2(selectDisplayedRecord_WorkFlowList, "Click on Work Flow hyperlink displayed based on search criteria.",
				"<div><b>*</b> Work Flow hyperlink displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"Work Flow hyperlink");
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
		click2(btn_Add_UserWorkFlow, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Document Preparation Registration initiation screen is displayed.",
				"Add button");

		// =================== reviewer-1==============================//
		click2(docPrepReqReviewerAddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// ======== reviewer-2=================================//
		click2(docPrepReqReviewer2AddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover2, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(reviewer2_Reviewapprovegrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(reviewer2_Reviewapprovegroupclosebutton, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(reviewer2_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// ============ Approver=======================//
		scrollToViewElement(Approver_AddItembutton);
		click2(Approver_AddItembutton, "Click on 'Add Item' button of 'Approver-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(Approver_Assigntogrouprediobutton, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(Approver_Assigntogrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		click2(Approver_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Add button");
		TimeUtil.shortWait();
		click4(rdoYes, "<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"Yes radio button of Change Upload External Document");
		scrollToViewElement(choosefileUpldFile);
		// ======================Upload Document =====================================//

		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();

		// =====================Training Task=================================

		if (!Workiteamtype.getAttribute("Value").isEmpty()) {
			boolean tariningTask = Trainingtask_Checkbox.isSelected();
			if (TrainingTaskReq.equals(Constants.TRAINING_TASK_YES)) {
				if (!Trainingtask_Checkbox.isSelected()) {
					Trainingtask_Checkbox.click();
				}
				click2(btnRunTimePriew, "Click on Preview button.",
						"<div><b>*</b> Preview button should be clicked.</div>"
								+ "<div><b>*</b> Document preview should be displayed.",
						"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			} else {
				if (tariningTask) {
					click2(Trainingtask_Checkbox, "Click on 'Iteam Description Select' check box button.",
							"<div><b>*</b> Iteam Description Select checkbox should be Unselected.</div>"
									+ "<div><b>*</b> Checkbox is Unselected.",
							"Iteam Description Select checkbox.", "Iteam Description Select checkbox");

					click2(btnRunTimePriew, "Click on Preview button.",
							"<div><b>*</b> Preview button should be clicked.</div>"
									+ "<div><b>*</b> Document preview should be displayed.",
							"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
				}
			}
		} else {
			click2(btnRunTimePriew, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		}
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.</div>",
				"Preview button." + "<div><b>*</b> Document preview is displayed.</div>", "Preview button");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();

		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();

		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");

		// Associate Document Preparation Initiation
		click2(selectingSecondDocument, "Click on Associate Document.",
				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Associate Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Associate Document");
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

		TimeUtil.shortWait();
		click4(rdoYes, "<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"<div><b>*</b> External Document field along with Add Item button should be displayed.</div>",
				"Yes radio button of Change Upload External Document");
		scrollToViewElement(external_docupload);

		// =============== Upload Document ======================================//
		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));

		// =====================Training Task=================================
		if (!Workiteamtype.getAttribute("Value").isEmpty()) {
			boolean tariningTask = Trainingtask_Checkbox.isSelected();
			if (TrainingTaskReq.equals(Constants.TRAINING_TASK_YES)) {
				if (!Trainingtask_Checkbox.isSelected()) {
					Trainingtask_Checkbox.click();
				}
				click2(btnRunTimePriew, "Click on Preview button.",
						"<div><b>*</b> Preview button should be clicked.</div>"
								+ "<div><b>*</b> Document preview should be displayed.",
						"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			} else {
				if (tariningTask) {
					click2(Trainingtask_Checkbox, "Click on 'Iteam Description Select' check box button.",
							"<div><b>*</b> Iteam Description Select checkbox should be Unselected.</div>"
									+ "<div><b>*</b> Checkbox is Unselected.",
							"Iteam Description Select checkbox.", "Iteam Description Select checkbox");
					click2(btnRunTimePriew, "Click on Preview button.",
							"<div><b>*</b> Preview button should be clicked.</div>"
									+ "<div><b>*</b> Document preview should be displayed.",
							"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
				}
			}
		} else {
			click2(btnRunTimePriew, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		}
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.</div>",
				"Preview button." + "<div><b>*</b> Document preview is displayed.</div>", "Preview button");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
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
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		}
		TimeUtil.mediumWait();
		
		associateUniqueCode = lbl_AssociateDocumentUniqueCode.getText().trim();
		System.out.println("Asscociate Document Unique Code" + associateUniqueCode);
		TimeUtil.mediumWait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		}
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
				"Done button");
	}

	// Work Allocation
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr/td/button[contains(@id, 'btnModal_WorkAlloc_')]")
	WebElement workAllocationHyperlink;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-title']")
	WebElement headerTitle;

	@FindBy(id = "btnModal_EformIssuance_Eform")
	WebElement activeDetailsFormAddItem;

	@FindBy(xpath = "//table[@id='eformListTab']/tbody/tr/td/button[contains(@id, 'WorkFlowDetBtn_')]")
	WebElement reviewApprovalWorkflow;

	@FindBy(id = "WorkFlowDetCloseBtn")
	WebElement closeIcon;

	@FindBy(xpath = "//table[@id='eformListTab']/tbody/tr/td/input[@name='recordSelection']")
	WebElement activeDetailsFormRadioBtn;

	@FindBy(id = "EformIssuance_Eform_selectBtn")
	WebElement addBtn;

	@FindBy(id = "WrkAllType_2")
	WebElement workAllocationAssignToGrp;

	@FindBy(id = "btnModal_EformIssuance_InchargeGrp")
	WebElement inChargeGrpAddItem;

	@FindBy(id = "EformIssuance_InchargeGrp_FindTxt")
	WebElement userGroupSearchTextbox;

	@FindBy(id = "EformIssuance_InchargeGrp_DisplayBtn")
	WebElement userGroupApplyBtn;

//	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/tr/td/button[text()='Add']")
//	WebElement recordAdd;

	@FindBy(id = "EformIssuance_InchargeGrp_selectBtn")
	WebElement userGroupAddBtn;

	@FindBy(xpath = "//label[contains(text(), 'Start Date')]/parent::div//span[@class='font-white ft-calendar']")
	WebElement startDateCalendarWidget;

	@FindBy(xpath = "(//table[@class='table-condensed']/thead/tr/th[2]/select[@class='monthselect'])[1]")
	private WebElement startDateMonth;

	@FindBy(xpath = "(//table[@class='table-condensed']/thead/tr/th[2]/select[@class='yearselect'])[1]")
	private WebElement startDateYear;

	@FindBy(xpath = "(//table[@class='table-condensed'])[1]//tbody//tr//td")
	private List<WebElement> startDates;

	@FindBy(xpath = "//label[contains(text(), 'Target Date')]/parent::div//span[@class='font-white ft-calendar']")
	WebElement targetDateCalendarWidget;

	@FindBy(xpath = "(//table[@class='table-condensed']/thead/tr/th[2]/select[@class='monthselect'])[3]")
	private WebElement targetDateMonth;

	@FindBy(xpath = "(//table[@class='table-condensed']/thead/tr/th[2]/select[@class='yearselect'])[3]")
	private WebElement targetDateYear;

	@FindBy(xpath = "(//table[@class='table-condensed'])[3]//tbody//tr//td")
	private List<WebElement> targetdDates;

	@FindBy(id = "EformIssuance_WorkItemDesc")
	WebElement workDescriptionTextbox;

	@FindBy(id = "btnConfirm")
	WebElement workItemSubmitBtn;

	@FindBy(xpath = "//table[@id='CFTTbl']/tbody/tr/td/button[@id='CFTAudit0']")
	WebElement workItemID;

	public void workAllocation(HashMap<String, String> testData) throws Throwable {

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
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode.trim(),
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		TimeUtil.shortWait();

		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Under Approval Document List screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Under Approval Document List screen is displayed.",
				"Doc. Unique Code");

		click2(workAllocationHyperlink, "Click on 'Work Allocation hyperlink'",
				"<div><b>*</b> Work Allocation hyperlink should be clicked.</div><div><b>*</b> Work Item Registration screen should be displayed.",
				"Work Allocation hyperlink</div><div><b>*</b> Work Item Registration screen is displayed.",
				"Work Allocation");

//		switchToBodyFrame(driver);

		WebElement frame = driver.findElement(By
				.xpath("//iframe[contains(@src, '/docsIQ_310V_SP_TST/ControlConfiguration/CFTTaskIssuancePopUpVC')]"));

		driver.switchTo().frame(frame);

		System.out.println(headerTitle.getText());

		click2(activeDetailsFormAddItem, "Click on Active Details Form Add Item",
				"<div><b>*</b> Active Details Form Add Item should be clicked.</div>"
						+ "<div><b>*</b> Activity Details Form List window should be displayed",
				"Add Item at Active Details Form."
						+ "<div><b>*</b> Activity Details Form List window is displayed with all the details.</div>",
				"Add Item at Active Details Form");

		click2(reviewApprovalWorkflow, "Click on Review/Approval Workflow hyperlink.",
				"<div><b>*</b> Review/Approval Workflow hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed based on User Group Code.",
				"Review/Approval Workflow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed based on User Group Code.</div>",
				"Workflow hyperlink");

		click2(closeIcon, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");

		click2(activeDetailsFormRadioBtn, "click on Radio button of workflow.",
				"Radio button of workflow should be clicked.", "Radio button of workflow is clicked.",
				"Radio button of workflow");

		click2(addBtn, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Work Item Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Work Item Registration initiation screen is displayed.", "Add button");

		click2(workAllocationAssignToGrp, "Select 'Assign To Group' radio button as Work Allocation",
				"<div><b>*</b>'Assign To Group' radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Incharge Group' field should be displayed.</div>",
				"<div><b>*</b>'Assign To Group' radio button is clicked.</div>"
						+ "<div><b>*</b> 'Incharge Group' field is displayed.</div>",
				"'Assign To Group' radio button");

		click2(inChargeGrpAddItem, "Click on Incharge Group Add Item",
				"<div><b>*</b> Incharge Group Add Item should be clicked.</div>"
						+ "<div><b>*</b> User Group List window should be displayed",
				"Add Item at Incharge Group."
						+ "<div><b>*</b> User Group List window is displayed with 'Unique Code' and 'Name'.</div>",
				"Add Item at Incharge Group");

		sendKeys(userGroupSearchTextbox, "Enter valid Unique Code into find search textbox.",
				testData.get("UserGroupUniqueCode"),
				"Entered 'User Group' unique code should be displayed at find search textbox.",
				"Entered 'User Group' unique code is displayed at find search textbox.", "'User Group' unique code");

		click2(userGroupApplyBtn, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		TimeUtil.shortWait();

		WebElement recordAdd = driver.findElement(By.xpath("//table[@id='multipopupfilter2']/tbody/tr//a[text()='"
				+ testData.get("UserGroupUniqueCode") + "']/parent::td/following-sibling::td/button[text()='Add']"));

		click2(recordAdd, "Click on Add button",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Selected Items should be displayed for the field.</div>"
						+ "<div><b>*</b> 'Cancel' button should be enabled.</div>",
				"Add button." + "<div><b>*</b> Selected Items is/are displayed for the field.</div>"
						+ "<div><b>*</b> 'Cancel' button is enabled.</div>",
				"Add button");

		click2(userGroupAddBtn, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Work Item Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Work Item Registration initiation screen is displayed.", "Add button");

		scrollToViewElement(startDateCalendarWidget);

		click2(startDateCalendarWidget, "Click on 'Start Date' Calendar widget.",
				"<div><b>*</b> 'Start Date' Calendar widget should be clicked.</div>"
						+ "<div><b>*</b> Calendar should be displayed with 'Today' and 'Yesterday' buttons.</div>",
				"'Start Date' Calendar widget."
						+ "<div><b>*</b> Calendar is displayed with 'Today' and 'Yesterday' buttons.</div>.",
				"Start Date");

		selectDate(startDateYear, startDateMonth, startDates, "2024", "September", "12");

		scrollToViewElement(targetDateCalendarWidget);

		click2(targetDateCalendarWidget, "Click on 'Target Date' Calendar widget.",
				"<div><b>*</b> 'Target Date' Calendar widget should be clicked.</div>"
						+ "<div><b>*</b> Calendar should be displayed with 'Today' and 'Yesterday' buttons.</div>",
				"'Target Date' Calendar widget."
						+ "<div><b>*</b> Calendar is displayed with 'Today' and 'Yesterday' buttons.</div>.",
				"Target Date");

		selectDate(targetDateYear, targetDateMonth, targetdDates, "2026", "September", "19");

		sendKeys(workDescriptionTextbox, "Enter required value into 'Work Description' textbox.",
				testData.get("WorkDescription"), "Entered value should be displayed at 'Work Description' textbox.",
				"Entered value is displayed at 'Work Description' textbox.", "Work Description");

		click2(workItemSubmitBtn, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");

		TimeUtil.shortWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				"<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.");

		driver.switchTo().parentFrame();

		scrollToViewElement(workItemID);

		cftWorkItemID = workItemID.getText();
		System.out.println(cftWorkItemID);
	}

	public void Document_Preparation_Registration_ReviewCommentsReturn(HashMap<String, String> testData)
			throws Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		switchToBodyFrame(driver);
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		TimeUtil.shortWait();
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
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniqueCode.trim(),
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Record appeared based on search criteria");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(viewOrCommentHyperLink2, "Click on View Review Comment(s) hyperlink.",
				"View Review Comment(s) hyperlink should be clicked."
						+ "<div><b>*</b> Review Comments TrackSheet window should be displayed.",
				"View Review Comment(s) hyperlink."
						+ "<div><b>*</b> Review Comments TrackSheet window should be displayed.",
				"View Review Comment(s) hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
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
		scrollToViewElement(btnExportToExcel);
		driver.switchTo().parentFrame();
		click2(btnCloseReviewComment, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked."
				+ "<div><b>*</b> Review Comments TrackSheet window should be closed."
				+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Review Comments TrackSheet window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
				"Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(reviewComments, "Click on Review/Comments hyperlink.",
				"<div><b>*</b> Review/Comments hyperlink should be clicked.</div>",
				"<div><b>*</b> DOcument preview should be displayed.</div>", "Review/Comments hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		ReviewCommentsHandle(mainDocHyperlink);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(rdoReturn);
		click2(rdoReturn, "Click on Return radio button.", CommonStrings.Returnbutton_AC.getValue(),
				CommonStrings.Returnbutton_AR.getValue(), "Return Radio button");
		click2(linkAdd, "Click on +Add button.", CommonStrings.ReturnAddbutton_AC.getValue(),
				CommonStrings.ReturnAddbutton_AR.getValue(), "+Add hyperlink");
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("return"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click(btnSearchIcon, "Search button");
			sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("return"),
					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
					"Remarks/Reasons", "Remarks/Reasons");
		}
		TimeUtil.mediumWait();

		click2(remarksRadioBtn, "Click on radio button.", "<div><b>*</b> Return remark should be selected.</div>",
				" Return remark should be selected.", "Radion Button");

		click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
				CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(finalSubmitPreparationApproval, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("Reviewer1PWD"),
				CommonStrings.confimation_Msg_RETURNDocPreparation_Ac1.getValue(),
				CommonStrings.confimation_Msg_RETURNDocPreparation_AR1.getValue());
		TimeUtil.mediumWait();
		waitForElementVisibile(btnDonePopUpRevision);
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");
	}

	public void Document_Preparation_Registration_ReInitaition_editDocumentWithReviewComments(
			HashMap<String, String> testData) throws Throwable {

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

		TimeUtil.mediumWait();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
//		String Unique = "SOP_Main_Doc83093-001-RR1";
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(selectingDocument, "Click on Main Document.", "<div><b>*</b> Main Document should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Main Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Main Document");

		// .................................................................

		TimeUtil.shortWait();
		click2(btnAddItemDistDept, "Click Add Item button of Distribution - Departments.",
				"<div><b>*</b> Add Item button of Distribution - Departments should be clicked.</div>"
						+ "<div><b>*</b> Department List window should be displayed.</div>",
				"Add Item button of Distribution - Departments."
						+ "<div><b>*</b> Department List window is displayed.</div>",
				"Add Item button");
		TimeUtil.shortWait();
		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
				"Search By Dropdown");
		click2(dd_UniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed", "Unique Code option");
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),
				"Entered Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		try {
			if (btnAdd.isDisplayed()) {

				click2(btnAdd, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
						"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
								+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
						"Add button");
			}
		} catch (Exception e) {
		}
		click2(btnAdd2, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Add button");
		TimeUtil.mediumWait();
		scrollToViewElement(valFormat);
		click2(valFormat, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		TimeUtil.mediumWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
				"Close icon." + "<div><b>*</b> Format Preview window is closed."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
				"Close icon");
		click2(btn_AddItem_Preparation_Workflow, "Click on Add Item button of Workflow.",
				"<div><b>*</b> Add Item button of Workflow should be clicked."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"Add Item button of Workflow." + "<div><b>*</b> Workflow List window is displayed.",
				"Add Item button of Workflow");
		click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
				"Search By Dropdown");
		click2(dd_Unique_Code_WorkFlowList, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed.", "Unique Code option");
		sendKeys(txtBox_WorkFlowList, "Enter valid  Unique Code into Find textbox.", testData.get("WorkFlow"),
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btn_Apply_WorkFlowList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		click2(selectDisplayedRecord_WorkFlowList, "Click on Work Flow hyperlink displayed based on search criteria.",
				"<div><b>*</b> Work Flow hyperlink displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"Work Flow hyperlink");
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
		click2(btn_Add_UserWorkFlow, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Document Preparation Registration initiation screen is displayed.",
				"Add button");
		// ============= reviewer-1===========================//
		click2(docPrepReqReviewerAddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// =========== reviewer-2 ==========================//
		click2(docPrepReqReviewer2AddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		TimeUtil.shortWait();
		click2(tabAssignToGrpApprover2, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");

		click2(reviewer2_Reviewapprovegrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(reviewer2_Reviewapprovegroupclosebutton, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(reviewer2_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// ==================== Approver===============================//

		scrollToViewElement(Approver_AddItembutton);
		click2(Approver_AddItembutton, "Click on 'Add Item' button of 'Approver-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		TimeUtil.shortWait();
		click2(Approver_Assigntogrouprediobutton, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(Approver_Assigntogrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		click2(Approver_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Add button");

		// ....................................................

//		scrollToViewElement(externaldocumentyes);
//		click4(externaldocumentyes, "<div><b>*</b> External Document Choose file field should be displayed.</div>",
//				"<div><b>*</b> External Document Choose file field is displayed.</div>",
//				"Change Uploaded External Document radio button");
//		TimeUtil.shortWait();	
//		// ============== Upload File ====================//
//		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload10Pages"));
//		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
//		sendKeys(Remarks_Reasons, "Enter valid data into Remarks/Reasons textbox.", testData.get("remarksReasons"),
//				"Data should be entered and displayed in a textbox.", "Remarks/Reasons", "Remarks/Reasons textbox");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		
		scrollToViewElement(viewEditHyperlink2);
		TimeUtil.mediumWait();
		click2(viewEditHyperlink2, "Click on 'View/Edit' button.",
				"<div><b>*</b> 'View/Edit' button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"'View/Edit' button." + "<div><b>*</b> Document preview is displayed.", "'View/Edit' button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		editWordDocument();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(hideViewCommentsBtn, "Click on 'Hide/View Comments' button.",
				"<div><b>*</b> 'Hide/View Comments' button should be clicked.</div>"
						+ "<div><b>*</b>Review Comment should be displayed.",
				"'Hide/View Comments' button." + "<div><b>*</b> Review Comeent is displayed.",
				"'Hide/View Comments' button");

		TimeUtil.mediumWait();
		sendKeys(textAreaReviewComment, "Enter comment into 'Remarks/Reasons' textbox.",
				"Review Comment is accepted and made necessary changes",
				"'Remarks/Reasons' should be entered into and it should be displayed in a textbox.", "Remarks/Reasons",
				"'Remarks/Reasons' Textbox");
		TimeUtil.mediumWait();
		scrollToViewElement(acceptReviewCommentBtn);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(acceptReviewCommentBtn, "Click on 'Accept Review Comments' button.",
				"<div><b>*</b> 'Accept Review Comments' button should be clicked.</div>"
						+ "<div><b>*</b>'Review Comments' should be accepted.",
				"'Accept Review Comments' button." + "<div><b>*</b> 'Accept Review Comment' is accepted.",
				"'Accept Review Comments' button");
		TimeUtil.mediumWait();

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click2(reviewCommentsClose, "Click on Review/Comments window close.",
				"<div><b>*</b> Review/Comments window should be closed.</div>",
				"<div><b>*</b> Document preview should be closed.</div>", "Review/Comments window close");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(Remarks_Reasons);
		TimeUtil.mediumWait();
		sendKeys(Remarks_Reasons, "Enter valid data into Remarks/Reasons textbox.", testData.get("remarksReasons"),
				"Data should be entered and displayed in a textbox.", "Remarks/Reasons", "Remarks/Reasons textbox");
		TimeUtil.mediumWait();
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		ScrollRunTimePreview();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();

		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		}
		click2(selectingSecondDocument, "Click on Associate Document.",
				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Associate Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Associate Document");
//		click2(valFormat, "Click on Format hyperlink.",
//				"<div><b>*</b> Format hyperlink should be clicked."
//						+ "<div><b>*</b> Format Preview window should be displayed.",
//				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
//		TimeUtil.shortWait();
//		click2(btnCrossFormat, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
//						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
//				"Close icon." + "<div><b>*</b> Format Preview window is closed."
//						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
//				"Close icon");

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		scrollToViewElement(externaldocumentyes);
		TimeUtil.shortWait();
//		click4(externaldocumentyes, "<div><b>*</b> External Document Choose file field should be displayed.</div>",
//				"<div><b>*</b> External Document Choose file field is displayed.</div>",
//				"Change Uploaded External Document radio button");
//
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//
//		// =============== Upload File ===================//
//		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload10Pages"));
//		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
		sendKeys(Remarks_Reasons, "Enter valid data into Remarks/Reasons textbox.", testData.get("remarksReasons"),
				"Data should be entered and displayed in a textbox.", "Remarks/Reasons", "Remarks/Reasons textbox");
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		ScrollRunTimePreview();

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
		}
		TimeUtil.mediumWait();
		associateUniqueCode = lbl_AssociateDocumentUniqueCode.getText().trim();
		System.out.println("Asscociate Document Unique Code" + associateUniqueCode);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		}
		waitForElementVisibile(btnDonePopUpApproval);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
				"Done button");
	}

	

	// ============== 1 Main and 5 Associate Documents
	// script========================//

	// =======Document Preparation (Document New Flow)initiation ================//

	public void Document_Preparation_Registration_Initaition1Main_5Associates_310(HashMap<String, String> testData,
			String TrainingTaskReq) throws Throwable {

		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);
		}
		setUniquecode(AssociatedocUniquecode = testData.get("assdocUniquecode") + s);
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
//			switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
//			String uniqueCode = "SOP_Main_Doc56666-001-RR1";
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");

		click2(selectingDocument, "Click on Main Document.", "<div><b>*</b> Main Document should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Main Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Main Document");
		click2(btnAddItemDistDept, "Click Add Item button of Distribution - Departments.",
				"<div><b>*</b> Add Item button of Distribution - Departments should be clicked.</div>"
						+ "<div><b>*</b> Department List window should be displayed.</div>",
				"Add Item button of Distribution - Departments."
						+ "<div><b>*</b> Department List window is displayed.</div>",
				"Add Item button");
		TimeUtil.shortWait();
		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
				"Search By Dropdown");
		click2(dd_UniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed", "Unique Code option");
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),
				"Entered Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();

		try {
			if (btnAdd.isDisplayed()) {

				click2(btnAdd, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
						"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
								+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
						"Add button");
			}
		} catch (Exception e) {
		}
		click2(btnAdd2, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Add button");

		// =============Workflow selection=================//

		scrollToViewElement(btn_AddItem_Preparation_Workflow);
		click2(btn_AddItem_Preparation_Workflow, "Click on Add Item button of Workflow.",
				"<div><b>*</b> Add Item button of Workflow should be clicked."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"Add Item button of Workflow." + "<div><b>*</b> Workflow List window is displayed.",
				"Add Item button of Workflow");
		click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
				"Search By Dropdown");
		click2(dd_Unique_Code_WorkFlowList, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed.", "Unique Code option");
		sendKeys(txtBox_WorkFlowList, "Enter valid  Unique Code into Find textbox.", testData.get("WorkFlow"),
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btn_Apply_WorkFlowList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		TimeUtil.mediumWait();
		click2(selectDisplayedRecord_WorkFlowList, "Click on Work Flow hyperlink displayed based on search criteria.",
				"<div><b>*</b> Work Flow hyperlink displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"Work Flow hyperlink");
		TimeUtil.mediumWait();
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
		click2(btn_Add_UserWorkFlow, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Document Preparation Registration initiation screen is displayed.",
				"Add button");
		TimeUtil.shortWait();

		// =================== reviewer-1==============================//
		click2(docPrepReqReviewerAddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		TimeUtil.mediumWait();
		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.mediumWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");
		TimeUtil.shortWait();

		// ======== reviewer-2=================================//
		click2(docPrepReqReviewer2AddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover2, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(reviewer2_Reviewapprovegrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.mediumWait();
		click2(reviewer2_Reviewapprovegroupclosebutton, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		TimeUtil.mediumWait();
		click2(reviewer2_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");
		TimeUtil.shortWait();

		// ============ Approver=======================//
		scrollToViewElement(Approver_AddItembutton);
		click2(Approver_AddItembutton, "Click on 'Add Item' button of 'Approver-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(Approver_Assigntogrouprediobutton, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		TimeUtil.mediumWait();
		click2(Approver_Assigntogrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.mediumWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		click2(Approver_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Add button");
		scrollToViewElement(choosefileUpldFile);

		// ======================Upload Document =====================================//

		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload50MB"));
		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();

		// =====================Training Task=================================
		checkIsElemetPresent(Workiteamtype);
		if (isElemetPresent) {
			boolean tariningTask = Trainingtask_Checkbox.isSelected();
			if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_YES)) {

//						Trainingtask_Checkbox.click();

				click2(btnRunTimePriew, "Click on Preview button.",
						"<div><b>*</b> Preview button should be clicked.</div>"
								+ "<div><b>*</b> Document preview should be displayed.",
						"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			} else {
				if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_NO)) {
					click2(Trainingtask_Checkbox, "Click on 'Iteam Description Select' check box button.",
							"<div><b>*</b> Iteam Description Select checkbox should be Unselected.</div>"
									+ "<div><b>*</b> Checkbox is Unselected.",
							"Iteam Description Select checkbox.", "Iteam Description Select checkbox");

					click2(btnRunTimePriew, "Click on Preview button.",
							"<div><b>*</b> Preview button should be clicked.</div>"
									+ "<div><b>*</b> Document preview should be displayed.",
							"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
				}
			}
		} else {
			click2(btnRunTimePriew, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		}

		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		TimeUtil.shortWait();

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("workTransferInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("workTransferInitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
//				saveUniqueCode(driver, confirmationTextRevision);
		}

		TimeUtil.mediumWait();
		for (int i = 2; i <= 6; i++) {
			System.out.println("Iteration: " + (i + 1));

			List<WebElement> previousVersionAssociateDoc = driver
					.findElements(By.xpath("//table[@id='PrevDocListTab']/tbody/child::tr"));
			if (!previousVersionAssociateDoc.isEmpty()) {
				click4(Previous_Ass_Doc,
						"<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
						"<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed",
						"Associate Document Type");
			} else {
				click4(lblAssociate_Document,
						"<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
						"<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed",
						"Associate Document Type");
			}

			// ------------ repository/section---------------
			if (btnAddItemrepositoryOrSection.isEnabled()) {
				click2(btnAddItemrepositoryOrSection, "Click on Repository/Section Add Item button.",
						"<div><b>*</b> Repository/Section Add item button should be clicked.</div>"
								+ "<div><b>*</b> 'Document Repository List' window should be displayed.</div>",
						"Repository/Section Add Item button.</div>"
								+ "<div><b>*</b> 'Document Repository List' window is displayed.</div>",
						"Add Item button");
				click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
						"<div><b>*</b> Search by Dropdown should be clicked.</div>"
								+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' should be available.</div>",
						"Search By Dropdown.</div>"
								+ "<div><b>*</b> The option to search with 'Document Repository ID', 'Title' are displayed.</div>",
						"Search By Dropdown");
				click2(ddDocRepoID, "Click on 'Document Repository ID' option.",
						"Document Repository ID option should be clicked.", "Document Repository ID option.",
						"Document Repository ID option");
				sendKeys(txtBoxfind, "Enter valid Document Repository ID into the Find textbox.",
						testData.get("findRepositorySection"),
						"Entered Document Repository ID should be displayed in the Find textbox.",
						"Document Repository ID", "Document Repository ID");
				click2(btnApplyRepoOrSec, "Click on Apply button.",
						"<div><b>*</b> Apply button should be clicked.</div>"
								+ "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
						"Apply button.</div>"
								+ "<div><b>*</b> Records are displayed based on the search criteria.</div>",
						"Apply button");
				TimeUtil.shortWait();
				click2(selectiongRepo, "Click on required 'Document Repository ID'.",
						"<div><b>*</b> Document Repository Id should be clicked.</div>"
								+ "<div><b>*</b> 'Section List' window should be displayed.</div>",
						"Document Repository ID</div>" + "<div><b>*</b> 'Section List' window is displayed.</div>",
						"Document Repository ID");
				TimeUtil.shortWait();
				click2(rdoRepoOrSec, "Click on required 'Section ID'.",
						"<div><b>*</b> The selected 'Section ID' radio button should be clicked.</div>"
								+ "<div><b>*</b> Add button should be enabled.</div>",
						"selected 'Section ID' radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>",
						"Section id radio button");
				TimeUtil.shortWait();
				click2(btnAddSectionList, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> 'Section List' window should be closed.</div>"
						+ "<div><b>*</b> Screen should redirect to 'Document Preparation Request Registration Initiation' screen.</div>",
						"Add button.</div>" + "<div><b>*</b> 'Section List 'window is closed.</div>"
								+ "<div><b>*</b> Screen redirected to 'Document Preparation Request Registration Initiation' screen.</div>",
						"Add button");
			}

			try {
				if (documentuniquecodetextbox.isEnabled() && documentuniquecodetextbox.isDisplayed()) {
					sendKeys(documentuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.",
							AssociatedocUniquecode, "Unique Code should be entered and displayed in a textbox.",
							"Unique Code", "Unique Code textbox");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			sendKeys(docTitleDesc, "Enter valid Document Title into Document Title textbox.",
					testData.get("AssdocTitle"), "Entered Document Title should be displayed in a textbox",
					"Document Title", "Document Title textbox");
			sendKeys(txtChangeControlNum, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
					testData.get("chngControlNum"),
					"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
					"Change Control Number", "Change Control Number");

			TimeUtil.mediumWait();
			click2(submitAtAssociateSubmission, "<div><b>*</b> Click on submit button.",
					"<div><b>*</b> submit button should be clicked.</div>"
							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
					"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
			TimeUtil.mediumWait();

			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> Document Preparation"
							+ " Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen is displayed.");
			TimeUtil.mediumWait();
			WebElement element = driver.findElement(By.xpath("//table[@id='ListTab']/tbody/tr[" + i + "]"));

			click2(element, "Click on Associate Document.", "<div><b>*</b> Associate Document should be clicked.</div>"
					+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
					"Associate Document."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
					"Associate Document");

			click2(valFormat, "Click on Format hyperlink.",
					"<div><b>*</b> Format hyperlink should be clicked."
							+ "<div><b>*</b> Format Preview window should be displayed.",
					"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");

			TimeUtil.shortWait();
			click2(btnCrossFormat, "Click on Close icon.",
					"<div><b>*</b> Close icon should be clicked."
							+ "<div><b>*</b> Format Preview window should be closed."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
					"Close icon." + "<div><b>*</b> Format Preview window is closed."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
					"Close icon");
			TimeUtil.shortWait();
			scrollToViewElement(external_docupload);

			// =============== Upload Document ======================================//
			FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload50MB"));
			FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));

			// =====================Training Task=================================
			checkIsElemetPresent(Workiteamtype);
			if (isElemetPresent) {
				boolean tariningTask = Trainingtask_Checkbox.isSelected();
				if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_YES)) {

//						Trainingtask_Checkbox.click();

					click2(btnRunTimePriew, "Click on Preview button.",
							"<div><b>*</b> Preview button should be clicked.</div>"
									+ "<div><b>*</b> Document preview should be displayed.",
							"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
				} else {
					if (tariningTask && TrainingTaskReq.equals(Constants.TRAINING_TASK_NO)) {
						click2(Trainingtask_Checkbox, "Click on 'Iteam Description Select' check box button.",
								"<div><b>*</b> Iteam Description Select checkbox should be Unselected.</div>"
										+ "<div><b>*</b> Checkbox is Unselected.",
								"Iteam Description Select checkbox.", "Iteam Description Select checkbox");

						click2(btnRunTimePriew, "Click on Preview button.",
								"<div><b>*</b> Preview button should be clicked.</div>"
										+ "<div><b>*</b> Document preview should be displayed.",
								"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
					}
				}
			} else {
				click2(btnRunTimePriew, "Click on Preview button.",
						"<div><b>*</b> Preview button should be clicked.</div>"
								+ "<div><b>*</b> Document preview should be displayed.",
						"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			}
			click2(btnRunTimePriew, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			TimeUtil.longwait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			runTimePreviewScrollUpAndDown();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			TimeUtil.shortWait();

			click2(btnCloseRunTimePreview, "Click on Preview close icon.",
					"<div><b>*</b> Preview close icon should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be closed.</div>",
					"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");

			TimeUtil.shortWait();
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
					"<div><b>*</b> submit button should be clicked.</div>"
							+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
					"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
			TimeUtil.mediumWait();

			if (signedByUsername.getAttribute("value").split("\\.")[0]
					.equalsIgnoreCase(ConfigsReader.getPropValue("workTransferInitiatorID"))) {

				E_sign.e_Sign(ConfigsReader.getPropValue("workTransferInitiatorPWD"),
						CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
						CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
			} else {
				E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
						CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
						CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
			}

		}

		TimeUtil.mediumWait();
		associateUniqueCode = lbl_AssociateDocumentUniqueCode.getText().trim();
		System.out.println("Asscociate Document Unique Code" + associateUniqueCode);
		TimeUtil.shortWait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		initiatorUser = signedByUsername.getAttribute("value");
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("workTransferInitiatorID"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("workTransferInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		}
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		waitForElementVisibile(btnDonePopUpApproval);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
				"Done button");

	}
	

	// ============ Preparation Re-Initiation ==================//

	public void Document_Preparation_Registration_ReInitaition1Main_5Associates_310(HashMap<String, String> testData)
			throws Throwable {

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
//		switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(lblDocTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");
//		String uniqueCode = "20252197-001-RR1";
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode,
				"Doc. Unique Code should be entered into and it should be displayed in a textbox.", "Doc. Unique Code",
				"Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
				"Doc. Unique Code");
		TimeUtil.mediumWait();

		click2(selectingDocument, "Click on Main Document.", "<div><b>*</b> Main Document should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Main Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Main Document");
		TimeUtil.shortWait();
		click2(btnAddItemDistDept, "Click Add Item button of Distribution - Departments.",
				"<div><b>*</b> Add Item button of Distribution - Departments should be clicked.</div>"
						+ "<div><b>*</b> Department List window should be displayed.</div>",
				"Add Item button of Distribution - Departments."
						+ "<div><b>*</b> Department List window is displayed.</div>",
				"Add Item button");
		TimeUtil.shortWait();
		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
				"Search By Dropdown");
		click2(dd_UniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed", "Unique Code option");
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),
				"Entered Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		try {
			if (btnAdd.isDisplayed()) {

				click2(btnAdd, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
						"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
								+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
						"Add button");
			}
		} catch (Exception e) {
		}
		click2(btnAdd2, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Add button");
//		scrollToViewElement(valFormat);
//		click2(valFormat, "Click on Format hyperlink.",
//				"<div><b>*</b> Format hyperlink should be clicked."
//						+ "<div><b>*</b> Format Preview window should be displayed.",
//				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
//		TimeUtil.shortWait();
//		click2(btnCrossFormat, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
//						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
//				"Close icon." + "<div><b>*</b> Format Preview window is closed."
//						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
//				"Close icon");
		click2(btn_AddItem_Preparation_Workflow, "Click on Add Item button of Workflow.",
				"<div><b>*</b> Add Item button of Workflow should be clicked."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"Add Item button of Workflow." + "<div><b>*</b> Workflow List window is displayed.",
				"Add Item button of Workflow");
		click2(searchboxDD_WorkFlowList, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Title' are displayed.",
				"Search By Dropdown");
		click2(dd_Unique_Code_WorkFlowList, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed.", "Unique Code option");
		sendKeys(txtBox_WorkFlowList, "Enter valid  Unique Code into Find textbox.", testData.get("WorkFlow"),
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click2(btn_Apply_WorkFlowList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		waitForElementVisibile(selectDisplayedRecord_WorkFlowList);
		click2(selectDisplayedRecord_WorkFlowList, "Click on Work Flow hyperlink displayed based on search criteria.",
				"<div><b>*</b> Work Flow hyperlink displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"Work Flow hyperlink");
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
		click2(btn_Add_UserWorkFlow, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration initiation screen should be displayed.",
				"Add button." + "<div><b>*</b> Document Preparation Registration initiation screen is displayed.",
				"Add button");
		// ============= reviewer-1===========================//
		click2(docPrepReqReviewerAddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		click2(tabAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// =========== reviewer-2 ==========================//
		click2(docPrepReqReviewer2AddItem, "Click on 'Add Item' button of 'Reviewer-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Reviewer-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Reviewer-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		TimeUtil.shortWait();
		click2(tabAssignToGrpApprover2, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");

		click2(reviewer2_Reviewapprovegrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(reviewer2_Reviewapprovegroupclosebutton, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(reviewer2_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");

		// ==================== Approver===============================//

		scrollToViewElement(Approver_AddItembutton);
		click2(Approver_AddItembutton, "Click on 'Add Item' button of 'Approver-1 Assigned To' field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		TimeUtil.shortWait();
		click2(Approver_Assigntogrouprediobutton, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver' Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		click2(Approver_Assigntogrouphyperlink, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		click2(Approver_Addbutton, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Add button");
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
		click4(externaldocumentyes, "<div><b>*</b> External Document Choose file field should be displayed.</div>",
				"<div><b>*</b> External Document Choose file field is displayed.</div>",
				"Change Uploaded External Document radio button");
		TimeUtil.shortWait();

		// ============== Upload File ====================//
		FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload50MB"));
		FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
		sendKeys(Remarks_Reasons, "Enter valid data into Remarks/Reasons textbox.", testData.get("remarksReasons"),
				"Data should be entered and displayed in a textbox.", "Remarks/Reasons", "Remarks/Reasons textbox");
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();

		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		TimeUtil.shortWait();

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();

		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
					"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		}

		TimeUtil.mediumWait();
		for (int i = 2; i <= 6; i++) {
			System.out.println("Iteration: " + (i + 1));
			WebElement element = driver.findElement(By.xpath("//table[@id='ListTab']/tbody/tr[" + i + "]"));
			click2(element, "Click on Associate Document.", "<div><b>*</b> Associate Document should be clicked.</div>"
					+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
					"Associate Document."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
					"Associate Document");
			click2(valFormat, "Click on Format hyperlink.",
					"<div><b>*</b> Format hyperlink should be clicked."
							+ "<div><b>*</b> Format Preview window should be displayed.",
					"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
			TimeUtil.shortWait();
			click2(btnCrossFormat, "Click on Close icon.",
					"<div><b>*</b> Close icon should be clicked."
							+ "<div><b>*</b> Format Preview window should be closed."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
					"Close icon." + "<div><b>*</b> Format Preview window is closed."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
					"Close icon");
			TimeUtil.mediumWait();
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
			click4(externaldocumentyes, "<div><b>*</b> External Document Choose file field should be displayed.</div>",
					"<div><b>*</b> External Document Choose file field is displayed.</div>",
					"Change Uploaded External Document radio button");

			// =============== Upload File ===================//
			FileUploadWithSendKeys(external_docupload, ConfigsReader.getPropValue("PDFUpload50MB"));
			FileUploadWithSendKeys(sourcedoc_upload, ConfigsReader.getPropValue("WordUpload400KB"));
			sendKeys(Remarks_Reasons, "Enter valid data into Remarks/Reasons textbox.", testData.get("remarksReasons"),
					"Data should be entered and displayed in a textbox.", "Remarks/Reasons", "Remarks/Reasons textbox");
			click2(btnRunTimePriew, "Click on Preview button.",
					"<div><b>*</b> Preview button should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be displayed.",
					"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			runTimePreviewScrollUpAndDown();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			TimeUtil.shortWait();

			click2(btnCloseRunTimePreview, "Click on Preview close icon.",
					"<div><b>*</b> Preview close icon should be clicked.</div>"
							+ "<div><b>*</b> Document preview should be closed.</div>",
					"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");

			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			TimeUtil.shortWait();
			click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
					"<div><b>*</b> submit button should be clicked.</div>"
							+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
					"submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
			TimeUtil.shortWait();
			if (signedByUsername.getAttribute("value").split("\\.")[0]
					.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

				E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
						CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
						CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
			} else {
				E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
						CommonStrings.confimation_Msg_docPreparationreg_Ac1.getValue(),
						CommonStrings.confimation_Msg_DocPreparationReg_AR1.getValue());
			}
		}
		TimeUtil.mediumWait();
		associateUniqueCode = lbl_AssociateDocumentUniqueCode.getText().trim();
		System.out.println("Asscociate Document Unique Code" + associateUniqueCode);
		TimeUtil.mediumWait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("preparationInitiatorID"))) {

			E_sign.e_Sign(ConfigsReader.getPropValue("preparationInitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		}
		waitForElementVisibile(btnDonePopUpApproval);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
				"Done button");
	}

}


