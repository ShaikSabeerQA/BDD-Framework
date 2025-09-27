package com.Automation.Pages.Dosument50Mb_Reinitiation;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;

/*
 * This page class is for Document Preparation initiation ,audit trails with out approval ,approval, audit tarils with approval(Revision)
 * transaction
 */
public class DocumentPreparation_approval_AuditTrails_NewFlow_Reinitiation extends ActionEngine {

	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	public static String document_Title;

	// - main Document Code
	public static String initMainDocUniqueCode = "";

	String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor
		return initMainDocUniqueCode;
	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator
		initMainDocUniqueCode = mainDocUniqueCode;
//				System.out.println("=="+docTitleText);
	}

	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	// Audit Trails Menu
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docManagerAuditTrails;

	// document preparation sub menu
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Preparation']")
	WebElement docPreparationSubMenu;

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Preparation Request Initiated Between']")
	WebElement ddAppPreparationInitiatedBetween;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[2]")
	WebElement documentTitle;;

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

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnClientSearch;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	@FindBy(xpath = "//input[@id='Preparation_ExternalFile']")
	WebElement externaldoc_Upload;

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
//----------------------------------------------------------------------------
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

	@FindBy(xpath = "//label[text()='Unique Code']/following-sibling::input")
	WebElement valuniqcode;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lblDocTitle;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::input")
	WebElement valDocTitle;

	@FindBy(xpath = "//input[@id='PreparationRequest_DocumentDesc']")
	WebElement textBoxdoctitleAnnexure;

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

	@FindBy(xpath = "//div[@id='multipopupfilter2_filter']/descendant::input")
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
	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement docPrepReqapproverAddItem;

	// approver work Type label
	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeApprover;

	// Approver Assign to user
	@FindBy(xpath = "//label[@for='Preparation_ToUserToGroup_0WorkType_A1_0']")
	WebElement rdoAssignToUserApprover;

	// Approver assign to group
	@FindBy(xpath = "//label[text()='Assign To Group']")
	WebElement rdoAssignToGrpApprover;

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

	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSingle;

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

	// done button in E_sign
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
	@FindBy(xpath = "//div[@class='form-group']/button[@id='Preparation_ToUserToGroup_0UserGrpDetBtn']")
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

//------------------------------------------------------------------------------------------------------------------------------------------------------
	// label change upload external document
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

	// select value error
	@FindBy(xpath = "//span[@id='Preparation_ExternalFile-error']")
	WebElement errselectValue;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "//label[text()='Choose File']")
	WebElement choosefileUpldFile;

	@FindBy(xpath = "//input[@id='PreviewBtn']")
	WebElement finalPreviewButton;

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
//----------------------------------------------------------Complete AUDIT TRAILS---------------------------------------------------------------------------------------------------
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
	@FindBy(xpath = "//div[@id='approve-status']/span[1]")
	WebElement lblApproveStatus1;

	// Approve Status label audit trail
	@FindBy(xpath = "//div[@id='approve-status']/span[2]")
	WebElement lblApproveStatus2;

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

	// label document writer task E_signed by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lblE_SignedByAuditTrails;

	// valuel document writer task E_signed by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following-sibling::span")
	WebElement valE_SignedByAuditTrails;

	// label document writer task E_signed by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lblE_SignedOnAuditTrails;

	// valuel document writer task E_signed by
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

//-----------------------------Approval ------------------------------------------------------------------------------------------------------------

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
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement lblReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(id = "Remarks")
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

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnClose;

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
	@FindBy(xpath = "//input[@id='btnSubmitTmp']/following-sibling::button")
	WebElement finalSubmitPreparationApproval;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

//------------------------------------Assosiate document---------------------------------------------------------------------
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

	@FindBy(xpath = "//div[@id='PreparationRequest_RepositoryCodeDiv']")
	WebElement textBoxRepositoryOrSection;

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

	@FindBy(xpath = "//span[@id='pageTitle']/span[text()='Existing Document Title List']")
	WebElement headindExistingDocumentTitle;

	@FindBy(id = "PreparationRequest_DocumentTitlebtnClientSearch")
	WebElement buttonSearchExiDocTitle;

	@FindBy(xpath = "//div[@id='PreparationRequest_DocumentTitlequick-search-div']/descendant::input")
	WebElement searchAreaGlobalSearch;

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

	// Document Version Number
	@FindBy(xpath = "//label[text()='Document Version Number']")
	WebElement lbldocVersionNum;

	// document version number value
	@FindBy(xpath = "//label[text()='Document Version Number']/following-sibling::input")
	WebElement valDocVersionNum;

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

//---------------------------------APPROVAL-----------------------------------------------------------------------------
	@FindBy(xpath = "//span[text()=' Document Preparation ']")
	WebElement approvalMainHeading;

	@FindBy(xpath = "//span[text()='Under Approval Documents List']")
	WebElement approvalSubHeading;

	@FindBy(xpath = "//a[text()='View/Comment']")
	WebElement viewOrCommentApproval;

	@FindBy(xpath = "//div[@style='height:500px']/preceding-sibling::div/span")
	WebElement closeviewOrCommentApproval;
	// --------------------xpaths for 320 ------------------
	// -----------Business associate-----
	@FindBy(xpath = "//button[@id='btnModal_Preparation_BSA']")
	WebElement dSA_AddItemButton;

	@FindBy(xpath = "//span[@id='Preparation_BSAbtnClientSearch']")
	WebElement clientSearch_BA;

	@FindBy(xpath = "//div[@id='Preparation_BSAquick-search-div']/descendant::input")
	WebElement search_textBox_BA;

	@FindBy(xpath = "//span[@id='Preparation_BSAbtnAdvSearch']")
	WebElement advance_Search_BA;

	@FindBy(xpath = "//span[@id='Preparation_BSA_CloseBtn']")
	WebElement cross_icon_BA;

	@FindBy(xpath = "//span[@id='select2-Preparation_BSA_selectDdl-container']")
	WebElement uniquCode_dd_BA;

	@FindBy(xpath = "//span[@id='select2-Preparation_BSA_selectDdl-container']/ancestor::span[1]")
	WebElement name_dd_BA;

	@FindBy(xpath = "//ul[@id='select2-Preparation_BSA_selectDdl-results']/li[1]")
	WebElement uniquCode_dd_BA1;

	@FindBy(xpath = "//ul[@id='select2-Preparation_BSA_selectDdl-results']/li[2]")
	WebElement name_dd_BA2;

	@FindBy(xpath = "//input[@id='Preparation_BSA_FindTxt']")
	WebElement find_textbox_BA;

	@FindBy(xpath = "//input[@id='Preparation_BSA_RecordLimit']")
	WebElement recordLimit_BA;

	@FindBy(xpath = "//input[@id='Preparation_BSA_DisplayBtn']")
	WebElement applyButton_BA;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::input")
	WebElement radioButton_BA;

	@FindBy(xpath = "//button[@id='Preparation_BSA_selectBtn']")
	WebElement addButton_BA;

	@FindBy(xpath = "//a[contains(text(),'docs-iq 310 PLANT') and @id='selectedPlant']")
	WebElement version;

//---------------------------work Allocation mapping---------------------------------

	@FindBy(xpath = "//button[@id='btnModal_WorkAlloc_8995']")
	WebElement hyperlink_WorkAllocationMapping;

	@FindBy(xpath = "//button[@id='btnModal_EformIssuance_Eform']")
	WebElement addItemBtn_ActiveDetailsFrom;

	@FindBy(xpath = "//input[@id='WrkAllType_2']/following-sibling::label")
	WebElement assignToGrp_RadioButton;

	@FindBy(id = "EformIssuance_EformbtnClientSearch")
	WebElement searchThisPageIcon_ADFL;

	@FindBy(xpath = "//span[@id='EformIssuance_EformbtnAdvSearch']")
	WebElement advancedSearchIcon_ADFL;

	@FindBy(xpath = "//span[@id='select2-EformIssuance_Eform_selectDdl-container']")
	WebElement searchByDD_ADFL;

	@FindBy(xpath = "//ul[@class='select2-results__options']/li[1]")
	WebElement activityDetailsFrom_dd_ADFL;

	@FindBy(xpath = "//ul[@class='select2-results__options']/li[2]")
	WebElement reviewApprovalWorkFlow_dd_ADFL;

	@FindBy(id = "EformIssuance_Eform_FindTxt")
	WebElement findTextbox_ADFL;

	@FindBy(id = "EformIssuance_Eform_DisplayBtn")
	WebElement applyButton_ADFL;

	@FindBy(id = "EformIssuance_Eform_selectBtn")
	WebElement addButton_ADFL;

	@FindBy(xpath = "//button[@id='EformIssuance_StartDate_btn']")
	WebElement startDate_ADFL;

	@FindBy(xpath = "//button[@id='EformIssuance_TargetDate_btn']")
	WebElement endDate_ADFL;

	@FindBy(xpath = "//textarea[@id='EformIssuance_WorkItemDesc']")
	WebElement workDescription;

	@FindBy(id = "btnConfirm")
	WebElement submitButton_ADFL;

	/*
	 * This Method is for Document Preparation (Revision) initiatipon transaction
	 */

	public void documentPreparation_NewFlow(HashMap<String, String> testData) throws Throwable

	{
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");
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
		TimeUtil.mediumWait();
		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");
		String uniquecode = DocumentPreparationRequest_Approval_Reinitiation.initMainDocUniqueCode;

//--------------------------------------------------------------------------------------
		click2(ddSearchBy, "Click Search By Dropdown.",
				CommonStrings.searchByDropdown_AR.getValue()
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between "
						+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Preparation Under Preparation Documents List screen is displayed.</div>",
				"Record appeared based on search criteria");

////		// Selecting Annexure document
		click2(selectingAssociateDoc, "Click on New Preparation Request (Associated Document Type).",
				"<div><b>*</b> New Preparation Request (Associated Document Type) should be clicked.</div>"
						+ "<div><b>*</b>  Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"New Preparation Request (Associated Document Type)."
						+ "<div><b>*</b> Document Preparation Request Registration Initiation Screen is displayed.</div>",
				"New Preparation Request (Associated Document Type)");
		click2(btnAddItemrepositoryOrSection, "Click on Add Item button of Repository/Section .",
				"<div><b>*</b> Add item button of Repository/Section should be clicked.</div>"
						+ "<div><b>*</b> ‘Document Repository List’ window should be displayed.</div>",
				"Add Item button of Repository/Section.</div>"
						+ "<div><b>*</b> ‘Document Repository List’ window is displayed.</div>",
				"Add Item button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The option to search with ‘Document Repository ID’ and ‘Title’ should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with ‘Document Repository ID’ and 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(ddDocRepoID, "Click on ‘Document Repository ID' option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>"
						+ "<div><b>*</b> Find textbox should be displayed.</div>",
				"Document Repository ID option." + "<div><b>*</b> Find textbox is displayed.</div>",
				"Document Repository ID option");
		sendKeys(txtBoxfind, "Enter valid Document Repository ID into the Find textbox.",
				testData.get("findRepositorySection"),
				"Entered Document Repository ID should be displayed in the Find textbox.", "Document Repository ID",
				"Document Repository ID");
		click2(btnApplyRepoOrSec, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		for (int j = 0; j <= 5; j++) {
			try {
				click2(selectiongRepo, "Click on the record displayed based on search criteria.",
						"<div><b>*</b> Record displayed on search criteria should be clicked."
								+ "<div><b>*</b> Section List window should be displayed.",
						"Record displayed on search criteria." + "<div><b>*</b> Section List window is displayed.",
						"Record appeared on search criteria");

				break;

			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
			}
		}
		click2(rdoRepoOrSec, "Click on the required Section radio button.",
				"<div><b>*</b> The Section radio button should be clicked.</div>"
						+ "<div><b>*</b>Add button should be enabled.</div>",
				"Section radio button.", "Section radio button");
		click2(btnAddRepoOrSection, "Click the Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> ‘Section List’ window should be closed. </div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The ‘Department Type’, ‘Department Name’ and ‘Repository / Section’ "
				+ "should be displayed with all selected fields.",
				"Add button." + "<div><b>*</b> ‘Section List’ window is closed </div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The ‘Department Type’, ‘Department Name’ and "
						+ "‘Repository / Section’ is displayed with all selected fields.",
				"Add button");
		sendKeys(textBoxdoctitleAnnexure, "Enter valid data into the Document Title textbox.",
				testData.get("docTitleAnnexure"), "Entered data should be dipslayed in the Document Title textbox.",
				"Document Title", "Document Title");
		TimeUtil.shortWait();
		scrollToViewElement(submitAtAssociateSubmission);
		click2(submitAtAssociateSubmission, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation" + " Under Preparation Documents List screen is displayed.");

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

		try {

			if (driver.findElement(By.xpath("//select[@id='Preparation_SelRepDom_selectDdl']/preceding-sibling::label"))
					.isDisplayed()) {
				click2(searchboxDD_Departments, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
						"Search By Dropdown");
			} else {

				click2(searchboxDD_Departments, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
						"Search By Dropdown");
			}
		} catch (Exception e) {

		}

		click2(dd_UniqueCode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked."
						+ "<div><b>*</b> Find textbox should be displayed.",
				"Unique Code option." + "<div><b>*</b> Find textbox is displayed", "Unique Code option");
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),
				"Entered Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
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
		sendKeys(txtFind, "Enter valid Department Name into Find textbox.", testData.get("txtFindDeptName"),
				"Entered Department Name should be displayed in the Find textbox.", "Department Name",
				"Department Name");
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnAdd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Remove button should be displayed.</div>"
						+ "<div><b>*</b> 'Selected Items' and 'Clear All' coloumns should be displayed.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"Add button." + "<div>* Remove button is displayed.</div>"
						+ "<div><b>*</b> 'Selected Items' and 'Clear All' coloumns are displayed.</div>"
						+ "<div><b>*</b> Add button is enabled.</div>",
				"Add button");
		click2(btnAdd2, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b>  Department List window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b>  Department List is window closed.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Add button");
		scrollToViewElement(valNoOfCopies);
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
		TimeUtil.shortWait();
		scrollToViewElement(docPrepReqapproverAddItem);
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))
				&& dSA_AddItemButton.isDisplayed()) {
			click2(dSA_AddItemButton, "Click on 'Add Item' button of Business Associate  field.",
					"<div><b>*</b> 'Add Item' button of Business Associate  field should be" + "</div>clicked."
							+ "<div><b>*</b> Business Associate List window should be displayed.</div>",
					"'Add Item' button of Business Associate  field.</div>"
							+ "<div><b>*</b> Business Associate List window is be displayed.</div>",
					"'Add Item' button of Business Associate  field");
			click2(uniquCode_dd_BA, "Click on Search by Dropdown.",
					"<div><b>*</b> 'Search by Dropdown' should be clicked.</div>"
							+ "<div><b>*</b> The options to search with 'Unique Code' and 'Name' should be displayed.</div>",
					"'Search By Dropdown'.</div>" + "<div><b>*</b> The options to search with 'Unique Code' and 'Name' "
							+ "are displayed.",
					"Search By Dropdown");
			click2(name_dd_BA2, "Click on Name option.", "Name option should be clicked.", "Name option is clicked.",
					"Name option");
			sendKeys(find_textbox_BA, "Enter valid data into the Find textbox.", "karan",
					"<div><b>*</b> Entered data should be displayed in the Find textbox.</div>", "Name", "Name");
			click2(applyButton_BA, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(name_dd_BA, "Click on Search by Dropdown.",
					"<div><b>*</b> 'Search by Dropdown' should be clicked.</div>"
							+ "<div><b>*</b> The options to search with 'Unique Code' and 'Name' should be displayed.</div>",
					"'Search By Dropdown'.</div>" + "<div><b>*</b> The options to search with 'Unique Code' and 'Name' "
							+ "are displayed.",
					"Search By Dropdown");
			click2(uniquCode_dd_BA1, "Click on Unique Code option.", "Unique Code option should be clicked.",
					"Unique Code option is clicked.", "Unique Code option");
			sendKeys(find_textbox_BA, "Enter valid data into the Find textbox.", Constants.business_associate,
					"<div><b>*</b> Entered data should be displayed in the Find textbox.</div>", "Unique Code",
					"Unique Code");
			click2(applyButton_BA, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(radioButton_BA, "Click on radio button.",
					"<div><b>*</b> Radio button should be clicked."
							+ "<div><b>*</b> Add button should be enabled.</div>",
					"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
			click2(addButton_BA, "Click on Add button.",
					"<div><b>*</b> Add button should be clicked."
							+ "<div><b>*</b> Business Associate should be selected.</div>"
							+ "<div><b>*</b> Business Associate List should be closed.</div>",
					"Add button.</div>" + "<div><b>*</b> Business Associate is selected.</div>"
							+ "<div><b>*</b> Business Associate List should be closed.</div>",
					"Add button");
		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {

		}
		click2(docPrepReqapproverAddItem, "Click on 'Add Item' button of ‘Approver-1 Assigned To’ field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		TimeUtil.mediumWait();
		click2(rdoAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver’ Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver’ Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		TimeUtil.shortWait();
		click2(approverGroupName, "Click on ‘Reviewer/Approver Group’ hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group’ hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		TimeUtil.shortWait();
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		TimeUtil.shortWait();
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Add button");

		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload50MB"));
		TimeUtil.mediumWait();
		scrollToViewElement(btnRunTimePriew);
		TimeUtil.longwait();
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
//		TimeUtil.shortWait();
		click2(btnCloseRunTimePreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnSubmitMainDocument, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> E_sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> E_sign pop-up is displayed.</div>", "Submit button");

		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen should be displayed.",
				"<div><b>*</b> Document Preparation Under Preparation Documents List screen displayed.");
		TimeUtil.shortWait();
		click2(selectingSecondDocument, "Click on Associate Document.",
				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.</div>",
				"Associate Document."
						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed.</div>",
				"Associate Document");
		scrollToViewElement(lblAllowToViewAssociate);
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
		scrollToViewElement(lblApprovalAssignedToAssociate);
		TimeUtil.mediumWait();
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload50MB"));
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		scrollToViewElement(btnRunTimePriew);
		click2(btnRunTimePriew, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		runTimePreviewScrollUpAndDown();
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
						+ "<div><b>*</b> E_sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> E_sign pop-up is displayed.</div>", "Submit button");
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Document Preparation Under Preparation Document List" + " Screen should be displayed.",
				"<div><b>*</b> Document Preparation Under Preparation Document List" + " Screen is displayed.");
	TimeUtil.shortWait();
		click2(finalPreviewButton, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked."
						+ "<div><b>*</b> Document Preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document Preview is displayed.", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		TimeUtil.longwait();
		TimeUtil.longwait();
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.longwait();
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
				"Main document change history hyperlink."
						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
				"Main document change history hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		scrollDownMethodUsingForSmallDoc();
		scrollUpMethodUsingForSmallDoc();
		TimeUtil.longwait();
		click2(hyperLinkAssociatePreviewApprovalAudit, "Click on Associate document hyperlink.",
				"<div><b>*</b> Associate document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Associate document preview should be displayed.",
				"Associate document hyperlink." + "<div><b>*</b> Associate document preview is displayed.",
				"Associate document hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		TimeUtil.longwait();
		click2(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
				"Click on Associate document change history hyperlink.",
				"<div><b>*</b> Associate document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Associate document change history preview should be displayed.</div>",
				"Associate document change history hyperlink."
						+ "<div><b>*</b> Associate document change history preview is displayed.</div>",
				"Associate document change history hyperlink");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		scrollDownMethodUsingForSmallDoc();
		scrollUpMethodUsingForSmallDoc();
		TimeUtil.shortWait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		TimeUtil.longwait();
		click2(btnCloseExternalDocAuditTrails2, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation "
						+ "Under Preparation Documents List screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Preparation Documents List "
						+ "screen is displayed.</div>",
				"Preview close icon");
		TimeUtil.longwait();
		TimeUtil.longwait();
		click2(btnFinalSubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"), "<div><b>*</b> Document Preparation"
				+ " Group Submission Initiated Unique Code:{Unique Code} should be displayed as confirmation message.",
				"<div><b>*</b> Document Preparation"
						+ " Group Submission Initiated Unique Code:{Unique Code} is displayed as confirmation message.");
		TimeUtil.mediumWait();
		saveUniqueCode(driver, confirmationTextRevision);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",

				"Done button");

	}

	/*
	 * This Method is for Document Preparation initiation (Revision) audit tarils
	 * transaction
	 */

	public void preparationInitiationAuditTrails(HashMap<String, String> testData) throws Throwable {
		waitForElementVisibile(docsiQIcon);
		TimeUtil.shortWait();
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");

//		

		click2(docManagerMenu, "Click on Document Manager Menu.",

				"<div><b>*</b> Document Manager  Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document Manager Menu");

		click2(docManagerAuditTrails, "Click on Audit Trails Menu.",
				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation menu should be displayed.",
				"Audit Trails Menu." + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation menu is displayed.",
				"Audit Trails Menu");
		click2(docPreparationSubMenu, "Click on Document Preparation menu under Audit Trails menu.",
				"<div><b>*</b> Document preparation menu should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Document List screen should be displayed.</div>",
				"Document Preparation menu."
						+ "<div><b>*</b> Document Preparation Document List screen is displayed.</div>",
				"Document Preparation menu");
		switchToBodyFrame(driver);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

		// click(btnAdvancedSearch, "clicking advanced search button");

		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
				+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>* </b>Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
				+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>* </b>Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocTitle, "Click on Doc. Title option.",
				"<div><b>*</b> Doc. Title option should be clicked "
						+ "<div><b>*</b> Like textbox should be displayed.</div>",
				"Doc. Title option." + "<div><b>*</b> Like textbox is displayed.", "Doc. Title option");

		sendKeys(txtLikeDocTitle, "Enter valid Document Title into the Find textbox.", testData.get("docTitle"),
				"Entered Document Title should be displayed in the Find textbox.", "Document Title", "Document Title");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
				+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>* </b>Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppPreparationInitiatedBetween, "Click on Preaparation Request Initiated Between option.",
				"<div><b>*</b> Preparation Request Initiated Between option should be clicked."
						+ "<div><b>*</b> Calender icon should be displayed.</div>",
				"Preparation Request Initiated Between option.</div>"
						+ "<div><b>*</b> Calender icon is displayed.</div>",
				"Preparation Request Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
				+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>* </b>Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");

		// ------------------------------------------------------------------

		sendKeys(txtBoxuniqCode, "Enter valid Document Unique code into textbox.", testData.get("docUniqCode"),
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be "
						+ "displayed with Main and Associate Documents.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed"
						+ " with Main and Associate Documents.</div>",
				"Record appeared based on search criteria");

		click2(selectingDocument, "Click on Main Document.",
				"<div><b>*</b> Main Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be "
						+ "displayed with all the details.</div>" + "<div><b>*</b> All the details should be verified.",
				"Main Document." + "<div><b>*</b> Document Preparation-Audit Trails screen is displayed"
						+ " with all the details.</div>",
				"Main Document");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		scrollToViewElement(lblTopAuditTrails);

		scrollToViewElement(lblPageSizeAuditTrails);

		click2(valFormatAuditTrails, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Format Preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Format Preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen is displayed.</div>",
				"Close icon");
		driver.switchTo().frame(0);

		click2(valExternalDocAuditTrails, "Click on External Document hyperlink.",
				"<div><b>*</b> External Document hyperlink should be clicked."
						+ "<div><b>*</b> Document Preview should be displayed.",
				"External Document hyperlink." + "<div><b>*</b> Document Preview is displayed.",
				"External Document hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
				"Main document change history hyperlink."
						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
				"Main document change history hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();

		click2(btnCloseExternalDocAuditTrails, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails " + "screen is displayed.</div>",
				"Preview close icon");

		driver.switchTo().frame(0);

		scrollToViewElement(lblEventsRe_initiate);

		scrollToViewElement(lblApproveStatus1);

		scrollToViewElement(btnCrossAuditTrailsMain);
		click2(btnCrossAuditTrailsMain, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked."
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be displayed.",
				"Close icon." + "<div><b>*</b> Document Preparation Audit Trails screen is displayed.", "Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click2(selectingSecondDocument, "Click on Associate Document.",
				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be "
						+ "displayed with all the details.</div>" + "<div><b>*</b> All the details should be verified.",
				"Associate Document." + "<div><b>*</b> Document Preparation-Audit Trails screen is displayed"
						+ " with all the details.</div>",
				"Associate Document");
		driver.switchTo().frame(0);

		scrollToViewElement(lblTopAuditTrails);

		scrollToViewElement(lblPageSizeAuditTrails);

		click2(valFormatAuditTrails, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Format Preview window should be displayed.</div>",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.</div>", "Format hyperlink");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked."
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be displayed.",
				"Close icon." + "<div><b>*</b> Document Preparation-Audit Trails screen is displayed", "Close icon");
		driver.switchTo().frame(0);

		click2(valExternalDocAuditTrails, "Click on External Document hyperlink.",
				"<div><b>*</b> External Document hyperlink should be clicked."
						+ "<div><b>*</b> Document Preview should be displayed.",
				"External Document hyperlink." + "<div><b>*</b> Document Preview is displayed.",
				"External Document hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Associate document hyperlink.",
				"<div><b>*</b> Associate document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Associate document preview should be displayed.",
				"Associate document hyperlink." + "<div><b>*</b> Associate document preview is displayed.",
				"Associate document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Associate document change history hyperlink.",
				"<div><b>*</b> Associate document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Associate document change history preview should be displayed.</div>",
				"Associate document change history hyperlink."
						+ "<div><b>*</b> Associate document change history preview is displayed.</div>",
				"Associate document change history hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();

		click2(btnCloseExternalDocAuditTrails, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation "
						+ "Under Preparation Documents List screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation Under Preparation Documents List "
						+ "screen is displayed.</div>",
				"Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);

		scrollToViewElement(lblFinalStatusRe_initiate1);

		// verifyCaptionContains(SearchIcon_Workflow_List, status4);

		scrollToViewElement(lblApproveStatus1);

		scrollToViewElement(btnCrossAuditTrailsMain);
		click2(btnCrossAuditTrailsMain, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked."
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be displayed.",
				"Close icon." + "<div><b>*</b> Document Preparation Audit Trails screen is displayed.", "Close icon");
	}

	public void Dc_preparationApproval(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");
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
		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");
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
		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", initMainDocUniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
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
		scrollToViewElement(btnExportToExcel);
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
		click2(rdoReturn, "Click on Return Radio button.",
				CommonStrings.ReturnRadiobutton_AC.getValue(), CommonStrings.ReturnRadiobutton_AR.getValue(),
				"Approve Radio button");
		scrollToViewElement(linkAdd);
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		click2(rdoApproved, "Click on Approve radio button.",
				CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
				"Approve Radio button");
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
		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				"<div><b>*</b> Document Preparation Registration Approved "
						+ "Unique Code:{Unique Code} should be displayed as confirmation message",
				"<div><b>*</b> Document Preparation Registration Approved "
						+ "Unique Code:{Unique Code} is displayed as confirmation message");
		TimeUtil.mediumWait();
		click2(btnDonePopUpApproval, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",

				"Done button");

	}
	/*
	 * This Method is for Document Preparation initiation (Revision) audit tarils
	 * transaction
	 */

	public void preparationInitiationAuditTrails2(HashMap<String, String> testData) throws Throwable {
		waitForElementVisibile(docsiQIcon);
		TimeUtil.shortWait();

		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");

//		

		click2(docManagerMenu, "Click on Document Manager Menu.",

				"<div><b>*</b> Document Manager  Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Audit Trails should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Audit Trails is displayed.</div>",

				"Document Manager Menu");

		click2(docManagerAuditTrails, "Click on Audit Trails Menu.",
				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation menu should be displayed.",
				"Audit Trails Menu." + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation menu is displayed.",
				"Audit Trails Menu");
		click2(docPreparationSubMenu, "Click on Document Preparation menu under Audit Trails menu.",
				"<div><b>*</b> Document preparation menu should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Document List screen should be displayed.</div>",
				"Document Preparation menu."
						+ "<div><b>*</b> Document Preparation Document List screen is displayed.</div>",
				"Document Preparation menu");
		switchToBodyFrame(driver);

		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
				+ "options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>* </b>Top 250 Records, Doc. Unique Code, Doc. Title, Preparation Request Initiated Between "
						+ "options are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique textbox is displayed.</div>",
				"Doc. Unique Code option");
		String uniquecode = DocumentPreparationRequest_Approval_Reinitiation.mainDocUniqueCode;
//		String uniquecode = "05202445-00";
		sendKeys(txtBoxuniqCode, "Enter valid unique code into the textbox.", uniquecode,
				"Entered Unique Code should be displayed in the textbox.", "Unique Code", "Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be "
						+ "displayed with Main and Associate Documents.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed"
						+ " with Main and Associate Documents.</div>",
				"Record appeared based on search criteria");

		click2(selectingDocument, "Click on Main Document.",
				"<div><b>*</b> Main Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be "
						+ "displayed with all the details.</div>" + "<div><b>*</b> All the details should be verified.",
				"Main Document." + "<div><b>*</b> Document Preparation-Audit Trails screen is displayed"
						+ " with all the details.</div>",
				"Main Document");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		scrollToViewElement(lblTopAuditTrails);
		scrollToViewElement(lblPageSizeAuditTrails);
		click2(valFormatAuditTrails, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Format Preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Format Preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen is displayed.</div>",
				"Close icon");
		driver.switchTo().frame(0);

		click2(valExternalDocAuditTrails, "Click on External Document hyperlink.",
				"<div><b>*</b> External Document hyperlink should be clicked."
						+ "<div><b>*</b> Document Preview should be displayed.",
				"External Document hyperlink." + "<div><b>*</b> Document Preview is displayed.",
				"External Document hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
				"Main document change history hyperlink."
						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
				"Main document change history hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails " + "screen is displayed.</div>",
				"Preview close icon");

		driver.switchTo().frame(0);
		scrollToViewElement(lblEventsRe_initiate);
		scrollToViewElement(lblApproveStatus1);
		scrollToViewElement(btnCrossAuditTrailsMain);
		click2(btnCrossAuditTrailsMain, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked."
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be displayed.",
				"Close icon." + "<div><b>*</b> Document Preparation Audit Trails screen is displayed.", "Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		click2(selectingSecondDocument, "Click on Associate Document.",
				"<div><b>*</b> Associate Document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be "
						+ "displayed with all the details.</div>" + "<div><b>*</b> All the details should be verified.",
				"Associate Document." + "<div><b>*</b> Document Preparation-Audit Trails screen is displayed"
						+ " with all the details.</div>",
				"Associate Document");
		driver.switchTo().frame(0);
		scrollToViewElement(lblTopAuditTrails);
		scrollToViewElement(lblPageSizeAuditTrails);
		click2(valFormatAuditTrails, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked."
						+ "<div><b>*</b> Format Preview window should be displayed.",
				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();

		click2(btnCrossFormat, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Format Preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Format Preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen is displayed.</div>",
				"Close icon");
		driver.switchTo().frame(0);
		click2(valExternalDocAuditTrails, "Click on External Document hyperlink.",
				"<div><b>*</b> External Document hyperlink should be clicked."
						+ "<div><b>*</b> Document Preview should be displayed.",
				"External Document hyperlink." + "<div><b>*</b> Document Preview is displayed.",
				"External Document hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Associate document hyperlink.",
				"<div><b>*</b> Associate document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Associate document preview should be displayed.",
				"Associate document hyperlink." + "<div><b>*</b> Associate document preview is displayed.",
				"Associate document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Associate document change history hyperlink.",
				"<div><b>*</b> Associate document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Associate document change history preview should be displayed.</div>",
				"Associate document change history hyperlink."
						+ "<div><b>*</b> Associate document change history preview is displayed.</div>",
				"Associate document change history hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();

		click2(btnCloseExternalDocAuditTrails, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation-Audit Trails " + "screen is displayed.</div>",
				"Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		scrollToViewElement(lblFinalStatusRe_initiate1);
		// verifyCaptionContains(SearchIcon_Workflow_List, status4);
		scrollToViewElement(lblApproveStatus1);
		scrollToViewElement(btnCrossAuditTrailsMain);
		click2(btnCrossAuditTrailsMain, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked."
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be displayed.",
				"Close icon." + "<div><b>*</b> Document Preparation Audit Trails screen is displayed.", "Close icon");

	}
}