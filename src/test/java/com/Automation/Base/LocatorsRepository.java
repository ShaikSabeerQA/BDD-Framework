package com.Automation.Base;

/*
 * Class Description-- in this class having all the common Docs-IQ (DMS) Modules
 * and some common Web Element which are required frequently
 */
public class LocatorsRepository {

	// company
	public static final String company = "//input[@id='company']";
	public static final String userID = "//input[@id='username']";
	public static final String userPWD = "//input[@id='password']";
	public static final String login = "//button[@id='btnSubmit']";
	public static final String docsIQIcon = "//a[@class='caliber-product-dms product-icon1']";// docs-iq icon
	public static final String documentManagerMenu = "//ul[@id='DMS_Document Manager']/preceding-sibling::a[text()='Document Manager']";
	public static final String masterMenu = "//ul[@id='DMS_Document Manager_Masters']/preceding-sibling::a";
	public static final String transactionsMenu = "//ul[@id='DMS_Document Manager_Transactions']/preceding-sibling::a";
	public static final String department = "DMS_Document Manager_Masters_MENU0135";
	public static final String docPreparationRequest = "DMS_Document Manager_Transactions_MENU0001";
	public static final String advancedSearch = "select2-SearchType-container";
	public static final String searchBy = "//span[@class='select2-selection__arrow']";
	public static final String searchfield = "//input[@class='select2-search__field']";
	public static final String searchfieldoption = "//ul[@id='select2-SearchType-results']/li[1]";
	public static final String applyBtn = "//button[@id='displayBtn']";
	public static final String displayRecord = "//table[@id='ListTab']/tbody/tr[1]/td[1]";
	public static final String submit = "btnConfirm";
	public static final String auditTrails = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a[text()='Audit Trails']";
	public static final String usernametxt = "//input[@id='txtUserIdVis']";
	public static final String passwordtxt = "//input[@id='txtPasswordVis']";
	public static final String loginbtn = "//button[@id='LoginBtn']";
	public static final String Yesbtn = "//button[@class='caliber-button-primary']";
	public static final String configurationMenu = "//span[text()='Configuration']";
	public static final String submitButton = "//div[@class='sub-page-layout-footer-actions']/button[1]";
	public static final String labelEsignUserName = "//input[@id='UserESignUName']";
	public static final String documentManagermenu = "//div[@class='arrow-left position-absolute']/following-sibling::a[text()='Document Manager']";
	public static final String transactionMenu = "//a[@class='sub-menu' and text()='Transactions']";
	public static final String selectingDoc = "//table[@id='ListTab']/tbody/tr[1]/td[1]";
	public static final String selectingSecondDoc = "//table[@id='ListTab']/tbody/tr[2]/td[1]";
	public static final String selectingThirdDoc = "//table[@id='ListTab']/tbody/tr[3]/td[1]";
	public static final String approvalStatus1 = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:']";
	public static final String approvalStatus2 = "//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Completed:']";
	public static final String btnClosePreview1 = "//div[@style='height:500px']/preceding-sibling::div/span";
	public static final String btnClosePreview2 = "//div[@style='height:520px']/preceding-sibling::div/span";
	public static final String errValuForRecordsPerPage = "//span[@id='PageSize-error']";// Value Must Be Between 1 And
	public static final String errValueForPageNo = "//span[@id='PageNo-error']";// Value Must Be Between 1 And 99999
	public static final String confirmationHeading = "//h1[@id='cfnMsg_Message' or  contains(text(),'Confirmation')]";
	public static final String Confirmationtext = "//span[@class='confirmation_text']";
	public static final String btnDonePopUp = "//a[@id='cfnMsg_Back' or contains(text(),'Done')]";
	public static final String btnAdvanceSearch = "//span[@class='Advanced Search' or @id='btnAdvSearch']";
	public static final String ddSelect_Top250Records = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Top 250 Records')]";
	public static final String ddSelect_Document_Unique_Code = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Document Unique Code')]";
	public static final String ddSelect_Doc_Unique_Code = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Doc. Unique Code')]";
	public static final String ddSelect_Unique_Code = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]";
	public static final String ddSelect_Name = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Name')]";
	public static final String ddSelect_DepartmentName = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Department Name')]";
	public static final String ddSelect_Title = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Title')]";
	public static final String ddSelect_Doc_Title = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Doc. Title')]";
	public static final String ddSelect_Document_Title = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Document Title')]";
	public static final String ddSelect_Initiated_Between = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Initiated Between')]";
	public static final String ddSelect_Prepration_requestInitiated_Btwn = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Preparation request initiated between')]";
	public static final String ddSelect_MainDocumentType = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Main Document Type')]";
	public static final String ddSelect_DocumentType = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Document Type')]";
	public static final String ddSelect_Description = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Description')]";
	public static final String btnCalendar_Icon = "//div[@class='input-group-btn calender-icon']";
	public static final String btnApply_Calendar_Date = "//button[@class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']";
	public static final String globalSearch_Area = "//div[@id='ListTab_filter']/child::label/child::input";
	public static final String btnSearchIcon = "//i[@class='ft-search']/parent::span";
	public static final String btnTotal_Records_Count = "//i[@class='total-records']/parent::span";
	public static final String btnCloseTotal_RecordsCount = "//button[@class='toast-close-button']";
	public static final String docsiqIcon = "//a[@class='caliber-product-dms product-icon1']";
	public static final String menuDocumentManager = "//a[text()='Document Manager'][1]";
	public static final String documentManagerMasters = "//ul[@id='DMS_Document Manager_Masters']//parent::li/child::a[text()='Masters']";
	public static final String DMTransactons = "//ul[@id='DMS_Document Manager']//a[text()='Transactions']";
	public static final String DM_ReInitiate = "//*[@id='DMS_Document Manager']/li/a[contains(text(),'Re-initiate')]";
	public static final String documentPreparationRequest = "//ul[@id='DMS_Document Manager_Transactions']/child::li[2]";
	public static final String subMenuPrintRequest = "//ul[@id='DMS_Document Manager_Transactions']/child::li[6]";
	public static final String subMenu_RePrintRequest = "//ul[@id='DMS_Document Manager_Transactions']/child::li[7]";
	public static final String associateDocumentChangeRequest = "//a[text()='Associated Document Change Request'][1]";
	public static final String workTransfer = "//a[@id='DMS_Document Manager_Transactions_MENU0142']";
	public static final String btnMytasks = "//ul[@id='DMS_Document Manager_Transactions']//a[@id='DMS_Document Manager_Transactions_MENU0041']";
	public static final String btnDocumentTasks = "//span[text()='Document Tasks']//parent::li";
	public static final String DMModify = "";
	public static final String DMapproval = "";
	public static final String DMauditTrails = "//*[@id=\\\"DMS_Document Manager\\\"]/li[8]/a";
	// Document Manager Reports
	public static final String documentManager_Reports = "//ul[@id='DMS_Document Manager_Reports']/parent::li/child::a[contains(text(),'Reports')]";
	public static final String menuReports_ViewLog = "//a[@id='DMS_Document Manager_Reports_MENU0098']";
//	// DMS Configuration
	public static final String configuration = "//ul[@id='DMS_Configuration']/parent::li/child::div/following-sibling::a";
	public static final String configuration_Initiate = "//ul[@id='DMS_Configuration_Initiate']/preceding-sibling::a";
	public static final String configuration_AudiTrails = "//parent::ul[@id='DMS_Configuration_Audit Trails']/parent::li/child::a[@class='sub-menu']";
	public static final String CFGstatusChange = "";
	public static final String CFGapproval = "";
	public static final String CFGre_Initiate = "";
	public static final String CFGtransfer = "";
	public static final String CFGauditTrails = "";
	// Audit Trails validation values------------------------------
	public static final String lblFinalStatus = "//h6[contains(text(),'Final Status :')]";
	public static final String lblEventsAuditTrails = "//span[contains(text(),'Events')]";
	public static final String lbl_ValNoOfApprovalRequird_1 = "//div[@class='approve-status']/child::span[1]";
	public static final String lblValNoOfApprovalCompleted_0 = "//div[@class='approve-status']/child::span[2]";
	public static final String lblValNoOfApprovalCompleted_1 = "//div[@class='approve-status']/child::span[2]";
	public static final String lblInitiated = "//p[text()='Initiated']";
	public static final String initiated_By = "//p[text()='Initiated']/following-sibling::p[1]";
	public static final String initiation_Date = "//p[text()='Initiated']/following-sibling::p[2]";
	public static final String lblinitiationRemarks = "//p[text()='Initiated']/following-sibling::span[contains(text(),'Remarks/Reason')]";
	public static final String initiationRemarks = "//p[text()='Initiated']/following-sibling::p[3]";
	public static final String lblReturned = "//p[text()='Returned']";
	public static final String returned_By = "//p[text()='Returned']/following-sibling::p[1]";
	public static final String returned_Date = "//p[text()='Returned']/following-sibling::p[2]";
	public static final String lblReturnedRemarks = "//p[text()='Returned']/following-sibling::span[contains(text(),'Remarks/Reason')]";
	public static final String returnedRemarks = "//p[text()='Returned']/following-sibling::p[3]";
	public static final String lblRe_Initiated = "//p[text()='Re-Initiated' and @id='status-message-1-2']";
	public static final String reinitiated_By = "//p[text()='Re-Initiated' and @id='status-message-1-2']/following-sibling::p[1]";
	public static final String reinitiated_Date = "//p[text()='Re-Initiated' and @id='status-message-1-2']/following-sibling::p[2]";
	public static final String lblRe_initiatedRemarks = "//p[text()='Re-Initiated' and @id='status-message-1-2']/following-sibling::span[contains(text(),'Remarks/Reason')]";
	public static final String reInitiatedRemarks = "//p[text()='Re-Initiated' and @id='status-message-1-2']/following-sibling::p[3]";
	public static final String lblApproved = "//p[text()='Approved']";
	public static final String approved_By = "//p[text()='Approved']/following-sibling::p[1]";
	public static final String approved_Date = "//p[text()='Approved']/following-sibling::p[2]";
	public static final String lblApprovedRemarks = "//p[text()='Approved']/following-sibling::span[contains(text(),'Remarks/Reason')]";
	public static final String approvedRemarks = "//p[text()='Approved']/following-sibling::p[3]";
	public static final String searchFilter = "//span[@id='btnAdvSearch']";
	public static final String searchByNew = "//span[@id='select2-SearchType-container' or @class='select2-selection__arrow']";
	public static final String commonGlobalSearch = "//i[@class='ft-search']";
	public static final String globalSearchTextEnter = "//div[@id='ListTab_filter']//input";
	public static final String displayedRecord = "//table[@id='ListTab']/tbody/tr[1]";
	public static final String searchFilterApplyBtn = "//button[@id='displayBtn' or type='submit']";
	public static final String recordsPerPageText = "//input[@id='PageSize']";
	public static final String initiatedBtwnCalenderIcon = "//span[@class='ft-calendar']";
	public static final String initiatedBtwnTodayDate = "//li[text()='Today']";
	public static final String initiatedBtwnYesterdayDate = "//li[text()='Yesterday']";
	public static final String initiatedBtwnlast7Days = "//li[text()='Last 7 Days']";
	public static final String initiatedBtwnlast30Days = "//li[text()='Last 30 Days']";
	public static final String initiatedBtwnthisMonth = "//li[text()='This Month']";
	public static final String initBtwnCalenderApplyBtn = "//div[@class='drp-buttons margin-bottom-20']/child::button[text()='Apply']";
	public static final String recordCount = "//span[@id='btnTtlRcrds']";
	public static final String recordCountClose = "//div[@class='toast toast-info']/button";
	public static final String searchByUniqueCodeDropdown = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]";
	public static final String searchByInitiatedBetweenDropdown = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Initiated Between')]";
	public static final String uniqueCodeLike = "//input[@id='UniqueCode']";
	public static final String btnClose_AuditTrails = "//div[@class='sub-page-layout-header-actions']/child::span";
	public static final String documentType_Menu = "//a[@id='DMS_Configuration_Initiate_MENU0112']";
	public static final String searchThisPageTxtBx = "//input[@placeholder='Search This Page']";
	public static final String radioButton = "//div[@class='table-responsive']/descendant::tbody/child::tr[1]/child::td/child::input";
	public static final String docprepReqstMenu = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Preparation Request']";
	public static final String icon_MDM = "//a[@class='caliber-product-mdm product-icon1']";
	public static final String menu_master_MDM = "(//a[text()='Master'])[1]";
	public static final String PDFTablGenerator_Registration = "//a[@id='DMS_Configuration_Initiate_MENU0130']";
	public static final String PDFTablGenerator_AuditTrails = "//a[@id='DMS_Configuration_Audit Trails_MENU0130']";
	public static final String PrintDriver_Inititate = "//a[@id='DMS_Configuration_Initiate_MENU0131']";
	public static final String PrintDriver_AuditTrails = "//a[@id='DMS_Configuration_Audit Trails_MENU0131']";
	public static final String Custom_HolidayCalendar = "//a[text()='Custom Holidays']";
	public static final String Standard_HolidayCalendar = "//a[text()='Standard Holidays']";
	public static final String Weekend_HolidayCalendar = "//a[text()='Weekend Holiday Calendar']";
	public static final String Custom_HolidayCalendar_Registration = "//a[@id='MDM_MASTMOD_MST_CAL_FRM_MN_03_REGMEN']";
	public static final String Standard_HolidayCalendar_Registration = "//a[@id='MDM_MASTMOD_MST_CAL_FRM_MN_02_REGMEN']";
	public static final String Weekend_HolidayCalendar_Registration = "//a[@id='MDM_MASTMOD_MST_CAL_FRM_MN_01_REGMEN']";
	public static final String Custom_HolidayCalendar_AuditTrails = "//a[@id='MDM_MASTMOD_MST_CAL_FRM_MN_03_AUDMEN']";
	public static final String Standard_HolidayCalendar_AuditTrails = "//a[@id='MDM_MASTMOD_MST_CAL_FRM_MN_02_AUDMEN']";
	public static final String Weekend_HolidayCalendar_AuditTrails = "//a[@id='MDM_MASTMOD_MST_CAL_FRM_MN_01_AUDMEN']";
	public static final String Elog_Configuration_Menu = "//a[contains(text(),'eLog Configuration')]";
	public static final String Elog_InitiateMenu = "//span[contains(text(),'Configuration')]/following::a[contains(text(),'eLog Configuration')]/following::a[contains(text(),'Initiate')][1]";
	public static final String auditTrailsInitByLabel = "//div[@id='CompareTRN']//div[@class='event-div']/table/tbody/tr[1]/td[1]";
	public static final String auditTrailsInitiatorByUser = "//div[@id='CompareTRN']//div[@class='event-div']/table/tbody/tr[1]/td[2]";
	public static final String auditTrailsInitiateDateTimeValue = "//div[@id='CompareTRN']//div[@class='event-div']/table/tbody/tr[1]/td[3]";
	public static final String auditTrailsInitiator_RemarksVal1 = "//div[@id='CompareTRN']//div[@class='event-div']/table/tbody/tr[1]/td[4]";
	public static final String auditTrailsApprovedByLabel = "//div[@id='CompareTRN']//div[@class='event-div']/table/tbody/tr[2]/td[1]";
	public static final String auditTrailsApproverByUser = "//div[@id='CompareTRN']//div[@class='event-div']/table/tbody/tr[2]/td[2]";
	public static final String auditTrailsApprovedDateTimeValue = "//div[@id='CompareTRN']//div[@class='event-div']/table/tbody/tr[2]/td[3]";
	public static final String auditTrailsApproved_RemarksVal1 = "//div[@id='CompareTRN']//div[@class='event-div']/table/tbody/tr[2]/td[4]";
	public static final String auditTrailsApprovalReqVal = "//div[@id='CompareTRN']//div[@class='approve-status']/span[1]/span[1]";// Required
	public static final String auditTrailsApprovalComVal = "//div[@id='CompareTRN']//div[@class='approve-status']/span[2]/span[1]";// Completed
	public static final String btn_CloseAuditTrail = "//span[@class='popup-close-button']";
	public static final String DMMasters = "";
	public static final String menuEformManager = "//div[@class = 'arrow-left position-absolute']/following-sibling::a[text()= 'E-Form Manager']";
	public static final String DMreports = "";
	public static final String menuConfiguration = "//body/div[2]/ul[1]/li[2]/ul[1]/li[3]/a[1]";
	public static final String CFGinitiate = "";
	public static final String CFGmodify = "";
	public static final String btnClose_Pop_upTotal_Records_Count = "//button[@class='toast-close-button']";

}
