
package com.Automation.Pages.DCFlow_For_ImportedDocument_DC_Flow320V;

import java.util.HashMap;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;

public class DocPreparationReq_DocPreparation_DocPublish_WithApproval_DC_Flow320V extends ActionEngine {

	Properties prop;
	JavascriptExecutor js = (JavascriptExecutor) driver;

	public static String initMainDocUniqueCode = "";
	public static String initAssociateDocUniqueCode = "";

	public static String mainDocUniqueCode;
	public static String AssociateDocUniqueCode;

	public static String UserName = Constants.users320_APP;
	public static String UserGroupName = Constants.usersGroup320_APP;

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
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	@FindBy(xpath = "//a[text()='Audit Trails']")
	WebElement auditTrailsRevi;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Preparation Request']")
	WebElement docPrepRequest;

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

	@FindBy(xpath = "//span[text()='Main Document Type List']")
	WebElement lblmainDocTypeListScreen;

	@FindBy(xpath = "//th[text()='Description']")
	WebElement lbldescription;

	// Document Type
	@FindBy(xpath = "//label[text()=' Document Type ']")
	WebElement lbldocType;

	// document type name
	@FindBy(id = "DocumentTypeLbl")
	WebElement docTypeName;

	// department name
	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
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

	// Document Version Number
	@FindBy(xpath = "//label[text()='Document Version Number']")
	WebElement lbldocVersionNum;

	// PreparationRequestVersionNo
	@FindBy(id = "PreparationRequest_VersionNo")
	WebElement docPrepReqVerNum;

	@FindBy(xpath = "//button[@id='btnModal_PreparationRequest_Product']")
	WebElement docPrepReqproductadditem;

	@FindBy(xpath = "//span[text()='Product List']")
	WebElement labelProductList;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement searchthispagetextbox;

	@FindBy(id = "PreparationRequest_ProductbtnClientSearch")
	WebElement searchthispageicon;

	@FindBy(id = "PreparationRequest_ProductbtnAdvSearch")
	WebElement advancesearchicon;

	@FindBy(id = "PreparationRequest_Product_CloseBtn")
	WebElement closeicon;

	@FindBy(xpath = "//span[@id='select2-PreparationRequest_Product_selectDdl-container']")
	WebElement searchbydropdown;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[@class='select2-results__option select2-results__option--highlighted']")
	WebElement docucodelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[@class='select2-results__option']")
	WebElement docgenericnamelabel;

	@FindBy(id = "PreparationRequest_Product_FindTxt")
	WebElement findtextbox;

	@FindBy(id = "PreparationRequest_Product_RecordLimit")
	WebElement recordlimittextbox;

	@FindBy(id = "PreparationRequest_Product_DisplayBtn")
	WebElement applybutton;

	@FindBy(xpath = "//tbody/child::tr[@class='odd']/child::td/child::input")
	WebElement prodcutradiobutton;

	@FindBy(id = "PreparationRequest_Product_selectBtn")
	WebElement prodcutradioaddbutton;

	// Chnage control number
	@FindBy(xpath = "//label[text()=' Change Control Number ']")
	WebElement lblChangeContronNum;

	// text box change control number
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
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_A1_1']/parent::div")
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

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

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
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_R1_0']/..")
	WebElement rdoAssignToUser;

	// Work type Assign to group
	@FindBy(xpath = "//input[@id='PreparationRequest_ToUserToGroup_0WorkType_R1_1']/..")
	WebElement rdoAssignToGroups;

	// label Review/Approver Group
	@FindBy(xpath = "//label[text()='Review/Approver Group']")
	WebElement lblReviewOrApproverGroup;

	// label approver group name
	@FindBy(id = "PreparationRequest_ToUserToGroup_0UserGrpDetBtn")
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
	@FindBy(id = "Remarks_CloseBtn")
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

	// find text box file attach any
	@FindBy(id = "PreparationRequest_FileAttach_FindTxt")
	WebElement txtFindFileAttachAny;

	// label record limit file attach any
	@FindBy(xpath = "//input[@id='PreparationRequest_FileAttach_RecordLimit']/../label")
	WebElement lblRcrdLmtFileAttachAny;

	// selected record files count
	@FindBy(xpath = "//span[@id='PreparationRequest_FileAttach_recordCount']/..")
	WebElement lblFileCountFileAttachAny;

	// text box record limit file attach any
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
	@FindBy(xpath = "//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm  notselected']/../preceding-sibling::td[2]")
	WebElement nameFileAttachAny1;

	// button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm
	// notselected']/../preceding-sibling::td[1]

	// file name (document description) file attach any
	@FindBy(xpath = "//td[contains(text(),'test')]")
	WebElement nameFileAttachAny2;

	// add button file attach any
	@FindBy(xpath = "//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm  notselected']")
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

	// Document code text box file attach any(Upload files)
	@FindBy(id = "DocumentCode")
	WebElement txtDocCodeUpldFile;

	// Document description file attach any(Upload files)
	@FindBy(xpath = "//label[contains(text(),'Document Description')]")
	WebElement lblDocDescUpldFile;

	// Document code text box file attach any(Upload files)
	@FindBy(id = "DocumentDesc")
	WebElement txtDocDescUpldFile;

	// keywords label file attach any(Upload files)
	@FindBy(xpath = "//input[@id='KeyWords']/preceding-sibling::label")
	WebElement lblKeyWrdsUpldFile;

	// keywords text box file attach any(Upload files)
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
	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lblDeptType;

	// Department
	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement deptname;
	// --------------------------------------------------REPOSITORY/SECTION---------------------------------------------------------------------------------------------
	// label repository/section
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]")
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

	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_Repository']/descendant::tbody/tr")
	WebElement selectiongRepo;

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
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr/child::td/child::input")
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

	// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChngCntrlNUmAT;

	// change cotrol number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChngCntrlNUmAT;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::span")
	WebElement description_MainDocument;

	// ================================================================================================================================================================

	// ............................ Request
	// Approval...................................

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
	@FindBy(xpath = "/html/body/div[3]/div[4]/button[2]")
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

	/*
	 * // Selecting Document
	 *
	 * @FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]") WebElement
	 * selectingDocApproval;
	 */

	// label document preparation request
	@FindBy(xpath = "//span[text()=' Document Preparation Request ']/../..")
	WebElement lblDocPrep;

	// label registration approval
	@FindBy(id = "SubTitle")
	WebElement lblRegApp;

	// Revision title lable
	@FindBy(className = "audit-revision-region-title")
	WebElement lblRevisionTitle;

	// Revision value label
	@FindBy(className = "audit-revision-region-value")
	WebElement lblRevisionValue;

	// document type label
	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lblDocumentType;

	// Document value label
	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement valDocumentValue;

	// label document Repository / section
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]")
	WebElement lblDocumentRepoORSec;

	// document Repository / section value
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]/following-sibling::span")
	WebElement valDocRepoOrSec;

	// Document version type label
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lblDocVersionType;

	// Document version type value
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement valDocVersionType;

	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement existingversiondocument;

	// Initial Document Title label
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lblInitialDocTitle;

	// Initial Document Title value
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement valInitialDocTitle;

	// Unique Code Definition label
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lblUniqCodeDefinition;

	// Unique Code Definition value
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement valUniqCodeDefinition;

	// Document unique code label
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lblDocUniqCode;

	// Document unique code value
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valDocUniqCode;

	// Caption value label
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]")
	WebElement lblCaptionValue;

	// Caption value value
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]/following-sibling::span")
	WebElement valCaptionValue;

	// File attachment if any label
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement lblFileAttIfAny;

	// File attachment if any value
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement valFileAttIfAny;

	// Department Type value
	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement valDeptType;

	// Department name value
	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement valDeptName;

	// Existing version document label
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]")
	WebElement lblExistingVersionDoc;

	// Existing version document value
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement valExistingVersionDoc;

	// Final Document Title Label
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lblFinalDocTitle;

	// Final Document Title value
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement valFinalDocTitle;

	// Document Based code label
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lblDocBaseCode;

	// Document Based code value
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement valDocBaseCode;

	// document version number Label
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lblDocVersionNum;

	// document version number value
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement valDocVersionNum;

	// Approval assigned to label
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblApprovalAssigned;

	// Approval assigned to value
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valApprovalAssigned;

	// Events Label
	@FindBy(xpath = "//span[text()='Events']")
	WebElement lblEvents;

	// Approve Status label audit trail
	@FindBy(xpath = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:']")
	WebElement lblApproveStatusReviAt1;

	// Approve Status label audit trail
	@FindBy(xpath = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Completed:']")
	WebElement lblApproveStatusReviAt2;

	// Approve Status
	@FindBy(className = "approve-status")
	WebElement lblApproveStatus;

	@FindBy(xpath = "//h6[@class='status_heading']")
	WebElement finalstatus;

	@FindBy(xpath = "//span[text()='Events']")
	WebElement events;
	// initiated label
	@FindBy(xpath = "//span[@class='roundcolor']/following-sibling::p")
	WebElement lblInitiated;

	// initiated by (name) label
	@FindBy(xpath = "//p[@class='status-message']/following-sibling::p[1]")
	WebElement lblInitiatedBy;

	// initiated on (date and time) label
	@FindBy(xpath = "//p[@class='status-message']/following-sibling::p[2]")
	WebElement lblInitiatedOn;

	@FindBy(xpath = "//span[@class='event-span event-text']")
	WebElement remarksreasons;

	@FindBy(xpath = "//span[@class='event-span event-text']/following-sibling::p")
	WebElement remarksreasonstext;

	// label decision
	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement lblDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement rdoApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']")
	WebElement rdoReturn;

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
	@FindBy(xpath = "//td[text()='Re-initiated']/following-sibling::td[1]")
	WebElement lblReinitiatedSuggestion;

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

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement lblResonsOrRemarksStandReasonsOrRemarks;

	// label modify
	@FindBy(xpath = "//input[@data-ucode='modify']/.")
	WebElement lblmodify;

	// modify radio button
	@FindBy(xpath = "//input[@data-ucode='modify']")
	WebElement rdoModify;

	// initiated label
	@FindBy(xpath = "//input[@data-ucode='Initiated']/.")
	WebElement lblInitiatedAdd;

	// initiated radiobutton
	@FindBy(xpath = "//input[@data-ucode='Initiated']")
	WebElement rdoInitiated;

	// Returned label
	@FindBy(xpath = "//input[@data-ucode='Returned']/.")
	WebElement lblReturned;

	// Returned radiobutton
	@FindBy(xpath = "//input[@data-ucode='Returned']")
	WebElement rdoReturned;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement lblReIntiated;

	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']/.")
	WebElement rdoReIntiated;

	// Approved label
	@FindBy(xpath = "//input[@data-ucode='Approved']/.")
	WebElement lblapproved;

	// Approved radio button
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement rdoApproved;

	// Dropped label
	@FindBy(xpath = "//input[@data-ucode='Dropped']/.")
	WebElement lblDropped;

	// Dropped radio button
	@FindBy(xpath = "//input[@data-ucode='Dropped']")
	WebElement rdoDropped;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']/.")
	WebElement lblModified;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']")
	WebElement rdoModified;

	// Transferred label
	@FindBy(xpath = "//input[@data-ucode='Transferred']/.")
	WebElement lblTransferred;

	// Transferred radio button
	@FindBy(xpath = "//input[@data-ucode='Transferred']")
	WebElement rdoTransferred;

	// (As per client requirement & should be approved) label
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']/.")
	WebElement lblClientReqiAndApprove;

	// (As per client requirement & should be approved) radio button
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']")
	WebElement rdoClientReqiAndApprove;

	// (Some changes are required & should be returned) label
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']/.")
	WebElement lblChangesAndReturn;

	// (Some changes are required & should be returned) radio button
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']")
	WebElement rdoChangesAndReturn;

	// Init label
	@FindBy(xpath = "//input[@data-ucode='Init']/.")
	WebElement lblInit;

	// Init label radio button
	@FindBy(xpath = "//input[@data-ucode='Init']")
	WebElement rdoInit;

	// Done label
	@FindBy(xpath = "//input[@data-ucode='Done ']/.")
	WebElement lblDone;

	// Done label radio button
	@FindBy(xpath = "//input[@data-ucode='Done ']")
	WebElement rdoDone;

	// Initiate label
	@FindBy(xpath = "//input[@data-ucode='Initiate']/.")
	WebElement lblInitiate;

	// Initiate label radio button
	@FindBy(xpath = "//input[@data-ucode='Initiate']")
	WebElement rdoInitiate;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']/.")
	WebElement lblinactvated;

	// radio inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']")
	WebElement rdoinactvated;

	// Remarks cancel button
	@FindBy(id = "Remarks_cancelBtn")
	WebElement btnRemarksCancel;
//
	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	// final submit button
	@FindBy(xpath = "//span[@class='float-left field-validation-valid']/following-sibling::button")
	WebElement finalSubmit;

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

	@FindBy(xpath = "//div[@id='approve-status']/span[1]")
	WebElement approverStatus1;

	@FindBy(xpath = "//div[@id='approve-status']/span[2]")
	WebElement approverStatus2;

	public static String valusername = "";
	public static String valApprovergroupname = "";

	// This Method is for Document Preparation request (Revision)

	public void DocPreparationRequest_Doc_Revision(HashMap<String, String> testData) throws Exception {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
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
		scrollToViewElement(transMenu);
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

		highLightEle(driver, lblmainDocTypeListScreen, "Main Document Type List Screen", test);

		click2(searchThisPagebtn, "Click on 'Search This Page' icon.",
				"<div><b>*</b> Search This Page icon should be clicked.</div>"
						+ "<div><b>*</b> ‘Search This Page’ search textbox should be displayed.</div>",
				"'Search This Page' icon.</div>"
						+ "<div><b>*</b> ‘Search This Page’ search textbox is displayed.</div>",
				"Search This Page icon");
//		if (searchThisPageTxtBox.isDisplayed()) {
//			sendKeys(searchThisPageTxtBox, "Enter valid data into the ‘Search This Page’ textbox.", documentType,
//					"Entered data should be displayed in the ‘Search This Page’ textbox.", "Document type ",
//					"Document type");
//		} else {
//			click(searchThisPagebtn, "Search button");
//			sendKeys(searchThisPageTxtBox, "Enter valid data into the ‘Search This Page’ textbox.", documentType,
//					"Entered data should be displayed in the ‘Search This Page’ textbox.", "Document type ",
//					"Document type");
//		}

		sendKeys(searchThisPageTxtBox, "Enter invalid data into the 'Search This Page' textbox.",
				Constants.docUnqiueCodeInvalidData,
				"Entered data should be displayed in the 'Search This Page' textbox.", "Invalid Document type ",
				"Invalid Document type");
		TimeUtil.shortWait();
		sendKeys(searchThisPageTxtBox, "Enter valid data into the 'Search This Page' textbox.",
				testData.get("documentType"), "Entered data should be displayed in the 'Search This Page' textbox.",
				"Document type ", "Document type");
		searchThisPageTxtBox.clear();
		TimeUtil.shortWait();
		click2(searchThisPagebtn, "Click on 'Search This Page' icon.", CommonStrings.ClientSearchClose_AC.getValue(),
				CommonStrings.ClientSearchClose_AR.getValue(), "Search This Page icon");
		TimeUtil.shortWait();
		highLightEle(driver, docPrepReqAdvancedSearch, "Document PreparationRequest AdvancedSearch.", test);
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, docPrepReqAdvancedSearch, "Document PreparationRequest AdvancedSearch", test);
		highLightEle(driver, lbldocrecorsPerPage, "Document Records PerPage Label", test);
		highLightEle(driver, docrecorsPerPage, "Document Records PerPage", test);
		highLightEle(driver, lbldocpageNumBoxtxt, "Document Page Number Textbox Label", test);
		highLightEle(driver, docpageNumBoxtxt, "Document Page Number Textbox Label", test);
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		highLightEle(driver, docsearchByDD, "Document Search By Dropdown", test);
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
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
		click2(ddDocsearchBymainDoc, "Click on 'Main Document Type' option.",
				"<div><b>*</b>' Main Document Type’ option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed. </div>",
				"'Main Document Type’ option.</div>" + "<div><b>*</b> Like textbox is displayed. </div>",
				"Main Document Type option");

		// Invalid Val
		sendKeys(docPrepReqLiketxtBox, "Enter invalid 'Main Document Type' into the Like textbox.",
				Constants.docUnqiueCodeInvalidData,
				"Entered Main Document Type should be displayed in the Like textbox.</div>",
				"Invalid Main Document Type", "Main Document Type");

		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");

		TimeUtil.shortWait();
		sendKeys(docPrepReqLiketxtBox, "Enter valid Main Document Type into the Like textbox.",
				testData.get("documentType"),
				"Entered Main Document Type should be displayed in the Like textbox.</div>", "Main Document Type",
				"Main Document Type");

		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		String description = description_MainDocument.getText();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Record Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Record Count Close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, lblSearchBy, "Search By Label.", test);
//			highLightEle(driver, docsearchByDD, "Document Search By Dropdown.", test);
		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
//			highLightEle(driver, ddDescription, "Search By description.", test);
		click2(ddDescription, "Click on 'Description’ option.",
				"<div><b>*</b> Description option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed. </div>",
				"'Description’ option." + "<div><b>*</b> Like textbox is displayed. </div>", "Description option");
//			highLightEle(driver, docLikeTextBox, "Document Preparation Request Like Textbox.", test);

		// Invalid Val
		sendKeys(docLikeTextBox, "Enter invalid Description into the Like textbox", Constants.docTitleInvalidData,
				"Entered Description should be displayed in the Like textbox.", "Invalid Description", "Description");
//			highLightEle(driver, docPrepReqApplyBtn, "Apply button.", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		sendKeys(docLikeTextBox, "Enter valid Description into the Like textbox", description,
				"Entered Description should be displayed in the Like textbox.", "Description", "Description");
//			highLightEle(driver, docPrepReqApplyBtn, "Apply button.", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");

		click2(docsearchByDD, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> Top 250 records, Main Document Type, Description options are displayed.</div>",
				"Search By Dropdown");
		click2(ddDocsearchBymainDoc, "Click on 'Main Document Type' option.",
				"<div><b>*</b>' Main Document Type' option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed. </div>",
				"'Main Document Type' option.</div>" + "<div><b>*</b> Like textbox is displayed. </div>",
				"Main Document Type option");

		sendKeys(docPrepReqLiketxtBox, "Enter valid Main Document Type into the Like textbox.",
				testData.get("documentType"),
				"Entered Main Document Type should be displayed in the Like textbox.</div>", "Main Document Type",
				"Main Document Type");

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
//			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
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
		highLightEle(driver, docTypeName, "Document Type", test);
//			// ------------------------------------------------------department type-----------------------------------------------------------------------------------------
		js.executeScript("arguments[0].scrollIntoView();", lblDeptType);
		highLightEle(driver, lblDeptType, "Department Type Label", test);
		highLightEle(driver, lblDeptName, "Department Name Label", test);
//			// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
//		highLightEle(driver, lblRepositoryOrSection, "Repository / Section Label", test);
		click2(btnAddItemrepositoryOrSection, "Click on Repository/Section Add Item button.",
				"<div><b>*</b> Repository/Section Add item button should be clicked.</div>"
						+ "<div><b>*</b> ‘Document Repository List’ window should be displayed.</div>",
				"Repository/Section Add Item button.</div>"
						+ "<div><b>*</b> ‘Document Repository List’ window is displayed.</div>",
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
						+ "<div><b>*</b> The option to search with ‘Document Repository ID’, ‘Title’ should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with ‘Document Repository ID’, 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(ddDocRepoID, "Click on ‘Document Repository ID' option.",
				"Document Repository ID option should be clicked.", "Document Repository ID option.",
				"Document Repository ID option");
		highLightEle(driver, lblPrepReq_Repo_find, "Find Label.", test);

		// Invalid Val
		sendKeys(txtBoxfind, "Enter invalid Document Repository ID into the Find textbox.",
				Constants.RepositosyIDInvalidData,
				"Entered Document Repository ID should be displayed in the Find textbox.",
				"Invalid Document Repository ID", "Document Repository ID");
		click2(btnApplyRepoOrSec, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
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
						+ "<div><b>*</b> The option to search with ‘DocumentRepository ID’, ‘Title’ should be available.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The option to search with ‘Document Repository ID’, 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(dDTitleRepoOrSec, "Click on 'Title’ option.", "Title option should be clicked.", "Title option.",
				"Title option");
		highLightEle(driver, lblPrepReq_Repo_find, "Find Label.", test);
		highLightEle(driver, txtBoxfind, "Find Textbox.", test);
		// Invalid Data
		sendKeys(txtBoxfind, "Enter invalid Title into the Find textbox.", Constants.RepositoryTitleInvalidData,
				"Entered Title should be displayed in the Find textbox.", "Invalid Title", "Title");
		click2(btnApplyRepoOrSec, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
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
				click2(selectiongRepo, "Click on required ‘Document Repository ID’.",
						"<div><b>*</b> Document Repository Id should be clicked.</div>"
								+ "<div><b>*</b> ‘Section List’ window should be displayed.</div>",
						"Document Repository ID</div>" + "<div><b>*</b> ‘Section List’ window is displayed.</div>",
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
		click2(rdoRepoOrSec, "Click on required ‘Section ID’.",
				"<div><b>*</b> The selected ‘Section ID’ radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"selected ‘Section ID’ radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>",
				"Section id radio button");
		highLightEle(driver, btnCancel, " Cancel button", test);
		highLightEle(driver, btnAddSectionList, "Add button in Section List", test);
		click2(btnAddSectionList, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> ‘Section List’ window should be closed.</div>"
				+ "<div><b>*</b> Screen should redirect to ‘Document Preparation Request Registration Initiation’ screen.</div>",
				"Add button.</div>" + "<div><b>*</b> ‘Section List 'window is closed.</div>"
						+ "<div><b>*</b> Screen redirected to ‘Document Preparation Request Registration Initiation’ screen.</div>",
				"Add button");
		highLightEle(driver, lblDeptVersionType, "Document Version Type Label", test);
		highLightEle(driver, rdoNewBtn, "Version New Radio button", test);
		highLightEle(driver, rdorevisionbtn, "Vesrion Revision Radio button", test);
		highLightEle(driver, documentCorrectionRdoBtn, "Version Document Currection Radio button", test);
		click4(documentCorrectionRdoBtn,
				"<div><b>*</b> Existing Version Document field along with Add Item button should be displayed.",
				"<div><b>*</b> Existing Version Document field along with Add Item button is displayed.",
				"Document Correction radio button");
		TimeUtil.shortertWait();

		// -------------------------------Existing version
		// document-----------------------------------------------------------------------------------------------------------
		highLightEle(driver, lblExtDocVersion, "Existing Version Document Label", test);
		highLightEle(driver, existingVersionDocumentAddItem, "Existing Version Document Add Item", test);
		click4(existingVersionDocumentAddItem, "<div><b>*</b> Document List window should be displayed.",
				"<div><b>*</b> Document List is displayed.", "Existing Version Document Add Item");
		TimeUtil.mediumWait();
		highLightEle(driver, lblDocListExiVerDoc, "Document List Label", test);
		highLightEle(driver, btnSearchExiVerDoc, "Search button", test);
		highLightEle(driver, btnAdvancedExiVerDoc, "Advanced Search button", test);
		highLightEle(driver, btnCloseExiVerDoc, "Close button", test);
		try {

			if (driver.findElement(By.xpath("//select[@id='PreparationRequest_PrevVerPreReq_selectDdl']/../label"))
					.isDisplayed()) {
				highLightEle(driver, searchBYExiVerDoc, "Search By Existing Vesrion Document", test);
				highLightEle(driver, ddSearchByExiVerDoc, "Search By Existing Vesrion Document Dropdown", test);
			} else {
				click(btnAdvancedExiVerDoc, "Addvanced Search in Existing Document Version");
				highLightEle(driver, searchBYExiVerDoc, "Search By Existing Vesrion Document", test);
				highLightEle(driver, ddSearchByExiVerDoc, "Search By Existing Vesrion Document Dropdown", test);
			}
		} catch (Exception e) {

		}

		highLightEle(driver, searchBYExiVerDoc, "Search By Existing Vesrion Document", test);
		highLightEle(driver, ddSearchByExiVerDoc, "Search By Existing Vesrion Document Dropdown", test);
		click4(ddSearchByExiVerDoc,
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");
		highLightEle(driver, ddDocTitleExiVerDoc, "Document Title Existing Vesrsion Document Dropdown", test);
		click4(ddDocTitleExiVerDoc, "", "", "Document Title option");
		highLightEle(driver, lblfndInExiVerDoc, "Find Label", test);
		highLightEle(driver, txtFindByExiVerDoc, "Find Textbox Label", test);

		sendKeys(txtFindByExiVerDoc, "Enter invalid Document Title into the Find textbox.",
				Constants.docTitleInvalidData, "Entered Document Title should be displayed in the Find textbox.",
				"Invalid Document Title", "Document Title");
		click4(existingVerDocApplyBtn, CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		sendKeys(txtFindByExiVerDoc, "Enter valid Document Title into the Find textbox.",
				testData.get("findExistingVersionDocumenttitle"),
				"Entered Document Title should be displayed in the Find textbox.", "Document Title", "Document Title");

		highLightEle(driver, recordLimitExiVerDoc, "Records Limit Label", test);
		highLightEle(driver, txtRecordLimitExiVerDoc, "Records Limit Textbox", test);
		highLightEle(driver, existingVerDocApplyBtn, "Apply button", test);
		click4(existingVerDocApplyBtn, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are displayed based on the search criteria.</div>", "Apply button");
		TimeUtil.shortWait();
		click4(ddSearchByExiVerDoc2,
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Document Unique Code' and 'Document Title' are displayed.",
				"Search By Dropdown");
		highLightEle(driver, ddDocUniqCodeExiVerDoc, "Document Uniquecode Dropdown", test);
		click4(ddDocUniqCodeExiVerDoc, "", "", "Document Uniquecode option");
		highLightEle(driver, lblfndInExiVerDoc, "Find Label", test);
		highLightEle(driver, txtFindByExiVerDoc, "Find Textbox Label", test);
		String uniquecode = Import_Initiation_DC_Flow320V.mainDocUniqueCode;
//		String uniquecode="Pepcid_M816-000";
		TimeUtil.shortertWait();

		sendKeys(txtFindByExiVerDoc, "Enter invalid Document Unique Code into the Find textbox.",
				Constants.docUnqiueCodeInvalidData,
				"Entered Document Unique Code should be displayed in the Find textbox.", "Document Unique Code",
				"Invalid Document Unique Code");
		click4(existingVerDocApplyBtn, CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		sendKeys(txtFindByExiVerDoc, "Enter valid Document Unique Code into the Find textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the Find textbox.", "Document Unique Code",
				"Document Unique Code");
		highLightEle(driver, recordLimitExiVerDoc, "Records Limit Label", test);
		highLightEle(driver, txtRecordLimitExiVerDoc, "Records Limit Textbox", test);
		highLightEle(driver, existingVerDocApplyBtn, "Apply button", test);
		click4(existingVerDocApplyBtn, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are displayed based on the search criteria.</div>", "Apply button");

		TimeUtil.longwait();
		TimeUtil.longwait();
		highLightEle(driver, rdoExiVerDoc, "Existing Version Document Radio button", test);
		click4(rdoExiVerDoc, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of record displayed based on seach criteria");
		highLightEle(driver, btnCancelExiVerDoc, "Cancel button", test);
		highLightEle(driver, existingVerDocAddBtn, "Add button", test);
		click4(existingVerDocAddBtn, "", "", "Add button");
		highLightEle(driver, lblDocUniqueCode, "Document Unique Code Label", test);
		highLightEle(driver, docUniqueCodeType, "Existing Document Unique code", test);
		// -----------------------------------------Document
		// title----------------------------------------------------------------------------------------------------------
		highLightEle(driver, lblDocTitle, "Document Title Label", test);
		highLightEle(driver, docTitleDesc, "Existing Document Unique code", test);
		highLightEle(driver, btnPOPUPExiDocTitle, "Existing Document Titles button", test);
		highLightEle(driver, lbldocVersionNum, "Document Version Number Label", test);
		highLightEle(driver, docPrepReqVerNum, docPrepReqVerNum.getText(), test);

		highLightEle(driver, docPrepReqVerNum, docPrepReqVerNum.getText(), test);

		// ...................................Product
		// Code.......................................................................
//		click4(docPrepReqproductadditem, "<div><b>*</b> Product List window should be displayed.</div>",
//				"<div><b>*</b> Product List window is displayed.</div>", "Product Add Item button");
//		highLightEle(driver, labelProductList, labelProductList.getText(), test);
//		click4(searchthispageicon, "<div><b>*<b> Seach This Page Seacrh textbox should be disappeared.<div>",
//				"<div><b>*<b> Seach This Page Seacrh textbox is disappeared.<div>", "Search This Page icon");
//		click4(searchthispageicon, "<div><b>*<b> Seach This Page Seacrh textbox should be appeared.<div>",
//				"<div><b>*<b> Seach This Page Seacrh textbox is appeared.<div>", "Search This Page icon");
//		sendKeys(searchthispagetextbox, "Enter valid Product Unique Code into the 'Search This Page Search textbox.",
//				product, "Entered Product Unique Code should be displayed in the 'Search This Page Search textbox.",
//				"Unique Code", "Search This Page Search textbox");
//		
//		highLightEle(driver, advancesearchicon, "AdvanceSearch icon.", test);
////		click4(advancesearchicon, "<div><b>*</b> The available search filter options should be disappeared.</div>",
////				"<div><b>*</b> Available search filter options are disappeared.</div>", "Advance Search icon");
////		click4(advancesearchicon,
////				"<div><b>*</b> The option to  search with ‘Top 250 Records’, ‘Records Per Page’ and ‘Page No.’ should be displayed as '20’ and ‘1’.</div>",
////				"<div><b>*</b> The option to search with ‘Top 250 Records’, ‘Records Per Page' and ‘Page No.’ are displayed as ‘20’ and ‘1’.</div>",
////				"Advance Search icon");
//		highLightEle(driver, closeicon, "Close icon.", test);
//		click4(searchbydropdown,
//				"<div><b>*</b> Option to select 'Unique Code' and 'Generic Name' should be displayed.</div>",
//				"div><b>*</b> Option to select 'Unique Code' and 'Generic Name' are displayed.</div>",
//				"Search By dropdown");
//		highLightEle(driver, docucodelabel, "UniqueCode label", test);
//		highLightEle(driver, docgenericnamelabel, "Generic Name Label", test);
//		click4(docgenericnamelabel, "", "", "Genric Name option");
//		sendKeys(findtextbox, "Enter valid Genric Name into the Find textbox.", genricName,
//				"Entered Genric Name should be displayed in a textbox.", "Genric Name", "Find textbox");
//		highLightEle(driver, recordlimittextbox, recordlimittextbox.getText(), test);
//		click4(applybutton, "<div><b>*</b> Records should be displayed based on search criteria.</div>",
//				"<div><b>*</b> Records are displayed based on search criteria.</div>", "Apply button");
//		click4(searchbydropdown,
//				"<div><b>*</b> Option to select 'Unique Code' and 'Generic Name' should be displayed.</div>",
//				"div><b>*</b> Option to select 'Unique Code' and 'Generic Name' are displayed.</div>",
//				"Search By dropdown");
//		highLightEle(driver, docucodelabel, "UniqueCode option", test);
//		click4(docucodelabel, "", "", "Unique Code option");
//		sendKeys(findtextbox, "Enter valid Unique Code into the Find textbox.", product,
//				"Entered Unique Code should be displayed in a textbox.", "Unique Code", "Find textbox");
//		highLightEle(driver, recordlimittextbox, recordlimittextbox.getText(), test);
//		click4(applybutton, "<div><b>*</b> Records should be displayed based on search criteria.</div>",
//				"<div><b>*</b> Records are displayed based on search criteria.</div>", "Apply button");
//		click4(prodcutradiobutton,
//				"<div><b>*</b> Radio button should be selected.</div> <div> Add button should be enabled.</div>",
//				"<div><b>*</b> Radio button is selected.</div> <div> Add button is enabled.</div>.</div>",
//				"Radio button");
//		click4(prodcutradioaddbutton,
//				"<div><b>*</b> Product List window should be closed.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.</div>",
//				"<div><b>*</b> Product List window is closed.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.</div>",
//				"Add button");

		// ...........................................................................................................................
		highLightEle(driver, lblChangeContronNum, "Change Control Number Label.", test);
		sendKeys(txtChangeControlNum, "Enter valid Change Control Number into the 'Change Control Number 'textbox.",
				testData.get("chngControlNum"),
				"Entered Change Control Number should be displayed in the 'Change Control Number' textbox.",
				"Change Control Number", "Change Control Number");

		// --------------------------------------------reviewer-----------------------------------------------------------------------------------------------------------
//			/*
//			 * highLightEle(driver, reviewerAssignedTo);
//			 * highLightEle(driver,reviewerAssignedToErrMsg );
//			 * verifyExactCaption(reviewerAssignedToErrMsg,ConfigsReader.getPropValue(
//			 * "selectvalue")); highLightEle(driver,btnAddItemReviewerAssignedTo); click(
//			 * btnAddItemReviewerAssignedTo,"Add items button at  reviewer assigned to");
//			 * highLightEle(driver, lblWorkFlow); highLightEle(driver,rdoAssignToUser );
//			 * highLightEle(driver,rdoAssignToGroups );
//			 * click(rdoAssignToGroups,"Assign To Group Radio Button");
//			 * highLightEle(driver,btnAddAssignToGroups); click(btnAddAssignToGroups,
//			 * "Add button  Assign to group");
//			 */
		////// ----------------------------------------------------------approver-------------------------------------------------------------------------------------------
		js.executeScript("arguments[0].scrollIntoView();", docPrepReqapproverAddItem);

		highLightEle(driver, lblApproverTitle, "Approver-1 Assigned To Label", test);
		highLightEle(driver, docPrepReqapproverAddItem, "Approver-1 Assigned To Add Iteam button", test);
		click2(docPrepReqapproverAddItem, "Click on 'Add Item' button of ‘Approver-1 Assigned To’ field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		highLightEle(driver, lblWorkSelection, "Workflow Selection Label", test);
		highLightEle(driver, btnCloseApp, "Close button", test);
		highLightEle(driver, lblWorkTypeApprover, "Work Type Label", test);
		highLightEle(driver, rdoAssignToUserApprover, "Assign To User Label", test);
		highLightEle(driver, rdoAssignToGrpApprover, "Assign To Group Label", test);
//			click(rdoAssignToGrpApprover, " Assign To Group Radio button");
//			highLightEle(driver, lblReviewOrApproverGroup, "Review/Approver Group Label", test);
//			highLightEle(driver, lblWorkSelection, "lblWorkSelection", test);
//			highLightEle(driver, btnCloseApp, "btnCloseApp", test);
//			highLightEle(driver, lblWorkTypeApprover, "lblWorkTypeApprover", test);
//			highLightEle(driver, rdoAssignToUserApprover, "rdoAssignToUserApprover", test);
//			highLightEle(driver, rdoAssignToGrpApprover, "rdoAssignToGrpApprover", test);
		highLightEle(driver, add_ItemSingle_User, "Add item button", test);
		click2(add_ItemSingle_User, "Click on Incharge 'Add Item' button.",
				"<div><b>*</b> Incharge 'Add Item' button should be clicked.</div> "
						+ "<div><b>*</b> Users List window should be displayed.</div>",
				"Incharge 'Add Item' button.</div>" + "<div><b>*</b> Users List window is displayed.</div>",
				"Incharge Add Item button");
//			waitForElementVisibile(lblUserListHeadingSingleUser);
//			highLightEle(driver, lblUserListHeadingSingleUser, "lblUserListHeadingSingleUser", test);
//			click(global_searchIcon_UserList, "global_searchIcon_UserList");
//			sendText(global_SearchArea, Constants.users1, "global_SearchArea");
		waitForElementVisibile(btn_Close_User_list);
		highLightEle(driver, btn_Close_User_list, "btn_Close_User_list", test);
		highLightEle(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		highLightEle(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click4(dropDownapproverAssignedTo, "<div><b>*</b> 'User Name' and 'Role' Options should be displayed.</div>",
				"<div><b>*</b> 'UserName and 'Role' options are displayed'.", "Search By Dropdown");
		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		highLightEle(driver, dd_SelectUserLIst_ByRole, "dd_SelectUserLIst_ByRole", test);
		click2(dd_SelectUserLIst_ByRole, "Click on 'Role' option.", "'Role' option should be clicked.",
				"'Role' option.", "Role option");
		sendKeys(txtBox_UserList, "Enter valid Role into Find textbox.", Constants.role320_APP + "%",
				"Entered data should be displayed in the Find textbox.", "'Role'.", "Role");
		highLightEle(driver, labelRecordLimit, "Record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		highLightEle(driver, btnApply_UserList, "Apply button", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.<div><b>*</b> 'UserName' and 'Role' options should be displayed.",
				"Search By Dropdown.</div>" + "<div><b>*</b> 'User Name' and 'Role' options are displayed.",
				"Search By Dropdown");
		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		click2(dd_SelectUserLIst_ByUser, "Click on 'User Name' option.", "'User Name' option should be clicked.",
				"'User Name' option.", "User Name option");
		sendKeys(txtBox_UserList, "Enter valid User Name into Find textbox.", UserName + "%",
				"Entered User Name should be displayed in the Find textbox.", "User Name.", "User Name");
		highLightEle(driver, labelRecordLimit, "Record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		highLightEle(driver, btnApply_UserList, "Apply button", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		waitForElementVisibile(rdo_Button_SelectUserSingle);
//		waitForElementVisibile(rdo_Button_SelectUserSingle);

//		WebElement Username = driver.findElement(By.xpath("//table[@id='ListTab']/tbody/child::tr/child::td"));
//		valusername = Username.getText();
//		System.out.println("UserName" + valusername);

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
		highLightEle(driver, rdoAssignToGrpApprover, "Assign To Group Label", test);
		highLightEle(driver, approverGroupName, approverGroupName.getText(), test);

		WebElement Approvergroupname = driver
				.findElement(By.xpath("//button[@id='PreparationRequest_ToUserToGroup_0UserGrpDetBtn']"));
		valApprovergroupname = Approvergroupname.getText();
		System.out.println("UserName" + valApprovergroupname);

		click2(approverGroupName, "Click on 'Reviewer/Approver Group' hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group' hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		highLightEle(driver, lblUserList, "User List Label", test);
		highLightEle(driver, btnClosePopUp, "Close button", test);

		highLightEle(driver, lblUserName, "User Name Label", test);
		highLightEle(driver, lblRole, "Role Label", test);
		highLightEle(driver, name1, name1.getText(), test);
		highLightEle(driver, name2, name2.getText(), test);
//		highLightEle(driver, name3, name3.getText(), test);
//			highLightEle(driver, name4, name4.getText(), test);
//			highLightEle(driver, name5, name5.getText(), test);
//			highLightEle(driver, name6, name6.getText(), test);

		highLightEle(driver, btnClosePopUp, "Close button", test);
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> WorkFlow selection window is displayed.</div>", "Close icon");
		click2(btnAddApprover, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Registration Initiation screen.</div>",
				"Add button"
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Registration Initiation screen.</div>",
				"Add button");
//			js.executeScript("arguments[0].scrollIntoView();", lblFileAttachAny);
		//// -------------------------------------------------File attachment
		//// any-------------------------------------------------------------------------------------------------------------
//			highLightEle(driver, lblFileAttachAny, "File Attachment(s) If Any Label", test);
//			highLightEle(driver, btnAddItemFileAttachAny, "File Attachment(s) If Any Add button", test);
//			click(btnAddItemFileAttachAny, "click File Attachment(s) If Any Add button");
		//
//			highLightEle(driver, lblDocUploaderFileAttachAny, "Upload File(s) Label", test);
//			highLightEle(driver, btnSearchFileAttachAny, "Search File(s) Label", test);
//			highLightEle(driver, btnAdvSearchFileAttachAny, "Advanced Search button", test);
//			highLightEle(driver, btnCloseFileAttachAny, "Close button", test);
//			int s = 0;
//			prop = ConfigsReader.readProperties("./configs/configuration.properties");
//			if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//				s = TextUtils.randomNumber(6);
//			}
//			setUniquecode(Uniquecode = uploadFileText + s);
//			highLightEle(driver, lblUpldFilesAttachAny, "Upload File(s) Label", test);
//			click(lblUpldFilesAttachAny, "Upload File(s)");
//			highLightEle(driver, lblDocCodeUpldFile, "Document Code Label", test);
//			highLightEle(driver, txtDocCodeUpldFile, "Document Code Textbox", test);
//			sendText(txtDocCodeUpldFile, Uniquecode, Uniquecode);
//			highLightEle(driver, lblDocDescUpldFile, "Document Description Label", test);
//			highLightEle(driver, txtDocDescUpldFile, "Document Description Textbox", test);
//			sendText(txtDocDescUpldFile, Uniquecode, Uniquecode);
//			highLightEle(driver, lblKeyWrdsUpldFile, "Keyword(s) Label", test);
//			highLightEle(driver, txtKeyWrdsUpldFile, "Keyword(s) Textbox", test);
//			sendText(txtKeyWrdsUpldFile, Uniquecode, Uniquecode);
//			highLightEle(driver, lblFileUpload, "File To Upload Label", test);
//			highLightEle(driver, choosefileUpldFile, "Choose File Browse button", test);
//			click(choosefileUpldFile, "Choose File Browse button");
//			uploadDocument(ConfigsReader.getPropValue("PDfUpload"));
//			highLightEle(driver, btnUpload, "Upload button", test);
//			click(btnUpload, "Upload button");
//			TimeUtil.shortWait();
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
////			highLightEle(driver, txtMessageupload, txtMessageupload.getText(), test);
////			highLightEle(driver, btnOkUpload, btnOkUpload.getText(), test);
////			click(btnOkUpload, btnOkUpload.getText());
//			TimeUtil.shortWait();
//			Robot rbt=new Robot();
//			rbt.keyPress(KeyEvent.VK_ENTER);
		//
//			highLightEle(driver, lblSrchFileAttachAny, "Search File(s) Label", test);
//			click(lblSrchFileAttachAny, "Search File(s)");
//			try {
//				if (driver.findElement(By.id("select2-PreparationRequest_FileAttach_selectDdl-container")).isDisplayed()) {
//					highLightEle(driver, ddSearchByFileAttachAny, "Search By Dropdown", test);
//				} else {
//					click(advSearchFIleAttchAny, "advanced search button at file attch any");
//					highLightEle(driver, ddSearchByFileAttachAny, "Advanced Search By Dropdown", test);
//				}
		//
//			} catch (Exception e) {
		//
//			}
//			click(ddSearchByFileAttachAny, "Search By Dropdown");
//			highLightEle(driver, ddDocCodeFileAttachAny, "Document Code", test);
//			click(ddDocCodeFileAttachAny, "Document Code");
//			highLightEle(driver, lblFindFileAttachAny, "Find Label", test);
//			highLightEle(driver, txtFindFileAttachAny, "Find Textbox", test);
//			highLightEle(driver, lblRcrdLmtFileAttachAny, "Records Limit Label", test);
//			highLightEle(driver, txtRcrdLmtFileAttachAny, "Records Limit Textbox", test);
//			highLightEle(driver, btnApplyFileAttachAny, "Apply button", test);
//			click(btnApplyFileAttachAny, "Apply button");
//			highLightEle(driver, lblSearchByFileAttachAny, "Search By Label", test);
//			highLightEle(driver, ddSearchByFileAttachAny, "Search By Dropdown", test);
//			click(ddSearchByFileAttachAny, "Search By Dropdown");
//			highLightEle(driver, ddDocDesFileAttachAny, "Document Description", test);
//			click(ddDocDesFileAttachAny, "Document Description");
//			highLightEle(driver, lblFindFileAttachAny, "Find Label", test);
//			highLightEle(driver, txtFindFileAttachAny, "Find Textbox", test);
		//
//			highLightEle(driver, lblRcrdLmtFileAttachAny, "Records Limit Label", test);
//			highLightEle(driver, txtRcrdLmtFileAttachAny, "Records Limit Textbox", test);
//			for (int i = 0; i <= 3; i++)
//				try {
//					driver.findElement(By
//							.xpath("//button[@class='PreparationRequest_FileAttachAddRemoveBtn btn btn-sm  notselected']"))
//							.click();
//					break;
		//
//				} catch (StaleElementReferenceException e) {
//					e.printStackTrace();
//				}
//			highLightEle(driver, btnRmvFileAttachAny, "Remove FileAttachAny button", test);
//			highLightEle(driver, lblSelectditems, "Selected Items Label", test);
//			highLightEle(driver, lblClrAllFileAttachAny, "Clear All Label", test);
//			highLightEle(driver, btnCnclFileAttachAny, "Cancel button", test);
//			highLightEle(driver, btnSlctFileAttachAny, "Select FileAttch Any", test);
//			click(lblSrchFileAttachAny, "SearchFiles");
//			click(btnSlctFileAttachAny, "Add button");
		js.executeScript("arguments[0].scrollIntoView();", finalSubmitRevision);
		highLightEle(driver, finalSubmitRevision, "final Submission button", test);
		click2(finalSubmitRevision, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();

		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("PasswordMDM1"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click4(EsignProceed,
				"<div><b>*</b> Confirmation Message should be displayed as Document Preparation Request Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"<div><b>*</b> Confirmation Message is displayed as Document Preparation Request Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.shortWait();

		// .................................. // Save UniqueCode //
		// ..........................................................
		saveUniqueCode(driver, confirmationTextRevision);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
		highLightEle(driver, confirmationTextRevision, "Confirmation Text Approval.", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to Main Document Type List screen.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to Main Document Type List screen.</div>",
				"Done button");

	}

	// ........................................ // Preparation Request Registration
	// Approval //...............................................

	public void doccorrection_docPrepReqApproval(HashMap<String, String> testData) {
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

		String uniquecode = DocPreparationReq_DocPreparation_DocPublish_WithApproval_DC_Flow320V.mainDocUniqueCode;
		// ------------------------------------------------------------------

		sendKeys(txtBxSearchThisPage, "Enter invalid Document Unique code into 'Search this Page' search textbox.",
				Constants.docUnqiueCodeInvalidData,
				"<div><b>*</b> Document Unique Code should be entered and displayed into a textbox.</div>",
				"Invalid Document Unique Code.</div>", "Search this page textbox");

		TimeUtil.shortWait();
		sendKeys(txtBxSearchThisPage, "Enter valid Document Unique code into 'Search this Page' search textbox.",
				uniquecode, "<div><b>*</b> Document Unique Code should be entered and displayed into a textbox.</div>",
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
		highLightEle(driver, lblRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, lblpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, lblSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);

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
		// Invlid Val

		sendKeys(txtBoxuniqCode, "Enter invalid Unique Code into 'Unique Code'textbox.",
				Constants.docUnqiueCodeInvalidData,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Invalid Unique Code", "Doc. Unique Code Textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniquecode,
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
		// Invalid Val

		sendKeys(txtLikeDocTitle, "Enter invalid Document Title into 'Document Title' textbox.",
				Constants.docTitleInvalidData,
				"Document Title should be entered into'Document title' textbox and it should be displayed in a textbox.</div>",
				"Invalid Document Title", "Document Title Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButtonInavaliData_AC.getValue(),
				CommonStrings.ApplyButtonInavaliData_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("docTitle") + "%",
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
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniquecode,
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
		highLightEle(driver, lblDocumentUniqCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);

		if (valueDocumentUniqueCode.isDisplayed()) {
			click2(valueDocumentUniqueCode, "Click on 'Doc. Unique Code.",
					"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document Preparation Request Registration Initiation screen should be displayed.",
					"Doc. Unique Code.</div><div><b>*</b> Document Preparation Request Registration Initiation screen is displayed.",
					"Doc. Unique Code");
			highLightEle(driver, lblDocPrep, "Document Preparation Request Label.", test);
			highLightEle(driver, lblRegApp, "Registration Approval Label.", test);
			highLightEle(driver, lblRevisionTitle, "Revision NO. Label.", test);
			highLightEle(driver, lblRevisionValue, "Revision Value Label.", test);
			// highLightEle(driver, lblDocumentType, "Document Type Label.", test);
			highLightEle(driver, valDocumentValue, valDocumentValue.getText(), test);
			// highLightEle(driver, lblDeptType, "Department Type Label.", test);
			highLightEle(driver, valDeptType, valDeptType.getText(), test);
			// highLightEle(driver, lblDocumentRepoORSec, "Document Repository/Section
			// Label.", test);
			highLightEle(driver, valDocRepoOrSec, valDocRepoOrSec.getText(), test);
			// highLightEle(driver, lblDeptName, "Department Name Label.", test);
			highLightEle(driver, valDeptName, valDeptName.getText(), test);
			// highLightEle(driver, lblDocVersionType, "Document Version Type Label.",
			// test);
			highLightEle(driver, valDocVersionType, valDocVersionType.getText(), test);
			// highLightEle(driver, existingversiondocument,
			// existingversiondocument.getText(), test);
			// highLightEle(driver, lblInitialDocTitle, "Initial Document Title Label.",
			// test);
			highLightEle(driver, valInitialDocTitle, "Document Title", test);
			// highLightEle(driver, lblFinalDocTitle, "Final Document Title Label.", test);
			highLightEle(driver, valFinalDocTitle, "Document Title", test);
			// highLightEle(driver, lblUniqCodeDefinition, "Unique Code Definition Label.",
			// test);
			highLightEle(driver, valUniqCodeDefinition, valUniqCodeDefinition.getText(), test);
			// highLightEle(driver, lblDocBaseCode, "Document Base Code Label.", test);
			highLightEle(driver, valDocBaseCode, "Document Title", test);
			scrollToViewElement(valDocUniqCode);
			// highLightEle(driver, lblDocUniqCode, "Document Unique Code Label.", test);
			highLightEle(driver, valDocUniqCode, "Document Unique Code", test);
			// highLightEle(driver, lblDocVersionNum, "Document Version Number Label.",
			// test);
			highLightEle(driver, valDocVersionNum, valDocVersionNum.getText(), test);
			scrollToViewElement(valChngCntrlNUmAT);
			// highLightEle(driver, lblChngCntrlNUmAT, "Change Control Number Label.",
			// test);
			highLightEle(driver, valChngCntrlNUmAT, valChngCntrlNUmAT.getText(), test);
			// highLightEle(driver, lblApprovalAssigned, "Approver-1 Assigned To Label.",
			// test);
			highLightEle(driver, valApprovalAssigned, valApprovalAssigned.getText(), test);
			highLightEle(driver, finalstatus, "Final Status : Initiated Label.", test);
			highLightEle(driver, events, "Events.", test);
			// highLightEle(driver, lblInitiated, "Initiated.", test);
			// highLightEle(driver, lblInitiatedBy, lblInitiatedBy.getText(), test);
			// highLightEle(driver, lblInitiatedOn, lblInitiatedOn.getText(), test);
			highLightEle(driver, remarksreasons, "Remarks/Reasons Label.", test);
			highLightEle(driver, remarksreasonstext, remarksreasonstext.getText(), test);
			highLightEle(driver, approverStatus1, approverStatus1.getText(), test);
			highLightEle(driver, approverStatus2, approverStatus2.getText(), test);
			// highLightEle(driver, lblDecision, "Decision.", test);
			highLightEle(driver, rdoApprove, "Approve Radio Button.", test);
			highLightEle(driver, rdoReturn, "Return Radio Button.", test);
			highLightEle(driver, rdoDrop, "Drop Radio Button.", test);
			click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
			scrollToViewElement(txtResonsOrRemarks);
			// highLightEle(driver, lblReasonsOrRemarks, "Remark / Reason Label", test);
			highLightEle(driver, txtResonsOrRemarks, "Remark / Reason Textbox", test);
			highLightEle(driver, linkAdd, "Add hyperlink", test);
			click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
					CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
			highLightEle(driver, lblStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label", test);
			highLightEle(driver, lblStandReasonsOrRemarks, "Standard Remark(s) / Reason(s) Label.", test);
			highLightEle(driver, btnSearchIcon, "Serach Icon button.", test);
			highLightEle(driver, btnClose, "Close button.", test);
			// highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "Remark /
			// Reason Label.", test);
			highLightEle(driver, rdoApproved, "Approved Radio button.", test);
			highLightEle(driver, lblapproved, "Approved Label.", test);
			click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");

			if (txtSearchBox.isDisplayed()) {
				sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
						testData.get("approved"),

						"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

						"Remarks/Reasons", "Remarks/Reasons");

			} else {
				click(btnSearchIcon, "Search button");
				sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
						testData.get("approved"),

						"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

						"Remarks/Reasons", "Remarks/Reasons");
			}

			click2(rdoApproved, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
					CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
			highLightEle(driver, btnRemarksCancel, "Cancel button.", test);
			click2(btnAddRemarks, "Click on Add button.", CommonStrings.ApproverAddButton_AC1.getValue(),
					CommonStrings.ApproverAddButton_AR1.getValue(), "Add button");
			js.executeScript("arguments[0].scrollIntoView();", finalSubmit);
			click2(finalSubmit, "Click on submit button.",
					"<div><b>*</b> Submit button should be clicked.</div>"
							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPswd"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
			highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
			click2(EsignProceed, "Click on Proceed button.",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Preparation Request Registration Approved Unique Code {Unique Code} along with Done button.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Confirmation Message is displayed as Document Preparation Request Registration Approved Unique Code {Unique Code} along with Done button.</div>",
					"Proceed button");
			// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));

			// save unique code of confirmation text
//		saveUniqueCode(driver, Confirmationtext);
//		mainDocUniqueCode = ActionEngine.uniqueCode;
//		System.out.println("main Document value data=" + mainDocUniqueCode);
//		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
//		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
			TimeUtil.shortWait();
			Confirmationmsg2(lblconfirmation, Confirmationtext);
			highLightEle(driver, btnDonePopUpRevision, "Done button", test);
			click2(btnDonePopUpRevision, "Click on Done button",
					"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
					"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
					"Done button");
		} else {
			System.out.println("No records available");
		}
	}

}
