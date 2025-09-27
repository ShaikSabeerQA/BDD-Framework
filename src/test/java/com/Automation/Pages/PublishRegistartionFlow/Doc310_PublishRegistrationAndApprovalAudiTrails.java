package com.Automation.Pages.PublishRegistartionFlow;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.PreparationRequestWithApprovalFlow.DocumentPreparationRequestRegistrationApprovalAuditTrails;
import com.Automation.Pages.PreprationRegistrationAllFlows.Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Doc310_PublishRegistrationAndApprovalAudiTrails extends ActionEngine {

	WebElement date;
	String effactiveDate;
	String reviewDate;
	WebElement ele;
	String s;

	String N = "-000";
	String documentTitleUniqueCodeval;
//	String main_associatedocCode;

	public static String initeffactiveDate = "";// main_associatedocCode
	// public static String associateUniquecode = "";

	public static String geteffactiveDate() {
		return initeffactiveDate;
	}

	public static void seteffactiveDate(String documentTitleUniqueCodeval) {
		initeffactiveDate = documentTitleUniqueCodeval;
	}

	// ====================E-sign save Unique Code Declaration===============
	public static String submitE_signPublishUniqueCode = "";
	public static String esignPublishUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor
		return submitE_signPublishUniqueCode;
	}

	public static void setMainDocUniqueCode(String esignPublishUniqueCode) {// Mutator
		submitE_signPublishUniqueCode = esignPublishUniqueCode;
	}
	// ========================================================================

	ESign esign = PageFactory.initElements(driver, ESign.class);

	String Currentdate = getCurrentDate("MM/dd/yyyy");

	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	WebElement Ele;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = LocatorsRepository.btnMytasks)
	WebElement btnMytasks;

	@FindBy(xpath = LocatorsRepository.btnDocumentTasks)
	WebElement btnDocumentTasks;

	@FindBy(xpath = LocatorsRepository.btnAdvanceSearch)
	WebElement btnAdvanceSearch;

	@FindBy(xpath = LocatorsRepository.globalSearch_Area)
	WebElement globalSearch_Area;

	@FindBy(xpath = LocatorsRepository.btnSearchIcon)
	WebElement btnSearchIcon;

	@FindBy(xpath = LocatorsRepository.btnCloseTotal_RecordsCount)
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = LocatorsRepository.btnTotal_Records_Count)
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement btnTotalRecordCountMsg;

	@FindBy(xpath = LocatorsRepository.ddSelect_Top250Records)
	WebElement ddSelect_Top250Records;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Unique_Code)
	WebElement ddSelect_Doc_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Title)
	WebElement ddSelect_Doc_Title;

	@FindBy(xpath = LocatorsRepository.btnApply_Calendar_Date)
	WebElement buttonApply_Calendar_Date;

	@FindBy(xpath = "//button[@class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApply_Calendar_Date;

	@FindBy(xpath = LocatorsRepository.btnCalendar_Icon)
	WebElement btnCalendar_Icon;

	@FindBy(xpath = LocatorsRepository.ddSelect_Initiated_Between)
	WebElement ddSelect_Initiated_Between;

	@FindBy(xpath = LocatorsRepository.ddSelect_Prepration_requestInitiated_Btwn)
	WebElement ddSelect_Prepration_requestInitiated_Btwn;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Unique_Code)
	WebElement ddSelect_Document_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Title)
	WebElement ddSelect_Document_Title;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;

	@FindBy(xpath = "//input[@class='caliber-button-primary' and @id='btnConfirm']")
	WebElement btnSubmitEsign1;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement btnSubmitEsign;

	// --------------------------------------------------------------------------------------------------------------

	@FindBy(className = "select2-selection__arrow")
	WebElement searchArea;

	@FindBy(className = "select2-search__field")
	WebElement searchBox;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxDescription;// Document Title

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxMainDocType;// Document Unique Code

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement displayedRecord_2;

	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddUniqueCodeSearch;

	@FindBy(xpath = "//input[@class='w-75 caliber-textbox'][1]")
	WebElement txtBox;

	@FindBy(xpath = LocatorsRepository.searchByNew)
	WebElement searchByNew;

	@FindBy(xpath = LocatorsRepository.searchFilterApplyBtn)
	WebElement searchFilterApplyBtn;

	@FindBy(xpath = LocatorsRepository.searchByInitiatedBetweenDropdown)
	WebElement searchByInitiatedBetweenDropdown;

	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;

	@FindBy(xpath = "//td[@class='applyBtn']")
	WebElement buttonApply;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement displayedRecord;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement displayedRecord_AssoDoc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectDisplayedDocument;

	// Document Preparation Under Preparation Documents List
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectDisplayDocUnderPreparation;

	@FindBy(xpath = "//input[@id='DocumentPublish_DocPubCode']")
	WebElement txtUniqueCode;// highlight Unique Code

	@FindBy(xpath = "//input[@id='DocumentPublish_DocPubDesc']")
	WebElement txtDocumentTitle;// highlight Doc Title

	@FindBy(xpath = "//input[@id='DocumentPublish_VersionNo']")
	WebElement txtVersion_No;// highlight Version Number

	@FindBy(xpath = "//label[@for='RevReqRBL_0']")
	WebElement rdoButtonReview_required;// highlight Review_required Yes

	@FindBy(xpath = "//input[@id='AutoPub_0']/following-sibling::label")
	WebElement rdoBtn_YesAutoPub_AssociateDoc;// highlight Version Number

	@FindBy(xpath = "//input[@id='AutoDistributionReq_0']/parent::div")
	WebElement rdoBtn_AutoDistributeReq_AfterPublish;

	@FindBy(xpath = "//input[@id='AutoPub_1']/following-sibling::label")
	WebElement rdoBtn_NoAutoPub_AssociateDoc;// highlight Version Number

	@FindBy(xpath = "//button[@id='DocumentPublish_EffectiveDate_btn']")
	WebElement btnEffactiveDateCalenderIcon;

	@FindBy(xpath = "//button[@id='DocumentPublish_ReviewDate_btn']")
	WebElement buttonReviewBeforeDateCalenderIcon;

	// next day date
	@FindBy(xpath = "//td[@class='today active start-date active end-date available']/following-sibling::td[1]")
	WebElement nextDayDateEffectiveFromPublish;

	@FindBy(xpath = "//td[@class='today available']/following-sibling::td[2]")
	WebElement nextDayDateReviewBeforemPublish;

	@FindBy(id = "DocumentPublish_EffectiveDate_display")
	WebElement displayArea_EffactiveFormDate; // highlight Review Before Date

	@FindBy(xpath = "//input[@id='DocumentPublish_ReviewDate_display']")
	WebElement displayArea_ReviewBeforeDate; // highlight Review Before Date

	@FindBy(xpath = "//label[contains(text(),'Previous Version Effective Date')]")
	WebElement labelPreviousVersionEffectiveDate; // highlight Review Before Date

	@FindBy(xpath = "//label[contains(text(),'Previous Version Review Date')]")
	WebElement labelPreviousVersionReviewDate; // highlight Review Before Date

	@FindBy(xpath = "//label[contains(text(),'Previous Version Effective Date')]/following-sibling::div[1]")
	WebElement valuePreviousVersionEffectiveDate; // highlight Review Before Date

	@FindBy(xpath = "//label[contains(text(),'Previous Version Review Date')]/following-sibling::div[1]")
	WebElement valuePreviousVersionReviewDate; // highlight Review Before Date

	// label previous version
	@FindBy(xpath = "//label[text()='Previous Version']")
	WebElement lblPrevVersionPublish;

	// hyperlink document view
	@FindBy(xpath = "//label[text()='Previous Version']/following-sibling::div/a[text()='Document View']")
	WebElement linkHyperdocView;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement mainDocHyperLink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement chngHisyHyperLink;

	@FindBy(xpath = "//div[@class='d-inline input-group']/following::div[@class='d-inline-block  mr-1']/child::input[@id='AutoDistributionReq_0']/following-sibling::label")
	WebElement rdoBtn_Yes_AutoDistribute_AfterPublish; // highlight Yes_AutoDistribute_After Publish

	// -- Dept elements

	@FindBy(xpath = "//span[@class='popup-value-item-close']")
	WebElement btnClose_PresentDept;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='DocumentPublish_SelRepDombtnClientSearch']")
	WebElement btnGlobalSearchIcon;

	@FindBy(xpath = "//div[@class='d-inline-block']/following::span[@id='DocumentPublish_SelRepDombtnAdvSearch']")
	WebElement btnDepartmentslist_advanceSearch;

	@FindBy(xpath = "//label/input[@class='form-control caliber-textbox d-block']")
	WebElement txtBoxDeptGlobalsearch;

	@FindBy(xpath = "//span[@id='DocumentPublish_SelRepDom_CloseBtn']")
	WebElement btn_Close_Department_List;

	@FindBy(xpath = "//div[@class='col-sm-4']/span/span/span/span[@class='select2-selection__arrow']")
	WebElement searchboxDD_Departments;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Department Name')]")
	WebElement dd_DepartmentName; // drop down by Department name in department list

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dd_UniqueCode; // drop down by Unique Code in department list

	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following::button[@class='btn btn-popup'][1]")
	WebElement btnAddDistributionDepartments;

	@FindBy(xpath = "//label[text()='Find']/following::input[@id='DocumentPublish_SelRepDom_FindTxt']")
	WebElement txtBoxDepartment;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_DisplayBtn']")
	WebElement btnaApplyDepartmentList;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::tbody/child::tr/child::td[4]/child::button")
	WebElement btnDepartmentAddRow;

	@FindBy(xpath = "//button[@id='DocumentPublish_SelRepDom_selectBtn' and @class='caliber-button-primary']")
	WebElement btnMainDepartmentAdd;

	@FindBy(xpath = "//textarea[@id='DocumentPublish_Prtremarks']")
	WebElement txtArea_PublishPrintReason_Remarks_Area;

	@FindBy(xpath = "//input[@id='PreviewBtn']")
	WebElement btnPreview_DocPublish;

	@FindBy(xpath = "//div[@style='height:520px']/../div/span") // apply this close btn everywhere not easily get xpath
	WebElement btnClosePreview;
	// == Approver 1 assigned to user group for publish===========

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_ToUserToGroup_0']/preceding::label[contains(text(),'Approver-1 Assigned To ')]")
	WebElement label_Approver_1AssignedlPublishReg;

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_ToUserToGroup_0']")
	WebElement button_Add_Approver_1AssignedPublishReg;

	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkFlowSelection;

	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeSubHeading;

	@FindBy(xpath = "//label[text()='Incharge']")
	WebElement lblInchargeSubHeading;

	@FindBy(xpath = "(//span[text()='User List'])[1]")
	WebElement lblUserListHeadingSingleUser;

	@FindBy(xpath = "//div[@id='DocumentPublish_UserList0_filterpanel']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUserPublishReg;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserListPublishReg;

	@FindBy(xpath = "//div[@id='ListTab_filter']/label/input[@class='form-control caliber-textbox d-block']")
	WebElement global_SearchAreaPublishReg;

	@FindBy(id = "DocumentPublish_UserList0_CloseBtn")
	WebElement btn_Close_User_listPublishReg;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement btn_Add_AssignedtoUserApproval;

	@FindBy(xpath = "//input[@id='DocumentPublish_ToUserToGroup_0WorkType_A1_0']/parent::div")
	WebElement rdoBtn_AssignToUserPublishReg;

	@FindBy(xpath = "//input[@id='DocumentPublish_ToUserToGroup_0WorkType_A1_1']/parent::div")
	WebElement rdoBtn_AssignToUserGroupPublishReg;

	@FindBy(xpath = "//button[@id='DocumentPublish_ToUserToGroup_0UserGrpDetBtn']")
	WebElement link_review_ApprovalGroupPublishReg;

	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement btn_Cancel_ApprovalGroup;

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_UserList0']")
	WebElement add_ItemSingle_UserPublishReg;

	@FindBy(xpath = "//div[@id='DocumentPublish_UserList0_filterpanel']/div/div/label/following::span[@class='select2-selection__arrow']")
	WebElement dd_Search_BoxUserListPublishReg;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0btnAdvSearch']")
	WebElement btn_AdvanceSearchUserListPublishReg;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users')]")
	WebElement dd_SelectUserLIst_ByUser;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Role')]")
	WebElement dd_SelectUserLIst_ByRole;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_FindTxt']")
	WebElement txtBox_UserListPublishReg;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_DisplayBtn']")
	WebElement btnApply_UserListPublishReg;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUserSinglePublishReg; // select by single user from users

	@FindBy(xpath = "//button[@id='DocumentPublish_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSinglePublishReg; // select by single user from users add button

	@FindBy(xpath = "//button[@id='DocumentPublish_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSinglePublishReg;

	// Elements for hyperlink complete Audit Trails-- view

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]/a")
	WebElement hyperLink_viewMainPublish_Doc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[6]/a")
	WebElement hyperLink_ViewReffPublish_Doc;

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a") // 1
	WebElement linkFormat;

	@FindBy(xpath = "//span[@id='FormatPreviewCloseBtn']") // 2
	WebElement btnFormatPreviewClose; // close btn

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a") // 3
	WebElement link_ExternalDocument;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkInsideMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLink_ChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[3]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAuditAssociate;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[5]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAuditAssociate;

	@FindBy(id = "PreviewBtn") // 4
	WebElement btnPreviewAt_ApprovalStage;// preview At Approval level inside the view audit trail

	@FindBy(xpath = "//div[@style='height:520px']/../div/span") // 4
	WebElement btnPreview_CloseExternalDocument;// close btn

	@FindBy(xpath = "/html/body/form/div[2]/div/div/div[1]/span") // 4
	WebElement btnPreview_CloseExternalDocumentAT;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']") // 5
	WebElement btnBack_View_CompleteAuditTrails; // arrow back btn

	@FindBy(css = "a[class='back-button audit-back-button'] > i")
	WebElement backButton;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lbl_DocumentWriterTask_eSignedBy;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following-sibling::span")
	WebElement val_DocumentWriterTask_eSignedBy;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lbl_DocumentWriterTask_eSignedOn;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]/following-sibling::span")
	WebElement val_DocumentWriterTask_eSignedOn;

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_2']/parent::div")
	WebElement labelbtnApprove;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_2']")
	WebElement rdobtnApprove;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_3']/parent::div")
	WebElement labelbtnReturn;// click

	@FindBy(xpath = "//input[@type='radio' and @id='SelectedDecision_3']")
	WebElement rdobtnReturn;// click

	@FindBy(xpath = "//label[@class='title-heading']/following-sibling::textarea")
	WebElement txtAreaRemarks;// click and sendtext.

	@FindBy(xpath = "//label[@class='title-heading']/following-sibling::textarea/../child::label")
	WebElement labelRemarks_Reason;

	@FindBy(xpath = "//div[@class='sub-page-layout-footer-actions']/following::button[@id='btnSubmit']")
	WebElement btnSubmitEsign_1;

	@FindBy(xpath = "//tbody/tr[1]")
	WebElement rowDocumentPreparation;

	@FindBy(xpath = "//tbody/tr[2]")
	WebElement rowDocumentPreparation2;

	@FindBy(xpath = "//tbody/tr[1]/td[6]/a")
	WebElement btn_View_CompleteAuditTrails_Main_Doc;

	@FindBy(xpath = "//tbody/tr[2]/td[6]/a")
	WebElement btn_View_CompleteAuditTrails_Asso_Doc;

	// Main Audit Trails Elements----------------------------------
	@FindBy(xpath = "//ul[@id='DMS_Document Manager']/li[8]/a ")
	WebElement documentManagerAuditTrails;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Publish']")
	WebElement subMenu_auditTrailsDocPublish;

	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement labelDocumentType_AT;

	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement valDocumentType_AT;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement labelUniqueCode_AT;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement valUniqueCode_AT;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement labelDocumentTitle_AT;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valDocumentTitle_AT;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]")
	WebElement labelVersionNo_AT;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement valVersionNo_AT;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement labelEffectiveFrom_AT;

	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement valEffectiveFrom_AT;

	@FindBy(xpath = "//label[contains(text(),'Review Required')]")
	WebElement labelReviewRequired_AT;

	@FindBy(xpath = "//label[contains(text(),'Review Required')]/following-sibling::span")
	WebElement valReviewRequired_AT;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]")
	WebElement labelReviewBefore_AT;

	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement valReviewBefore_AT;

	@FindBy(xpath = "//label[contains(text(),'Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required)')]")
	WebElement labelAutoPubAssoDocSameDate_AT;

	@FindBy(xpath = "//label[contains(text(),'Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required)')]/following-sibling::span")
	WebElement valAutoPubAssoDocSameDate_AT;

	@FindBy(xpath = "//label[contains(text(),'Auto Distribute/Auto Print Request After Publish')]")
	WebElement labelAutoDistribute_AT;

	@FindBy(xpath = "//label[contains(text(),'Auto Distribute/Auto Print Request After Publish')]/following-sibling::span")
	WebElement valAutoDistribute_AT; // label[contains(text(),'Auto Distribute/Auto Print Request After Publish')]

	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement labelDistributionDepartments_AT;

	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement valDistributionDepartments_AT;

	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement labelPrintReason_AT;

	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintReason_AT;

	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lbl_Approver_1AssignedTo; // Verify

	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following::span[1]")
	WebElement Val_Approver_1AssignedTo; // Verify

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]")
	WebElement lblRemarksReasons;

	@FindBy(xpath = "//span[contains(text(),'Remarks/Reason')]")
	WebElement lblRemarksReasonsEvents; // for All Audit trails event

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]/following-sibling::span")
	WebElement Remarks_Reasons; // for text box remarks field

	@FindBy(xpath = "//h6[contains(text(),'Final Status :')]")
	WebElement lblFinalStatus;

	@FindBy(xpath = "//span[contains(text(),'Events')]")
	WebElement lblEventsAuditTrails;

	// -----------------Label Approved---------------------------------------------

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[1]")
	WebElement lblApproved_1;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[2]")
	WebElement lblApproved_2;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[3]")
	WebElement lblApproved_3;

	// ---------------------User Approved-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[1]")
	WebElement val_Approved_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[1]")
	WebElement val_Approved_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[1]")
	WebElement val_Approved_User_3;

	// -------------------- Date and Time Approved------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[2]")
	WebElement val_Approved_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[2]")
	WebElement val_Approved_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[2]")
	WebElement val_Approved_Date_3;

	// ---------------label remarks reasons Approved ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::span")
	WebElement lblRemarks_Approved_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::span")
	WebElement lblRemarks_Approved_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::span")
	WebElement lblRemarks_Approved_3;

	// ---------------value remarks reasons Approved ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_3;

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

	@FindBy(xpath = LocatorsRepository.btnClose_AuditTrails)
	WebElement btnClose_AuditTrails;

	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[1]")
	WebElement departmentTableVal1;

	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[2]")
	WebElement departmentTableVal2;

	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[3]")
	WebElement departmentTableVal3;

//----------------------------------------------------------------------------------------

	public Doc310_PublishRegistrationAndApprovalAudiTrails() {
		PageFactory.initElements(driver, this);
	}

	public void documentPublishRegistrationAuditTrails(HashMap<String, String> testData) {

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

		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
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
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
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
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title' option", "'Doc. Title' option should be clicked.",
				"'Doc. Title' option", "Doc. Title");
		sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between---------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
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
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue()
				+ "<div><b>*</b> " + "‘Document Publish Under Publish Documents List’ screen should be displayed."
				+ "<div><b>*</b> "
				+ "Main document should be Clickable and ‘Publish Status’ should be ‘Under Publish Initiation’."
				+ "<div><b>*</b> "
				+ "Associated document should be in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "‘Document Publish Under Publish Documents List’ screen is displayed." + "<div><b>*</b> "
						+ "Main document should be Clickable and ‘Publish Status’ is ‘Under Publish Initiation’."
						+ "<div><b>*</b> "
						+ "Associated document is in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_DSC.getValue());
		click3(selectDisplayedDocument, CommonStrings.SelectedRecord_DSC.getValue(),
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ should be clicked.",
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ is clicked.",
				"Selected record.");
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test);
		highLightElement(driver, txtDocumentTitle, "txtDocumentTitle", test);
		highLightElement(driver, txtVersion_No, "txtVersion_No", test);
		click3(btnEffactiveDateCalenderIcon, "'Effective From Date' calender icon",
				"'Effective From Date' calender icon should be clicked",
				"'Effective From Date' calender icon is clicked", "Effective From Date");
		click3(nextDayDateEffectiveFromPublish, "select the tommorrow's date.",
				"The tommorrow's date should be select.", "'select the tommorrow's date'", "select the tommorrow's.");
		date = driver.findElement(By.id("DocumentPublish_EffectiveDate_display"));
		String effactiveDate = date.getAttribute("value");
		System.out.println("Effective Date=" + effactiveDate);

		TimeUtil.shortWait();

		highLightElement(driver, displayArea_ReviewBeforeDate, "displayArea_ReviewBeforeDate", test);
		date = driver.findElement(By.id("DocumentPublish_ReviewDate_display"));
		String reviewDate = date.getAttribute("value");
		System.out.println("ReviewDate=" + reviewDate);
		// selectNextdate();// select Next day Date
		TimeUtil.shortWait();
		scrollToViewElement(displayArea_ReviewBeforeDate);
		highLightElement(driver, displayArea_ReviewBeforeDate, "displayArea_ReviewBeforeDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, rdoButtonReview_required, "rdoButtonReview_required", test);
		TimeUtil.shortWait();
		click3(rdoBtn_NoAutoPub_AssociateDoc,
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ should be clicked.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ is clicked.",
				" select 'No'");
		TimeUtil.shortWait();
		click3(rdoBtn_YesAutoPub_AssociateDoc,
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ should be clicked.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ is clicked.",
				"select 'Yes'");
		TimeUtil.shortWait();
		scrollToViewElement(rdoBtn_AutoDistributeReq_AfterPublish);
		highLightElement(driver, rdoBtn_AutoDistributeReq_AfterPublish, "rdoBtn_AutoDistributeReq_AfterPublish", test);

		// Departments Elements----------------

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		sendKeys(txtArea_PublishPrintReason_Remarks_Area, "Enter with valid 'print reason'",
				testData.get("printReason"), "Should be enter with valid 'print reason'", "valid <b>'print reason'</b>",
				"print reason");
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1AssignedPublishReg);
		click3(button_Add_Approver_1AssignedPublishReg, "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUserPublishReg);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserPublishReg, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_UserPublishReg, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserListPublishReg, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_listPublishReg);
		highLightElement(driver, btn_Close_User_listPublishReg, btn_Close_User_listPublishReg.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserListPublishReg, "btn_AdvanceSearchUserListPublishReg", test);
		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserListPublishReg, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		TimeUtil.shortWait();
		sendKeys(txtBox_UserListPublishReg, "Enter valid Role", testData.get("role") + "%",
				"Should be Enter valid User Role", " valid User Role", "User Role");
		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSinglePublishReg));
		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSinglePublishReg, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.mediumWait();
		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserListPublishReg, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserListPublishReg, "Enter valid user", testData.get("users"), "Should be Enter valid user",
				"valid user", "User List");
		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSinglePublishReg);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSinglePublishReg, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSinglePublishReg, "btn_Main_AddSelected_UserSingle", test);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroupPublishReg, "review approval group", "review approval group",
				"review approval group", "HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSinglePublishReg, "main add button", "main add button", "main add button",
				"add button");
		// ======================================================================

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(btnPreview_DocPublish, "preview button.", "preview button should be clicked.", "preview button",
				"preview button.");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, "close preview button.", "close preview button should be clicked.",
				"close preview button.", "close preview button.");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();
//		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Main doc
		 */
		click3(hyperLink_viewMainPublish_Doc, "'view 'hyperlink for main document",
				"'view 'hyperlink for main document should be clicked.", "hyperlink for main document",
				"hyperlink for main document");

		scrollToViewElement(linkFormat);
		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
				"external document.");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
		 */
		click3(hyperLink_ViewReffPublish_Doc, "'view 'hyperlink for Reff. document",
				"'view' hyperlink for Reff. document should be clicked.", "hyperlink for Reff. document",
				"hyperlink for Reff. document");

		scrollToViewElement(linkFormat);
		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
				"external document.");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		TimeUtil.shortWait();

		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
//		jsClick(btnSubmitEsign, "submit Esign");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		// Publish registration Audit trails---------------------------------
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
		click3(subMenu_auditTrailsDocPublish, "'Document Publish’ menu.",
				"'Document Publish’ menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen should be displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists’ should be displayed.",
				"'Document Publish’ menu." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen is displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists' is displayed.",
				"'Document Publish lists’ menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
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
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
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
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		// validation elements
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("documentType"), testData.get("documentType"));
		highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
		verifyExactCaption(valUniqueCode_AT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(), "uniqueCode");
		highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
		verifyExactCaption(valDocumentTitle_AT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				"documentTitle");
		highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
		verifyExactCaption(valVersionNo_AT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber);

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoPubAssoDocSameDate_AT, "labelAutoPubAssoDocSameDate_AT", test);
		verifyExactCaption(valAutoPubAssoDocSameDate_AT, testData.get("autoPubAssoDocSameDate"),
				testData.get("autoPubAssoDocSameDate"));

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));
		scrollToViewElement(labelDistributionDepartments_AT);
		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Approver_1AssignedTo, "lbl_Revision_Change_DetailsAT", test);
		verifyExactCaption(Val_Approver_1AssignedTo,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.ValApprover_1_AssignedTo,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.ValApprover_1_AssignedTo);

		scrollToViewElement(labelPrintReason_AT);
		highLightElement(driver, labelPrintReason_AT, "labelPrintReason_AT", test);
		verifyExactCaption(valPrintReason_AT, testData.get("printReason"), testData.get("printReason"));

		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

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
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// Audit Trails for Associate Doc ------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(displayedRecord_AssoDoc, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("associateDocumentType"),
				testData.get("associateDocumentType"));
		highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
		verifyExactCaption(valUniqueCode_AT, Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.initUniquecode + N,
				"uniqueCode");
		highLightElement(driver, labelDocumentTitle_AT, labelDocumentTitle_AT.getText(), test);
		verifyExactCaption(valDocumentTitle_AT,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.initUniquecode.trim(), "documentTitle");
		highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
		verifyExactCaption(valVersionNo_AT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber);

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));

		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Approver_1AssignedTo, "lbl_Revision_Change_DetailsAT", test);
		verifyExactCaption(Val_Approver_1AssignedTo,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.ValApprover_1_AssignedTo,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.ValApprover_1_AssignedTo);

		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		TimeUtil.shortWait();
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

	}

	// Document Publish Registration new positive flow

	public void newFlowdocumentPublishRegistration(HashMap<String, String> testData) {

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

//		TimeUtil.shortWait();
//		if (globalSearch_Area.isDisplayed()) {
//			waitForElementVisibile(globalSearch_Area);
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
//					CommonStrings.ClientSearchInputField_AC.getValue(),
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
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
//					CommonStrings.ClientSearchInputField_AC.getValue(),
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
//		// ---Select By Dropdown advance search button Document Unique Code------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Doc_Title, "'Doc. Title' option", "'Doc. Title' option should be clicked.",
//				"'Doc. Title' option", "Doc. Title");
//		sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
//				"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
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
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		// ---Select By Dropdown advance search button Initiated_Between---------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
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
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue()
				+ "<div><b>*</b> " + "‘Document Publish Under Publish Documents List’ screen should be displayed."
				+ "<div><b>*</b> "
				+ "Main document should be Clickable and ‘Publish Status’ should be ‘Under Publish Initiation’."
				+ "<div><b>*</b> "
				+ "Associated document should be in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "‘Document Publish Under Publish Documents List’ screen is displayed." + "<div><b>*</b> "
						+ "Main document should be Clickable and ‘Publish Status’ is ‘Under Publish Initiation’."
						+ "<div><b>*</b> "
						+ "Associated document is in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_DSC.getValue());
		click3(selectDisplayedDocument, CommonStrings.SelectedRecord_DSC.getValue(),
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ should be clicked.",
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ is clicked.",
				"Selected record.");
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test);
		highLightElement(driver, txtDocumentTitle, "txtDocumentTitle", test);
		highLightElement(driver, txtVersion_No, "txtVersion_No", test);
		click3(btnEffactiveDateCalenderIcon, "'Effective From Date' calender icon",
				"'Effective From Date' calender icon should be clicked",
				"'Effective From Date' calender icon is clicked", "Effective From Date");
		click3(nextDayDateEffectiveFromPublish, "select the tommorrow's date.",
				"The tommorrow's date should be select.", "'select the tommorrow's date'", "select the tommorrow's.");
		date = driver.findElement(By.id("DocumentPublish_EffectiveDate_display"));
		String effactiveDate = date.getAttribute("value");
		System.out.println("Effective Date=" + effactiveDate);

		TimeUtil.shortWait();

		highLightElement(driver, displayArea_ReviewBeforeDate, "displayArea_ReviewBeforeDate", test);
		date = driver.findElement(By.id("DocumentPublish_ReviewDate_display"));
		String reviewDate = date.getAttribute("value");
		System.out.println("ReviewDate=" + reviewDate);
		// selectNextdate();// select Next day Date
		TimeUtil.shortWait();
		scrollToViewElement(displayArea_ReviewBeforeDate);
		highLightElement(driver, displayArea_ReviewBeforeDate, "displayArea_ReviewBeforeDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, rdoButtonReview_required, "rdoButtonReview_required", test);
		TimeUtil.shortWait();
		click3(rdoBtn_NoAutoPub_AssociateDoc,
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ should be clicked.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ is clicked.",
				" select 'No'");
		TimeUtil.shortWait();
		click3(rdoBtn_YesAutoPub_AssociateDoc,
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ should be clicked.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ is clicked.",
				"select 'Yes'");
		TimeUtil.shortWait();
		scrollToViewElement(rdoBtn_AutoDistributeReq_AfterPublish);
		highLightElement(driver, rdoBtn_AutoDistributeReq_AfterPublish, "rdoBtn_AutoDistributeReq_AfterPublish", test);

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		sendKeys(txtArea_PublishPrintReason_Remarks_Area, "Enter with valid 'print reason'",
				testData.get("printReason"), "Should be enter with valid 'print reason'", "valid <b>'print reason'</b>",
				"print reason");
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1AssignedPublishReg);
		click3(button_Add_Approver_1AssignedPublishReg, "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

//		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button Assigned to UserGroup",
//				"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
//		waitForElementVisibile(rdoBtn_AssignToUserPublishReg);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUserPublishReg, "Radio button Assigned to User", "Radio button Assigned to User",
//				"Radio button Assigned to User", "Radio button");
//		click3(add_ItemSingle_UserPublishReg, "Add item single User ", "Add item single User ", "Add item single User ",
//				"Add item single User ");
//		waitForElementVisibile(lblUserListHeadingSingleUser);
//		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
//		click3(global_searchIcon_UserListPublishReg, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search this page Icon");
//		waitForElementVisibile(btn_Close_User_listPublishReg);
//		highLightElement(driver, btn_Close_User_listPublishReg, btn_Close_User_listPublishReg.getText(), test);
//		// By role-------------------
//		highLightElement(driver, btn_AdvanceSearchUserListPublishReg, "btn_AdvanceSearchUserListPublishReg", test);
//		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
//		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserListPublishReg, "Dropdown User List", "Dropdown User List", "Dropdown User List",
//				"Dropdown User List");
//		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
//		TimeUtil.shortWait();
//		sendKeys(txtBox_UserListPublishReg, "Enter valid Role", testData.get("role") + "%",
//				"Should be Enter valid User Role", " valid User Role", "User Role");
//		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSinglePublishReg));
//		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button singleuser", "Radio button singleuser",
//				"Radio button singleuser", "Radio button single user");
//		waitForElementVisibile(displayedRecord_1);
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		highLightElement(driver, btn_AddSelected_UserSinglePublishReg, "btn_AddSelected_UserSingle", test);
//		TimeUtil.shortWait();
//		// By Users--------------------------------------------
//		TimeUtil.mediumWait();
//		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
//		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserListPublishReg, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"Drop Down User List");
//		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"User List");
//		sendKeys(txtBox_UserListPublishReg, "Enter valid user", testData.get("users"), "Should be Enter valid user",
//				"valid user", "User List");
//		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		waitForClickability(rdo_Button_SelectUserSinglePublishReg);
//		TimeUtil.shortWait();
//		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button single user", "Radio button single user",
//				"Radio button single user", "Radio button   single user");
//		waitForElementVisibile(displayedRecord_1);
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		click3(btn_AddSelected_UserSinglePublishReg, "Add button for Single user", "Add button for Single user",
//				"Add button for Single user", "Add button");
//		highLightElement(driver, btn_Main_AddSelected_UserSinglePublishReg, "btn_Main_AddSelected_UserSingle", test);
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroupPublishReg, "review approval group", "review approval group",
				"review approval group", "HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSinglePublishReg, "main add button", "main add button", "main add button",
				"add button");
		// ======================================================================

//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		click3(btnPreview_DocPublish, "preview button.", "preview button should be clicked.", "preview button",
//				"preview button.");
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnClosePreview, "close preview button.", "close preview button should be clicked.",
//				"close preview button.", "close preview button.");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.mediumWait();
		scrollToViewElement(btnSubmitEsign1);
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();

		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();
//		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Main doc
		 */
//		click3(hyperLink_viewMainPublish_Doc, "'view 'hyperlink for main document",
//				"'view 'hyperlink for main document should be clicked.", "hyperlink for main document",
//				"hyperlink for main document");
//
//		scrollToViewElement(linkFormat);
//		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
//		TimeUtil.shortWait();
//		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
//				"preview close icon");
//		TimeUtil.shortWait();
//		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
//				"external document.");
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
//				"preview close icon");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);
//
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
//
//		scrollToViewElement(backButton);
//		highLightElement(driver, backButton, "backButton", test);
//		TimeUtil.mediumWait();
//		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
//		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//
//		/*
//		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
//		 */
//		click3(hyperLink_ViewReffPublish_Doc, "'view 'hyperlink for Reff. document",
//				"'view' hyperlink for Reff. document should be clicked.", "hyperlink for Reff. document",
//				"hyperlink for Reff. document");
//
//		scrollToViewElement(linkFormat);
//		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
//		TimeUtil.shortWait();
//		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
//				"preview close icon");
//		TimeUtil.shortWait();
//		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
//				"external document.");
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
//				"preview close icon");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);
//
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
//
//		scrollToViewElement(backButton);
//		highLightElement(driver, backButton, "backButton", test);
//		TimeUtil.mediumWait();
//		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
//		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");
//		TimeUtil.shortWait();

		TimeUtil.shortWait();

		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
//		jsClick(btnSubmitEsign, "submit Esign");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();

	}

	public void modificationOfDocumentPublishRegistrationFlowPlane(HashMap<String, String> testData) {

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

//		TimeUtil.shortWait();
//		if (globalSearch_Area.isDisplayed()) {
//			waitForElementVisibile(globalSearch_Area);
//			// Revision Flow
//			if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Correction Flow
//			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				TimeUtil.shortWait();
//			}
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
//
//		} else {
//			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//					"Client Search Icon");
//
//			TimeUtil.shortWait();
//			waitForElementVisibile(globalSearch_Area);
//			// Revision Flow
//			if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Correction Flow
//			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				TimeUtil.shortWait();
//			}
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
//		// ---Select By Dropdown advance search button Document Unique Code------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Doc_Title, "'Doc. Title' option", "'Doc. Title' option should be clicked.",
//				"'Doc. Title' option", "Doc. Title");
//		// Revision Flow
//		if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
//					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
//			// Correction Flow
//		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
//					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
//			TimeUtil.shortWait();
//		}
////		sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
////				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode.trim(),
////				"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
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
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		// ---Select By Dropdown advance search button Initiated_Between---------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		// New Flow
		if (testClassName.equals("Verifying310DocumentNewFlowPlane_TC")) {

			System.out.println("Document New Flow Plane in 310 page level:-"
					+ testClassName.equals("Verifying310DocumentNewFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Revision Flow
		} else if (testClassName.equals("Flow310DocumentRevisionFlowPlane_TC")) {
			System.out.println("Document Revision Flow Plane in 310 page level:-"
					+ testClassName.equals("Flow310DocumentRevisionFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");

			// Revision Flow
		} else if (testClassName.equals("Flow310DocumentRevisionFlowPlane_TC")) {
			System.out.println("Document Revision Flow Plane in 310 page level:-"
					+ testClassName.equals("Flow310DocumentRevisionFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");

			// Correction Flow
		} else if (testClassName.equals("Flow310DocumentCorrectionFlowPlane_TC")) {
			System.out.println("Document Correction Flow Plane in 310 page level:-"
					+ testClassName.equals("Flow310DocumentCorrectionFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
		}
		TimeUtil.shortWait();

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
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue()
				+ "<div><b>*</b> " + "‘Document Publish Under Publish Documents List’ screen should be displayed."
				+ "<div><b>*</b> "
				+ "Main document should be Clickable and ‘Publish Status’ should be ‘Under Publish Initiation’."
				+ "<div><b>*</b> "
				+ "Associated document should be in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "‘Document Publish Under Publish Documents List’ screen is displayed." + "<div><b>*</b> "
						+ "Main document should be Clickable and ‘Publish Status’ is ‘Under Publish Initiation’."
						+ "<div><b>*</b> "
						+ "Associated document is in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_DSC.getValue());
		click3(selectDisplayedDocument, CommonStrings.SelectedRecord_DSC.getValue(),
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ should be clicked.",
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ is clicked.",
				"Selected record.");
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test);
		highLightElement(driver, txtDocumentTitle, "txtDocumentTitle", test);
		highLightElement(driver, txtVersion_No, "txtVersion_No", test);
		TimeUtil.shortWait();
		highLightElement(driver, displayArea_EffactiveFormDate, "Effactive Date value", test);
		TimeUtil.shortWait();
		highLightElement(driver, displayArea_ReviewBeforeDate, "Review Before Date value", test);

		click3(buttonReviewBeforeDateCalenderIcon, "'Effective From Date' calender icon",
				"'Effective From Date' calender icon should be clicked",
				"'Effective From Date' calender icon is clicked", "Effective From Date");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(nextDayDateReviewBeforemPublish, "select the tommorrow's date.",
				"The tommorrow's date should be select.", "'select the tommorrow's date'", "select the tommorrow's.");
//		date = driver.findElement(By.id("DocumentPublish_EffectiveDate_display"));
//		String effactiveDate = date.getAttribute("value");
//		System.out.println("Effective Date=" + effactiveDate);
//
//		TimeUtil.shortWait();
//
//		highLightElement(driver, displayArea_ReviewBeforeDate, "displayArea_ReviewBeforeDate", test);
//		date = driver.findElement(By.id("DocumentPublish_ReviewDate_display"));
//		String reviewDate = date.getAttribute("value");
//		System.out.println("ReviewDate=" + reviewDate);
//		// selectNextdate();// select Next day Date

		TimeUtil.mediumWait();
		scrollToViewElement(rdoBtn_NoAutoPub_AssociateDoc);
		highLightElement(driver, rdoBtn_NoAutoPub_AssociateDoc, "rdoBtn_NoAutoPub_AssociateDoc", test);
		TimeUtil.shortWait();
		highLightElement(driver, rdoBtn_YesAutoPub_AssociateDoc, "rdoBtn_YesAutoPub_AssociateDoc", test);
		TimeUtil.shortWait();
//		click3(rdoBtn_NoAutoPub_AssociateDoc,
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’.",
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ should be clicked.",
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ is clicked.",
//				" select 'No'");
//		TimeUtil.shortWait();
//		click3(rdoBtn_YesAutoPub_AssociateDoc,
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’.",
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ should be clicked.",
//			"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ is clicked.",
//				"select 'Yes'");
		TimeUtil.shortWait();
		scrollToViewElement(rdoBtn_AutoDistributeReq_AfterPublish);
		highLightElement(driver, rdoBtn_AutoDistributeReq_AfterPublish, "rdoBtn_AutoDistributeReq_AfterPublish", test);
		TimeUtil.shortWait();
		highLightElement(driver, labelPreviousVersionEffectiveDate, "labelPreviousVersionEffectiveDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, valuePreviousVersionEffectiveDate, "valuePreviousVersionEffectiveDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, labelPreviousVersionReviewDate, "labelPreviousVersionReviewDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, valuePreviousVersionReviewDate, "valuePreviousVersionReviewDate", test);
//		// ===Previuos Version Document preview============
//		click4(linkHyperdocView, "<div><b>*</b> Document preview should be displayed.",
//				"<div><b>*</b> Document preview is displayed.", "Document View hyperlink");
//		switchToWindowTwo();
//		TimeUtil.mediumWait();
//
////		highLightEle(driver, labeldocumentslist, "Document List Label", test);
//		highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);
//		click4(mainDocHyperLink, "</div><div><b>*</b> Document Preview should be displayed.</div>",
//				"<div><b>*</b> Document Preview should be displayed.</div>", "Document hyperlink");
//		TimeUtil.shortWait();
//		switchToWindowTwo();
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
//		click4(chngHisyHyperLink, "<div><b>*</b> Changehistory preview should be displayed.",
//				"<div><b>*</b> Changehistory preview is displayed.", "Changehistory hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
////			highLightEle(driver, btnPreviewClose, "btnPreviewClose", test);
////			click(btnPreviewClose, "preview close button");
//		driver.close();
//		switchtoWidowOne();
//		switchToBodyFrame(driver);
		// ===================================================

		// Departments Elements----------------
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		sendKeys(txtArea_PublishPrintReason_Remarks_Area, "Enter with valid 'print reason'",
				testData.get("printReason"), "Should be enter with valid 'print reason'", "valid <b>'print reason'</b>",
				"print reason");
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1AssignedPublishReg);
		click3(button_Add_Approver_1AssignedPublishReg, "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

//		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button Assigned to UserGroup",
//				"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
//		waitForElementVisibile(rdoBtn_AssignToUserPublishReg);
//		TimeUtil.shortWait();
//		click3(rdoBtn_AssignToUserPublishReg, "Radio button Assigned to User", "Radio button Assigned to User",
//				"Radio button Assigned to User", "Radio button");
//		click3(add_ItemSingle_UserPublishReg, "Add item single User ", "Add item single User ", "Add item single User ",
//				"Add item single User ");
//		waitForElementVisibile(lblUserListHeadingSingleUser);
//		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
//		click3(global_searchIcon_UserListPublishReg, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				"Search this page Icon");
//		waitForElementVisibile(btn_Close_User_listPublishReg);
//		highLightElement(driver, btn_Close_User_listPublishReg, btn_Close_User_listPublishReg.getText(), test);
//		// By role-------------------
//		highLightElement(driver, btn_AdvanceSearchUserListPublishReg, "btn_AdvanceSearchUserListPublishReg", test);
//		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
//		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserListPublishReg, "Dropdown User List", "Dropdown User List", "Dropdown User List",
//				"Dropdown User List");
//		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
//		TimeUtil.shortWait();
//		sendKeys(txtBox_UserListPublishReg, "Enter valid Role", testData.get("role") + "%",
//				"Should be Enter valid User Role", " valid User Role", "User Role");
//		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.shortWait();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSinglePublishReg));
//		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button singleuser", "Radio button singleuser",
//				"Radio button singleuser", "Radio button single user");
//		waitForElementVisibile(displayedRecord_1);
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		highLightElement(driver, btn_AddSelected_UserSinglePublishReg, "btn_AddSelected_UserSingle", test);
//		TimeUtil.shortWait();
//		// By Users--------------------------------------------
//		TimeUtil.shortWait();
//		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
//		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
//		click3(dd_Search_BoxUserListPublishReg, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"Drop Down User List");
//		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
//				"User List");
//		sendKeys(txtBox_UserListPublishReg, "Enter valid user", testData.get("users"), "Should be Enter valid user",
//				"valid user", "User List");
//		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
//				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
//				CommonStrings.ApplyButton_DSC.getValue());
//		TimeUtil.mediumWait();
//		waitForClickability(rdo_Button_SelectUserSinglePublishReg);
//		TimeUtil.shortWait();
//		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button single user", "Radio button single user",
//				"Radio button single user", "Radio button   single user");
//		waitForElementVisibile(displayedRecord_1);
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
//		click3(btn_AddSelected_UserSinglePublishReg, "Add button for Single user", "Add button for Single user",
//				"Add button for Single user", "Add button");
//		highLightElement(driver, btn_Main_AddSelected_UserSinglePublishReg, "btn_Main_AddSelected_UserSingle", test);
//		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroupPublishReg, "review approval group", "review approval group",
				"review approval group", "HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSinglePublishReg, "main add button", "main add button", "main add button",
				"add button");
		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		// ======================================================================
//		TimeUtil.shortWait();
//		click3(btnPreview_DocPublish, "preview button.", "preview button should be clicked.", "preview button",
//				"preview button.");
//		TimeUtil.shortWait();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnClosePreview, "close preview button.", "close preview button should be clicked.",
//				"close preview button.", "close preview button.");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.mediumWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();
//		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();

//		/*
//		 * Elements for hyperlink complete Audit Trails-- view For Main doc
//		 */
//		click3(hyperLink_viewMainPublish_Doc, "'view 'hyperlink for main document",
//				"'view 'hyperlink for main document should be clicked.", "hyperlink for main document",
//				"hyperlink for main document");
//
//		scrollToViewElement(linkFormat);
//		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
//		TimeUtil.shortWait();
//		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
//				"preview close icon");
//		TimeUtil.shortWait();
//		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
//				"external document.");
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
//				"preview close icon");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);
//
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
//
//		scrollToViewElement(backButton);
//		highLightElement(driver, backButton, "backButton", test);
//		TimeUtil.mediumWait();
//		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
//		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//
//		/*
//		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
//		 */
//		click3(hyperLink_ViewReffPublish_Doc, "'view 'hyperlink for Reff. document",
//				"'view' hyperlink for Reff. document should be clicked.", "hyperlink for Reff. document",
//				"hyperlink for Reff. document");
//
//		scrollToViewElement(linkFormat);
//		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
//		TimeUtil.shortWait();
//		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
//				"preview close icon");
//		TimeUtil.shortWait();
//		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
//				"external document.");
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
//				"preview close icon");
//		driver.switchTo().defaultContent();
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);
//
//		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
//		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);
//
//		scrollToViewElement(backButton);
//		highLightElement(driver, backButton, "backButton", test);
//		TimeUtil.mediumWait();
//		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
//		TimeUtil.shortWait();
//		doubleClick(driver, backButton, "backButton");
//		TimeUtil.shortWait();

		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();
	}

	public void modificationOfDocumentPublishRegistrationAuditTrails(HashMap<String, String> testData) {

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

		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			// Revision Flow
			if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
						CommonStrings.ClientSearchInputField_AC.getValue(),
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
			// Revision Flow
			if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle,
						CommonStrings.ClientSearchInputField_AC.getValue(),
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
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title' option", "'Doc. Title' option should be clicked.",
				"'Doc. Title' option", "Doc. Title");
		// Revision Flow
		if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
			TimeUtil.shortWait();
		}
//		sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode.trim(),
//				"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between---------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		// Revision Flow
		if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");

			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
		}
		TimeUtil.shortWait();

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
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue()
				+ "<div><b>*</b> " + "‘Document Publish Under Publish Documents List’ screen should be displayed."
				+ "<div><b>*</b> "
				+ "Main document should be Clickable and ‘Publish Status’ should be ‘Under Publish Initiation’."
				+ "<div><b>*</b> "
				+ "Associated document should be in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "‘Document Publish Under Publish Documents List’ screen is displayed." + "<div><b>*</b> "
						+ "Main document should be Clickable and ‘Publish Status’ is ‘Under Publish Initiation’."
						+ "<div><b>*</b> "
						+ "Associated document is in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_DSC.getValue());
		click3(selectDisplayedDocument, CommonStrings.SelectedRecord_DSC.getValue(),
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ should be clicked.",
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ is clicked.",
				"Selected record.");
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test);
		highLightElement(driver, txtDocumentTitle, "txtDocumentTitle", test);
		highLightElement(driver, txtVersion_No, "txtVersion_No", test);
		TimeUtil.shortWait();
		highLightElement(driver, displayArea_EffactiveFormDate, "Effactive Date value", test);
		TimeUtil.shortWait();
		highLightElement(driver, displayArea_ReviewBeforeDate, "Review Before Date value", test);

		click3(buttonReviewBeforeDateCalenderIcon, "'Effective From Date' calender icon",
				"'Effective From Date' calender icon should be clicked",
				"'Effective From Date' calender icon is clicked", "Effective From Date");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(nextDayDateReviewBeforemPublish, "select the tommorrow's date.",
				"The tommorrow's date should be select.", "'select the tommorrow's date'", "select the tommorrow's.");
//		date = driver.findElement(By.id("DocumentPublish_EffectiveDate_display"));
//		String effactiveDate = date.getAttribute("value");
//		System.out.println("Effective Date=" + effactiveDate);
//
//		TimeUtil.shortWait();
//
//		highLightElement(driver, displayArea_ReviewBeforeDate, "displayArea_ReviewBeforeDate", test);
//		date = driver.findElement(By.id("DocumentPublish_ReviewDate_display"));
//		String reviewDate = date.getAttribute("value");
//		System.out.println("ReviewDate=" + reviewDate);
//		// selectNextdate();// select Next day Date

		TimeUtil.mediumWait();
		scrollToViewElement(rdoBtn_NoAutoPub_AssociateDoc);
		highLightElement(driver, rdoBtn_NoAutoPub_AssociateDoc, "rdoBtn_NoAutoPub_AssociateDoc", test);
		TimeUtil.shortWait();
		highLightElement(driver, rdoBtn_YesAutoPub_AssociateDoc, "rdoBtn_YesAutoPub_AssociateDoc", test);
		TimeUtil.shortWait();
//		click3(rdoBtn_NoAutoPub_AssociateDoc,
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’.",
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ should be clicked.",
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ is clicked.",
//				" select 'No'");
//		TimeUtil.shortWait();
//		click3(rdoBtn_YesAutoPub_AssociateDoc,
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’.",
//				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ should be clicked.",
//			"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ is clicked.",
//				"select 'Yes'");
		TimeUtil.shortWait();
		scrollToViewElement(rdoBtn_AutoDistributeReq_AfterPublish);
		highLightElement(driver, rdoBtn_AutoDistributeReq_AfterPublish, "rdoBtn_AutoDistributeReq_AfterPublish", test);
		TimeUtil.shortWait();
		highLightElement(driver, labelPreviousVersionEffectiveDate, "labelPreviousVersionEffectiveDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, valuePreviousVersionEffectiveDate, "valuePreviousVersionEffectiveDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, labelPreviousVersionReviewDate, "labelPreviousVersionReviewDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, valuePreviousVersionReviewDate, "valuePreviousVersionReviewDate", test);
//		// ===Previuos Version Document preview============
//		click4(linkHyperdocView, "<div><b>*</b> Document preview should be displayed.",
//				"<div><b>*</b> Document preview is displayed.", "Document View hyperlink");
//		switchToWindowTwo();
//		TimeUtil.mediumWait();
//
////		highLightEle(driver, labeldocumentslist, "Document List Label", test);
//		highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);
//		click4(mainDocHyperLink, "</div><div><b>*</b> Document Preview should be displayed.</div>",
//				"<div><b>*</b> Document Preview should be displayed.</div>", "Document hyperlink");
//		TimeUtil.shortWait();
//		switchToWindowTwo();
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
//		click4(chngHisyHyperLink, "<div><b>*</b> Changehistory preview should be displayed.",
//				"<div><b>*</b> Changehistory preview is displayed.", "Changehistory hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
////			highLightEle(driver, btnPreviewClose, "btnPreviewClose", test);
////			click(btnPreviewClose, "preview close button");
//		driver.close();
//		switchtoWidowOne();
//		switchToBodyFrame(driver);
		// ===================================================

		// Departments Elements----------------
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		sendKeys(txtArea_PublishPrintReason_Remarks_Area, "Enter with valid 'print reason'",
				testData.get("printReason"), "Should be enter with valid 'print reason'", "valid <b>'print reason'</b>",
				"print reason");
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1AssignedPublishReg);
		click3(button_Add_Approver_1AssignedPublishReg, "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUserPublishReg);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserPublishReg, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_UserPublishReg, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserListPublishReg, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_listPublishReg);
		highLightElement(driver, btn_Close_User_listPublishReg, btn_Close_User_listPublishReg.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserListPublishReg, "btn_AdvanceSearchUserListPublishReg", test);
		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserListPublishReg, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		TimeUtil.shortWait();
		sendKeys(txtBox_UserListPublishReg, "Enter valid Role", testData.get("role") + "%",
				"Should be Enter valid User Role", " valid User Role", "User Role");
		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSinglePublishReg));
		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSinglePublishReg, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserListPublishReg, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserListPublishReg, "Enter valid user", testData.get("users"), "Should be Enter valid user",
				"valid user", "User List");
		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSinglePublishReg);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSinglePublishReg, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSinglePublishReg, "btn_Main_AddSelected_UserSingle", test);
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(link_review_ApprovalGroupPublishReg, "review approval group", "review approval group",
				"review approval group", "HyperLink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		TimeUtil.mediumWait();
		click3(btn_Main_AddSelected_UserSinglePublishReg, "main add button", "main add button", "main add button",
				"add button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		// ======================================================================
		TimeUtil.shortWait();
		click3(btnPreview_DocPublish, "preview button.", "preview button should be clicked.", "preview button",
				"preview button.");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, "close preview button.", "close preview button should be clicked.",
				"close preview button.", "close preview button.");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();
//		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Main doc
		 */
		click3(hyperLink_viewMainPublish_Doc, "'view 'hyperlink for main document",
				"'view 'hyperlink for main document should be clicked.", "hyperlink for main document",
				"hyperlink for main document");

		scrollToViewElement(linkFormat);
		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
				"external document.");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
		 */
		click3(hyperLink_ViewReffPublish_Doc, "'view 'hyperlink for Reff. document",
				"'view' hyperlink for Reff. document should be clicked.", "hyperlink for Reff. document",
				"hyperlink for Reff. document");

		scrollToViewElement(linkFormat);
		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
				"external document.");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		TimeUtil.shortWait();

		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
//		jsClick(btnSubmitEsign, "submit Esign");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		// Publish registration Audit trails---------------------------------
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
		click3(subMenu_auditTrailsDocPublish, "'Document Publish’ menu.",
				"'Document Publish’ menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen should be displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists’ should be displayed.",
				"'Document Publish’ menu." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen is displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists' is displayed.",
				"'Document Publish lists’ menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			// Revision Flow
			if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {

				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle
								.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle
								.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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
			// Revision Flow
			if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {

				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle
								.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle
								.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		// Revision Flow
		if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode,
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		// validation elements
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("documentType"), testData.get("documentType"));
		// Revision Flow
		if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(), "uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim());
//			Constants.DOCUMENTREVISION_VERSIONNUMBER
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(), "uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim());
		}
		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);

		highLightElement(driver, labelAutoPubAssoDocSameDate_AT, "labelAutoPubAssoDocSameDate_AT", test);
		verifyExactCaption(valAutoPubAssoDocSameDate_AT, testData.get("autoPubAssoDocSameDate"),
				testData.get("autoPubAssoDocSameDate"));

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));
		scrollToViewElement(labelDistributionDepartments_AT);
		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		scrollToViewElement(labelPrintReason_AT);
		highLightElement(driver, labelPrintReason_AT, "labelPrintReason_AT", test);
		verifyExactCaption(valPrintReason_AT, testData.get("printReason"), testData.get("printReason"));

		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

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
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// Audit Trails for Associate Doc ------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(displayedRecord_AssoDoc, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("associateDocumentType"),
				testData.get("associateDocumentType"));
		// Revision Flow
		if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffUniqueCode.trim(),
					"uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
					"documentTitle");
			highLightElement(driver, valVersionNo_AT, "labelDocumentTitle_AT", test);
//			verifyExactCaption(valVersionNo_AT,
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim());
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffUniqueCode.trim(),
					"uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			highLightElement(driver, valVersionNo_AT, "labelDocumentTitle_AT", test);
//			verifyExactCaption(valVersionNo_AT, Constants.DOCUMENT_VERSIONNUMBER, Constants.DOCUMENT_VERSIONNUMBER);
		}

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));

		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		TimeUtil.shortWait();
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

	}

	public void documentPublishApprovalFlowPlane(HashMap<String, String> testData) {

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
//		TimeUtil.shortWait();
//		if (globalSearch_Area.isDisplayed()) {
//			waitForElementVisibile(globalSearch_Area);
//			// New Flow
//			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode,
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Revision Flow
//			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Correction Flow
//			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//			}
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
//
//		} else {
//			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//					"Client Search Icon");
//			waitForElementVisibile(globalSearch_Area);
//			TimeUtil.mediumWait();
//			// New Flow
//			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle,
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Revision Flow
//			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//				// Correction Flow
//			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
//						CommonStrings.ClientSearchInputField_AC.getValue(),
//						CommonStrings.ClientSearchInputField_AR.getValue());
//			}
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

//		TimeUtil.shortWait();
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
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Document Title----------------
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click3(ddSelect_Doc_Title, "'Doc. Title' option", "'Doc. Title' option should be clicked.",
//				"'Doc. Title' option", "Doc. Title");
//		// New Flow
//		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
//				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle,
//					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
//			// Revision Flow
//		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
//				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
//			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
//					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
//			// Correction Flow
//		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
//				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
//			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
//					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
//		}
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
//		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		// New Flow
		if (testClassName.equals("Verifying310DocumentNewFlowPlane_TC")) {

			System.out.println("Document New Flow Plane in 310 page level:-"
					+ testClassName.equals("Verifying310DocumentNewFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Revision Flow
		} else if (testClassName.equals("Flow310DocumentRevisionFlowPlane_TC")) {
			System.out.println("Document Revision Flow Plane in 310 page level:-"
					+ testClassName.equals("Flow310DocumentRevisionFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Correction Flow
		} else if (testClassName.equals("Flow310DocumentCorrectionFlowPlane_TC")) {
			System.out.println("Document Correction Flow Plane in 310 page level:-"
					+ testClassName.equals("Flow310DocumentCorrectionFlowPlane_TC"));
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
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
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
//		jsClick(displayedRecord, " displayedRecord");
		// --------------------------------------------------------------------

//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
//		highLightElement(driver, labelbtnReturn, "labelbtnReturn", test);
		click3(rdobtnReturn, CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonReturn_Str.getValue(), CommonStrings.RadioButtonReturn_Str.getValue());
		highLightElement(driver, labelbtnApprove, "labelbtnApprove", test);
		click3(rdobtnApprove, CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonApproval_Str.getValue(), CommonStrings.RadioButtonApproval_Str.getValue());

		highLightElement(driver, labelRemarks_Reason, "labelRemarks_Reason", test);
		sendKeys(txtAreaRemarks, "enter remarks for Approval stage", testData.get("remarks"),
				"should be enter remarks for Approval stage", "enter remarks for Approval stage", "remarks");

		click3(btnSubmitEsign_1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));// epiqpwd
		TimeUtil.mediumWait();
		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

//		submitE_signUniqueCode = esignUniqueCode
		saveUniqueCode(driver, txtConfirmationEsignText);
		esignPublishUniqueCode = ActionEngine.uniqueCode;
		System.out.println("Unique Code after esign submition=" + esignPublishUniqueCode);
		setMainDocUniqueCode(submitE_signPublishUniqueCode = esignPublishUniqueCode);
		System.out.println("submitE_signPublishUniqueCode=" + submitE_signPublishUniqueCode);
		initsubmitE_signPublishApprovalUniqueCode = submitE_signPublishUniqueCode.substring(0,
				submitE_signPublishUniqueCode.length() - 4);
		System.out.println("initsubmitE_signPublishApprovalDocTitle-- " + initsubmitE_signPublishApprovalUniqueCode);
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
	}

	public static String initsubmitE_signPublishApprovalUniqueCode = "";

	public void documentPublishApproval_AuditTrails(HashMap<String, String> testData) {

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
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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
			waitForElementVisibile(globalSearch_Area);
			TimeUtil.mediumWait();
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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

		TimeUtil.shortWait();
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title' option", "'Doc. Title' option should be clicked.",
				"'Doc. Title' option", "Doc. Title");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle,
					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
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
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
//		jsClick(displayedRecord, " displayedRecord");
		// --------------------------------------------------------------------

//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
//		highLightElement(driver, labelbtnReturn, "labelbtnReturn", test);
		click3(rdobtnReturn, CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonReturn_Str.getValue(), CommonStrings.RadioButtonReturn_Str.getValue());
		highLightElement(driver, labelbtnApprove, "labelbtnApprove", test);
		click3(rdobtnApprove, CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonApproval_Str.getValue(), CommonStrings.RadioButtonApproval_Str.getValue());

		highLightElement(driver, labelRemarks_Reason, "labelRemarks_Reason", test);
		sendKeys(txtAreaRemarks, "enter remarks for Approval stage", testData.get("remarks"),
				"should be enter remarks for Approval stage", "enter remarks for Approval stage", "remarks");

		click3(btnSubmitEsign_1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));// epiqpwd
		TimeUtil.mediumWait();
		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

//		submitE_signUniqueCode = esignUniqueCode
		saveUniqueCode(driver, txtConfirmationEsignText);
		esignPublishUniqueCode = ActionEngine.uniqueCode;
		System.out.println("Unique Code after esign submition=" + esignPublishUniqueCode);
		setMainDocUniqueCode(submitE_signPublishUniqueCode = esignPublishUniqueCode);
		System.out.println("submitE_signPublishUniqueCode=" + submitE_signPublishUniqueCode);
		initsubmitE_signPublishApprovalUniqueCode = submitE_signPublishUniqueCode.substring(0,
				submitE_signPublishUniqueCode.length() - 4);
		System.out.println("initsubmitE_signPublishApprovalDocTitle-- " + initsubmitE_signPublishApprovalUniqueCode);
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		// --Publish approval Audit trails---------------------------------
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
		click3(subMenu_auditTrailsDocPublish, "'Document Publish’ menu.",
				"'Document Publish’ menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen should be displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists’ should be displayed.",
				"'Document Publish’ menu." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen is displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists' is displayed.",
				"'Document Publish lists’ menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		// validation elements
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("documentType"), testData.get("documentType"));
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"uniqueCodeValue");

			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					"docTitle");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
					"UniqueCode for main. document");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim());
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
					"UniqueCode for main. document");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim());
		}

//		highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
//		verifyExactCaption(valUniqueCode_AT,
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode.trim() + N, "uniqueCode");
//		highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
//		verifyExactCaption(valDocumentTitle_AT,
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode.trim(), "documentTitle");
//		highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
//		verifyExactCaption(valVersionNo_AT, Constants.DOCUMENT_VERSIONNUMBER, Constants.DOCUMENT_VERSIONNUMBER);

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoPubAssoDocSameDate_AT, "labelAutoPubAssoDocSameDate_AT", test);
		verifyExactCaption(valAutoPubAssoDocSameDate_AT, testData.get("autoPubAssoDocSameDate"),
				testData.get("autoPubAssoDocSameDate"));

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));
		scrollToViewElement(labelDistributionDepartments_AT);
		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		scrollToViewElement(labelPrintReason_AT);
		highLightElement(driver, labelPrintReason_AT, "labelPrintReason_AT", test);
		verifyExactCaption(valPrintReason_AT, testData.get("printReason"), testData.get("printReason"));

		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);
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

		// ===================Audit Trails for Associate Doc =====================
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(displayedRecord_AssoDoc, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());

		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("associateDocumentType"),
				testData.get("associateDocumentType"));
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.initUniquecode + N, "uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, labelDocumentTitle_AT.getText(), test);
			verifyExactCaption(valDocumentTitle_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionPublishApprovalReffCode,
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					"Version Number");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionPublishApprovalReffCode
							.trim(),
					"uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim());
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Doc310_PublishRegistrationAndApprovalAudiTrails.initsubmitE_signPublishApprovalUniqueCode.trim(),
					"uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
//			verifyExactCaption(valVersionNo_AT, Constants.DOCUMENT_VERSIONNUMBER, Constants.DOCUMENT_VERSIONNUMBER);
		}

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));

		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		scrollToViewElement(btnPreviewAt_ApprovalStage);
		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);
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

	public void document320PublishRegistrationWordFileEditionAuditTrails(HashMap<String, String> testData) {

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

		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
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
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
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
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title' option", "'Doc. Title' option should be clicked.",
				"'Doc. Title' option", "Doc. Title");
		sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between---------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
//		DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim()
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", testData.get("uniqueCodeValue"),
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
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue()
				+ "<div><b>*</b> " + "‘Document Publish Under Publish Documents List’ screen should be displayed."
				+ "<div><b>*</b> "
				+ "Main document should be Clickable and ‘Publish Status’ should be ‘Under Publish Initiation’."
				+ "<div><b>*</b> "
				+ "Associated document should be in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_AR.getValue() + "<div><b>*</b> "
						+ "‘Document Publish Under Publish Documents List’ screen is displayed." + "<div><b>*</b> "
						+ "Main document should be Clickable and ‘Publish Status’ is ‘Under Publish Initiation’."
						+ "<div><b>*</b> "
						+ "Associated document is in normal text format and ‘Publish Status’ should be ‘Under Publish Initiation’.",
				CommonStrings.SelectedRecord_DSC.getValue());
		click3(selectDisplayedDocument, CommonStrings.SelectedRecord_DSC.getValue(),
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ should be clicked.",
				"‘Doc. Unique Code’ of the 1st document whose ‘Status’ is ‘Under Publish Initiation’ and ‘Auto Distribution’ is selected as ‘Yes’ is clicked.",
				"Selected record.");
		highLightElement(driver, txtUniqueCode, "txtUniqueCode", test);
		highLightElement(driver, txtDocumentTitle, "txtDocumentTitle", test);
		highLightElement(driver, txtVersion_No, "txtVersion_No", test);
		click3(btnEffactiveDateCalenderIcon, "'Effective From Date' calender icon",
				"'Effective From Date' calender icon should be clicked",
				"'Effective From Date' calender icon is clicked", "Effective From Date");
		click3(nextDayDateEffectiveFromPublish, "select the tommorrow's date.",
				"The tommorrow's date should be select.", "'select the tommorrow's date'", "select the tommorrow's.");
		date = driver.findElement(By.id("DocumentPublish_EffectiveDate_display"));
		String effactiveDate = date.getAttribute("value");
		System.out.println("Effective Date=" + effactiveDate);

		TimeUtil.shortWait();

		highLightElement(driver, displayArea_ReviewBeforeDate, "displayArea_ReviewBeforeDate", test);
		date = driver.findElement(By.id("DocumentPublish_ReviewDate_display"));
		String reviewDate = date.getAttribute("value");
		System.out.println("ReviewDate=" + reviewDate);
		// selectNextdate();// select Next day Date
		TimeUtil.shortWait();
		scrollToViewElement(displayArea_ReviewBeforeDate);
		highLightElement(driver, displayArea_ReviewBeforeDate, "displayArea_ReviewBeforeDate", test);
		TimeUtil.shortWait();
		highLightElement(driver, rdoButtonReview_required, "rdoButtonReview_required", test);
		TimeUtil.shortWait();
		click3(rdoBtn_NoAutoPub_AssociateDoc,
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ should be clicked.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘No’ is clicked.",
				" select 'No'");
		TimeUtil.shortWait();
		click3(rdoBtn_YesAutoPub_AssociateDoc,
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ should be clicked.",
				"Selected the ‘Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required) as ‘Yes’ is clicked.",
				"select 'Yes'");
		TimeUtil.shortWait();
		scrollToViewElement(rdoBtn_AutoDistributeReq_AfterPublish);
		highLightElement(driver, rdoBtn_AutoDistributeReq_AfterPublish, "rdoBtn_AutoDistributeReq_AfterPublish", test);

		// Departments Elements----------------

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		sendKeys(txtArea_PublishPrintReason_Remarks_Area, "Enter with valid 'print reason'",
				testData.get("printReason"), "Should be enter with valid 'print reason'", "valid <b>'print reason'</b>",
				"print reason");
		// ===============Approver-1 Assigned To flow==========
		TimeUtil.mediumWait();
		scrollToViewElement(button_Add_Approver_1AssignedPublishReg);
		click3(button_Add_Approver_1AssignedPublishReg, "Add button Approver-1 Assigned",
				"Add button Approver-1 Assigned", "Add button Approver-1 Assigned", "Add button");
		highLightElement(driver, lblWorkFlowSelection, lblWorkFlowSelection.getText(), test);

		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button Assigned to UserGroup",
				"Radio button Assigned to UserGroup", "Radio button Assigned to UserGroup", "Radio button");
		waitForElementVisibile(rdoBtn_AssignToUserPublishReg);
		TimeUtil.shortWait();
		click3(rdoBtn_AssignToUserPublishReg, "Radio button Assigned to User", "Radio button Assigned to User",
				"Radio button Assigned to User", "Radio button");
		click3(add_ItemSingle_UserPublishReg, "Add item single User ", "Add item single User ", "Add item single User ",
				"Add item single User ");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightElement(driver, lblUserListHeadingSingleUser, lblUserListHeadingSingleUser.getText(), test);
		click3(global_searchIcon_UserListPublishReg, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				"Search this page Icon");
		waitForElementVisibile(btn_Close_User_listPublishReg);
		highLightElement(driver, btn_Close_User_listPublishReg, btn_Close_User_listPublishReg.getText(), test);
		// By role-------------------
		highLightElement(driver, btn_AdvanceSearchUserListPublishReg, "btn_AdvanceSearchUserListPublishReg", test);
		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserListPublishReg, "Dropdown User List", "Dropdown User List", "Dropdown User List",
				"Dropdown User List");
		click3(dd_SelectUserLIst_ByRole, "User by Role", "User by Role", "User by Role", "Dropdown Role");
		TimeUtil.shortWait();
		sendKeys(txtBox_UserListPublishReg, "Enter valid Role", testData.get("role") + "%",
				"Should be Enter valid User Role", " valid User Role", "User Role");
		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(rdo_Button_SelectUserSinglePublishReg));
		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button singleuser", "Radio button singleuser",
				"Radio button singleuser", "Radio button single user");
		waitForElementVisibile(displayedRecord_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		highLightElement(driver, btn_AddSelected_UserSinglePublishReg, "btn_AddSelected_UserSingle", test);
		TimeUtil.shortWait();
		// By Users--------------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(lblSearchByWorkflowUserPublishReg);
		highLightElement(driver, lblSearchByWorkflowUserPublishReg, "lblSearchByWorkflowUser", test);
		click3(dd_Search_BoxUserListPublishReg, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"Drop Down User List");
		click3(dd_SelectUserLIst_ByUser, "Drop Down User List", "Drop Down User List", "Drop Down User List",
				"User List");
		sendKeys(txtBox_UserListPublishReg, "Enter valid user", testData.get("users"), "Should be Enter valid user",
				"valid user", "User List");
		click3(btnApply_UserListPublishReg, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForClickability(rdo_Button_SelectUserSinglePublishReg);
		TimeUtil.shortWait();
		click3(rdo_Button_SelectUserSinglePublishReg, "Radio button single user", "Radio button single user",
				"Radio button single user", "Radio button   single user");
		waitForElementVisibile(displayedRecord_1);
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		click3(btn_AddSelected_UserSinglePublishReg, "Add button for Single user", "Add button for Single user",
				"Add button for Single user", "Add button");
		highLightElement(driver, btn_Main_AddSelected_UserSinglePublishReg, "btn_Main_AddSelected_UserSingle", test);

		// Assign to user group-----------
		waitForElementVisibile(rdoBtn_AssignToUserGroupPublishReg);
		click3(rdoBtn_AssignToUserGroupPublishReg, "Radio button for assign user Group",
				"Radio button for assign user Group", "Radio button for assign user Group", "Radio button");
		click3(link_review_ApprovalGroupPublishReg, "review approval group", "review approval group",
				"review approval group", "HyperLink");
		click3(btn_Cancel_ApprovalGroup, "Cancel button approval group", "Cancel button approval group",
				"Cancel button approval group", "Cancel button");
		click3(btn_Main_AddSelected_UserSinglePublishReg, "main add button", "main add button", "main add button",
				"add button");
		// ======================================================================

		TimeUtil.shortWait();
		click3(btnPreview_DocPublish, "preview button.", "preview button should be clicked.", "preview button",
				"preview button.");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnClosePreview, "close preview button.", "close preview button should be clicked.",
				"close preview button.", "close preview button.");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
		click3(btnSubmitEsign1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.shortWait();
//		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Main doc
		 */
		click3(hyperLink_viewMainPublish_Doc, "'view 'hyperlink for main document",
				"'view 'hyperlink for main document should be clicked.", "hyperlink for main document",
				"hyperlink for main document");

		scrollToViewElement(linkFormat);
		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
				"external document.");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button should be clicked.", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		/*
		 * Elements for hyperlink complete Audit Trails-- view For Refferance doc
		 */
		click3(hyperLink_ViewReffPublish_Doc, "'view 'hyperlink for Reff. document",
				"'view' hyperlink for Reff. document should be clicked.", "hyperlink for Reff. document",
				"hyperlink for Reff. document");

		scrollToViewElement(linkFormat);
		click3(linkFormat, "link Format", "link Format should be clicked.", "link Format.", "link Format.");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		TimeUtil.shortWait();
		click3(link_ExternalDocument, "external document", "external document should be clicked.", "external document",
				"external document.");
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click3(btnPreview_CloseExternalDocument, "preview close icon", "preview close icon", "preview close icon",
				"preview close icon");
		driver.switchTo().defaultContent();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_DocumentWriterTask_eSignedBy, "lbl_DocumentWriterTask_eSignedBy", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedBy, "val_DocumentWriterTask_eSignedBy", test);

		highLightElement(driver, lbl_DocumentWriterTask_eSignedOn, "lbl_DocumentWriterTask_eSignedOn", test);
		highLightElement(driver, val_DocumentWriterTask_eSignedOn, "val_DocumentWriterTask_eSignedOn", test);

		scrollToViewElement(backButton);
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "‘Back’ button", "‘Back’ button", "‘Back’ button", "‘Back’ button");
		TimeUtil.shortWait();
		doubleClick(driver, backButton, "backButton");
		TimeUtil.shortWait();

		click3(btnSubmitEsign, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
//		jsClick(btnSubmitEsign, "submit Esign");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		// Publish registration Audit trails---------------------------------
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
		click3(subMenu_auditTrailsDocPublish, "'Document Publish’ menu.",
				"'Document Publish’ menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen should be displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists’ should be displayed.",
				"'Document Publish’ menu." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen is displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists' is displayed.",
				"'Document Publish lists’ menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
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
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					CommonStrings.ClientSearchInputField_AC.getValue(),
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
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		// validation elements
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("documentType"), testData.get("documentType"));
		highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
		verifyExactCaption(valUniqueCode_AT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(), "uniqueCode");
		highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
		verifyExactCaption(valDocumentTitle_AT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
				"documentTitle");
		highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
		verifyExactCaption(valVersionNo_AT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber);

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoPubAssoDocSameDate_AT, "labelAutoPubAssoDocSameDate_AT", test);
		verifyExactCaption(valAutoPubAssoDocSameDate_AT, testData.get("autoPubAssoDocSameDate"),
				testData.get("autoPubAssoDocSameDate"));

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));
		scrollToViewElement(labelDistributionDepartments_AT);
		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Approver_1AssignedTo, "lbl_Revision_Change_DetailsAT", test);
		verifyExactCaption(Val_Approver_1AssignedTo,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.ValApprover_1_AssignedTo,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.ValApprover_1_AssignedTo);

		scrollToViewElement(labelPrintReason_AT);
		highLightElement(driver, labelPrintReason_AT, "labelPrintReason_AT", test);
		verifyExactCaption(valPrintReason_AT, testData.get("printReason"), testData.get("printReason"));

		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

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
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		// Audit Trails for Associate Doc ------------------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(displayedRecord_AssoDoc, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("associateDocumentType"),
				testData.get("associateDocumentType"));
		highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
		verifyExactCaption(valUniqueCode_AT, Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.initUniquecode + N,
				"uniqueCode");
		highLightElement(driver, labelDocumentTitle_AT, labelDocumentTitle_AT.getText(), test);
		verifyExactCaption(valDocumentTitle_AT,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.initUniquecode.trim(), "documentTitle");
		highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
		verifyExactCaption(valVersionNo_AT,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber,
				DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber);

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));

		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);

		highLightElement(driver, lbl_Approver_1AssignedTo, "lbl_Revision_Change_DetailsAT", test);
		verifyExactCaption(Val_Approver_1AssignedTo,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.ValApprover_1_AssignedTo,
				Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.ValApprover_1_AssignedTo);

		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

		auditTrailInitiation(lblInitiated, initiated_By, initiation_Date, lblinitiationRemarks, initiationRemarks);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird_1, Constants.NoOF_APPROVALS_REQUIREDAS1,
				Constants.NoOF_APPROVALS_REQUIREDAS1);
		TimeUtil.shortWait();
		verifyCaptionContains(lblValNoOfApprovalCompleted_0, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		TimeUtil.shortWait();
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

	}

	public static String initsubmitWordFileEditionE_signPublishApprovalUniqueCode = "";

	public void document320PublishApproval_WordFileEditionAuditTrails(HashMap<String, String> testData) {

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
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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
			waitForElementVisibile(globalSearch_Area);
			TimeUtil.mediumWait();
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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

		TimeUtil.shortWait();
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Document Title----------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Title, "'Doc. Title' option", "'Doc. Title' option should be clicked.",
				"'Doc. Title' option", "Doc. Title");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle,
					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxDescription, "search with valid 'Doc. Title'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"should be enter with valid 'Doc. Title'", "valid <b>'Doc. Unique Code'</b>", "Doc. Title");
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		// ---Select By Dropdown advance search button Initiated_Between----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);
		// ----------------------------------------------------------------------------
		// ---Select By Dropdown advance search button Document Unique Code------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.esignUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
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
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
//		jsClick(displayedRecord, " displayedRecord");
		// --------------------------------------------------------------------

//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		TimeUtil.mediumWait();
//		highLightElement(driver, labelbtnReturn, "labelbtnReturn", test);
		click3(rdobtnReturn, CommonStrings.RadioButtonReturn_Str.getValue(),
				CommonStrings.RadioButtonReturn_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonReturn_Str.getValue(), CommonStrings.RadioButtonReturn_Str.getValue());
		highLightElement(driver, labelbtnApprove, "labelbtnApprove", test);
		click3(rdobtnApprove, CommonStrings.RadioButtonApproval_Str.getValue(),
				CommonStrings.RadioButtonApproval_Str.getValue() + " should be clicked.",
				CommonStrings.RadioButtonApproval_Str.getValue(), CommonStrings.RadioButtonApproval_Str.getValue());

		highLightElement(driver, labelRemarks_Reason, "labelRemarks_Reason", test);
		sendKeys(txtAreaRemarks, "enter remarks for Approval stage", testData.get("remarks"),
				"should be enter remarks for Approval stage", "enter remarks for Approval stage", "remarks");

		click3(btnSubmitEsign_1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"));// epiqpwd
		TimeUtil.mediumWait();
		// ====================E-sign save Unique Code================
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
//				submitE_signUniqueCode = esignUniqueCode
		saveUniqueCode(driver, txtConfirmationEsignText);
		esignPublishUniqueCode = ActionEngine.uniqueCode;
		System.out.println("Unique Code after esign submition=" + esignPublishUniqueCode);
		setMainDocUniqueCode(submitE_signPublishUniqueCode = esignPublishUniqueCode);
		System.out.println("submitE_signPublishUniqueCode=" + submitE_signPublishUniqueCode);
		initsubmitWordFileEditionE_signPublishApprovalUniqueCode = submitE_signPublishUniqueCode.substring(0,
				submitE_signPublishUniqueCode.length() - 4);
		System.out.println("initsubmitE_signPublishApprovalDocTitle-- "
				+ initsubmitWordFileEditionE_signPublishApprovalUniqueCode);
		TimeUtil.mediumWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		// --Publish approval Audit trails---------------------------------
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
		click3(subMenu_auditTrailsDocPublish, "'Document Publish’ menu.",
				"'Document Publish’ menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen should be displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists’ should be displayed.",
				"'Document Publish’ menu." + "</div>" + "<div><b>*</b> "
						+ "‘Document Publish Audit Trails’ screen is displayed. " + "</div>" + "<div><b>*</b> "
						+ "All the registered ‘Document Publish lists' is displayed.",
				"'Document Publish lists’ menu.");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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
			// New Flow
			if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
					"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Revision Flow
			} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
					.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				// Correction Flow
			} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
					.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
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

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Doc_Unique_Code, "'Doc. Unique Code' option", "'Doc. Unique Code' option should be clicked.",
				"'Doc. Unique Code' option", "Doc. Unique Code");
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'",
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
					"should be enter with valid 'Doc. Unique Code'", "valid <b>'Doc. Unique Code'</b>",
					"Doc. Unique Code");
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
		highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		TimeUtil.shortWait();
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		click3(displayedRecord, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		// validation elements
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("documentType"), testData.get("documentType"));
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim(),
					"uniqueCodeValue");

			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signRecordTitle.trim(),
					"docTitle");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
					"UniqueCode for main. document");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim());
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode.trim(),
					"UniqueCode for main. document");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.initsubmitE_signUniqueCodeTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim());
		}

//		highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
//		verifyExactCaption(valUniqueCode_AT,
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode.trim() + N, "uniqueCode");
//		highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
//		verifyExactCaption(valDocumentTitle_AT,
//				DocumentPreparationRequestRegistrationApprovalAuditTrails.initUniquecode.trim(), "documentTitle");
//		highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
//		verifyExactCaption(valVersionNo_AT, Constants.DOCUMENT_VERSIONNUMBER, Constants.DOCUMENT_VERSIONNUMBER);

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoPubAssoDocSameDate_AT, "labelAutoPubAssoDocSameDate_AT", test);
		verifyExactCaption(valAutoPubAssoDocSameDate_AT, testData.get("autoPubAssoDocSameDate"),
				testData.get("autoPubAssoDocSameDate"));

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));
		scrollToViewElement(labelDistributionDepartments_AT);
		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		scrollToViewElement(departmentTableVal1);
		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		scrollToViewElement(labelPrintReason_AT);
		highLightElement(driver, labelPrintReason_AT, "labelPrintReason_AT", test);
		verifyExactCaption(valPrintReason_AT, testData.get("printReason"), testData.get("printReason"));

		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);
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

		// Audit Trails for Associate Doc -------------------
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		click3(displayedRecord_AssoDoc, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());

		// validation elements
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		highLightElement(driver, labelDocumentType_AT, "labelDocumentType_AT", test);
		verifyExactCaption(valDocumentType_AT, testData.get("associateDocumentType"),
				testData.get("associateDocumentType"));
		// New Flow
		if (testData.get("newFlowTestClassName") != null && testData.get("newFlowTestClassName").equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.initUniquecode + N, "uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, labelDocumentTitle_AT.getText(), test);
			verifyExactCaption(valDocumentTitle_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.initUniquecode.trim(), "documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT,
					DocumentPreparationRequestRegistrationApprovalAuditTrails.valueVersionNumber.trim(),
					"Version Number");
			// Revision Flow
		} else if (testData.get("revisionTestClassName") != null && testData.get("revisionTestClassName")
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Doc310_PublishRegistrationAndApprovalAudiTrails.initsubmitWordFileEditionE_signPublishApprovalUniqueCode
							.trim(),
					"uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
			verifyExactCaption(valVersionNo_AT, Constants.DOCUMENTREVISION_VERSIONNUMBER,
					Constants.DOCUMENTREVISION_VERSIONNUMBER);
			// Correction Flow
		} else if (testData.get("correctionTestClassName") != null && testData.get("correctionTestClassName")
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			highLightElement(driver, labelUniqueCode_AT, "labelUniqueCode_AT", test);
			verifyExactCaption(valUniqueCode_AT,
					Doc310_PublishRegistrationAndApprovalAudiTrails.initsubmitWordFileEditionE_signPublishApprovalUniqueCode
							.trim(),
					"uniqueCode");
			highLightElement(driver, labelDocumentTitle_AT, "labelDocumentTitle_AT", test);
			verifyExactCaption(valDocumentTitle_AT,
					Upload100MB_DocPrepRegistrationRe_InitiationAuditTrails.correction_RevisionReffDocTitle.trim(),
					"documentTitle");
			highLightElement(driver, labelVersionNo_AT, "labelVersionNo_AT", test);
//			verifyExactCaption(valVersionNo_AT, Constants.DOCUMENT_VERSIONNUMBER, Constants.DOCUMENT_VERSIONNUMBER);
		}

		highLightElement(driver, labelEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
		highLightElement(driver, valEffectiveFrom_AT, "labelEffectiveFrom_AT", test);
//		verifyExactCaption(valEffectiveFrom_AT, "", "");

		highLightElement(driver, labelReviewRequired_AT, "labelReviewRequired_AT", test);
		verifyExactCaption(valReviewRequired_AT, testData.get("reviewRequired"), testData.get("reviewRequired"));

		highLightElement(driver, labelReviewBefore_AT, "labelReviewBefore_AT", test);
		highLightElement(driver, valReviewBefore_AT, "valReviewBefore_AT", test);
//		verifyExactCaption(valReviewBefore_AT, "", "");

		highLightElement(driver, labelAutoDistribute_AT, "labelAutoDistribute_AT", test);
		verifyExactCaption(valAutoDistribute_AT, testData.get("autoDistributAfterPublish"),
				testData.get("autoDistributAfterPublish"));

		highLightElement(driver, labelDistributionDepartments_AT, "labelDistributionDepartments_AT", test);
		verifyExactCaption(valDistributionDepartments_AT, testData.get("distributionDepartment"),
				testData.get("distributionDepartment"));

		highLightElement(driver, departmentTableVal1, "departmentTableVal1", test);
		highLightElement(driver, departmentTableVal2, "departmentTableVal2", test);
		highLightElement(driver, departmentTableVal3, "departmentTableVal3", test);
		scrollToViewElement(btnPreviewAt_ApprovalStage);
		click3(btnPreviewAt_ApprovalStage, "Document preview button", "Document preview close button should be clicked",
				"Document preview button", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
				"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
				"Main Docuemnt preview");
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click3(btnPreview_CloseExternalDocumentAT, "Document preview close button",
				"Document preview close button should be clicked", "Document preview close button",
				"Preview close button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();

		highLightElement(driver, lblFinalStatus, "lblFinalStatus", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblEventsAuditTrails, "lblEventsAuditTrails", test);

		auditTrailApproval(lblApproved_1, val_Approved_User_1, val_Approved_Date_1, lblRemarks_Approved_1,
				val_Approved_Remarks_1);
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
