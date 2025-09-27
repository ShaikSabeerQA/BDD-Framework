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

public class Eform_Table_Efrom_WorkAllocation extends ActionEngine {

	ESign esign = PageFactory.initElements(driver, ESign.class);

	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;
	@FindBy(xpath = LocatorsRepository.menuEformManager)
	WebElement eformManagerMenu;
	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/preceding-sibling::a[text() = 'Audit Trails']")
	WebElement auditTrailsMenu;

	@FindBy(xpath = "//a[text()='E-Form Manager']/following-sibling::ul[@id='DMS_E-Form Manager']/preceding-sibling::a")
	WebElement eForm_Manager_menu;

	@FindBy(xpath = "//a[text()='E-Form Manager']/following-sibling::ul[@id='DMS_E-Form Manager']/descendant::a[text()='Initiate']")
	WebElement initiate_menu;

	@FindBy(xpath = "//label[text() = 'Unique Code']/parent::div/descendant::span")
	WebElement eformTableUniqueCodeAud;
	@FindBy(xpath = "//label[text() = 'Document Description']/parent::div/descendant::span")
	WebElement eformTableDesAud;

	@FindBy(xpath = "//label[text() = 'Module']/parent::div/descendant::span")
	WebElement moduleAud;

	@FindBy(xpath = "//label[text() = 'Task Type']/parent::div/descendant::span")
	WebElement tasktypeAud;

	@FindBy(xpath = "//label[text() = 'Entry Field Code']/parent::div/descendant::span")
	WebElement entryfieldAud;
	@FindBy(xpath = "//label[text() = 'Entry Field Code']/following::label[text() = 'Document Description']/parent::div/descendant::span")
	WebElement entryfielddescAud;

	@FindBy(xpath = "//label[text() = 'Entry Field Code']/following::label[text() = 'Data Type']/parent::div/descendant::span")
	WebElement datatypeAud;
	@FindBy(xpath = "//label[text() = 'Entry Field Code']/following::label[text() = 'Field Type']/parent::div/descendant::span")
	WebElement fieldtypeAud;

	@FindBy(id = "DMS_E-Form Manager_Initiate_MENU0116")
	WebElement eForm_Table;
	@FindBy(id = "DMS_E-Form Manager_Audit Trails_MENU0116")
	WebElement eForm_TableauditTrails;
	@FindBy(xpath = "//div[@id='pageTitle']/parent::div/parent::div")
	WebElement EformLabelAudit;
	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountClsaudit;
	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Unique Code']")
	WebElement docsearchByUniqueCode;
	@FindBy(id = "SrhUniqueCode")
	WebElement controlnametextbox;
	@FindBy(xpath = "//tr[@class = 'clickRow odd']/td[1]")
	WebElement slectingCodecaption;
	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement Eformauditlbl;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;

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

	@FindBy(xpath = "//p[text() = 'Initiated']/following-sibling::p[3]")

	WebElement RemarksReasons;

	@FindBy(xpath = "//span[contains(text() , 'Remarks/Reasons')]")
	WebElement lbremarksReasons;
	@FindBy(xpath = "//span[contains(text() , 'No. of Approvals Required:')]")
	WebElement noOFAppReq;

	@FindBy(xpath = "//span[contains(text(),'No. of Approvals Completed:')]")
	WebElement noOFAppCom;

	@FindBy(xpath = "//div[@class = 'sub-page-layout-header-actions']/span[@class = 'popup-close-button']")
	WebElement closeButton;

	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/li/a[text()= 'E-Form']")
	WebElement eformTableMenuAudiTrails;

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

	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Unique Code']/following-sibling::span")
	WebElement Uniquecode;

	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Document Description']/following-sibling::span")
	WebElement documentDescription;
	

	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Module']/following-sibling::span")
	WebElement module;
	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Task Type']/following-sibling::span")
	WebElement taskType;
	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Entry Fields']/following-sibling::span")
	WebElement entryFields;
	@FindBy(xpath = "//label[text() = 'Entry Field Code']/parent::div[@class = 'grid-stack-item-content']/descendant::span")
	WebElement entryFieldCode;
	
	@FindBy(xpath = "//div[@class = 'control-column col-sm-6 EformDynDivV11 show']/descendant::label[text() = 'Document Description']/following-sibling::span")
	WebElement docdescrption;
	@FindBy(xpath = "//div[@class = 'control-column col-sm-6 EformDynDivV11 show']/descendant::label[text() = 'Data Type']/following::span[1]")
	WebElement dataType;
	@FindBy(xpath = "//div[@class = 'control-column col-sm-6 EformDynDivV11 show']/descendant::label[text() = 'Field Type']/following::span")
	WebElement fieldType;
	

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

	// label[@for='EformTable_EntryFieldsCountTxt']/following::input[@name =
	// 'EformTable.EntryFieldsCountTxt']

	@FindBy(xpath = "//label[@for='EformTable_EntryFieldsCountTxt']/following::input[@name = 'EformTable.EntryFieldsCountTxt']")
	WebElement EntryField;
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
	// -1
	@FindBy(xpath = "//label[@for='EformTabSectionList_1__EntryFldCode']")
	WebElement lbl_EntryFieldCode1;

	@FindBy(xpath = "//input[@class = 'form-control caliber-textbox valid']")
	WebElement entryFieldCode_txtBox1;

	@FindBy(xpath = "//label[@for='EformTabSectionList_1__EntryFldDesc']")
	WebElement lbl_DocumentDescription21;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_1__EntryFldDesc']")
	WebElement documentDescription_txtBox1;

	@FindBy(xpath = "//label[@for='EformTabSectionList_1__Datatype']")
	WebElement lbl_DataType1;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_1__Datatype-container']")
	WebElement dataType_Dropdown1;
	// -2
	@FindBy(xpath = "//label[@for='EformTabSectionList_2__EntryFldCode']")
	WebElement lbl_EntryFieldCode2;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_2__EntryFldCode']")
	WebElement entryFieldCode_txtBox2;

	@FindBy(xpath = "//label[@for='EformTabSectionList_2__EntryFldDesc']")
	WebElement lbl_DocumentDescription22;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_2__EntryFldDesc']")
	WebElement documentDescription_txtBox2;

	@FindBy(xpath = "//label[@for='EformTabSectionList_2__Datatype']")
	WebElement lbl_DataType2;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_2__Datatype-container']")
	WebElement dataType_Dropdown2;
//---3
	@FindBy(xpath = "//label[@for='EformTabSectionList_3__EntryFldCode']")
	WebElement lbl_EntryFieldCode3;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_3__EntryFldCode']")
	WebElement entryFieldCode_txtBox3;

	@FindBy(xpath = "//label[@for='EformTabSectionList_3__EntryFldDesc']")
	WebElement lbl_DocumentDescription3;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_3__EntryFldDesc']")
	WebElement documentDescription_txtBox3;

	@FindBy(xpath = "//label[@for='EformTabSectionList_3__Datatype']")
	WebElement lbl_DataType3;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_3__Datatype-container']")
	WebElement dataType_Dropdown3;
//--4
	@FindBy(xpath = "//label[@for='EformTabSectionList_4__EntryFldCode']")
	WebElement lbl_EntryFieldCode4;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_4__EntryFldCode']")
	WebElement entryFieldCode_txtBox4;

	@FindBy(xpath = "//label[@for='EformTabSectionList_4__EntryFldDesc']")
	WebElement lbl_DocumentDescription24;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_4__EntryFldDesc']")
	WebElement documentDescription_txtBox4;

	@FindBy(xpath = "//label[@for='EformTabSectionList_4__Datatype']")
	WebElement lbl_DataType4;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_4__Datatype-container']")
	WebElement dataType_Dropdown4;

//--5
	@FindBy(xpath = "//label[@for='EformTabSectionList_5__EntryFldCode']")
	WebElement lbl_EntryFieldCode5;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_5__EntryFldCode']")
	WebElement entryFieldCode_txtBox5;

	@FindBy(xpath = "//label[@for='EformTabSectionList_5__EntryFldDesc']")
	WebElement lbl_DocumentDescription25;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_5__EntryFldDesc']")
	WebElement documentDescription_txtBox5;

	@FindBy(xpath = "//label[@for='EformTabSectionList_5__Datatype']")
	WebElement lbl_DataType5;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_5__Datatype-container']")
	WebElement dataType_Dropdown5;
//--6
	@FindBy(xpath = "//label[@for='EformTabSectionList_6__EntryFldCode']")
	WebElement lbl_EntryFieldCode6;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_6__EntryFldCode']")
	WebElement entryFieldCode_txtBox6;

	@FindBy(xpath = "//label[@for='EformTabSectionList_6__EntryFldDesc']")
	WebElement lbl_DocumentDescription6;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_6__EntryFldDesc']")
	WebElement documentDescription_txtBox6;

	@FindBy(xpath = "//label[@for='EformTabSectionList_6__Datatype']")
	WebElement lbl_DataType6;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_6__Datatype-container']")
	WebElement dataType_Dropdown6;
//--7
	@FindBy(xpath = "//label[@for='EformTabSectionList_7__EntryFldCode']")
	WebElement lbl_EntryFieldCode7;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_7__EntryFldCode']")
	WebElement entryFieldCode_txtBox7;

	@FindBy(xpath = "//label[@for='EformTabSectionList_7__EntryFldDesc']")
	WebElement lbl_DocumentDescription27;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_7__EntryFldDesc']")
	WebElement documentDescription_txtBox7;

	@FindBy(xpath = "//label[@for='EformTabSectionList_7__Datatype']")
	WebElement lbl_DataType7;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_7__Datatype-container']")
	WebElement dataType_Dropdown7;
//--8
	@FindBy(xpath = "//label[@for='EformTabSectionList_8__EntryFldCode']")
	WebElement lbl_EntryFieldCode8;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_8__EntryFldCode']")
	WebElement entryFieldCode_txtBox8;

	@FindBy(xpath = "//label[@for='EformTabSectionList_8__EntryFldDesc']")
	WebElement lbl_DocumentDescription28;

	@FindBy(xpath = "//input[@id='EformTable_EformTabSectionList_8__EntryFldDesc']")
	WebElement documentDescription_txtBox8;

	@FindBy(xpath = "//label[@for='EformTabSectionList_8__Datatype']")
	WebElement lbl_DataType8;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_8__Datatype-container']")
	WebElement dataType_Dropdown8;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dataType_Txtbox;

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[1]")
	WebElement dataType_Option1;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[2]")
	WebElement dataType_Option2;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[3]")
	WebElement dataType_Option3;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[4]")
	WebElement dataType_Option4;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[5]")
	WebElement dataType_Option5;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[6]")
	WebElement dataType_Option6;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[7]")
	WebElement dataType_Option7;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::ul/child::li[8]")
	WebElement dataType_Option8;

	@FindBy(xpath = "//label[@for='EformTabSectionList_0__FieldType']")
	WebElement lbl_FieldType1;
	@FindBy(xpath = "//label[@for='EformTabSectionList_1__FieldType']")
	WebElement lbl_FieldType2;
	@FindBy(xpath = "//label[@for='EformTabSectionList_2__FieldType']")
	WebElement lbl_FieldType3;
	@FindBy(xpath = "//label[@for='EformTabSectionList_3__FieldType']")
	WebElement lbl_FieldType4;
	@FindBy(xpath = "//label[@for='EformTabSectionList_4__FieldType']")
	WebElement lbl_FieldType5;

	@FindBy(xpath = "//label[@for='EformTabSectionList_5__FieldType']")
	WebElement lbl_FieldType6;

	@FindBy(xpath = "//label[@for='EformTabSectionList_6__FieldType']")
	WebElement lbl_FieldType7;

	@FindBy(xpath = "//label[@for='EformTabSectionList_7__FieldType']")
	WebElement lbl_FieldType8;

	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_0__FieldType-container']")
	WebElement fieldType_Dropdown1;
	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_1__FieldType-container']")
	WebElement fieldType_Dropdown2;
	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_2__FieldType-container']")
	WebElement fieldType_Dropdown3;
	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_3__FieldType-container']")
	WebElement fieldType_Dropdown4;
	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_4__FieldType-container']")
	WebElement fieldType_Dropdown5;
	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_5__FieldType-container']")
	WebElement fieldType_Dropdown6;
	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_6__FieldType-container']")
	WebElement fieldType_Dropdown7;
	@FindBy(xpath = "//span[@id='select2-EformTable_EformTabSectionList_7__FieldType-container']")
	WebElement fieldType_Dropdown8;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement fieldType_txtBox;

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/child::span/following-sibling::span/ul/li[1]")
	WebElement fieldType_Option1;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/child::span/following-sibling::span/ul/li[2]")
	WebElement fieldType_Option2;
	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/child::span/following-sibling::span/ul/li[3]")
	WebElement fieldType_Option3;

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

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement txtBoxRecPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement txtBoxPageNo;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;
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
	@FindBy(id = "btnClientSearch")
	WebElement buttonClientSearch;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	@FindBy(xpath = "//span[@class='popup-close-button iframe-popup-close-button']")
	WebElement cross_Button_View_Existing;

	@FindBy(xpath = "//div[@id = 'screenactionbuttons']/child::button[text() = 'Submit']")
	WebElement submitbutton;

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

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;
	public static String InitiateTaskType = "";
	public static String EformTableCode;
	public static void setMainDocUniqueCode(String TaskType) {// Mutator

		InitiateTaskType = TaskType;
	}
	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;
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

	public static String DocumentDescrpiton = "";

	public static String getDocumentDescrpiton() {
		return DocumentDescrpiton;
	}

	public static void setDocumentDescription(String documentdescription) {
		DocumentDescrpiton = documentdescription;
	}

	public static void setDocumentDescrpiton(String documentdescrpiton) {
		DocumentDescrpiton = documentdescrpiton;
	}

	public static String EformTableuniquecode = "";

	public static String getEformTableUniqueCode() {
		return EformTableuniquecode;
	}

	public static void setEformTableUniqueCode(String eformtable) {
		EformTableuniquecode = eformtable;
	}

	public static String EformTableuniquecode1 = "";

	public static String getEformTableUniqueCode1() {
		return EformTableuniquecode1;
	}

	public static void setTaskname1(String eformtable1) {
		EformTableuniquecode1 = eformtable1;
	}

	public static void setEformTableUniqueCode1(String eformtable1) {
		EformTableuniquecode1 = eformtable1;
	}

	public static String EformTableuniquecode2 = "";

	public static String getEformTableUniqueCode2() {
		return EformTableuniquecode2;
	}

	public static void setEformTableUniqueCode2(String eformtable2) {
		EformTableuniquecode2 = eformtable2;
	}

	public static String EformTableuniquecode3 = "";

	public static String getEformTableUniqueCode3() {
		return EformTableuniquecode3;
	}

	public static void setTaskname(String eformtable3) {
		EformTableuniquecode3 = eformtable3;
	}

	public static void setEformTableUniqueCode3(String eformtable3) {
		EformTableuniquecode3 = eformtable3;
	}

	public static String EformTableuniqueCodet = "";

	public static String getEformTableuniqueCodet() {
		return EformTableuniqueCodet;
	}

	public static void setEformTableuniqueCodet(String eformTableuniqueCodet) {
		EformTableuniqueCodet = eformTableuniqueCodet;
	}

	public static void setEformTableUniqueCodet(String eformTableuniqueCodet) {
		EformTableuniqueCodet = eformTableuniqueCodet;
	}

	public static String EformTableuniqueCodem = "";

	public static String getEformTableuniqueCodem() {
		return EformTableuniqueCodem;
	}

	public static void setEformTableUniqueCodem(String eformTableuniqueCodem) {
		EformTableuniqueCodem = eformTableuniqueCodem;
	}

	public static void setEformTableuniqueCodem(String eformTableuniqueCodem) {
		EformTableuniqueCodem = eformTableuniqueCodem;
	}

	public static String EformTableuniqueCodeda = "";

	public static String getEformTableUniqueCodeda() {
		return EformTableuniqueCodeda;
	}

	public static void setEformTableUniqueCodeda(String eformTableuniqueCodeda) {
		EformTableuniqueCodeda = eformTableuniqueCodeda;
	}

	public static void setEformTableuniqueCodeda(String eformTableuniqueCodeda) {
		EformTableuniqueCodeda = eformTableuniqueCodeda;
	}

	public static String EformTableuniqueCodefi = "";

	public static String getEformTableuniqueCodefi() {
		return EformTableuniqueCodefi;
	}

	public static void setEformTableUniqueCodefi(String eformTableuniqueCodefi) {
		EformTableuniqueCodefi = eformTableuniqueCodefi;
	}

	public static void setEformTableuniqueCodefi(String eformTableuniqueCodefi) {
		EformTableuniqueCodefi = eformTableuniqueCodefi;
	}

	public static String EformTableuniqueCodefex = "";

	public static String getEformTableUniqueCodefex() {
		return EformTableuniqueCodefex;
	}

	public static void setEformTableUniqueCodefex(String eformTableuniqueCodefex) {
		EformTableuniqueCodefex = eformTableuniqueCodefex;
	}

	public static void setEformTableuniqueCodefex(String eformTableuniqueCodefex) {
		EformTableuniqueCodefex = eformTableuniqueCodefex;
	}

	public static String EformTableEntryFieldCode = "";

	public static String getEformTableEntryFieldCode() {
		return EformTableEntryFieldCode;
	}

	public static void setEformTableEntryFieldCode(String eformTableentryfieldCode) {
		EformTableEntryFieldCode = eformTableentryfieldCode;
	}

	public static void setEformTableEntryFieldUniqueCode(String eformTableentryfieldCode) {
		EformTableEntryFieldCode = eformTableentryfieldCode;
	}

	public static String EformTableEntryFieldCode1 = "";

	public static String getEformTableEntryFieldCode1() {
		return EformTableEntryFieldCode1;
	}

	public static void setEformTableEntryFieldCode1(String eformTableentryfieldCode1) {
		EformTableEntryFieldCode1 = eformTableentryfieldCode1;
	}

	public static void setEformTableEntryFieldUniqueCode1(String eformTableentryfieldCode1) {
		EformTableEntryFieldCode1 = eformTableentryfieldCode1;
	}

	public static String EformTableEntryFieldCode2 = "";

	public static String getEformTableEntryFieldCode2() {
		return EformTableEntryFieldCode2;
	}

	public static void setEformTableEntryFieldCode2(String eformTableentryfieldCode2) {
		EformTableEntryFieldCode2 = eformTableentryfieldCode2;
	}

	public static void setEformTableEntryFieldUniqueCode2(String eformTableentryfieldCode2) {
		EformTableEntryFieldCode2 = eformTableentryfieldCode2;
	}

	public static String EformTableEntryFieldrd = "";

	public static String getEformTableEntryFieldCode3() {
		return EformTableEntryFieldrd;
	}

	public static void setEformTableEntryFieldCode3(String eformTableentryfieldCode3) {
		EformTableEntryFieldrd = eformTableentryfieldCode3;
	}

	public static void setEformTableEntryFieldUniqueCode3(String eformTableentryfieldCode3) {
		EformTableEntryFieldrd = eformTableentryfieldCode3;
	}

	public static String EformTableEntryFieldCodet = "";

	public static String getEformTableEntryFieldCodet() {
		return EformTableEntryFieldCodet;
	}

	public static void setEformTableEntryFieldCodet(String eformTableentryfieldCodet) {
		EformTableEntryFieldCodet = eformTableentryfieldCodet;
	}

	public static void setEformTableEntryFieldUniqueCodet(String eformTableentryfieldCodet) {
		EformTableEntryFieldCodet = eformTableentryfieldCodet;
	}

	public static String EformTableEntryFieldCodem = "";

	public static String getEformTableEntryFieldCodem() {
		return EformTableEntryFieldCodem;
	}

	public static void setEformTableEntryFieldCodem(String eformTableentryfieldCodem) {
		EformTableEntryFieldCodem = eformTableentryfieldCodem;
	}

	public static void setEformTableEntryFieldUniqueCodem(String eformTableentryfieldCodem) {
		EformTableEntryFieldCodem = eformTableentryfieldCodem;
	}

	public static String EformTableEntryFieldCodeda = "";

	public static String getEformTableEntryFieldCodeda() {
		return EformTableEntryFieldCodeda;
	}

	public static void setEformTableEntryFieldCodeda(String eformTableentryfieldCodeda) {
		EformTableEntryFieldCodeda = eformTableentryfieldCodeda;
	}

	public static void setEformTableEntryFieldUniqueCodeda(String eformTableentryfieldCodeda) {
		EformTableEntryFieldCodeda = eformTableentryfieldCodeda;
	}

	public static String EformTableEntryFieldCodefi = "";

	public static String getEformTableEntryFieldCodefi() {
		return EformTableEntryFieldCodefi;
	}

	public static void setEformTableEntryFieldCodefi(String eformTableentryfieldCodefi) {
		EformTableEntryFieldCodefi = eformTableentryfieldCodefi;
	}

	public static void setEformTableEntryFieldUniqueCodefi(String eformTableentryfieldCodefi) {
		EformTableEntryFieldCodefi = eformTableentryfieldCodefi;
	}

	public static String EformTableEntryFieldCodefex = "";

	public static String getEformTableEntryFieldCodefex() {
		return EformTableEntryFieldCodefex;
	}

	public static void setEformTableEntryFieldCodefex(String eformTableentryfieldCodefex) {
		EformTableEntryFieldCodefex = eformTableentryfieldCodefex;
	}

	public static void setEformTableEntryFieldUniqueCodefex(String eformTableentryfieldCodefex) {
		EformTableEntryFieldCodefex = eformTableentryfieldCodefex;
	}

	public static String EformTableEntryFieldCoderadio = "";

	public static String getEformTableEntryFieldCoderadio() {
		return EformTableEntryFieldCoderadio;
	}

	public static void setEformTableEntryFieldCoderadio(String eformTableentryfieldCoderadio) {
		EformTableEntryFieldCoderadio = eformTableentryfieldCoderadio;
	}

	public static void setEformTableEntryFieldUniqueCoderadio(String eformTableentryfieldCoderadio) {
		EformTableEntryFieldCoderadio = eformTableentryfieldCoderadio;
	}

	String Currentdate = getCurrentDate("dd-MMM-yyyy");

	public void eForm_Table(HashMap<String, String> testdata) {

		int s = 0;
		int a = 0;
		int b = 0;
		int c = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(2);
			a = TextUtils.randomNumber(3);
			b = TextUtils.randomNumber(6);
			c = TextUtils.randomNumber(2);
                 
			setEformTableUniqueCode(EformTableuniquecode = testdata.get("UniqueCodep") + s);

			setEformTableUniqueCode1(EformTableuniquecode1 = testdata.get("UniqueCoded") + s);
			setEformTableUniqueCode2(EformTableuniquecode2 = testdata.get("UniqueCodec") + s);
			setEformTableUniqueCode3(EformTableuniquecode3 = testdata.get("UniqueCoder") + s);

			setEformTableUniqueCodet(EformTableuniqueCodet = testdata.get("uniquecodeTextBox") + s);

			setEformTableUniqueCodem(EformTableuniqueCodem = testdata.get("uniquecodeMultiLineTex") + s);
			setEformTableUniqueCodeda(EformTableuniqueCodeda = testdata.get("uniquecodedateT") + s);
			setEformTableUniqueCodefi(EformTableuniqueCodefi = testdata.get("uniquecodinternaldms") + s);
			setEformTableUniqueCodefex(EformTableuniqueCodefex = testdata.get("uniquecodexternaldm") + s);

			setEformTableEntryFieldUniqueCode(EformTableEntryFieldCode = testdata.get("EntryFieldCodep") + s);

			setEformTableEntryFieldUniqueCode1(EformTableEntryFieldCode1 = testdata.get("EntryFieldCoded") + a);

			setEformTableEntryFieldUniqueCode2(EformTableEntryFieldCode2 = testdata.get("EntryFieldCodec") + b);

			setEformTableEntryFieldUniqueCodet(EformTableEntryFieldCoderadio = testdata.get("Entryradio") + c);
			setEformTableEntryFieldUniqueCodet(EformTableEntryFieldCodet = testdata.get("Codet") + s);
			setEformTableEntryFieldUniqueCodem(EformTableEntryFieldCodem = testdata.get("Codem") + s);
			setEformTableEntryFieldUniqueCodeda(EformTableEntryFieldCodeda = testdata.get("Codeda") + s);
			setEformTableEntryFieldUniqueCodefi(EformTableEntryFieldCodefi = testdata.get("Codefi") + s);
			setEformTableEntryFieldUniqueCodefex(EformTableEntryFieldCodefex = testdata.get("Codefex") + s);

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
			click2(viewExisting_button, "Click on View Existing Button.",
					"<div><b>*</b> View Existing Button should be clicked.</div>"
							+ "<div><b>*</b> E-Form Table window should be displayed.</div>",
					"View Existing Button.</div>" + "<div><b>*</b> E-Form Table window is displayed.</div>",
					"View Existing Button");
			 TimeUtil.mediumWait();
			driver.switchTo().frame(0);

			 TimeUtil.mediumWait();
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
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);

			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");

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
			sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.",testdata.get("InvalidUniqueCode"),
					

					"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
			click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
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
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter invalid Task name into ‘Search this Page’ textbox.",
					"check_CFT_001",
					"<div><b>*</b> Invalid Task name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"TaskName.</div>", "Search this page textbox");

			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);

			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");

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
			sendKeys(description_textbox, "Enter valid data into the Like textbox.", testdata.get("invalidDescription"),

					"Entered data should be displayed in the Like textbox.", "Document Description",
					"Document Description");
			click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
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
			sendKeys(description_textbox, "Enter valid data into the Like textbox.", testdata.get("invalidDescription"),

					"Entered data should be displayed in the Like textbox.", "Document Description",
					"Document Description");
			highLightEle(driver, apply_button, "btnApplyApp", test);
			click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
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

					"Entered data should be displayed in the Like textbox.", "Document Description",
					"Document Description");

			highLightEle(driver, apply_button, "btnApplyApp", test);
			click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter invalid Task name into ‘Search this Page’ textbox.",
					testdata.get("InvalidUniqueCode"),
					"<div><b>*</b> Invalid Task name Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"TaskName.</div>", "Search this page textbox");
			

			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");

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
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");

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
			
			sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", testdata.get("InvalidUniqueCode"), // testData.get("uniqueCode1"),
					"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
			
			highLightEle(driver, apply_button, "btnApplyApp", test);
			click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			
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
			
			
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
					testdata.get("invaliddata"),
					"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
					"TaskName.</div>", "Search this page textbox");
			
				sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
						"check_CFT_001",
					"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
					"TaskName.</div>", "Search this page textbox");
			
			
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
			click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
					"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
							+ "<div><b>*</b> E-Form Table-Particulars window should be displayed.</div>",
					"Record which is displayed based on search criteria."
							+ "<div><b>*</b> E-Form Table-Particulars window is displayed.</div>",
					"Record appeared based on search criteria");
			   TimeUtil.mediumWait();
			 
			highLightEle(driver, Uniquecode, "Uniqeue code", test);
			   TimeUtil.mediumWait();
			highLightEle(driver, documentDescription, "Document Description", test);
			   TimeUtil.mediumWait();
			highLightEle(driver, module, "Module", test);
			   TimeUtil.mediumWait();
			highLightEle(driver, taskType, "Task Type", test);
			   TimeUtil.mediumWait();
			highLightEle(driver, entryFields, "Entry Fields", test);
			   TimeUtil.mediumWait();
			
			
			highLightEle(driver, entryFieldCode, "Entry Field Code", test);
			   TimeUtil.mediumWait();
			highLightEle(driver, docdescrption, "Document Description", test);
			   TimeUtil.mediumWait();
			
			highLightEle(driver, dataType, "Data Type", test);
			   TimeUtil.mediumWait();
			
			highLightEle(driver, fieldType, "Field type", test);
			
			

			click4(cross_Button_View_Existing,
					"<div><b>*</b> E-Form Table-Particulars window should be closed.</div>"
							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
					"<div><b>*</b> E-Form Table-Particulars window is closed.</div>"
							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
					"Cross icon");

			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);

			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniquecode,
					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
					"Unique Code textbox");

			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
					testdata.get("DocumentDescription") + s,
					"Entered data should be displayed in the Document Description textbox.",
					"Document Description textbox", "Document Description textbox");
			highLightEle(driver, lbl_Module, "eformTable_heading", test);
			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
					"Task Type Dropdown");

			//String taskname = TaskType_Registration_AuditTrails_320V.TaskTypeCode;
			
			//System.out.println(taskname);
             
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "Document Description",
//					"Document Description");
			
			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.",testdata.get("pop"),
					"Entered data should be displayed in the Document Description textbox.", "Document Description",
					"Document Description");

			click4(taskTypeOption,
					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
					"Task Type");
			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);

			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);

			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
					EformTableEntryFieldCode, "Entered data should be displayed in the Entry Field Code textbox.",
					"Entry Field Code textbox", "Entry Field Code textbox");

			highLightEle(driver, lbl_DocumentDescription2, "eformTable_heading", test);

			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
					testdata.get("EntryFieldDocumentDescription") + s,
					"Entered data should be displayed in the Document Description textbox.",
					"Document Description textbox", "Document Description textbox");
			highLightEle(driver, lbl_DataType, "eformTable_heading", test);

			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
					"Data Type Dropdown");
			String taskname = TaskType_Registration_AuditTrails_320V.TaskTypeCode;
			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.",taskname ,
					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");

			click4(dataType_Option1,
					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
					"popup option");

			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
					"Filed Type Dropdown");

			String popup = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode;

			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", popup,
					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.",testdata.get("FieldtypeCode"),
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");

			click4(fieldType_Option1,
					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
					"PopupControlConfiguration");
			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);

			click2(submit_Btn, "Click on submit button.",
					"<div><b>*</b> Submit button should be clicked.</div>"
							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
			 TimeUtil.mediumWait();
			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
					"<div><b>*</b> Eform Table Request Initiated "
							+ "Document Type:{Unique Code} should be displayed as confirmation message",
					"<div><b>*</b> Eform Table Request Initiated "
							+ "Document Type:{Unique Code} is displayed as confirmation message");
			
			/*
			 *  TimeUtil.mediumWait(); highLightEle(driver, eSignConfirmation_H,
			 * "Confirmation Heading Approval.", test); highLightEle(driver,
			 * txtConfirmationEsignText, "Confirmation Text Approval.", test);
			 * saveUniqueCode(driver, Confirmationtext); EformTableCode =
			 * ActionEngine.uniqueCode; System.out.println("main Document value data=" +
			 * EformTableCode); setMainDocUniqueCode(InitiateTaskType = EformTableCode);
			 * System.out.println("initMainDocUniqueCode=" + InitiateTaskType);
			 * highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.",
			 * test); highLightEle(driver, Confirmationtext, "Confirmation Text Approval.",
			 * test);
			 */
			click2(btnDonePopUp, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>"
							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
			

//			switchToDefaultContent(driver);

//			// Drop down list
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//			click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//					"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//					"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//					"E-Form Manager menu");
//
//			click2(initiate_menu, "Click on Initiate menu.",
//					"<div><b>*</b> Initiate menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
//					"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
//			click2(eForm_Table, "Click on E-Form Table menu.",
//					"<div><b>*</b> E-Form Table menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
//					"E-Form Table menu.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
//					"E-Form Table menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, eformTable_heading, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
//
//			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniquecode1,
//					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
//					"Unique Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
//			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
//					testdata.get("DocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_Module, "eformTable_heading", test);
//			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
//			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
//			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
//					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
//					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
//					"Task Type Dropdown"); // need to add
//
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "Document Description",
//					"Document Description");
//
//			click4(taskTypeOption,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"Task Type");
//			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
//
//			 TimeUtil.mediumWait();
//			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
//					EformTableEntryFieldCode1, "Entered data should be displayed in the Entry Field Code textbox.",
//					"Entry Field Code textbox", "Entry Field Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription2, "eformTable_heading", test);
//
//			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
//					testdata.get("EntryFieldDocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_DataType, "eformTable_heading", test);
//			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
//					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
//					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
//					"Data Type Dropdown");
//
//			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testdata.get("Drop"),
//					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
//
//			click4(dataType_Option1,
//					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"popup option");
//
//			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
//					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
//					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
//					"Filed Type Dropdown");
//			 TimeUtil.mediumWait();
//			// need to write
//			String dropdown = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode1;
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", dropdown,
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//
//			click4(fieldType_Option1,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
//					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
//					"Internal DMS option");
//			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);
//
//			click2(submit_Btn, "Click on submit button.",
//					"<div><b>*</b> Submit button should be clicked.</div>"
//							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//			 TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} should be displayed as confirmation message",
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} is displayed as confirmation message");
//			 TimeUtil.mediumWait();
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			click2(btnDonePopUp, "Click on Done button.",
//					"<div><b>*</b> Done button should be clicked.</div>"
//							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
//					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
//			switchToDefaultContent(driver); // check box
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//			click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//					"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//					"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//					"E-Form Manager menu");
//
//			click2(initiate_menu, "Click on Initiate menu.",
//					"<div><b>*</b> Initiate menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
//					"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
//			click2(eForm_Table, "Click on E-Form Table menu.",
//					"<div><b>*</b> E-Form Table menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
//					"E-Form Table menu.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
//					"E-Form Table menu");
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, eformTable_heading, "eformTable_heading", test);
//			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
//
//			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniquecode2,
//					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
//					"Unique Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
//			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
//					testdata.get("DocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_Module, "eformTable_heading", test);
//			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
//			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
//			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
//					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
//					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
//					"Task Type Dropdown"); // need to add
//
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "DocumentDescription",
//					"Document Description");
//
//			click4(taskTypeOption,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"Task Type");
//			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
//			 TimeUtil.mediumWait();
//			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
//					EformTableEntryFieldCode2, "Entered data should be displayed in the Entry Field Code textbox.",
//					"Entry Field Code textbox", "Entry Field Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription2, "eformTable_heading", test);
//
//			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
//					testdata.get("desccheck"), "Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_DataType, "eformTable_heading", test);
//			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
//					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
//					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
//					"Data Type Dropdown");
//
//			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testdata.get("check"),
//					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
//
//			click4(dataType_Option1,
//					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"popup option");
//
//			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
//					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
//					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
//					"Filed Type Dropdown");
//
//			String checkbox = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode2;
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", checkbox,
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//
//			click4(fieldType_Option1,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
//					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
//					"Internal DMS option");
//			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);
//
//			click2(submit_Btn, "Click on submit button.",
//					"<div><b>*</b> Submit button should be clicked.</div>"
//							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//			 TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} should be displayed as confirmation message",
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} is displayed as confirmation message");
//			TimeUtil.longwait();
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			click2(btnDonePopUp, "Click on Done button.",
//					"<div><b>*</b> Done button should be clicked.</div>"
//							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
//					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
//
//			// radio button
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//			click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//					"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//					"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//					"E-Form Manager menu");
//
//			click2(initiate_menu, "Click on Initiate menu.",
//					"<div><b>*</b> Initiate menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
//					"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
//			click2(eForm_Table, "Click on E-Form Table menu.",
//					"<div><b>*</b> E-Form Table menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
//					"E-Form Table menu.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
//					"E-Form Table menu");
//			switchToBodyFrame(driver);
//			highLightEle(driver, eformTable_heading, "eformTable_heading", test);
//			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
//
//			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniquecode3,
//					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
//					"Unique Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
//			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
//					testdata.get("DocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_Module, "eformTable_heading", test);
//			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
//			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
//			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
//					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
//					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
//					"Task Type Dropdown");
//
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "Document Description",
//					"Document Description");
//
//			click4(taskTypeOption,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"Task Type");
//			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
//			 TimeUtil.mediumWait();
//			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
//					EformTableEntryFieldCoderadio, "Entered data should be displayed in the Entry Field Code textbox.",
//					"Entry Field Code textbox", "Entry Field Code textbox");
//
//			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
//					testdata.get("desc1"), "Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_DataType, "eformTable_heading", test);
//			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
//					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
//					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
//					"Data Type Dropdown");
//
//			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testdata.get("radio"),
//					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
//
//			click4(dataType_Option1,
//					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"popup option");
//
//			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
//					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
//					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
//					"Filed Type Dropdown");
//			
//
//			String radiobutton = Register_ControlConfiguration_AuditTrails_320.ControlTypeCode3;
//
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", radiobutton,
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//
//			click4(fieldType_Option1,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
//					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
//					"Internal DMS option");
//			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);
//
//			click2(submit_Btn, "Click on submit button.",
//					"<div><b>*</b> Submit button should be clicked.</div>"
//							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//			 TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} should be displayed as confirmation message",
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} is displayed as confirmation message");
//			 TimeUtil.mediumWait();
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			click2(btnDonePopUp, "Click on Done button.",
//					"<div><b>*</b> Done button should be clicked.</div>"
//							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
//					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
//
//			// Textbox
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//			click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//					"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//					"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//					"E-Form Manager menu");
//
//			click2(initiate_menu, "Click on Initiate menu.",
//					"<div><b>*</b> Initiate menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
//					"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
//			click2(eForm_Table, "Click on E-Form Table menu.",
//					"<div><b>*</b> E-Form Table menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
//					"E-Form Table menu.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
//					"E-Form Table menu");
//			switchToBodyFrame(driver);
//			highLightEle(driver, eformTable_heading, "eformTable_heading", test);
//			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
//
//			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniqueCodet,
//					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
//					"Unique Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
//			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
//					testdata.get("DocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_Module, "eformTable_heading", test);
//			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
//			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
//			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
//					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
//					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
//					"Task Type Dropdown");
//
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "Document Description",
//					"Document Description");
//
//			click4(taskTypeOption,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"Task Type");
//			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
//
//			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
//
//					EformTableEntryFieldCodet, "Entered data should be displayed in the Entry Field Code textbox.",
//					"Entry Field Code textbox", "Entry Field Code textbox");
//
//			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
//					testdata.get("descte"), "Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_DataType, "eformTable_heading", test);
//			 TimeUtil.mediumWait();
//			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
//					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
//					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
//					"Data Type Dropdown");
//			 TimeUtil.mediumWait();
//			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testdata.get("TextBoxtextbox"),
//					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
//
//			click4(dataType_Option1,
//					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"popup option");
//
//			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
//					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
//					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
//					"Filed Type Dropdown");
//
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", testdata.get("Textbox"),
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//
//			click4(fieldType_Option1,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
//					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
//					"Internal DMS option");
//			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);
//
//			click2(submit_Btn, "Click on submit button.",
//					"<div><b>*</b> Submit button should be clicked.</div>"
//							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//			 TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} should be displayed as confirmation message",
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} is displayed as confirmation message");
//			 TimeUtil.mediumWait();
//
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			click2(btnDonePopUp, "Click on Done button.",
//					"<div><b>*</b> Done button should be clicked.</div>"
//							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
//					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
//
//			// -multiline
//			switchToDefaultContent(driver); // check box
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//			click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//					"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//					"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//					"E-Form Manager menu");
//
//			click2(initiate_menu, "Click on Initiate menu.",
//					"<div><b>*</b> Initiate menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
//					"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
//			click2(eForm_Table, "Click on E-Form Table menu.",
//					"<div><b>*</b> E-Form Table menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
//					"E-Form Table menu.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
//					"E-Form Table menu");
//			switchToBodyFrame(driver);
//			highLightEle(driver, eformTable_heading, "eformTable_heading", test);
//			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
//
//			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniqueCodem,
//					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
//					"Unique Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
//			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
//					testdata.get("DocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_Module, "eformTable_heading", test);
//			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
//			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
//			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
//					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
//					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
//					"Task Type Dropdown");
//
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "Document Description",
//					"Document Description");
//           
//			click4(taskTypeOption,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"Task Type");
//			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
//			 TimeUtil.mediumWait();
//			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
//
//					EformTableEntryFieldCodem, "Entered data should be displayed in the Entry Field Code textbox.",
//					"Entry Field Code textbox", "Entry Field Code textbox");
//
//			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
//					testdata.get("descmul"), "Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_DataType, "eformTable_heading", test);
//			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
//					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
//					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
//					"Data Type Dropdown");
//
//			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testdata.get("multiline"),
//					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
//
//			click4(dataType_Option1,
//					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"popup option");
//
//			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
//					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
//					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
//					"Filed Type Dropdown");
//
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", testdata.get("multilinest"),
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//
//			click4(fieldType_Option1,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
//					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
//					"Internal DMS option");
//			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);
//
//			click2(submit_Btn, "Click on submit button.",
//					"<div><b>*</b> Submit button should be clicked.</div>"
//							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//			 TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} should be displayed as confirmation message",
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} is displayed as confirmation message");
//			 TimeUtil.mediumWait();
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			click2(btnDonePopUp, "Click on Done button.",
//					"<div><b>*</b> Done button should be clicked.</div>"
//							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
//					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
//
//			switchToDefaultContent(driver); // check box
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//			click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//					"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//					"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//					"E-Form Manager menu");
//
//			click2(initiate_menu, "Click on Initiate menu.",
//					"<div><b>*</b> Initiate menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
//					"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
//			click2(eForm_Table, "Click on E-Form Table menu.",
//					"<div><b>*</b> E-Form Table menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
//					"E-Form Table menu.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
//					"E-Form Table menu");
//			switchToBodyFrame(driver);
//			highLightEle(driver, eformTable_heading, "eformTable_heading", test);
//			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
//
//			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniqueCodeda,
//					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
//					"Unique Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
//			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
//					testdata.get("DocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_Module, "eformTable_heading", test);
//			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
//			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
//			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
//					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
//					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
//					"Task Type Dropdown");
//
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "Document Description",
//					"Document Description");
//
//			click4(taskTypeOption,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"Task Type");
//			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
//			 TimeUtil.mediumWait();
//			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
//
//					EformTableEntryFieldCodeda, "Entered data should be displayed in the Entry Field Code textbox.",
//					"Entry Field Code textbox", "Entry Field Code textbox");
//
//			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
//					testdata.get("desdate"), "Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_DataType, "eformTable_heading", test);
//			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
//					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
//					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
//					"Data Type Dropdown");
//
//			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testdata.get("dateTime"),
//					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
//
//			click4(dataType_Option1,
//					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"popup option");
//
//			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
//					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
//					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
//					"Filed Type Dropdown");
//
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", testdata.get("dateTime"),
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//
//			click4(fieldType_Option1,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
//					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
//					"Internal DMS option");
//			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);
//
//			click2(submit_Btn, "Click on submit button.",
//					"<div><b>*</b> Submit button should be clicked.</div>"
//							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//			 TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} should be displayed as confirmation message",
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} is displayed as confirmation message");
//			 TimeUtil.mediumWait();
//
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			click2(btnDonePopUp, "Click on Done button.",
//					"<div><b>*</b> Done button should be clicked.</div>"
//							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
//					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
//
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//			click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//					"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//					"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//					"E-Form Manager menu");
//
//			click2(initiate_menu, "Click on Initiate menu.",
//					"<div><b>*</b> Initiate menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
//					"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
//			click2(eForm_Table, "Click on E-Form Table menu.",
//					"<div><b>*</b> E-Form Table menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
//					"E-Form Table menu.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
//					"E-Form Table menu");
//			switchToBodyFrame(driver);
//			highLightEle(driver, eformTable_heading, "eformTable_heading", test);
//			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
//
//			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniqueCodefi,
//					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
//					"Unique Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
//			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
//					testdata.get("DocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_Module, "eformTable_heading", test);
//			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
//			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
//			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
//					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
//					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
//					"Task Type Dropdown");
//
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "Document Description",
//					"Document Description");
//
//			click4(taskTypeOption,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"Task Type");
//			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
//			 TimeUtil.mediumWait();
//			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
//
//					EformTableEntryFieldCodefi, "Entered data should be displayed in the Entry Field Code textbox.",
//					"Entry Field Code textbox", "Entry Field Code textbox");
//
//			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
//					testdata.get("Descrip"), "Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_DataType, "eformTable_heading", test);
//			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
//					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
//					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
//					"Data Type Dropdown");
//
//			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testdata.get("fileatt"),
//					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
//
//			click4(dataType_Option1,
//					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"popup option");
//
//			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
//					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
//					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
//					"Filed Type Dropdown");
//
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", testdata.get("attachment-internaldms"),
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//
//			click4(fieldType_Option1,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
//					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
//					"Internal DMS option");
//			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);
//
//			click2(submit_Btn, "Click on submit button.",
//					"<div><b>*</b> Submit button should be clicked.</div>"
//							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//			 TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} should be displayed as confirmation message",
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Document Type:{Unique Code} is displayed as confirmation message");
//			 TimeUtil.mediumWait();
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			saveUniqueCode(driver, Confirmationtext);
//			EformTableCode = ActionEngine.uniqueCode;
//			System.out.println("main Document value data=" + EformTableCode);
//			setMainDocUniqueCode(InitiateTaskType = EformTableCode);
//			System.out.println("initMainDocUniqueCode=" + InitiateTaskType);
//			highLightEle(driver, confirmationHeading, "Confirmation Heading Approval.", test);
//			highLightEle(driver, Confirmationtext, "Confirmation Text Approval.", test);
//			 TimeUtil.mediumWait();
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			click2(btnDonePopUp, "Click on Done button.",
//					"<div><b>*</b> Done button should be clicked.</div>"
//							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
//					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
//
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//			click2(eForm_Manager_menu, "Click on E-Form Manager menu.",
//					"<div><b>*</b> E-Form Manager menu should be clicked.</div>"
//							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
//					"E-Form Manager menu.</div>" + "<div><b>*</b> Initiate menu  is displayed.</div>",
//					"E-Form Manager menu");
//
//			click2(initiate_menu, "Click on Initiate menu.",
//					"<div><b>*</b> Initiate menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table menu should be displayed.</div>",
//					"Initiate menu.</div>" + "<div><b>*</b> E-Form Table menu  is displayed.</div>", "Initiate menu");
//			click2(eForm_Table, "Click on E-Form Table menu.",
//					"<div><b>*</b> E-Form Table menu should be clicked.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen should be displayed.</div>",
//					"E-Form Table menu.</div>"
//							+ "<div><b>*</b> E-Form Table Registration Initiation screen is displayed.</div>",
//					"E-Form Table menu");
//			switchToBodyFrame(driver);
//			highLightEle(driver, eformTable_heading, "eformTable_heading", test);
//			highLightEle(driver, lbl_uniqueCode, "eformTable_heading", test);
//
//			sendKeys(txtbox_Uniquecode, "Enter valid data into the Unique Code textbox.", EformTableuniqueCodefex,
//					"Entered data should be displayed in the Unique Code textbox.", "Unique Code textbox",
//					"Unique Code textbox");
//
//			highLightEle(driver, lbl_DocumentDescription, "eformTable_heading", test);
//			sendKeys(txtBox_DocumentDescription, "Enter valid data into the Document Description textbox.",
//					testdata.get("DocumentDescription") + s,
//					"Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_Module, "eformTable_heading", test);
//			highLightEle(driver, lbl_DocumentManager, "eformTable_heading", test);
//			highLightEle(driver, lbl_TaskType, "eformTable_heading", test);
//			click2(taskType_Dropdown, "Click on Task Type Dropdown.",
//					"<div><b>*</b> Task Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Tasks should be displayed.</div>",
//					"Task Type Dropdown.</div>" + "<div><b>*</b> All the Registered Tasks are displayed.</div>",
//					"Task Type Dropdown");
//
//			sendKeys(taskType_Textbox, "Enter valid data into the  textbox.", taskname,
//					"Entered data should be displayed in the Document Description textbox.", "Document Description",
//					"Document Description");
//
//			click4(taskTypeOption,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Task Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"Task Type");
//			highLightEle(driver, lbl_EntryField, "eformTable_heading", test);
//
//			highLightEle(driver, lbl_EntryFieldCode, "eformTable_heading", test);
//
//			 TimeUtil.mediumWait();
//
//			sendKeys(entryFieldCode_txtBox, "Enter valid data into the Entry Field Code textbox.",
//
//					EformTableEntryFieldCodefex, "Entered data should be displayed in the Entry Field Code textbox.",
//					"Entry Field Code textbox", "Entry Field Code textbox");
//
//			sendKeys(documentDescription_txtBox, "Enter valid data into the Document Description textbox.",
//					testdata.get("Document"), "Entered data should be displayed in the Document Description textbox.",
//					"Document Description textbox", "Document Description textbox");
//			highLightEle(driver, lbl_DataType, "eformTable_heading", test);
//			click2(dataType_Dropdown, "Click on Data Type Dropdown.",
//					"<div><b>*</b> Data Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Registered Data Types should be displayed.</div>",
//					"Data Type Dropdown.</div>" + "<div><b>*</b> All the Registered Data Types are displayed.</div>",
//					"Data Type Dropdown");
//
//			sendKeys(dataType_Txtbox, "Enter valid data into the textbox.", testdata.get("fileatt"),
//					"Entered data should be displayed in the textbox.", "Data Type", "Data Type");
//
//			click4(dataType_Option1,
//					"<div><b>*</b> The selected popup option should be displayed against the Data Type field.",
//					"<div><b>*</b> The selected Task Type option is displayed against the Task Type field.",
//					"popup option");
//
//			click2(fieldType_Dropdown1, "Click on Filed Type Dropdown.",
//					"<div><b>*</b> Filed Type Dropdown should be clicked.</div>"
//							+ "<div><b>*</b> All the Filed Types should be displayed.</div>",
//					"Filed Type Dropdown.</div>" + "<div><b>*</b> All the Filed Types are displayed.</div>",
//					"Filed Type Dropdown");
//
//			sendKeys(fieldType_txtBox, "Enter valid data into the textbox.", testdata.get("attachment-externaldms"),
//					"Entered data should be displayed in the textbox.", "Filed Type", "Filed Type");
//
//			click4(fieldType_Option1,
//					"<div><b>*</b> The selected Task Type option should be displayed against the Field Type field.",
//					"<div><b>*</b> The selected Field Type option should be displayed against the Task Type field.",
//					"Internal DMS option");
//			highLightEle(driver, lbl_FieldType1, "eformTable_heading", test);
//
//			click2(submit_Btn, "Click on submit button.",
//					"<div><b>*</b> Submit button should be clicked.</div>"
//							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//			 TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//					"<div><b>*</b> EForm Table Initiated "
//							+ "Eform table:{Unique Code} should be displayed as confirmation message",
//					"<div><b>*</b> Eform Table Request Initiated "
//							+ "Eform Table:{Unique Code} is displayed as confirmation message");
//			 TimeUtil.mediumWait();
//			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//			click2(btnDonePopUp, "Click on Done button.",
//					"<div><b>*</b> Done button should be clicked.</div>"
//							+ "<div><b>*</b> Eform Table screen should be displayed.</div>",
//					"Done button.</div>" + "<div><b>*</b> Eform Table screen is displayed</div>", "Done button");
			
			// - 1 Audit trails start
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

			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
			click4(auditTrailsMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
					"Audit trails menu");

			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);

			click4(eForm_TableauditTrails,

					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",

					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
					"Eform table Audit Trails menu");

			switchToBodyFrame(driver);

			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);

			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");

			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
					"Advanced Search button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);

			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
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
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			 TimeUtil.mediumWait();
			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
					"</div><b>*</b> Unique Code text box is displayed.</div>",

					"UniqueCode");
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
					testdata.get("invaliddata"),
					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"unique code.</div>", "unique code textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			 TimeUtil.mediumWait();
			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
					"</div><b>*</b> Unique Code text box is displayed.</div>",

					"UniqueCode");
	
		

			// EformTableuniquecode
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
					testdata.get("UniqueCodep") + s,
					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"unique code.</div>", "unique code textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
					testdata.get("invaliddata"),
					"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
					"TaskName.</div>", "Search this page textbox");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					testdata.get("UniqueCodep") + s,
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
		
			
		

			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);

			click2(slectingCodecaption, "Click on codecaption.",
					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
					"Eform Audit Trails");

			TimeUtil.leastShortWait();
			driver.switchTo().frame(0);

			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
			 TimeUtil.mediumWait();

			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
			highLightEle(driver, lblRegValue, "lblRegValue", test);

			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
			
			
            
			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
			
			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("UniqueCodep") + s, "unique code popup");

			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
			
			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
             
			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
            
			highLightEle(driver, moduleAud, "UniqueCode", test);

			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");

			highLightEle(driver, tasktypeAud, "taskType", test);

		//	verifyExactCaption(tasktypeAud, taskname, "TaskType");

			highLightEle(driver, entryfieldAud, "entryfield", test);
			
			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);

			verifyExactCaption(entryfieldAud, testdata.get("EntryFieldCodep") + s, "entryfield popup");
			

			highLightEle(driver, entryfielddescAud, "entryfield description", test);
             
			
			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
			verifyExactCaption(entryfielddescAud, testdata.get("EntryFieldDocumentDescription") + s,
					"entryfield Document description");

			highLightEle(driver, datatypeAud, "data type", test);
              
			verifyExactCaption(datatypeAud, CommonStrings.PopUp.getValue(), "Data Type");

			highLightEle(driver, fieldtypeAud, "field type", test);

			verifyExactCaption(fieldtypeAud, popup, "field Type");

			scrollToViewElement(lblFinalStatusRe_initiate);

			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

			highLightEle(driver, lblEvents, "lblEvents", test);

			highLightEle(driver, lblInitiated, "lblIntiated", test);

			highLightEle(driver, initiated, initiated.getText(), test);

			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");

			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);

//			verifyCaptionContains(initiateddate,CommonStrings currentTaskAudiitTrails, "Date");

			// highLightEle(driver, lbremarksReasons, "lbRemarksReasons", test);
			// verifyExactCaption(RemarksReasons, CommonStrings.EVENTS_REMARKS_REASON,
			// "remarksreasons label");
			highLightEle(driver, RemarksReasons, "remarksReasons", test);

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
//			// -- 2 --DropDwon List audit trails-
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
//			click4(auditTrailsMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
//					"Audit trails menu");
//
//			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);
//
//			click4(eForm_TableauditTrails,
//
//					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",
//
//					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
//					"Eform table Audit Trails menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);
//
//			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//					"Advanced Search button");
//
//			highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//			highLightEle(driver, labelpageNo, "PageNo.", test);
//			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//			
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//			click4(ddAppTopRec,
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//					"Top 250 Records");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//
//			// EformTableuniquecode
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//
//					testdata.get("UniqueCoded") + s,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			
//
//			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//			click2(slectingCodecaption, "Click on codecaption.",
//					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//					"Eform Audit Trails");
//
//			TimeUtil.leastShortWait();
//			driver.switchTo().frame(0);
//
//			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//
//			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//			highLightEle(driver, lblRegValue, "lblRegValue", test);
//
//			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("UniqueCoded") + s, "unique code dropdown");
//
//			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
//
//			highLightEle(driver, moduleAud, "UniqueCode", test);
//
//			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");
//
//			highLightEle(driver, tasktypeAud, "taskType", test);
//
//			verifyExactCaption(tasktypeAud, taskname, "TaskType");
//
//			highLightEle(driver, entryfieldAud, "entryfield", test);
//
//			verifyExactCaption(entryfieldAud, testdata.get("EntryFieldCoded") + a, "entryfield dropdown list");
//
//			highLightEle(driver, entryfielddescAud, "entryfield description", test);
//
//			verifyExactCaption(entryfielddescAud, testdata.get("EntryFieldDocumentDescription") + s,
//					"entryfield Document description");
//
//			highLightEle(driver, datatypeAud, "data type", test);
//
//			verifyExactCaption(datatypeAud, CommonStrings.DropDownList.getValue(), "Data Type");
//
//			highLightEle(driver, fieldtypeAud, "field type", test);
//
//			verifyExactCaption(fieldtypeAud, dropdown, "field Type");
//
//			scrollToViewElement(lblFinalStatusRe_initiate);
//
//			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//			highLightEle(driver, lblEvents, "lblEvents", test);
//
//			highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//			highLightEle(driver, initiated, initiated.getText(), test);
//
//			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");
//
//			
//			highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//			verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//			highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//			highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//
//			click4(closeButton,
//					"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//							+ " <div><b>*</b>Eform Audit Trails.</div>",
//					"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
//					"Eform Audit Trails");
//			// 3
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
//			click4(auditTrailsMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
//					"Audit trails menu");
//
//			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);
//
//			click4(eForm_TableauditTrails,
//
//					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",
//
//					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
//					"Eform table Audit Trails menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);
//
//			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//					"Advanced Search button");
//
//			highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//			highLightEle(driver, labelpageNo, "PageNo.", test);
//			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//		
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Dropdown");
//
//			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//			click4(ddAppTopRec,
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//					"Top 250 Records");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//
//			// EformTableuniquecode
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//					testdata.get("UniqueCodec") + s,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		
//
//			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//			click2(slectingCodecaption, "Click on codecaption.",
//					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//					"Eform Audit Trails");
//
//			TimeUtil.leastShortWait();
//			driver.switchTo().frame(0);
//
//			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//
//			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//			highLightEle(driver, lblRegValue, "lblRegValue", test);
//
//			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("UniqueCodec") + s, "unique code check box");
//
//			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
//
//			highLightEle(driver, moduleAud, "UniqueCode", test);
//
//			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");
//
//			highLightEle(driver, tasktypeAud, "taskType", test);
//
//			verifyExactCaption(tasktypeAud, taskname, "TaskType");
//
//			highLightEle(driver, entryfieldAud, "entryfield", test);
//
//			verifyExactCaption(entryfieldAud, testdata.get("EntryFieldCodec") + b, "entryfield check box");
//
//			highLightEle(driver, entryfielddescAud, "entryfield description", test);
//
//			verifyExactCaption(entryfielddescAud, testdata.get("desccheck"), "entryfield Document description");
//
//			highLightEle(driver, datatypeAud, "data type", test);
//
//			verifyExactCaption(datatypeAud, CommonStrings.CheckBox_List.getValue(), "Data Type");
//
//			highLightEle(driver, fieldtypeAud, "field type", test);
//
//			verifyExactCaption(fieldtypeAud, checkbox, "field Type");
//
//			scrollToViewElement(lblFinalStatusRe_initiate);
//
//			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//			highLightEle(driver, lblEvents, "lblEvents", test);
//
//			highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//			highLightEle(driver, initiated, initiated.getText(), test);
//
//			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");
//
//			// highLightEle(driver, lbremarksReasons, "lbRemarksReasons", test);
//			// verifyExactCaption(RemarksReasons, CommonStrings.EVENTS_REMARKS_REASON,
//			// "remarksreasons label");
//			highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//			verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//			highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//			highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//
//			click4(closeButton,
//					"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//							+ " <div><b>*</b>Eform Audit Trails.</div>",
//					"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
//					"Eform Audit Trails");
//			// 4
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
//			click4(auditTrailsMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
//					"Audit trails menu");
//
//			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);
//
//			click4(eForm_TableauditTrails,
//
//					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",
//
//					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
//					"Eform table Audit Trails menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);
//
//			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//					"Advanced Search button");
//
//			highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//			highLightEle(driver, labelpageNo, "PageNo.", test);
//			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//			// ---------------------------------------------------------------
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//			click4(ddAppTopRec,
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//					"Top 250 Records");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//
//			// EformTableuniquecode
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//					testdata.get("UniqueCoder") + s,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			// --------------------------------------------------------
//
//			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//			click2(slectingCodecaption, "Click on codecaption.",
//					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//					"Eform Audit Trails");
//
//			TimeUtil.leastShortWait();
//			driver.switchTo().frame(0);
//
//			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//
//			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//			highLightEle(driver, lblRegValue, "lblRegValue", test);
//
//			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("UniqueCoder") + s, "unique code radio");
//
//			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
//
//			highLightEle(driver, moduleAud, "UniqueCode", test);
//
//			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");
//
//			highLightEle(driver, tasktypeAud, "taskType", test);
//
//			verifyExactCaption(tasktypeAud, taskname, "TaskType");
//
//			highLightEle(driver, entryfieldAud, "entryfield", test);
//
//			verifyExactCaption(entryfieldAud, testdata.get("Entryradio") + c, "entryfield radiobutton");
//
//			highLightEle(driver, entryfielddescAud, "entryfield description", test);
//
//			verifyExactCaption(entryfielddescAud, testdata.get("desc1"), "entryfield Document description");
//
//			highLightEle(driver, datatypeAud, "data type", test);
//
//			verifyExactCaption(datatypeAud, CommonStrings.Radio_Btn_List_Audit.getValue(), "Data Type");
//
//			highLightEle(driver, fieldtypeAud, "field type", test);
//
//			verifyExactCaption(fieldtypeAud, radiobutton, "field Type");
//
//			scrollToViewElement(lblFinalStatusRe_initiate);
//
//			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//			highLightEle(driver, lblEvents, "lblEvents", test);
//
//			highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//			highLightEle(driver, initiated, initiated.getText(), test);
//
//			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");
//
//			
//			highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//			verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//			highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//			highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//
//			click4(closeButton,
//					"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//							+ " <div><b>*</b>Eform Audit Trails.</div>",
//					"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
//					"Eform Audit Trails");
//			// 5
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
//			click4(auditTrailsMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
//					"Audit trails menu");
//
//			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);
//
//			click4(eForm_TableauditTrails,
//
//					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",
//
//					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
//					"Eform table Audit Trails menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);
//
//			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//					"Advanced Search button");
//
//			highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//			highLightEle(driver, labelpageNo, "PageNo.", test);
//			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//			
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//			click4(ddAppTopRec,
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//					"Top 250 Records");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//
//			// EformTableuniquecode
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//					testdata.get("uniquecodeTextBox") + s,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			
//
//			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//			click2(slectingCodecaption, "Click on codecaption.",
//					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//					"Eform Audit Trails");
//
//			TimeUtil.leastShortWait();
//			driver.switchTo().frame(0);
//
//			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//
//			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//			highLightEle(driver, lblRegValue, "lblRegValue", test);
//
//			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("uniquecodeTextBox") + s, "uniquecodeTextBox");
//
//			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
//
//			highLightEle(driver, moduleAud, "UniqueCode", test);
//
//			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");
//
//			highLightEle(driver, tasktypeAud, "taskType", test);
//
//			verifyExactCaption(tasktypeAud, taskname, "TaskType");
//
//			highLightEle(driver, entryfieldAud, "entryfield", test);
//
//			verifyExactCaption(entryfieldAud, testdata.get("Codet") + s, "entryfield textbox");
//
//			highLightEle(driver, entryfielddescAud, "entryfield description", test);
//
//			verifyExactCaption(entryfielddescAud, testdata.get("descte"), "entryfield Document description");
//
//			highLightEle(driver, datatypeAud, "data type", test);
//
//			verifyExactCaption(datatypeAud, CommonStrings.TextBox.getValue(), "Data Type");
//
//			highLightEle(driver, fieldtypeAud, "field type", test);
//
//			verifyExactCaption(fieldtypeAud, testdata.get("Textbox"), "Field Type");
//
//			scrollToViewElement(lblFinalStatusRe_initiate);
//
//			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//			highLightEle(driver, lblEvents, "lblEvents", test);
//
//			highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//			highLightEle(driver, initiated, initiated.getText(), test);
//
//			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");
//
//			
//			highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//			verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//			highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//			highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//
//			click4(closeButton,
//					"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//							+ " <div><b>*</b>Eform Audit Trails.</div>",
//					"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
//					"Eform Audit Trails");
//			// 6
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
//			click4(auditTrailsMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
//					"Audit trails menu");
//
//			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);
//
//			click4(eForm_TableauditTrails,
//
//					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",
//
//					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
//					"Eform table Audit Trails menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);
//
//			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//					"Advanced Search button");
//
//			highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//			highLightEle(driver, labelpageNo, "PageNo.", test);
//			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//			
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//			click4(ddAppTopRec,
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//					"Top 250 Records");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//
//			// EformTableuniquecode
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//					testdata.get("uniquecodeMultiLineTex") + s,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			
//
//			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//			click2(slectingCodecaption, "Click on codecaption.",
//					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//					"Eform Audit Trails");
//
//			TimeUtil.leastShortWait();
//			driver.switchTo().frame(0);
//
//			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//
//			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//			highLightEle(driver, lblRegValue, "lblRegValue", test);
//
//			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("uniquecodeMultiLineTex") + s,
//					"unique code multiline");
//
//			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
//
//			highLightEle(driver, moduleAud, "UniqueCode", test);
//
//			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");
//
//			highLightEle(driver, tasktypeAud, "taskType", test);
//
//			verifyExactCaption(tasktypeAud, taskname, "TaskType");
//
//			highLightEle(driver, entryfieldAud, "entryfield", test);
//
//			verifyExactCaption(entryfieldAud, testdata.get("Codem") + s, "entryfield popup");
//
//			highLightEle(driver, entryfielddescAud, "entryfield description", test);
//
//			verifyExactCaption(entryfielddescAud, testdata.get("descmul"), "entryfield Document description");
//
//			highLightEle(driver, datatypeAud, "data type", test);
//
//			verifyExactCaption(datatypeAud, CommonStrings.MultiLine_Text_Box.getValue(), "Data Type");
//
//			highLightEle(driver, fieldtypeAud, "field type", test);
//
//			verifyExactCaption(fieldtypeAud, testdata.get("multilinest"), "field Type");
//
//			scrollToViewElement(lblFinalStatusRe_initiate);
//
//			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//			highLightEle(driver, lblEvents, "lblEvents", test);
//
//			highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//			highLightEle(driver, initiated, initiated.getText(), test);
//
//			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");
//
//			// highLightEle(driver, lbremarksReasons, "lbRemarksReasons", test);
//			// verifyExactCaption(RemarksReasons, CommonStrings.EVENTS_REMARKS_REASON,
//			// "remarksreasons label");
//			highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//			verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//			highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//			highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//
//			click4(closeButton,
//					"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//							+ " <div><b>*</b>Eform Audit Trails.</div>",
//					"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
//					"Eform Audit Trails");
//			// 7
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
//			click4(auditTrailsMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
//					"Audit trails menu");
//
//			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);
//
//			click4(eForm_TableauditTrails,
//
//					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",
//
//					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
//					"Eform table Audit Trails menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);
//
//			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//					"Advanced Search button");
//
//			highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//			highLightEle(driver, labelpageNo, "PageNo.", test);
//			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//			
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//			click4(ddAppTopRec,
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//					"Top 250 Records");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//
//			// EformTableuniquecode
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//					testdata.get("uniquecodedateT") + s,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			// --------------------------------------------------------
//
//			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//			click2(slectingCodecaption, "Click on codecaption.",
//					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//					"Eform Audit Trails");
//
//			TimeUtil.leastShortWait();
//			driver.switchTo().frame(0);
//
//			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//
//			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//			highLightEle(driver, lblRegValue, "lblRegValue", test);
//
//			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("uniquecodedateT") + s, "unique code popup");
//
//			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
//
//			highLightEle(driver, moduleAud, "UniqueCode", test);
//
//			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");
//
//			highLightEle(driver, tasktypeAud, "taskType", test);
//
//			verifyExactCaption(tasktypeAud, taskname, "TaskType");
//
//			highLightEle(driver, entryfieldAud, "entryfield", test);
//
//			verifyExactCaption(entryfieldAud, testdata.get("Codeda") + s, "entryfield popup");
//
//			highLightEle(driver, entryfielddescAud, "entryfield description", test);
//
//			verifyExactCaption(entryfielddescAud, testdata.get("desdate"), "entryfield Document description");
//
//			highLightEle(driver, datatypeAud, "data type", test);
//
//			verifyExactCaption(datatypeAud, CommonStrings.datetime2.getValue(), "Data Type");
//
//			highLightEle(driver, fieldtypeAud, "field type", test);
//
//			verifyExactCaption(fieldtypeAud, CommonStrings.datetime2.getValue(), "field Type");
//
//			scrollToViewElement(lblFinalStatusRe_initiate);
//
//			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//			highLightEle(driver, lblEvents, "lblEvents", test);
//
//			highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//			highLightEle(driver, initiated, initiated.getText(), test);
//
//			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");
//
//			// highLightEle(driver, lbremarksReasons, "lbRemarksReasons", test);
//			// verifyExactCaption(RemarksReasons, CommonStrings.EVENTS_REMARKS_REASON,
//			// "remarksreasons label");
//			highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//			verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//			highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//			highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//
//			click4(closeButton,
//					"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//							+ " <div><b>*</b>Eform Audit Trails.</div>",
//					"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
//					"Eform Audit Trails");
//			// 8
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
//			click4(auditTrailsMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
//					"Audit trails menu");
//
//			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);
//
//			click4(eForm_TableauditTrails,
//
//					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",
//
//					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
//					"Eform table Audit Trails menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);
//
//			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//					"Advanced Search button");
//
//			highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//			highLightEle(driver, labelpageNo, "PageNo.", test);
//			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//			// ---------------------------------------------------------------
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//			click4(ddAppTopRec,
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//					"Top 250 Records");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//
//			// EformTableuniquecode
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//					testdata.get("uniquecodinternaldms") + s,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			// --------------------------------------------------------
//
//			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//			click2(slectingCodecaption, "Click on codecaption.",
//					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//					"Eform Audit Trails");
//
//			TimeUtil.leastShortWait();
//			driver.switchTo().frame(0);
//
//			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//
//			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//			highLightEle(driver, lblRegValue, "lblRegValue", test);
//
//			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("uniquecodinternaldms") + s,
//					"unique internal dms");
//
//			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
//
//			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
//
//			highLightEle(driver, moduleAud, "UniqueCode", test);
//
//			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");
//
//			highLightEle(driver, tasktypeAud, "taskType", test);
//
//			verifyExactCaption(tasktypeAud, taskname, "TaskType");
//
//			highLightEle(driver, entryfieldAud, "entryfield", test);
//
//			verifyExactCaption(entryfieldAud, testdata.get("Codefi"), "entryfield popup");
//
//			highLightEle(driver, entryfielddescAud, "entryfield description", test);
//
//			verifyExactCaption(entryfielddescAud, testdata.get("Descrip"), "entryfield Document description");
//
//			highLightEle(driver, datatypeAud, "data type", test);
//
//			verifyExactCaption(datatypeAud, CommonStrings.File_Attchment.getValue(), "Data Type");
//
//			highLightEle(driver, fieldtypeAud, "field type", test);
//
//			verifyExactCaption(fieldtypeAud, CommonStrings.Internal_DMS.getValue(), "field Type");
//
//			scrollToViewElement(lblFinalStatusRe_initiate);
//
//			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//			highLightEle(driver, lblEvents, "lblEvents", test);
//
//			highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//			highLightEle(driver, initiated, initiated.getText(), test);
//
//			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");
//
//			// highLightEle(driver, lbremarksReasons, "lbRemarksReasons", test);
//			// verifyExactCaption(RemarksReasons, CommonStrings.EVENTS_REMARKS_REASON,
//			// "remarksreasons label");
//			highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//			verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//			highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//			highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//
//			click4(closeButton,
//					"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//							+ " <div><b>*</b>Eform Audit Trails.</div>",
//					"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
//					"Eform Audit Trails");
//			// 9
//			switchToDefaultContent(driver);
//
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, auditTrailsMenu, "Audit Trails", test);
//			click4(auditTrailsMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Eform table menu should be available.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Eform Table menu is available.</div>",
//					"Audit trails menu");
//
//			highLightEle(driver, eForm_TableauditTrails, "eform table audit trails", test);
//
//			click4(eForm_TableauditTrails,
//
//					"<div><b>*</b> Eform table Audit Trails screen should be displayed.</div>",
//
//					"<div><b>*</b> Eform table Audit Trails  screen is displayed.</div>",
//					"Eform table Audit Trails menu");
//
//			switchToBodyFrame(driver);
//
//			highLightEle(driver, EformLabelAudit, "eform table MenuAudiTrailslabel", test);
//
//			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//			click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//					"Advanced Search button");
//
//			highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//			highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//			highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//			highLightEle(driver, labelpageNo, "PageNo.", test);
//			highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//			highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//			highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//			
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//			click4(ddAppTopRec,
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//					"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//					"Top 250 Records");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//					testdata.get("InvalidControlName"),
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			click4(ddSearchBy,
//					"<div><b>*</b> List of Available menus should be displayed.</div>"
//							+ " <div><b>*</b> Click on search by Dropdown.</div>",
//					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//							+ "<b>*</b>  Click on search by Dropdown.</div>",
//					"Search by Dropdown");
//
//			 TimeUtil.mediumWait();
//			click4(docsearchByUniqueCode, "<div><b>*</b> Unique Code text box should be displayed.</div>",
//					"</div><b>*</b> Unique Code text box is displayed.</div>",
//
//					"UniqueCode");
//
//
//			
//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Unique code  into ‘unique code’ textbox.",
//					testdata.get("uniquecodexternaldm") + s,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"unique code.</div>", "unique code textbox");
//
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			
//
//			highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//			click2(slectingCodecaption, "Click on codecaption.",
//					"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//					"Eform Audit Trails");
//
//			TimeUtil.leastShortWait();
//			driver.switchTo().frame(0);
//
//			highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//
//			highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//			highLightEle(driver, lblRegValue, "lblRegValue", test);
//
//			highLightEle(driver, eformTableUniqueCodeAud, "UniqueCode", test);
//			 TimeUtil.mediumWait();
//            
//
//			verifyExactCaption(eformTableUniqueCodeAud, testdata.get("uniquecodexternaldm") + s, "unique code popup");
//			 TimeUtil.mediumWait();
//			highLightEle(driver, eformTableDesAud, "UniqueCode", test);
//			 TimeUtil.mediumWait();
//
//			verifyExactCaption(eformTableDesAud, testdata.get("DocumentDescription") + s, "Description");
//			 TimeUtil.mediumWait();
//			highLightEle(driver, moduleAud, "UniqueCode", test);
//			 TimeUtil.mediumWait();
//
//			verifyExactCaption(moduleAud, CommonStrings.Document_Manager.getValue(), "Module");
//			 TimeUtil.mediumWait();
//
//			highLightEle(driver, tasktypeAud, "taskType", test);
//			 TimeUtil.mediumWait();
//
//			verifyExactCaption(tasktypeAud, taskname, "TaskType");
//			 TimeUtil.mediumWait();
//
//			highLightEle(driver, entryfieldAud, "entryfield", test);
//			 TimeUtil.mediumWait();
//
//			verifyExactCaption(entryfieldAud, EformTableEntryFieldCodefex, "entryfield popup");
//			 TimeUtil.mediumWait();
//
//			highLightEle(driver, entryfielddescAud, "entryfield description", test);
//			 TimeUtil.mediumWait();
//
//			verifyExactCaption(entryfielddescAud, testdata.get("Document"), "entryfield Document description");
//			 TimeUtil.mediumWait();
//
//			highLightEle(driver, datatypeAud, "data type", test);
//			 TimeUtil.mediumWait();
//
//			verifyExactCaption(datatypeAud, CommonStrings.File_Attchment.getValue(), "Data Type");
//			 TimeUtil.mediumWait();
//
//			highLightEle(driver, fieldtypeAud, "field type", test);
//			 TimeUtil.mediumWait();
//
//			verifyExactCaption(fieldtypeAud, CommonStrings.External_DMS.getValue(), "field Type");
//			 TimeUtil.mediumWait();
//
//			scrollToViewElement(lblFinalStatusRe_initiate);
//
//			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//			highLightEle(driver, lblEvents, "lblEvents", test);
//
//			highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//			highLightEle(driver, initiated, initiated.getText(), test);
//
//			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//			verifyCaptionContains(initiateddate, currentTaskAudiitTrails, "Date");
//
//			
//			highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//			verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//			highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//			verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//			highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//			verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//
//			click4(closeButton,
//					"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//							+ " <div><b>*</b>Eform Audit Trails.</div>",
//					"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>" + "<b>*</b>Eform Audit Trails.</div>",
//					"Eform Audit Trails");
//			switchToDefaultContent(driver);

//		}
	}

	}}
