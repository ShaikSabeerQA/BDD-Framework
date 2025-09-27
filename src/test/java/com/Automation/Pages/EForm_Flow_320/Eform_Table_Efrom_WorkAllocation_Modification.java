package com.Automation.Pages.EForm_Flow_320;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Eform_Table_Efrom_WorkAllocation_Modification extends ActionEngine {
	ESign esign = PageFactory.initElements(driver, ESign.class);

	// - main Document Code

	public static String initMainDocUniqueCode = "";

	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

//        System.out.println("=="+docTitleText);

	}

	public static String taskType = "CFT_Task_23424";
	public static String eform = "Eform";

	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuEformManager)
	WebElement eForm_Manager_menu;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

	@FindBy(xpath = "//a[text()='E-Form Manager']/following-sibling::ul[@id='DMS_E-Form Manager']/descendant::a[text()='Initiate']")
	WebElement initiate_menu;

	@FindBy(id = "DMS_E-Form Manager_Initiate_MENU0116")
	WebElement eForm_Table;

	@FindBy(id = "DMS_E-Form Manager_Initiate_MENU0115")
	WebElement eformMenu;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement eformTable_heading;

	@FindBy(xpath = "//label[@for='EformTable_EformTableCode']")
	WebElement lbl_uniqueCode;

	@FindBy(xpath = "//label[@for='EformTable_EformTableCode']/following-sibling::input")
	WebElement txtbox_Uniquecode;

	@FindBy(xpath = "//label[@for='EformTable_EformTableDesc']")
	WebElement lbl_DocumentDescription;

	@FindBy(xpath = "//input[@id='EformTable_EformTableDesc']")
	WebElement txtBox_DocumentDescription;

	@FindBy(xpath = "//label[@for='EformTable_EFormTableType']")
	WebElement lbl_Module;

	@FindBy(xpath = "//label[@for='EformTable_EFormTableType']/following-sibling::div/child::label")
	WebElement lbl_DocumentManager;

	@FindBy(xpath = "//label[@for='EformTable_TableTypClm']")
	WebElement lbl_TaskType;

	@FindBy(xpath = "//span[@id='select2-EformTable_TableTypClm-container']")
	WebElement taskType_Dropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement taskType_Textbox;

	@FindBy(xpath = "//input[@class='select2-search__field']/parent::span/following-sibling::span/child::ul/child::li")
	WebElement taskTypeOption;

	@FindBy(xpath = "//label[@for='EformTable_EntryFieldsCountTxt']")
	WebElement lbl_EntryField;

	@FindBy(xpath = "//label[@for='EformTable_EntryFieldsCountTxt']/following-sibling::input")
	WebElement entryField_txtBox;

	@FindBy(xpath = "//label[@for='EformTabSectionList_0__EntryFldCode']")
	WebElement lbl_EntryFieldCode;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_0__EntryFldCode']")
	WebElement entryFieldCode_txtBox;

	@FindBy(xpath = "//label[@for='EformTabSectionList_0__EntryFldDesc']")
	WebElement lbl_DocumentDescription2;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_0__EntryFldDesc']")
	WebElement documentDescription_txtBox;

	@FindBy(xpath = "//label[@for='EformTabSectionList_0__Datatype']")
	WebElement lbl_DataType;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_0__Datatype-container']")
	WebElement dataType_Dropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dataType_Txtbox;

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[1]")
	WebElement dataType_Option;

	@FindBy(xpath = "//label[@for='EformTabSectionList_0__FieldType']")
	WebElement lbl_FieldType;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_0__FieldType-container']")
	WebElement fieldType_Dropdown;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement fieldType_txtBox;

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/child::span/following-sibling::span/ul/li[1]")
	WebElement fieldType_Option;

//	@FindBy(xpath = "//input[@class='select2-search__field']")
//	WebElement findType_Txtbox;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button[2]")
	WebElement viewExisting_button;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button[1]")
	WebElement submit_button;

	@FindBy(xpath = "//span[text()='E-Form Table' and @class='caliber-sub-title-1 mt-2' ]")
	WebElement eform_View_Heading;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement clientSearch_button;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement clientSearch_TextBox;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement advancedSearch_Button;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']")
	WebElement btnTotalRecord;

	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement crossButton;

	@FindBy(xpath = "//input[@id='PageSize']/preceding-sibling::label")
	WebElement lbl_RecordsPerPage;

	@FindBy(xpath = "//input[@id='PageSize']")
	WebElement recordsPerPage_txtBox;

	@FindBy(xpath = "//input[@id='PageNo']/preceding-sibling::label")
	WebElement lbl_PageNo;

	@FindBy(xpath = "//input[@id='PageNo']")
	WebElement pageNo_txtBox;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lbl_SearchBy;

	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
	WebElement searchBy_Dropdown;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[1]")
	WebElement dd_Top250Records;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[2]")
	WebElement dd_Uniquecode;

	@FindBy(id = "SrhUniqueCode")
	WebElement uniqueCode_textbox;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[3]")
	WebElement dd_DocumentDescription;

	@FindBy(id = "SrhDescription")
	WebElement description_textbox;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[4]")
	WebElement dd_InitiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(id = "displayBtn")
	WebElement apply_button;

	@FindBy(xpath = "//span[@class='popup-close-button iframe-popup-close-button']")
	WebElement cross_Button_View_Existing;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	@FindBy(xpath = "//button[@id='btnModal_EForm_EformTable']")
	WebElement eformTableAdditem_btn;

	@FindBy(id = "EForm_EformTablebtnClientSearch")
	WebElement clientSearchBtn_Ef;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement clientSearch_txtBox_Ef;

	@FindBy(xpath = "//span[@id='EForm_EformTablebtnAdvSearch']")
	WebElement advanceSearchBtn_Ef;

	@FindBy(xpath = "//span[@id='EForm_EformTable_CloseBtn']")
	WebElement crossIcon_Ef;

	@FindBy(xpath = "//span[@id='select2-EForm_EformTable_selectDdl-container']")
	WebElement searchByDropDown_Ef;

	@FindBy(xpath = "//ul[@id='select2-EForm_EformTable_selectDdl-results']/child::li[1]")
	WebElement uniqueCode_Option;

	@FindBy(xpath = "//ul[@id='select2-EForm_EformTable_selectDdl-results']/child::li[2]")
	WebElement description_Option;

	@FindBy(xpath = "//input[@id='EForm_EformTable_FindTxt']")
	WebElement findTextbox_Ef;

	@FindBy(xpath = "//input[@id='EForm_EformTable_DisplayBtn']")
	WebElement applyButton_Ef;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::td[1]/input")
	WebElement radioButton_Ef;

	@FindBy(xpath = "//button[@id='EForm_EformTable_selectBtn']")
	WebElement addButton_Ef;

	@FindBy(xpath = "//label[@for='EForm_DynamicFormCode']/following-sibling::input")
	WebElement codeCaption_Ef;

	@FindBy(xpath = "//label[@for='EForm_EformTitle']/following-sibling::input")
	WebElement eformTitle_Ef;

	@FindBy(xpath = "//label[@for='EForm_DynamicFormDesc']/following-sibling::input")
	WebElement descriptionCaption_Ef;

	@FindBy(xpath = "//label[@for='EForm_EformTypeLbl']/following-sibling::div/child::label")
	WebElement eformType_Value;

	@FindBy(xpath = "//label[@for='EForm_EFormTableLbl']/following-sibling::div/child::label")
	WebElement eformTable_Value;

	@FindBy(xpath = "//button[@id='btnModal_EForm_RevAppWrkFlw']")
	WebElement addButtonRevAppWrkFlow;

	@FindBy(xpath = "//div[@id='EForm_RevAppWrkFlwWorkflowListTab_wrapper']/descendant::tbody/child::tr/child::td[2]")
	WebElement workflow_Title;

	@FindBy(xpath = "//span[@id='EForm_RevAppWrkFlwbtnClientSearch']")
	WebElement clientSearch_RAW;

	@FindBy(xpath = "//div[@id='EForm_RevAppWrkFlwWorkflowListTab_filter']/descendant::input")
	WebElement clientSearchTextbox;

	@FindBy(xpath = "//span[@id='EForm_RevAppWrkFlwbtnAdvSearch']")
	WebElement advancedSearch_RAW;

	@FindBy(xpath = "//span[@id='select2-EForm_RevAppWrkFlw_selectDdl-container']")
	WebElement searchByDropDown_RAW;

	@FindBy(xpath = "//ul[@id='select2-EForm_RevAppWrkFlw_selectDdl-results']/child::li[1]")
	WebElement uniqueCode_Option_RAW;

	@FindBy(xpath = "//ul[@id='select2-EForm_RevAppWrkFlw_selectDdl-results']/child::li[2]")
	WebElement title_Option_RAW;

	@FindBy(xpath = "//input[@id='EForm_RevAppWrkFlw_FindTxt']")
	WebElement findTextBox_RAW;

	@FindBy(xpath = "//input[@id='EForm_RevAppWrkFlw_DisplayBtn']")
	WebElement applyButton_RAW;

	@FindBy(xpath = "//button[@id='EForm_RevAppWrkFlw_selectBtn']")
	WebElement addButton_RAW;

	@FindBy(xpath = "//table[@id='EForm_RevAppWrkFlwWorkflowListTab']/descendant::td[1]/input")
	WebElement radioButton_RAW;

	@FindBy(xpath = "//label[@for='EForm_FormFieldList_0__FieldId']/following-sibling::div")
	WebElement columnCaption_Value;

	@FindBy(xpath = "//label[@for='EForm_FormFieldList_0__FieldDesc']/following-sibling::div")
	WebElement columnField_Value;

	@FindBy(xpath = "//label[@for='EForm_FormFieldList_0__Datatype']/following-sibling::div")
	WebElement controlType_Value;

	@FindBy(xpath = "//input[@class='CheckCls caliber-labeled-option']")
	WebElement checkbox_Select;

	@FindBy(xpath = "//span[@id='select2-WorkflowType_0-container']")
	WebElement workFlowType_dd;

	@FindBy(xpath = "//input[@role='searchbox']")
	WebElement workFlowType_textBox;

	@FindBy(xpath = "//ul[@id='select2-WorkflowType_0-results']/child::li[1]")
	WebElement initiatorOption_WorkFlowType;

	@FindBy(xpath = "//label[@for='EForm_FormFieldList_0__FldInfo']")
	WebElement fieldInformation_textBox;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/button[2]")
	WebElement viewExistingBtn;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/button[1]")
	WebElement submit_Btn;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;

//-------------------------------Modification-------------------
	@FindBy(xpath = "//ul[@id='DMS_E-Form Manager_Modify']/preceding-sibling::a")
	WebElement modification_Menu;

	@FindBy(xpath = "//a[@id='DMS_E-Form Manager_Modify_MENU0101']")
	WebElement workAllocationMapping;

	@FindBy(xpath = "//a[@id='DMS_E-Form Manager_Modify_MENU0128']")
	WebElement mailConfiguration;

	@FindBy(xpath = "(//span[@class='cke_toolgroup'])[2]/child::a[3]")
	WebElement mailFields;

	@FindBy(xpath = "//button[@id='btnModal_WorkAllocationStage_0']")
	WebElement addItem_AfterDocPrep_Init;

	@FindBy(xpath = "//button[@id='btnModal_WorkAllocationStage_1']")
	WebElement addItem_AfterDocPrep_App;

	@FindBy(xpath = "//button[@id='btnModal_WorkAllocationStage_2']")
	WebElement addItem_AfterPublish_App;

	@FindBy(xpath = "//button[@id='btnModal_WorkAllocationStage_3']")
	WebElement addItem_AfterPrintReq_App;

	@FindBy(xpath = "//button[@id='btnModal_WorkAllocationStage_4']")
	WebElement addItem_AfterPrint;

	@FindBy(xpath = "//button[@id='btnModal_WorkAllocationStage_4']")
	WebElement addItem_PrintType;

	@FindBy(xpath = "//span[@id='WorkAllocationStage_0btnClientSearch']")
	WebElement searchButton_WACL;

	@FindBy(xpath = "//div[@id='WorkAllocationStage_0quick-search-div']/descendant::input")
	WebElement searchThisPage_Textbox_WACL;

	@FindBy(xpath = "//span[@id='WorkAllocationStage_0btnAdvSearch']")
	WebElement advancedSearchButton_WACL;

	@FindBy(xpath = "//span[@id='WorkAllocationStage_0_CloseBtn']")
	WebElement crossButton_WACL;

	@FindBy(xpath = "//input[@id='WorkAllocationStage_0_FindTxt']")
	WebElement controlName_TextBox;

	@FindBy(xpath = "//input[@id='WorkAllocationStage_0_RecordLimit']")
	WebElement recordLimit_WACL;

	@FindBy(xpath = "//input[@id='WorkAllocationStage_0_DisplayBtn']")
	WebElement applyButton_WACL;

	@FindBy(xpath = "//button[@id='WorkAllocationStage_0_selectBtn']")
	WebElement addButton_WACL;

	@FindBy(xpath = "//a[@id='btnModal_WorkAllocationMapping_Remarks callmodal']")
	WebElement remarks_Reasons_Hyperlink;

	@FindBy(xpath = "//textarea[@id='WorkAllocationMapping_Remarks']")
	WebElement remarksReasons_Textbox;

	@FindBy(xpath = "(//div[@id='screenactionbuttons'])[2]/child::button")
	WebElement submitButton_WAMModification;

	@FindBy(xpath = "//a[@id='btnModal_WorkAllocationMapping_Remarks']")
	WebElement addHyperLink_WAM;
	
	@FindBy(xpath = "//span[@id='WorkAllocationMapping_RemarksbtnClientSearch']")
	WebElement clientSearch_RemarksReasons_WAM;
	
	@FindBy(xpath = "//div[@id='WorkAllocationMapping_Remarksquick-search-div']/descendant::input")
	WebElement searchTextBox_RemarksReasons_WAM;

	@FindBy(xpath = "//div[@id='ListTabStd_wrapper']/descendant::tbody/tr[1]/td[1]/input")
	WebElement selectRemarks;

	@FindBy(id = "WorkAllocationMapping_Remarks_selectBtn")
	WebElement addButton_Remarks_DT;

	// ------------------------------Audit Trails-----------------------

	@FindBy(xpath = "//label[@for='EformTableV1_EformTableCode']/following-sibling::span")
	WebElement valUniqueCode;

	@FindBy(xpath = "//label[@for='EformTableV1_EformTableDesc']/following-sibling::span")
	WebElement valDescription;

	@FindBy(xpath = "//label[@for='EformTableV1_EFormTableType']/following-sibling::span")
	WebElement valModule;

	@FindBy(xpath = "//label[@for='EformTableV1_TableTypClm']/following-sibling::span")
	WebElement valtaskType;

	@FindBy(xpath = "//label[@for='EformTableV1_EntryFieldsCountTxt']/following-sibling::span")
	WebElement valEntryFields;

	@FindBy(xpath = "//label[@for='EformTableV1_EformTabSectionList_0__EntryFldCode']/parent::div/child::div/child::span")
	WebElement valentryFieldCode;

	@FindBy(xpath = "//label[@for='EformTableV1_EformTabSectionList_0__EntryFldDesc']/following-sibling::span")
	WebElement valDocDescription;

	@FindBy(xpath = "//label[@for='EformTableV1_EformTabSectionList_0__Datatype']/parent::div/child::div/child::span")
	WebElement valDataType;

	@FindBy(xpath = "//label[@for='EformTableV1_EformTabSectionList_0__FieldType']/parent::div/child::div/child::span")
	WebElement valFieldType;

	public void eForm_Table(HashMap<String, String> testData) throws Throwable {
		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(6);
		}
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
				"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
						+ "<div><b>*</b> Initiate menu should be displayed.</div>",
				"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
				"E-Form Manager menu");
		click2(initiate_menu, "Click on Initiate menu.",
				"<div><b>*</b> Initiate menu should be clicked.</div>"
						+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
				"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
		click2(eForm_Table, "Click on E-Form Table menu.",
				"<div><b>*</b> E-Form Table menu should be clicked.</div>"
						+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
				"E-Form Table menu.</div>"
						+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
				"E-Form Table menu");
		switchToBodyFrame(driver);
		highLightEle(driver, eformTable_heading, "eformTable_heading", test);
		highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
		sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", testData.get("uniqueCode1") + s,
				"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
				"Unique Code textbox");

		highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
		sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
				testData.get("docDescription") + s,
				"Entered data should be displayed in the Document Description textbox.", "Document Description textbox",
				"Document Description textbox");
		highLightEle(driver, lbl_Module, "eformTable_heading", test);
		highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
		highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
		click2(taskType_Dropdown, "Click on Task Type Dropdown.",
				"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
						+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
				"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
				"Task Type Dropdown");
		sendKeys(taskType_Textbox, "Enter valid data into the textbox", taskType,
				"Entered data should be displayed in the textbox.", "Task Type", "Task Type");
		click4(taskTypeOption,
				"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
				"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.", "Task Type");
		highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//		sendKeys(entryField_txtBox, "Enter valid data into the Entry Field textbox.",testData.get("entryField"),
//				"Entered data should be displayed in the Entry Field textbox.", "Entry Field textbox",
//				"Entry Field textbox");
		highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
		sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
				testData.get("entryFieldCode") + s, "Entered data should be displayed in the Entry Field Code textbox.",
				"Entry Field Code textbox", "Entry Field Code textbox");
		highLightEle(driver, lbl_DocumentDescription2, "eformTable_heading", test);
		sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
				testData.get("docDescription2"),
				"Entered data should be displayed in the Document Description textbox.", "Document Description textbox",
				"Document Description textbox");
		highLightEle(driver, lbl_DataType, "eformTable_heading", test);
		click2(dataType_Dropdown, "Click on Data Type Dropdown.",
				"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
						+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
				"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
				"Data Type Dropdown");
		sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testData.get("dataType"),
				"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
		click4(dataType_Option, "", "", "File Attchment(s) option");
		TimeUtil.longwait();
		click2(fieldType_Dropdown, "Click on Filed Type Dropdown.",
				"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
						+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
				"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
				"Filed Type Dropdown");
		sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", testData.get("fieldType"),
				"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
		click4(fieldType_Option, "", "", "Internal DMS option");
		highLightEle(driver, lbl_FieldType, "eformTable_heading", test);
		click2(lbl_FieldType, "Click on Field Type Dropdown.",
				"<div><b>*</b> Field Type Dropdown should be clicked.</div>"
						+ "<div><b>*</b> All the Registered Field Types should be displayed.</div>",
				"Field Type Dropdown.</div>" + "<div><b>*</b> All the Registered Field Types are displayed.</div>",
				"Field Type Dropdown");
		click2(viewExisting_button, "Click on View Existing Button.",
				"<div><b>*</b> View Existing Button should be clicked.</div>"
						+ "<div><b>*</b> E-Form Table window should be displayed.</div>",
				"View Existing Button.</div>" + "<div><b>*</b> E-Form Table window is displayed.</div>",
				"View Existing Button");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
		highLightEle(driver, clientSearch_button, "eformTable_heading", test);
		highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
		highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
		highLightEle(driver, crossButton, "eformTable_heading", test);
		highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
		highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
		highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
		highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
		highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
		highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code ,Document Description and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Unique Code ,Document Description and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Top250Records, "Click on Top 250 Recors option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code ,Document Description and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Unique Code ,Document Description and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Uniquecode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked and textbox should be displayed.",
				"Unique Code option and textbox is displayed.", "Unique Code option");
		sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
				"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
		highLightEle(driver, apply_button, "btnApplyApp", test);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code ,Document Description and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Unique Code ,Document Description and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_DocumentDescription, "Click on Document Description option.",
				"<div><b>*</b> Document Description option should be clicked "
						+ "<div><b>*</b> Like textbox should be displayed.",
				"Document Description option." + "<div><b>*</b> Like textbox is displayed.",
				"Document Description option");
		sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
//				testData.get("uniqueCode1"),
				"Entered data should be displayed in the Like textbox.", "Document Description",
				"Document Description");
		highLightEle(driver, apply_button, "btnApplyApp", test);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code ,Document Description and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Unique Code ,Document Description and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");

		click2(dd_InitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code ,Document Description and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Unique Code ,Document Description and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Uniquecode, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked and textbox should be displayed.",
				"Unique Code option and textbox is displayed.", "Unique Code option");
		sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//				testData.get("uniqueCode1"),
				"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
		highLightEle(driver, apply_button, "btnApplyApp", test);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> E-Form Table-Particulars window should be displayed.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> E-Form Table-Particulars window is displayed.</div>",
				"Record appeared based on search criteria");

		click4(cross_Button_View_Existing,
				"<div><b>*</b> E-Form Table-Particulars window should be closed.</div>"
						+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> E-Form Table-Particulars window is closed.</div>"
						+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
				"Cross icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(submit_Btn, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign("password",
				"<div><b>*</b> E-Form Table Registration Initiated Unique Code: {Unique Code} should be displayed as confirmation message",
				"<div><b>*</b> E-Form Table Registration Initiated Unique Code: {Unique Code} is displayed as confirmation message");
		saveUniqueCode(driver, confirmationTextApproval);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		TimeUtil.longwait();
		highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
		highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Document Type Modification screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Type Modification screen is displayed</div>",
				"Done button");

		switchToDefaultContent(driver);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
				"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
						+ "<div><b>*</b> Initiate menu should be displayed.</div>",
				"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
				"E-Form Manager menu");
		click2(initiate_menu, "Click on Initiate menu.",
				"<div><b>*</b> Initiate menu should be clicked.</div>"
						+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
				"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
		click4(eformMenu, "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>", "E-Form menu");
		switchToBodyFrame(driver);
		click4(eformTableAdditem_btn, "<div><b>*</b> E-Form TableList window should be displayed.",
				"<div><b>*</b> E-Form TableList window is displayed.", "EForm Table Add Item Button.");
		if (clientSearch_txtBox_Ef.isDisplayed()) {
			sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
					initMainDocUniqueCode, "Entered data should be displayed in the 'Search This Page' textbox.",
					"Eform Table", "Eform Table");
		} else {
			click2(clientSearchBtn_Ef, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
					initMainDocUniqueCode, "Entered data should be displayed in the 'Search This Page' textbox.",
					"Eform Table", "Eform Table");
		}
		click2(advanceSearchBtn_Ef, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advance Seach icon");
		click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advance Seach icon");
		click4(searchByDropDown_Ef,
				"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
				"Search By Dropdown");
		@SuppressWarnings("unused")
		String eForm = eform + s;
		click4(uniqueCode_Option, "", "", "Unique Code option");
		sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", initMainDocUniqueCode,
				"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
		click4(searchByDropDown_Ef,
				"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
				"Search By Dropdown");
		click4(description_Option, "", "", "Description option");
		sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", initMainDocUniqueCode,
				"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
		click2(radioButton_Ef, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
		click2(addButton_Ef, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> Eform Table should be selected.</div>"
						+ "<div><b>*</b> PDF Table Generator List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
						+ "<div><b>*</b> PDF Table Generator List should be closed.</div>",
				"Add button");
		sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.", testData.get("codeCaption") + s,
				"Entered data should be displayed in the Code Caption textbox.", "Code Caption", "Code Caption");
		sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.", testData.get("codeCaption") + s,
				"Entered data should be displayed in the Eform Title textbox.", "Eform Title", "Eform Title");
		sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
				testData.get("codeCaption") + s, "Entered data should be displayed in the Description Caption textbox.",
				"Description Caption", "Description Caption");
		highlightElement(driver, eformType_Value);
		highlightElement(driver, eformTable_Value);
		click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow List window is displayed.", "Review/Approval Workflow Add Item button");
		if (clientSearchTextbox.isDisplayed()) {

			sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("workFlow"),
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");
		} else {
			click2(clientSearch_RAW, "Click on 'Search This Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("workFlow"),
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");
		}
		click2(advancedSearch_RAW, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advance Search icon");
		click2(advancedSearch_RAW, "Again click on Advance Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advance Search icon");
		click4(searchByDropDown_RAW,
				"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
				"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
				"Search By Dropdown");
		click4(uniqueCode_Option_RAW, "", "", "Unique Code Option");
		sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testData.get("workFlow"),
				"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
		String workFlowTitle = workflow_Title.getText();
		click4(searchByDropDown_RAW,
				"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
				"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
				"Search By Dropdown");
		click4(title_Option_RAW, "", "", "Unique Code Option");
		sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", workFlowTitle,
				"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
				"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
		click2(radioButton_RAW, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
		click2(addButton_RAW, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> WorkFlow should be selected.</div>"
						+ "<div><b>*</b> Workflow List window should be closed.</div>"
						+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
				"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
						+ "<div><b>*</b> Workflow List window should be closed.</div>"
						+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
				"Add button");
		highlightElement(driver, columnCaption_Value);
		highlightElement(driver, columnField_Value);
		highlightElement(driver, controlType_Value);
		SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
		click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
				"<div><b>*</b> Textbox along with available options are displayed.", "'Workflow Type' select dropdown");
		sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testData.get("initiator"),
				"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
		click4(initiatorOption_WorkFlowType,
				"<div><b>*</b> The selected option should be displayed against Workflow Type.",
				"<div><b>*</b> The selected option is displayed against Workflow Type.", "Initiator option");
		sendKeys(fieldInformation_textBox, "Enter valid data into the Field Information textbox.",
				testData.get("filedItemInformation"),
				"Entered data should be displayed in the Field Information textbox.", "Field Information",
				"Field Information");

		click2(viewExistingBtn, "Click on View Existing Button.",
				"<div><b>*</b> View Existing Button should be clicked.</div>"
						+ "<div><b>*</b> E-Form window should be displayed.</div>",
				"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
				"View Existing Button");
		TimeUtil.shortWait();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
//				highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
		highLightEle(driver, clientSearch_button, "eformTable_heading", test);
		if (clientSearch_TextBox.isDisplayed()) {
			sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("viewExistingcodeCaption"),
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");
		} else {

			click2(clientSearch_button, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
					testData.get("viewExistingcodeCaption"),
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");
		}
		highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
		highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
		highLightEle(driver, crossButton, "eformTable_heading", test);
		highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
		highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
		highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
		highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
		highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
		highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records,  Code Caption , Description Caption and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Top250Records, "Click on Top 250 Recors option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records,  Code Caption , Description Caption and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Uniquecode, "Click on Code Caption option.",
				"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
				"Code Caption option and textbox is displayed.", "Code Caption option");
		sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", testData.get("viewExistingcodeCaption"),
				"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
		highLightEle(driver, apply_button, "btnApplyApp", test);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records,  Code Caption , Description Caption and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_DocumentDescription, "Click on Description Caption option.",
				"<div><b>*</b> Description Caption option should be clicked "
						+ "<div><b>*</b> Like textbox should be displayed.",
				"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
				"Description Caption option");
		sendKeys(description_textbox, "Enter valid data into the Like textbox.",
				testData.get("viewExistingDescriptionCaption"), "Entered data should be displayed in the Like textbox.",
				"Description Caption", "Description Caption");
		highLightEle(driver, apply_button, "btnApplyApp", test);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records,  Code Caption , Description Caption and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");

		click2(dd_InitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records,  Code Caption , Description Caption and "
						+ "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Uniquecode, "Click on Code Caption option.",
				"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
				"Code Caption option and textbox is displayed.", "Code Caption option");
		sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", testData.get("viewExistingcodeCaption"),
				"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
		highLightEle(driver, apply_button, "btnApplyApp", test);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
				"Record appeared based on search criteria");

		click4(cross_Button_View_Existing,
				"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
						+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> E-Form-Particulars window is closed.</div>"
						+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
				"Cross icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(submit_Btn, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		esign.e_Sign("password",
				"<div><b>*</b> E-Form Table Registration Initiated Unique Code: {Unique Code} should be displayed as confirmation message",
				"<div><b>*</b> E-Form Table Registration Initiated Unique Code: {Unique Code} is displayed as confirmation message");
		saveUniqueCode(driver, confirmationTextApproval);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		TimeUtil.longwait();
		highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
		highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Document Type Modification screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Type Modification screen is displayed</div>",
				"Done button");

		switchToDefaultContent(driver);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
				"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
						+ "<div><b>*</b> Initiate menu should be displayed.</div>",
				"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
				"E-Form Manager menu");
		click2(modification_Menu, "Click on Modify menu.",
				"<div><b>*</b> Modify menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>",
				"Modify menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>", "Modify menu");
		click4(workAllocationMapping,
				"<div><b>*</b> Work Allocation Mapping Modification screen should be displayed.</div>",
				"<div><b>*</b> Work Allocation Mapping Modification screen is displayed.</div>",
				"Work Allocation Mapping menu");
		switchToBodyFrame(driver);

		if (clientSearch_TextBox.isDisplayed()) {
			sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.", taskType,
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");
		} else {

			click2(clientSearch_button, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.", taskType,
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");
		}
		highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
		highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
		highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
		highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
		highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
		highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
		highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
		highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code and " + "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " Unique Code and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Top250Records, "Click on Top 250 Recors option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code and " + "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " Unique Code and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Uniquecode, "Click on Code Caption option.",
				"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
				"Code Caption option and textbox is displayed.", "Code Caption option");
		sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", Constants.docType,
				"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
		highLightEle(driver, apply_button, "btnApplyApp", test);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code and " + "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " Unique Code and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");

		click2(dd_InitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
						+ "Top 250 Records, Unique Code and " + "Initiated Between should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
						+ " Unique Code and Initiated Between are displayed.</div>.</div>",
				"Search By Dropdown");
		click2(dd_Uniquecode, "Click on Code Caption option.",
				"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
				"Code Caption option and textbox is displayed.", "Code Caption option");
		sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", Constants.docType,
				"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
		highLightEle(driver, apply_button, "btnApplyApp", test);
		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
				"Record which is displayed based on search criteria."
						+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
				"Record appeared based on search criteria");
		click4(addItem_AfterDocPrep_Init, "<div><b>*</b> Work Allocation Controls List window should be displayed.",
				"<div><b>*</b> Work Allocation Controls List window is displayed.",
				"Add Item button of After Preparation Initiation");
		if (searchThisPage_Textbox_WACL.isDisplayed()) {
			sendKeys(searchThisPage_Textbox_WACL, "Enter valid data into the 'Search This Page' search textbox.",
					taskType, "Entered data should be displayed in the 'Search This Page' search textbox.",
					"Control Name", "Control Name");
		} else {
			click4(searchButton_WACL, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search This PAge icon");
			sendKeys(searchThisPage_Textbox_WACL, "Enter valid data into the 'Search This Page' search textbox.",
					taskType, "Entered data should be displayed in the 'Search This Page' search textbox.",
					"Control Name", "Control Name");
		}

		click2(advancedSearchButton_WACL, "Click on Adavanced Search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search Button");
		click2(advancedSearchButton_WACL, "Again click on Adavanced Search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search Button");
		sendKeys(controlName_TextBox, "Enter valid data into the textbox.", taskType,
				"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
		click4(applyButton_WACL, "", "", "Apply button");
		click2(radioButton_Ef, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
		click2(addButton_WACL, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> Control Name should be selected.</div>"
						+ "<div><b>*</b>  Work Allocation Controls List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> Control Name is selected.</div>"
						+ "<div><b>*</b> Work Allocation Controls List should be closed.</div>",
				"Add button");

//		click4(addItem_AfterDocPrep_App, "<div><b>*</b> Work Allocation Controls List window should be displayed.",
//				"<div><b>*</b> Work Allocation Controls List window is displayed.",
//				"Add Item button of After Preparation Initiation");
//		if (searchThisPage_Textbox_WACL.isDisplayed()) {
//			sendKeys(searchThisPage_Textbox_WACL, "Enter valid data into the 'Search This Page' search textbox.", "",
//					"Entered data should be displayed in the 'Search This Page' search textbox.", "Control Name",
//					"Control Name");
//		} else {
//			click4(searchButton_WACL, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
//					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search This PAge icon");
//			sendKeys(searchThisPage_Textbox_WACL, "Enter valid data into the 'Search This Page' search textbox.", "",
//					"Entered data should be displayed in the 'Search This Page' search textbox.", "Control Name",
//					"Control Name");
//		}
//
//		click2(advancedSearchButton_WACL, "Click on Adavanced Search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
//				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search Button");
//		click2(advancedSearchButton_WACL, "Again click on Adavanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
//				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search Button");
//		sendKeys(controlName_TextBox, "Enter valid data into the textbox.", ,
//				"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//		click4(applyButton_WACL, "", "", "Apply button");
//		click2(radioButton_Ef, "Click on radio button.",
//				"<div><b>*</b> Radio button should be clicked."
//						+ "<div><b>*</b> Add button should be enabled.</div>",
//				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button")
//		click2(addButton_WACL, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked."
//						+ "<div><b>*</b> Control Name should be selected.</div>"
//						+ "<div><b>*</b>  Work Allocation Controls List should be closed.</div>",
//				"Add button.</div>" + "<div><b>*</b> Control Name is selected.</div>"
//						+ "<div><b>*</b> Work Allocation Controls List should be closed.</div>",
//				"Add button");
//		
//		click4(addItem_AfterPublish_App, "<div><b>*</b> Work Allocation Controls List window should be displayed.",
//				"<div><b>*</b> Work Allocation Controls List window is displayed.",
//				"Add Item button of After Preparation Initiation");
//		if (searchThisPage_Textbox_WACL.isDisplayed()) {
//			sendKeys(searchThisPage_Textbox_WACL, "Enter valid data into the 'Search This Page' search textbox.", "",
//					"Entered data should be displayed in the 'Search This Page' search textbox.", "Control Name",
//					"Control Name");
//		} else {
//			click4(searchButton_WACL, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
//					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search This PAge icon");
//			sendKeys(searchThisPage_Textbox_WACL, "Enter valid data into the 'Search This Page' search textbox.", "",
//					"Entered data should be displayed in the 'Search This Page' search textbox.", "Control Name",
//					"Control Name");
//		}
//
//		click2(advancedSearchButton_WACL, "Click on Adavanced Search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
//				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search Button");
//		click2(advancedSearchButton_WACL, "Again click on Adavanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
//				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search Button");
//		sendKeys(controlName_TextBox, "Enter valid data into the textbox.", ,
//				"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//		click4(applyButton_WACL, "", "", "Apply button");
//		click2(radioButton_Ef, "Click on radio button.",
//				"<div><b>*</b> Radio button should be clicked."
//						+ "<div><b>*</b> Add button should be enabled.</div>",
//				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button")
//		click2(addButton_WACL, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked."
//						+ "<div><b>*</b> Control Name should be selected.</div>"
//						+ "<div><b>*</b>  Work Allocation Controls List should be closed.</div>",
//				"Add button.</div>" + "<div><b>*</b> Control Name is selected.</div>"
//						+ "<div><b>*</b> Work Allocation Controls List should be closed.</div>",
//				"Add button");
		
		scrollToViewElement(remarksReasons_Textbox);
		highLightEle(driver, remarksReasons_Textbox, "txtResonsOrRemarks", test);
		highLightEle(driver, addHyperLink_WAM, "linkAdd", test);
		click2(addHyperLink_WAM, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		click2(clientSearch_RemarksReasons_WAM, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		TimeUtil.shortWait();
		sendKeys(searchTextBox_RemarksReasons_WAM, "Enter valid data into the ‘Search This Page’ search textbox.",
				CommonStrings.modified.getValue(),
				"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
				"Remarks/Reasons", "Remarks/Reasons");
		click4(selectRemarks, "<div><b>*</b> Add button should be enabled.</div>",
				"<div><b>*</b> Add button is enabled.</div>", "Modify radio button");
//		highLightEle(driver, btnRemarksCancel, "btnRemarksCancel", test);
		highLightEle(driver, addButton_Remarks_DT, "btnAddRemarks", test);
		click2(addButton_Remarks_DT, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
						+ "<div><b>*</b> Document Type Modification Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Type Modification Initiation screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");
		sendKeys(remarksReasons_Textbox, "Enter valid data into the Remarks/Reasons textbox.", "Modified",
				"Entered data should be displayed in the Remarks/Reasons textbox.", "Remarks/Reasons",
				"Remarks/Reasons");

		click2(submitButton_WAMModification, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
//		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_320_YD"),
//				"<div><b>*</b> Work Allocation Mapping Modification Request Initiated "
//						+ "Document Type:{Unique Code} should be displayed as confirmation message",
//				"<div><b>*</b> Work Allocation Mapping Modification Request Initiated "
//						+ "Document Type:{Unique Code} is displayed as confirmation message");
//		TimeUtil.longwait();
//		highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//		highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//		click2(btnDonePopUp, "Click on Done button.",
//				"<div><b>*</b> Done button should be clicked.</div>"
//						+ "<div><b>*</b> Work Allocation Mapping Modification screen should be displayed.</div>",
//				"Done button.</div>" + "<div><b>*</b> Work Allocation Mapping Modification screen is displayed</div>",
//				"Done button");
//		switchToDefaultContent(driver);
//		click2(docsiQIcon, "Click on docs-iq Icon.",
//				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//		click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//				"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//						+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//				"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//				"E-Form Manager menu");
//		click2(modification_Menu, "Click on Modify menu.",
//				"<div><b>*</b> Modify menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>",
//				"Modify menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>", "Modify menu");
//		click4(mailConfiguration, "<div><b>*</b> Mail Configuration Modification screen should be displayed.",
//				"<div><b>*</b> Mail Configuration Modification screen should be displayed.", "Mail Configuration menu");
//		switchToBodyFrame(driver);
//
//		if (clientSearch_TextBox.isDisplayed()) {
//			sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//					"check_CFT_001", "Entered data should be displayed in the 'Search This Page' search textbox.",
//					"Unique Code", "Unique Code");
//		} else {
//
//			click2(clientSearch_button, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
//					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
//			sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//					"check_CFT_001", "Entered data should be displayed in the 'Search This Page' search textbox.",
//					"Unique Code", "Unique Code");
//		}
//		highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//		highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//		highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//		highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//		highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//		highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//		highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//		highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//						+ "Top 250 Records, Unique Code and " + "Initiated Between should be displayed.</div>",
//				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//						+ " Unique Code and Initiated Between are displayed.</div>.</div>",
//				"Search By Dropdown");
//		click2(dd_Top250Records, "Click on Top 250 Recors option.", CommonStrings.Top250Records_AC.getValue(),
//				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
//		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Total Records Count Close icon");
//
//		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//						+ "Top 250 Records, Unique Code and " + "Initiated Between should be displayed.</div>",
//				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//						+ " Unique Code and Initiated Between are displayed.</div>.</div>",
//				"Search By Dropdown");
//		click2(dd_Uniquecode, "Click on Code Caption option.",
//				"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//				"Code Caption option and textbox is displayed.", "Activity Name option");
//		sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", Constants.docType,
//				"Entered data should be displayed in the textbox.", "Activity Name", "Activity Name");
//		highLightEle(driver, apply_button, "btnApplyApp", test);
//		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Total Records Count Close icon");
//
//		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//						+ "Top 250 Records, Unique Code and " + "Initiated Between should be displayed.</div>",
//				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//						+ " Unique Code and Initiated Between are displayed.</div>.</div>",
//				"Search By Dropdown");
//
//		click2(dd_InitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
//				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//				"Initiated Between option");
//		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//		selectDateInitiatedBtwn(btnApplyCal);
//		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Record Count icon");
//		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Total Records Count Close icon");
//		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//						+ "Top 250 Records, Unique Code and " + "Initiated Between should be displayed.</div>",
//				"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//						+ " Unique Code and Initiated Between are displayed.</div>.</div>",
//				"Search By Dropdown");
//		click2(dd_Uniquecode, "Click on Code Caption option.",
//				"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//				"Code Caption option and textbox is displayed.", "Activity Name option");
//		sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", Constants.docType,
//				"Entered data should be displayed in the textbox.", "Activity Name", "Activity Name");
//		highLightEle(driver, apply_button, "btnApplyApp", test);
//		click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Total Records Count Close icon");
//		click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//				"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//						+ "<div><b>*</b> Mail Configuration Modification Initiation screen should be displayed.</div>",
//				"Record which is displayed based on search criteria."
//						+ "<div><b>*</b> Mail Configuration Modification Initiation screen is displayed.</div>",
//				"Record appeared based on search criteria");

	}
//
//	
//
//	public void auditTrails()
//	{
//		verifyExactCaption(valUniqueCode, , );
//	}

}
