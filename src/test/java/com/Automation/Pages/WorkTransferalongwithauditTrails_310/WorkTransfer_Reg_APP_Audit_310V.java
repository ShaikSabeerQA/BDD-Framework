package com.Automation.Pages.WorkTransferalongwithauditTrails_310;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.DocumentInitaitialRevisionCorrectionFlows_310.Document_PreparationRequestFlow_0R1A_310;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;

public class WorkTransfer_Reg_APP_Audit_310V extends ActionEngine {

	public static String mainDocUniqueCode = null;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Transactions_MENU0142']")
	WebElement worktransferMenu;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement worktransferRegistrationInitiationlabel;

	@FindBy(xpath = "//label[@for='DMSWorkTransfer_TrnsferFromBaseId']")
	WebElement transferfromlabel;

	@FindBy(xpath = "//button[@id='btnModal_DMSWorkTransfer_TrnsferFrom']//span")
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

	@FindBy(xpath = "//button[@id='btnModal_DMSWorkTransfer_TrnsferTo']//span")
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

	@FindBy(id = "UserESignUName")
	WebElement signedByUsername;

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

	public void worktransferregistration_310v(HashMap<String, String> testData) {

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(transactionMenu, "Click on Transactions Menu.",
				"<div><b>*</b> Transaction Menu should be clicked.</div><div<b>*</b> List of Menus should be displayed.</div><div><b>*</b> Work Transfer Menu should be displayed.</div>",
				"Transctions Menu.</div><div<b>*</b> List of Menus are displayed.</div><div><b>*</b> Work Transfer Menu is displayed.</div>",
				"Transactions Menu");

		scrollToViewElement(worktransferMenu);

		click2(worktransferMenu, "Click on Work Transfer Menu.",
				"<div><b>*</b> Work Transfer Menu should be displayed.</div><div><b>*</b> ‘Work Transfer Registration Initiation’ screen should be displayed with all the required input fields.</div>",
				"Work Transfer Menu.</div><div><b>*</b> ‘Work Transfer Registration Initiation’ screen is displayed with all the required input fields.</div>",
				"Work Transfer Menu");

		switchToBodyFrame(driver);

		click2(transferfromaddbutton, "Click on Add Item button of ‘Transfer From’ field.",
				"<div><b>*</b> Add Item button of ‘Transfer From’ field should be clicked.</div><div><b>*</b> ‘User List’ window should be displayed.</div>",
				"Add Item button of ‘Transfer From’ field.</div><div><b>*</b> ‘User List’ window is displayed.</div>",
				"Add Item button of ‘Transfer From’ field");

		TimeUtil.mediumWait();

		sendKeys(usernametextbox, "Enter valid User Name into User Name textbox.", testData.get("transferFromUsername"),
				"User Name should be entered and displayed into textbox.", "User Name", "User Name textbox");

		TimeUtil.mediumWait();

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		TimeUtil.mediumWait();

		click2(usernamevalueradiobutton, "Click on User Name value radio button.",
				"<div><b>*</b> User Name value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"User Name value radio button.<div><div><b>*</b> Add button is enabled.</div>",
				"User Name value radio button");

		TimeUtil.mediumWait();

		click2(addbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Work Transfer Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Work Transfer Registration Initiation screen is displayed.",
				"Add button");

		TimeUtil.mediumWait();

		click2(transferToaddbutton, "Click on Add Item button of ‘Transfer To’ field.",
				"<div><b>*</b> Add Item button of ‘Transfer To’ field should be clicked.</div><div><b>*</b> 'User List' window should be displayed.</div>",
				"Add Item button of ‘Transfer To’ field.</div><div><b>*</b> 'User List' window is displayed.</div>",
				"Add Item button of ‘Transfer To’ field");

		TimeUtil.mediumWait();

		sendKeys(transferToUserNametexbox, "Enter valid User Name into textbox.", testData.get("transferToUsername"),
				"User Name should be entered and displayed into textbox.", "User Name.", "User Name textbox");

		TimeUtil.mediumWait();

		TimeUtil.mediumWait();

		click2(transferToApplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		TimeUtil.mediumWait();

		click2(transferTouservalueradiobutton, "Click on User Name value radio button.",
				"<div><b>*</b> User Name value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"User Name value radio button.<div><div><b>*</b> Add button is enabled.</div>",
				"User Name value radio button");

		click2(transferToAddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Work Transfer Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Work Transfer Registration Initiation screen is displayed.",
				"Add button");

		click2(addtaskbutton, "Click on Add Task button.",
				"<div><b>*</b> Add Task button should be clicked.</div><div><b>*</b> Document Tasks Document List should be displayed.</div>",
				"Add Task button.</div><div><b>*</b><div><b>*</b> Document Tasks Document List is displayed.</div>",
				"Add Task button");

		TimeUtil.mediumWait();

		sendKeys(multiDocsAul_Findtextbox, "Enter valid Doc. Unique Code into 'Find' textbox.", uniqueCode,
				"Doc. Unique Code should be entered and it should be displayed into 'Find' textbox.",
				"Doc. Unique Code", "Find textbox");

		TimeUtil.mediumWait();

		click2(multiDocsAul_Applubutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		TimeUtil.mediumWait();

		click2(multiDocsAul_ToUserToGroupvalue, "Click on To User / To Group value hyperlink.",
				"<div><b>*</b> To User / To Group value hyperlink should be clicked.</div><div><b>*</b> User List window should be displayed.</div>",
				"To User / To Group value hyperlink.</div><div><b>*</b> User List window should is displayed.</div>",
				"To User / To Group value hyperlink");

		TimeUtil.mediumWait();

		click2(multiDocsAul_ToUserToGroupCLosebutton, "Click on User List window close icon.",
				"<div><b>*</b> User List Window close icon should be clicked.</div><div><b>*</b> Document Tasks Document List window should be displayed.</div>",
				"User List close icon.</div><div><b>*</b> Document Tasks Document List window is displayed.</div>",
				"User List close icon");

		TimeUtil.mediumWait();

		click2(multiDocsAul_ToUserToGroupAddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> 'Remove button', 'Selected Items' and 'Clear All' fileds should be displayed.</div>",
				"Add button.</div><div><b>*</b> 'Remove button', 'Selected Items' and 'Clear All' fileds are displayed.</div>",
				"Add button");

		click2(multiDocsAul_ToUserToGroupAddbutton2, "Click on Add button.",
				"<div><b>*</b> Add button shoould be clicked.</div><div><B>*</b> Work Transfer Registration Initiation screen should be displayed with selected document.</div>",
				"Add button.</div><div><B>*</b> Work Transfer Registration Initiation screen is displayed with selected document.</div>",
				"Add button");

		click2(worktransfer_Selectcheckbox, "Click on document 'select' checkbox.",
				"<div><b>*</b> Document 'select' checkbox should be clicked.</div><div><b>*</b> Document 'select' checkbox should be unchecked.</div>",
				"document 'select' sheckbox.</div><div><b>*</b> Document 'select' checkbox is unchecked.</div>",
				"Document 'select' checkbox");

		click2(worktransfer_Selectcheckbox, "Click on document 'select' checkbox.",
				"<div><b>*</b> Document 'select' checkbox should be clicked.</div><div><b>*</b> Document 'select' checkbox should be checked.</div>",
				"document 'select' checkbox.</div><div><b>*</b> Document 'select' checkbox is checked.</div>",
				"Document 'select' checkbox");

		click2(worktransfer_Submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if e-sign is configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit Button");
		TimeUtil.shortWait();

		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(ConfigsReader.getPropValue("Reviewer1PWD"))) {

			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Reviewer1PWD"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

			System.out.println("Successfully entered Work Transfer Initiator password: ");
		} else {
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		}

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Work Transfer Registration Initiated along with Work Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Work Transfer Registration Initiated along with Work Transfer Unique Code and Done button.</div>",
				"Proceed button");

		TimeUtil.mediumWait();

//		saveUniqueCode(driver, Confirmationtext);

		mainDocUniqueCode = Confirmationtext.getText().split(": ")[1];
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Done button");
	}

	// ..................... // WorkTramsfer Approval
	// //................................................................................................

	public void Worktransferapproval_310V(HashMap<String, String> testData) {

		TimeUtil.shortWait();

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagermenuApproval_AC.getValue(),
				CommonStrings.DocumentManagermenuApproval_AR.getValue(), "document Manager Menu");

		click2(approvalmenu, CommonStrings.WorkTranferApproval_DC.getValue(),
				CommonStrings.WorkTranferApproval_AC.getValue(), CommonStrings.WorkTranferApprpval_AR.getValue(),
				"Approval Menu");

		click2(worktransfermenu, "Click on Work Transfer Menu.",
				"<div><b>*</b> Work Transfer Menu should be clicked.</div><div><b>*</b> Work Transfer Registration Approval screen should be displayed.</div>",
				"Work Transfer Menu.</div><div><b>*</b> Work Transfer Registration Approval screen is displayed.</div>",
				"Work Transfer Approval");
		switchToBodyFrame(driver);
		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");

		TimeUtil.mediumWait();

		click2(dropdownsearchbyuniquecode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option");

		TimeUtil.mediumWait();
		dropdownsearchbyuniquecodetextbox.clear();
		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.",mainDocUniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed into Unique Code textbox</div>",
				"Unique Code.</div>", "Unique Code textbox");
		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(documentuniquecodevalue, "Click on Documnet Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Work Transfer Registartion Approval screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Work Transfer Registartion Approval screen is displayed.</div>",
				"Document Unique Code value");

		scrollToViewElement(finalstatusinitiatedlabel);

		scrollToViewElement(radiobuttonApprove);

		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");

		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");

		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		TimeUtil.shortWait();

		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",
				testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered.</div><div><b>*</b> Remarks/Reasons should be displayed into Remarks/Reasons textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");

		click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");

		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Work Transfer Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Work Transfer Registration Approval screen is displayed.</div>",
				"Add button");

		click2(submitlabel, "Click Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");

		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		if (signedByUsername.getAttribute("value").split("\\.")[0]
				.equalsIgnoreCase(testData.get("workTransferApproverUser"))) {

			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		} else {
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		}

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Work Transfer Registration Approved along with Work Transfer Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Work Transfer Registration Approved along with Work Transfer Unique Code and Done button.</div>",
				"Proceed button");

		TimeUtil.mediumWait();

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*<b> Document Transfer Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Transfer Approval Tasks screen is displayed.</div>",
				"Done button");
	}

	// ----------Audit Trails----------//

	@FindBy(xpath = "//span[text()='Work Transfer ']/parent::div[@class='sub-page-layout-header-title']")
	WebElement auditTrailPageTitle;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div[@class='audit-revision-region-main']")
	WebElement auditTrailRevisionReg;

	@FindBy(xpath = "//label[@class='title-heading' and contains(text(), 'Unique Code')]")
	WebElement auditTrailUniqueCodeField;

	@FindBy(xpath = "//label[@class='title-heading' and contains(text(), 'Unique Code')]/following-sibling::span[@class='audit-value NOChangeOldValCls']")
	WebElement auditTrailUniqueCodeValue;

	@FindBy(xpath = "//label[@class='title-heading' and contains(text(), 'Transfer From')]")
	WebElement auditTrailTransferFromField;

	@FindBy(xpath = "//label[@class='title-heading' and contains(text(), 'Transfer From')]/following-sibling::span[@class='audit-value NOChangeOldValCls']")
	WebElement auditTrailTransferFromValue;

	@FindBy(xpath = "//label[@class='title-heading' and contains(text(), 'Transfer To')]")
	WebElement auditTrailTransferToField;

	@FindBy(xpath = "//label[@class='title-heading' and contains(text(), 'Transfer To')]/following-sibling::span[@class='audit-value NOChangeOldValCls']")
	WebElement auditTrailTransferToValue;

	// Document List
	@FindBy(xpath = "//label[@class='title-heading' and text()='Document List']")
	WebElement auditTrailDocumentListField;

	@FindBy(xpath = "//table[@class='table']/tbody//th[text()='Document Unique Code']")
	WebElement auditTrailDocUniqueCode;

	@FindBy(xpath = "//table[@class='table']/tbody//td[1]")
	WebElement auditTrailDocUniqueCodeValue;

	@FindBy(xpath = "//table[@class='table']/tbody//th[text()='Document Title']")
	WebElement auditTrailDocTitle;

	@FindBy(xpath = "//table[@class='table']/tbody//td[2]")
	WebElement auditTrailDocTitleValue;

	@FindBy(xpath = "//table[@class='table']/tbody//th[text()='Version No.']")
	WebElement auditTrailversionNo;

	@FindBy(xpath = "//table[@class='table']/tbody//td[3]")
	WebElement auditTrailVersionNoValue;

	@FindBy(xpath = "//table[@class='table']/tbody//th[text()='Status']")
	WebElement auditTrailStatus;

	@FindBy(xpath = "//table[@class='table']/tbody//td[4]")
	WebElement auditTrailStatusValue;

	@FindBy(xpath = "//table[@class='table']/tbody//th[text()='Select']")
	WebElement auditTrailSelect;

	@FindBy(xpath = "//table[@class='table']/tbody//td[5]")
	WebElement auditTrailSelectValue;

	@FindBy(xpath = "//span[text()='Events']")
	WebElement auditTrailEventSection;

	@FindBy(xpath = "//p[text()='Initiated']")
	WebElement auditTrailInitiatedTransaction;

	@FindBy(xpath = "//p[text()='Initiated']/following-sibling::p[@id='approve-name-1-0']")
	WebElement auditTrailInitiatedBy;

	@FindBy(xpath = "//p[text()='Initiated']/following-sibling::p[@id='approve-date-1-0']")
	WebElement auditTrailInitiatedDate;

	@FindBy(xpath = "//p[text()='Initiated']/following-sibling::p[@id='progress-reports-1-0']")
	WebElement auditTrailInitiatedRemarksReasons;

	@FindBy(xpath = "//p[text()='Approved']")
	WebElement auditTrailApprovedTransaction;

	@FindBy(xpath = "//p[text()='Approved']/following-sibling::p[@id='approve-name-1-1']")
	WebElement auditTrailApproveddBy;

	@FindBy(xpath = "//p[text()='Approved']/following-sibling::p[@id='approve-date-1-1']")
	WebElement auditTrailApprovedDate;

	@FindBy(xpath = "//p[text()='Approved']/following-sibling::p[@id='progress-reports-1-1']")
	WebElement auditTrailApprovedRemarksReasons;

	@FindBy(xpath = "//span[text()='No. of Approvals Required:']/child::span[@id='approve-status1']")
	WebElement actualApprovalsRequired;

	@FindBy(xpath = "//span[text()='No. of Approvals Completed:']/child::span[@id='approve-status-span']")
	WebElement actualApprovalsCompleted;

	String initiatedByUserName = ConfigsReader.getPropValue("InitiatorID");

	public void Worktransfer_AuditTrails_310V(HashMap<String, String> testData) {

		String approvedByUserName = testData.get("workTransferApproverUser");

		TimeUtil.shortWait();

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(documentManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div><div><b>*</b> Audit Trails Menu Should be displayed.</div>",
				"Document Manager Menu.</div><div><b>*</b> Audit Trails Menu is displayed.</div>",
				"Document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		scrollToViewElement(worktransfer_Audittrailsmenu);

		click2(worktransfer_Audittrailsmenu, CommonStrings.DocumentmanagerworktransferAudittrails_DC.getValue(),
				CommonStrings.DocumentmanagerworktransferAudittrails_AC.getValue(),
				CommonStrings.DocumentmanagerworktransferAudittrails_AR.getValue(), "Audit Trails Menu");

		scrollToViewElement(worktransfer_Worktransfermenu);

		click2(worktransfer_Worktransfermenu, "Click on Work Transfer Menu.",
				"<div><b>*<b> Work Transfer Menu should be clicked.</div><div><b>*</b> Work Transfer Audit Trails screen should be displyed.</div>",
				"Work Transfer Menu.</div><div><b>*</b> Work Transfer Audit Trails screen is displyed.</div>",
				"Work Transfer Menu");

		switchToBodyFrame(driver);

		click2(dropdowndSearchBy, CommonStrings.WorkTranferApprovalSearchby_DC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AC.getValue(),
				CommonStrings.WorkTranferApprovalSearchby_AR.getValue(), "Search By Dropdown");

		click2(dropdownsearchbyuniquecode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Unique Code option");

		sendKeys(dropdownsearchbyuniquecodetextbox, "Enter valid Unique Code into Unique Code textbox.",
				mainDocUniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed into Unique Code textbox</div>",
				"Unique Code.</div>", "Unique Code textbox");

		click2(buttonApply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(aduit_documentuniquecodevalue, "Click on Unique Code vale.",
				"<div><b>*</b> Unique Code value should be clicked.</div><div><b>*</b> 'Work Transfer - Audit Trails' screen should be displayed with all the details.</div>",
				"Unique Code value.</div><div><b>*</b> 'Work Transfer - Audit Trails' screen should be displayed with all the details.</div><div><b>*</b> Verify all the details.</div>",
				"Unique Code value.");

		driver.switchTo().frame(0);

		verifyExactCaption(auditTrailPageTitle, "Work Transfer   -   Audit Trails", "Page Title");

		verifyExactCaption(auditTrailRevisionReg, "Revision No.: 0 - Registration", "Revision No. - Registration");

		verifyExactCaption(auditTrailUniqueCodeValue, WorkTransfer_Reg_APP_Audit_310V.mainDocUniqueCode, "Unique Code");

		verifyExactCaption(auditTrailTransferFromValue, testData.get("transferFromUsername"), "Transfer From");

		verifyExactCaption(auditTrailTransferToValue, testData.get("transferToUsername"), "Transfer To");

		// Document List
		verifyExactCaption(auditTrailDocUniqueCodeValue, Document_PreparationRequestFlow_0R1A_310.initMainDocUniqueCode,
				"Document Unique Code");

		verifyExactCaption(auditTrailDocTitleValue, testData.get("documenttitle"), "Document Title");

		verifyExactCaption(auditTrailVersionNoValue, testData.get("versionNumber"), "Version No.");

		if (auditTrailStatusValue.getText().equals("Under Preparation Request Approval")) {
			verifyExactCaption(auditTrailStatusValue, "Under Preparation Request Approval", "Status");
		} else {
			verifyExactCaption(auditTrailStatusValue, "Under Preparation Request Re-Initiation", "Status");
		}

		scrollToViewElement(finalstatusinitiatedlabel);

		// Audit Trail - Event Section
		verifyExactCaption(finalstatusinitiatedlabel, Constants.APPROVED, "Approved");

		// Initiated
		verifyExactCaption(auditTrailInitiatedTransaction, Constants.INITIATED, "Initiated");

		verifyCaptionContains(auditTrailInitiatedBy,
				initiatedByUserName.substring(0, 1).toUpperCase() + initiatedByUserName.substring(1), "Initiated By");

		verifyCaptionContains(auditTrailInitiatedDate, currentDate, "Initiated Date");

		verifyExactCaption(auditTrailInitiatedRemarksReasons, "---", "Initiated Remarks/Reasons");

		verifyExactCaption(auditTrailInitiatedTransaction, Constants.INITIATED, "Initiated");

		// Approved
		verifyExactCaption(auditTrailApprovedTransaction, Constants.APPROVED, "Approved");

		verifyCaptionContains(auditTrailApproveddBy,
				approvedByUserName.substring(0, 1).toUpperCase() + approvedByUserName.substring(1), "Approved By");

		verifyCaptionContains(auditTrailApprovedDate, currentDate, "Approved Date");

		verifyExactCaption(auditTrailApprovedRemarksReasons, testData.get("approved"), "Approved Remarks/Reasons");

		scrollToViewElement(workTransfer_Audittrailscrossbutton);

		click2(workTransfer_Audittrailscrossbutton, "Click on Audit Trails Close(X) icon.",
				"<div><b>*</b> Audit Trails Close(X) icon should be clicked.</div><div><b>*</b> Work Transfer Audit Trails screen should be displayed.</div>",
				"Audit Trails Close(X) icon.</div><div><b>*</b> Work Transfer Audit Trails screen is displayed.</div>",
				"Audit Trails Close(X) icon");
	}
}
