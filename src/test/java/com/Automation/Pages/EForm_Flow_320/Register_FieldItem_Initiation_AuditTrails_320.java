package com.Automation.Pages.EForm_Flow_320;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

public class Register_FieldItem_Initiation_AuditTrails_320 extends ActionEngine {

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuEformManager)
	WebElement eformManagerMenu;
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpControlname;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/preceding-sibling::a[text() = 'Initiate']")
	WebElement initiateMenu;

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
	@FindBy(xpath = "//div[@id='UserGroupDetBody']/descendant::tbody/child::tr[1]")
	WebElement Usergroup_Username_Role;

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

	@FindBy(xpath = "//a[@data-target = '#UserGroupDetailsModal']")
	WebElement lbUsername_Role;
	@FindBy(xpath = "//button[@data-target='#WorkFlowDetailsModal']")
	WebElement uniquecodehyperLink;
	@FindBy(id = "WorkFlowDetBtn_33")
	WebElement ReviewApprovalhyperlink;

	@FindBy(xpath = "//td[contains(text(),'1 user Ug')]")
	WebElement userGrouplabel;
	@FindBy(id = "ControlConfiguration_CntrlCnfgUsrGrp_selectBtn")
	WebElement addbutton;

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

	// span[text() = 'Activity Details Form List']

	public static String Itemname = "";

	public static void setItemname(String itemname) {
		Itemname = itemname;
	}

	public static String getItemName() {
		return Itemname;
	}

	public static String SequenceId = "";

	public static void setSequenceId(String sequenceid) {
		SequenceId = sequenceid;
	}

	public static String getSequenceId() {
		return SequenceId;
	}

	public static String workDesc = "";

	public static void setWorkdescription(String workdescription) {
		workDesc = workdescription;
	}

	public static String getworkdescription() {
		return Itemname;
	}

	public void registerFieldItemInitiation(HashMap<String, String> testdata) throws Throwable {
		int s = 0;
//		String coname = testdata.get("ItemName");
//		String seqid = testdata.get("SequenceIDTextbox");
//		String workdes = testdata.get("WorkDescriptionTextBox");
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(1);

			setItemname(Itemname = testdata.get("ItemNameTextbox") + s);
			setItemname(SequenceId = testdata.get("SequenceIDTextbox") + s);
			setItemname(workDesc = testdata.get("WorkDescriptionTextBox") + s);

			TimeUtil.mediumWait();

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
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
					"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
					"Initiate menu");
			highLightEle(driver, fieldItemInitationMenu, "fieldItemInitation", test);

			click4(fieldItemInitationMenu,

					"<div><b>*</b>Field Items Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Field Items  Configuration Registration Initiation screen is displayed.</div>",
					"fieldItemInitation");

			switchToBodyFrame(driver);
			highLightEle(driver, label_FieldItemsRegistrationicon, "ControlConfigurationRegistrationicon", test);

			// switchToBodyFrame(driver);

			highLightEle(driver, label_FieldItemsRegistrationicon, "Control ConfiguratonRegistration", test);

			click4(controlTypedropdown,
					"<div><b>*</b> Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options should be displayed.</div>",
					"<div><b>*</b>Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options are displayed.",
					"ControlTypeDropDown");

			click4(ddAppPopUP,
					"<div><b>*</b>Field Name & Field Status labels should be displayed.</div> <div>"
							+ "<b>*</b>Field Name & Field Status labels should be displayed </div>",
					"<div><b>*</b> Field Name & Field Status labels should be displayed.</div> <div>"
							+ "<b>*</b>Field Name & Field Status labels should be displayed</div>",
					"PopUpOption");
            
			TimeUtil.shortWait();		
			scrollToViewElement(commonField);
			TimeUtil.mediumWait();
			highLightEle(driver, commonField, "FieldName", test);
			
			switchToDefaultContent(driver); 
		//	switchToBodyFrame(driver);

			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");

			//switchToDefaultContent(driver);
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
			highLightEle(driver, fieldItemInitationMenu, "fieldItemInitation", test);

			click4(fieldItemInitationMenu,

					"<div><b>*</b>Field Items Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Field Items  Configuration Registration Initiation screen is displayed.</div>",
					"fieldItemInitation");

			switchToBodyFrame(driver);
			highLightEle(driver, label_FieldItemsRegistrationicon, "ControlConfigurationRegistrationicon", test);

			// switchToBodyFrame(driver);

			highLightEle(driver, label_FieldItemsRegistrationicon, "Control ConfiguratonRegistration", test);

			click4(controlTypedropdown,
					"<div><b>*</b> Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options should be displayed.</div>",
					"<div><b>*</b>Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options are displayed.",
					"ControlTypeDropDown");

			click4(ddAppDDL,
					"<div><b>*</b> Field Name & Field Status labels should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>",
					"<div><b>*</b> Field Name & Field Status labels should be displayed .</div> <div><b>*</b>DropDown List .</div>",
					"DropDownListOption");

			scrollToViewElement(commonField);

			click4(commonField,
					"<div><b>*</b> Field Items Registrations should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>",
					"<div><b>*</b> Field Name Registrations labels should be displayed .</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations");

			highLightEle(driver, FieldNam, "FieldName", test);

			sendKeys(itemNameTextbox, "<div><b>*</b> Enter valid Item name into ‘Item Name' textbox.", Itemname,
					"<div><b>*</b> Item name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Item Name.</div>", "Control Name textbox");

			click4(submitButton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");
			highLightEle(driver, btnDonePopUpControlname, "Done button", test);

			click2(btnDonePopUpControlname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");

			highLightEle(driver, labelItemName_Status, "labelItemName_Status", test);

			click4(activeStatusHyperLink,
					"<div><b>*</b> Field Items status changed to active to inactive should be changed.</div> <div><b>*</b>Field Items status changed to active to inactive should be changed..</div>",
					"<div><b>*</b> Field Items status changed to active to inactive should be changed..</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations");

			highLightEle(driver, updatedStatus, "Updated sucessfully Message", test);

			highLightEle(driver, popcloaseButton, "btnRcrdsCountCls", test);

			click4(popcloaseButton,
					"<div><b>*</b> Field Items Registration  screen should displayed.</div> <div><b>*</b>Field Items Registration  screen should displayed.</div>",
					"<div><b>*</b>Field Items Registration  screen should displayed.</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations");
			TimeUtil.shortWait();
			switchToDefaultContent(driver);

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
			highLightEle(driver, fieldItemInitationMenu, "fieldItemInitation", test);

			click4(fieldItemInitationMenu,

					"<div><b>*</b>Field Items Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Field Items  Configuration Registration Initiation screen is displayed.</div>",
					"fieldItemInitation");

			switchToBodyFrame(driver);
			highLightEle(driver, label_FieldItemsRegistrationicon, "ControlConfigurationRegistrationicon", test);

			// switchToBodyFrame(driver);

			highLightEle(driver, label_FieldItemsRegistrationicon, "Control ConfiguratonRegistration", test);

			click4(controlTypedropdown,
					"<div><b>*</b> Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options should be displayed.</div>",
					"<div><b>*</b>Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options are displayed.",
					"ControlTypeDropDown");

			click4(ddAppCBL,
					"<div><b>*</b> Field Name & Field Status labels should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>",
					"<div><b>*</b> Field Name & Field Status labels should be displayed .</div> <div><b>*</b>DropDown List .</div>",
					"Radio button List");

			scrollToViewElement(commonField);
			// TimeUtil.shortWait();

			click4(commonField,
					"<div><b>*</b> Field Items Registrations should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>",
					"<div><b>*</b> Field Name Registrations labels should be displayed .</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations");

			highLightEle(driver, FieldNam, "FieldName", test);

			sendKeys(itemNameTextbox, "<div><b>*</b> Enter valid Item name into ‘Item Name' textbox.", Itemname,
					"<div><b>*</b> Item name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Item Name.</div>", "Control Name textbox");

			click4(submitButton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");
			highLightEle(driver, btnDonePopUpControlname, "Done button", test);

			click2(btnDonePopUpControlname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");

			highLightEle(driver, labelItemName_Status, "labelItemName_Status", test);

			click4(activeStatusHyperLink,
					"<div><b>*</b> Field Items status changed to active to inactive should be changed.</div> <div><b>*</b>Field Items status changed to active to inactive should be changed..</div>",
					"<div><b>*</b> Field Items status changed to active to inactive should be changed..</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations");

			highLightEle(driver, updatedStatus, "Updated sucessfully Message", test);

			highLightEle(driver, popcloaseButton, "btnRcrdsCountCls", test);

			click4(popcloaseButton,
					"<div><b>*</b> Field Items Registration  screen should displayed.</div> <div><b>*</b>Field Items Registration  screen should displayed.</div>",
					"<div><b>*</b>Field Items Registration  screen should displayed.</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations");
			switchToDefaultContent(driver);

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
			highLightEle(driver, fieldItemInitationMenu, "fieldItemInitation", test);

			click4(fieldItemInitationMenu,

					"<div><b>*</b>Field Items Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Field Items  Configuration Registration Initiation screen is displayed.</div>",
					"fieldItemInitation");

			switchToBodyFrame(driver);
			highLightEle(driver, label_FieldItemsRegistrationicon, "ControlConfigurationRegistrationicon", test);

			highLightEle(driver, label_FieldItemsRegistrationicon, "Control ConfiguratonRegistration", test);

			click4(controlTypedropdown,
					"<div><b>*</b> Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options should be displayed.</div>",
					"<div><b>*</b>Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options are displayed.",
					"ControlTypeDropDown");

			click4(ddAppRBL,
					"<div><b>*</b> Field Name & Field Status labels should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>",
					"<div><b>*</b> Field Name & Field Status labels should be displayed .</div> <div><b>*</b>DropDown List .</div>",
					"RadioButton");

			scrollToViewElement(commonField);

			click4(commonField,
					"<div><b>*</b> Field Items Registrations should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>",
					"<div><b>*</b> Field Name Registrations labels should be displayed .</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations");

			highLightEle(driver, FieldNam, "FieldName", test);

			sendKeys(itemNameTextbox, "<div><b>*</b> Enter valid Item name into ‘Item Name' textbox.", Itemname,
					"<div><b>*</b> Item name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Item Name.</div>", "Control Name textbox");

			click4(submitButton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");
			highLightEle(driver, btnDonePopUpControlname, "Done button", test);

			click2(btnDonePopUpControlname, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");

			highLightEle(driver, labelItemName_Status, "labelItemName_Status", test);

			click4(activeStatusHyperLink,
					"<div><b>*</b> Field Items status changed to active to inactive should be changed.</div> <div><b>*</b>Field Items status changed to active to inactive should be changed..</div>",
					"<div><b>*</b> Field Items status changed to active to inactive should be changed..</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations");

			highLightEle(driver, updatedStatus, "Updated sucessfully Message", test);

			highLightEle(driver, popcloaseButton, "btnRcrdsCountCls", test);

			click4(popcloaseButton,
					"<div><b>*</b> Field Items Registration  screen should displayed.</div> <div><b>*</b>Field Items Registration  screen should displayed.</div>",
					"<div><b>*</b>Field Items Registration  screen should displayed.</div> <div><b>*</b>DropDown List .</div>",
					"Field Items Registrations"); // check box switchToDefaultContent(driver);
			// switchToBodyFrame(driver); //---551-
			switchToDefaultContent(driver);
			/*
			 * click2(docsiQIcon, "Click on docs-iq Icon.",
			 * "<div><b>*</b> Docs-iq icon should be clicked.</div>" +
			 * "<div><b>*</b> Eform Manager menu should be displayed.</div>",
			 * "docs-iq icon.</div>" +
			 * "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
			 * 
			 * highLightEle(driver, eformManagerMenu, "eform manager", test);
			 * 
			 * click4(eformManagerMenu,
			 * "<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>"
			 * ,
			 * "<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>"
			 * , "Eform Manager Menu"); highLightEle(driver, initiateMenu, "Initiate",
			 * test); click4(initiateMenu,
			 * "<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Field Item Initiation menu should be available.</div>"
			 * ,
			 * "<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Field Item Initiation menu is available.</div>"
			 * , "Initiate menu"); highLightEle(driver, fieldItemInitationMenu,
			 * "fieldItemInitation", test);
			 * 
			 * click4(fieldItemInitationMenu,
			 * 
			 * "<div><b>*</b>Field Items Registration Initiation screen should be displayed.</div>"
			 * ,
			 * 
			 * "<div><b>*</b> Field Items Registration Initiation screen is displayed.</div>"
			 * , "fieldItemInitation");
			 * 
			 * switchToBodyFrame(driver); highLightEle(driver,
			 * label_FieldItemsRegistrationicon, "ControlConfigurationRegistrationicon",
			 * test);
			 * 
			 * highLightEle(driver, label_FieldItemsRegistrationicon,
			 * "Control ConfiguratonRegistration", test);
			 * 
			 * click4(controlTypedropdown,
			 * "<div><b>*</b> Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options should be displayed.</div>"
			 * ,
			 * "<div><b>*</b>Popup,CheckBox List,DropDown List,RadioBtn List and Work Allocation User Group Type2 options are displayed."
			 * , "ControlTypeDropDown");
			 * 
			 * click4(ddAppWAUG,
			 * "<div><b>*</b> Field Name & Field Status labels should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>"
			 * ,
			 * "<div><b>*</b> Field Name & Field Status labels should be displayed .</div> <div><b>*</b>Work Allocation User Group Type2.</div>"
			 * , "Work Allocation User Group Type2"); TimeUtil.shortWait();
			 * scrollToViewElement(commonField);
			 * 
			 * click4(commonField,
			 * "<div><b>*</b> Field Items Registrations should be displayed.</div> <div><b>*</b> Field Name & Field Status should be available.</div>"
			 * ,
			 * "<div><b>*</b> Field Name Registrations labels should be displayed .</div> <div><b>*</b>DropDown List .</div>"
			 * , "Field Items Registration");
			 * 
			 * highLightEle(driver, FieldNam, "FieldName", test);
			 * 
			 * sendKeys(itemNameTextbox,
			 * "<div><b>*</b> Enter valid Item name into ‘Item Name' textbox.", Itemname,
			 * "<div><b>*</b> Item name Should be entered.</di><div><b>*</b>" +
			 * "Records should be displayed based on the search criteria.</div>",
			 * "Item Name.</div>", "Control Name textbox");
			 * 
			 * sendKeys(sequenceId,
			 * "<div><b>*</b> Enter valid Sequence Id  into ‘Sequence Id' textbox.",
			 * SequenceId, "<div><b>*</b> Sequence Id  Should be entered.</di><div>",
			 * "SequenceID Text box", "SequenceId");
			 * 
			 * click4(addItem_userGroup, "The UserGroup Add Item should be clicked." +
			 * "</div>" + "<div><b>*</b> ‘User Group List’ window should be displayed." +
			 * "</div>" + "<div><b>*</b>  The screen contains unique code’ and ‘Name.’",
			 * "‘User Group List’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>" +
			 * "<div><b>*</b> The screen contains unique code’ and ‘Name’", "Add item");
			 * 
			 * highLightEle(driver, lb_UserGroupList, "lb_UserGroupList", test);
			 * 
			 * click4(cancel_Button_UserGroup, "The Cancel button should be clicked." +
			 * "</div>" +
			 * "<div><b>*</b> Field Items Registration screen’ window should be displayed.",
			 * "Field Items Registration screen’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>" +
			 * "<div><b>*</b> The screen contains unique code’ and ‘Name’",
			 * "Field Items Registration");
			 * 
			 * click4(addItem_userGroup, "The UserGroup Add Item should be clicked." +
			 * "</div>" + "<div><b>*</b> ‘User Group List’ window should be displayed." +
			 * "</div>" + "<div><b>*</b>  The screen contains unique code’ and ‘Name.’",
			 * "‘User Group List’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>" +
			 * "<div><b>*</b> The screen contains unique code’ and ‘Name’", "Add item"); //
			 * ------------------------------------search------------------------
			 * click4(btnAdvancedSearch, "The Advance Search should be clicked." + "</div>"
			 * + "<div><b>*</b> ‘User Group List’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> The option to search with 'Unique code and name 'Top 50 Records', 'Records Limit' and are displayed.’"
			 * , "‘User Group List’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>" +
			 * "<div><b>*</b> The option to search with 'Unique code and name 'Top 50 Records', 'Records Limit' and are displayed"
			 * , "Advance search"); click4(btnAdvancedSearch,
			 * "The Advance Search should be clicked." + "</div>" +
			 * "<div><b>*</b> ‘User Group List’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> The option to search with 'Unique code and name 'Top 50 Records', 'Records Limit' and are dissappear.’"
			 * , "‘User Group List’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>" +
			 * "<div><b>*</b> The option to search with 'Unique code and name 'Top 50 Records', 'Records Limit' and are dissappear"
			 * , "Advance search");
			 * 
			 * // User Group
			 * 
			 * highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
			 * highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
			 * 
			 * TimeUtil.shortWait(); //
			 * ---------------------------------------------------------------
			 * click4(ddSearchBy,
			 * "<div><b>*</b> Unique code & name menus should be displayed.</div>" +
			 * " <div><b>*</b> Click on search by Dropdown.</div>",
			 * "<div><b>*</b> Unique code & name menus should be displayed</div> <div>" +
			 * "<b>*</b>  Click on search by Dropdown.</div>", "Search by Dropdown");
			 * 
			 * highLightEle(driver, uniqueCode, "Search By Unique Code .", test);
			 * 
			 * click4(uniqueCode, "<div><b>*</b>Dropdown should closed.</div>",
			 * "</div><b>*</b>Dropdown should closed.</div>",
			 * 
			 * "UniqueCode");
			 * 
			 * highLightEle(driver, findLabel, "find Label", test);
			 * 
			 * sendKeys(findTextBox,
			 * "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
			 * testdata.get("UniqueCode-w-1"),
			 * "<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>"
			 * , "Uniquecode.</div>", "Search this page textbox");
			 * 
			 * highLightEle(driver, lbRecordsLimit, "lbRecordsLimit", test);
			 * highLightEle(driver, defaultRecordsLimit, "defaultRecordsLimit", test);
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * click2(applyButton, "Click on Apply button.",
			 * CommonStrings.ApplyButton_AC.getValue(),
			 * CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			 * 
			 * click4(searchThisPage,
			 * "<div><b>*</b>Search this Page text box should displayed.</div>",
			 * "</div><b>*</b>Search this Page text box should displayed .</div>",
			 * 
			 * "Search This Page");
			 * 
			 * sendKeys(txtBxSearchThisPage,
			 * "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
			 * testdata.get("Name-W-1"),
			 * "<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>"
			 * , "Uniquecode.</div>", "Search this page textbox");
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * // highLightEle(driver, uniquecode_namelb, "uniquecode_namelb", test);
			 * 
			 * 
			 * click4(uniquecodehyperlink,
			 * "<div><b>*</b>User List window screen displyed.</div>",
			 * "</div><b>*</b>Username Role should be displayed.</div>",
			 * 
			 * "User List");
			 * 
			 * highLightEle(driver, lbUserList, "UserList label", test);
			 * 
			 * highLightEle(driver, lbUsergroup_Username_Role, "lbUsergroup_Username_Role",
			 * test);
			 * 
			 * highLightEle(driver, Usergroup_Username_Role, "Usergroup_Username_Role",
			 * test);
			 * 
			 * click4(Close_Button_User_List,
			 * "<div><b>*</b>User Group List List window screen displyed.</div>",
			 * "</div><b>*</b>User Group List List window screen displyed.</div>",
			 * 
			 * "User Group List");
			 * 
			 * 
			 * // Search by Name
			 * 
			 * highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
			 * highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * click4(ddSearchBy,
			 * "<div><b>*</b> Unique code & name menus should be displayed.</div>" +
			 * " <div><b>*</b> Click on search by Dropdown.</div>",
			 * "<div><b>*</b> Unique code & name menus should be displayed</div> <div>" +
			 * "<b>*</b>  Click on search by Dropdown.</div>", "Search by Dropdown");
			 * highLightEle(driver, Name, "Search By Name .", test);
			 * 
			 * click4(Name, "<div><b>*</b>Dropdown should closed.</div>",
			 * "</div><b>*</b>Dropdown should closed.</div>",
			 * 
			 * "Name");
			 * 
			 * highLightEle(driver, findLabel, "find Label", test);
			 * 
			 * sendKeys(findTextBox,
			 * "<div><b>*</b> Enter valid Name into ‘Search this Page’ textbox.",
			 * testdata.get("Name"),
			 * "<div><b>*</b> Name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>"
			 * , "Uniquecode.</div>", "Search this page textbox");
			 * 
			 * highLightEle(driver, lbRecordsLimit, "lbRecordsLimit", test);
			 * highLightEle(driver, defaultRecordsLimit, "defaultRecordsLimit", test);
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * click2(applyButton, "Click on Apply button.",
			 * CommonStrings.ApplyButton_AC.getValue(),
			 * CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			 * 
			 * click4(searchThisPage,
			 * "<div><b>*</b>Search this Page text box should displayed.</div>",
			 * "</div><b>*</b>Search this Page text box should displayed .</div>",
			 * 
			 * "Search This Page");
			 * 
			 * sendKeys(txtBxSearchThisPage,
			 * "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
			 * testdata.get("Name"),
			 * "<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>"
			 * , "Uniquecode.</div>", "Search this page textbox");
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * highLightEle(driver, uniquecode_namelb, "uniquecode_namelb", test);
			 * 
			 * 
			 * click4(uniquecodehyperlink,
			 * "<div><b>*</b>User List window screen displyed.</div>",
			 * "</div><b>*</b>Username Role should be displayed.</div>",
			 * 
			 * "User List");
			 * 
			 * highLightEle(driver, lbUserList, "UserList label", test);
			 * 
			 * highLightEle(driver, lbUsergroup_Username_Role, "lbUsergroup_Username_Role",
			 * test);
			 * 
			 * highLightEle(driver, Usergroup_Username_Role, "Usergroup_Username_Role",
			 * test);
			 * 
			 * click4(Close_Button_User_List,
			 * "<div><b>*</b>User Group List List window screen displyed.</div>",
			 * "</div><b>*</b>User Group List List window screen displyed.</div>",
			 * 
			 * "User Group List");
			 * 
			 * 
			 * click4(radio_Button_UserGroup,
			 * "<div><b>*</b>Radio Button should be clickable.</div>",
			 * "</div><b>*</b>Radio Button should be clickable.</div>",
			 * 
			 * "Radio Button User Group");
			 * 
			 * click4(add_Button_UserGroup,
			 * "<div><b>*</b>Field Items Registeration Screen.</div>",
			 * "</div><b>*</b>Field Items Registeration Screen.</div>",
			 * 
			 * "Add Button User Group");
			 * 
			 * sendKeys(workDescriptionTextbox,
			 * "<div><b>*</b> Enter valid work Description into ‘Work Description’ textbox."
			 * , testdata.get("WorkDescriptionTextBox"),
			 * "<div><b>*</b> Work Description Should be entered.</di><div><b>*</b> WorkDescription should be entered.</div>"
			 * , "Work Descrpiton.</div>", "WorkDescriptionTextBox");
			 * 
			 * // work Type dropdown click4(workTypeDropdown,
			 * "<div><b>*</b>Work Types should displayed.</div>",
			 * "</div><b>*</b>Work Type should displayed.</div>",
			 * 
			 * "Work Type DropDown");
			 * 
			 * sendKeys(workTypeSearchBox,
			 * "<div><b>*</b> Enter valid work Description into ‘Work Type’ textbox.",
			 * testdata.get("WorkType"),
			 * "<div><b>*</b> Work Type Should be entered.</di><div><b>*</b> WorkType should be entered.</div>"
			 * , "Work Descrpiton.</div>", "WorkDescriptionTextBox"); highLightEle(driver,
			 * workType, "worktype", test); click4(workType,
			 * "<div><b>*</b>Work Types should be clicked.</div>",
			 * "</div><b>*</b>Work Type should clicked .</div>",
			 * 
			 * "Work Type");
			 * 
			 * // Activity Details form
			 * 
			 * click4(activtyDetailsForm, "The ActivtyDetailsFormList should be clicked." +
			 * "</div>" +
			 * "<div><b>*</b> ‘ActivtyDetailsFormList’ window should be displayed." +
			 * "</div>" +
			 * "<div><b>*</b>  The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow.’"
			 * , "‘User Group List’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> ‘ActivtyDetailsFormList’ window should be displayed." +
			 * "</div>" +
			 * "<div><b>*</b> The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow.’"
			 * , "ActivtyDetailsFormList Add item");
			 * 
			 * highLightEle(driver, activtyDetailsFormlistlb, "activtyDetailsFormlistlb",
			 * test);
			 * 
			 * click4(AdvanceSearch_Activity, "The Advance Search should be clicked." +
			 * "</div>" +
			 * "<div><b>*</b> The screen contains Search by The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow, Find,Records limit dsiplayed"
			 * , "Activity Details Form List Screen’ window should be displayed." + "</div>"
			 * 
			 * +
			 * "<div><b>*</b> The screen contains Search by The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow, Find,Records limit dsiplayed"
			 * , "AdvanceSearch"); click4(AdvanceSearch_Activity,
			 * "The Advance Search should be clicked." + "</div>" +
			 * "<div><b>*</b> The screen contains Search by The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow, Find,Records limit disappear"
			 * , "Activity Details Form List Screen’ window should be displayed." + "</div>"
			 * 
			 * +
			 * "<div><b>*</b> The screen contains Search by The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow, Find,Records limit disappear"
			 * , "AdvanceSearch");
			 * 
			 * click4(cancel_Button_Activity, "The Cancel button should be clicked." +
			 * "</div>" +
			 * "<div><b>*</b> Field Items Registration screen’ window should be displayed.",
			 * "Field Items Registration screen’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> ‘User Group  List’ window is displayed." + "</div>" +
			 * "<div><b>*</b> The screen contains unique code’ and ‘Name’",
			 * "Field Items Registration");
			 * 
			 * click4(activtyDetailsForm, "The ActivtyDetailsFormList should be clicked." +
			 * "</div>" +
			 * "<div><b>*</b> ‘ActivtyDetailsFormList’ window should be displayed." +
			 * "</div>" +
			 * "<div><b>*</b>  The screen contains 'ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow.’"
			 * , "ActivtyDetailsFormList’ window should be displayed." + "</div>" +
			 * "<div><b>*</b> ‘ActivtyDetailsFormList’ window should be displayed." +
			 * "</div>" +
			 * "<div><b>*</b> The screen contains ActivtyDetailsForm’ and ‘Review/ApprovalWorkflow.’"
			 * , "ActivtyDetailsFormList Add item");
			 * 
			 * // ------------------------------------search------------------------
			 * 
			 * // Activity
			 * 
			 * highLightEle(driver, lbActivityDetailsFormList,
			 * "lbActivityDetailsFormList Label.", test);
			 * 
			 * TimeUtil.shortWait(); //
			 * ---------------------------------------------------------------
			 * click4(ddSearchByActivity,
			 * "<div><b>*</b> Activity Details Form &  Review Approval menus should be displayed.</div>"
			 * + " <div><b>*</b> Click on search by Dropdown.</div>",
			 * "<div><b>*</b> Activity Details Form & Review/Approval Work Fflow  menus should be displayed</div> <div>"
			 * + "<b>*</b>  Click on search by Dropdown.</div>", "Search by Dropdown");
			 * 
			 * highLightEle(driver, ActivityDetails, "Search By ActivityDetails Form .",
			 * test);
			 * 
			 * click4(ActivityDetails, "<div><b>*</b>Dropdown should closed.</div>",
			 * "</div><b>*</b>Dropdown should closed.</div>",
			 * 
			 * "ActivityDetails");
			 * 
			 * highLightEle(driver, findLabel1, "findLabel1", test);
			 * 
			 * sendKeys(findTextBoxActivity,
			 * "<div><b>*</b> Enter valid Activity form  into find  textbox.",
			 * testdata.get("Activity Details  Form"),
			 * "<div><b>*</b>  Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>"
			 * , "Activity form .</div>", "Find textbox");
			 * 
			 * highLightEle(driver, recordsLimitActivitylb, "recordsLimitActivity", test);
			 * highLightEle(driver, recordsLimitActivity, "recordsLimitActivity", test);
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * click2(applybutton_Activity, "Click on Apply button.",
			 * CommonStrings.ApplyButton_AC.getValue(),
			 * CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			 * 
			 * click4(SearcthThisPage_Activity,
			 * "<div><b>*</b>Search this Page text box should displayed.</div>",
			 * "</div><b>*</b>Search this Page text box should displayed .</div>",
			 * 
			 * "Search This Page");
			 * 
			 * sendKeys(txtBxSearchThisPage_Activity,
			 * "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
			 * testdata.get("Activity Details  Form"),
			 * "<div><b>*</b> Activity Details  Form Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>"
			 * , "Uniquecode.</div>", "Search this page textbox");
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * // highLightEle(driver, activityDetailsFormlb, "activityDetailsFormlb",
			 * test);
			 * 
			 * 
			 * highLightEle(driver, reviewApprovallb, "reviewApprovallb", test);
			 * 
			 * click4(review_Approval_Hyperlink,
			 * "<div><b>*</b>Work flow details displyed.</div>",
			 * "</div><b>*</b>no of reviews & no of approvals should be displayed.</div>",
			 * 
			 * "Workflow Details");
			 * 
			 * 
			 * highLightEle(driver, lbWorkflowDetails, "lbWorkflowDetails", test);
			 * highLightEle(driver, noOFReviews, "noOFReviews", test);
			 * 
			 * highLightEle(driver, noOFApprovals, "noOFApprovals", test);
			 * 
			 * highLightEle(driver, approvalGroupListlb, " approvalGroupListlb", test);
			 * 
			 * highLightEle(driver, userGroupCodelabel, "userGroupCodelabel", test);
			 * highLightEle(driver, userName_Rolelabel, " userName_Rolelabel", test);
			 * highLightEle(driver, userName_RoleWorkFlow, " userName_Role", test);
			 * 
			 * click4(Close_Button_User_List_Workflow,
			 * "<div><b>*</b>Activity Details Form  List window screen displyed.</div>",
			 * "</div><b>*</b> Activity Details Formwindow screen displyed.</div>",
			 * 
			 * "Activity Details Form List");
			 * 
			 * // Search by Review Approval
			 * 
			 * // ------------------------------------search------------------------
			 * 
			 * // Activity
			 * 
			 * 
			 * highLightEle(driver, lbActivityDetailsFormList,
			 * "lbActivityDetailsFormList Label.", test);
			 * 
			 * TimeUtil.shortWait(); //
			 * ---------------------------------------------------------------
			 * click4(ddSearchByActivity,
			 * "<div><b>*</b> Activity Details Form &  Review Approval menus should be displayed.</div>"
			 * + " <div><b>*</b> Click on search by Dropdown.</div>",
			 * "<div><b>*</b> Activity Details Form & Review/Approval Work Fflow  menus should be displayed</div> <div>"
			 * + "<b>*</b>  Click on search by Dropdown.</div>", "Search by Dropdown");
			 * 
			 * highLightEle(driver, reviewApproval, "Search By Review Approval .", test);
			 * 
			 * click4(reviewApproval, "<div><b>*</b>Dropdown should closed.</div>",
			 * "</div><b>*</b>Dropdown should closed.</div>",
			 * 
			 * "Review Approval");
			 * 
			 * highLightEle(driver, findLabel1, "findLabel1", test);
			 * 
			 * sendKeys(findTextBoxActivity,
			 * "<div><b>*</b> Enter valid Activity form  into find  textbox.",
			 * testdata.get("Review/Approval Workflow"),
			 * "<div><b>*</b>  Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>"
			 * , "Revie/Approval Workflow.</div>", "Find textbox");
			 * 
			 * highLightEle(driver, recordsLimitActivitylb, "recordsLimitActivity", test);
			 * highLightEle(driver, recordsLimitActivity, "recordsLimitActivity", test);
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * click2(applybutton_Activity, "Click on Apply button.",
			 * CommonStrings.ApplyButton_AC.getValue(),
			 * CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			 * 
			 * TimeUtil.shortWait();
			 * 
			 * highLightEle(driver, activityDetailsFormlb, "activityDetailsFormlb", test);
			 * 
			 * highLightEle(driver, reviewApprovallb, "reviewApprovallb", test);
			 * 
			 * click4(review_Approval_Hyperlink,
			 * "<div><b>*</b>Work flow details displyed.</div>",
			 * "</div><b>*</b>no of reviews & no of approvals should be displayed.</div>",
			 * 
			 * "Workflow Details");
			 * 
			 * highLightEle(driver, noOFReviews, "noOFReviews", test);
			 * 
			 * highLightEle(driver, noOFApprovals, "noOFApprovals", test);
			 * 
			 * highLightEle(driver, approvalGroupListlb, " approvalGroupListlb", test);
			 * 
			 * highLightEle(driver, userGroupCodelabel, "userGroupCodelabel", test);
			 * highLightEle(driver, userName_Rolelabel, " userName_Rolelabel", test);
			 * highLightEle(driver, userName_RoleWorkFlow, " userName_Role", test);
			 * 
			 * 
			 * click4( Close_Button_User_List_Workflow,
			 * "<div><b>*</b>Activity Details Form  List window screen displyed.</div>",
			 * "</div><b>*</b> Activity Details Formwindow screen displyed.</div>",
			 * 
			 * "Review Approval List");
			 * 
			 * 
			 * click4(radio_Button_Activity_Details,
			 * "<div><b>*</b>Radio Button should be clickable.</div>",
			 * "</div><b>*</b>Radio Button should be clickable.</div>",
			 * 
			 * "Radio Button Activity Details");
			 * 
			 * click4(add_Button_Activity_Details,
			 * "<div><b>*</b>Field Items Registeration Screen.</div>",
			 * "</div><b>*</b>Field Items Registeration Screen.</div>",
			 * 
			 * "Add Button Activity Details");
			 * 
			 * // Search by Review Approval
			 * 
			 * // prioritydropdown click4(prioritydropdown,
			 * "<div><b>*</b>Priority Low and Medium and High should displayed.</div>",
			 * "</div><b>*</b>Priority Low and Medium and High should displayed.</div>",
			 * 
			 * "PriorityDropDown");
			 * 
			 * click4(priority_High,
			 * "<div><b>*</b>Select Priority High and dropdown should be closed.</div>",
			 * "</div><b>*</b>Select Priority High and dropdown should be closed.</div>",
			 * 
			 * "Priority_High");
			 * 
			 * // select high
			 * 
			 * // Standard Duration text box sendKeys(StandardDurationTextbox,
			 * "<div><b>*</b> Enter valid Standard Duration into ‘Standard Duration’ textbox."
			 * , testdata.get("StandardDurationTextBox"),
			 * "<div><b>*</b> Work Description Should be entered.</di><div><b>*</b> Standard Duration should be entered.</div>"
			 * , "Standard Duration.</div>", "StandardDurationTextbox");
			 * 
			 * sendKeys(workDependencyTextbox,
			 * "<div><b>*</b> Enter valid work Dependency into ‘Work Dependency’ textbox.",
			 * testdata.get("WorkDescriptionTextBox"),
			 * "<div><b>*</b> WorkDependencyTextBox Should be entered.</di><div><b>*</b> WorkDependency should be entered.</div>"
			 * , "WorkDependencyTextBox.</div>", "WorkDependencyTextBox");
			 * 
			 * click4(submitButtonField,
			 * "<div><b>*</b>Submit button should be clickable.</div>",
			 * "</div><b>*</b>Submit button should be clickable.</div>",
			 * 
			 * "submit button"); switchToDefaultContent(driver);
			 */

		}
	}

}
