package com.Automation.Pages.WorkTransferalongwithauditTrails_Testcase_320V;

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
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class WorkTransfer_Reg_APP_Audit_320V extends ActionEngine {

	public static String initMainDocUniqueCode = "";

	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;
	}

	Properties prop;
//		String a ;
	JavascriptExecutor js = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Transactions_MENU0142']")
	WebElement worktransferMenu;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement worktransferRegistrationInitiationlabel;

	@FindBy(xpath = "//label[@for='DMSWorkTransfer_TrnsferFromBaseId']")
	WebElement transferfromlabel;

	@FindBy(xpath = "//div[@id='DMSWorkTransfer_TrnsferFromCodeDiv']/following-sibling::button")
	WebElement transferfromaddbutton;

	@FindBy(xpath = "//span[text()='User List']/parent::span")
	WebElement userslistlabel;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrombtnAdvSearch")
	WebElement AdvancedSearchbutton;
	
	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement AdvancedSearchbuttonapp;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrombtnClientSearch")
	WebElement Searchbutton;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrom_CloseBtn")
	WebElement closebutton;

	@FindBy(xpath = "(//label[text()='User Name'])[1]")
	WebElement labelusername;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrom_FindTxt")
	WebElement usernametextbox;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement textboxclientsearch;

	@FindBy(xpath = "(//label[text()='Records Limit'])[1]")
	WebElement recordslimit;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrom_RecordLimit")
	WebElement recordslimittextbox;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrom_DisplayBtn")
	WebElement buttonApplyApp;
	
	@FindBy(id = "displayBtn")
	WebElement buttonApply;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th")
	WebElement lblUsername;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th")
	WebElement usernamelabel2;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td")
	WebElement usernamevalue;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td/child::input")
	WebElement usernamevalueradiobutton;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrom_cancelBtn")
	WebElement cancelbutton;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrom_selectBtn")
	WebElement addbutton;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th")
	WebElement transfertousernamelabel;

	@FindBy(xpath = "//label[@for='DMSWorkTransfer_TrnsferToBaseId']")
	WebElement transferTolabel;

	@FindBy(id = "btnModal_DMSWorkTransfer_TrnsferTo")
	WebElement transferToaddbutton;

	@FindBy(xpath = "(//span[text()='User List'])[2]/parent::span")
	WebElement transferToUserslistlabel;

	@FindBy(id = "DMSWorkTransfer_TrnsferTobtnClientSearch")
	WebElement transferToclientsearchbutton;

	@FindBy(id = "DMSWorkTransfer_TrnsferTobtnAdvSearch")
	WebElement transferToadvancesearchbutton;

	@FindBy(id = "DMSWorkTransfer_TrnsferTo_CloseBtn")
	WebElement transferToclosebutton;

	@FindBy(xpath = "(//label[text()='User Name'])[2]")
	WebElement transferToUserNamelabel;

	@FindBy(id = "DMSWorkTransfer_TrnsferTo_FindTxt")
	WebElement transferToUserNametexbox;

	@FindBy(xpath = "(//label[text()='Records Limit'])[2]")
	WebElement transferToRecordLimitlabel;

	@FindBy(id = "DMSWorkTransfer_TrnsferTo_RecordLimit")
	WebElement transferToRecordLimitvalue;

	@FindBy(id = "DMSWorkTransfer_TrnsferTo_DisplayBtn")
	WebElement transferToApplybutton;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th")
	WebElement transferTousernamelabel;

	@FindBy(xpath = "//tbody/child::tr[@class='odd']/child::td")
	WebElement transferTouservalue;

	@FindBy(xpath = "//tbody/child::tr[@class='odd']/child::td/child::input")
	WebElement transferTouservalueradiobutton;

	@FindBy(id = "DMSWorkTransfer_TrnsferTo_cancelBtn")
	WebElement transferTocancelbutton;

	@FindBy(id = "DMSWorkTransfer_TrnsferTo_selectBtn")
	WebElement transferToAddbutton;

	@FindBy(id = "btnModal_DMSWorkTransfer_MultiDocsAul")
	WebElement addtaskbutton;

	@FindBy(xpath = "//span[text()='Document Tasks']/parent::div")
	WebElement documenttasksdocumentlistlabel;

	@FindBy(id = "DMSWorkTransfer_MultiDocsAulbtnClientSearch")
	WebElement multiDocsAulbtnClientSearchbutton;

	@FindBy(xpath = "//div[@id='multipopupfilter2_filter']/child::label/child::input")
	WebElement multiDocsAulbtnClientSearchbuttontextbox;

	@FindBy(id = "DMSWorkTransfer_MultiDocsAulbtnAdvSearch")
	WebElement multiDocsAulbtnAdvSearch;

	@FindBy(xpath = "//span[@id='DMSWorkTransfer_MultiDocsAul_CloseBtn']")
	WebElement multiDocsAul_CloseBtn;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement multiDocsAul_SearchBy;

	@FindBy(id = "select2-DMSWorkTransfer_MultiDocsAul_selectDdl-container")
	WebElement multiDocsAul_SearchBydropdown;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement multiDocsAul_SearchBydropdowntextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li")
	WebElement multiDocsAul_SearchBydropdownDocUniquecode;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement multiDocsAul_SearchBydropdownDocTitle;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement multiDocsAul_SearchBydropdownPendingwith;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement multiDocsAul_SearchBydropdownInitiateddate;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//div[@id='FindDiv']/child::label")
	WebElement multiDocsAul_Findlabel;

	@FindBy(xpath = "//input[@id='DMSWorkTransfer_MultiDocsAul_FindTxt']")
	WebElement multiDocsAul_Findtextbox;

	@FindBy(xpath = "//input[@id='User_1']/parent::div")
	WebElement multiDocsAul_User;

	@FindBy(xpath = "//input[@id='User_1']/following-sibling::label")
	WebElement multiDocsAul_Userradio;

	@FindBy(xpath = "//input[@id='User_0']/parent::div")
	WebElement multiDocsAul_UserGroup;

	@FindBy(xpath = "//input[@id='User_0']/following-sibling::label")
	WebElement multiDocsAul_UserGroupradio;

	@FindBy(xpath = "(//label[text()='Records Limit'])[3]")
	WebElement multiDocsAul_Recordslimitlabel;

	@FindBy(id = "DMSWorkTransfer_MultiDocsAul_RecordLimit")
	WebElement multiDocsAul_Recordslimitvalue;

	@FindBy(id = "DMSWorkTransfer_MultiDocsAul_DisplayBtn")
	WebElement multiDocsAul_Applubutton;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::thead/child::tr/child::th")
	WebElement multiDocsAul_labelDocumentuniquecodelabel;

	@FindBy(xpath = "//tbody/child::tr/child::td")
	WebElement multiDocsAul_Documentuniquecodevalue;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::thead/child::tr/child::th[2]")
	WebElement multiDocsAul_Documenttitlelabel;

	@FindBy(xpath = "//tbody/child::tr/child::td[2]")
	WebElement multiDocsAul_Documenttitlevalue;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::thead/child::tr/child::th[3]")
	WebElement multiDocsAul_Documenttypelabel;

	@FindBy(xpath = "//tbody/child::tr/child::td[3]")
	WebElement multiDocsAul_Documenttypevalue;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::thead/child::tr/child::th[4]")
	WebElement multiDocsAul_Stagelabel;

	@FindBy(xpath = "//tbody/child::tr/child::td[4]")
	WebElement multiDocsAul_Stagevalue;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::thead/child::tr/child::th[5]")
	WebElement multiDocsAul_ToUserToGrouplabel;

	@FindBy(id = "UserGrpDetModBtn")
	WebElement multiDocsAul_ToUserToGroupvalue;

	@FindBy(xpath = "(//span[text()='User List'])[3]")
	WebElement multiDocsAul_ToUserToGroupUserslistlabel;

	@FindBy(id = "UserGroupDetCloseBtn")
	WebElement multiDocsAul_ToUserToGroupUserscrossbutton;

	@FindBy(xpath = "//table[@class='table dataTable']/child::thead/child::tr/child::th")
	WebElement multiDocsAul_ToUserToGroupUserNamelabel;

	@FindBy(xpath = "//table[@class='table dataTable']/child::thead/child::tr/child::th[2]")
	WebElement multiDocsAul_ToUserToGroupRolelabel;

	@FindBy(xpath = "(//tbody/child::tr/child::td[1])[2]")
	WebElement multiDocsAul_ToUserToGroupUsernamevalue;

	@FindBy(xpath = "(//tbody/child::tr/child::td[2])[2]")
	WebElement multiDocsAul_ToUserToGroupRolevalue;

	@FindBy(xpath = "(//tbody/child::tr/child::td[1])[3]")
	WebElement multiDocsAul_ToUserToGroupUsernamevalue2;

	@FindBy(xpath = "(//tbody/child::tr/child::td[2])[3]")
	WebElement multiDocsAul_ToUserToGroupRolevalue2;

	@FindBy(id = "UserGroupDetcancelBtn")
	WebElement multiDocsAul_ToUserToGroupCLosebutton;

	@FindBy(xpath = "//button[@class='DMSWorkTransfer_MultiDocsAulAddRemoveBtn btn btn-sm  notselected']")
	WebElement multiDocsAul_ToUserToGroupAddbutton;

	@FindBy(xpath = "//table[@class='dataTable']/child::thead/child::tr/child::th[1]")
	WebElement multiDocsAul_ToUserToGroupSelectedItemlabels;

	@FindBy(xpath = "//table[@class='dataTable']/child::thead/child::tr/child::th[2]")
	WebElement multiDocsAul_ToUserToGroupClearalllabel;

	@FindBy(xpath = "//tbody[@id='DMSWorkTransfer_MultiDocsAul_tblSelectedItems']/child::tr/child::td[1]")
	WebElement multiDocsAul_ToUserToGroupSelectedItemvalue;

	@FindBy(xpath = "//tbody[@id='DMSWorkTransfer_MultiDocsAul_tblSelectedItems']/child::tr/child::td[2]")
	WebElement multiDocsAul_ToUserToGroupclosebutton;

	@FindBy(id = "DMSWorkTransfer_MultiDocsAul_cancelBtn")
	WebElement multiDocsAul_ToUserToGroupCancelbutton;

	@FindBy(id = "DMSWorkTransfer_MultiDocsAul_selectBtn")
	WebElement multiDocsAul_ToUserToGroupAddbutton2;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/child::thead/child::tr/child::th[6]")
	WebElement multiDocsAul_Statuslabel;

	@FindBy(xpath = "//tbody/child::tr/child::td[6]")
	WebElement multiDocsAul_Statusvalue;

	@FindBy(xpath = "(//table[@id='doctab']/child::thead/child::tr/child::th[1])[1]")
	WebElement worktransfer_DocumentListlabel;

	@FindBy(xpath = "(//table[@id='doctab']/child::thead/child::tr[2]/child::th[1])[1]")
	WebElement worktransfer_DocumentUniquecodelabel;

	@FindBy(xpath = "//tbody/child::tr/child::td/child::label")
	WebElement worktransfer_DocumentUniquecodevalue;

	@FindBy(xpath = "(//table[@id='doctab']/child::thead/child::tr[2]/child::th[2])[1]")
	WebElement worktransfer_DocumentTitlelabel;

	@FindBy(xpath = "//tbody/child::tr/child::td[2]")
	WebElement worktransfer_DocumentTitlevalue;

	@FindBy(xpath = "(//table[@id='doctab']/child::thead/child::tr[2]/child::th[3])[1]")
	WebElement worktransfer_VersionNumber;

	@FindBy(xpath = "//tbody/child::tr/child::td[3]")
	WebElement worktransfer_VersionNumbervalue;

	@FindBy(xpath = "(//table[@id='doctab']/child::thead/child::tr[2]/child::th[4])[1]")
	WebElement worktransfer_Statuslabel;

	@FindBy(xpath = "//tbody/child::tr/child::td[4]")
	WebElement worktransfer_Statusvalue;

	@FindBy(xpath = "(//table[@id='doctab']/child::thead/child::tr[2]/child::th[5])[1]")
	WebElement worktransfer_Selectlabel;

	@FindBy(xpath = "//input[@class='ChekCls']/parent::div")
	WebElement worktransfer_highSelectcheckbox;

	@FindBy(xpath = "//input[@class='ChekCls']")
	WebElement worktransfer_Selectcheckbox;

	@FindBy(xpath = "(//div[@class='sub-page-layout-footer-actions'])[5]/span/following-sibling::button")
	WebElement worktransfer_Submitbutton;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttondonePopUp;

	@FindBy(xpath = "//span[@id='DMSWorkTransfer_TrnsferFrombtnClientSearch']")
	WebElement clientsearchbutton;
	
	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement clientsearchbuttonapp;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement textboxSearchThisPage;
	
	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement textboxSearchThisPageapp;

	// advanced search button
	@FindBy(id = "DMSWorkTransfer_TrnsferFrombtnAdvSearch")
	WebElement advancesearchbutton;

	@FindBy(id = "DMSWorkTransfer_TrnsferFrom_CloseBtn")
	WebElement buttonClose;

	// .......................Worktransfer approval and audit
	// trials//......................................

	@FindBy(xpath = "(//a[text()='Approval'])[1]")
	WebElement approvalmenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Approval_MENU0142']")
	WebElement worktransfermenu;

	@FindBy(xpath = "//span[text()='Work Transfer']/parent::span")
	WebElement worktransferapprovaltaskslabel;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement clientsearchtextbox;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']")
	WebElement totalrecordcount;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement totalRecordCountMessage;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement buttonRecordsCountClose;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement textboxRecordPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement textboxPageNo;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement dropdowndSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdowndAppTopRecords;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[2]")
	WebElement dropdowndUniqCodelabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/child::li[3]")
	WebElement dropdownInitiatedBetweenlabel;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dropdownsearchbytextbox;

	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Unique Code']")
	WebElement dropdownsearchbyuniquecode;

	@FindBy(id = "SrhUniqueCode")
	WebElement dropdownsearchbyuniquecodetextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropdownAppInitiatedBetween;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th")
	WebElement documentuniquecodelabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[1]")
	WebElement documentuniquecodevalue;

	@FindBy(xpath = "//tbody/tr[@class='clickRow odd']/child::td[1]")
	WebElement aduit_documentuniquecodevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement initiatedBylabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[2]")
	WebElement initiatedByvalue;

	@FindBy(xpath = "//tbody/tr[@class='clickRow odd']/child::td[2]")
	WebElement audit_initiatedByvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement initiatedOnlabel;

	@FindBy(xpath = "//tbody/tr[@class='click-row odd']/child::td[3]")
	WebElement initiatedOnvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement audit_revisionnumberlabel;

	@FindBy(xpath = "//tbody/tr[@class='clickRow odd']/child::td[3]")
	WebElement audit_initiatedOnvalue;

	@FindBy(xpath = "//tbody/tr[@class='clickRow odd']/child::td[4]")
	WebElement audit_RevisionNumbervalue;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement worktransferRegistrationApprovalLabel;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]")
	WebElement revisionnumberlabel;

	@FindBy(xpath = "//span[contains(text(),'Revision No.:')]/following-sibling::span")
	WebElement valueRegistration;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement labelUniquecode;

	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement valueUniquecode;

	@FindBy(xpath = "//label[contains(text(),'Transfer From')]")
	WebElement labelTransferFrom;

	@FindBy(xpath = "//label[contains(text(),'Transfer From')]/following-sibling::span")
	WebElement valueTransferFrom;

	@FindBy(xpath = "//label[contains(text(),'Transfer To')]")
	WebElement labelTransferTo;

	@FindBy(xpath = "//label[contains(text(),'Transfer To')]/following-sibling::span")
	WebElement valueTransferTo;

	@FindBy(xpath = "//label[text()='Document List']")
	WebElement documentlistlabel;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Document Unique Code']")
	WebElement labelDocumentUniqueCode;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr[2]/child::td[1]")
	WebElement valueDocumentUniqueCode;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Document Title']")
	WebElement labelDocumentTitle;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr[2]/child::td[2]")
	WebElement valueDocumentTitle;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Version No.']")
	WebElement labelVersionNumber;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr[2]/child::td[3]")
	WebElement valueVersionNumber;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Status']")
	WebElement labelStatus;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr[2]/child::td[4]")
	WebElement valueStatus;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::th[text()='Select']")
	WebElement labelSelect;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr[2]/child::td[5]")
	WebElement checkboxSelect;

	@FindBy(id = "status_heading-1")
	WebElement finalstatusinitiatedlabel;

	@FindBy(xpath = "//span[@id='caliber-sub-title-2']")
	WebElement eventslabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='status-message-1-0']")
	WebElement initiatedlabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-name-1-0']")
	WebElement initiatedvalue;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-0']")
	WebElement initiateddate;

	@FindBy(xpath = "//span[@id='event-text-1-0']")
	WebElement remarksreasonslabel;

	@FindBy(xpath = "//span[@id='event-text-1-0']/following-sibling::p[@id='progress-reports-1-0']")
	WebElement remarksreasonsvalue;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[1]")
	WebElement noofapprovalrequiredlabel;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[2]")
	WebElement noofapprovalcompletedlabel;

	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement labelDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement radiobuttonApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
	WebElement radiobuttonReturn;

	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement rdoDrop;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement labelReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea")
	WebElement textboxResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
	WebElement linkAdd;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement labelStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement buttonSearchIcon;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement textSearchBox;

	@FindBy(id = "Remarks_CloseBtn")
	WebElement buttonCloseApproval;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement labelResonsOrRemarksStandReasonsOrRemarks;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement radiobuttonApproved;

	// Dropped label
	@FindBy(xpath = "//input[@data-ucode='Dropped']/..")
	WebElement lblDropped;

	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement labelapproved;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement approvedradiobutton;

	@FindBy(id = "Remarks_cancelBtn")
	WebElement buttonRemarksCancel;

	@FindBy(id = "Remarks_selectBtn")
	WebElement buttonAddRemarks;

	@FindBy(xpath = "//input[@id='AppClsJson']/parent::div/child::button[@id='btnSubmit']")
	WebElement submitlabel;

	@FindBy(xpath = "(//div[@class='sub-page-layout-footer-actions'])[2]/child::button")
	WebElement ApproverSubmitbutton;

	// Audit
	// Trails..................................................................................................

	@FindBy(xpath = "//a[text()='Document Manager'][1]/following-sibling::ul/child::li[8]/a[text()='Audit Trails']")
	WebElement worktransfer_Audittrailsmenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0142']")
	WebElement worktransfer_Worktransfermenu;

	@FindBy(xpath = "//span[text()='Work Transfer']/parent::span")
	WebElement worktransfer_Audittrailslabel;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement labelWorkTransfer_Audittrails;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']")
	WebElement workTransfer_Audittrailscrossbutton;

	@FindBy(id = "status-message-1-1")
	WebElement workTransfer_Approvedlabel;

	@FindBy(id = "approve-name-1-1")
	WebElement workTransfer_Approvedvalue;

	@FindBy(id = "approve-date-1-1")
	WebElement workTransfer_Approveddate;

	@FindBy(id = "event-text-1-1")
	WebElement workTransfer_RemarksReasonslabel;

	@FindBy(id = "progress-reports-1-1")
	WebElement workTransfer_RemarksReasonsvalue;

	public void worktransferregistration_320v(HashMap<String, String> testData) {

		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transactionMenu, "Transaction Menu", test);
		click2(transactionMenu, "Click on Transactions Menu.",
				"<div><b>*</b> Transaction Menu should be clicked.</div><div<b>*</b> List of Menus should be displayed.</div><div><b>*</b> Work Transfer Menu should be displayed.</div>",
				"Transctions Menu.</div><div<b>*</b> List of Menus are displayed.</div><div><b>*</b> Work Transfer Menu is displayed.</div>",
				"Transactions Menu");
		js.executeScript("arguments[0].scrollIntoView();", worktransferMenu);
		highLightEle(driver, worktransferMenu, "Click on Work Transfer Menu.", test);
		click2(worktransferMenu, "Click on Work Transfer Menu.",
				"<div><b>*</b> Work Transfer Menu should be displayed.</div><div><b>*</b> ‘Work Transfer Registration Initiation’ screen should be displayed with all the required input fields.</div>",
				"Work Transfer Menu.</div><div><b>*</b> ‘Work Transfer Registration Initiation’ screen is displayed with all the required input fields.</div>",
				"Work Transfer Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, worktransferRegistrationInitiationlabel, "Work Transfer Registration Initiation Label",
				test);
		highLightEle(driver, transferfromlabel, "Transfer From Label", test);
		highLightEle(driver, transferfromaddbutton, "Transfer From Add button Label", test);
		click2(transferfromaddbutton, "Click on Add Item button of ‘Transfer From’ field.",
				"<div><b>*</b> Add Item button of ‘Transfer From’ field should be clicked.</div><div><b>*</b> ‘User List’ window should be displayed.</div>",
				"Add Item button of ‘Transfer From’ field.</div><div><b>*</b> ‘User List’ window is displayed.</div>",
				"Add Item button of ‘Transfer From’ field");
		highLightEle(driver, userslistlabel, "Users List Label", test);
		highLightEle(driver, clientsearchbutton, "Client Search button", test);
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(textboxSearchThisPage, "Enter valid User Name into ‘Search this Page’ textbox.",
				testData.get("transferfromusername"),
				"<div><b>*</b> User Name should be entered and displayed into 'search this page' textbox.</div>",
				"User Name.</div>", "Search this page textbox");
		highLightEle(driver, transferToadvancesearchbutton, "Advance Search button", test);
		click2(AdvancedSearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(AdvancedSearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, labelusername, "User Name Label", test);
		highLightEle(driver, usernametextbox, "User Name Textbox", test);
		sendKeys(usernametextbox, "Enter valid User Name into User Name textbox.", testData.get("transferfromusername"),
				"User Name should be entered and displayed into textbox.", "User Name", "User Name textbox");
		highLightEle(driver, recordslimit, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, recordslimittextbox.getText(), test);
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, lblUsername, "UserName", test);
		highLightEle(driver, usernamevalue, usernamevalue.getText(), test);
		highLightEle(driver, usernamevalueradiobutton, usernamevalueradiobutton.getText(), test);
		click2(usernamevalueradiobutton, "Click on User Name value radio button.",
				"<div><b>*</b> User Name value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"User Name value radio button.<div><div><b>*</b> Add button is enabled.</div>",
				"User Name value radio button");
		highLightEle(driver, cancelbutton, "Cancel button", test);
		highLightEle(driver, addbutton, "Add button", test);
		click2(addbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Work Transfer Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Work Transfer Registration Initiation screen is displayed.",
				"Add button");
		click2(transferToaddbutton, "Click on Add Item button of ‘Transfer To’ field.",
				"<div><b>*</b> Add Item button of ‘Transfer To’ field should be clicked.</div><div><b>*</b> 'User List' window should be displayed.</div>",
				"Add Item button of ‘Transfer To’ field.</div><div><b>*</b> 'User List' window is displayed.</div>",
				"Add Item button of ‘Transfer To’ field");
		highLightEle(driver, transferToUserslistlabel, "Transfer To User List Label", test);
		highLightEle(driver, transferToclientsearchbutton, "Transfer To Client Search button", test);
		highLightEle(driver, transferToadvancesearchbutton, "Advance Search button", test);
		click2(transferToadvancesearchbutton, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(transferToadvancesearchbutton, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, transferToclosebutton, "Transfer To Close button", test);
		highLightEle(driver, transferToUserNamelabel, "Transfer To UserName Label", test);
		highLightEle(driver, transferToUserNametexbox, "Transfer To UserName Texbox", test);
		sendKeys(transferToUserNametexbox, "Enter valid User Name into textbox.", testData.get("transfertousername"),
				"User Name should be entered and displayed into textbox.", "User Name.", "User Name textbox");
		highLightEle(driver, transferToRecordLimitlabel, "Transfer To Record Limit Label", test);
		highLightEle(driver, transferToRecordLimitvalue, transferToRecordLimitvalue.getText(), test);
		highLightEle(driver, transferToApplybutton, "Transfer To Apply button", test);
		click2(transferToApplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			click2(transferToclientsearchbutton, "Click on 'Search this Page' icon.",
//					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//					"Search this page icon");
//			sendKeys(textboxclientsearch, "Enter valid User Name into ‘Search this Page’ textbox.",testData.get("transfertousername") ,
//					"<div><b>*</b> User Name should be entered and displayed into 'search this page' textbox.</div>", "User Name.</div>", "Search this page textbox");
		highLightEle(driver, transferTousernamelabel, "Transfer To UserName Label", test);
		highLightEle(driver, transferTouservalue, transferTouservalue.getText(), test);
		highLightEle(driver, transferTouservalueradiobutton, transferTouservalueradiobutton.getText(), test);
		click2(transferTouservalueradiobutton, "Click on User Name value radio button.",
				"<div><b>*</b> User Name value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"User Name value radio button.<div><div><b>*</b> Add button is enabled.</div>",
				"User Name value radio button");
		highLightEle(driver, transferTocancelbutton, "Transfer To Cancel button", test);
		highLightEle(driver, transferToAddbutton, "Transfer To Add button", test);

		click2(transferToAddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Work Transfer Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Work Transfer Registration Initiation screen is displayed.",
				"Add button");
		highLightEle(driver, addtaskbutton, "Add Task button", test);
		click2(addtaskbutton, "Click on Add Task button.",
				"<div><b>*</b> Add Task button should be clicked.</div><div><b>*</b> Document Tasks Document List should be displayed.</div>",
				"Add Task button.</div><div><b>*</b><div><b>*</b> Document Tasks Document List is displayed.</div>",
				"Add Task button");
		highLightEle(driver, documenttasksdocumentlistlabel, "Document Tasks Document List Label", test);
//		click2(multiDocsAulbtnClientSearchbutton, "Click on 'Search this Page' icon.",
//				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//				"'Search this Page' icon");
		String uniquecode = PR_Request_100MB_Uploaddocument_320.mainDocUniqueCode;
//		sendKeys(multiDocsAulbtnClientSearchbuttontextbox, "Enter User Name into ‘Search this Page’ textbox.",
//				uniquecode, "<div><b>*</b> User Name should be entered.</div>", "User Name.</div>",
//				"Search this page textbox");
		highLightEle(driver, multiDocsAulbtnAdvSearch, "Advance Search button", test);
		highLightEle(driver, multiDocsAul_CloseBtn, "Close button", test);
		highLightEle(driver, multiDocsAul_SearchBy, "Search By Label", test);
		highLightEle(driver, multiDocsAul_SearchBydropdown, "Search By Dropdown Label", test);
		click2(multiDocsAul_SearchBydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, multiDocsAul_SearchBydropdowntextbox, "Search By Dropdown Textbox", test);
		highLightEle(driver, multiDocsAul_SearchBydropdownDocUniquecode, "Search By Dropdown Doc. Uniquecode Label",
				test);
		highLightEle(driver, multiDocsAul_SearchBydropdownDocTitle, "Search By Dropdown Doc. Title Label", test);
		highLightEle(driver, multiDocsAul_SearchBydropdownPendingwith, "Search By Dropdown Pending With Label", test);
		highLightEle(driver, multiDocsAul_SearchBydropdownInitiateddate, "Search By Dropdown Initiated Date Label",
				test);
		highLightEle(driver, multiDocsAul_SearchBydropdownDocUniquecode, "Search By Dropdown Doc. Uniquecode Label",
				test);
		click2(multiDocsAul_SearchBydropdownDocUniquecode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code should be displayed.</div>", "Doc. Unique Code option.</div>",
				"Doc.Unique Code option");
		highLightEle(driver, multiDocsAul_Findlabel, "Find Label", test);
		highLightEle(driver, multiDocsAul_Findtextbox, "Fined Textbox", test);
		sendKeys(multiDocsAul_Findtextbox, "Enter valid Doc. Unique Code into 'Find' textbox.",
				uniquecode,
				"Doc. Unique Code should be entered and it should be displayed into 'Find' textbox.",
				"Doc. Unique Code", "Find textbox");
		highLightEle(driver, multiDocsAul_Recordslimitlabel, "Record Limit Label", test);
		highLightEle(driver, multiDocsAul_Recordslimitvalue, multiDocsAul_Recordslimitvalue.getText(), test);
		highLightEle(driver, multiDocsAul_Applubutton, "Apply button", test);
//			click(transferToApplybutton, "Clicking Apply button");
		click2(multiDocsAul_Applubutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, multiDocsAul_SearchBydropdown, "Search By Dropdown Label", test);
		click2(multiDocsAul_SearchBydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, multiDocsAul_SearchBydropdownDocTitle, "Search By Dropdown Doc. Title Label", test);
		click2(multiDocsAul_SearchBydropdownDocTitle, "Click Doc. Title option.",
				"</div><b>*</b> Doc. Title option should be clicked.</div>", "<div><b>*</b> Doc. Title",
				"Doc. Title option");
		highLightEle(driver, multiDocsAul_Findtextbox, "Fined Textbox", test);
		sendKeys(multiDocsAul_Findtextbox, "Enter valid Doc. Title into Find textbox.", testData.get("documenttitle"),
				"Doc. Title should be entered and it should be displayed into 'Find' textbox.</div>", "Doc. Title",
				"Find textbox");
		highLightEle(driver, multiDocsAul_Recordslimitlabel, "Record Limit Label", test);
		highLightEle(driver, multiDocsAul_Recordslimitvalue, multiDocsAul_Recordslimitvalue.getText(), test);
		highLightEle(driver, multiDocsAul_Applubutton, "Apply button", test);
		click2(multiDocsAul_Applubutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, multiDocsAul_SearchBydropdown, "Search By Dropdown Label", test);
		click2(multiDocsAul_SearchBydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, multiDocsAul_SearchBydropdownPendingwith, "Search By Dropdown Pending With Label", test);
		click2(multiDocsAul_SearchBydropdownPendingwith, "Click on Pending with option.",
				"<div><b>*</b> Pending with option should be clicked.</div><div><b>*</b> User and User Group radio buttons should be displayed.</div>",
				"Pending with option.</div><div><b>*</b> User and User Group radio buttons are displayed.</div>",
				"Prnding with option");
		highLightEle(driver, multiDocsAul_User, "Userlabel", test);
		highLightEle(driver, multiDocsAul_Userradio, "Userradiobutton", test);
		click2(multiDocsAul_Userradio, "Click on User radio button.",
				"<div><b>*</b> User radio button should be clicked.</div><div><b>*</b> User radio button should be selected.</div>",
				"User radio button.</div><div><b>*</b> User radio button is selected.</div>", "User radio button");
		highLightEle(driver, multiDocsAul_UserGroup, "UserGroup", test);
		highLightEle(driver, multiDocsAul_UserGroupradio, "Userradiobutton", test);
		click2(multiDocsAul_UserGroupradio, "Click on User Group radio button.",
				"<div><b>*</b> User Group radio button should be clicked.</div><div><b>*</b> User Group radio button should be selected.</div>",
				"User Group radio button.</div><div><b>*</b> User Group radio button is selected.</div>",
				"User Group radio button");
		highLightEle(driver, multiDocsAul_Recordslimitlabel, "Record Limit Label", test);
		highLightEle(driver, multiDocsAul_Recordslimitvalue, multiDocsAul_Recordslimitvalue.getText(), test);
		highLightEle(driver, multiDocsAul_Applubutton, "Apply button", test);
		click2(multiDocsAul_Applubutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(multiDocsAul_SearchBydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, multiDocsAul_SearchBydropdownInitiateddate, "Search By Dropdown Initiated Date Label",
				test);
		click2(multiDocsAul_SearchBydropdownInitiateddate, "Click on Initiated Date.",
				"<div><b>*</b> Initiated Date should be clicked.</div><div><b>*</b> Calender icon should be displayed.</div>",
				"Initiated Date.</div><div><b>*</b> Calender icon is displayed.</div>", "Initiated Date");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on Calender Icon.",
				"<div><b>*</b> Calender Icon should be clicked.</div><div><b>*</b> Calenders should be displayed.</div>",
				"Calender Icon.</div><div><b>*</b> Calenders are displayed.</div>", "Calender Icon");
		selectDateInitiatedBtwn(multiDocsAul_Applubutton);
		highLightEle(driver, multiDocsAul_Recordslimitlabel, "Record Limit Label", test);
		highLightEle(driver, multiDocsAul_Recordslimitvalue, multiDocsAul_Recordslimitvalue.getText(), test);
		highLightEle(driver, multiDocsAul_Applubutton, "Apply button", test);
		click2(multiDocsAul_Applubutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		highLightEle(driver, multiDocsAul_SearchBydropdown, "Search By Dropdown Label", test);
		click2(multiDocsAul_SearchBydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Option to select 'Doc. Unique Code', 'Doc. Title', 'Pending with', 'Initiated Date' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, multiDocsAul_SearchBydropdownDocUniquecode, "Search By Dropdown Doc. Uniquecode Label",
				test);
		click2(multiDocsAul_SearchBydropdownDocUniquecode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code should be displayed.</div>", "Doc. Unique Code option.</div>",
				"Doc.Unique Code option");
		highLightEle(driver, multiDocsAul_Findlabel, "Find Label", test);
		highLightEle(driver, multiDocsAul_Findtextbox, "Fined Textbox", test);
		sendKeys(multiDocsAul_Findtextbox, "Enter valid Doc. Unique Code into 'Find' textbox.",
				uniquecode,
				"Doc. Unique Code should be entered and it should be displayed into 'Find' textbox.",
				"Doc. Unique Code", "Find textbox");
		highLightEle(driver, multiDocsAul_Recordslimitlabel, "Record Limit Label", test);
		highLightEle(driver, multiDocsAul_Recordslimitvalue, multiDocsAul_Recordslimitvalue.getText(), test);
		highLightEle(driver, multiDocsAul_Applubutton, "Apply button", test);
		click2(multiDocsAul_Applubutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		highLightEle(driver, multiDocsAul_labelDocumentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, multiDocsAul_Documentuniquecodevalue, multiDocsAul_Documentuniquecodevalue.getText(),
				test);
		highLightEle(driver, multiDocsAul_Documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, multiDocsAul_Documenttitlevalue, multiDocsAul_Documenttitlevalue.getText(), test);
		highLightEle(driver, multiDocsAul_Documenttypelabel, "Document Type Label", test);
		highLightEle(driver, multiDocsAul_Documenttypevalue, multiDocsAul_Documenttypevalue.getText(), test);
		highLightEle(driver, multiDocsAul_Stagelabel, "Stage Label", test);
		highLightEle(driver, multiDocsAul_Stagevalue, multiDocsAul_Stagevalue.getText(), test);
		highLightEle(driver, multiDocsAul_ToUserToGrouplabel, "To User/To Group Label", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupvalue, multiDocsAul_ToUserToGroupvalue.getText(), test);
		click2(multiDocsAul_ToUserToGroupvalue, "Click on To User / To Group value hyperlink.",
				"<div><b>*</b> To User / To Group value hyperlink should be clicked.</div><div><b>*</b> User List window should be displayed.</div>",
				"To User / To Group value hyperlink.</div><div><b>*</b> User List window should is displayed.</div>",
				"To User / To Group value hyperlink");
		highLightEle(driver, multiDocsAul_ToUserToGroupUserslistlabel, "Users List Label", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupUserscrossbutton, "Cross button", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupUserNamelabel, "UserName Label", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupRolelabel, "Role Label", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupUsernamevalue, multiDocsAul_ToUserToGroupUsernamevalue.getText(),
				test);
		highLightEle(driver, multiDocsAul_ToUserToGroupRolevalue, multiDocsAul_ToUserToGroupRolevalue.getText(), test);
		highLightEle(driver, multiDocsAul_ToUserToGroupUsernamevalue2,
				multiDocsAul_ToUserToGroupUsernamevalue2.getText(), test);
		highLightEle(driver, multiDocsAul_ToUserToGroupRolevalue2, multiDocsAul_ToUserToGroupRolevalue2.getText(),
				test);
		highLightEle(driver, multiDocsAul_ToUserToGroupCLosebutton, "Close button", test);
		click2(multiDocsAul_ToUserToGroupCLosebutton, "Click on User List window close icon.",
				"<div><b>*</b> User List Window close icon should be clicked.</div><div><b>*</b> Document Tasks Document List window should be displayed.</div>",
				"User List close icon.</div><div><b>*</b> Document Tasks Document List window is displayed.</div>",
				"User List close icon");
		highLightEle(driver, multiDocsAul_Statuslabel, "Status Label", test);
		highLightEle(driver, multiDocsAul_Statusvalue, multiDocsAul_Statusvalue.getText(), test);
		highLightEle(driver, multiDocsAul_ToUserToGroupAddbutton, "Add button", test);
		click2(multiDocsAul_ToUserToGroupAddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> 'Remove button', 'Selected Items' and 'Clear All' fileds should be displayed.</div>",
				"Add button.</div><div><b>*</b> 'Remove button', 'Selected Items' and 'Clear All' fileds are displayed.</div>",
				"Add button");
		highLightEle(driver, multiDocsAul_ToUserToGroupSelectedItemlabels, "Selected Items Label", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupClearalllabel, "Clear All Label", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupSelectedItemvalue,
				multiDocsAul_ToUserToGroupSelectedItemvalue.getText(), test);
		highLightEle(driver, multiDocsAul_ToUserToGroupclosebutton, "Close button", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupCancelbutton, "Close button", test);
		highLightEle(driver, multiDocsAul_ToUserToGroupAddbutton2, "Add button", test);
		click2(multiDocsAul_ToUserToGroupAddbutton2, "Click on Add button.",
				"<div><b>*</b> Add button shoould be clicked.</div><div><B>*</b> Work Transfer Registration Initiation screen should be displayed with selected document.</div>",
				"Add button.</div><div><B>*</b> Work Transfer Registration Initiation screen is displayed with selected document.</div>",
				"Add button");
		highLightEle(driver, worktransfer_DocumentListlabel, "Document List Label", test);
		highLightEle(driver, worktransfer_DocumentUniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, worktransfer_DocumentUniquecodevalue, worktransfer_DocumentUniquecodevalue.getText(),
				test);
		highLightEle(driver, worktransfer_DocumentTitlelabel, "Document Title Label", test);
		highLightEle(driver, worktransfer_DocumentTitlevalue, worktransfer_DocumentTitlevalue.getText(), test);
		highLightEle(driver, worktransfer_VersionNumber, "Version Number Label", test);
		highLightEle(driver, worktransfer_VersionNumbervalue, worktransfer_VersionNumbervalue.getText(), test);
		highLightEle(driver, worktransfer_Statuslabel, "Status Label", test);
		highLightEle(driver, worktransfer_Statusvalue, worktransfer_Statusvalue.getText(), test);
		highLightEle(driver, worktransfer_Selectlabel, "Select Label", test);
		highLightEle(driver, worktransfer_highSelectcheckbox, "Check Box", test);
		click2(worktransfer_Selectcheckbox, "Click on document 'select' checkbox.",
				"<div><b>*</b> Document 'select' checkbox should be clicked.</div><div><b>*</b> Document 'select' checkbox should be unchecked.</div>",
				"document 'select' sheckbox.</div><div><b>*</b> Document 'select' checkbox is unchecked.</div>",
				"Document 'select' checkbox");
		highLightEle(driver, worktransfer_highSelectcheckbox, "Check Box", test);
		click2(worktransfer_Selectcheckbox, "Click on document 'select' checkbox.",
				"<div><b>*</b> Document 'select' checkbox should be clicked.</div><div><b>*</b> Document 'select' checkbox should be checked.</div>",
				"document 'select' checkbox.</div><div><b>*</b> Document 'select' checkbox is checked.</div>",
				"Document 'select' checkbox");
		highLightEle(driver, worktransfer_Submitbutton, "Add button", test);

		click2(worktransfer_Submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit Button");

		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST_wrt"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Work Transfer Registration Initiated along with Work Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Work Transfer Registration Initiated along with Work Transfer Unique Code and Done button.</div>",
				"Proceed button");

		// save unique code of confirmation texts
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Done button");
	}

	// ..................... // WorkTramsfer Approval
	// //................................................................................................

	public void Worktransferapproval_320V(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagermenuApproval_AC.getValue(),
				CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");
		highLightEle(driver, approvalmenu, "Approval Menu", test);
		click2(approvalmenu, CommonStrings.WorkTranferApproval_DC.getValue(),
				CommonStrings.WorkTranferApproval_AC.getValue(), CommonStrings.WorkTranferApprpval_AR.getValue(),
				"Approval Menu");
		highLightEle(driver, worktransfermenu, "Work Transfer Menu", test);

		click2(worktransfermenu, "Click on Work Transfer Menu.",
				"<div><b>*</b> Work Transfer Menu should be clicked.</div><div><b>*</b> Work Transfer Registration Approval screen should be displayed.</div>",
				"Work Transfer Menu.</div><div><b>*</b> Work Transfer Registration Approval screen is displayed.</div>",
				"Work Transfer Approval");
		switchToBodyFrame(driver);
		//highLightEle(driver, worktransferapprovaltaskslabel, "button TotalRecord", test);
		highLightEle(driver, clientsearchbuttonapp, "Client Search button", test);
		click2(clientsearchbuttonapp, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = WorkTransfer_Reg_APP_Audit_320V.mainDocUniqueCode;
//		String uniquecode="WTF20240110";
		sendKeys(textboxSearchThisPageapp, "Enter valid UNique Code into ‘Search this Page’ textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed into 'search this page' textbox.</div>",
				"Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, AdvancedSearchbuttonapp, "Advance Search button", test);
		click2(AdvancedSearchbuttonapp, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(AdvancedSearchbuttonapp, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		highLightEle(driver, dropdowndUniqCodelabel, "Document UniqCode Dropdown", test);
		highLightEle(driver, dropdownInitiatedBetweenlabel, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
		highLightEle(driver, buttonApply, "Apply button", test);
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);

		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);

		click2(dropdownsearchbyuniquecode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed into Unique Code textbox</div>",
				"Unique Code.</div>", "Unique Code textbox");
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);

		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownInitiatedBetweenlabel, "Initiated Between dropdown", test);
		click2(dropdownInitiatedBetweenlabel, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between option.");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on Calender Icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);

		click2(dropdownsearchbyuniquecode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed into Unique Code textbox</div>",
				"Unique Code.</div>", "Unique Code textbox");
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		highLightEle(driver, initiatedBylabel, "Initiated By Label", test);
		highLightEle(driver, initiatedByvalue, initiatedByvalue.getText(), test);
		highLightEle(driver, initiatedOnlabel, "Initiated On Label", test);
		highLightEle(driver, initiatedOnvalue, initiatedOnvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		click2(documentuniquecodevalue, "Click on Documnet Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Work Transfer Registartion Approval screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Work Transfer Registartion Approval screen is displayed.</div>",
				"Document Unique Code value");
		highLightEle(driver, worktransferRegistrationApprovalLabel, "Work Transfer Registration Approval Label", test);
		highLightEle(driver, revisionnumberlabel, "Revision Number", test);
		highLightEle(driver, valueRegistration, valueRegistration.getText(), test);
		highLightEle(driver, labelUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueUniquecode, valueUniquecode.getText(), test);
		highLightEle(driver, labelTransferFrom, "Transfer From Label", test);
		highLightEle(driver, valueTransferFrom, valueTransferFrom.getText(), test);
		highLightEle(driver, labelTransferTo, "Transfer To Label", test);
		highLightEle(driver, valueTransferTo, valueTransferTo.getText(), test);
		highLightEle(driver, documentlistlabel, "Document List Label", test);
		highLightEle(driver, labelDocumentUniqueCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
		highLightEle(driver, labelVersionNumber, "Version Number Label", test);
		highLightEle(driver, valueVersionNumber, valueVersionNumber.getText(), test);
		highLightEle(driver, labelStatus, "Status Label", test);
		highLightEle(driver, valueStatus, valueStatus.getText(), test);
		highLightEle(driver, labelSelect, "Select Label", test);
		highLightEle(driver, checkboxSelect, checkboxSelect.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", labelDecision);
		highLightEle(driver, labelDecision, "Decision Label", test);
		highLightEle(driver, radiobuttonApprove, "Approve Radio button", test);
		highLightEle(driver, radiobuttonReturn, "Return Radio button", test);
		highLightEle(driver, rdoDrop, "Drop Radio Button", test);
		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, labelReasonsOrRemarks, "ReasonsOrRemarks Label", test);
		highLightEle(driver, textboxResonsOrRemarks, "ResonsOrRemarks Textbox", test);
		highLightEle(driver, linkAdd, "linkAdd", test);
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		highLightEle(driver, labelStandReasonsOrRemarks, "Standard ReasonsOrRemarks Label", test);
		highLightEle(driver, buttonSearchIcon, "SearchIcon button", test);
		highLightEle(driver, buttonCloseApproval, "Approval Close button", test);
		highLightEle(driver, labelResonsOrRemarksStandReasonsOrRemarks,
				labelResonsOrRemarksStandReasonsOrRemarks.getText(), test);
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		TimeUtil.shortWait();
		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",testData.get("approved") ,
				"<div><b>*</b> Remarks/Reasons should be entered.</div><div><b>*</b> Remarks/Reasons should be displayed into Remarks/Reasons textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
		highLightEle(driver, labelapproved, "Approved Radio button", test);
		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, buttonRemarksCancel, "Remarks Cancel button", test);
		highLightEle(driver, buttonAddRemarks, "AddRemarks button", test);
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Work Transfer Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Work Transfer Registration Approval screen is displayed.</div>",
				"Add button");
		highLightEle(driver, ApproverSubmitbutton, "Submitt button", test);
		click2(submitlabel, "Click Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		highLightEle(driver, Esign, "e-sign Textbox", test);
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Approverpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Work Transfer Registration Approved along with Work Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Work Transfer Registration Approved along with Work Transfer Unique Code and Done button.</div>",
				"Proceed button");
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Done button");

	}

	// .......................................................................................Audit
	// Trails...........................................
	public void Worktransfer_AuditTrails_320V() {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, documentManagerMenu, "document Manager Menu", test);
		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Audit Trails Menu Should be displayed.</div>",
				"Document Manager Menu.</div><div><b>*</b> Audit Trails Menu is displayed.</div>",
				"Document Manager Menu");
		js.executeScript("arguments[0].scrollIntoView();", worktransfer_Audittrailsmenu);
		highLightEle(driver, worktransfer_Audittrailsmenu, "Audit Trails Menu", test);
		click2(worktransfer_Audittrailsmenu, CommonStrings.DocumentmanagerworktransferAudittrails_DC.getValue(),
				CommonStrings.DocumentmanagerworktransferAudittrails_AC.getValue(),
				CommonStrings.DocumentmanagerworktransferAudittrails_AR.getValue(), "Audit Trails Menu");
		js.executeScript("arguments[0].scrollIntoView();", worktransfer_Worktransfermenu);
		highLightEle(driver, worktransfer_Worktransfermenu, "Work Transfer Menu", test);
		click2(worktransfer_Worktransfermenu, "Click on Work Transfer Menu.",
				"<div><b>*<b> Work Transfer Menu should be clicked.</div><div><b>*</b> Work Transfer Audit Trails screen should be displyed.</div>",
				"Work Transfer Menu.</div><div><b>*</b> Work Transfer Audit Trails screen is displyed.</div>",
				"Work Transfer Menu");
		switchToBodyFrame(driver);
//		highLightEle(driver, worktransfer_Audittrailslabel, "Work Transfer Audit Trails Label", test);
		highLightEle(driver, clientsearchbuttonapp, "Client Search button", test);
		click2(clientsearchbuttonapp, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = WorkTransfer_Reg_APP_Audit_320V.mainDocUniqueCode;
//		String uniquecode="WTF20240155";
		sendKeys(textboxSearchThisPageapp, "Enter valid UNique Code into ‘Search this Page’ textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and displayed into 'search this page' textbox.</div>",
				"Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, AdvancedSearchbuttonapp, "Advance Search button", test);
		click2(AdvancedSearchbuttonapp, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(AdvancedSearchbuttonapp, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
		highLightEle(driver, totalrecordcount, "Total Records button ", test);
		click2(totalrecordcount, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
		highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
		highLightEle(driver, labelpageNo, "PageNo", test);
		highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		highLightEle(driver, dropdowndUniqCodelabel, "Document UniqCode Dropdown", test);
		highLightEle(driver, dropdownInitiatedBetweenlabel, "InitiatedBetween Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
		highLightEle(driver, buttonApply, "Apply button", test);
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
		click2(dropdownsearchbyuniquecode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed into Unique Code textbox</div>",
				"Unique Code.</div>", "Unique Code textbox");
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "Label SearchBy", test);
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);

		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownInitiatedBetweenlabel, "Initiated Between dropdown", test);

		click2(dropdownInitiatedBetweenlabel, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between option.");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on Calender Icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, dropdowndSearchBy, "SearchBy Dropdown", test);
		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, dropdownsearchbytextbox, "SearchBy Dropdown Textbox", test);
		click2(dropdownsearchbyuniquecode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option");
		highLightEle(driver, dropdownsearchbyuniquecodetextbox, "SearchBy Dropdown Uniquecode Textbox", test);
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.", uniquecode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed into Unique Code textbox</div>",
				"Unique Code.</div>", "Unique Code textbox");
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, totalrecordcount, "Total Records button", test);
		click2(totalrecordcount, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, aduit_documentuniquecodevalue, aduit_documentuniquecodevalue.getText(), test);
		highLightEle(driver, initiatedBylabel, "Initiated By Label", test);
		highLightEle(driver, audit_initiatedByvalue, audit_initiatedByvalue.getText(), test);
		highLightEle(driver, initiatedOnlabel, "Initiated On Label", test);
		highLightEle(driver, audit_initiatedOnvalue, audit_initiatedOnvalue.getText(), test);
		highLightEle(driver, audit_revisionnumberlabel, "Revision Number Label", test);
		highLightEle(driver, audit_RevisionNumbervalue, audit_RevisionNumbervalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Uniquecode Label", test);
		highLightEle(driver, aduit_documentuniquecodevalue, aduit_documentuniquecodevalue.getText(), test);
		click2(aduit_documentuniquecodevalue, "Click on Unique Code vale.",
				"<div><b>*</b> Unique Code value should be clicked.</div><div><b>*</b> 'Work Transfer - Audit Trails' screen should be displayed with all the details.</div>",
				"Unique Code value.</div><div><b>*</b> 'Work Transfer - Audit Trails' screen should be displayed with all the details.</div><div><b>*</b> Verify all the details.</div>",
				"Unique Code value.");
		driver.switchTo().frame(0);
		highLightEle(driver, labelWorkTransfer_Audittrails, "WorkTransfer - Audittrails Label", test);
		highLightEle(driver, workTransfer_Audittrailscrossbutton, "WorkTransfer - Audittrails Cross button", test);
		highLightEle(driver, revisionnumberlabel, "Revision Number", test);
		highLightEle(driver, valueRegistration, valueRegistration.getText(), test);
		highLightEle(driver, labelUniquecode, "Uniquecode Label", test);
		highLightEle(driver, valueUniquecode, valueUniquecode.getText(), test);
		highLightEle(driver, labelTransferFrom, "Transfer From Label", test);
		highLightEle(driver, valueTransferFrom, valueTransferFrom.getText(), test);
		highLightEle(driver, labelTransferTo, "Transfer To Label", test);
		highLightEle(driver, valueTransferTo, valueTransferTo.getText(), test);
		highLightEle(driver, documentlistlabel, "Document List Label", test);
		highLightEle(driver, labelDocumentUniqueCode, "Document Uniquecode Label", test);
		highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
		highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
		highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
		highLightEle(driver, labelVersionNumber, "Version Number Label", test);
		highLightEle(driver, valueVersionNumber, valueVersionNumber.getText(), test);
		highLightEle(driver, labelStatus, "Status Label", test);
		highLightEle(driver, valueStatus, valueStatus.getText(), test);
		highLightEle(driver, labelSelect, "Select Label", test);
		highLightEle(driver, checkboxSelect, checkboxSelect.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", finalstatusinitiatedlabel);
		highLightEle(driver, finalstatusinitiatedlabel, "Final Status Initiated Label", test);
		highLightEle(driver, eventslabel, "Events Label", test);
		highLightEle(driver, initiatedlabel, "Initiated Label", test);
		highLightEle(driver, initiatedvalue, initiatedvalue.getText(), test);
		highLightEle(driver, initiateddate, initiateddate.getText(), test);
		highLightEle(driver, remarksreasonslabel, "Remarks/reasons Label", test);
		highLightEle(driver, remarksreasonsvalue, remarksreasonsvalue.getText(), test);
		highLightEle(driver, workTransfer_Approvedlabel, "Approved Label", test);
		highLightEle(driver, workTransfer_Approvedvalue, workTransfer_Approvedvalue.getText(), test);
		highLightEle(driver, workTransfer_Approveddate, workTransfer_Approveddate.getText(), test);
		highLightEle(driver, workTransfer_RemarksReasonslabel, "Remarks/Reasons", test);
		highLightEle(driver, workTransfer_RemarksReasonsvalue, workTransfer_RemarksReasonsvalue.getText(), test);
		highLightEle(driver, noofapprovalrequiredlabel, noofapprovalrequiredlabel.getText(), test);
		highLightEle(driver, noofapprovalcompletedlabel, noofapprovalcompletedlabel.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", workTransfer_Audittrailscrossbutton);
		highLightEle(driver, workTransfer_Audittrailscrossbutton, "WorkTransfer - Audittrails Cross button", test);
		click2(workTransfer_Audittrailscrossbutton, "Click on Audit Trails Close(X) icon.",
				"<div><b>*</b> Audit Trails Close(X) icon should be clicked.</div><div><b>*</b> Work Transfer Audit Trails screen should be displayed.</div>",
				"Audit Trails Close(X) icon.</div><div><b>*</b> Work Transfer Audit Trails screen is displayed.</div>",
				"Audit Trails Close(X) icon");

	}
}
