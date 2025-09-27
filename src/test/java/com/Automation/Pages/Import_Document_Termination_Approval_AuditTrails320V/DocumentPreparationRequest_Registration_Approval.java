package com.Automation.Pages.Import_Document_Termination_Approval_AuditTrails320V;

import java.util.Properties;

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
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class DocumentPreparationRequest_Registration_Approval extends ActionEngine {
// - main Document Code
	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor
		return initMainDocUniqueCode;
	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator
		initMainDocUniqueCode = mainDocUniqueCode;
// System.out.println("=="+docTitleText);
	}

	Properties prop;
	JavascriptExecutor js = (JavascriptExecutor) driver;
	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docs_iQ_Icon;
	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement document_Manager_Menu;
	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;
	@FindBy(xpath = "//a[text()='Audit Trails']")
	WebElement auditTrailsRevi;
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Preparation Request']")
	WebElement docPrepRequest;
	@FindBy(id = "DMS_Document Manager_Transactions_MENU0001")
	WebElement docPreparationRequest;
	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
	WebElement searchThisPageTxtBox;
	@FindBy(id = "btnClientSearch")
	WebElement searchThisPagebtn;
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBoxClientSearch;
	@FindBy(id = "btnAdvSearch")
	WebElement docPrepReqAdvancedSearch;
	@FindBy(xpath = "//span[@id='btnTtlRcrds']/i")
	WebElement docPrepReqtotalRecordsCountBtn;
	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement ttlRcrdCountMsg;
	@FindBy(xpath = "//button[@class='toast-close-button']")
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
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_Repository']/descendant::tbody/tr")
	WebElement selectiongRepo;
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
	@FindBy(xpath = "//input[@id='VersionType_0']/.")
	WebElement rdoNewBtn;
// revision radio button
	@FindBy(xpath = "//label[text()='Revision']")
	WebElement rdorevisionbtn;
// Document Correction radio button
	@FindBy(xpath = "//input[@id='VersionType_6']/.")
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

	@FindBy(xpath = "//input[@id='PreparationRequest_DocumentCode']")
	WebElement docuniquecodevalue;

// Document Version Number
	@FindBy(xpath = "//label[text()='Document Version Number']")
	WebElement lbldocVersionNum;
// PreparationRequestVersionNo
	@FindBy(id = "PreparationRequest_VersionNo")
	WebElement docPrepReqVerNum;
// Chnage control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']")
	WebElement lblChangeContronNum;
// textbox change control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']/following-sibling::input")
	WebElement txtChangeControlNum;
// enter value error
	@FindBy(id = "PreparationRequest_CcNo-error")
	WebElement errEnterValChnangeCntrlNum;
// ------------------------------------------------------REVIEW/APPROVE ASSIGNED
// TO--------------------------------------------------------------------------------------------------------
// approver title label
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0Code']/parent::div/preceding-sibling::label")
	WebElement lblApproverTitle;
// select value error
	@FindBy(xpath = "//input[@value='PreparationRequest']/following-sibling::span/span[text()='Select Value']")
	WebElement errAppSelectValue;
// approver ADD ITEM
	@FindBy(id = "btnModal_PreparationRequest_ToUserToGroup_0")
	WebElement docPrepReqapproverAddItem;
// approver work Type label
	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeApprover;
// Approver Assign to user
	@FindBy(id = "PreparationRequest_ToUserToGroup_0WorkType_A1_0")
	WebElement rdoAssignToUserApprover;
// Approver assign to group
	@FindBy(id = "PreparationRequest_ToUserToGroup_0WorkType_A1_1")
	WebElement rdoAssignToGrpApprover;
// approver add button
	@FindBy(xpath = "//button[contains(@id,'PreparationRequest_ToUserToGroup_0_selectBtn') and @class='caliber-button-primary']")
	WebElement btnAddApprover;
	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkFlowSelection;
	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeSubHeading;
	@FindBy(xpath = "//label[text()='Incharge']")
	WebElement lblInchargeSubHeading;
	@FindBy(xpath = "(//span[text()='User List'])[1]")
	WebElement lblUserListHeadingSingleUser;
	@FindBy(xpath = "//div[@id='PreparationRequest_UserList0']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUser;
	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserList;
	@FindBy(xpath = "//div[@id='ListTab_filter']/label/input[@class='form-control caliber-textbox d-block']")
	WebElement global_SearchArea;
	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0_CloseBtn']")
	WebElement btn_Close_User_list;
	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement btn_Add_AssignedtoUserApproval;
	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_0']")
	WebElement rdoBtn_AssignToUser;
	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_1']")
	WebElement rdoBtn_AssignToUserGroup;
	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0UserGrpDetBtn']")
	WebElement link_review_ApprovalGroup;
	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement btn_Cancel_ApprovalGroup;
	@FindBy(xpath = "//button[@id='btnModal_PreparationRequest_UserList0']")
	WebElement add_ItemSingle_User;
	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0btnClientSearch']")
	WebElement dd_Search_BoxUserList;
	@FindBy(xpath = "//span[@id='PreparationRequest_UserList0btnClientSearch']")
	WebElement btn_AdvanceSearchUserList;
	@FindBy(xpath = "//span[@id='select2-PreparationRequest_UserList0_selectDdl-container']")
	WebElement dropDownapproverAssignedTo;
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users Name')]")
	WebElement dd_SelectUserLIst_ByUser;
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Role')]")
	WebElement dd_SelectUserLIst_ByRole;
	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_FindTxt']")
	WebElement txtBox_UserList;
	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_RecordLimit']/preceding-sibling::label")
	WebElement labelRecordLimit;
	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_RecordLimit']")
	WebElement textBoxRecordLimit;
	@FindBy(xpath = "//input[@id='PreparationRequest_UserList0_DisplayBtn']")
	WebElement btnApply_UserList;
	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUserSingle; // select by single user from users
	@FindBy(xpath = "//button[@id='PreparationRequest_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSingle; // select by single user from users add button
	@FindBy(xpath = "//button[@id='PreparationRequest_UserList0_cancelBtn']")
	WebElement btn_cancel;
	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSingle;
// approver add button
	@FindBy(id = "PreparationRequest_ToUserToGroup_0_selectBtn")
	WebElement btnAddApprover2;
// Final submit
	@FindBy(id = "btnConfirm_1")
	WebElement finalSubmitRevision;
	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;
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
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_R1_0']/.")
	WebElement rdoAssignToUser;
// Work type Assign to group
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_R1_1']/.")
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
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[1]")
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
	WebElement btnClose;
// Add button Assign to group
	@FindBy(id = "PreparationRequest_ToUserToGroup_0_selectBtn")
	WebElement btnAddAssignToGroups;
// review /approve group
	@FindBy(id = "PreparationRequest_ToUserToGroup_0UserGrpDiv")
	WebElement reviewOrApproveGroup;
// ADD BUTTON (Reviewer assigned to)
	@FindBy(id = "PreparationRequest_ToUserToGroup_0_selectBtn")
	WebElement btnAddReviewerAssignedTo;
// ---------------------------------------------FILE ATTACHMENT
// ANY--------------------------------------------------------------------------------------------------------
// file attach (any) label
	@FindBy(xpath = "//label[text()=' File Attachment(s) If Any ']")
	WebElement lblFileAttachAny;
// add item button file attach any
	@FindBy(id = "btnModal_PreparationRequest_FileAttach")
	WebElement btnAddItemFileAttachAny;
// Docs iq document uploader Label file attach any
	@FindBy(xpath = "//span[text()='docs-iq Document Uploader ']")
	WebElement lblDocUploaderFileAttachAny;
// search button file attach any
	@FindBy(id = "PreparationRequest_FileAttachbtnClientSearch")
	WebElement btnSearchFileAttachAny;
// search button file attach any
	@FindBy(id = "PreparationRequest_FileAttachbtnAdvSearch")
	WebElement btnAdvSearchFileAttachAny;
// close button file attach any
	@FindBy(xpath = "//div[@class='sub-page-layout-search']/span")
	WebElement btnCloseFileAttachAny;
// search files label file attach any
	@FindBy(id = "PreparationRequest_FileAttachSearchFileTabBtn")
	WebElement lblSrchFileAttachAny;
// searchBy label file attach any
	@FindBy(xpath = "//select[@id='PreparationRequest_FileAttach_selectDdl']/../../label")
	WebElement lblSearchByFileAttachAny;
// search by Drop down file attach any
	@FindBy(id = "select2-PreparationRequest_FileAttach_selectDdl-container")
	WebElement ddSearchByFileAttachAny;
// Document code label file attach any
	@FindBy(xpath = "//li[text()='Document Code']")
	WebElement ddDocCodeFileAttachAny;
// Document Description file attach any
	@FindBy(xpath = "//li[text()='Document Description']")
	WebElement ddDocDesFileAttachAny;
// find label file attach any
	@FindBy(xpath = "//input[@id='PreparationRequest_FileAttach_FindTxt']/../../label")
	WebElement lblFindFileAttachAny;
// find textbox file attach any
	@FindBy(id = "PreparationRequest_FileAttach_FindTxt")
	WebElement txtFindFileAttachAny;
// label record limit file attach any
	@FindBy(xpath = "//input[@id='PreparationRequest_FileAttach_RecordLimit']/../label")
	WebElement lblRcrdLmtFileAttachAny;
// selected record files count
	@FindBy(xpath = "//span[@id='PreparationRequest_FileAttach_recordCount']/..")
	WebElement lblFileCountFileAttachAny;
// textbox record limit file attach any
	@FindBy(id = "PreparationRequest_FileAttach_RecordLimit")
	WebElement txtRcrdLmtFileAttachAny;
// Apply button file attach any
	@FindBy(id = "PreparationRequest_FileAttach_DisplayBtn")
	WebElement btnApplyFileAttachAny;
// document code label file attach any
	@FindBy(xpath = "//th[contains(text(),'Document Code')]")
	WebElement lblDocCodeFileAttachAny;
// document description label file attach any
	@FindBy(xpath = "//th[contains(text(),'Document Description')]")
	WebElement lblDocDesFileAttachAny;
	@FindBy(xpath = "//tr[@class='thead-bg']/th[1]")
	WebElement lblDocCodeFileAttachAnyy;
// document description label file attach any
	@FindBy(xpath = "//tr[@class='thead-bg']/th[2]")
	WebElement lblDocDesFileAttachAnyy;
// file name (document code) file attach any
	@FindBy(xpath = "//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm notselected']/../preceding-sibling::td[2]")
	WebElement nameFileAttachAny1;
// button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm
// notselected']/./preceding-sibling::td[1]
// file name (document description) file attach any
	@FindBy(xpath = "//td[contains(text(),'test')]")
	WebElement nameFileAttachAny2;
// add button file attach any
	@FindBy(xpath = "//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm notselected']")
	WebElement btnAddFileAttachAny;
// remove button file attach any
	@FindBy(xpath = "//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm selected']")
	WebElement btnRmvFileAttachAny;
// selected items file attach any
	@FindBy(xpath = "//th[text()=' Selected Items']")
	WebElement lblSelectditems;
// label clear all file attach any
	@FindBy(xpath = "//span[text()='Clear All']")
	WebElement lblClrAllFileAttachAny;
// cancel button file attach any
	@FindBy(id = "PreparationRequest_FileAttach_cancelBtn")
	WebElement btnCnclFileAttachAny;
// select button file attach any
	@FindBy(id = "PreparationRequest_FileAttach_selectBtn")
	WebElement btnSlctFileAttachAny;
// upload files label file attach any
	@FindBy(id = "PreparationRequest_FileAttachUploadFileTabBtn")
	WebElement lblUpldFilesAttachAny;
// Document code file attach any(Upload files)
	@FindBy(xpath = "//label[contains(text(),'Document Code')]")
	WebElement lblDocCodeUpldFile;
// Document code textbox file attach any(Upload files)
	@FindBy(id = "DocumentCode")
	WebElement txtDocCodeUpldFile;
// Document description file attach any(Upload files)
	@FindBy(xpath = "//label[contains(text(),'Document Description')]")
	WebElement lblDocDescUpldFile;
// Document code textbox file attach any(Upload files)
	@FindBy(id = "DocumentDesc")
	WebElement txtDocDescUpldFile;
// keywords label file attach any(Upload files)
	@FindBy(xpath = "//input[@id='KeyWords']/preceding-sibling::label")
	WebElement lblKeyWrdsUpldFile;
// keywords textbox file attach any(Upload files)
	@FindBy(id = "KeyWords")
	WebElement txtKeyWrdsUpldFile;
// File upload label file attach any(Upload files)
	@FindBy(xpath = "//label[text()='File To Upload']")
	WebElement lblFileUpload;
// Choose file (file attach any(Upload files))
	@FindBy(xpath = "//label[text()='Choose File']")
	WebElement choosefileUpldFile;
// file name (file attach any(Upload files))
	@FindBy(xpath = "//div[@class='file-select-name']/span")
	WebElement fileNameUpldFile;
// Upload button (file attach any(Upload files))
	@FindBy(id = "PreparationRequest_FileAttach_submitBtn")
	WebElement btnUpload;
// text after file upload
	@FindBy(xpath = "//div[@class='sweet-alert showSweetAlert visible']")
	WebElement txtMessageupload;
// ok button
	@FindBy(className = "confirm")
	WebElement btnOkUpload;
// advanced search button in file attachment any
	@FindBy(id = "PreparationRequest_FileAttachbtnAdvSearch")
	WebElement advSearchFIleAttchAny;
// cancel button (file attach any(Upload files))
	@FindBy(xpath = "//div[@id='PreparationRequest_FileAttachquickSearch']/following-sibling::span")
	WebElement btnCancelUpldFile;
// ------------------------------------------------------------DEPARTMENT
// TYPE-----------------------------------------------------------------------------------------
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
	@FindBy(xpath = "//div[@id='PreparationRequest_Repositoryquick-search-div']/descendant::input")
	WebElement globalSearchRepoOrSec;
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
// find by textbox
	@FindBy(id = "PreparationRequest_Repository_FindTxt")
	WebElement txtBoxfind;
// record limit in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_RecordLimit']/preceding-sibling::label")
	WebElement lblRecordLimitRepositoryOrSection;
// record limit textbox in repository/section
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
// search by drop down Existing version document¬¬¬¬¬¬¬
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
// find textbox Existing version document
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
// record in limit textbox Existing version document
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
// Existing version Document-->apply button
	@FindBy(id = "PreparationRequest_PrevVerPreReq_DisplayBtn")
	WebElement existingVerDocApplyBtn;
// cancel button Existing version document
	@FindBy(id = "PreparationRequest_PrevVerPreReq_cancelBtn")
	WebElement btnCancelExiVerDoc;
// Existing version Document -->add button
	@FindBy(id = "PreparationRequest_PrevVerPreReq_selectBtn")
	WebElement existingVerDocAddBtn;
// -------------------------------------------------------DOCUMENT
// TITLE-------------------------------------------------------------------------------------------------------------------------------------------------------
// Document Title label
	@FindBy(xpath = "//label[text()='Document Title' and @for='PreparationRequest_DocumentDesc']")
	WebElement lblDocTitle;
	@FindBy(xpath = "//label[@for='PreparationRequest_DocumentDesc']")
	WebElement textBoxDocumentTitle2;
// document title desctription
	@FindBy(id = "PreparationRequest_DocumentDesc")
	WebElement docTitleDesc;
// Document Title textbox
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
// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChngCntrlNUmAT;
// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChngCntrlNUmAT;
// Selecting Document Audit trails
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;
// label Document Preparation Request Audit trails
	@FindBy(id = "MainTitle")
	WebElement lblDocprep;
// label audit trails
	@FindBy(id = "SubTitle")
	WebElement lblAuditTrails;
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']")
	WebElement lblInitiated; // Iniiation label
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[1]")
	WebElement initiated_By; // Initiator Skumar 5
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[2]")
	WebElement initiation_Date; // Initiation Time
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblinitiationRemarks;
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Initiated']/following-sibling::p[3]")
	WebElement initiationRemarks;
// label returned
	@FindBy(xpath = "//td[text()='Returned']")
	WebElement lblRetuned;
// label returned by
	@FindBy(xpath = "//td[text()='Returned']/following-sibling::td[1]")
	WebElement lblReturnedBy;
// label returned by
	@FindBy(xpath = "//td[text()='Returned']/following-sibling::td[2]")
	WebElement lblReturnedOn;
// label returned suggestion
	@FindBy(xpath = "//td[text()='Returned']/following-sibling::td[3]")
	WebElement lblReturnedSuggestion;
// label reinitiated by
	@FindBy(xpath = "//td[text()='Re-initiated']")
	WebElement lblReinitiated;
// label reinitiated by
	@FindBy(xpath = "//td[text()='Re-initiated']/following-sibling::td[1]")
	WebElement lblReinitiatedBy;
// label reinitiated On
	@FindBy(xpath = "//td[text()='Re-initiated']/following-sibling::td[2]")
	WebElement lblReinitiatedOn;
// label reinitiated Suggestion
	@FindBy(xpath = "//td[text()='Re-initiated']/following-sibling::td[3]")
	WebElement lblReinitiatedSuggestion;
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']")
	WebElement lblApproved;// Approved label
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']/following-sibling::p[1]")
	WebElement approved_By;// Approved By Skumar 4
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']/following-sibling::p[2]")
	WebElement approved_Date;//
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']/following-sibling::span[contains(text(),'Remarks/Reason')]")
	WebElement lblApprovedRemarks;
	@FindBy(xpath = "//div[@id='CompareTRN']//p[text()='Approved']/following-sibling::p[3]")
	WebElement approvedRemarks;

// ================================================================================================================================================================
	public DocumentPreparationRequest_Registration_Approval() {
		PageFactory.initElements(driver, this);
	}

// This Method is for Document Preparation request (Revision)
	public void document_preparation_Request_Registration(String documentType, String description, String findRepositorySection,
			String findRepositorySectionTitle, String DocumentUCode,String documentTitle, String chngControlNum) throws Exception {
		TimeUtil.shortWait();
		waitForElementVisibile(docs_iQ_Icon);
		// highLightEle(driver, docs_iQ_Icon, "docsiQIcon.", test);
		click2(docs_iQ_Icon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");
		// highLightEle(driver, document_Manager_Menu, "Document Manager Menu.", test);
		click2(document_Manager_Menu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager Menu");
		scrollToViewElement(transMenu);
		// highLightEle(driver, transMenu, "Transactions Menu.", test);
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu is displayed.</div>",
				"Transactions Menu");
		click2(docPreparationRequest, "Click on Document Preparation Request Menu.",
				"<div><b>*</b> Document Preparation Request Menu should be clicked.</div>"
						+ "<div><b>*</b> 'Main document Type List’ screen should be displayed.</div>",
				"Document Preparation Request Menu.</div>"
						+ "<div><b>*</b> 'Main document Type List' screen is displayed.</div>",
				"Document Preparation Request menu");
		switchToBodyFrame(driver);
		click2(searchThisPagebtn, "Click on 'Search This Page' icon.",
				"<div><b>*</b> Search This Page icon should be clicked.</div>"
						+ "<div><b>*</b> ‘Search This Page’ search textbox should be displayed.</div>",
				"'Search This Page' icon.</div>"
						+ "<div><b>*</b> ‘Search This Page’ search textbox is displayed.</div>",
				"Search This Page icon");
//		waitForElementVisibile(txtBoxClientSearch);
		if (txtBoxClientSearch.isDisplayed()) {
			sendKeys(txtBoxClientSearch, "Enter valid data into the ‘Search This Page’ textbox.", documentType,
					"Entered data should be displayed in the ‘Search This Page’ textbox.", "Document type ",
					"Document type");
		} else {
			click(searchThisPagebtn, "Search button");
			sendKeys(txtBoxClientSearch, "Enter valid data into the ‘Search This Page’ textbox.", documentType,
					"Entered data should be displayed in the ‘Search This Page’ textbox.", "Document type ",
					"Document type");
		}

		TimeUtil.shortWait();
		click2(docPrepReqAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(docPrepReqAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lbldocrecorsPerPage, "Document Records PerPage Label.", test);
		highLightEle(driver, docrecorsPerPage, "Document Records PerPage.", test);
		highLightEle(driver, lbldocpageNumBoxtxt, "Document Page Number Textbox Label.", test);
		highLightEle(driver, docpageNumBoxtxt, "Document Page Number Textbox Label.", test);
		highLightEle(driver, lblSearchBy, "Search By Label.", test);
//		highLightEle(driver, docsearchByDD, "Document Search By Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddTopRec, "Top250 Records Dropdown.", test);
		highLightEle(driver, ddDocsearchBymainDoc, "Search By Main Document Type Dropdown.", test);
		highLightEle(driver, ddDescription, "Description Dropdown.", test);
		highLightEle(driver, ddTopRec, "Top 250 Records Dropdown.", test);
		click2(ddTopRec, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
//		highLightEle(driver, docPrepReqApplyBtn, "Apply button.", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label.", test);
//		highLightEle(driver, docsearchByDD, "Document Search By Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
//		highLightEle(driver, ddDocsearchBymainDoc, "Search By Main Document Type Dropdown.", test);
		click2(ddDocsearchBymainDoc, "Click on 'Main Document Type' option.",
				"<div><b>*</b>' Main Document Type’ option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed. </div>",
				"'Main Document Type’ option.</div>" + "<div><b>*</b> Like textbox is displayed. </div>",
				"Main Document Type option");
//		highLightEle(driver, docPrepReqLiketxtBox, "Document PreparationRequest Like Textbox.", test);
		sendKeys(docPrepReqLiketxtBox, "Enter valid Main Document Type into the Like textbox.", documentType,
				"Entered Main Document Type should be displayed in the Like textbox.</div>", "Main Document Type",
				"Main Document Type");
//		highLightEle(driver, docPrepReqApplyBtn, "Apply button.", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lblmainDocType, "Main Document Type Label.", test);
		highLightEle(driver, lbldescription, "Description Label.", test);
		highLightEle(driver, selectingDoc, "Selecting Document.", test);
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, lblSearchBy, "Search By Label.", test);
//		highLightEle(driver, docsearchByDD, "Document Search By Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
//		highLightEle(driver, ddDescription, "Search By description.", test);
		click2(ddDescription, "Click on 'Description’ option.",
				"<div><b>*</b> Description option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed. </div>",
				"'Description’ option." + "<div><b>*</b> Like textbox is displayed. </div>", "Description option");
//		highLightEle(driver, docLikeTextBox, "Document Preparation Request Like Textbox.", test);
		sendKeys(docLikeTextBox, "Enter valid Description into the Like textbox", description,
				"Entered Description should be displayed in the Like textbox.", "Description", "Description");
//		highLightEle(driver, docPrepReqApplyBtn, "Apply button.", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lblmainDocType, "Main Document Type Label.", test);
		highLightEle(driver, lbldescription, "Description Label.", test);
		click2(selectingDoc, "Click on Main Document Type.", "<div><b>*</b> Main Document Type should be clicked.</div>"
				+ "<div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
				"Main Document Type.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
				"Main Document Type");
		highLightEle(driver, pageTitle, "Document Preparation Request Registration Initiation.", test);
		highLightEle(driver, lbldocType, "Document Type Label.", test);
		highLightEle(driver, docTypeName, documentType, test);
// ------------------------------------------------------department type-----------------------------------------------------------------------------------------
		js.executeScript("arguments[0].scrollIntoView();", lblDeptType);
		highLightEle(driver, lblDeptType, "Department Type Label.", test);
		highLightEle(driver, lblDeptName, "Department Name Label.", test);
// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		highLightEle(driver, lblRepositoryOrSection, "Repository / Section Label.", test);
//		highLightEle(driver, btnAddItemrepositoryOrSection, "Add Item button.", test);
		click2(btnAddItemrepositoryOrSection, "Click on Repository/Section Add Item button.",
				"<div><b>*</b> Repository/Section Add item button should be clicked.</div>"
						+ "<div><b>*</b> ‘Document Repository List’ window should be displayed.</div>",
				"Repository/Section Add Item button.</div>"
						+ "<div><b>*</b> ‘Document Repository List’ window is displayed.</div>",
				"Add Item button");
		highLightEle(driver, lblDocRepoList, "Document Repository List Label.", test);
		highLightEle(driver, btnSearchrepositorysection, "Search RepositorySection button.", test);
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
						+ "<div><b>*</b> The option to search with ‘Document Repository ID’, ‘Title’ should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with ‘Document Repository ID’, 'Title' are displayed.</div>",
				"Search By Dropdown");
//		highLightEle(driver, ddDocRepoID, "Document Repository ID Dropdown.", test);
		click2(ddDocRepoID, "Click on ‘Document Repository ID' option.",
				"Document Repository ID option should be clicked.", "Document Repository ID option.",
				"Document Repository ID option");
		highLightEle(driver, lblPrepReq_Repo_find, "Find Label.", test);
//		highLightEle(driver, txtBoxfind, "Find Textbox.", test);
		sendKeys(txtBoxfind, "Enter valid Document Repository ID into the Find textbox.", findRepositorySection,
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
// click2(btnApplyRepoOrSec, "Click on Apply button.",
//
// "Records should be displayed based on the search criteria.",
//
// "Record are displayed based on thesearch criteria.");
		highLightEle(driver, lblrepoName, "Document Repository Name.", test);
//		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By RepositorySection Dropdown.", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The option to search with ‘DocumentRepository ID’, ‘Title’ should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with ‘Document Repository ID’, 'Title' are displayed.</div>",
				"Search By Dropdown");
//		highLightEle(driver, dDTitleRepoOrSec, "Title Dropdown.", test);
		click2(dDTitleRepoOrSec, "Click on 'Title’ option.", "Title option should be clicked.", "Title option.",
				"Title option");
		highLightEle(driver, lblPrepReq_Repo_find, "Find Label.", test);
		highLightEle(driver, txtBoxfind, "Find Textbox.", test);
		sendKeys(txtBoxfind, "Enter valid Title into the Find textbox.", findRepositorySectionTitle,
				"Entered Title should be displayed in the Find textbox.", "Title", "Title");
		highLightEle(driver, lblRecordLimitRepositoryOrSection, "Records Limit Label.", test);
		highLightEle(driver, txtRecordLimit, "Records Limit Textbox.", test);
//		highLightEle(driver, btnApplyRepoOrSec, "Apply button.", test);
		click2(btnApplyRepoOrSec, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Record are displayed based on the search criteria.</div>",
				"Apply button");
		for (int i = 0; i <= 5; i++)
			try {
// driver.findElement(By.xpath("//table[@id='ListTab']/tbody/tr")).click()
				waitForElementVisibile(selectiongRepo);
				click2(selectiongRepo, "Click on required ‘Document Repository ID’.",
						"<div><b>*</b> Document Repository Id should be clicked.</div>"
								+ "<div><b>*</b> ‘Section List’ window should be displayed.</div>",
						"Document Repository ID</div>" + "<div><b>*</b> ‘Section List’ window is displayed.</div>",
						"Document Repository ID");
				break;
			} catch (StaleElementReferenceException e) {
				e.printStackTrace();
			}
		highLightEle(driver, lblSecList, "Select List Label.", test);
		highLightEle(driver, btnCrossSecList, "Cross button at Section List.", test);
		highLightEle(driver, lblSectionID, " Section ID Label.", test);
		highLightEle(driver, lblSectionTitle, " Section Title Label.", test);
//		highLightEle(driver, rdoRepoOrSec, "Radio button.", test);
		click2(rdoRepoOrSec, "Click on required ‘Section ID’.",
				"<div><b>*</b> The selected ‘Section ID’ radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"selected ‘Section ID’ radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>",
				"Section id radio button");
		highLightEle(driver, btnCancel, " Cancel button.", test);
//		highLightEle(driver, btnAddSectionList, "Add button in Section List.", test);
		click2(btnAddSectionList, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> ‘Section List’ window should be closed.</div>"
				+ "<div><b>*</b> Screen should redirect to ‘Document Preparation Request Registration Initiation’ screen.</div>",
				"Add button.</div>" + "<div><b>*</b> ‘Section List 'window is closed.</div>"
						+ "<div><b>*</b> Screen redirected to ‘Document Preparation Request Registration Initiation’ screen.</div>",
				"Add button");
		highLightEle(driver, lblDeptVersionType, "Document Version Type Label.", test);
		highLightEle(driver, rdoNewBtn, "Version New Radio button.", test);
		highLightEle(driver, rdorevisionbtn, "Vesrion Revision Radio button.", test);
		highLightEle(driver, documentCorrectionRdoBtn, "Version Document Currection Radio button.", test);
		highLightEle(driver, lblDocUniqueCode, "Document Unique Code Label.", test);
		highLightEle(driver, docuniquecodevalue, docuniquecodevalue.getText(), test);
		sendKeys(docuniquecodevalue, "Enter valid Unique Code into the Document Unique Code textbox.",
				DocumentUCode,
				"<div><b>*</b> Document Unique Code should be entered and displayed into the Document Unique Code textbox.</div>",
				"Document Unique Code.</div>", "Document Unique Code textbox");

// -----------------------------------------Document title----------------------------------------------------------------------------------------------------------
		highLightEle(driver, lblDocTitle, "Document Title Label.", test);
//		highLightEle(driver, txtFielddocumentTitle, "Document title textBox .", test);
		sendKeys(txtFielddocumentTitle, "Enter Document Title into the Document Title textbox.", documentTitle,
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
//		highLightEle(driver, applyButtonExiDocTitle, "Apply button.", test);
		click2(applyButtonExiDocTitle, "Click on Apply button.",
				"<div><b>*</b> 'Apply button’ should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"'Apply button'.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
//		highLightEle(driver, buttonCrossExiDocTitle, "cross button.", test);
		click2(buttonCrossExiDocTitle, "Click on Close icon.", "<div><b>*</b> 'Close icon' should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"'Close icon'.</div>"
						+ "<div><b>*</b> Screen redirected to the Document Preparation Request Registration Initiation screen.</div>",
				"Close icon");
		TimeUtil.shortWait();
		highLightEle(driver, lbldocVersionNum, "Document Version Number Label.", test);
		highLightEle(driver, docPrepReqVerNum, docPrepReqVerNum.getText(), test);
		highLightEle(driver, lblChangeContronNum, "Change Control Number Label.", test);
//		highLightEle(driver, txtChangeControlNum, "Change Control Number Textbox.", test);
		sendKeys(txtChangeControlNum, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				chngControlNum,
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");
////----------------------------------------------------------approver-------------------------------------------------------------------------------------------
		highLightEle(driver, lblApproverTitle, "lblApproverAssignedTo", test);
//		highLightEle(driver, docPrepReqapproverAddItem, "btnAddItemApproverReinitate", test);
		click2(docPrepReqapproverAddItem, "Click on 'Add Item' button of ‘Approver-1 Assigned To’ field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		highLightEle(driver, lblWorkSelection, "lblWorkSelection", test);
		highLightEle(driver, btnCloseApp, "btnCloseApp", test);
		highLightEle(driver, lblWorkTypeApprover, "lblWorkTypeApprover", test);
		highLightEle(driver, rdoAssignToUserApprover, "rdoAssignToUserApprover", test);
		highLightEle(driver, rdoAssignToGrpApprover, "rdoAssignToGrpApprover", test);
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
//		highLightEle(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> 'Search by Dropdown' should be clicked.</div>"
						+ "<div><b>*</b> 'User Name' and 'Role' Options should be displayed.</div>",
				"'Search By Dropdown'.</div>" + "<div><b>*</b> 'UserName and 'Role' options are displayed'.",
				"Search By Dropdown");
		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		highLightEle(driver, dd_SelectUserLIst_ByRole, "dd_SelectUserLIst_ByRole", test);
		click2(dd_SelectUserLIst_ByRole, "Click on 'Role' option.", "'Role' option should be clicked.",
				"'Role' option.", "Role option");
		sendKeys(txtBox_UserList, "Enter valid Role into Find textbox.", Constants.role,
				"Entered data should be displayed in the Find textbox.", "'Role'.", "Role");
		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.<div><b>*</b> 'UserName' and 'Role' options should be displayed.",
				"Search By Dropdown.</div>" + "<div><b>*</b> 'User Name' and 'Role' options are displayed.",
				"Search By Dropdown");
//		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		click2(dd_SelectUserLIst_ByUser, "Click on 'User Name' option.", "'User Name' option should be clicked.",
				"'User Name' option.", "User Name option");
//		highLightEle(driver, txtBox_UserList, "Userlist textbox", test);
		sendKeys(txtBox_UserList, "Enter valid User Name into Find textbox.", Constants.users1_YD,
				"Entered User Name should be displayed in the Find textbox.", "User Name.", "User Name");
		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
//				"<div><b>*</b> Search by Dropdown should be clicked.<div><b>*</b> 'User Name' and 'Role' options should be displayed.",
//				"Search By Dropdown.</div>" + "<div><b>*</b> 'User Name' and 'Role' options are displayed.",
//				"Search By Dropdown");
		waitForElementVisibile(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click2(rdo_Button_SelectUserSingle, "Click on User Name radio button.",
				"<div><b>*</b> User Name radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"User Name radio button." + "<div><b>*</b> Add button is enabled.</div>", "User Name radio button");
		highLightEle(driver, btn_cancel, "btn_cancel", test);
		highLightEle(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		click2(btn_Close_User_list, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> Workflow Selection window is displayed.</div>", "Close icon");
		TimeUtil.shortWait();
		click2(rdoAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver’ Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver’ Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		highLightEle(driver, lblReviewOrApproverGroup, "lblReviewOrApproverGroup", test);
//		highLightEle(driver, approverGroupName, "approverGroupName", test);
		click2(approverGroupName, "Click on ‘Reviewer/Approver Group’ hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group’ hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		highLightEle(driver, lblUserList, "lblUserList.", test);
		highLightEle(driver, btnClosePopUp, "btnClosePopUp.", test);
		highLightEle(driver, lblUserName, "lblUserName.", test);
		highLightEle(driver, lblRole, "lblRole.", test);
		highLightEle(driver, name1, name1.getText(), test);
		highLightEle(driver, name2, name2.getText(), test);
		highLightEle(driver, name3, name3.getText(), test);
//		highLightEle(driver, name4, name4.getText(), test);
//		highLightEle(driver, name5, name5.getText(), test);
//		highLightEle(driver, name6, name6.getText(), test);
//		highLightEle(driver, btnClosePopUp, "btnCloseuserGrp.", test);
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");
		scrollToViewElement(finalSubmitRevision);
//		highLightEle(driver, finalSubmitRevision, "final Submission button.", test);
		click2(finalSubmitRevision, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		ESign esign = PageFactory.initElements(driver, ESign.class);
		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_ST"),
				CommonStrings.confimation_Msg_DocPrepReq_Ac.getValue(),
				CommonStrings.confimation_Msg_DocPrepReq_AR.getValue());
		TimeUtil.shortWait();
// String mainDocUniqueCode;
// save unique code of confirmation text
		saveUniqueCode(driver, confirmationTextRevision);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextRevision, "Confirmation Text Approval.", test);
//		highLightEle(driver, btnDonePopUpRevision, "Done button.", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to Main Document Type List screen.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to Main Document Type List screen.</div>",
				"Done button");

	}
}
