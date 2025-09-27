package com.Automation.Pages.MastersFlow;

import java.util.HashMap;
import java.util.Properties;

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

/*This Page class is for Department registration flow,Department User Mapping, Department User Mapping modification
 * Department User Group Mapping Without Approvals with all stages of Audit trails
 */
public class DepartmentflowDepartmentGroupUserMappingWithAuditTrails extends ActionEngine {
	String userID;
	String userName;
	String s;
	String d;
	String N = "-001";
	String departmentName;
	String departmentCode;
	Properties prop;
	// ----------method for department Name ----------------------
	public static String initDepartmentName = "";

	public static String getDepartmentName() {
		return initDepartmentName;
	}

	public static void setDepartmentName(String departmentName) {
		initDepartmentName = departmentName;
	}

	// ----------method for department code-----------------------
	public static String initDepartmentCode = "";

	public static String getDepartmentCode() {
		return initDepartmentCode;
	}

	public static void setDepartmentCode(String departmentCode) {
		initDepartmentCode = departmentCode;
	}

	ESign esign = PageFactory.initElements(driver, ESign.class);

	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	WebElement Ele;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.documentManagerMasters)
	WebElement documentManagerMasters;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement documentManagerAuditTrails;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown;

	@FindBy(xpath = "//input[@id='btnSubmit1' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown_;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxDescription;// Document Title

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxMainDocType;// Document Unique Code

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0135']")
	WebElement menuDepartment;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0136']")
	WebElement menuDepartment_userMapping;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0108']")
	WebElement menuDocumentRepository;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0113']")
	WebElement menuDocumentTypeMapping;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0103']")
	WebElement menuDocumentAuthorization;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0075']")
	WebElement menuDepartment_userMapping_Modify;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0073']")
	WebElement menuDepartment_userGroupMapping;

	// department registration initiation page element

	@FindBy(xpath = "//span[@id='MainTitle' or text()=' Document Preparation Request']")
	WebElement labelPageHeading;

	@FindBy(xpath = "//span[@id='SubTitle' or text()='Registration Initiation']")
	WebElement labelPage_SubHeading;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement labelDepartmentName;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::input")
	WebElement inputField_DepartmentName;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement labelDepartmentUniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::input")
	WebElement inputField_DepartmentUniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Description')]")
	WebElement labelDepartmentDescription;

	@FindBy(xpath = "//label[contains(text(),'Description')]/following-sibling::input")
	WebElement inputField_DepartmentDescription;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement label_DepartmentType;

	@FindBy(xpath = "//li[text()='Department']")
	WebElement dd_Department;

	@FindBy(xpath = "//li[text()='Site']")
	WebElement dd_Site;

	@FindBy(xpath = "//li[text()='Corporate Office']")
	WebElement dd_CorporateOffice;

	@FindBy(xpath = "//li[text()='Global']")
	WebElement dd_Global;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement buttonApply;

	@FindBy(xpath = "//input[@id='RepDomMapWithGrpUser_CopyFromExistRepDom_DisplayBtn']")
	WebElement buttonApply_;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']/following-sibling::button")
	WebElement hyperlinkViewExistingDepartment;

	// top table control search record elemets

	// records per page label

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[text()='Department']")
	WebElement viewExistingHeading;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblDocRecordPerPage;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr/child::td[@class='dataTables_empty']")
	WebElement msgDisplayNoDataAvailable;

	// Records per page
	@FindBy(xpath = "//td[@class='recPerPage']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage;

	@FindBy(xpath = "//div[@class='recPerPage col-sm-3']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage_1;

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

	@FindBy(xpath = LocatorsRepository.searchFilterApplyBtn)
	WebElement searchFilterApplyBtn;

	@FindBy(xpath = LocatorsRepository.searchByInitiatedBetweenDropdown)
	WebElement searchByInitiatedBetweenDropdown;

	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;

	@FindBy(xpath = LocatorsRepository.searchByNew)
	WebElement searchByNew;

	// label searchby
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement btnCalendar_Icon;

	@FindBy(xpath = "//button[@class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApply_Calendar_Date;

	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
	WebElement globalSearch_Area;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span")
	WebElement btnSearchIcon;

	@FindBy(xpath = "//i[@class='total-records']/parent::span")
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement btnTotalRecordCountMsg;

	@FindBy(xpath = "//span[@class='Advanced Search' or @id='btnAdvSearch']")
	WebElement btnAdvanceSearch;

	@FindBy(className = "select2-selection__arrow")
	WebElement searchArea;

	@FindBy(className = "select2-search__field")
	WebElement searchBox;

	@FindBy(xpath = LocatorsRepository.ddSelect_Top250Records)
	WebElement ddSelect_Top250Records;

	@FindBy(xpath = LocatorsRepository.ddSelect_Unique_Code)
	WebElement ddSelect_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_DepartmentName)
	WebElement ddSelect_DepartmentName;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Description')]")
	WebElement ddSelect_Description;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Title)
	WebElement ddSelect_Doc_Title;// Doc. Title for My Tasks

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Title)
	WebElement ddSelect_Document_Title;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement closeButtonViewExisting;

	// element for Department User Mapping registration initiation

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement pageHeading_DepartmentUser_MappingViewExisting;

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[contains(text(),'Department List')]/parent::span")
	WebElement pageHeading_DepartmentUser_GroupMappingViewExisting;

	@FindBy(xpath = "//div[@id='pageTitle']/descendant::span[contains(text(),'Department – User Group Mapping')]")
	WebElement heading_DepartmentUser_GroupMappingViewExisting;

	@FindBy(xpath = "//label[contains(text(),'User Name')]")
	WebElement labelUserName;

	@FindBy(xpath = "//label[contains(text(),'User Name')]/following-sibling::input")
	WebElement inputField_UserName;

	@FindBy(xpath = "//parent::div/child::label/following-sibling::input[@id='RepDomUserMapping_RepDomUserMappingDesc']/preceding-sibling::label")
	WebElement labelUserID;

	@FindBy(xpath = "//parent::div/child::label/following-sibling::input[@id='RepDomUserMapping_RepDomUserMappingDesc']")
	WebElement inputField_UserID;

	@FindBy(xpath = "//label[contains(text(),' Select Main Department')]")
	WebElement label_SelectMainDepartment;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@class='select2-results__options']/child::li[1]")
	WebElement dd_Select_AvialableMainDepartments;

	@FindBy(xpath = "//label[@class='text-danger title-heading']")
	WebElement note_forDepartment_inRed;

	@FindBy(xpath = "//label[@id='RepDom_LeftLabel']")
	WebElement label_AvailableDepartments;

	@FindBy(xpath = "//label[@id='RepDom_RightLabel']")
	WebElement label_SelectedDepartmentList;

	@FindBy(xpath = "//div[@class='col-md-5 pr-2']/child::div/child::input")
	WebElement inputField_AvaialableDepartment;

	@FindBy(xpath = "//div[@class='col-md-5 pl-2']/child::div/child::input")
	WebElement inputField_SelectedDepartmentList;

	@FindBy(xpath = "//select[@id='RepDom_Left']/child::option[1]")
	WebElement dd_Select_AvailableDepartments;

	@FindBy(xpath = "//select[@id='RepDom_Left_to']/child::option[1]")
	WebElement dd_Select_SelectedDepartmentList;

	@FindBy(xpath = "//button[@id='RepDom_Left_rightAll']")
	WebElement button_Left_rightAll;

	@FindBy(xpath = "//button[@id='RepDom_Left_rightSelected']")
	WebElement button_Left_rightSelected_One;

	@FindBy(xpath = "//button[@id='RepDom_Left_leftSelected']")
	WebElement button_Left_leftSelected_One;

	@FindBy(xpath = "//button[@id='RepDom_Left_leftAll']")
	WebElement button_Left_leftAll;

	@FindBy(xpath = "//input[@id='btnSubmit1' and @class='caliber-button-primary']/following-sibling::button")
	WebElement hyperlink_ViewExisting_Department_UserMapping;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'User Name')]")
	WebElement dd_Select_UserName;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'User ID')]")
	WebElement dd_Select_UserID;

	// in view existing department mapping specific user department

	@FindBy(xpath = "//span[@id='MainTitle' and contains(text(),'Department - User Mapping')]/parent::div[@class='sub-page-layout-header-title']")
	WebElement headingSpecificUserDepartment;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement subHeadingSpecificUserDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='User Name']")
	WebElement label_UserNameSpecficDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='User Name']/parent::div/child::span")
	WebElement value_UserNameSpecficDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='User ID']")
	WebElement label_UserIDSpecficDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='User ID']/parent::div/child::span")
	WebElement value_UserIDSpecficDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[contains(text(),'Main Department')]")
	WebElement label_MainDepartment_SpecficDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[contains(text(),'Main Department')]/parent::div/child::span")
	WebElement value_MainDepartment_SpecficDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[contains(text(),'Selected Department List')]")
	WebElement label_SelectedDepartmentList_SpecficDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[contains(text(),'Selected Department List')]/parent::div/child::span")
	WebElement value_SelectedDepartmentList_SpecficDepartment;

	// in view existing department selected specific department elements

	@FindBy(xpath = "//span[@id='MainTitle' and contains(text(),'Department')]/parent::div[@class='sub-page-layout-header-title']")
	WebElement heading_SelectedDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Unique Code']")
	WebElement label_UniqueCode_SelectedDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Unique Code']/parent::div/child::span")
	WebElement value_UniqueCode_SelectedDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Description']")
	WebElement label_Description_SelectedDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Description']/parent::div/child::span")
	WebElement value_Description_SelectedDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Department Name']")
	WebElement label_DepartmentName_SelectedDepartment;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Department Name']/parent::div/child::span")
	WebElement value_DepartmentName_SelectedDepartment;

	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement labelRemakrs_Reasons_DeptUserModification;

	@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea[@id='RepDomUserMapping_Remarks']")
	WebElement textArea_Remakrs_Reasons_DeptUserModification;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']/child::i")
	WebElement backButtonSpecificDepartmetWindow;

	// user group department mapping elements-----------------

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement label_UniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::input")
	WebElement value_UniqueCode;

	@FindBy(xpath = "//following-sibling::input[@id='RepDomMapWithGrpUser_Description']/preceding-sibling::label")
	WebElement label_Description;

	@FindBy(xpath = "//following-sibling::input[@id='RepDomMapWithGrpUser_Description']")
	WebElement inputField_Description;

	@FindBy(xpath = "//label[contains(text(),'Import From Existing Department – Group User Mapping')]")
	WebElement label_ImportFromExisting_DepartmentGroupUserMapping;

	@FindBy(xpath = "//button[@id='btnModal_RepDomMapWithGrpUser_CopyFromExistRepDom']")
	WebElement button_ImportExistingUserGroup;

	@FindBy(xpath = "//input[@id='RepDomMapWithGrpUser_CopyFromExistRepDom_FindTxt']")
	WebElement inputFieldImportDept;

	@FindBy(xpath = "//span[contains(text(),'Department List')]")
	WebElement label_DepartmentList_subWindow;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/child::td[1]/child::input")
	WebElement radioButtonSelectedDept;

	@FindBy(xpath = "//button[@id='RepDomMapWithGrpUser_CopyFromExistRepDom_selectBtn']")
	WebElement addButtonDepartment;

	@FindBy(xpath = "//span[@class='popup-value-item-close RepDomMapWithGrpUser_CopyFromExistRepDomremove-singlepopup']")
	WebElement buttonRemoveImportDeptUserGroup;

	@FindBy(xpath = "//h[contains(text(),'User List')]")
	WebElement heading_UserList;

	@FindBy(xpath = "//input[@id='SearchTxt']/preceding-sibling::label[contains(text(),'User ID')]")
	WebElement label_userID;

	@FindBy(xpath = "//input[@id='SearchTxt']")
	WebElement inputField;

	// Audit trails Elements Departments------------

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0135']")
	WebElement subMenuAuditTrailsDepartments;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0136']")
	WebElement subMenuAuditTrailsDepartmentUserMapping;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0074']")
	WebElement subMenuAuditTrailsDepartmentUser_GroupMapping;

	@FindBy(xpath = "//span[text()='Audit Trails']/parent::div")
	WebElement lbl_AuditTrailsDocumentStageHeading;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement lblAuditTrailsHeading;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement lblAuditTrailsSubHeading;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement label_UniqueCodeAT;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement value_UniqueCodeAT;

	@FindBy(xpath = "//label[contains(text(),'Description')]")
	WebElement label_DescriptionAT;

	@FindBy(xpath = "//label[contains(text(),'Description')]/following-sibling::span")
	WebElement value_DescriptionAT;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement label_DepartmentNameAT;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement value_DepartmentNameAT;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement label_DepartmentTypeAT;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement value_DepartmentTypeAT;

	// Final Status labels for all complete AT and Audit Trails

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[1]")
	WebElement lbl_FinalStatus_1;

	// Events Status labels for all complete AT and Audit Trails

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[1]")
	WebElement lbl_Events_1;
	// -----------------Label initiated---------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]")
	WebElement lblInitiated_1;
	// ---------------------User initiator-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[1]")
	WebElement val_Initiator_User_1;
	// -------------------- Date and Time Initiated ------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[2]")
	WebElement val_Initiated_Date_1;
	// ---------------label remarks reasons initiated ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_Initiate_1;
	// ---------Initiated Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[3]")
	WebElement val_Initiated_Remarks_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[1]")
	WebElement lbl_ValNoOfApprovalRequird1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]")
	WebElement lbl_ValNoOfApprovalCompleted0_1;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']/child::span")
	WebElement btnClose_AuditTrails;
	// user mapping auidt trails

	@FindBy(xpath = "//div[contains(text(),'Transactions')]/parent::div")
	WebElement headingTrasactionsAuditTrails;

	@FindBy(xpath = "//div[text()='Modification']/parent::div/child::span[text()='Revision No.:1']/parent::div")
	WebElement modification_Revision;

	@FindBy(xpath = "//button[@id='AuditEventModal_View']/parent::div")
	WebElement buttonProceed_TrasactionsAuditTrails;

	// Audit trails elements for department user mapping

	@FindBy(xpath = "//label[contains(text(),'User Name')]")
	WebElement label_UserNameAT;

	@FindBy(xpath = "//label[@for='RepDomUserMappingV1_RepDomUserMappingCode']/following-sibling::span")
	WebElement value_UserNameAT;

	@FindBy(xpath = "//label[contains(text(),'User ID') and @for='RepDomUserMappingV1_RepDomUserMappingDesc']")
	WebElement label_UserIDAuditTrails;

	@FindBy(xpath = "//label[contains(text(),'User ID') and @for='RepDomUserMappingV1_RepDomUserMappingDesc']/parent::div/child::span")
	WebElement value_UserIDAuditTrails;

	@FindBy(xpath = "//label[contains(text(),'Main Department')]")
	WebElement label_MainDepartmentAT;

	@FindBy(xpath = "//label[contains(text(),'Main Department')]/following-sibling::span")
	WebElement value_MainDepartmentAT;

	@FindBy(xpath = "//label[contains(text(),'Selected Department List')]")
	WebElement label_SelectedDepartmentListAT;

	@FindBy(xpath = "//label[contains(text(),'Selected Department List')]/following-sibling::span")
	WebElement value_SelectedDepartmentListAT;

	// Department user group mapping mapping elements

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_53__UserId']//parent::td/parent::tr")
	WebElement label_SelectedUsers_1;// melan

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_53__NewChkSelected']")
	WebElement radioButton_1; // melan checkBox

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_281__NewChkSelected']//parent::td/parent::tr")
	WebElement label_SelectedUsers_2;// skumar2

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_281__NewChkSelected']")
	WebElement radioButton_2; // skumar2

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_282__NewChkSelected']//parent::td/parent::tr")
	WebElement label_SelectedUsers_3;// skumar3

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_282__NewChkSelected']")
	WebElement radioButton_3; // skumar3

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_283__NewChkSelected']//parent::td/parent::tr")
	WebElement label_SelectedUsers_4;// skumar4

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_283__NewChkSelected']")
	WebElement radioButton_4; // skumar4

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_284__NewChkSelected']//parent::td/parent::tr")
	WebElement label_SelectedUsers_5;// skumar5

	@FindBy(xpath = "//td/child::input[@id='RepDomMapWithGrpUser_usersLists_284__NewChkSelected']")
	WebElement radioButton_5; // skumar5

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']/following-sibling::button")
	WebElement hyperlink_ViewExisting_DepartmentUserGroupMapping;

	@FindBy(xpath = "//span[@id='MainTitle' and contains(text(),'Department – User Group Mapping ')]/parent::div[@class='sub-page-layout-header-title']")
	WebElement headingSpecificUserDepartmentGroup;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Unique Code']")
	WebElement label_UniqueCodeSpecficUserGroup;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Unique Code']/parent::div/child::span")
	WebElement value_UniqueCodeSpecficUserGroup;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Description']/parent::div/child::span")
	WebElement label_DescriptionSpecficUserGroup;

	@FindBy(xpath = "//span[@class='audit-value NOChangeOldValCls']/parent::div[@class='form-group']/child::label[text()='Description']/parent::div/child::span")
	WebElement value_DescriptionSpecficUserGroup;

	// Standard remarks reasons elements

	@FindBy(xpath = "//label[contains(text(),'Remarks/Reasons')]")
	WebElement label_Remarks_Reasons; // skumar5

	@FindBy(xpath = "//label[contains(text(),'Remarks/Reasons')]/following::textarea")
	WebElement inputFieldArea;

	@FindBy(xpath = "//a[@id='btnModal_RepDomMapWithGrpUser_Remarks']")
	WebElement hyperlinksAddButton_RemarksReasons;

	@FindBy(xpath = "//span[contains(text(),'Standard Remarks/Reasons')]")
	WebElement headingReamarks_Reasons;

	@FindBy(xpath = "//table[@id='ListTabStd']/child::thead")
	WebElement subHeadingReamarks_Reasons;

	@FindBy(xpath = "//span[@id='RepDomMapWithGrpUser_RemarksbtnClientSearch']/child::i")
	WebElement reamrksReason_SerachIcon;

	@FindBy(xpath = "//div[@id='RepDomMapWithGrpUser_Remarksquick-search-div']")
	WebElement reamrksReason_SerachFieldArea; // SendText

	@FindBy(xpath = "//input[@data-ucode='Approved']/parent::td")
	WebElement label_Approved;// skumar5

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement radioButton_Approved; // skumar5

	@FindBy(xpath = "//button[@id='RepDomMapWithGrpUser_Remarks_selectBtn']")
	WebElement addButtonRemarks_Reasons; // after selecting remarks

	@FindBy(xpath = "//button[@id='RepDomMapWithGrpUser_Remarks_selectBtn']/following-sibling::button[@id='RepDomMapWithGrpUser_Remarks_cancelBtn']")
	WebElement cancel_ButtonReamarks_Reasons; // skumar5

//----------------------------------------------------------------------------------------

	public DepartmentflowDepartmentGroupUserMappingWithAuditTrails() {

		PageFactory.initElements(driver, this);
	}

	/*
	 * This method is for Department registration flow with Audit trails
	 */

	public void departmentRegistration(String deptDescription, String uniqueCodeDept, String deptName,
			String departmentType) {
		s = "";
		d = "";

		N = "-001";

		prop = com.Automation.Utils.ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

			s = com.Automation.Utils.TextUtils.randomvalue(3);
			d = com.Automation.Utils.TextUtils.randomvalue(2);

		}

		departmentName = "QC-Department-";
		setDepartmentName(initDepartmentName = departmentName + s);

		departmentCode = "Q-";
		setDepartmentCode(initDepartmentCode = departmentCode + d);

		TimeUtil.shortWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		click3(documentManagerMasters, CommonStrings.Masters_DSC.getValue(), CommonStrings.Masters_AC.getValue(),
				CommonStrings.Masters_AR.getValue(), CommonStrings.Masters_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(menuDepartment, "Department Sub menu", "Department Sub menu should be clicked.</div>" + "<div><b>*</b> "
				+ "‘Department Registration Initiation’ screen should be displayed." + "</div>" + "<div><b>*</b> "
				+ "The screen should contain ‘Department Name’, ‘Unique Code’, ‘Description’ and ‘Department Type’.",
				"Department Sub menu.</div>" + "<div><b>*</b> "
						+ "‘Department Registration Initiation’ screen is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains ‘Department Name’, ‘Unique Code’, ‘Description’ and ‘Department Type’.",
				"Department Sub menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		waitForElementVisibile(labelPageHeading);
		highLightElement(driver, labelPageHeading, labelPageHeading.getText(), test);
		waitForElementVisibile(labelPage_SubHeading);
		highLightElement(driver, labelPage_SubHeading, labelPage_SubHeading.getText(), test);
		// --department view existing flow--------------------------------------------
		click3(hyperlinkViewExistingDepartment, "view existing hyperlink", "view existing hyperlink should be clicked."
				+ "</div>" + "<div><b>*</b> "
				+ "Under ‘View Existing’, registered active records of ‘Department’ should be displayed if any.",
				"view existing hyperlink is clicked." + "</div>" + "<div><b>*</b> "
						+ "Under ‘View Existing’, registered active records of ‘Department’ is displayed if any.",
				"view existing hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		waitForElementVisibile(viewExistingHeading);// department view existing heading
		highLightElement(driver, viewExistingHeading, "Clicked on " + viewExistingHeading.getText(), test);
		TimeUtil.shortWait();
		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendTextWithOutClear(globalSearch_Area, uniqueCodeDept.trim(), uniqueCodeDept);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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
		// ---------------------
//		click(searchArea, "Clicked on " + searchArea.getText());
//		click(ddSelect_Top250Records, " Select from drop Down 250Records");
//		click(buttonApply, buttonApply.getText());
//		click(btnTotal_Records_Count, "Clicked on " + btnTotal_Records_Count.getText());
//		click(btnCloseTotal_RecordsCount, "Clicked on " + btnCloseTotal_RecordsCount.getText());
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", uniqueCodeDept,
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
		// --------------------------------------------------------------
//		click(searchArea, searchArea.getText());
//		click(ddSelect_Unique_Code, "Clicked on " + " Select from drop Down department Unique Code");
//		sendText(txtBoxMainDocType, uniqueCodeDept, uniqueCodeDept);// Unique Code
//		TimeUtil.shortWait();
//		click(buttonApply, buttonApply.getText());
//		click(btnTotal_Records_Count, btnTotal_Records_Count.getText());
//		click(btnCloseTotal_RecordsCount, btnCloseTotal_RecordsCount.getText());
		// ---Select By Dropdown advance search button Initiated_Between---------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);

//		TimeUtil.shortWait();
//		click(searchArea, searchArea.getText());
//		click(ddSelect_DepartmentName, "Select from drop Down Department 'Department Name'");
//		sendText(txtBoxDescription, deptName + "%", deptName); // name of department
//		TimeUtil.shortWait();
//		click(buttonApply, buttonApply.getText());
//		click(btnTotal_Records_Count, btnTotal_Records_Count.getText());
//		click(btnCloseTotal_RecordsCount, btnCloseTotal_RecordsCount.getText());
		TimeUtil.shortWait();

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_DepartmentName, "'Department Name' option", "'Department Name' option should be clicked.",
				"'Department Name' option", "Department Name");
		sendKeys(txtBoxDescription, "search with valid 'department Name'", deptName + "%",
				"should be enter with valid 'department Name'", "valid <b>'department Name'</b>", "department Name");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// -----------------------------------------
		highlightDisplayedElementsInRow();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
//		click(displayedRecord_1, displayedRecord_1.getText());
		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
		highLightElement(driver, heading_SelectedDepartment, heading_SelectedDepartment.getText(), test);
		highLightElement(driver, subHeadingSpecificUserDepartment, subHeadingSpecificUserDepartment.getText(), test);

		highLightElement(driver, label_UniqueCode_SelectedDepartment, label_UniqueCode_SelectedDepartment.getText(),
				test);
		highLightElement(driver, value_UniqueCode_SelectedDepartment, value_UniqueCode_SelectedDepartment.getText(),
				test);
		highLightElement(driver, label_Description_SelectedDepartment, label_Description_SelectedDepartment.getText(),
				test);
		highLightElement(driver, value_Description_SelectedDepartment, value_Description_SelectedDepartment.getText(),
				test);
		highLightElement(driver, label_DepartmentName_SelectedDepartment,
				label_DepartmentName_SelectedDepartment.getText(), test);
		highLightElement(driver, value_DepartmentName_SelectedDepartment,
				value_DepartmentName_SelectedDepartment.getText(), test);

		TimeUtil.shortWait();
		highLightElement(driver, backButtonSpecificDepartmetWindow, "back Button Specific Departmet Window", test);
		click3(backButtonSpecificDepartmetWindow, "back button", "back button should be clicked.", "back button",
				"back button");
//		click(backButtonSpecificDepartmetWindow, "Clicked on " + "back Button Specific Departmet Window");
		TimeUtil.shortWait();
//		click(closeButtonViewExisting, "close Button for View Existing Window");	
		click3(closeButtonViewExisting, "close button for view existing window",
				"close button for view existing window should be clicked.", "close button for view existing window",
				"close button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// Department Registration flow------------------------------------
		TimeUtil.shortWait();
		waitForElementVisibile(labelDepartmentName);
		highLightElement(driver, labelDepartmentName, labelDepartmentName.getText(), test);
		sendKeys(inputField_DepartmentName, "Enter valid ‘Department Name’", initDepartmentName,
				"valid ‘Department Name’ should be entered", "<b>Department Name</b>", "Department Name");
//		sendText(inputField_DepartmentName, initDepartmentName, initDepartmentName);
		highLightElement(driver, labelDepartmentUniqueCode, labelDepartmentUniqueCode.getText(), test);
		sendKeys(inputField_DepartmentUniqueCode, "Enter valid ‘Unique Code’", initDepartmentCode,
				"valid ‘Unique Code' should be entered", "<b>Unique Code</b>", "Unique Code");
//		sendText(inputField_DepartmentUniqueCode, initDepartmentCode, initDepartmentCode);
		highLightElement(driver, labelDepartmentDescription, labelDepartmentDescription.getText(), test);
		sendKeys(inputField_DepartmentDescription, "Enter department Description",
				deptDescription + " " + initDepartmentName, "valid department Description should be entered",
				"<b>Description</b>", "Description");
//		sendText(inputField_DepartmentDescription, deptDescription + " " + initDepartmentName,
//				deptDescription + " " + initDepartmentName);
		TimeUtil.shortWait();
		highLightElement(driver, label_DepartmentType, label_DepartmentType.getText(), test);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		click(searchArea, "Clicked on " + "search Area");
		highLightElement(driver, dd_Site, dd_Site.getText(), test);
		highLightElement(driver, dd_CorporateOffice, dd_CorporateOffice.getText(), test);
		highLightElement(driver, dd_Global, dd_Global.getText(), test);
		click3(dd_Department, "'Department Name' option", "'Department Name' option should be clicked.",
				"'Department Name' option", "Department Name");
//		click(dd_Department, dd_Department.getText());
		TimeUtil.shortWait();
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
//		click(btnSubmitEsignDown, btnSubmitEsignDown.getText());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd"));// epiqpwd
		TimeUtil.shortWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// Audit trails for new departments-----------------------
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
		click3(subMenuAuditTrailsDepartments, "departments menu",
				"departments menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Department Audit Trails’ screen should be displayed.",
				"departments menu is clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Department Audit Trails’ screen displayed.",
				"Department Audit Trails");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
		highLightElement(driver, lbl_AuditTrailsDocumentStageHeading, "lbl_AuditTrailsDocumentStageHeading", test);
		TimeUtil.shortWait();
		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendTextWithOutClear(globalSearch_Area, initDepartmentCode.trim(), initDepartmentCode);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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

//		click(searchArea, searchArea.getText());
//		click(ddSelect_Top250Records, " Select from drop Down 250Records");
//		click(buttonApply, buttonApply.getText());
//		click(btnTotal_Records_Count, btnTotal_Records_Count.getText());
//		click(btnCloseTotal_RecordsCount, btnCloseTotal_RecordsCount.getText());
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", initDepartmentCode,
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
		// -----------------------------------
//		click(searchArea, searchArea.getText());
//		click(ddSelect_Unique_Code, " Select from drop Down department Unique Code");
//		sendText(txtBoxMainDocType, initDepartmentCode, initDepartmentCode);// Unique Code
//		TimeUtil.shortWait();
//		click(buttonApply, buttonApply.getText());
//		click(btnTotal_Records_Count, btnTotal_Records_Count.getText());
//		click(btnCloseTotal_RecordsCount, btnCloseTotal_RecordsCount.getText());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Selected Record", test);
		// ---Select By Dropdown advance search button Initiated_Between---------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);

		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_DepartmentName, "'Department Name' option", "'Department Name' option should be clicked.",
				"'Department Name' option", "Department Name");
		sendKeys(txtBoxDescription, "search with valid 'department Name'", initDepartmentName + "%",
				"should be enter with valid 'department Name'", "valid <b>'department Name'</b>", "department Name");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---------------------------------
//		click(searchArea, searchArea.getText());
//		click(ddSelect_DepartmentName, "Select from drop Down Department 'Department Name'");
//		sendText(txtBoxDescription, initDepartmentName + "%", initDepartmentName); // name of department
//		TimeUtil.shortWait();
//		click(buttonApply, buttonApply.getText());
//		click(btnTotal_Records_Count, btnTotal_Records_Count.getText());
//		click(btnCloseTotal_RecordsCount, btnCloseTotal_RecordsCount.getText());
		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lblAuditTrailsHeading, "lblAuditTrailsHeading", test);
		highLightElement(driver, lblAuditTrailsSubHeading, "lblAuditTrailsSubHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, label_UniqueCodeAT, label_UniqueCodeAT.getText(), test);
		verifyCaptionContains(value_UniqueCodeAT, initDepartmentCode, initDepartmentCode);

		highLightElement(driver, label_DescriptionAT, label_DescriptionAT.getText(), test);
		verifyCaptionContains(value_DescriptionAT, deptDescription + " " + initDepartmentName,
				deptDescription + " " + initDepartmentName);

		highLightElement(driver, label_DepartmentNameAT, label_DepartmentNameAT.getText(), test);
		verifyCaptionContains(value_DepartmentNameAT, initDepartmentName, initDepartmentName);

		highLightElement(driver, label_DepartmentTypeAT, label_DepartmentTypeAT.getText(), test);
		verifyCaptionContains(value_DepartmentTypeAT, departmentType, departmentType);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, lbl_FinalStatus_1.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, lbl_Events_1.getText(), test);

		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
				val_Initiated_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());

	}

	/*
	 * This method is for Department User Mapping flow with Audit trails
	 * 
	 */

	public void department_UserMapping_Registration(HashMap<String, String> testData) {
//		String userName, String userID, String userNameViewExisting,
//		String userIDViewExisting, String availableDepartment
		userID = testData.get("userID").trim();
		userName = testData.get("userName").trim();

		TimeUtil.shortWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		click3(documentManagerMasters, CommonStrings.Masters_DSC.getValue(), CommonStrings.Masters_AC.getValue(),
				CommonStrings.Masters_AR.getValue(), CommonStrings.Masters_DSC.getValue());
//		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		click3(menuDepartment_userMapping, "Department - User Group Mapping’ menu.",
				"Department - User Group Mapping’ menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Department- User Mapping Registration’ list screen should be displayed." + "</div>"
						+ "<div><b>*</b> " + "The screen should also contain list of all active ‘Users’.",
				"Department - User Group Mapping’ menu is clicked." + "</div>" + "<div><b>*</b> "
						+ "•	‘Department- User Mapping Registration’ list screen is displayed." + "</div>"
						+ "<div><b>*</b> " + "The screen contains list of all active ‘Users’.",
				"Department - User Group Mapping menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);

		highLightElement(driver, pageHeading_DepartmentUser_MappingViewExisting,
				pageHeading_DepartmentUser_MappingViewExisting.getText(), test);
		TimeUtil.shortWait();
		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendTextWithOutClear(globalSearch_Area, testData.get("userID").trim(), testData.get("userID").trim());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage_1, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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
		TimeUtil.shortWait();// ----------------------------
		// Initiated_Between-----------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_UserID, "'User ID' option", "'User ID' option should be clicked.", "'User ID' option",
				"User ID");
		sendKeys(txtBoxDescription, "Enter with valid 'User ID'", testData.get("userID") + "%",
				"should be enter with valid 'User ID'", "valid <b>'User ID'</b>", "User ID");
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
		highlightDisplayedElementsInRow();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.mediumWait();

		// view existing of department user group is pending to write code element are
		click3(hyperlink_ViewExisting_Department_UserMapping, "view existing hyperlink",
				"view existing hyperlink should be clicked." + "</div>" + "<div><b>*</b> "
						+ "Under ‘View Existing’, registered active records of ‘Users’ should be displayed if any.",
				"view existing hyperlink is clicked." + "</div>" + "<div><b>*</b> "
						+ "Under ‘View Existing’, registered active records of ‘Users’ is displayed if any.",
				"view existing hyperlink");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		waitForElementVisibile(pageHeading_DepartmentUser_MappingViewExisting);
		highLightElement(driver, pageHeading_DepartmentUser_MappingViewExisting,
				pageHeading_DepartmentUser_MappingViewExisting.getText(), test);
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_UserName, "'User Name' option", "'User Name' option should be clicked.", "'User Name' option",
				"User Name");
		sendKeys(txtBoxMainDocType, "Enter with valid 'User Name'", testData.get("userNameViewExisting") + "%",
				"should be enter with valid 'User Name'", "valid <b>'User Name'</b>", "User Name");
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
		highLightElement(driver, displayedRecord_1, displayedRecord_1.getText(), test);

		// ---Select By Dropdown advance search button Initiated_Between----------------

//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);
		TimeUtil.shortWait();

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_UserID, "'User ID' option", "'User ID' option should be clicked.", "'User ID' option",
				"User ID");
		sendKeys(txtBoxDescription, "Enter with valid 'User ID'", testData.get("userIDViewExisting") + "%",
				"should be enter with valid 'User ID'", "valid <b>'User ID'</b>", "User ID");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		// ----------------
		TimeUtil.shortWait();
		highlightDisplayedElementsInRow();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, headingSpecificUserDepartment, headingSpecificUserDepartment.getText(), test);
		highLightElement(driver, subHeadingSpecificUserDepartment, subHeadingSpecificUserDepartment.getText(), test);

		highLightElement(driver, label_UserNameSpecficDepartment, label_UserNameSpecficDepartment.getText(), test);
		highLightElement(driver, value_UserNameSpecficDepartment, value_UserNameSpecficDepartment.getText(), test);

		highLightElement(driver, label_UserIDSpecficDepartment, label_UserIDSpecficDepartment.getText(), test);
		highLightElement(driver, value_UserIDSpecficDepartment, value_UserIDSpecficDepartment.getText(), test);

		highLightElement(driver, label_MainDepartment_SpecficDepartment,
				label_MainDepartment_SpecficDepartment.getText(), test);
		highLightElement(driver, value_MainDepartment_SpecficDepartment,
				value_MainDepartment_SpecficDepartment.getText(), test);

		highLightElement(driver, label_SelectedDepartmentList_SpecficDepartment,
				label_SelectedDepartmentList_SpecficDepartment.getText(), test);
		highLightElement(driver, value_SelectedDepartmentList_SpecficDepartment,
				value_SelectedDepartmentList_SpecficDepartment.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, backButtonSpecificDepartmetWindow, "back Button Specific Departmet Window", test);

		click3(backButtonSpecificDepartmetWindow, "back button", "back button should be clicked.", "back button",
				"back button");
		TimeUtil.shortWait();
		click3(closeButtonViewExisting, "close button for view existing window",
				"close button for view existing window should be clicked.", "close button for view existing window",
				"close button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// --------------------------------------------------------------------------------------------------------------------------
		TimeUtil.shortWait();
		scrollToViewElement(labelPageHeading);
		waitForElementVisibile(labelPageHeading);
		highLightElement(driver, labelPageHeading, labelPageHeading.getText(), test);
		waitForElementVisibile(labelPage_SubHeading);
		highLightElement(driver, labelPage_SubHeading, labelPage_SubHeading.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, labelUserName, labelUserName.getText(), test);
		highLightElement(driver, inputField_UserName, inputField_UserName.getText(), test);

		highLightElement(driver, labelUserID, labelUserID.getText(), test);
		highLightElement(driver, inputField_UserID, inputField_UserID.getText(), test);

		highLightElement(driver, label_AvailableDepartments, label_AvailableDepartments.getText(), test);
		sendKeys(inputField_AvaialableDepartment,
				"Enter valid ‘Departments’ in ‘Search’ box present under ‘Available Departments’.",
				testData.get("availableDepartment"), "should be enter with valid Enter valid ‘Departments'",
				"valid <b>'Departments'</b>", "Departments");

//		sendText(inputField_AvaialableDepartment, availableDepartment, availableDepartment);
//		click(dd_Select_AvailableDepartments, dd_Select_AvailableDepartments.getText());
		click3(dd_Select_AvailableDepartments, "selected ‘Department' option",
				"selected ‘Department’ should be displayed for field.", "selected ‘Department’ is displayed for field.",
				"selected ‘Department’");
		TimeUtil.shortWait();
		highLightElement(driver, label_SelectedDepartmentList, "label Selected Department List", test);
		TimeUtil.shortWait();
		highLightElement(driver, button_Left_rightAll, "Button Left rightAll", test);
		highLightElement(driver, button_Left_rightSelected_One, "click button Left to right Selected One", test);
		highLightElement(driver, button_Left_leftSelected_One, "click button   right to Left Selected One", test);
		highLightElement(driver, button_Left_leftAll, "click button Button Left rightAll", test);
		click3(button_Left_rightSelected_One, "arrow button for selected Departments",
				"arrow button for selected 'Departments' should be clicked.", "arrow button for selected 'Departments'",
				"arrow button");
		TimeUtil.shortWait();
		click3(btnSubmitEsignDown_, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
//		click(btnSubmitEsignDown_, btnSubmitEsignDown_.getText());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));// epiqpwd
		TimeUtil.shortWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// -------------------------------------------------------------------------------------------

	}

	/*
	 * This method is for Department User Mapping Modification flow with Audit
	 * trails
	 */

	public void departmentUserMappingRegistrationModificationAuditTrails(HashMap<String, String> testData) {
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		click3(documentManagerMasters, CommonStrings.Masters_DSC.getValue(), CommonStrings.Masters_AC.getValue(),
				CommonStrings.Masters_AR.getValue(), CommonStrings.Masters_DSC.getValue());
		TimeUtil.shortWait();
		click3(menuDepartment_userMapping_Modify, "Department - User Group Mapping’ menu.",
				"Department - User Group Mapping Modification’ menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Department- User Mapping Modification’ list screen should be displayed." + "</div>"
						+ "<div><b>*</b> " + "The screen should also contain list of all active ‘Users’.",
				"Department - User Group Mapping Modification’ menu is clicked." + "</div>" + "<div><b>*</b> "
						+ "•	‘Department- User Mapping Modification’ list screen is displayed." + "</div>"
						+ "<div><b>*</b> " + "The screen contains list of all active ‘Users’.",
				"Department - User Group Mapping(Modification)");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, pageHeading_DepartmentUser_MappingViewExisting,
				pageHeading_DepartmentUser_MappingViewExisting.getText(), test);
		TimeUtil.shortWait();
		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendTextWithOutClear(globalSearch_Area, userID, userID);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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
		TimeUtil.shortWait();// ----------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_UserName, "'User Name' option", "'User Name' option should be clicked.", "'User Name' option",
				"User Name");
		sendKeys(txtBoxMainDocType, "Enter with valid 'User Name'", userName, "should be enter with valid 'User Name'",
				"valid <b>'User Name'</b>", "User Name");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());

		// Initiated_Between-----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);
		TimeUtil.shortWait();

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_UserID, "'User ID' option", "'User ID' option should be clicked.", "'User ID' option",
				"User ID");
		sendKeys(txtBoxDescription, "Enter with valid 'User ID'", userID + "%", "should be enter with valid 'User ID'",
				"valid <b>'User ID'</b>", "User ID");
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
		highlightDisplayedElementsInRow();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());// ------------------------------------------------------------------------------------
		TimeUtil.shortWait();
		scrollToViewElement(labelPageHeading);
		waitForElementVisibile(labelPageHeading);
		highLightElement(driver, labelPageHeading, labelPageHeading.getText(), test);
		waitForElementVisibile(labelPage_SubHeading);
		highLightElement(driver, labelPage_SubHeading, labelPage_SubHeading.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, labelUserName, labelUserName.getText(), test);
		highLightElement(driver, inputField_UserName, inputField_UserName.getText(), test);

		highLightElement(driver, labelUserID, labelUserID.getText(), test);
		highLightElement(driver, inputField_UserID, inputField_UserID.getText(), test);

//		highLightElement(driver, label_SelectMainDepartment, label_SelectMainDepartment.getText(), test);
//		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
//				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
//		// -----------------------------------------------
//
////		click(searchBox, searchBox.getText());
//		sendKeys(searchBox, "Enter valid ‘Department’ in Search box present for 'Select Main Department’.",
//				initDepartmentName,
//				"should be enter with valid Enter ‘main department'" + "</div>" + "<div><b>*</b> "
//						+ "All active ‘Departments’ should be listed for selection.",
//				"valid <b>'Main Department'</b>" + "</div>" + "<div><b>*</b> "
//						+ "All active ‘Departments’ is listed for selection.",
//				"Main Department");

//		sendText(searchBox, initDepartmentName, initDepartmentName);// send main department available
//		click3(dd_Select_AvialableMainDepartments, "selected ‘Department'" + "",
//				"selected ‘Department’ should be displayed for field.", "selected ‘Department’ is displayed for field.",
//				"selected ‘Department’");
////		click(dd_Select_AvialableMainDepartments, dd_Select_AvialableMainDepartments.getText());
//		highLightElement(driver, note_forDepartment_inRed, note_forDepartment_inRed.getText(), test);// binding field
		// note
		highLightElement(driver, label_AvailableDepartments, label_AvailableDepartments.getText(), test);
		sendKeys(inputField_AvaialableDepartment,
				"Enter valid ‘Departments’ in ‘Search’ box present under ‘Available Departments’.",
				testData.get("availableDepartment"), "should be enter with valid Enter valid ‘Departments'",
				"valid <b>'Departments'</b>", "Departments");
		click3(dd_Select_AvailableDepartments, "selected ‘Department' option",
				"selected ‘Department’ should be displayed for field.", "selected ‘Department’ is displayed for field.",
				"selected ‘Department’");
		TimeUtil.shortWait();
		highLightElement(driver, label_SelectedDepartmentList, "label Selected Department List", test);
		TimeUtil.shortWait();
		highLightElement(driver, button_Left_rightAll, "Button Left rightAll", test);
		highLightElement(driver, button_Left_rightSelected_One, "click button Left to right Selected One", test);
		highLightElement(driver, button_Left_leftSelected_One, "click button   right to Left Selected One", test);
		highLightElement(driver, button_Left_leftAll, "click button Button Left rightAll", test);
		click3(button_Left_rightSelected_One, "arrow button for selected Departments",
				"arrow button for selected 'Departments' should be clicked.", "arrow button for selected 'Departments'",
				"arrow button");
		TimeUtil.shortWait();
		highLightElement(driver, labelRemakrs_Reasons_DeptUserModification,
				labelRemakrs_Reasons_DeptUserModification.getText(), test);
		sendKeys(textArea_Remakrs_Reasons_DeptUserModification, "Enter ‘remarks’ in box present.", initDepartmentName,
				"should be enter with ‘remarks'", "<b>'remarks'</b>", "remarks");
		sendText(textArea_Remakrs_Reasons_DeptUserModification, testData.get("userModificationRemarks"),
				testData.get("userModificationRemarks"));
		click3(btnSubmitEsignDown_, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));// epiqpwd
		TimeUtil.shortWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);

		// Audit trails for new User-mapping modification-------------------------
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
		click3(subMenuAuditTrailsDepartmentUserMapping, "Department- User Mapping menu",
				"Department- User Mapping menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Department- User Mapping Audit Trails’ screen should be displayed.",
				"Department- User Mapping menu is clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Department- User Mapping Audit Trails’ screen is displayed.",
				"Department- User Mapping Audit Trails");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
		highLightElement(driver, lbl_AuditTrailsDocumentStageHeading, "lbl_AuditTrailsDocumentStageHeading", test);
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(), userID,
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
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(), userID,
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

		// -------------------------

		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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
		TimeUtil.shortWait();// ----------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_UserName, "'User Name' option", "'User Name' option should be clicked.", "'User Name' option",
				"User Name");
		sendKeys(txtBoxMainDocType, "Enter with valid 'User Name'", "%" + userName,
				"should be enter with valid 'User Name'", "valid <b>'User Name'</b>", "User Name");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// Initiated_Between-----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);
		TimeUtil.shortWait();

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_UserID, "'User ID' option", "'User ID' option should be clicked.", "'User ID' option",
				"User ID");
		sendKeys(txtBoxDescription, "Enter with valid 'User ID'", userID + "%", "should be enter with valid 'User ID'",
				"valid <b>'User ID'</b>", "User ID");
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
		highlightDisplayedElementsInRow();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);
		highLightElement(driver, headingTrasactionsAuditTrails, headingTrasactionsAuditTrails.getText(), test);
		TimeUtil.shortWait();
		click3(modification_Revision, "modification revision transaction",
				"modification revision transaction should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Transactions' screen should be displayed",
				"modification revision is clicked." + "</div>" + "<div><b>*</b> "
						+ "'Transactions' screen is displayed",
				"Transactions");

		// -----------------------------------------------------------
		// Find all elements matching the dynamic XPath
//        List<WebElement> elements = driver.findElements(By.xpath("//div[@id='AuditEventModal']/ancestor::form/descendant::div[5]/child::div/child::div/child::div["
//        		 "+ j + "]"))];

//		// Check if there are any matching elements
//		if (!elements.isEmpty()) {
//			// Click on the last element in the list (which will be the last dynamic
//			// element)
//			WebElement lastElement = elements.get(elements.size() - 1);
//			lastElement.click();
//		}
		// -----------------------------------------------------------

//		int i = 0;
//		int maxNumber = 0;
//		int temp = 0;
//
//		for (int j = 1; j <= 999; j++) {
//			// for (int k = 1; k <= 999; k++) {
//
//			WebElement ele1 = driver.findElement(By.xpath(
//					"//div[@id='AuditEventModal']/ancestor::form/descendant::div[5]/child::div/child::div/child::div["
//							+ j + "]"));
//			System.out.println(ele1);
//			if (ele1.isDisplayed()) {
//				scrollToViewElement(ele1);
//				highLightElement(driver, ele1, ele1.getText(), test);
//			}
//			// j++;
//			else if (!ele1.isDisplayed()) {
//			}
//
//			int data = j - 1;
//			System.out.println(data);
//
//			if (data == 29) {
//
//				WebElement modificationTxn = driver.findElement(By.xpath(
//						"//div[@id='AuditEventModal']/ancestor::form/descendant::div[5]/child::div/child::div/child::div["
//								+ data + "]/child::div"));
//				modificationTxn.click();
//
//			}
//		}

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		scrollToViewElement(buttonProceed_TrasactionsAuditTrails);
		click3(buttonProceed_TrasactionsAuditTrails, "modification revision",
				"modification revision should be clicked." + "</div>" + "<div><b>*</b> "
						+ "'Department - User Mapping-Audit Trails' screen should be displayed",
				"modification revision is clicked." + "</div>" + "<div><b>*</b> "
						+ "'Department - User Mapping-Audit Trails' screen is displayed",
				"Department - User Mapping-Audit Trails");

		// Change to ChildFrame.
//		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lblAuditTrailsHeading, "lblAuditTrailsHeading", test);
		highLightElement(driver, lblAuditTrailsSubHeading, "lblAuditTrailsSubHeading", test);
		TimeUtil.shortWait();


		highLightElement(driver, value_UserNameAT, value_UserNameAT.getText(), test);

//		highLightElement(driver, label_UserIDAuditTrails, label_UserIDAuditTrails.getText(), test);
		verifyCaptionContains(value_UserIDAuditTrails, userID, userID);

//		highLightElement(driver, label_MainDepartmentAT, label_MainDepartmentAT.getText(), test);
		verifyCaptionContains(value_MainDepartmentAT, testData.get("mainDocumentAT"), testData.get("mainDocumentAT"));

//		highLightElement(driver, label_SelectedDepartmentListAT, label_SelectedDepartmentListAT.getText(), test);
		highLightElement(driver, value_SelectedDepartmentListAT, value_SelectedDepartmentListAT.getText(), test);

		highLightElement(driver, lbl_FinalStatus_1, lbl_FinalStatus_1.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, lbl_Events_1.getText(), test);

		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
				val_Initiated_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());

	}

	/*
	 * This method is for Department User group Mapping flow with Audit trails
	 */

	public void departmentUserGroupMappingWithAuditTrails(HashMap<String, String> testData) {
//		String uniqueCodeDeptViewExisting,
//		String descriptionDeptViewExisting, String inputUserFromUserList, 
//		String userGroupDescription,
//		String deptUniqueCodeImport, String deptNameImport
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		click3(documentManagerMasters, CommonStrings.Masters_DSC.getValue(), CommonStrings.Masters_AC.getValue(),
				CommonStrings.Masters_AR.getValue(), CommonStrings.Masters_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(menuDepartment_userGroupMapping, "Department - User Group Mapping’ menu",
				"Department - User Group Mapping’ menu should be clicked.</div>" + "<div><b>*</b> "
						+ "‘Department List’ screen should be displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen should contain a list of all the active ‘Departments’.",
				"Department - User Group Mapping’ menu is clicked.</div>" + "<div><b>*</b> "
						+ "‘Department List’ screen is displayed." + "</div>" + "<div><b>*</b> "
						+ "The screen contains a list of all the active ‘Departments’.",
				"Department - User Group Mapping’ menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, pageHeading_DepartmentUser_GroupMappingViewExisting,
				pageHeading_DepartmentUser_GroupMappingViewExisting.getText(), test);

		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					testData.get("departmentName").trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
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
					testData.get("departmentName").trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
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

		// -------------------------------------------------------------
//		TimeUtil.shortWait();
//		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				CommonStrings.ClientSearchIcon_DSC.getValue());
//		TimeUtil.shortWait();
//		sendTextWithoutHighlight(globalSearch_Area, testData.get("departmentName").trim(),
//				testData.get("departmentName").trim());
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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
		TimeUtil.shortWait();// ----------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", testData.get("departmentCode").trim(),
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

		highlightDisplayedElementsInRow();
		highLightElement(driver, displayedRecord_1, "Input Text Page Number", test);
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_DepartmentName, "'Department Name' option", "'Department Name' option should be clicked.",
				"'Department Name' option", "Department Name");
		sendKeys(txtBoxDescription, "search with valid 'department Name'", testData.get("departmentName").trim(),
				"should be enter with valid 'department Name'", "valid <b>'department Name'</b>", "department Name");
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
		highlightDisplayedElementsInRow();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC
				.getValue() + "</div>" + "<div><b>*</b> "
				+ "‘Department - User Group MappingRegistration Initiation’ screen should be displayed with ‘Unique Code’, ‘Description’, ‘Import From Existing Department – Group User Mapping’ Add Item.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "‘Department - User Group Mapping Registration Initiation’ screen is displayed with ‘Unique Code’, ‘Description’, ‘Import From Existing Department – Group User Mapping’ Add Item.",
				CommonStrings.SelectedRecord_DSC.getValue());
		// View existing flow for department userGroup mapping----
		TimeUtil.mediumWait();
		scrollToViewElement(hyperlink_ViewExisting_DepartmentUserGroupMapping);
		click3(hyperlink_ViewExisting_DepartmentUserGroupMapping, "view existing hyperlink",
				"view existing hyperlink should be clicked." + "</div>" + "<div><b>*</b> "
						+ "Under ‘View Existing’, registered active records of ‘Department’ should be displayed if any.",
				"view existing hyperlink is clicked." + "</div>" + "<div><b>*</b> "
						+ "Under ‘View Existing’, registered active records of ‘Department’ is displayed if any.",
				"view existing hyperlink");

		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		waitForElementVisibile(heading_DepartmentUser_GroupMappingViewExisting);
		highLightElement(driver, heading_DepartmentUser_GroupMappingViewExisting,
				heading_DepartmentUser_GroupMappingViewExisting.getText(), test);
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", testData.get("uniqueCodeDeptViewExisting"),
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

		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, displayedRecord_1.getText(), test);
		// ---Select By Dropdown advance search button Initiated_Between----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Description, "'Description' option", "'Description' option should be clicked.",
				"Description' option", "Description");
		sendKeys(txtBoxDescription, "enter with valid 'Description'", testData.get("descriptionDeptViewExisting"),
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

		highlightDisplayedElementsInRow();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, headingSpecificUserDepartmentGroup, headingSpecificUserDepartmentGroup.getText(),
				test);
		highLightElement(driver, subHeadingSpecificUserDepartment, subHeadingSpecificUserDepartment.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, label_UniqueCodeSpecficUserGroup, label_UniqueCodeSpecficUserGroup.getText(), test);
		highLightElement(driver, value_UniqueCodeSpecficUserGroup, value_UniqueCodeSpecficUserGroup.getText(), test);

		highLightElement(driver, label_DescriptionSpecficUserGroup, label_DescriptionSpecficUserGroup.getText(), test);
		highLightElement(driver, value_DescriptionSpecficUserGroup, value_DescriptionSpecficUserGroup.getText(), test);

		TimeUtil.shortWait();
		highLightElement(driver, backButtonSpecificDepartmetWindow, "back Button Specific Departmet Window", test);
		click3(backButtonSpecificDepartmetWindow, "back button", "back button should be clicked.", "back button",
				"back button");
		TimeUtil.shortWait();
		click3(closeButtonViewExisting, "close button for view existing window",
				"close button for view existing window should be clicked.", "close button for view existing window",
				"close button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// ------------------------------------------------------------------------------------------
		TimeUtil.shortWait();
		scrollToViewElement(labelPageHeading);
		waitForElementVisibile(labelPageHeading);
		highLightElement(driver, labelPageHeading, labelPageHeading.getText(), test);
		waitForElementVisibile(labelPage_SubHeading);
		highLightElement(driver, labelPage_SubHeading, labelPage_SubHeading.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, label_UniqueCode, label_UniqueCode.getText(), test);
		highLightElement(driver, value_UniqueCode, value_UniqueCode.getText(), test);

		highLightElement(driver, label_Description, label_Description.getText(), test);
		sendText(inputField_Description, testData.get("userGroupDescription"), testData.get("userGroupDescription"));
		// Import existing department flow---------------------
//		highLightElement(driver, label_ImportFromExisting_DepartmentGroupUserMapping,
//				label_ImportFromExisting_DepartmentGroupUserMapping.getText(), test);
		TimeUtil.shortWait();
		click3(button_ImportExistingUserGroup, "‘Add Item’ near ‘Import From Existing Department-Group User Mapping’",
				"‘Add Item’ near ‘Import From Existing Department-Group User Mapping’ button should be clicked"
						+ "</div>" + "<div><b>*</b> " + "‘Department List’ window should be displayed.",
				"‘Add Item’ near ‘Import From Existing Department-Group User Mapping’ button is clicked" + "</div>"
						+ "<div><b>*</b> " + "‘Department List’ window is displayed.",
				"Add item");
		TimeUtil.shortWait();
		highLightElement(driver, label_DepartmentList_subWindow, label_DepartmentList_subWindow.getText(), test);

		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
		TimeUtil.shortWait();// ----------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Unique_Code, "'Unique code' option", "'Unique code' option should be clicked.",
				"Unique code' option", "Unique code");
//		click(searchArea, searchArea.getText());s
//		click(ddSelect_Unique_Code, "Select from drop Down Unique code");
		sendKeys(inputFieldImportDept, "enter with valid 'Unique code'", "%" + testData.get("deptUniqueCodeImport"),
				"should be enter with valid 'Unique code'", "valid <b>'Unique code'</b>", "Unique code");
//		sendText(inputFieldImportDept, "%" + deptUniqueCodeImport, deptUniqueCodeImport);// Unique Code
		click3(buttonApply_, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
//		click(buttonApply_, buttonApply_.getText());
		TimeUtil.shortWait();
//		highlightDisplayedElementsInRow();
		highLightElement(driver, displayedRecord_1, displayedRecord_1.getText(), test);
		TimeUtil.shortWait();

		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_DepartmentName, "'Department Name' option", "'Department Name' option should be clicked.",
				"Department Name' option", "Department Name");
		sendKeys(inputFieldImportDept, "enter with valid 'Department Name'", testData.get("deptNameImport"),
				"should be enter with valid 'Department Name'", "valid <b>'Department Name'</b>", "Department Name");
		click3(buttonApply_, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());

		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, displayedRecord_1.getText(), test);
		TimeUtil.shortWait();
		click3(radioButtonSelectedDept, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		click3(addButtonDepartment, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + "should be clicked", CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue());
		TimeUtil.shortWait();
		click3(buttonRemoveImportDeptUserGroup, "remove button", "Remove button should be clicked",
				"Remove button is clicked", "remove button");
		TimeUtil.shortWait();

		// ---------------------------------------
//		highLightElement(driver, heading_UserList, heading_UserList.getText(), test);
		highLightElement(driver, label_userID, label_userID.getText(), test);
		sendKeys(inputField, "enter with valid 'Users'", testData.get("inputUserFromUserList"),
				"should be enter with valid 'Users'", "valid <b>'Users'</b>", "Users");
		TimeUtil.mediumWait();
		highLightElement(driver, label_SelectedUsers_1, label_SelectedUsers_1.getText(), test);
//		click(radioButton_1, radioButton_1.getText());
		TimeUtil.shortWait();
		click3(radioButton_1, "selected users", "selected users should be clicked", "selected users is clicked",
				"selected users");

//		highLightElement(driver, label_SelectedUsers_2, label_SelectedUsers_2.getText(), test);
//		click(radioButton_2, radioButton_2.getText());
//
//		highLightElement(driver, label_SelectedUsers_3, label_SelectedUsers_3.getText(), test);
//		click(radioButton_3, radioButton_3.getText());
//		scrollToViewElement(label_SelectedUsers_4);
//		TimeUtil.shortWait();
//		highLightElement(driver, label_SelectedUsers_4, label_SelectedUsers_4.getText(), test);
//		click3(radioButton_4, "selected users", "selected users should be clicked", "selected users is clicked",
//				"selected users");
//
//		highLightElement(driver, label_SelectedUsers_5, label_SelectedUsers_5.getText(), test);
//		click3(radioButton_5, "selected users", "selected users should be clicked", "selected users is clicked",
//				"selected users");
		scrollToViewElement(label_Remarks_Reasons);
		TimeUtil.shortWait();
//		highLightElement(driver, label_Remarks_Reasons, label_Remarks_Reasons.getText(), test);
		sendKeys(inputFieldArea, "enter with valid 'Description'", testData.get("userGroupDescription"),
				"should be enter with valid 'Description'", "valid <b>'Description'</b>", "Description");
//		sendText(inputFieldArea, userGroupDescription, departmentName);

//		TimeUtil.shortWait();
//		click3(hyperlinksAddButton_RemarksReasons, "'Add' hyperlink", "'Add' hyperlink should be clicked",
//				"'Add' hyperlink is clicked", "'Add' hyperlink");
//		TimeUtil.shortWait();
//		highLightElement(driver, headingReamarks_Reasons, headingReamarks_Reasons.getText(), test);
//		click3(reamrksReason_SerachIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				CommonStrings.ClientSearchIcon_DSC.getValue());
//
////		click(reamrksReason_SerachIcon, "Reamrks Reason Global Serach Icon");
//		click3(reamrksReason_SerachFieldArea, CommonStrings.ClientSearchInputField_DSC.getValue(),
//				CommonStrings.ClientSearchInputField_AC.getValue(), CommonStrings.ClientSearchInputField_AR.getValue(),
//				CommonStrings.ClientSearchInputField_DSC.getValue());
//		sendKeys(reamrksReason_SerachFieldArea, "Enter with valid 'standard remarks'.", Constants.APPROVE_ACTION_LBL,
//				"should be enter with valid standard remarks.", "<b>standard remarks</b>", "standard remarks");
//		highLightElement(driver, label_Approved, label_Approved.getText(), test);
//		click3(radioButton_Approved, CommonStrings.SelectedRecord_DSC.getValue(),
//				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
//				CommonStrings.SelectedRecord_DSC.getValue());
//		TimeUtil.shortWait();
//		highLightElement(driver, cancel_ButtonReamarks_Reasons, cancel_ButtonReamarks_Reasons.getText(), test);
//		TimeUtil.shortWait();
//		click3(addButtonRemarks_Reasons, CommonStrings.Addbutton_Str.getValue(),
//				CommonStrings.Addbutton_Str.getValue() + " should be clicked",
//				CommonStrings.Addbutton_Str.getValue() + " is clicked", CommonStrings.Addbutton_Str.getValue());

		TimeUtil.shortWait();
		click3(hyperlinksAddButton_RemarksReasons, "'Add' hyperlink", "'Add' hyperlink should be clicked",
				"'Add' hyperlink is clicked", "'Add' hyperlink");
		TimeUtil.shortWait();
		highLightElement(driver, headingReamarks_Reasons, headingReamarks_Reasons.getText(), test);
		click3(reamrksReason_SerachIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());

//		click(reamrksReason_SerachIcon, "Reamrks Reason Global Serach Icon");
		click3(reamrksReason_SerachFieldArea, CommonStrings.ClientSearchInputField_DSC.getValue(),
				CommonStrings.ClientSearchInputField_AC.getValue(), CommonStrings.ClientSearchInputField_AR.getValue(),
				CommonStrings.ClientSearchInputField_DSC.getValue());
		TimeUtil.shortWait();
		sendTextWithOutClear(reamrksReason_SerachFieldArea, Constants.APPROVE_ACTION_LBL,
				Constants.APPROVE_ACTION_LBL);
//		sendKeys(reamrksReason_SerachFieldArea, "Enter with valid 'standard remarks'.", Constants.APPROVE_ACTION_LBL,
//				"should be enter with valid standard remarks.", "<b>standard remarks</b>", "standard remarks");
		highLightElement(driver, label_Approved, label_Approved.getText(), test);
		click3(radioButton_Approved, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, cancel_ButtonReamarks_Reasons, cancel_ButtonReamarks_Reasons.getText(), test);
		TimeUtil.shortWait();
		click3(addButtonRemarks_Reasons, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + " should be clicked",
				CommonStrings.Addbutton_Str.getValue() + " is clicked", CommonStrings.Addbutton_Str.getValue());
		TimeUtil.shortWait();
		scrollToViewElement(btnSubmitEsignDown);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
//		click(btnSubmitEsignDown, btnSubmitEsignDown.getText());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));// epiqpwd
		TimeUtil.shortWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		// Audit trails flow for Department-User Group Mapping---------------

		switchToDefaultContent(driver);
		TimeUtil.shortWait();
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
		click3(subMenuAuditTrailsDepartmentUser_GroupMapping, "'Department - User Group Mapping' menu",
				"'Department - User Group Mapping' menu should be clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Department -User Group Mapping Audit Trails’ screen should be displayed",
				"'Department - User Group Mapping' menu is clicked." + "</div>" + "<div><b>*</b> "
						+ "‘Department -User Group Mapping Audit Trails’ screen  is displayed",
				"Department -User Group Mapping Audit Trails");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
		highLightElement(driver, lbl_AuditTrailsDocumentStageHeading, "lbl_AuditTrailsDocumentStageHeading", test);
		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					testData.get("departmentName").trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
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
					testData.get("departmentName").trim(), CommonStrings.ClientSearchInputField_AC.getValue(),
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

		// --------------------
//		sendTextWithoutHighlight(globalSearch_Area, initDepartmentName.trim(), initDepartmentName);
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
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
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Description, "'Description' option", "'Description' option should be clicked.",
				"Description' option", "Description");
		sendKeys(txtBoxDescription, "enter with valid 'Description'", "%" + testData.get("userGroupDescription"),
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

		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, displayedRecord_1.getText(), test);

		// ---Select By Dropdown advance search button Initiated_Between----------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);

		TimeUtil.shortWait();// ----------------------------
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", testData.get("departmentCode"),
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
		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(), CommonStrings.SelectedRecord_AC
				.getValue() + "</div>" + "<div><b>*</b> "
				+ "‘Department -Group User Mapping - Audit Trails’ screen should be displayed. " + "</div>"
				+ "<div><b>*</b> "
				+ "Selected users ‘New Value’ check box should be in checked and in red color under modification row.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "<div><b>*</b> "
						+ "‘Department -Group User Mapping - Audit Trails’ screen is displayed. " + "</div>"
						+ "<div><b>*</b> "
						+ "Selected users ‘New Value’ check box is in checked and in red color under modification row.",
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, headingSpecificUserDepartmentGroup, headingSpecificUserDepartmentGroup.getText(),
				test);
		highLightElement(driver, subHeadingSpecificUserDepartment, subHeadingSpecificUserDepartment.getText(), test);

		highLightElement(driver, label_UniqueCodeSpecficUserGroup, label_UniqueCodeSpecficUserGroup.getText(), test);
		verifyCaptionContains(value_UniqueCodeSpecficUserGroup, testData.get("departmentCode"),
				testData.get("departmentCode"));

		highLightElement(driver, label_DescriptionSpecficUserGroup, label_DescriptionSpecficUserGroup.getText(), test);
		verifyCaptionContains(value_DescriptionSpecficUserGroup, testData.get("userGroupDescription"),
				testData.get("userGroupDescription"));

		TimeUtil.shortWait();
		scrollToViewElement(lbl_FinalStatus_1);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_FinalStatus_1, lbl_FinalStatus_1.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, lbl_Events_1.getText(), test);

		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
				val_Initiated_Remarks_1);

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());

	}

}
