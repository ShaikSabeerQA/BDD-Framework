package com.Automation.Pages.EForm_Flow_320;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Register_WorkAllocation_320 extends ActionEngine {

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuEformManager)
	WebElement eformManagerMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/preceding-sibling::a[text() = 'Audit Trails']")
	WebElement auditTrailsMenu;
	@FindBy(id = "DMS_E-Form Manager_Audit Trails_MENU0101")
	WebElement workAllocationMenuAudiTrails;

	@FindBy(xpath = "//div[@id='pageTitle']/parent::div/parent::div")
	WebElement WorkAllcationLabelAudit;


	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountClsaudit;
	
	@FindBy(xpath = "//tr[@class = 'clickRow odd']/td[1]")
	WebElement slectingCodecaption;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;

	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement WorkAllocationauditlbl;

	

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement txtBoxRecPerPage;
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	@FindBy(id = "PageNo")
	WebElement txtBoxPageNo;

	
	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Initiated Between']")
	WebElement docsearchByInitiatedBetween;
	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;
	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;
	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Unique Code']")
	WebElement docsearchByCodeCaption;

	@FindBy(id = "SrhUniqueCode")
	WebElement controlnametextbox;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/preceding-sibling::a[text() = 'Initiate']")
	WebElement initiateMenu;

	@FindBy(xpath = "//a[@id='DMS_E-Form Manager_Initiate_MENU0101']")
	WebElement workAllocationMenu;

	@FindBy(xpath = "//span[@id = 'SubTitle']/parent::div/parent::div")
	WebElement lbeworkReg;

	@FindBy(xpath = "//button[@id='btnModal_WorkAllocationMapping_WrkAlcDocTyp']")
	WebElement addbutton;




	@FindBy(xpath = "//div[@id='WorkAllocationStage_0']//span[contains(@class,'caliber-sub-title-1')][normalize-space()='Work Allocation Controls List']")
	WebElement lbworkallocation;

	@FindBy(id = "//div[@id = 'WorkAllocationMapping_WrkAlcDocTypquick-search-div']/descendant::input[@class='form-control caliber-textbox']")
	WebElement clientSearch_txtBox_wam;

	@FindBy(xpath = "//span[@id='WorkAllocationMapping_WrkAlcDocTypbtnAdvSearch']")
	WebElement advanceSearchBtn_Wam;

	@FindBy(xpath = "//div[@id = 'WorkAllocationMapping_WrkAlcDocTyp_filterpanel']/descendant::label[text() = 'Document Type']")
	WebElement lbDocumentType;

	@FindBy(xpath = "//input[@id='WorkAllocationMapping_WrkAlcDocTyp_FindTxt']")
	WebElement documentTypeTextbox;

	
	@FindBy(xpath = "//input[@id='WorkAllocationMapping_WrkAlcDocTyp_RecordLimit']")
	WebElement recordsLimit;

	@FindBy(xpath = "//input[@id='WorkAllocationMapping_WrkAlcDocTyp_DisplayBtn']")
	WebElement applyButton_wam;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::td[1]/input")
	WebElement radioButton_wam;

	@FindBy(xpath = "//button[@id='WorkAllocationMapping_WrkAlcDocTyp_selectBtn']")
	WebElement addButton_wam;

	@FindBy(xpath = "//span[@id='WorkAllocationMapping_WrkAlcDocTyp_CloseBtn']")
	WebElement crossIcon_Wam;

	@FindBy(id = "btnModal_WorkAllocationStage_0")
	WebElement addbuttonafterPreparationinitation;

	@FindBy(id = "WorkAllocationStage_0btnAdvSearch")
	WebElement afterPreparationAdvancesearch;

	@FindBy(id = "WorkAllocationStage_1btnAdvSearch")
	WebElement afterPreparationApprovalAdvancesearch;

	@FindBy(id = "WorkAllocationStage_2btnAdvSearch")
	WebElement afterPublishApprovalAdvancesearch;
	@FindBy(id = "WorkAllocationStage_3btnAdvSearch")
	WebElement afterPrintRequestApprovalAdvancesearch;
	@FindBy(id = "WorkAllocationStage_4btnAdvSearch")
	WebElement afterPrintAdvancesearch;

	@FindBy(id = "WorkAllocationMapping_WrkAlcPrintTypebtnAdvSearch")
	WebElement afterPrintTypeAdvancesearch;

	@FindBy(xpath = "//span[text() = 'Print Types']")
	WebElement printTypelabel;

	@FindBy(xpath = "//span[@class = 'select2-selection__arrow']")
	WebElement printTypeSearchDropDown;

	@FindBy(xpath = "//li[text() = 'Print Type']")
	WebElement printTypeSearch;

	@FindBy(xpath = "//input[@id='WorkAllocationMapping_WrkAlcPrintType_FindTxt']")
	WebElement printTypefindTextbox;

	@FindBy(xpath = "//input[@id='WorkAllocationMapping_WrkAlcPrintType_DisplayBtn']")
	WebElement printTypeApplyButton;

	@FindBy(id = "WorkAllocationStage_0btnAdvSearch")
	WebElement addbuttonafterPreparationAdvancesearch;
	@FindBy(id = "WorkAllocationStage_0_FindTxt")
	WebElement controlNameTexbox;

	@FindBy(id = "WorkAllocationStage_0_DisplayBtn")
	WebElement afterPreparationInitiation;

	@FindBy(id = "WorkAllocationStage_0btnClientSearch")
	WebElement searchThisPageafterPreparation;

	@FindBy(id = "WorkAllocationStage_0_FindTxt")
	WebElement searchThisPageafterPreparationcontrolname;

	@FindBy(id = "WorkAllocationStage_0_selectBtn")
	WebElement afterPreparationAddButton;
	// -------------------------------------------------
	@FindBy(id = "btnModal_WorkAllocationStage_1")
	WebElement addbuttonafterPreparationApprovalinitation;

	@FindBy(id = "WorkAllocationStage_1_FindTxt")
	WebElement controlNameTexboxApproval;

	@FindBy(id = "WorkAllocationStage_1_DisplayBtn")
	WebElement afterPreparationApprovalInitiation;

	@FindBy(id = "WorkAllocationStage_1btnClientSearch")
	WebElement searchThisPageafterPreparationApproval;

	@FindBy(id = "WorkAllocationStage_1_FindTxt")
	WebElement searchThisPageafterPreparationApprovalcontrolname;

	@FindBy(id = "WorkAllocationStage_1_selectBtn")
	WebElement afterPreparationApprovalAddButton;
	// ---------------------------------------------------

	@FindBy(id = "btnModal_WorkAllocationStage_2")
	WebElement addbuttonafterPublishApprovalinitation;

	@FindBy(id = "WorkAllocationStage_2_FindTxt")
	WebElement controlNameTexboxPublishApproval;

	@FindBy(id = "WorkAllocationStage_2_DisplayBtn")
	WebElement afterPublishApprovalInitiation;

	@FindBy(id = "WorkAllocationStage_2btnClientSearch")
	WebElement searchThisPageafterPublishApproval;

	@FindBy(id = "WorkAllocationStage_2_FindTxt")
	WebElement searchThisPageafterPublishApprovalcontrolname;

	@FindBy(id = "WorkAllocationStage_2_selectBtn")
	WebElement afterPublishApprovalAddButton;

//-----------------------------------------------------------------

	@FindBy(id = "btnModal_WorkAllocationStage_3")
	WebElement addbuttonafterReprintRequestApprovalinitation;

	@FindBy(id = "WorkAllocationStage_3_FindTxt")
	WebElement controlNameTexboxReprintRequestApproval;

	@FindBy(id = "WorkAllocationStage_3_DisplayBtn")
	WebElement afterReprintRequstApprovalInitiation;

	@FindBy(id = "WorkAllocationStage_3btnClientSearch")
	WebElement searchThisPageafterReprintRequestApproval;

	@FindBy(id = "WorkAllocationMapping_WrkAlcPrintTypebtnClientSearch")
	WebElement searchThisPagePrintType;

	@FindBy(xpath = "//button[@class = 'WorkAllocationMapping_WrkAlcPrintTypeAddRemoveBtn btn btn-sm  notselected']")
	WebElement addbuttonPrinttype;

	@FindBy(xpath = "//button[@id='WorkAllocationMapping_WrkAlcPrintType_selectBtn']")
	WebElement addbuttonPrintTy;

	
	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	public static String InitiateWorkallocationType = "";
	public static String TaskTypeCode;

	public static String getwork() {

		return InitiateWorkallocationType;

	}

	
	public static String workallocationCode;
	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpworkallocationName;

	@FindBy(id = "WorkAllocationMapping_WrkAlcPrintType_NewPrintType")
	WebElement txtBxNewprintType;

	@FindBy(id = "PrintTypeSaveBtn_WorkAllocationMapping_WrkAlcPrintType")
	WebElement printTypeSaveButton;
	@FindBy(xpath = "//button[@class = 'toast-close-button']")
	WebElement printTypeRegistedClosePopup;

	@FindBy(id = "WorkAllocationStage_3_FindTxt")
	WebElement searchThisPageafterReprintRequestApprovalcontrolname;

	@FindBy(id = "WorkAllocationStage_3_selectBtn")
	WebElement afterReprintRequestApprovalAddButton;

	@FindBy(id = "WorkAllocationStage_3_DisplayBtn")
	WebElement afterReprintRequestApprovalInitiation;

//-----------------------------------------------------------
	@FindBy(id = "btnModal_WorkAllocationStage_4")
	WebElement addbuttonafterPrint;

	@FindBy(id = "WorkAllocationStage_4_FindTxt")
	WebElement controlNameTexboxPrint;

	@FindBy(id = "WorkAllocationStage_4_DisplayBtn")
	WebElement afterPrintInitiation;

	@FindBy(id = "WorkAllocationStage_4btnClientSearch")
	WebElement searchThisPageafterPrint;

	@FindBy(id = "WorkAllocationStage_4_FindTxt")
	WebElement searchThisPageafterPrintFindtext;

	@FindBy(id = "WorkAllocationStage_4_selectBtn")
	WebElement afterPrintAddButton;

	@FindBy(id = "WorkAllocationStage_4_DisplayBtn")
	WebElement afterPrintInitiationdisplay;

	@FindBy(id = "btnModal_WorkAllocationMapping_WrkAlcPrintType")
	WebElement addbuttonPrintType;

	@FindBy(xpath = "//button[@class = 'toast-close-button']")
	WebElement mdmcloseicon;

	@FindBy(xpath = "//label[text() = 'Document Type']/parent::div/descendant::span")
	WebElement documentType;

	// label[text() = ' After Preparation Initiation']/parent::div/descendant::span

	@FindBy(xpath = "//label[text() = ' After Preparation Initiation']/parent::div/descendant::span")
	WebElement AfterPreparationInitiationaudit;

	@FindBy(xpath = "//label[text() = ' After Preparation Approval']/parent::div/descendant::span")
	WebElement AfterPreparationApproval;

	@FindBy(xpath = "//label[text() = ' After Publish Approval']/parent::div/descendant::span")
	WebElement AfterPublishApprovalaudit;

	@FindBy(xpath = "//label[text() = ' After Print Request Approval']/parent::div/descendant::span")
	WebElement AfterPrintRequestApprovalaudit;

	@FindBy(xpath = "//label[text() = ' After Print']/parent::div/descendant::span")
	WebElement AfterPrint;

	@FindBy(xpath = "//label[text() = ' Print Type']/parent::div/descendant::span")
	WebElement PrintType;

	@FindBy(xpath = "//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6")
	WebElement lblFinalStatusRe_initiate;

	@FindBy(xpath = "//span[@class='inline-block caliber-sub-title-1']")
	WebElement lblEvents;

	@FindBy(xpath = "//p[@class='status-message' and text()='Initiated']")
	WebElement lblInitiated;

	// value initaiated by
	@FindBy(xpath = "//p[text() = 'Initiated']/following-sibling::p[1]")
	WebElement initiated;

	// value initaiated On
	@FindBy(xpath = "//p[text() = 'Initiated']/following-sibling::p[2]")
	WebElement initiatedOn;
	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-0']")
	WebElement initiateddate;

	@FindBy(xpath = "//span[contains(text() , 'Remarks/Reasons')]")
	WebElement lbremarksReasons;

	@FindBy(xpath = "//p[text() = 'Initiated']/following-sibling::p[3]")

	WebElement RemarksReasons;

	@FindBy(xpath = "//span[contains(text() , 'No. of Approvals Required:')]")
	WebElement noOFAppReq;

	@FindBy(xpath = "//span[contains(text(),'No. of Approvals Completed:')]")
	WebElement noOFAppCom;

	@FindBy(xpath = "//div[@class = 'sub-page-layout-header-actions']/span[@class = 'popup-close-button']")
	WebElement closeButton;
	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/child::li/child::div[@class = 'arrow-left position-absolute']/following-sibling::a[text() = 'Field Item Initiation']")
	WebElement fieldItemInitationMenu;
	
	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement label_FieldItemsRegistrationicon;
	@FindBy(id = "select2-CtrlTypeDdl-container")
	WebElement controlTypedropdown;

	@FindBy(xpath = "//label[text() = ' Control Type ']")
	WebElement controlTypeLabel;
	@FindBy(xpath = "//span[@id = 'select2-CtrlTypeDdl-container']")
	WebElement docsearchByCT;
	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'PopUp']")
	WebElement ddAppPopUP;
	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'DropDown List']")
	WebElement ddAppDDL;
	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'CheckBox List']")
	WebElement ddAppCBL;

	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'RadioBtn List']")
	WebElement ddAppRBL;

	@FindBy(xpath = "//ul[@id = 'select2-CtrlTypeDdl-results']/li[text() = 'Work Allocation User Group Type2']")
	WebElement ddAppWAUG;
	@FindBy(xpath = "//table[@id = 'FieldsListTbl']/descendant::th[contains(text(), 'Field Name')]")
	WebElement lbFieldName;
	@FindBy(xpath = "//table[@id = 'FieldsListTbl']/descendant::th[contains(text(), 'Field Status')]")
	WebElement lbFieldStatus;
	@FindBy(xpath = "//table/descendant::tr[contains(@id,'field')][last()]")
	WebElement commonField;

	@FindBy(xpath = "//label[contains(text(), 'Field Name')]")
	WebElement lbFieldNam;

	@FindBy(xpath = "//label[text()=' Field Name ']/following::div[1]")
	WebElement FieldNam;
	@FindBy(xpath = "//label[contains(text(), ' Item Name' )]")
	WebElement lbItemNam;

	@FindBy(xpath = "//input[@name = 'ControlConfiguration.FieldItemName']")
	WebElement itemNameTextbox;

	@FindBy(name = "ControlConfiguration.SeqNo")
	WebElement sequenceId;

	@FindBy(name = "ControlConfiguration.WrkitemDesc")
	WebElement WorkDescription;

	@FindBy(id = "btnModal_ControlConfiguration_CntrlCnfgUsrGrp")
	WebElement addItem_userGroup;

	@FindBy(xpath = "(//parent::span[@id='pageTitle'])[1]/child::span[contains(text(),'User Group List')]")

	WebElement label_UserGroupListScreenName;

	@FindBy(xpath = "//label[text()='Search By']")

	WebElement lblSearchBy;

	@FindBy(xpath = "//span[text() = 'User Group List']")
	WebElement lb_UserGroupList;

	@FindBy(xpath = "//th[text() = 'Unique Code']")
	WebElement lb_UniqueCode;

	@FindBy(xpath = "//th[text() = 'Name']")
	WebElement lb_Name;

	@FindBy(xpath = "//a[contains(text(), 'INC_SK_Group')]/preceding-sibling::input")
	WebElement radio_Button;

	@FindBy(xpath = "//a[contains(text(), 'INC_SK_Group')]")
	WebElement userGroupUniquecodeHyperLink;

	@FindBy(xpath = "//span[text() = 'User List']")
	WebElement lbuserList;

	@FindBy(xpath = "//div[@id = 'UserGroupDetBody']/descendant::thead")
	WebElement lbuserName_Role;

	@FindBy(id = "UserGroupDetcancelBtn")
	WebElement close_Button;
	@FindBy(id = "ControlConfiguration_CntrlCnfgUsrGrp_CloseBtn")
	WebElement close_buttton;

	@FindBy(id = "ControlConfiguration_CntrlCnfgUsrGrpbtnClientSearch")
	WebElement searchThisPage;

	@FindBy(xpath = "//input[@placeholder='Search This Page']")
	WebElement txtBxSearchThisPage;

	@FindBy(id = "btnClientSearch")
	WebElement buttonClientSearch;

	@FindBy(xpath = "//div[@id = 'UserGroupDetBody']/descendant::tbody")
	WebElement userName_Role;

	@FindBy(id = "btnSubmit_1")
	WebElement submitButton;

	// table[@class = 'table dataTable ']/descendant::tr[1]

	@FindBy(xpath = "//table[@class = 'table dataTable ']/descendant::tr[1]")
	WebElement labelItemName_Status;

	@FindBy(xpath = "(//table[@class='table dataTable ']/descendant::tr[last()]/td)[1]")
	WebElement labelItemName;

	@FindBy(xpath = "(//table[@class='table dataTable ']/descendant::tr[last()]/td)[2]/label[1]")
	WebElement activeStatusHyperLink;
	@FindBy(xpath = "(//table[@class='table dataTable ']/descendant::tr[last()]/td)[2]/label[2]")
	WebElement lbInactiveStatus;

	@FindBy(xpath = "//div[text() = 'Updated Successfully']")
	WebElement updatedStatus;

	@FindBy(xpath = "//button[@class = 'toast-close-button']")
	WebElement popcloaseButton;
	// work allocation
	@FindBy(id = "ControlConfiguration_FieldItemName")
	WebElement itemNametextbox;

	@FindBy(id = "ControlConfiguration_SeqNo")
	WebElement sequenceIdtextbox;

	@FindBy(id = "btnModal_ControlConfiguration_CntrlCnfgUsrGrp")
	WebElement userGroupbutton;

	@FindBy(xpath = "//span[text()='User Group List']")
	WebElement label_UserGroupListicon;

	@FindBy(xpath = "//th[text() = 'Unique Code']")
	WebElement uniqueCodelabel;
	@FindBy(xpath = "//th[text() = 'Name']")
	WebElement namelabel;

	// advanced search button
	@FindBy(id = "ControlConfiguration_CntrlCnfgUsrGrpbtnAdvSearch")
	WebElement btnAdvancedSearch;

	@FindBy(id = "ControlConfiguration_CntrlCnfgActivitybtnClientSearch")
	WebElement btnAdvancedSearchActivity;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	@FindBy(xpath = "//div[@id = 'ControlConfiguration_CntrlCnfgUsrGrp_filterpanel']/descendant::label[text()='Search By']")
	WebElement labelSearchBy;

	@FindBy(xpath = "//span[@class= 'select2-selection__arrow']")
	WebElement ddSearchBy;

	// Activity

	@FindBy(xpath = "//span[text() = 'Activity Details Form List']")
	WebElement lbActivityDetailsFormList;

	@FindBy(xpath = "//span[@id='select2-ControlConfiguration_CntrlCnfgActivity_selectDdl-container']/following-sibling::span")
	WebElement ddSearchByActivity;

	@FindBy(xpath = "//li[text() = 'Activity Details Form']")
	WebElement ActivityDetails;

	@FindBy(xpath = "//li[text()  = 'Review/Approval Workflow']")
	WebElement reviewApproval;

	@FindBy(xpath = "//div[@id = 'ControlConfiguration_CntrlCnfgActivity_filterpanel']/descendant::label[text() = 'Find']")
	WebElement findLabel1;

	@FindBy(id = "ControlConfiguration_CntrlCnfgActivity_FindTxt")
	WebElement findTextBoxActivity;
	@FindBy(xpath = "//input[@class = 'select2-search__field']")
	WebElement searchByTextbox;

	@FindBy(xpath = "//input[@id = 'ControlConfiguration_CntrlCnfgActivity_RecordLimit']/preceding-sibling::label[text() = 'Records Limit']")
	WebElement recordsLimitActivitylb;

	@FindBy(xpath = "//input[@id = 'ControlConfiguration_CntrlCnfgActivity_RecordLimit']")
	WebElement recordsLimitActivity;
	@FindBy(xpath = "//li[text() = 'Unique Code']")
	WebElement uniqueCode;

	@FindBy(xpath = "//li[text() = 'Name']")
	WebElement Name;

	// apply button
	@FindBy(xpath = "ControlConfiguration_CntrlCnfgUsrGrp_DisplayBtn")
	WebElement btnApplyApp;

	@FindBy(xpath = "//div[@id = 'ControlConfiguration_CntrlCnfgUsrGrp_filterpanel']//label[text() = 'Find']")
	WebElement findLabel;

	@FindBy(id = "ControlConfiguration_CntrlCnfgUsrGrp_FindTxt")
	WebElement findTextBox;
	@FindBy(id = "ControlConfiguration_CntrlCnfgActivity_FindTxt")
	WebElement findTextbox;

	@FindBy(xpath = "//input[@id = 'ControlConfiguration_CntrlCnfgUsrGrp_RecordLimit']/preceding-sibling::label")
	WebElement lbRecordsLimit;

	@FindBy(xpath = "//input[@id = 'ControlConfiguration_CntrlCnfgActivity_RecordLimit']/preceding-sibling::label")
	WebElement lbRecordslimit;

	@FindBy(xpath = "//input[@id = 'ControlConfiguration_CntrlCnfgUsrGrp_RecordLimit']")
	WebElement defaultRecordsLimit;

	@FindBy(xpath = "//input[@id = 'ControlConfiguration_CntrlCnfgActivity_RecordLimit']")
	WebElement defaultRecordslimit;
	@FindBy(id = "ControlConfiguration_CntrlCnfgUsrGrp_DisplayBtn")
	WebElement applyButton;
	@FindBy(id = "ControlConfiguration_CntrlCnfgActivity_DisplayBtn")
	WebElement applybutton_Activity;

	@FindBy(id = "ControlConfiguration_CntrlCnfgActivitybtnClientSearch")
	WebElement SearcthThisPage_Activity;

	@FindBy(xpath = "//table[@id = 'eformListTab']/descendant::td[1]")
	WebElement activityDetailsFormlb;
	@FindBy(xpath = "//table[@id = 'eformListTab']/descendant::td[2]")
	WebElement reviewApprovallb;

	@FindBy(id = "ControlConfiguration_CntrlCnfgActivity_FindTxt")
	WebElement txtBxSearchThisPage_Activity;

	@FindBy(xpath = "//button[contains(text(), ' Review-WF-SK')]")
	WebElement review_Approval_Hyperlink;

	@FindBy(xpath = "//span[text() = 'Workflow Details']")
	WebElement lbWorkflowDetails;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant::tr[1]")
	WebElement noOFReviews;

	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant::tr[2]")
	WebElement noOFApprovals;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant::tr[3]")
	WebElement approvalGroupListlb;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant::tr[4]")
	WebElement userGroupCodelabel;
	@FindBy(xpath = "//table[@class = 'table dataTable']/thead")
	WebElement userName_Rolelabel;
	@FindBy(xpath = "//table[@class = 'table dataTable']/thead/following-sibling::tbody")
	WebElement userName_RoleWorkFlow;

	@FindBy(xpath = "//span[text() = 'Workflow Details']")
	WebElement workflowDetailslb;

	@FindBy(xpath = "//tbody")
	WebElement ActivityDetailsform;

	// table[@id = 'ControlConfiguration_CntrlCnfgUsrGrpUserDetListTab']/thead
	@FindBy(xpath = "//table[@id = 'ControlConfiguration_CntrlCnfgUsrGrpUserDetListTab']/thead")
	WebElement uniquecode_namelb;
	@FindBy(xpath = "//li[text() = 'Name']")
	WebElement name;

	@FindBy(id = "select2-SearchType-container")
	WebElement docsearchByDD;
	@FindBy(xpath = "//table[@id='ControlConfiguration_CntrlCnfgUsrGrpUserDetListTab']/tbody/child::tr/child::td/child::input")
	WebElement radiobutton;
	@FindBy(name = "recordSelection")
	WebElement radioButton;
	// nuser group hyperlink
	@FindBy(xpath = "//a[@id='UserGrpDetBtn_0 callmodal']")
	WebElement uniquecodehyperlink;
	@FindBy(xpath = "//span[text() = 'User List']")
	WebElement lbUserList;
	@FindBy(xpath = "//table[@class = 'table dataTable']/thead/tr")
	WebElement lbUsergroup_Username_Role;
	@FindBy(xpath = "//div[@id='UserGroupDetBody']/descendant::td[1]")
	WebElement Usergroup_Username_Role;
	@FindBy(xpath = "//div[@id='UserGroupDetBody']/descendant::td[2]")
	WebElement Usergroup_Role;

	@FindBy(id = "UserGroupDetcancelBtn")
	WebElement Close_Button_User_List;

	@FindBy(id = "WorkFlowDetcancelBtn")
	WebElement Close_Button_User_List_Workflow;

	@FindBy(xpath = "//input[@class = 'radioCls margin-right-10 caliber-labeled-option']")
	WebElement radio_Button_Activity_Details;

	@FindBy(id = "ControlConfiguration_CntrlCnfgActivity_selectBtn")
	WebElement add_Button_Activity_Details;

	@FindBy(xpath = "//input[@class = 'radioCls margin-right-10 caliber-labeled-option']")
	WebElement radio_Button_UserGroup;

	@FindBy(id = "ControlConfiguration_CntrlCnfgUsrGrp_selectBtn")
	WebElement add_Button_UserGroup;

	@FindBy(id = "ControlConfiguration_CntrlCnfgUsrGrp_cancelBtn")
	WebElement cancel_Button_UserGroup;

	// cancel button Activity

	@FindBy(id = "ControlConfiguration_CntrlCnfgActivity_cancelBtn")
	WebElement cancel_Button_Activity;

	// Work Description Text box

	@FindBy(id = "ControlConfiguration_WrkitemDesc")
	WebElement workDescriptionTextbox;

	// work Type drop down

	@FindBy(xpath = "//span[@aria-labelledby = 'select2-WrkTypeDDl-container']/child::span[@class = 'select2-selection__arrow']")
	WebElement workTypeDropdown;

	@FindBy(xpath = "//span[@class = 'select2-search select2-search--dropdown']/input[@class  = 'select2-search__field']")
	WebElement workTypeSearchBox;

	// priority drop down
	@FindBy(xpath = "//span[@aria-labelledby = 'select2-ControlConfiguration_PriorityDDL-container']/child::span[@class = 'select2-selection__arrow']")
	WebElement prioritydropdown;

	// ul[@id = 'select2-ControlConfiguration_PriorityDDL-results']/li[text() =
	// 'High']

	@FindBy(xpath = "//ul[@id = 'select2-ControlConfiguration_PriorityDDL-results']/li[text() = 'High']")
	WebElement priority_High;
	// Standard Duration

	@FindBy(id = "ControlConfiguration_DayDuration")
	WebElement StandardDurationTextbox;

	// Work Dependency

	@FindBy(id = "ControlConfiguration_WrkDependency")
	WebElement workDependencyTextbox;

	@FindBy(id = "btnSubmit_1")
	WebElement submitButtonField;
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUptaskname;

	@FindBy(xpath = "//a[@data-target = '#UserGroupDetailsModal']")
	WebElement lbUsername_Role;
	@FindBy(xpath = "//button[@data-target='#WorkFlowDetailsModal']")
	WebElement uniquecodehyperLink;
	@FindBy(id = "WorkFlowDetBtn_33")
	WebElement ReviewApprovalhyperlink;

	@FindBy(xpath = "//td[contains(text(),'1 user Ug')]")
	WebElement userGrouplabel;
	

	@FindBy(xpath = "//span[@id='select2-WrkTypeDDl-container']")
	WebElement workTypeDropDown;

	@FindBy(xpath = "//input[@class = 'select2-search__field']")
	WebElement workTypeDropDownTextbox;

	@FindBy(xpath = "//ul[@id = 'select2-WrkTypeDDl-results']/li[text()= 'CFT E-Form']")
	WebElement workType;

	// Activity details form
	@FindBy(xpath = "//button[@id='btnModal_ControlConfiguration_CntrlCnfgActivity']")
	WebElement activtyDetailsForm;

	@FindBy(xpath = "//span[text() = 'Activity Details Form List']")
	WebElement activtyDetailsFormlistlb;

	@FindBy(id = "ControlConfiguration_CntrlCnfgActivitybtnAdvSearch")
	WebElement AdvanceSearch_Activity;


	String Currentdate = getCurrentDate("dd-MMM-yyyy");

	public static String NewPrintType = "";

	public static String getTaskName() {
		return NewPrintType;
	}

	public static void setPrintType(String newprinttype) {
		NewPrintType = newprinttype;
	}
	public static String Itemname = "";

	public static void setItemname(String itemname) {
		Itemname = itemname;
	}

	public static String getItemName() {
		return Itemname;
	}
	public static String getworkdescription() {
		return Itemname;
	}
	public static String SequenceId = "";

	public static void setSequenceId(String sequenceid) {
		SequenceId = sequenceid;
	}

	public static String getSequenceId() {
		return SequenceId;
	}


	public void registerworkalloc(HashMap<String, String> testdata) throws Throwable {

		ESign esign = PageFactory.initElements(driver, ESign.class);
		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES"))

			s = TextUtils.randomNumber(1);
		setPrintType(NewPrintType = testdata.get("TaskNameTextbox") + s);
		setItemname(Itemname = testdata.get("ItemNameTextbox") + s);
		setItemname(SequenceId = testdata.get("SequenceIDTextbox") + s);

	//	TimeUtil.mediumWait();
		// waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");

		highLightEle(driver, eformManagerMenu, "eform manager", test);

		click4(eformManagerMenu,
				"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
				"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
				"Eform Manager Menu");
		highLightEle(driver, initiateMenu, "Initiate", test);
		click4(initiateMenu,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Field Item Initiation menu should be available.</div>",
				"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Field Item Initiation menu is available.</div>",
				"Initiate menu");
		highLightEle(driver, fieldItemInitationMenu, "fieldItemInitation", test);

		click4(fieldItemInitationMenu,

				"<div><b>*</b>Field Items Registration Initiation screen should be displayed.</div>",

				"<div><b>*</b> Field Items Registration Initiation screen is displayed.</div>", "fieldItemInitation");

		switchToBodyFrame(driver);
		highLightEle(driver, label_FieldItemsRegistrationicon, "ControlConfigurationRegistrationicon", test);

		highLightEle(driver, label_FieldItemsRegistrationicon, "Control ConfiguratonRegistration", test);

		click4(controlTypedropdown,
				"<div><b>*</b> Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options should be displayed.</div>",
				"<div><b>*</b>Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options are displayed.",
				"ControlTypeDropDown");

		click4(ddAppWAUG,
				"<div><b>*</b> Field Name & Field Status labels should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>",
				"<div><b>*</b> Field Name & Field Status labels should be displayed .</div> <div><b>*</b>Work Allocation User Group Type2.</div>",
				"Work Allocation User Group Type2");
		TimeUtil.shortWait();
		scrollToViewElement(commonField);

		click4(commonField,
				"<div><b>*</b> Field Items Registrations should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>",
				"<div><b>*</b> Field Name Registrations labels should be displayed .</div> <div><b>*</b>DropDown List .</div>",
				"Field Items Registration");

		highLightEle(driver, FieldNam, "FieldName", test);
		
		sendKeys(itemNameTextbox, "<div><b>*</b> Enter valid Item name into ‘Item Name' textbox.",testdata.get("invaliddata"),
				"<div><b>*</b> Item name Should be entered.</di><div><b>*</b>"
						+ "Records should be displayed based on the search criteria.</div>",
				"Item Name.</div>", "Control Name textbox");

		sendKeys(sequenceId, "<div><b>*</b> Enter valid Sequence Id  into ‘Sequence Id' textbox.",testdata.get("invaliddata"),
				"<div><b>*</b> Sequence Id  Should be entered.</di><div>", "SequenceID Text box", "SequenceId");


		sendKeys(itemNameTextbox, "<div><b>*</b> Enter valid Item name into ‘Item Name' textbox.", Itemname,
				"<div><b>*</b> Item name Should be entered.</di><div><b>*</b>"
						+ "Records should be displayed based on the search criteria.</div>",
				"Item Name.</div>", "Control Name textbox");

		sendKeys(sequenceId, "<div><b>*</b> Enter valid Sequence Id  into ‘Sequence Id' textbox.", SequenceId,
				"<div><b>*</b> Sequence Id  Should be entered.</di><div>", "SequenceID Text box", "SequenceId");

		click4(addItem_userGroup,
				"The UserGroup Add Item should be clicked." + "</div>"
						+ "<div><b>*</b> ‘User Group List’ window should be displayed." + "</div>"
						+ "<div><b>*</b>  The screen contains unique code’ and ‘Name.’",
				"‘User Group List’ window should be displayed." + "</div>"
						+ "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>"
						+ "<div><b>*</b> The screen contains unique code’ and ‘Name’",
				"Add item");

		highLightEle(driver, lb_UserGroupList, "lb_UserGroupList", test);

		click4(cancel_Button_UserGroup,
				"The Cancel button should be clicked." + "</div>"
						+ "<div><b>*</b> Field Items Registration screen’ window should be displayed.",
				"Field Items Registration screen’ window should be displayed." + "</div>"
						+ "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>"
						+ "<div><b>*</b> The screen contains unique code’ and ‘Name’",
				"Field Items Registration");

		click4(addItem_userGroup,
				"The UserGroup Add Item should be clicked." + "</div>"
						+ "<div><b>*</b> ‘User Group List’ window should be displayed." + "</div>"
						+ "<div><b>*</b>  The screen contains unique code’ and ‘Name.’",
				"‘User Group List’ window should be displayed." + "</div>"
						+ "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>"
						+ "<div><b>*</b> The screen contains unique code’ and ‘Name’",
				"Add item");
		// ------------------------------------search------------------------
		click4(btnAdvancedSearch, "The Advance Search should be clicked." + "</div>"
				+ "<div><b>*</b> ‘User Group List’ window should be displayed." + "</div>"
				+ "<div><b>*</b> The option to search with 'Unique code and name 'Top 50 Records', 'Records Limit' and are displayed.’",
				"‘User Group List’ window should be displayed." + "</div>"
						+ "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>"
						+ "<div><b>*</b> The option to search with 'Unique code and name 'Top 50 Records', 'Records Limit' and are displayed",
				"Advance search");
		click4(btnAdvancedSearch, "The Advance Search should be clicked." + "</div>"
				+ "<div><b>*</b> ‘User Group List’ window should be displayed." + "</div>"
				+ "<div><b>*</b> The option to search with 'Unique code and name 'Top 50 Records', 'Records Limit' and are dissappear.’",
				"‘User Group List’ window should be displayed." + "</div>"
						+ "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>"
						+ "<div><b>*</b> The option to search with 'Unique code and name 'Top 50 Records', 'Records Limit' and are dissappear",
				"Advance search");

		// User Group

		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);

		TimeUtil.shortWait();
		// ---------------------------------------------------------------
		click4(ddSearchBy,
				"<div><b>*</b> Unique code & name menus should be displayed.</div>"
						+ " <div><b>*</b> Click on search by Dropdown.</div>",
				"<div><b>*</b> Unique code & name menus should be displayed</div> <div>"
						+ "<b>*</b>  Click on search by Dropdown.</div>",
				"Search by Dropdown");

		highLightEle(driver, uniqueCode, "Search By Unique Code .", test);

		click4(uniqueCode, "<div><b>*</b>Dropdown should closed.</div>", "</div><b>*</b>Dropdown should closed.</div>",

				"UniqueCode");

		highLightEle(driver, findLabel, "find Label", test);

//		sendKeys(findTextBox, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
//				
//				testdata.get("UniqueCode-w-1"),
//				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//				"Uniquecode.</div>", "Search this page textbox");
		
		sendKeys(findTextBox, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
		
		testdata.get("UniqueCode-w-1"),
		"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
		"Uniquecode.</div>", "Search this page textbox");

		
		highLightEle(driver, lbRecordsLimit, "lbRecordsLimit", test);
		highLightEle(driver, defaultRecordsLimit, "defaultRecordsLimit", test);

		TimeUtil.shortWait();

		click2(applyButton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click4(searchThisPage, "<div><b>*</b>Search this Page text box should displayed.</div>",
				"</div><b>*</b>Search this Page text box should displayed .</div>",

				"Search This Page");

		
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("invaliddata"),
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("Name-W-1"),
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");

		TimeUtil.shortWait();

		 highLightEle(driver, uniquecode_namelb, "uniquecode_namelb", test);

		
		  click4(uniquecodehyperlink,
		  "<div><b>*</b>User List window screen displyed.</div>",
		  "</div><b>*</b>Username Role should be displayed.</div>",
		  
		  "User List");
		  
		  highLightEle(driver, lbUserList, "UserList label", test);
		  
		  highLightEle(driver, lbUsergroup_Username_Role, "lbUsergroup_Username_Role",
		  test);
		  
		  highLightEle(driver, Usergroup_Username_Role, "Usergroup_Username_Role",
		  test);
		  
		  click4(Close_Button_User_List,
		  "<div><b>*</b>User Group List List window screen displyed.</div>",
		  "</div><b>*</b>User Group List List window screen displyed.</div>",
		  
		  "User Group List");
		 

		// Search by Name

		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);

		TimeUtil.shortWait();

		click4(ddSearchBy,
				"<div><b>*</b> Unique code & name menus should be displayed.</div>"
						+ " <div><b>*</b> Click on search by Dropdown.</div>",
				"<div><b>*</b> Unique code & name menus should be displayed</div> <div>"
						+ "<b>*</b>  Click on search by Dropdown.</div>",
				"Search by Dropdown");
		highLightEle(driver, Name, "Search By Name .", test);

		click4(Name, "<div><b>*</b>Dropdown should closed.</div>", "</div><b>*</b>Dropdown should closed.</div>",

				"Name");

		highLightEle(driver, findLabel, "find Label", test);

		sendKeys(findTextBox, "<div><b>*</b> Enter valid Name into ‘Search this Page’ textbox.", testdata.get("Name"),
				"<div><b>*</b> Name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");

		highLightEle(driver, lbRecordsLimit, "lbRecordsLimit", test);
		highLightEle(driver, defaultRecordsLimit, "defaultRecordsLimit", test);

		TimeUtil.shortWait();

		click2(applyButton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click4(searchThisPage, "<div><b>*</b>Search this Page text box should displayed.</div>",
				"</div><b>*</b>Search this Page text box should displayed .</div>",

				"Search This Page");

		
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("invaliddata"),
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("Name"),
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");

		TimeUtil.shortWait();

		highLightEle(driver, uniquecode_namelb, "uniquecode_namelb", test);

		click4(uniquecodehyperlink, "<div><b>*</b>User List window screen displyed.</div>",
				"</div><b>*</b>Username Role should be displayed.</div>",

				"User List");

		highLightEle(driver, lbUserList, "UserList label", test);

		highLightEle(driver, lbUsergroup_Username_Role, "lbUsergroup_Username_Role", test);
         
		highLightEle(driver, Usergroup_Username_Role, "Usergroup_Username_Role", test);
		TimeUtil.shortWait();
		highLightEle(driver, Usergroup_Role, "Usergroup_Username_Role", test);
		TimeUtil.shortWait();
		click4(Close_Button_User_List, "<div><b>*</b>User Group List List window screen displyed.</div>",
				"</div><b>*</b>User Group List List window screen displyed.</div>",

				"User Group List");

		click4(radio_Button_UserGroup, "<div><b>*</b>Radio Button should be clickable.</div>",
				"</div><b>*</b>Radio Button should be clickable.</div>",

				"Radio Button User Group");

		click4(add_Button_UserGroup, "<div><b>*</b>Field Items Registeration Screen.</div>",
				"</div><b>*</b>Field Items Registeration Screen.</div>",

				"Add Button User Group");

		sendKeys(workDescriptionTextbox, "<div><b>*</b> Enter valid work Description into ‘Work Description’ textbox.",
				testdata.get("WorkDescriptionTextBox"),
				"<div><b>*</b> Work Description Should be entered.</di><div><b>*</b> WorkDescription should be entered.</div>",
				"Work Descrpiton.</div>", "WorkDescriptionTextBox");

		// work Type dropdown
		click4(workTypeDropdown, "<div><b>*</b>Work Types should displayed.</div>",
				"</div><b>*</b>Work Type should displayed.</div>",

				"Work Type DropDown");
		TimeUtil.mediumWait();
		String taskname = TaskType_Registration_AuditTrails_320V.TaskTypeCode;
        
		sendKeys(workTypeSearchBox, "<div><b>*</b> Enter valid work Description into ‘Work Type’ textbox.",
				taskname,
				
				"<div><b>*</b> Work Type Should be entered.</di><div><b>*</b> WorkType should be entered.</div>",
				"Work Descrpiton.</div>", "WorkDescriptionTextBox");
		TimeUtil.mediumWait();
//		sendKeys(workTypeSearchBox, "<div><b>*</b> Enter valid work Description into ‘Work Type’ textbox.",
//				testdata.get("WorkType"),
//				
//				"<div><b>*</b> Work Type Should be entered.</di><div><b>*</b> WorkType should be entered.</div>",
//				"Work Descrpiton.</div>", "WorkDescriptionTextBox");
		highLightEle(driver, workType, "worktype", test);
		click4(workType, "<div><b>*</b>Work Types should be clicked.</div>",
				"</div><b>*</b>Work Type should clicked .</div>",

				"Work Type");

		// Activity Details form

		click4(activtyDetailsForm,
				"The ActivtyDetailsFormList should be clicked." + "</div>"
						+ "<div><b>*</b> ‘ActivtyDetailsFormList’ window should be displayed." + "</div>"
						+ "<div><b>*</b>  The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow.’",
				"‘User Group List’ window should be displayed." + "</div>"
						+ "<div><b>*</b> ‘ActivtyDetailsFormList’ window should be displayed." + "</div>"
						+ "<div><b>*</b> The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow.’",
				"ActivtyDetailsFormList Add item");

		highLightEle(driver, activtyDetailsFormlistlb, "activtyDetailsFormlistlb", test);

		click4(AdvanceSearch_Activity, "The Advance Search should be clicked." + "</div>"
				+ "<div><b>*</b> The screen contains Search by The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow, Find,Records limit dsiplayed",
				"Activity Details Form List Screen’ window should be displayed." + "</div>"

						+ "<div><b>*</b> The screen contains Search by The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow, Find,Records limit dsiplayed",
				"AdvanceSearch");
		click4(AdvanceSearch_Activity, "The Advance Search should be clicked." + "</div>"
				+ "<div><b>*</b> The screen contains Search by The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow, Find,Records limit disappear",
				"Activity Details Form List Screen’ window should be displayed." + "</div>"

						+ "<div><b>*</b> The screen contains Search by The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow, Find,Records limit disappear",
				"AdvanceSearch");

		click4(cancel_Button_Activity,
				"The Cancel button should be clicked." + "</div>"
						+ "<div><b>*</b> Field Items Registration screen’ window should be displayed.",
				"Field Items Registration screen’ window should be displayed." + "</div>"
						+ "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>"
						+ "<div><b>*</b> The screen contains unique code’ and ‘Name’",
				"Field Items Registration");

		click4(activtyDetailsForm,
				"The ActivtyDetailsFormList should be clicked." + "</div>"
						+ "<div><b>*</b> ‘ActivtyDetailsFormList’ window should be displayed." + "</div>"
						+ "<div><b>*</b>  The screen contains 'ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow.’",
				"ActivtyDetailsFormList’ window should be displayed." + "</div>"
						+ "<div><b>*</b> ‘ActivtyDetailsFormList’ window should be displayed." + "</div>"
						+ "<div><b>*</b> The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow.’",
				"ActivtyDetailsFormList Add item");

		// ------------------------------------search------------------------

		// Activity

		highLightEle(driver, lbActivityDetailsFormList, "lbActivityDetailsFormList Label.", test);

		TimeUtil.shortWait();
		// ---------------------------------------------------------------
		click4(ddSearchByActivity,
				"<div><b>*</b> Activity Details Form &  Review Approval menus should be displayed.</div>"
						+ " <div><b>*</b> Click on search by Dropdown.</div>",
				"<div><b>*</b> Activity Details Form & Review/Approval Work Fflow  menus should be displayed</div> <div>"
						+ "<b>*</b>  Click on search by Dropdown.</div>",
				"Search by Dropdown");

		highLightEle(driver, ActivityDetails, "Search By ActivityDetails Form .", test);

		click4(ActivityDetails, "<div><b>*</b>Dropdown should closed.</div>",
				"</div><b>*</b>Dropdown should closed.</div>",

				"ActivityDetails");

		highLightEle(driver, findLabel1, "findLabel1", test);
		TimeUtil.mediumWait();
		
		//String taskname = TaskType_Registration_AuditTrails_320V.TaskTypeCode;
	//	String codecaption = Register_Eform_320V.Codecaption;
		/*
		 * sendKeys(findTextBoxActivity,
		 * "<div><b>*</b> Enter valid Activity form  into find  textbox.", codecaption,
		 * "<div><b>*</b>  Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>"
		 * , "Activity form .</div>", "Find textbox"); TimeUtil.mediumWait();
		 */
		
		
		
		
		
		sendKeys(findTextBoxActivity, "<div><b>*</b> Enter valid Activity form  into find  textbox.",
				Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodefi,
				"<div><b>*</b>  Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Activity form .</div>", "Find textbox");

		highLightEle(driver, recordsLimitActivitylb, "recordsLimitActivity", test);
		highLightEle(driver, recordsLimitActivity, "recordsLimitActivity", test);

		TimeUtil.shortWait();

		click2(applybutton_Activity, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click4(SearcthThisPage_Activity, "<div><b>*</b>Search this Page text box should displayed.</div>",
				"</div><b>*</b>Search this Page text box should displayed .</div>",

				"Search This Page");

		
		
		sendKeys(txtBxSearchThisPage_Activity, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get( "invaliddata"),
				"<div><b>*</b> Activity Details  Form Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");
		sendKeys(txtBxSearchThisPage_Activity, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodefi,
				"<div><b>*</b> Activity Details  Form Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");

		TimeUtil.shortWait();

		// highLightEle(driver, activityDetailsFormlb, "activityDetailsFormlb", test);

		highLightEle(driver, reviewApprovallb, "reviewApprovallb", test);

		click4(review_Approval_Hyperlink, "<div><b>*</b>Work flow details displyed.</div>",
				"</div><b>*</b>no of reviews & no of approvals should be displayed.</div>",

				"Workflow Details");

		highLightEle(driver, lbWorkflowDetails, "lbWorkflowDetails", test);
		highLightEle(driver, noOFReviews, "noOFReviews", test);

		highLightEle(driver, noOFApprovals, "noOFApprovals", test);

		highLightEle(driver, approvalGroupListlb, " approvalGroupListlb", test);

		highLightEle(driver, userGroupCodelabel, "userGroupCodelabel", test);
		highLightEle(driver, userName_Rolelabel, " userName_Rolelabel", test);
		highLightEle(driver, userName_RoleWorkFlow, " userName_Role", test);

		click4(Close_Button_User_List_Workflow,
				"<div><b>*</b>Activity Details Form  List window screen displyed.</div>",
				"</div><b>*</b> Activity Details Formwindow screen displyed.</div>",

				"Activity Details Form List");

		// Search by Review Approval

		// ------------------------------------search------------------------

		// Activity

		highLightEle(driver, lbActivityDetailsFormList, "lbActivityDetailsFormList Label.", test);

		TimeUtil.shortWait(); //
		click4(ddSearchByActivity,
				"<div><b>*</b> Activity Details Form &  Review Approval menus should be displayed.</div>"
						+ " <div><b>*</b> Click on search by Dropdown.</div>",
				"<div><b>*</b> Activity Details Form & Review/Approval Work Fflow  menus should be displayed</div> <div>"
						+ "<b>*</b>  Click on search by Dropdown.</div>",
				"Search by Dropdown");

		highLightEle(driver, reviewApproval, "Search By Review Approval .", test);

		click4(reviewApproval, "<div><b>*</b>Dropdown should closed.</div>",
				"</div><b>*</b>Dropdown should closed.</div>",

				"Review Approval");

		highLightEle(driver, findLabel1, "findLabel1", test);

		sendKeys(findTextBoxActivity, "<div><b>*</b> Enter valid Activity form  into find  textbox.",
				testdata.get("Review/Approval Workflow"),
				"<div><b>*</b>  Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Revie/Approval Workflow.</div>", "Find textbox");

		highLightEle(driver, recordsLimitActivitylb, "recordsLimitActivity", test);
		highLightEle(driver, recordsLimitActivity, "recordsLimitActivity", test);

		TimeUtil.shortWait();

		click2(applybutton_Activity, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		TimeUtil.shortWait();

		highLightEle(driver, activityDetailsFormlb, "activityDetailsFormlb", test);

		highLightEle(driver, reviewApprovallb, "reviewApprovallb", test);

		click4(review_Approval_Hyperlink, "<div><b>*</b>Work flow details displyed.</div>",
				"</div><b>*</b>no of reviews & no of approvals should be displayed.</div>",

				"Workflow Details");

		highLightEle(driver, noOFReviews, "noOFReviews", test);

		highLightEle(driver, noOFApprovals, "noOFApprovals", test);

		highLightEle(driver, approvalGroupListlb, " approvalGroupListlb", test);

		highLightEle(driver, userGroupCodelabel, "userGroupCodelabel", test);
		highLightEle(driver, userName_Rolelabel, " userName_Rolelabel", test);
		highLightEle(driver, userName_RoleWorkFlow, " userName_Role", test);

		click4(Close_Button_User_List_Workflow,
				"<div><b>*</b>Activity Details Form  List window screen displyed.</div>",
				"</div><b>*</b> Activity Details Formwindow screen displyed.</div>",

				"Review Approval List");

		click4(radio_Button_Activity_Details, "<div><b>*</b>Radio Button should be clickable.</div>",
				"</div><b>*</b>Radio Button should be clickable.</div>",

				"Radio Button Activity Details");

		click4(add_Button_Activity_Details, "<div><b>*</b>Field Items Registeration Screen.</div>",
				"</div><b>*</b>Field Items Registeration Screen.</div>",

				"Add Button Activity Details");

		// Search by Review Approval

		// prioritydropdown
		click4(prioritydropdown, "<div><b>*</b>Priority Low and Medium and High should displayed.</div>",
				"</div><b>*</b>Priority Low and Medium and High should displayed.</div>",

				"PriorityDropDown");

		click4(priority_High, "<div><b>*</b>Select Priority High and dropdown should be closed.</div>",
				"</div><b>*</b>Select Priority High and dropdown should be closed.</div>",

				"Priority_High");

		// select high

		// Standard Duration text box
		sendKeys(StandardDurationTextbox,
				"<div><b>*</b> Enter valid Standard Duration into ‘Standard Duration’ textbox.",
				testdata.get("StandardDurationTextBox"),
				"<div><b>*</b> Work Description Should be entered.</di><div><b>*</b> Standard Duration should be entered.</div>",
				"Standard Duration.</div>", "StandardDurationTextbox");

		sendKeys(workDependencyTextbox, "<div><b>*</b> Enter valid work Dependency into ‘Work Dependency’ textbox.",
				testdata.get("WorkDescriptionTextBox"),
				"<div><b>*</b> WorkDependencyTextBox Should be entered.</di><div><b>*</b> WorkDependency should be entered.</div>",
				"WorkDependencyTextBox.</div>", "WorkDependencyTextBox");

		click4(submitButtonField, "<div><b>*</b>Submit button should be clickable.</div>",
				"</div><b>*</b>Submit button should be clickable.</div>",

				"submit button");
		click2(btnDonePopUptaskname, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to blank page.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to blank page.</div>", "Done button");

	
		switchToDefaultContent(driver);
		TimeUtil.shortWait();
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");

		highLightEle(driver, eformManagerMenu, "eform manager", test);

		click4(eformManagerMenu,
				"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
				"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
				"Eform Manager Menu");

		highLightEle(driver, initiateMenu, "Initiate", test);
		click4(initiateMenu,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
				"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
				"Initiate menu");

		click4(workAllocationMenu,

				"<div><b>*</b> work allocation controls list screen should be displayed.</div>",

				"<div><b>*</b>  work allocation controls list screen is displayed.</div>", "Work Allocation Menu");

		switchToBodyFrame(driver);

		highLightEle(driver, lbeworkReg, "EformRegistrationicon", test);
		TimeUtil.shortWait();

		click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
				"</div><b>*</b> Document type window is displayed.</div>", "Document type List");

		click2(advanceSearchBtn_Wam, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advance Seach icon");

		TimeUtil.shortWait();
		sendKeys(documentTypeTextbox, "<div><b>*</b> Enter In valid document type into ‘Document type’ textbox.",
				testdata.get("InvalidDocumentType"),
				"<div><b>*</b> Document Type Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Invalid Document Type");
		click4(applyButton_wam, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		sendKeys(documentTypeTextbox, "<div><b>*</b> Enter valid document type into ‘Document type’ textbox.",
				testdata.get("DocType"),
				"<div><b>*</b> Document Type Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Document Type");

		TimeUtil.shortWait();

		click4(applyButton_wam, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		//highLightEle(driver, buttonClientSearch, "Client Search button", test);

		click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("InvalidDocumentType"),
				"<div><b>*</b> Document Type Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Invalid Document type.</div>", "Search this page textbox");
		TimeUtil.shortWait();
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("DocType"),
				"<div><b>*</b> Document Type Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		click2(radioButton_wam, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
		click2(addButton_wam, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> Eform Table should be selected.</div>"
						+ "<div><b>*</b>  List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
						+ "<div><b>*</b> Eform table List should be closed.</div>",
				"Add button");

		click4(addbuttonafterPreparationinitation,
				"<div><b>*</b> Work Allocation Control list window should be displayed.</div>",
				"</div><b>*</b> Document type window is displayed.</div>", "Document type List");

		click2(addbuttonafterPreparationAdvancesearch, "Click on Advance Search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advance Seach icon");
		TimeUtil.shortWait();
		click2(addbuttonafterPreparationAdvancesearch, "Click on Advance Search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advance Seach icon");
		sendKeys(controlNameTexbox, "<div><b>*</b> Enter valid control into ‘control’ textbox.",
				testdata.get("InvalidControlName"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "Invalid controlname");
		TimeUtil.shortWait();
		sendKeys(controlNameTexbox, "<div><b>*</b> Enter valid control into ‘control’ textbox.", testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "controlname");

		TimeUtil.shortWait();

		click4(afterPreparationInitiation, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		highLightEle(driver, searchThisPageafterPreparation, "Client Search button", test);

		click2(searchThisPageafterPreparation, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Invalid Control Name into ‘Search this Page’ textbox.",
				testdata.get("InvalidControlName"),
				"<div><b>*</b> Invalid Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		click2(radioButton_wam, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");

		click2(afterPreparationAddButton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> control name should be selected.</div>"
						+ "<div><b>*</b>  List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> control name is selected.</div>"
						+ "<div><b>*</b> Work Allocation List should be closed.</div>",
				"Add button");
		// After Preparation Approval

		click4(addbuttonafterPreparationApprovalinitation,
				"<div><b>*</b> Work Allocation Control list window should be displayed.</div>",
				"</div><b>*</b> Document type window is displayed.</div>", "Document type List");

		click2(afterPreparationApprovalAdvancesearch, "Click on Advance Search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advance Seach icon");
		TimeUtil.shortWait();
		click2(afterPreparationApprovalAdvancesearch, "Click on Advance Search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advance Seach icon");
		sendKeys(controlNameTexboxApproval, "<div><b>*</b> Enter valid control into ‘control’ textbox.",
				testdata.get("InvalidControlName"),
				"<div><b>*</b> Invalid Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "InValid controlname");

		TimeUtil.shortWait();
		sendKeys(controlNameTexboxApproval, "<div><b>*</b> Enter valid control into ‘control’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "controlname");

		TimeUtil.shortWait();

		click4(afterPreparationApprovalInitiation, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		highLightEle(driver, searchThisPageafterPreparationApproval, " Search This Page button", test);

		click2(searchThisPageafterPreparationApproval, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter Invalid Control Name into ‘Search this Page’ textbox.",
				testdata.get("InvalidControlName"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Invalid Control name.</div>", "Search this page textbox");
		TimeUtil.shortWait();
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		click2(radioButton_wam, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");

		click2(afterPreparationApprovalAddButton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> control name should be selected.</div>"
						+ "<div><b>*</b>  List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> control name is selected.</div>"
						+ "<div><b>*</b> Work Allocation List should be closed.</div>",
				"Add button");
		// After publish Approval

		click4(addbuttonafterPublishApprovalinitation,
				"<div><b>*</b> Work Allocation Control list window should be displayed.</div>",
				"</div><b>*</b> Document type window is displayed.</div>", "Document type List");
		sendKeys(controlNameTexboxPublishApproval, "<div><b>*</b> Enter valid control into ‘control’ textbox.",
				testdata.get("InvalidControlName"),
				"<div><b>*</b> invalid Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "invalid controlname");
		TimeUtil.shortWait();

		sendKeys(controlNameTexboxPublishApproval, "<div><b>*</b> Enter valid control into ‘control’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "controlname");

		TimeUtil.shortWait();

		click4(afterPublishApprovalInitiation, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		highLightEle(driver, searchThisPageafterPublishApproval, " Search This Page button", test);

		click2(searchThisPageafterPublishApproval, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("InvalidControlName"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		TimeUtil.shortWait();
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		click2(radioButton_wam, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");

		click2(afterPublishApprovalAddButton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> control name should be selected.</div>"
						+ "<div><b>*</b>  List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> control name is selected.</div>"
						+ "<div><b>*</b> Work Allocation List should be closed.</div>",
				"Add button");

		click4(addbuttonafterReprintRequestApprovalinitation,
				"<div><b>*</b> Work Allocation Control list window should be displayed.</div>",
				"</div><b>*</b> Document type window is displayed.</div>", "Document type List");

		click2(afterPrintRequestApprovalAdvancesearch, "Click on Advance Search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advance Seach icon");

		TimeUtil.shortWait();

		click2(afterPrintRequestApprovalAdvancesearch, "Click on Advance Search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advance Seach icon");

		sendKeys(controlNameTexboxReprintRequestApproval,
				"<div><b>*</b> Enter Invalid control Name into ‘control’ textbox.", testdata.get("InvalidControlName"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "controlname");
		TimeUtil.shortWait();

		sendKeys(controlNameTexboxReprintRequestApproval, "<div><b>*</b> Enter valid control into ‘control’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "controlname");

		TimeUtil.shortWait();

		click4(afterReprintRequestApprovalInitiation,
				"<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		highLightEle(driver, searchThisPageafterReprintRequestApproval, " Search This Page button", test);

		click2(searchThisPageafterReprintRequestApproval, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter Invalid Control Name into ‘Search this Page’ textbox.",
				testdata.get("InvalidControlName"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");
		TimeUtil.shortWait();

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		click2(radioButton_wam, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");

		click2(afterReprintRequestApprovalAddButton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> control name should be selected.</div>"
						+ "<div><b>*</b>  List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> control name is selected.</div>"
						+ "<div><b>*</b> Work Allocation List should be closed.</div>",
				"Add button");

		// ---------------------AfterTest Print----------

		click4(addbuttonafterPrint, "<div><b>*</b> Work Allocation Control list window should be displayed.</div>",
				"</div><b>*</b> Document type window is displayed.</div>", "Document type List");

		click2(afterPrintAdvancesearch, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),

				CommonStrings.AdvanceSearch_AR.getValue(), "Advance Seach icon");

		TimeUtil.shortWait();
		click2(afterPrintAdvancesearch, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advance Seach icon");
		sendKeys(controlNameTexboxPrint, "<div><b>*</b> Enter valid control into ‘control’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "controlname");
		TimeUtil.shortWait();

		sendKeys(controlNameTexboxPrint, "<div><b>*</b> Enter valid control into ‘control’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "controlname");

		TimeUtil.shortWait();

		click4(afterPrintInitiation, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		highLightEle(driver, searchThisPageafterPrint, " Search This Page button", test);

		click2(searchThisPageafterPrint, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter Invalid Control name into ‘Search this Page’ textbox.",
				testdata.get("InvalidControlName"),
				"<div><b>*</b> Invalid Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				testdata.get("CoText"),
				"<div><b>*</b> Control name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Document type.</div>", "Search this page textbox");

		click2(radioButton_wam, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");

		click2(afterPrintAddButton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> control name should be selected.</div>"
						+ "<div><b>*</b>  List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> control name is selected.</div>"
						+ "<div><b>*</b> Work Allocation List should be closed.</div>",
				"Add button");

		click4(addbuttonPrintType, "<div><b>*</b> Print types list window should be displayed.</div>",
				"</div><b>*</b> print types window is displayed.</div>", "print type List");

		click2(afterPrintTypeAdvancesearch, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advance Seach icon disappear");
		TimeUtil.shortWait();
		click2(afterPrintTypeAdvancesearch, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advance Seach icon");

		sendKeys(txtBxNewprintType, "<div><b>*</b> Enter valid Print Type into ‘New print Type’ textbox.", NewPrintType,
				"<div><b>*</b> PrintType Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"PrintType.</div>", "Search this page textbox");

		click4(printTypeSaveButton, "<div><b>*</b> Print type should be Registered.</div>",
				"</div><b>*</b> print type  is registered popup should display.</div>", "new print type Registered");

		click4(printTypeRegistedClosePopup, "<div><b>*</b> Print type should be Registered close popup.</div>",
				"</div><b>*</b> print type  is registered popup should be closed.</div>",
				"print type Registered close popup");

		click4(printTypeSearchDropDown, "<div><b>*</b> Print type should be displayed.</div>",
				"</div><b>*</b> print type  is displayed.</div>", "print type dropdown");

		click4(printTypeSearch, "<div><b>*</b> Print type should be selected.</div>",
				"</div><b>*</b> print type  is selected.</div>", "print type");

		sendKeys(printTypefindTextbox, "<div><b>*</b> Enter Invalid print type into ‘find’ textbox.",
				testdata.get("InvalidPrintType"),
				"<div><b>*</b> Invalid Print Type Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "Invalid print type");
		click4(printTypeApplyButton, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		sendKeys(printTypefindTextbox, "<div><b>*</b> Enter valid print type into ‘find’ textbox.",
				testdata.get("PrintType"),
				"<div><b>*</b> Print Type Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Control name.</div>", "print type");

		click4(printTypeApplyButton, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

		highLightEle(driver, searchThisPagePrintType, " Search This Page button", test);

		click2(searchThisPagePrintType, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter Invalid Print Type into ‘Search this Page’ textbox.",
				testdata.get("InvalidPrintType"),
				"<div><b>*</b> InvalidPrintType Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"PrintType.</div>", "Search this page textbox");

		TimeUtil.shortWait();

		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Print Type into ‘Search this Page’ textbox.",
				testdata.get("PrintType"),
				"<div><b>*</b> PrintType Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"PrintType.</div>", "Search this page textbox");

		click2(addbuttonPrinttype, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");

		click2(addbuttonPrintTy, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> control name should be selected.</div>"
						+ "<div><b>*</b>  List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> control name is selected.</div>"
						+ "<div><b>*</b> Work Allocation List should be closed.</div>",
				"Add button");
		click4(submitButton, "<div><b>*</b> Confirmation message should be displayed.</div>",
				"</div><b>*</b> Confirmation message should be displayed.</div>",

				"submit");

		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
				"<div><b>*</b> Task Type Registration Initiated"
						+ "Task Name:{Task Name} should be displayed as confirmation message",
				"<div><b>*</b> Task Type Registration Initiated"
						+ "Task Name:{Task Name} is displayed as confirmation message");

		saveUniqueCode(driver, Confirmationtext);
		workallocationCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + workallocationCode);
		//setMainDocUniqueCode(InitiateWorkallocationType = workallocationCode);
		System.out.println("initMainDocUniqueCode=" + InitiateWorkallocationType);
		highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
		highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
		click2(btnDonePopUpworkallocationName, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Screen should redirect to blank page.</div>",
				"Done button.</div>" + "<div><b>*</b> Screen redirected to blank page.</div>", "Done button");

		TimeUtil.shortWait();
		switchToDefaultContent(driver);

		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");

		highLightEle(driver, eformManagerMenu, "eform manager", test);

		click4(eformManagerMenu,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
				"Initiate menu");

		highLightEle(driver, auditTrailsMenu, "Initiate", test);
		click4(auditTrailsMenu,
				"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
				"Initiate menu");

		highLightEle(driver, workAllocationMenuAudiTrails, "workAllocationMenuAudiTrails", test);

		click4(workAllocationMenuAudiTrails,

				"<div><b>*</b> workAllocation mapping Registraation Menu AudiTrails screen should be displayed.</div>",

				"<div><b>*</b> workAllocation mapping Registraation Menu AudiTrails screen is displayed.</div>",
				"workAllocation mapping AudiTrails menu");

		switchToBodyFrame(driver);

		highLightEle(driver, WorkAllcationLabelAudit, "workAllocation mapping audit trails", test);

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

		highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
		highLightEle(driver, labelpageNo, "PageNo.", test);
		highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
		highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);

		click4(ddSearchBy,
				"<div><b>*</b> List of Available menus should be displayed.</div>"
						+ " <div><b>*</b> Click on search by Dropdown.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div>"
						+ "<b>*</b>  Click on search by Dropdown.</div>",
				"Search by Dropdown");

		highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
		click4(ddAppTopRec,
				"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
				"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
				"Top 250 Records");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> List of Available menus should be displayed.</div>"
						+ " <div><b>*</b> Click on search by Dropdown.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div>"
						+ "<b>*</b>  Click on search by Dropdown.</div>",
				"Search by Dropdown");

		highLightEle(driver, docsearchByInitiatedBetween, "Search By InitateBetween .", test);

		click2(ddAppInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);

		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> List of Available menus should be displayed.</div>"
						+ " <div><b>*</b> Click on search by Dropdown.</div>",
				"<div><b>*</b> List of Available menus are displayed.</div> <div>"
						+ "<b>*</b>  Click on search by Dropdown.</div>",
				"Search by Dropdown");

		click4(docsearchByCodeCaption, "<div><b>*</b> unique code text box should be displayed.</div>",
				"</div><b>*</b> Code caption text box is displayed.</div>",

				"Unique Code");

		sendKeys(controlnametextbox, "<div><b>*</b> Enter Invalid Document Type into ‘codecaption’ textbox.",
				testdata.get("InvalidDocumentType"),
				"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
						+ "Records should be displayed based on the search criteria.</div>",
				"Code caption.</div>", "Codecaption textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code into ‘codecaption’ textbox.",
				testdata.get("DocType"),
				"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
						+ "Records should be displayed based on the search criteria.</div>",
				"Code caption.</div>", "Codecaption textbox");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);

		click2(slectingCodecaption, "Click on codecaption.",
				"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Work Allocation mapping Audit Trails - Audit Trails screen should be displayed.</div>",
				"Eform Audit Trails.</div><div><b>*</b> Work Allocation mapping Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				" Work Allocation mapping Audit Trails");

		TimeUtil.leastShortWait();
		driver.switchTo().frame(0);

		highLightEle(driver, WorkAllocationauditlbl, "WorkAllocationaudit Trails - Audit Trails Label", test);

		highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
		highLightEle(driver, lblRegValue, "lblRegValue", test);

		highLightEle(driver, documentType, "document type", test);

		TimeUtil.shortWait();
		verifyExactCaption(documentType, testdata.get("DocType"), "documenttype");

		TimeUtil.shortWait();
		highLightEle(driver, AfterPreparationInitiationaudit, " AfterPreparationInitiationaudit", test);
		TimeUtil.shortWait();
		verifyExactCaption(AfterPreparationInitiationaudit, testdata.get("testdata.get(CoText"),
				" AfterPreparationInitiationaudit");
		TimeUtil.shortWait();

		highLightEle(driver, AfterPreparationInitiationaudit, "AfterPreparationInitiationaudit", test);

		TimeUtil.shortWait();
		verifyExactCaption(AfterPreparationInitiationaudit, testdata.get("CoText"),
				"AfterPreparationInitiationaudittrails");
		TimeUtil.shortWait();

		highLightEle(driver, AfterPreparationApproval, " AfterPreparationApproval", test);
		TimeUtil.shortWait();

		verifyExactCaption(AfterPreparationApproval, testdata.get("CoText"), " AfterPreparationApproval");
		TimeUtil.shortWait();

		highLightEle(driver, AfterPublishApprovalaudit, "AfterPublishApprovalaudit", test);
		TimeUtil.shortWait();
		verifyExactCaption(AfterPublishApprovalaudit, testdata.get("CoText"), "AfterPublishApprovalaudit");
		TimeUtil.shortWait();

		highLightEle(driver, AfterPrintRequestApprovalaudit, "AfterPrintRequestApprovalaudit", test);
		TimeUtil.shortWait();
		verifyExactCaption(AfterPrintRequestApprovalaudit, testdata.get("CoText"), "AfterPrintRequestApprovalaudit");
		TimeUtil.shortWait();

		highLightEle(driver, AfterPrint, "AfterPrint", test);
		TimeUtil.shortWait();

		verifyExactCaption(AfterPrint, testdata.get("CoText"), "AfterPrint");
		TimeUtil.shortWait();

		highLightEle(driver, PrintType, "PrintType", test);
		TimeUtil.shortWait();

		verifyExactCaption(PrintType, testdata.get("printtype"), "PrintType");

		TimeUtil.shortWait();

		scrollToViewElement(lblFinalStatusRe_initiate);

		highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

		highLightEle(driver, lblEvents, "lblEvents", test);

		highLightEle(driver, lblInitiated, "lblIntiated", test);

		highLightEle(driver, initiated, initiated.getText(), test);

		verifyExactCaption(initiated,CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");

		highLightEle(driver, initiatedOn, initiatedOn.getText(), test);

//		verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");

		verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");

		highLightEle(driver, noOFAppReq, "noOFApp", test);

		verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");

		highLightEle(driver, noOFAppCom, "noOFApp", test);

		verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");

		click4(closeButton,
				"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
						+ " <div><b>*</b>Eform Audit Trails.</div>",
				"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
				"Eform Audit Trails");
		switchToDefaultContent(driver);

	}

}
