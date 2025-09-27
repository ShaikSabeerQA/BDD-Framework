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

public class Register_Eform_320V extends ActionEngine {

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuEformManager)
	WebElement eformManagerMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/preceding-sibling::a[text() = 'Initiate']")
	WebElement initiateMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/child::li/child::div[@class = 'arrow-left position-absolute']/following-sibling::a[text() = 'E-Form']")
	WebElement eformMenu;

	@FindBy(xpath = "//span[@id = 'SubTitle']/parent::div/parent::div")
	WebElement lbeformReg;
	@FindBy(xpath = "//label[text() = 'E-Form Table']")
	WebElement lbeform;
	@FindBy(xpath = "//button[@id='btnModal_EForm_EformTable']")
	WebElement addbutton;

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

	// records per page label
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

	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;
	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Initiated Between']")
	WebElement docsearchByInitiatedBetween;
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;

	@FindBy(xpath = "//span[@class = 'select2-results']/child::ul/child::li[text() = 'Code Caption']")
	WebElement docsearchByCodeCaption;

	@FindBy(id = "SrhUniqueCode")
	WebElement controlnametextbox;
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	@FindBy(id = "select2-SearchType-container")
	WebElement docsearchByDD;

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

	@FindBy(xpath = "//div[@id='screenactionbuttons']/button[1]")
	WebElement submit_Btn;
	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;
	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	public static String Codecaption;

	public static String codeCaptionDropDown;

	public static String codeCaptionCheckbox;

	public static String codeCaptionRadioButton;

	public static String codeCaptionTextBox;

	public static String codeCaptionMultiLinetextbox;

	public static String codeCaptiondatatime;

	public static String codeCaptionfileattInternalDms;

	public static String codeCaptionfileattExternalDms;

	public static String InitiateCOdecaption = "";

	public static String getcodecapt() {

		return InitiateCOdecaption;

	}

	public static void setMainDocUniqueCode(String Codecap) {// Mutator

		InitiateCOdecaption = Codecap;
	}

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;
	// -Audit trails -----------------
	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/preceding-sibling::a[text() = 'Audit Trails']")
	WebElement auditTrailsMenu;
	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Audit Trails']/li/a[text()= 'E-Form']")
	WebElement eformMenuAudiTrails;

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

	@FindBy(xpath = "//tr[@class = 'clickRow odd']/td[1]")
	WebElement slectingCodecaption;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement Eformauditlbl;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;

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

	String Currentdate = getCurrentDate("dd-MMM-yyyy");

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

	@FindBy(id = "btnClientSearch")
	WebElement buttonClientSearch;
	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;

	@FindBy(xpath = "//label[text() = 'E-Form Title']/following-sibling::span")
	WebElement eformTitleAud;

	@FindBy(xpath = "//label[text() = 'Code Caption']/following-sibling::span")
	WebElement codeCaptionAudit;
	@FindBy(xpath = "//label[text() = 'Description Caption']/following-sibling::span")
	WebElement descrptionaptionAudit;

	@FindBy(xpath = "//label[text() = 'E-Form Type']/following-sibling::span")
	WebElement eformTypeAudit;

	@FindBy(xpath = "//label[text() = 'E-Form Table']/following-sibling::span")
	WebElement eformTableAudit;
	@FindBy(xpath = "//label[text() = 'Review/Approval Workflow']/following-sibling::span")
	WebElement reviewApprovalAudit;

	@FindBy(xpath = "//label[text() = 'Column Caption']/following-sibling::span")
	WebElement columnCaptionAudit;

	@FindBy(xpath = "//label[text()='Column Field']/parent::div/descendant::span")
	WebElement columnFieldAudit;

	@FindBy(xpath = "//label[text()='Control Type']/parent::div/descendant::span")
	WebElement fileattAudit;

	@FindBy(xpath = "//label[contains(text(),'Workflow Type')]/parent::div/descendant::span")
	WebElement workflowTypeAudit;

	@FindBy(xpath = "//tr[@class = 'click-row odd']")
	WebElement controlNamevalue;

	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsgaudit;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'E-Form Title']/following-sibling::span")
	WebElement eformTitleValue;

	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Code Caption']/following-sibling::span")
	WebElement codeCaption;

	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Description Caption']/following-sibling::span")
	WebElement descriptionCaption;
	@FindBy(xpath = "//div[@class = 'grid-stack-item-content']/descendant::label[text() = 'E-Form Type']/following-sibling::span")
	WebElement eformType;

	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'E-Form Table']/following-sibling::span")
	WebElement eformtableValue;
	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Review/Approval Workflow']/following-sibling::span")
	WebElement reviewApproval;
	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Body Column Count']/following-sibling::span")
	WebElement bodyCountValue;
	@FindBy(xpath = "//div[@id = 'CompareTRN']/descendant::label[text() = 'Column Caption']/following-sibling::span")
	WebElement columnCaption;
	@FindBy(xpath = "//div[@class = 'control-column col-sm-6 FormFieldDivV11 show']/descendant::div[@class = 'grid-stack-item-content']/descendant::label[text() = 'Column Field']/following::span[1]")
	WebElement columnField;
	@FindBy(xpath = "//div[@class = 'control-column col-sm-6 FormFieldDivV11 show']/descendant::div[@class = 'grid-stack-item-content']/descendant::label[@for = 'EFormV1_WorkFlowId']/following::span[1]")
	WebElement workflowtype;
	@FindBy(xpath = "//div[@class = 'control-column col-sm-6 FormFieldDivV11 show']/descendant::div[@class = 'grid-stack-item-content']/descendant::label[text() = 'Field Information']/following::span")
	WebElement fieldInformation;

	@FindBy(xpath = "//button[@id='btnModal_EForm_eform']")
	WebElement eformAdditem_btn;

	// -------------------

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement clientSearch_txtBox_Ef;
	@FindBy(id = "EForm_EformTablebtnClientSearch")
	WebElement clientSearchBtn_Ef;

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

	@FindBy(xpath = "//a[text() = 'SOP_PREP_REQ_WF']")
	WebElement workflowList;

	@FindBy(xpath = "//span[text() = 'Workflow Details']")
	WebElement workflowDetails;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[1]")
	WebElement noOfReviews;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[2]")
	WebElement noOfApprovals;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[3]")
	WebElement apprList;

	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[4]")
	WebElement approvalGroupList;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[5]")
	WebElement userGroupCode;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[7]")
	WebElement workflowListUser1;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[8]")
	WebElement workflowListUser2;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[9]")
	WebElement workflowListUser3;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[10]")
	WebElement workflowListUser4;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[11]")
	WebElement workflowListUser5;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[12]")
	WebElement workflowListUser6;
	@FindBy(xpath = "//div[@id = 'WorkFlowDetBody']/descendant ::td[6]")
	WebElement workflowListUser7;

	@FindBy(id = "WorkFlowDetcancelBtn")
	WebElement closeButtonCancel;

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

	public void registerEform(HashMap<String, String> testdata) throws Throwable {

		ESign esign = PageFactory.initElements(driver, ESign.class);
//		int s = 0;
//		int s1 = 0;
//		int s2 = 0;
//		int s3 = 0;
//		int s4 = 0;
		int s5 = 0;
//		int s6 = 0;
//		int s7 = 0;
//		int s8 = 0;
		

//		prop = ConfigsReader.readProperties("./configs/configuration.properties");
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s = TextUtils.randomNumber(1);
//		}
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s1 = TextUtils.randomNumber(2);
//		}
//		
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s2 = TextUtils.randomNumber(3);
//		}
//		
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s3 = TextUtils.randomNumber(4);
//		}
//		
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s4 = TextUtils.randomNumber(5);
//		}
//		
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s5 = TextUtils.randomNumber(6);
//		}
//		
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s6 = TextUtils.randomNumber(7);
//		}
//		
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s7 = TextUtils.randomNumber(8);
//		}
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s8 = TextUtils.randomNumber(9);
//		}
//		
//		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
//			s = TextUtils.randomNumber(10);
//		}
		
		
			if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
				s5 = TextUtils.randomNumber(6);
			
		// TimeUtil.mediumWait();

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

		highLightEle(driver, eformMenu, "Eform menu", test);

		click4(eformMenu,

				"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",

				"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");

		switchToBodyFrame(driver);
		highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
		TimeUtil.mediumWait();

		click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
				"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");

		if (clientSearch_txtBox_Ef.isDisplayed()) 
		{
			sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
					testdata.get("invaliddata"), "Entered data should be displayed in the 'Search This Page' textbox.",
					"Eform Table", "Eform Table");
			sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
					"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
					"Eform Table", "Eform Table");
		} else 
		{
			click2(clientSearchBtn_Ef, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
					testdata.get("invaliddata"), "Entered data should be displayed in the 'Search This Page' textbox.",
					"Eform Table", "Eform Table");
			sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
					"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
					"Eform Table", "Eform Table");
			click2(advanceSearchBtn_Ef, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
					CommonStrings.AdvanceSearch_AR.getValue(), "Advance Seach icon");
			click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
					CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
					"Advance Seach icon");
			click4(searchByDropDown_Ef,
					"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
					"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
					"Search By Dropdown");

			click4(uniqueCode_Option, "Enter valid data into  unique code", "Enter valid data into  unique code",
					"Unique Code option");

			sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
					"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
			click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
					"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

			click4(searchByDropDown_Ef,
					"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
					"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
					"Search By Dropdown");

			click4(uniqueCode_Option, "Enter valid data into  unique code", "Enter valid data into  unique code",
					"Unique Code option");
			
			String eformtablecodepopUp = Eform_Table_Efrom_WorkAllocation.EformTableuniquecode;
		

     		sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",eformtablecodepopUp,
				"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
			
//			sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "Uniquep12124",
//					"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");

			click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
					"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");

			/*
			 * click4(searchByDropDown_Ef,
			 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
			 * ,
			 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
			 * , "Search By Dropdown"); click4(description_Option,
			 * "Enter valid data into  Description", "Enter valid data into  Description",
			 * "Description option"); sendKeys(findTextbox_Ef,
			 * "Enter valid data into the find textbox.",testdata.get("invaliddata") ,
			 * "Entered data should be displayed in the find textbox.", "Unique Code",
			 * "Unique Code"); click4(applyButton_Ef,
			 * "<div><b>*</b> Record should be displayed based on search criteria.",
			 * "<div><b>*</b> Reacord is displayed based on search criteria.",
			 * "Apply button");
			 * 
			 * click4(searchByDropDown_Ef,
			 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
			 * ,
			 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
			 * , "Search By Dropdown"); click4(description_Option,
			 * "Enter valid data into  Description", "Enter valid data into  Description",
			 * "Description option");
			 * 
			 * sendKeys(findTextbox_Ef,
			 * "Enter valid data into the find textbox.",eformtablecode,
			 * "Entered data should be displayed in the find textbox.", "Unique Code",
			 * "Unique Code"); click4(applyButton_Ef,
			 * "<div><b>*</b> Record should be displayed based on search criteria.",
			 * "<div><b>*</b> Reacord is displayed based on search criteria.",
			 * "Apply button");
			 */ click2(radioButton_Ef, "Click on radio button.",
					"<div><b>*</b> Radio button should be clicked."
							+ "<div><b>*</b> Add button should be enabled.</div>",
					"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
			click2(addButton_Ef, "Click on Add button.",
					"<div><b>*</b> Add button should be clicked."
							+ "<div><b>*</b> Eform Table should be selected.</div>"
							+ "<div><b>*</b>  List should be closed.</div>",
					"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
							+ "<div><b>*</b> Eform table List should be closed.</div>",
					"Add button");

			sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.", testdata.get("codeCaption") + s5,
					"Entered data should be displayed in the Code Caption textbox.", "Code Caption", "Code Caption");
			String eformPopuptitle = testdata.get("eformtitle") + s5;

			sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",eformPopuptitle,
					"Entered data should be displayed in the Eform Title textbox.", "Eform Title", "Eform Title");
			sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
					testdata.get("DescrptionCaption") + s5,
					"Entered data should be displayed in the Description Caption textbox.", "Description Caption",
					"Description Caption");

//			highlightElement(driver, eformType_Value);
//
//			highlightElement(driver, eformTable_Value);
			click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
					"<div><b>*</b> Workflow List window is displayed.", "Review/Approval Workflow Add Item button");
			// need to write
			TimeUtil.shortWait();
			TimeUtil.shortWait();
			if (clientSearchTextbox.isDisplayed()) {

				sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
						testdata.get("ReviewApproval"),
						"Entered data should be displayed in the 'Search This Page' search textbox.", "Review Approval",
						"Review Approval");

			} else {
				click2(clientSearch_RAW, "Click on 'Search This Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
						CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
				sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
						testdata.get("ReviewApprovaltitle"),
						"Entered data should be displayed in the 'Search This Page' search textbox.", "title", "titel");
			}

			click2(advancedSearch_RAW, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
					CommonStrings.AdvanceSearch_AR.getValue(), "Advance Search icon");
			click2(advancedSearch_RAW, "Again click on Advance Search icon.",
					CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
					"Advance Search icon");

			click4(searchByDropDown_RAW,
					"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
					"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
					"Search By Dropdown");

			click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code", "Unique Code Option");

			sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
					"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
			click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
					"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
			click4(searchByDropDown_RAW,
					"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
					"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
					"Search By Dropdown");

			click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");

			sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApprovaltitle"),
					"Entered data should be displayed in the Find textbox.", "title", "title");
			click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
					"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");

			click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
					"<div><b>*</b> Click on work flow List should displayed.", "Apply button");

			TimeUtil.mediumWait();

			highLightEle(driver, workflowDetails, "eformTable_heading", test);
			TimeUtil.mediumWait();

			highLightEle(driver, noOfReviews, "eformTable_heading", test);
			TimeUtil.mediumWait();
			highLightEle(driver, noOfApprovals, "eformTable_heading", test);
			TimeUtil.mediumWait();
			highLightEle(driver, apprList, "eformTable_heading", test);
			TimeUtil.mediumWait();
			highLightEle(driver, approvalGroupList, "eformTable_heading", test);
			TimeUtil.mediumWait();
			highLightEle(driver, workflowListUser7, "Username", test);
			TimeUtil.mediumWait();
			highLightEle(driver, workflowListUser1, "Username", test);
			TimeUtil.mediumWait();
			highLightEle(driver, workflowListUser2, "Username", test);
			TimeUtil.mediumWait();
			highLightEle(driver, workflowListUser3, "Username", test);
			TimeUtil.mediumWait();
			// highLightEle(driver, workflowListUser4, "Username", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, workflowListUser5, "Username", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, workflowListUser6, "Username", test);
//				TimeUtil.mediumWait();

			click2(closeButtonCancel, "Click on close button.",
					"<div><b>*</b> Work flow List Screen Displayed."
							+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
					"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>", "close button");

			click2(radioButton_RAW, "Click on radio button.",
					"<div><b>*</b> Radio button should be clicked."
							+ "<div><b>*</b> Add button should be enabled.</div>",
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
					"<div><b>*</b> Textbox along with available options are displayed.",
					"'Workflow Type' select dropdown");

			sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
					"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
			click4(initiatorOption_WorkFlowType,
					"<div><b>*</b> The selected option should be displayed against Workflow Type.",
					"<div><b>*</b> The selected option is displayed against Workflow Type.", "Initiator option");

			click2(viewExistingBtn, "Click on View Existing Button.",
					"<div><b>*</b> View Existing Button should be clicked.</div>"
							+ "<div><b>*</b> E-Form window should be displayed.</div>",
					"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
					"View Existing Button");
			TimeUtil.mediumWait();
			driver.switchTo().frame(0);
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
//							highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
			highLightEle(driver, clientSearch_button, "eformTable_heading", test);
			if (clientSearch_TextBox.isDisplayed()) {
				sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
						testdata.get("invaliddata"),
						"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
						"Unique Code");
				sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
						"check_CFT_001", "Entered data should be displayed in the 'Search This Page' search textbox.",
						"Unique Code", "Unique Code");
			} else {

				click2(clientSearch_button, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
						CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
				sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
						testdata.get("invaliddata"),
						"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
						"Unique Code");
				sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
						"check_CFT_001", "Entered data should be displayed in the 'Search This Page' search textbox.",
						"Unique Code", "Unique Code");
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
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");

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
			sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
					"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
			highLightEle(driver, apply_button, "btnApplyApp", test);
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
			sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
//									testData.get("uniqueCode1"),
					"Entered data should be displayed in the Like textbox.", "Description Caption",
					"Description Caption");
			highLightEle(driver, apply_button, "btnApplyApp", test);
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
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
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
			sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//									testData.get("uniqueCode1"),
					"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
			click2(clientSearch_button, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
					testdata.get("invaliddata"),
					"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
					"Unique Code");
			highLightEle(driver, apply_button, "btnApplyApp", test);
			click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
			click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
					"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
							+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
					"Record which is displayed based on search criteria."
							+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
					"Record appeared based on search criteria");

			TimeUtil.mediumWait();
			highLightEle(driver, eformTitleValue, "eformTitleValue", test);
			TimeUtil.mediumWait();
			highLightEle(driver, codeCaption, "codeCaption", test);
			TimeUtil.mediumWait();
			highLightEle(driver, descriptionCaption, "descriptionCaption", test);
			TimeUtil.mediumWait();
			highLightEle(driver, eformType, "eformType.", test);
			TimeUtil.mediumWait();
			highLightEle(driver, eformtableValue, "eformtableValue", test);
			TimeUtil.mediumWait();
			highLightEle(driver, reviewApproval, "reviewApproval", test);
			TimeUtil.mediumWait();
			highLightEle(driver, bodyCountValue, "bodyCountValue", test);
			TimeUtil.mediumWait();
			highLightEle(driver, columnCaption, "columnCaption", test);
			TimeUtil.mediumWait();
			highLightEle(driver, columnField, "columnField", test);
			TimeUtil.mediumWait();
			highLightEle(driver, workflowtype, " workflowtype", test);
			TimeUtil.mediumWait();
			highLightEle(driver, fieldInformation, "fieldInformation", test);
			TimeUtil.mediumWait();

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

			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
					"<div><b>*</b>  EformInitiated "
							+ "Eform:{Unique Code} should be displayed as confirmation message",
					"<div><b>*</b> Eform Registration initated "
							+ "Eform:{Unique Code} is displayed as confirmation message");
			TimeUtil.longwait();
         
			highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
			highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
			saveUniqueCode(driver, Confirmationtext);
			Codecaption = ActionEngine.uniqueCode;
			System.out.println("main Document value data=" + Codecaption);
			setMainDocUniqueCode(InitiateCOdecaption = Codecaption);
			System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
			highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);

			highLightEle(driver, Confirmationtext, "Confirmation Text.", test);

			highLightEle(driver, btnDonePopUp, "Done button", test);

			TimeUtil.mediumWait();

			click2(btnDonePopUp, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>"
							+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
					"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>", "Done button");

			// Eform audit trails

			TimeUtil.mediumWait();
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

			highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);

			click4(eformMenuAudiTrails,

					"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",

					"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>", " eform Menu AudiTrails menu");

			switchToBodyFrame(driver);

			highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);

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

			highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);

			click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
					"</div><b>*</b> Code caption text box is displayed.</div>",

					"CodeCaption");

			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
					testdata.get("invaliddata"),
					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Code caption.</div>", "Codecaption textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			click4(ddSearchBy,
					"<div><b>*</b> List of Available menus should be displayed.</div>"
							+ " <div><b>*</b> Click on search by Dropdown.</div>",
					"<div><b>*</b> List of Available menus are displayed.</div> <div>"
							+ "<b>*</b>  Click on search by Dropdown.</div>",
					"Search by Dropdown");

			highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);

			click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
					"</div><b>*</b> Code caption text box is displayed.</div>",

					"CodeCaption");

			//String codeCaption = Register_Eform_320V.Codecaption;

//			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//					Register_Eform_320V.Codecaption,
//					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//							+ "Records should be displayed based on the search criteria.</div>",
//					"Code caption.</div>", "Codecaption textbox");
			
			
			
			sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
					testdata.get("codeCaption") + s5,
					"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"Code caption.</div>", "Codecaption textbox");

			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
					testdata.get("invaliddata"),
					"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
					"TaskName.</div>", "Search this page textbox");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					Register_Eform_320V.Codecaption,
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
			click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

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
			TimeUtil.mediumWait();
			highLightEle(driver, lblRegValue, "lblRegValue", test);
			TimeUtil.mediumWait();
			highLightEle(driver, eformTitleAud, "eform title", test);
			TimeUtil.mediumWait();
			
            
			verifyExactCaption(eformTitleAud, testdata.get("eformtitle") + s5, "eform title");
			TimeUtil.mediumWait();
			highLightEle(driver, codeCaptionAudit, "code caption", test);
			TimeUtil.mediumWait();
			verifyExactCaption(codeCaptionAudit, testdata.get("codeCaption") + s5, "code caption");
			TimeUtil.mediumWait();
			highLightEle(driver, descrptionaptionAudit, "Description caption", test);
			TimeUtil.mediumWait();
//				verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s, "Description caption");
//				  TimeUtil.mediumWait();
			highLightEle(driver, eformTypeAudit, "eform type", test);
			TimeUtil.mediumWait();
//				verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
//				  TimeUtil.mediumWait();

			highLightEle(driver, eformTableAudit, "eform Table", test);
			TimeUtil.mediumWait();
//				verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
//				  TimeUtil.mediumWait();
			highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
			TimeUtil.mediumWait();
			verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
			TimeUtil.mediumWait();

			highLightEle(driver, columnFieldAudit, "Column field", test);
			TimeUtil.mediumWait();

//				verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
//				  TimeUtil.mediumWait();

			highLightEle(driver, fileattAudit, "file attach", test);
			TimeUtil.mediumWait();

			
			//verifyExactCaption(fileattAudit,CommonStrings.DropDownList.getValue(), "dropdown");
			
			verifyExactCaption(fileattAudit,  CommonStrings.PopUp.getValue(), "fileattach");
			TimeUtil.mediumWait();

			highLightEle(driver, workflowTypeAudit, "workflowtype", test);
			TimeUtil.mediumWait();

			verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");

			TimeUtil.mediumWait();
			scrollToViewElement(lblFinalStatusRe_initiate);

			highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);

			highLightEle(driver, lblEvents, "lblEvents", test);

			highLightEle(driver, lblInitiated, "lblIntiated", test);

			highLightEle(driver, initiated, initiated.getText(), test);

			verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");

			highLightEle(driver, initiatedOn, initiatedOn.getText(), test);

//			verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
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
		
		}
		
		
	
		
		
		
		
		
		
		
//
//			
//			
//			
//			//  eform dropdown
//			click2(docsiQIcon, "Click on docs-iq Icon.",
//					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
//
//			highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//			click4(eformManagerMenu,
//					"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
//					"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
//					"Eform Manager Menu");
//
//			highLightEle(driver, initiateMenu, "Initiate", test);
//			click4(initiateMenu,
//					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
//					"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
//					"Initiate menu");
//
//			highLightEle(driver, eformMenu, "Eform menu", test);
//
//			click4(eformMenu,
//
//					"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",
//
//					"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");
//
//			switchToBodyFrame(driver);
//			highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
//			TimeUtil.mediumWait();
//
//			click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
//					"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");
//
//			if (clientSearch_txtBox_Ef.isDisplayed()) {
//				sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//						testdata.get("invaliddata"),
//						"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//						"Eform Table");
//				sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//						"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//						"Eform Table", "Eform Table");
//			} else {
//				click2(clientSearchBtn_Ef, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
//						CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
//				sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//						testdata.get("invaliddata"),
//						"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//						"Eform Table");
//				sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//						"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//						"Eform Table", "Eform Table");
//				click2(advanceSearchBtn_Ef, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//						CommonStrings.AdvanceSearch_AR.getValue(), "Advance Seach icon");
//				click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
//						CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//						"Advance Seach icon");
//				click4(searchByDropDown_Ef,
//						"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//						"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//						"Search By Dropdown");
//
//				click4(uniqueCode_Option, "Enter valid data into  unique code", "Enter valid data into  unique code",
//						"Unique Code option");
//
//				sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
//						"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//				click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//						"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//				click4(searchByDropDown_Ef,
//						"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//						"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//						"Search By Dropdown");
//
//				click4(uniqueCode_Option, "Enter valid data into  unique code", "Enter valid data into  unique code",
//						"Unique Code option");
//				
//				// String eformtablecode1 =  Eform_Table_Efrom_WorkAllocation.EformTableuniquecode1;
//
//				sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",Eform_Table_Efrom_WorkAllocation.EformTableuniquecode1,
//						"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
////				
////				sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.","Uniqued12124",
////						"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
////				
//				
////				  sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",
////				  "Uniquer63109", "Entered data should be displayed in the find textbox.",
////				  "Unique Code", "Unique Code");
////				 
//				click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//						"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//				/*
//				 * click4(searchByDropDown_Ef,
//				 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//				 * ,
//				 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//				 * , "Search By Dropdown"); click4(description_Option,
//				 * "Enter valid data into  Description", "Enter valid data into  Description",
//				 * "Description option"); sendKeys(findTextbox_Ef,
//				 * "Enter valid data into the find textbox.",testdata.get( "invaliddata"),
//				 * "Entered data should be displayed in the find textbox.", "Unique Code",
//				 * "Unique Code"); click4(applyButton_Ef,
//				 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//				 * "<div><b>*</b> Reacord is displayed based on search criteria.",
//				 * "Apply button");
//				 * 
//				 * click4(searchByDropDown_Ef,
//				 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//				 * ,
//				 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//				 * , "Search By Dropdown"); click4(description_Option,
//				 * "Enter valid data into  Description", "Enter valid data into  Description",
//				 * "Description option");
//				 * 
//				 * sendKeys(findTextbox_Ef,
//				 * "Enter valid data into the find textbox.",eformtablecode,
//				 * "Entered data should be displayed in the find textbox.", "Unique Code",
//				 * "Unique Code"); click4(applyButton_Ef,
//				 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//				 * "<div><b>*</b> Reacord is displayed based on search criteria.",
//				 * "Apply button");
//				 */ click2(radioButton_Ef, "Click on radio button.",
//						"<div><b>*</b> Radio button should be clicked."
//								+ "<div><b>*</b> Add button should be enabled.</div>",
//						"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//				click2(addButton_Ef, "Click on Add button.",
//						"<div><b>*</b> Add button should be clicked."
//								+ "<div><b>*</b> Eform Table should be selected.</div>"
//								+ "<div><b>*</b>  List should be closed.</div>",
//						"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
//								+ "<div><b>*</b> Eform table List should be closed.</div>",
//						"Add button");
//                
//				
//				sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.",
//						testdata.get("codeCaptiondrop") + s1,
//						"Entered data should be displayed in the Code Caption textbox.", "Code Caption",
//						"Code Caption");
//				String eformdropdown = testdata.get("eformtitledrop") + s1;
//				sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",
//						eformdropdown,
//						"Entered data should be displayed in the Eform Title textbox.", "Eform Title", "Eform Title");
//				sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
//						testdata.get("DescrptionCaption") + s1,
//						"Entered data should be displayed in the Description Caption textbox.", "Description Caption",
//						"Description Caption");
////
////
////				highlightElement(driver, eformType_Value);
////
////				highlightElement(driver, eformTable_Value);
//				
//				TimeUtil.shortWait();
//				
//				click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
//						"<div><b>*</b> Workflow List window is displayed.", "Review/Approval Workflow Add Item button");
//				// need to write
//				if (clientSearchTextbox.isDisplayed()) {
//
//					sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//							testdata.get("ReviewApproval"),
//							"Entered data should be displayed in the 'Search This Page' search textbox.",
//							"Review Approval", "Review Approval");
//
//				} else {
//					click2(clientSearch_RAW, "Click on 'Search This Page' icon.",
//							CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//							"Search This Page icon");
//					sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//							testdata.get("ReviewApprovaltitle"),
//							"Entered data should be displayed in the 'Search This Page' search textbox.", "title",
//							"titel");
//				}
//
//				click2(advancedSearch_RAW, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//						CommonStrings.AdvanceSearch_AR.getValue(), "Advance Search icon");
//				click2(advancedSearch_RAW, "Again click on Advance Search icon.",
//						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
//						"Advance Search icon");
//
//				click4(searchByDropDown_RAW,
//						"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//						"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//						"Search By Dropdown");
//
//				click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code",
//						"Unique Code Option");
//
//				sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
//						"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//				click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//						"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//				click4(searchByDropDown_RAW,
//						"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//						"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//						"Search By Dropdown");
//
//				click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");
//
//				sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.",
//						testdata.get("ReviewApprovaltitle"), "Entered data should be displayed in the Find textbox.",
//						"title", "title");
//				click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//						"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//
//				click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
//						"<div><b>*</b> Click on work flow List should displayed.", "Apply button");
//
//				TimeUtil.mediumWait();
//
//				highLightEle(driver, workflowDetails, "eformTable_heading", test);
//				TimeUtil.mediumWait();
//
//				highLightEle(driver, noOfReviews, "eformTable_heading", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, noOfApprovals, "eformTable_heading", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, apprList, "eformTable_heading", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, approvalGroupList, "eformTable_heading", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, workflowListUser7, "Username", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, workflowListUser1, "Username", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, workflowListUser2, "Username", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, workflowListUser3, "Username", test);
//				TimeUtil.mediumWait();
//				// highLightEle(driver, workflowListUser4, "Username", test);
////					TimeUtil.mediumWait();
////					highLightEle(driver, workflowListUser5, "Username", test);
////					TimeUtil.mediumWait();
////					highLightEle(driver, workflowListUser6, "Username", test);
////					TimeUtil.mediumWait();
//
//				click2(closeButtonCancel, "Click on close button.",
//						"<div><b>*</b> Work flow List Screen Displayed."
//								+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
//						"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>", "close button");
//
//				click2(radioButton_RAW, "Click on radio button.",
//						"<div><b>*</b> Radio button should be clicked."
//								+ "<div><b>*</b> Add button should be enabled.</div>",
//						"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//				click2(addButton_RAW, "Click on Add button.",
//						"<div><b>*</b> Add button should be clicked."
//								+ "<div><b>*</b> WorkFlow should be selected.</div>"
//								+ "<div><b>*</b> Workflow List window should be closed.</div>"
//								+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
//						"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
//								+ "<div><b>*</b> Workflow List window should be closed.</div>"
//								+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
//						"Add button");
//				highlightElement(driver, columnCaption_Value);
//				highlightElement(driver, columnField_Value);
//				highlightElement(driver, controlType_Value);
//				SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
//				click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
//						"<div><b>*</b> Textbox along with available options are displayed.",
//						"'Workflow Type' select dropdown");
//
//				sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
//						"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
//				click4(initiatorOption_WorkFlowType,
//						"<div><b>*</b> The selected option should be displayed against Workflow Type.",
//						"<div><b>*</b> The selected option is displayed against Workflow Type.", "Initiator option");
//
//				click2(viewExistingBtn, "Click on View Existing Button.",
//						"<div><b>*</b> View Existing Button should be clicked.</div>"
//								+ "<div><b>*</b> E-Form window should be displayed.</div>",
//						"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
//						"View Existing Button");
//				TimeUtil.mediumWait();
//				driver.switchTo().frame(0);
//				TimeUtil.mediumWait();
//				TimeUtil.mediumWait();
////								highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
//				highLightEle(driver, clientSearch_button, "eformTable_heading", test);
//				if (clientSearch_TextBox.isDisplayed()) {
//					sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//							testdata.get("invaliddata"),
//							"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//							"Unique Code");
//					sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//							"check_CFT_001",
//							"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//							"Unique Code");
//				} else {
//
//					click2(clientSearch_button, "Click on Search This Page icon.",
//							CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//							"Search This Page icon");
//					sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//							testdata.get("invaliddata"),
//							"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//							"Unique Code");
//					sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//							"check_CFT_001",
//							"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//							"Unique Code");
//				}
//				highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//				highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//				highLightEle(driver, crossButton, "eformTable_heading", test);
//				highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//				highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//				highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//				highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//				highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//				highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//				click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//								+ "Top 250 Records,  Code Caption , Description Caption and "
//								+ "Initiated Between should be displayed.</div>",
//						"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//								+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//						"Search By Dropdown");
//				click2(dd_Top250Records, "Click on Top 250 Recors option.", CommonStrings.Top250Records_AC.getValue(),
//						CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
//				click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//						CommonStrings.TotalRecordCountButton_AC.getValue(),
//						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//				highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//				click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//								+ "Top 250 Records,  Code Caption , Description Caption and "
//								+ "Initiated Between should be displayed.</div>",
//						"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//								+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//						"Search By Dropdown");
//				click2(dd_Uniquecode, "Click on Code Caption option.",
//						"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//						"Code Caption option and textbox is displayed.", "Code Caption option");
//				sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//						"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//				highLightEle(driver, apply_button, "btnApplyApp", test);
//				click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//						CommonStrings.TotalRecordCountButton_AC.getValue(),
//						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//				highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//				click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//								+ "Top 250 Records,  Code Caption , Description Caption and "
//								+ "Initiated Between should be displayed.</div>",
//						"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//								+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//						"Search By Dropdown");
//				click2(dd_DocumentDescription, "Click on Description Caption option.",
//						"<div><b>*</b> Description Caption option should be clicked "
//								+ "<div><b>*</b> Like textbox should be displayed.",
//						"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
//						"Description Caption option");
//				sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
////										testData.get("uniqueCode1"),
//						"Entered data should be displayed in the Like textbox.", "Description Caption",
//						"Description Caption");
//				highLightEle(driver, apply_button, "btnApplyApp", test);
//				click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//						CommonStrings.TotalRecordCountButton_AC.getValue(),
//						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//				highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//				click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//								+ "Top 250 Records,  Code Caption , Description Caption and "
//								+ "Initiated Between should be displayed.</div>",
//						"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//								+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//						"Search By Dropdown");
//
//				click2(dd_InitiatedBetween, "Click on Initiated Between option.",
//						CommonStrings.InitiatedBtw_AC.getValue(),
//						"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//						"Initiated Between option");
//				click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//						"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//				selectDateInitiatedBtwn(btnApplyCal);
//				click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//						CommonStrings.TotalRecordCountButton_AC.getValue(),
//						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
//				highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//				click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//								+ "Top 250 Records,  Code Caption , Description Caption and "
//								+ "Initiated Between should be displayed.</div>",
//						"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//								+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//						"Search By Dropdown");
//				click2(dd_Uniquecode, "Click on Code Caption option.",
//						"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//						"Code Caption option and textbox is displayed.", "Code Caption option");
//				sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
////										testData.get("uniqueCode1"),
//						"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
//				click2(clientSearch_button, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
//						CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
//				sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//						testdata.get("invaliddata"),
//						"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//						"Unique Code");
//				highLightEle(driver, apply_button, "btnApplyApp", test);
//				click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//						CommonStrings.TotalRecordCountButton_AC.getValue(),
//						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//				highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//				click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//						"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//								+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
//						"Record which is displayed based on search criteria."
//								+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
//						"Record appeared based on search criteria");
//
//				TimeUtil.mediumWait();
//				highLightEle(driver, eformTitleValue, "eformTitleValue", test);
//				TimeUtil.mediumWait();
//				// highLightEle(driver, codeCaption, "codeCaption", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, descriptionCaption, "descriptionCaption", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, eformType, "eformType.", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, eformtableValue, "eformtableValue", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, reviewApproval, "reviewApproval", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, bodyCountValue, "bodyCountValue", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, columnCaption, "columnCaption", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, columnField, "columnField", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, workflowtype, " workflowtype", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, fieldInformation, "fieldInformation", test);
//				TimeUtil.mediumWait();
//
//				click4(cross_Button_View_Existing,
//						"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
//								+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
//						"<div><b>*</b> E-Form-Particulars window is closed.</div>"
//								+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
//						"Cross icon");
//
//				switchToDefaultContent(driver);
//				switchToBodyFrame(driver);
//				click2(submit_Btn, "Click on submit button.",
//						"<div><b>*</b> Submit button should be clicked.</div>"
//								+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//						"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//
//				esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//						"<div><b>*</b>  EformInitiated "
//								+ "Eform:{Unique Code} should be displayed as confirmation message",
//						"<div><b>*</b> Eform Registration initated "
//								+ "Eform:{Unique Code} is displayed as confirmation message");
//				TimeUtil.longwait();
//
//				highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//				highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//				saveUniqueCode(driver, Confirmationtext);
//				codeCaptionDropDown = ActionEngine.uniqueCode;
//				System.out.println("main Document value data=" + codeCaptionDropDown);
//				setMainDocUniqueCode(InitiateCOdecaption = codeCaptionDropDown);
//				System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
//				highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);
//
//				highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
//
//				highLightEle(driver, btnDonePopUp, "Done button", test);
//
//				TimeUtil.mediumWait();
//
//				click2(btnDonePopUp, "Click on Done button.",
//						"<div><b>*</b> Done button should be clicked.</div>"
//								+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
//						"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>",
//						"Done button");
//
//				// Eform audit trails
//
//				TimeUtil.mediumWait();
//				switchToDefaultContent(driver);
//
//				click2(docsiQIcon, "Click on docs-iq Icon.",
//						"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//								+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//						"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "docs-iq Icon");
//
//				highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//				click4(eformManagerMenu,
//						"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//						"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//						"Initiate menu");
//
//				highLightEle(driver, auditTrailsMenu, "Initiate", test);
//				click4(auditTrailsMenu,
//						"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
//						"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
//						"Initiate menu");
//
//				highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);
//
//				click4(eformMenuAudiTrails,
//
//						"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",
//
//						"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>",
//						" eform Menu AudiTrails menu");
//
//				switchToBodyFrame(driver);
//
//				highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);
//
//				click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//						CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
//
//				click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//						CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//						"Advanced Search button");
//
//				highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//				click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//						CommonStrings.TotalRecordCountButton_AC.getValue(),
//						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//				highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//				highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//				click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//				highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//				highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//				highLightEle(driver, labelpageNo, "PageNo.", test);
//				highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//				highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//				highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//				click4(ddSearchBy,
//						"<div><b>*</b> List of Available menus should be displayed.</div>"
//								+ " <div><b>*</b> Click on search by Dropdown.</div>",
//						"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//								+ "<b>*</b>  Click on search by Dropdown.</div>",
//						"Search by Dropdown");
//
//				highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//				click4(ddAppTopRec,
//						"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//						"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//						"Top 250 Records");
//
//				click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//				click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//						CommonStrings.TotalRecordCountButton_AC.getValue(),
//						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//				click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//				click4(ddSearchBy,
//						"<div><b>*</b> List of Available menus should be displayed.</div>"
//								+ " <div><b>*</b> Click on search by Dropdown.</div>",
//						"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//								+ "<b>*</b>  Click on search by Dropdown.</div>",
//						"Search by Dropdown");
//
//				highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//				click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//						"</div><b>*</b> Code caption text box is displayed.</div>",
//
//						"CodeCaption");
//
//				sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//						testdata.get("invaliddata"),
//						"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//								+ "Records should be displayed based on the search criteria.</div>",
//						"Code caption.</div>", "Codecaption textbox");
//
//				click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//				click4(ddSearchBy,
//						"<div><b>*</b> List of Available menus should be displayed.</div>"
//								+ " <div><b>*</b> Click on search by Dropdown.</div>",
//						"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//								+ "<b>*</b>  Click on search by Dropdown.</div>",
//						"Search by Dropdown");
//
//				highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//				click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//						"</div><b>*</b> Code caption text box is displayed.</div>",
//
//						"CodeCaption");
//
//				//String codeCaptiondropdown = Register_Eform_320V.codeCaptionDropDown;
//
//				sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//						Register_Eform_320V.codeCaptionDropDown,
//						"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//								+ "Records should be displayed based on the search criteria.</div>",
//						"Code caption.</div>", "Codecaption textbox");
//
//				click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//						CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//						"Search this page icon");
//				sendKeys(txtBxSearchThisPage,
//						"<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
//						testdata.get("invaliddata"),
//						"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
//						"TaskName.</div>", "Search this page textbox");
//				sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
//						Register_Eform_320V.codeCaptionDropDown,
//						"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//						"Uniquecode.</div>", "Search this page textbox");
//				click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//						CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//						"Search this page icon");
//
//				highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//				click2(slectingCodecaption, "Click on codecaption.",
//						"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//						"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//						"Eform Audit Trails");
//
//				TimeUtil.leastShortWait();
//				driver.switchTo().frame(0);
//
//				highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, lblRegValue, "lblRegValue", test);
//				TimeUtil.mediumWait();
//				highLightEle(driver, eformTitleAud, "eform title", test);
//				TimeUtil.mediumWait();
//				
//				highLightEle(driver,codeCaptionAudit, "code caption", test);
//				TimeUtil.mediumWait();
//				
//				verifyExactCaption(codeCaptionAudit,testdata.get("codeCaptiondrop") + s1, "code caption");
//				TimeUtil.mediumWait();
//				highLightEle(driver, descrptionaptionAudit, "Description caption", test);
//				TimeUtil.mediumWait();
//					verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s1, "Description caption");
//					  TimeUtil.mediumWait();
//				highLightEle(driver, eformTypeAudit, "eform type", test);
//				TimeUtil.mediumWait();
////					verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
////					  TimeUtil.mediumWait();
//
//				highLightEle(driver, eformTableAudit, "eform Table", test);
//				TimeUtil.mediumWait();
////					verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
////					  TimeUtil.mediumWait();
//				highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
//				TimeUtil.mediumWait();
//				verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
//				TimeUtil.mediumWait();
//
//				highLightEle(driver, columnFieldAudit, "Column field", test);
//				TimeUtil.mediumWait();
//
////					verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
////					  TimeUtil.mediumWait();
//
//				highLightEle(driver, fileattAudit, "file attach", test);
//				TimeUtil.mediumWait();
//                
//				//verifyExactCaption(fileattAudit,CommonStrings.DropDownList, "dropdown");
//				
//				verifyExactCaption(fileattAudit,CommonStrings.DropDownList.getValue(), "dropdown");
//				
//				TimeUtil.mediumWait();
//
//				highLightEle(driver, workflowTypeAudit, "workflowtype", test);
//				TimeUtil.mediumWait();
//
//				verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");
//
//				TimeUtil.mediumWait();
//				scrollToViewElement(lblFinalStatusRe_initiate);
//
//				highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//				highLightEle(driver, lblEvents, "lblEvents", test);
//
//				highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//				highLightEle(driver, initiated, initiated.getText(), test);
//
//				verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//				highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//				verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
//				highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//				verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//				highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//				verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//				highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//				verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//				
//			
//
//				click4(closeButton,
//						"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//								+ " <div><b>*</b>Eform Audit Trails.</div>",
//						"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>"
//								+ "<b>*</b>Eform Audit Trails.</div>",
//						"Eform Audit Trails");
//
//				switchToDefaultContent(driver);
//				
//				// eform checkbox
//				click2(docsiQIcon, "Click on docs-iq Icon.",
//						"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//								+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//						"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
//
//				highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//				click4(eformManagerMenu,
//						"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
//						"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
//						"Eform Manager Menu");
//
//				highLightEle(driver, initiateMenu, "Initiate", test);
//				click4(initiateMenu,
//						"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
//						"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
//						"Initiate menu");
//
//				highLightEle(driver, eformMenu, "Eform menu", test);
//
//				click4(eformMenu,
//
//						"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",
//
//						"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");
//
//				switchToBodyFrame(driver);
//				highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
//				TimeUtil.mediumWait();
//
//				click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
//						"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");
//
//				if (clientSearch_txtBox_Ef.isDisplayed()) {
//					sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//							testdata.get("invaliddata"),
//							"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//							"Eform Table");
//					sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//							"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//							"Eform Table", "Eform Table");
//				} else {
//					click2(clientSearchBtn_Ef, "Click on Search This Page icon.",
//							CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//							"Search This Page icon");
//					sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//							testdata.get("invaliddata"),
//							"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//							"Eform Table");
//					sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//							"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//							"Eform Table", "Eform Table");
//					click2(advanceSearchBtn_Ef, "Click on Advance Search icon.",
//							CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//							"Advance Seach icon");
//					click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
//							CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//							"Advance Seach icon");
//					click4(searchByDropDown_Ef,
//							"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//							"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//							"Search By Dropdown");
//
//					click4(uniqueCode_Option, "Enter valid data into  unique code",
//							"Enter valid data into  unique code", "Unique Code option");
//
//					sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
//							"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//					click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//							"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//					click4(searchByDropDown_Ef,
//							"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//							"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//							"Search By Dropdown");
//
//					click4(uniqueCode_Option, "Enter valid data into  unique code",
//							"Enter valid data into  unique code", "Unique Code option");
//				//	 String eformtablecode2 = Eform_Table_Efrom_WorkAllocation.EformTableuniquecode2;
//					 
//
//				sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",Eform_Table_Efrom_WorkAllocation.EformTableuniquecode2,
//								"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//////				
////				sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "Uniquerc12124",
////						"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
////	
//				
//				
//				
////					sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "Uniquer63109",
////							"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//
//					click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//							"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//					/*
//					 * click4(searchByDropDown_Ef,
//					 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//					 * ,
//					 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//					 * , "Search By Dropdown"); click4(description_Option,
//					 * "Enter valid data into  Description", "Enter valid data into  Description",
//					 * "Description option"); sendKeys(findTextbox_Ef,
//					 * "Enter valid data into the find textbox.",testdata.get( "invaliddata"),
//					 * "Entered data should be displayed in the find textbox.", "Unique Code",
//					 * "Unique Code"); click4(applyButton_Ef,
//					 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//					 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//					 * "Apply button");
//					 * 
//					 * click4(searchByDropDown_Ef,
//					 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//					 * ,
//					 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//					 * , "Search By Dropdown"); click4(description_Option,
//					 * "Enter valid data into  Description", "Enter valid data into  Description",
//					 * "Description option");
//					 * 
//					 * sendKeys(findTextbox_Ef,
//					 * "Enter valid data into the find textbox.",eformtablecode,
//					 * "Entered data should be displayed in the find textbox.", "Unique Code",
//					 * "Unique Code"); click4(applyButton_Ef,
//					 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//					 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//					 * "Apply button");
//					 */
//					click2(radioButton_Ef, "Click on radio button.",
//							"<div><b>*</b> Radio button should be clicked."
//									+ "<div><b>*</b> Add button should be enabled.</div>",
//							"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//					click2(addButton_Ef, "Click on Add button.",
//							"<div><b>*</b> Add button should be clicked."
//									+ "<div><b>*</b> Eform Table should be selected.</div>"
//									+ "<div><b>*</b>  List should be closed.</div>",
//							"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
//									+ "<div><b>*</b> Eform table List should be closed.</div>",
//							"Add button");
//
//					sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.",
//							testdata.get("codeCaptioncheckbox") + s2,
//							"Entered data should be displayed in the Code Caption textbox.", "Code Caption",
//							"Code Caption");
//                      String eformtitlecheckbox = testdata.get("eformtitlecheckbox") + s2;
//					sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",
//							eformtitlecheckbox,
//							"Entered data should be displayed in the Eform Title textbox.", "Eform Title",
//							"Eform Title");
//					sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
//							testdata.get("DescrptionCaption") + s2,
//							"Entered data should be displayed in the Description Caption textbox.",
//							"Description Caption", "Description Caption");
//
////					highlightElement(driver, eformType_Value);
////
////					highlightElement(driver, eformTable_Value);
//					
//					click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
//							"<div><b>*</b> Workflow List window is displayed.",
//							"Review/Approval Workflow Add Item button");
//					TimeUtil.shortWait();
//					// need to write
//					if (clientSearchTextbox.isDisplayed()) {
//
//						sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//								testdata.get("ReviewApproval"),
//								"Entered data should be displayed in the 'Search This Page' search textbox.",
//								"Review Approval", "Review Approval");
//
//					} else {
//						click2(clientSearch_RAW, "Click on 'Search This Page' icon.",
//								CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//								"Search This Page icon");
//						sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//								testdata.get("ReviewApprovaltitle"),
//								"Entered data should be displayed in the 'Search This Page' search textbox.", "title",
//								"titel");
//					}
//
//					click2(advancedSearch_RAW, "Click on Advance Search icon.",
//							CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//							"Advance Search icon");
//					click2(advancedSearch_RAW, "Again click on Advance Search icon.",
//							CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
//							"Advance Search icon");
//
//					click4(searchByDropDown_RAW,
//							"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//							"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//							"Search By Dropdown");
//
//					click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code",
//							"Unique Code Option");
//
//					sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
//							"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//					click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//							"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//					click4(searchByDropDown_RAW,
//							"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//							"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//							"Search By Dropdown");
//
//					click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");
//
//					sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.",
//							testdata.get("ReviewApprovaltitle"),
//							"Entered data should be displayed in the Find textbox.", "title", "title");
//					click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//							"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//
//					click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
//							"<div><b>*</b> Click on work flow List should displayed.", "Apply button");
//
//					TimeUtil.mediumWait();
//
//					highLightEle(driver, workflowDetails, "eformTable_heading", test);
//					TimeUtil.mediumWait();
//
//					highLightEle(driver, noOfReviews, "eformTable_heading", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, noOfApprovals, "eformTable_heading", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, apprList, "eformTable_heading", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, approvalGroupList, "eformTable_heading", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, workflowListUser7, "Username", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, workflowListUser1, "Username", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, workflowListUser2, "Username", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, workflowListUser3, "Username", test);
//					TimeUtil.mediumWait();
//					// highLightEle(driver, workflowListUser4, "Username", test);
////						TimeUtil.mediumWait();
////						highLightEle(driver, workflowListUser5, "Username", test);
////						TimeUtil.mediumWait();
////						highLightEle(driver, workflowListUser6, "Username", test);
////						TimeUtil.mediumWait();
//
//					click2(closeButtonCancel, "Click on close button.",
//							"<div><b>*</b> Work flow List Screen Displayed."
//									+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
//							"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>",
//							"close button");
//
//					click2(radioButton_RAW, "Click on radio button.",
//							"<div><b>*</b> Radio button should be clicked."
//									+ "<div><b>*</b> Add button should be enabled.</div>",
//							"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//					click2(addButton_RAW, "Click on Add button.",
//							"<div><b>*</b> Add button should be clicked."
//									+ "<div><b>*</b> WorkFlow should be selected.</div>"
//									+ "<div><b>*</b> Workflow List window should be closed.</div>"
//									+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
//							"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
//									+ "<div><b>*</b> Workflow List window should be closed.</div>"
//									+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
//							"Add button");
//					highlightElement(driver, columnCaption_Value);
//					highlightElement(driver, columnField_Value);
//					highlightElement(driver, controlType_Value);
//					SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
//					click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
//							"<div><b>*</b> Textbox along with available options are displayed.",
//							"'Workflow Type' select dropdown");
//
//					sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
//							"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
//					click4(initiatorOption_WorkFlowType,
//							"<div><b>*</b> The selected option should be displayed against Workflow Type.",
//							"<div><b>*</b> The selected option is displayed against Workflow Type.",
//							"Initiator option");
//
//					click2(viewExistingBtn, "Click on View Existing Button.",
//							"<div><b>*</b> View Existing Button should be clicked.</div>"
//									+ "<div><b>*</b> E-Form window should be displayed.</div>",
//							"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
//							"View Existing Button");
//					TimeUtil.mediumWait();
//					driver.switchTo().frame(0);
//					TimeUtil.mediumWait();
//					TimeUtil.mediumWait();
////		             highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
//					highLightEle(driver, clientSearch_button, "eformTable_heading", test);
//					if (clientSearch_TextBox.isDisplayed()) {
//						sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//								testdata.get("invaliddata"),
//								"Entered data should be displayed in the 'Search This Page' search textbox.",
//								"Unique Code", "Unique Code");
//						sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//								"check_CFT_001",
//								"Entered data should be displayed in the 'Search This Page' search textbox.",
//								"Unique Code", "Unique Code");
//					} else {
//
//						click2(clientSearch_button, "Click on Search This Page icon.",
//								CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//								"Search This Page icon");
//						sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//								testdata.get("invaliddata"),
//								"Entered data should be displayed in the 'Search This Page' search textbox.",
//								"Unique Code", "Unique Code");
//						sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//								"check_CFT_001",
//								"Entered data should be displayed in the 'Search This Page' search textbox.",
//								"Unique Code", "Unique Code");
//					}
//					highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//					highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//					highLightEle(driver, crossButton, "eformTable_heading", test);
//					highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//					highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//					highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//					highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//					highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//					highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//					click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//							"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//									+ "Top 250 Records,  Code Caption , Description Caption and "
//									+ "Initiated Between should be displayed.</div>",
//							"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//									+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//							"Search By Dropdown");
//					click2(dd_Top250Records, "Click on Top 250 Recors option.",
//							CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
//							"Top 250 Records option");
//					click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//							CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//					click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//							CommonStrings.TotalRecordCountButton_AC.getValue(),
//							CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//					highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//					click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//							CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//							CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//					click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//							"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//									+ "Top 250 Records,  Code Caption , Description Caption and "
//									+ "Initiated Between should be displayed.</div>",
//							"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//									+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//							"Search By Dropdown");
//					click2(dd_Uniquecode, "Click on Code Caption option.",
//							"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//							"Code Caption option and textbox is displayed.", "Code Caption option");
//					sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//							"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//					highLightEle(driver, apply_button, "btnApplyApp", test);
//					click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//							CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//					click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//							CommonStrings.TotalRecordCountButton_AC.getValue(),
//							CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//					highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//					click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//							CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//							CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//					click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//							"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//									+ "Top 250 Records,  Code Caption , Description Caption and "
//									+ "Initiated Between should be displayed.</div>",
//							"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//									+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//							"Search By Dropdown");
//					click2(dd_DocumentDescription, "Click on Description Caption option.",
//							"<div><b>*</b> Description Caption option should be clicked "
//									+ "<div><b>*</b> Like textbox should be displayed.",
//							"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
//							"Description Caption option");
//					sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
////											testData.get("uniqueCode1"),
//							"Entered data should be displayed in the Like textbox.", "Description Caption",
//							"Description Caption");
//					highLightEle(driver, apply_button, "btnApplyApp", test);
//					click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//							CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//					click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//							CommonStrings.TotalRecordCountButton_AC.getValue(),
//							CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//					highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//					click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//							CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//							CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//					click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//							"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//									+ "Top 250 Records,  Code Caption , Description Caption and "
//									+ "Initiated Between should be displayed.</div>",
//							"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//									+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//							"Search By Dropdown");
//
//					click2(dd_InitiatedBetween, "Click on Initiated Between option.",
//							CommonStrings.InitiatedBtw_AC.getValue(),
//							"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//							"Initiated Between option");
//					click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//							"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//					selectDateInitiatedBtwn(btnApplyCal);
//					click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//							CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//					click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//							CommonStrings.TotalRecordCountButton_AC.getValue(),
//							CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
//					highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//					click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//							CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//							CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//					click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//							"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//									+ "Top 250 Records,  Code Caption , Description Caption and "
//									+ "Initiated Between should be displayed.</div>",
//							"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//									+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//							"Search By Dropdown");
//					click2(dd_Uniquecode, "Click on Code Caption option.",
//							"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//							"Code Caption option and textbox is displayed.", "Code Caption option");
//					sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
////											testData.get("uniqueCode1"),
//							"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
//					click2(clientSearch_button, "Click on Search This Page icon.",
//							CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//							"Search This Page icon");
//					sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//							testdata.get("invaliddata"),
//							"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//							"Unique Code");
//					highLightEle(driver, apply_button, "btnApplyApp", test);
//					click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//							CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//					click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//							CommonStrings.TotalRecordCountButton_AC.getValue(),
//							CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//					highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//					click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//							CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//							CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//					click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//							"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//									+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
//							"Record which is displayed based on search criteria."
//									+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
//							"Record appeared based on search criteria");
//
//					TimeUtil.mediumWait();
//					highLightEle(driver, eformTitleValue, "eformTitleValue", test);
//					TimeUtil.mediumWait();
//					// highLightEle(driver, codeCaption, "codeCaption", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, descriptionCaption, "descriptionCaption", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, eformType, "eformType.", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, eformtableValue, "eformtableValue", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, reviewApproval, "reviewApproval", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, bodyCountValue, "bodyCountValue", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, columnCaption, "columnCaption", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, columnField, "columnField", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, workflowtype, " workflowtype", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, fieldInformation, "fieldInformation", test);
//					TimeUtil.mediumWait();
//
//					click4(cross_Button_View_Existing,
//							"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
//									+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
//							"<div><b>*</b> E-Form-Particulars window is closed.</div>"
//									+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
//							"Cross icon");
//
//					switchToDefaultContent(driver);
//					switchToBodyFrame(driver);
//					click2(submit_Btn, "Click on submit button.",
//							"<div><b>*</b> Submit button should be clicked.</div>"
//									+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//							"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//
//					esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//							"<div><b>*</b>  EformInitiated "
//									+ "Eform:{Unique Code} should be displayed as confirmation message",
//							"<div><b>*</b> Eform Registration initated "
//									+ "Eform:{Unique Code} is displayed as confirmation message");
//					TimeUtil.longwait();
//
//					highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//					highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//					saveUniqueCode(driver, Confirmationtext);
//					codeCaptionCheckbox = ActionEngine.uniqueCode;
//					System.out.println("main Document value data=" + codeCaptionCheckbox);
//					setMainDocUniqueCode(InitiateCOdecaption = codeCaptionCheckbox);
//					System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
//					highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);
//
//					highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
//
//					highLightEle(driver, btnDonePopUp, "Done button", test);
//
//					TimeUtil.mediumWait();
//
//					click2(btnDonePopUp, "Click on Done button.",
//							"<div><b>*</b> Done button should be clicked.</div>"
//									+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
//							"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>",
//							"Done button");
//
//					// Eform audit trails
//
//					TimeUtil.mediumWait();
//					switchToDefaultContent(driver);
//
//					click2(docsiQIcon, "Click on docs-iq Icon.",
//							"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//									+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//							"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>",
//							"docs-iq Icon");
//
//					highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//					click4(eformManagerMenu,
//							"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//							"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//							"Initiate menu");
//
//					highLightEle(driver, auditTrailsMenu, "Initiate", test);
//					click4(auditTrailsMenu,
//							"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
//							"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
//							"Initiate menu");
//
//					highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);
//
//					click4(eformMenuAudiTrails,
//
//							"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",
//
//							"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>",
//							" eform Menu AudiTrails menu");
//
//					switchToBodyFrame(driver);
//
//					highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);
//
//					click2(btnAdvancedSearch, "Click on Advanced search icon.",
//							CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//							"Advanced Search button");
//
//					click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//							CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//							"Advanced Search button");
//
//					highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//					click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//							CommonStrings.TotalRecordCountButton_AC.getValue(),
//							CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//					highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//					highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//					click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//							CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//							CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//					highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//					highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//					highLightEle(driver, labelpageNo, "PageNo.", test);
//					highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//					highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//					highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//					click4(ddSearchBy,
//							"<div><b>*</b> List of Available menus should be displayed.</div>"
//									+ " <div><b>*</b> Click on search by Dropdown.</div>",
//							"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//									+ "<b>*</b>  Click on search by Dropdown.</div>",
//							"Search by Dropdown");
//
//					highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//					click4(ddAppTopRec,
//							"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//							"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//							"Top 250 Records");
//
//					click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//							CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//					click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//							CommonStrings.TotalRecordCountButton_AC.getValue(),
//							CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//					click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//							CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//							CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//					click4(ddSearchBy,
//							"<div><b>*</b> List of Available menus should be displayed.</div>"
//									+ " <div><b>*</b> Click on search by Dropdown.</div>",
//							"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//									+ "<b>*</b>  Click on search by Dropdown.</div>",
//							"Search by Dropdown");
//
//					highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//					click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//							"</div><b>*</b> Code caption text box is displayed.</div>",
//
//							"CodeCaption");
//
//					sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//							testdata.get("invaliddata"),
//							"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//									+ "Records should be displayed based on the search criteria.</div>",
//							"Code caption.</div>", "Codecaption textbox");
//
//					click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//							CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//					click4(ddSearchBy,
//							"<div><b>*</b> List of Available menus should be displayed.</div>"
//									+ " <div><b>*</b> Click on search by Dropdown.</div>",
//							"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//									+ "<b>*</b>  Click on search by Dropdown.</div>",
//							"Search by Dropdown");
//
//					highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//					click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//							"</div><b>*</b> Code caption text box is displayed.</div>",
//
//							"CodeCaption");
//
//					//String codeCaptioncheckbox = Register_Eform_320V.codeCaptionCheckbox;
//
//					sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//							Register_Eform_320V.codeCaptionCheckbox,
//							"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//									+ "Records should be displayed based on the search criteria.</div>",
//							"Code caption.</div>", "Codecaption textbox");
//
//					click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//							CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//					click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//							CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//							"Search this page icon");
//					sendKeys(txtBxSearchThisPage,
//							"<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
//							testdata.get("invaliddata"),
//							"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
//							"TaskName.</div>", "Search this page textbox");
//					sendKeys(txtBxSearchThisPage,
//							"<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",Register_Eform_320V.codeCaptionCheckbox,
//							"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//							"Uniquecode.</div>", "Search this page textbox");
//					click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//							CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//							"Search this page icon");
//
//					highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//					click2(slectingCodecaption, "Click on codecaption.",
//							"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//							"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//							"Eform Audit Trails");
//
//					TimeUtil.leastShortWait();
//					driver.switchTo().frame(0);
//
//					highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, lblRegValue, "lblRegValue", test);
//					TimeUtil.mediumWait();
//					highLightEle(driver, eformTitleAud, "eform title", test);
//					TimeUtil.mediumWait();
//                    
//                                           
//					verifyExactCaption(eformTitleAud, testdata.get("eformtitlecheckbox") + s2, "eform title");
//					TimeUtil.mediumWait();
//					highLightEle(driver, codeCaptionAudit, "code caption", test);
//					TimeUtil.mediumWait();
//					verifyExactCaption(codeCaptionAudit, testdata.get("codeCaptioncheckbox") + s2, "code caption");
//					TimeUtil.mediumWait();
//					highLightEle(driver, descrptionaptionAudit, "Description caption", test);
//					TimeUtil.mediumWait();
////						verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s, "Description caption");
////						  TimeUtil.mediumWait();
//					highLightEle(driver, eformTypeAudit, "eform type", test);
//					TimeUtil.mediumWait();
////						verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
////						  TimeUtil.mediumWait();
//
//					highLightEle(driver, eformTableAudit, "eform Table", test);
//					TimeUtil.mediumWait();
////						verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
////						  TimeUtil.mediumWait();
//					highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
//					TimeUtil.mediumWait();
//					verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
//					TimeUtil.mediumWait();
//
//					highLightEle(driver, columnFieldAudit, "Column field", test);
//					TimeUtil.mediumWait();
//
////						verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
////						  TimeUtil.mediumWait();
//                     
//             
//					highLightEle(driver, fileattAudit, "file attach", test);
//					TimeUtil.mediumWait();
//                      
//					verifyExactCaption(fileattAudit,CommonStrings.CheckBox_List.getValue(), "dropdown");
//    				TimeUtil.mediumWait();
//
//					highLightEle(driver, workflowTypeAudit, "workflowtype", test);
//					TimeUtil.mediumWait();
//
//					verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");
//
//					TimeUtil.mediumWait();
//					scrollToViewElement(lblFinalStatusRe_initiate);
//
//					highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//					highLightEle(driver, lblEvents, "lblEvents", test);
//
//					highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//					highLightEle(driver, initiated, initiated.getText(), test);
//
//					verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//					highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//					verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
//					highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//					verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//					highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//					verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//					highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//					verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//					
//					
//
//					click4(closeButton,
//							"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//									+ " <div><b>*</b>Eform Audit Trails.</div>",
//							"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>"
//									+ "<b>*</b>Eform Audit Trails.</div>",
//							"Eform Audit Trails");
//
//					switchToDefaultContent(driver);
//
//					// eform radio button
//					click2(docsiQIcon, "Click on docs-iq Icon.",
//							"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//									+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//							"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
//
//					highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//					click4(eformManagerMenu,
//							"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
//							"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
//							"Eform Manager Menu");
//
//					highLightEle(driver, initiateMenu, "Initiate", test);
//					click4(initiateMenu,
//							"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
//							"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
//							"Initiate menu");
//
//					highLightEle(driver, eformMenu, "Eform menu", test);
//
//					click4(eformMenu,
//
//							"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",
//
//							"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");
//
//					switchToBodyFrame(driver);
//					highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
//					TimeUtil.mediumWait();
//
//					click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
//							"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");
//
//					if (clientSearch_txtBox_Ef.isDisplayed()) {
//						sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//								testdata.get("invaliddata"),
//								"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//								"Eform Table");
//						sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//								"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//								"Eform Table", "Eform Table");
//					} else {
//						click2(clientSearchBtn_Ef, "Click on Search This Page icon.",
//								CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//								"Search This Page icon");
//						sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//								testdata.get("invaliddata"),
//								"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//								"Eform Table");
//						sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//								"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//								"Eform Table", "Eform Table");
//						click2(advanceSearchBtn_Ef, "Click on Advance Search icon.",
//								CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//								"Advance Seach icon");
//						click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
//								CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//								"Advance Seach icon");
//						click4(searchByDropDown_Ef,
//								"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//								"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//								"Search By Dropdown");
//
//						click4(uniqueCode_Option, "Enter valid data into  unique code",
//								"Enter valid data into  unique code", "Unique Code option");
//
//						sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
//								"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//						click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//								"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//						click4(searchByDropDown_Ef,
//								"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//								"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//								"Search By Dropdown");
//
//						click4(uniqueCode_Option, "Enter valid data into  unique code",
//								"Enter valid data into  unique code", "Unique Code option");
//						
//						// String eformtablecode3 = Eform_Table_Efrom_WorkAllocation.EformTableuniquecode3;
//
//						sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",Eform_Table_Efrom_WorkAllocation.EformTableuniquecode3,
//							"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//////  						
////  						sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "Uniquer12124",
////								"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
////  					
////  						
////  						
////						
////						sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "Uniquer63109",
////								"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
////
//						click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//								"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//						/*
//						 * click4(searchByDropDown_Ef,
//						 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//						 * ,
//						 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//						 * , "Search By Dropdown"); click4(description_Option,
//						 * "Enter valid data into  Description", "Enter valid data into  Description",
//						 * "Description option"); sendKeys(findTextbox_Ef,
//						 * "Enter valid data into the find textbox.",testdata.get( "invaliddata"),
//						 * "Entered data should be displayed in the find textbox.", "Unique Code",
//						 * "Unique Code"); click4(applyButton_Ef,
//						 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//						 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//						 * "Apply button");
//						 * 
//						 * click4(searchByDropDown_Ef,
//						 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//						 * ,
//						 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//						 * , "Search By Dropdown"); click4(description_Option,
//						 * "Enter valid data into  Description", "Enter valid data into  Description",
//						 * "Description option");
//						 * 
//						 * sendKeys(findTextbox_Ef,
//						 * "Enter valid data into the find textbox.",eformtablecode,
//						 * "Entered data should be displayed in the find textbox.", "Unique Code",
//						 * "Unique Code"); click4(applyButton_Ef,
//						 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//						 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//						 * "Apply button");
//						 */
//						click2(radioButton_Ef, "Click on radio button.",
//								"<div><b>*</b> Radio button should be clicked."
//										+ "<div><b>*</b> Add button should be enabled.</div>",
//								"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//						click2(addButton_Ef, "Click on Add button.",
//								"<div><b>*</b> Add button should be clicked."
//										+ "<div><b>*</b> Eform Table should be selected.</div>"
//										+ "<div><b>*</b>  List should be closed.</div>",
//								"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
//										+ "<div><b>*</b> Eform table List should be closed.</div>",
//								"Add button");
//                          
//						sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.",
//								testdata.get("codeCaptionradiobutton") + s3,
//								"Entered data should be displayed in the Code Caption textbox.", "Code Caption",
//								"Code Caption");
//                        String codeCaptionradiobutton = testdata.get("codeCaptionradiobutton") + s3;
//						sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",
//								codeCaptionradiobutton,
//								"Entered data should be displayed in the Eform Title textbox.", "Eform Title",
//								"Eform Title");
//						sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
//								testdata.get("DescrptionCaption") + s3,
//								"Entered data should be displayed in the Description Caption textbox.",
//								"Description Caption", "Description Caption");
//
////						highlightElement(driver, eformType_Value);
////
////						highlightElement(driver, eformTable_Value);
//						
//						click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
//								"<div><b>*</b> Workflow List window is displayed.",
//								"Review/Approval Workflow Add Item button");
//						TimeUtil.shortWait();
//						// need to write
//						if (clientSearchTextbox.isDisplayed()) {
//
//							sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//									testdata.get("ReviewApproval"),
//									"Entered data should be displayed in the 'Search This Page' search textbox.",
//									"Review Approval", "Review Approval");
//
//						} else {
//							click2(clientSearch_RAW, "Click on 'Search This Page' icon.",
//									CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//									"Search This Page icon");
//							sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//									testdata.get("ReviewApprovaltitle"),
//									"Entered data should be displayed in the 'Search This Page' search textbox.", "title",
//									"titel");
//						}
//
//						click2(advancedSearch_RAW, "Click on Advance Search icon.",
//								CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//								"Advance Search icon");
//						click2(advancedSearch_RAW, "Again click on Advance Search icon.",
//								CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
//								"Advance Search icon");
//
//						click4(searchByDropDown_RAW,
//								"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//								"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//								"Search By Dropdown");
//
//						click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code",
//								"Unique Code Option");
//
//						sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
//								"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//						click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//								"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//						click4(searchByDropDown_RAW,
//								"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//								"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//								"Search By Dropdown");
//
//						click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");
//
//						sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.",
//								testdata.get("ReviewApprovaltitle"),
//								"Entered data should be displayed in the Find textbox.", "title", "title");
//						click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//								"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//
//						click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
//								"<div><b>*</b> Click on work flow List should displayed.", "Apply button");
//
//						TimeUtil.mediumWait();
//
//						highLightEle(driver, workflowDetails, "eformTable_heading", test);
//						TimeUtil.mediumWait();
//
//						highLightEle(driver, noOfReviews, "eformTable_heading", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, noOfApprovals, "eformTable_heading", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, apprList, "eformTable_heading", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, approvalGroupList, "eformTable_heading", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, workflowListUser7, "Username", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, workflowListUser1, "Username", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, workflowListUser2, "Username", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, workflowListUser3, "Username", test);
//						TimeUtil.mediumWait();
//						// highLightEle(driver, workflowListUser4, "Username", test);
////							TimeUtil.mediumWait();
////							highLightEle(driver, workflowListUser5, "Username", test);
////							TimeUtil.mediumWait();
////							highLightEle(driver, workflowListUser6, "Username", test);
////							TimeUtil.mediumWait();
//
//						click2(closeButtonCancel, "Click on close button.",
//								"<div><b>*</b> Work flow List Screen Displayed."
//										+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
//								"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>",
//								"close button");
//
//						click2(radioButton_RAW, "Click on radio button.",
//								"<div><b>*</b> Radio button should be clicked."
//										+ "<div><b>*</b> Add button should be enabled.</div>",
//								"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//						click2(addButton_RAW, "Click on Add button.",
//								"<div><b>*</b> Add button should be clicked."
//										+ "<div><b>*</b> WorkFlow should be selected.</div>"
//										+ "<div><b>*</b> Workflow List window should be closed.</div>"
//										+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
//								"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
//										+ "<div><b>*</b> Workflow List window should be closed.</div>"
//										+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
//								"Add button");
//						highlightElement(driver, columnCaption_Value);
//						highlightElement(driver, columnField_Value);
//						highlightElement(driver, controlType_Value);
//						SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
//						click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
//								"<div><b>*</b> Textbox along with available options are displayed.",
//								"'Workflow Type' select dropdown");
//
//						sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
//								"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
//						click4(initiatorOption_WorkFlowType,
//								"<div><b>*</b> The selected option should be displayed against Workflow Type.",
//								"<div><b>*</b> The selected option is displayed against Workflow Type.",
//								"Initiator option");
//
//						click2(viewExistingBtn, "Click on View Existing Button.",
//								"<div><b>*</b> View Existing Button should be clicked.</div>"
//										+ "<div><b>*</b> E-Form window should be displayed.</div>",
//								"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
//								"View Existing Button");
//						TimeUtil.mediumWait();
//						driver.switchTo().frame(0);
//						TimeUtil.mediumWait();
//						TimeUtil.mediumWait();
////										            highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
//						highLightEle(driver, clientSearch_button, "eformTable_heading", test);
//						if (clientSearch_TextBox.isDisplayed()) {
//							sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//									testdata.get("invaliddata"),
//									"Entered data should be displayed in the 'Search This Page' search textbox.",
//									"Unique Code", "Unique Code");
//							sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//									"check_CFT_001",
//									"Entered data should be displayed in the 'Search This Page' search textbox.",
//									"Unique Code", "Unique Code");
//						} else {
//
//							click2(clientSearch_button, "Click on Search This Page icon.",
//									CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//									"Search This Page icon");
//							sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//									testdata.get("invaliddata"),
//									"Entered data should be displayed in the 'Search This Page' search textbox.",
//									"Unique Code", "Unique Code");
//							sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//									"check_CFT_001",
//									"Entered data should be displayed in the 'Search This Page' search textbox.",
//									"Unique Code", "Unique Code");
//						}
//						highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//						highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//						highLightEle(driver, crossButton, "eformTable_heading", test);
//						highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//						highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//						highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//						highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//						highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//						highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//						click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//								"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//										+ "Top 250 Records,  Code Caption , Description Caption and "
//										+ "Initiated Between should be displayed.</div>",
//								"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//										+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//								"Search By Dropdown");
//						click2(dd_Top250Records, "Click on Top 250 Recors option.",
//								CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
//								"Top 250 Records option");
//						click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//								CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//						click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//								CommonStrings.TotalRecordCountButton_AC.getValue(),
//								CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//						highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//						click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//								CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//								CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//						click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//								"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//										+ "Top 250 Records,  Code Caption , Description Caption and "
//										+ "Initiated Between should be displayed.</div>",
//								"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//										+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//								"Search By Dropdown");
//						click2(dd_Uniquecode, "Click on Code Caption option.",
//								"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//								"Code Caption option and textbox is displayed.", "Code Caption option");
//						sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//								"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//						highLightEle(driver, apply_button, "btnApplyApp", test);
//						click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//								CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//						click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//								CommonStrings.TotalRecordCountButton_AC.getValue(),
//								CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//						highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//						click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//								CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//								CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//						click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//								"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//										+ "Top 250 Records,  Code Caption , Description Caption and "
//										+ "Initiated Between should be displayed.</div>",
//								"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//										+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//								"Search By Dropdown");
//						click2(dd_DocumentDescription, "Click on Description Caption option.",
//								"<div><b>*</b> Description Caption option should be clicked "
//										+ "<div><b>*</b> Like textbox should be displayed.",
//								"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
//								"Description Caption option");
//						sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
////												testData.get("uniqueCode1"),
//								"Entered data should be displayed in the Like textbox.", "Description Caption",
//								"Description Caption");
//						highLightEle(driver, apply_button, "btnApplyApp", test);
//						click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//								CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//						click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//								CommonStrings.TotalRecordCountButton_AC.getValue(),
//								CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//						highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//						click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//								CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//								CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//						click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//								"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//										+ "Top 250 Records,  Code Caption , Description Caption and "
//										+ "Initiated Between should be displayed.</div>",
//								"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//										+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//								"Search By Dropdown");
//
//						click2(dd_InitiatedBetween, "Click on Initiated Between option.",
//								CommonStrings.InitiatedBtw_AC.getValue(),
//								"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//								"Initiated Between option");
//						click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//								"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//						selectDateInitiatedBtwn(btnApplyCal);
//						click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//								CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//						click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//								CommonStrings.TotalRecordCountButton_AC.getValue(),
//								CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
//						highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//						click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//								CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//								CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//						click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//								"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//										+ "Top 250 Records,  Code Caption , Description Caption and "
//										+ "Initiated Between should be displayed.</div>",
//								"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//										+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//								"Search By Dropdown");
//						click2(dd_Uniquecode, "Click on Code Caption option.",
//								"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//								"Code Caption option and textbox is displayed.", "Code Caption option");
//						sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
////												testData.get("uniqueCode1"),
//								"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
//						click2(clientSearch_button, "Click on Search This Page icon.",
//								CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//								"Search This Page icon");
//						sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//								testdata.get("invaliddata"),
//								"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//								"Unique Code");
//						highLightEle(driver, apply_button, "btnApplyApp", test);
//						click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//								CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//						click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//								CommonStrings.TotalRecordCountButton_AC.getValue(),
//								CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//						highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//						click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//								CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//								CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//						click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//								"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//										+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
//								"Record which is displayed based on search criteria."
//										+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
//								"Record appeared based on search criteria");
//
//						TimeUtil.mediumWait();
//						highLightEle(driver, eformTitleValue, "eformTitleValue", test);
//						TimeUtil.mediumWait();
//						// highLightEle(driver, codeCaption, "codeCaption", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, descriptionCaption, "descriptionCaption", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, eformType, "eformType.", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, eformtableValue, "eformtableValue", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, reviewApproval, "reviewApproval", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, bodyCountValue, "bodyCountValue", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, columnCaption, "columnCaption", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, columnField, "columnField", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, workflowtype, " workflowtype", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, fieldInformation, "fieldInformation", test);
//						TimeUtil.mediumWait();
//
//						click4(cross_Button_View_Existing,
//								"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
//										+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
//								"<div><b>*</b> E-Form-Particulars window is closed.</div>"
//										+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
//								"Cross icon");
//
//						switchToDefaultContent(driver);
//						switchToBodyFrame(driver);
//						click2(submit_Btn, "Click on submit button.",
//								"<div><b>*</b> Submit button should be clicked.</div>"
//										+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//								"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//
//						esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//								"<div><b>*</b>  EformInitiated "
//										+ "Eform:{Unique Code} should be displayed as confirmation message",
//								"<div><b>*</b> Eform Registration initated "
//										+ "Eform:{Unique Code} is displayed as confirmation message");
//						TimeUtil.longwait();
//
//						highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//						highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//						saveUniqueCode(driver, Confirmationtext);
//						codeCaptionRadioButton = ActionEngine.uniqueCode;
//						System.out.println("main Document value data=" + codeCaptionRadioButton);
//						setMainDocUniqueCode(InitiateCOdecaption = codeCaptionCheckbox);
//						System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
//						highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);
//
//						highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
//
//						highLightEle(driver, btnDonePopUp, "Done button", test);
//
//						TimeUtil.mediumWait();
//
//						click2(btnDonePopUp, "Click on Done button.",
//								"<div><b>*</b> Done button should be clicked.</div>"
//										+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
//								"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>",
//								"Done button");
//
//						// Eform audit trails
//
//						TimeUtil.mediumWait();
//						switchToDefaultContent(driver);
//
//						click2(docsiQIcon, "Click on docs-iq Icon.",
//								"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//										+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//								"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>",
//								"docs-iq Icon");
//
//						highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//						click4(eformManagerMenu,
//								"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//								"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//								"Initiate menu");
//
//						highLightEle(driver, auditTrailsMenu, "Initiate", test);
//						click4(auditTrailsMenu,
//								"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
//								"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
//								"Initiate menu");
//
//						highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);
//
//						click4(eformMenuAudiTrails,
//
//								"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",
//
//								"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>",
//								" eform Menu AudiTrails menu");
//
//						switchToBodyFrame(driver);
//
//						highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);
//
//						click2(btnAdvancedSearch, "Click on Advanced search icon.",
//								CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//								"Advanced Search button");
//
//						click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//								CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//								"Advanced Search button");
//
//						highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//						click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//								CommonStrings.TotalRecordCountButton_AC.getValue(),
//								CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//						highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//						highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//						click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//								CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//								CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//						highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//						highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//						highLightEle(driver, labelpageNo, "PageNo.", test);
//						highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//						highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//						highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//						click4(ddSearchBy,
//								"<div><b>*</b> List of Available menus should be displayed.</div>"
//										+ " <div><b>*</b> Click on search by Dropdown.</div>",
//								"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//										+ "<b>*</b>  Click on search by Dropdown.</div>",
//								"Search by Dropdown");
//
//						highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//						click4(ddAppTopRec,
//								"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//								"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//								"Top 250 Records");
//
//						click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//								CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//						click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//								CommonStrings.TotalRecordCountButton_AC.getValue(),
//								CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//						click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//								CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//								CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//						click4(ddSearchBy,
//								"<div><b>*</b> List of Available menus should be displayed.</div>"
//										+ " <div><b>*</b> Click on search by Dropdown.</div>",
//								"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//										+ "<b>*</b>  Click on search by Dropdown.</div>",
//								"Search by Dropdown");
//
//						highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//						click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//								"</div><b>*</b> Code caption text box is displayed.</div>",
//
//								"CodeCaption");
//
//						sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//								testdata.get("invaliddata"),
//								"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//										+ "Records should be displayed based on the search criteria.</div>",
//								"Code caption.</div>", "Codecaption textbox");
//
//						click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//								CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//						click4(ddSearchBy,
//								"<div><b>*</b> List of Available menus should be displayed.</div>"
//										+ " <div><b>*</b> Click on search by Dropdown.</div>",
//								"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//										+ "<b>*</b>  Click on search by Dropdown.</div>",
//								"Search by Dropdown");
//
//						highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//						click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//								"</div><b>*</b> Code caption text box is displayed.</div>",
//
//								"CodeCaption");
//                      
//						//String codeCaptionradiobut = Register_Eform_320V.codeCaptionRadioButton;
//
//						sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//								 Register_Eform_320V.codeCaptionRadioButton,
//								"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//										+ "Records should be displayed based on the search criteria.</div>",
//								"Code caption.</div>", "Codecaption textbox");
//
//						click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//								CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//						click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//								CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//								"Search this page icon");
//						sendKeys(txtBxSearchThisPage,
//								"<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
//								testdata.get("invaliddata"),
//								"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
//								"TaskName.</div>", "Search this page textbox");
//						sendKeys(txtBxSearchThisPage,
//								"<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.", Register_Eform_320V.codeCaptionRadioButton,
//								"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//								"Uniquecode.</div>", "Search this page textbox");
//						click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//								CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//								"Search this page icon");
//
//						highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//						click2(slectingCodecaption, "Click on codecaption.",
//								"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//								"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//								"Eform Audit Trails");
//
//						TimeUtil.leastShortWait();
//						driver.switchTo().frame(0);
//
//						highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, lblRegValue, "lblRegValue", test);
//						TimeUtil.mediumWait();
//						highLightEle(driver, eformTitleAud, "eform title", test);
//						TimeUtil.mediumWait();
//
//						verifyExactCaption(eformTitleAud,testdata.get("codeCaptionradiobutton") + s3, "eform title");
//						TimeUtil.mediumWait();
//						highLightEle(driver, codeCaptionAudit, "code caption", test);
//						TimeUtil.mediumWait();
//						verifyExactCaption(codeCaptionAudit,testdata.get("codeCaptionradiobutton") + s3, "code caption");
//						TimeUtil.mediumWait();
//						highLightEle(driver, descrptionaptionAudit, "Description caption", test);
//						TimeUtil.mediumWait();
////							verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s, "Description caption");
////							  TimeUtil.mediumWait();
//						highLightEle(driver, eformTypeAudit, "eform type", test);
//						TimeUtil.mediumWait();
////							verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
////							  TimeUtil.mediumWait();
//
//						highLightEle(driver, eformTableAudit, "eform Table", test);
//						TimeUtil.mediumWait();
////							verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
////							  TimeUtil.mediumWait();
//						highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
//						TimeUtil.mediumWait();
//						verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
//						TimeUtil.mediumWait();
//
//						highLightEle(driver, columnFieldAudit, "Column field", test);
//						TimeUtil.mediumWait();
//
////							verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
////							  TimeUtil.mediumWait();
//
//						highLightEle(driver, fileattAudit,CommonStrings.Radio_Btn_List.getValue(), test);
//						TimeUtil.mediumWait();
//
//						verifyExactCaption(fileattAudit,CommonStrings.Radio_Btn_List.getValue(), "fileattach");
//						TimeUtil.mediumWait();
//
//						highLightEle(driver, workflowTypeAudit, "workflowtype", test);
//						TimeUtil.mediumWait();
//
//						verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");
//
//						TimeUtil.mediumWait();
//						scrollToViewElement(lblFinalStatusRe_initiate);
//
//						highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//						highLightEle(driver, lblEvents, "lblEvents", test);
//
//						highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//						highLightEle(driver, initiated, initiated.getText(), test);
//
//						verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//						highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//						verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
//						highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//						verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//						highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//						verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//						highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//						verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//						
//
//						click4(closeButton,
//								"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//										+ " <div><b>*</b>Eform Audit Trails.</div>",
//								"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>"
//										+ "<b>*</b>Eform Audit Trails.</div>",
//								"Eform Audit Trails");
//
//						switchToDefaultContent(driver);
//						// eform text textbox
//						click2(docsiQIcon, "Click on docs-iq Icon.",
//								"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//										+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//								"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
//
//						highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//						click4(eformManagerMenu,
//								"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
//								"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
//								"Eform Manager Menu");
//
//						highLightEle(driver, initiateMenu, "Initiate", test);
//						click4(initiateMenu,
//								"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
//								"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
//								"Initiate menu");
//
//						highLightEle(driver, eformMenu, "Eform menu", test);
//
//						click4(eformMenu,
//
//								"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",
//
//								"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");
//
//						switchToBodyFrame(driver);
//						highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
//						TimeUtil.mediumWait();
//
//						click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
//								"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");
//
//						if (clientSearch_txtBox_Ef.isDisplayed()) {
//							sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//									testdata.get("invaliddata"),
//									"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//									"Eform Table");
//							sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//									"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//									"Eform Table", "Eform Table");
//						} else {
//							click2(clientSearchBtn_Ef, "Click on Search This Page icon.",
//									CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//									"Search This Page icon");
//							sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//									testdata.get("invaliddata"),
//									"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//									"Eform Table");
//							sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//									"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//									"Eform Table", "Eform Table");
//							click2(advanceSearchBtn_Ef, "Click on Advance Search icon.",
//									CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//									"Advance Seach icon");
//							click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
//									CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//									"Advance Seach icon");
//							click4(searchByDropDown_Ef,
//									"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//									"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//									"Search By Dropdown");
//
//							click4(uniqueCode_Option, "Enter valid data into  unique code",
//									"Enter valid data into  unique code", "Unique Code option");
//
//							sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
//									"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//							click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//									"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//							click4(searchByDropDown_Ef,
//									"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//									"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//									"Search By Dropdown");
//
//							click4(uniqueCode_Option, "Enter valid data into  unique code",
//									"Enter valid data into  unique code", "Unique Code option");
//							 //String eformtablecodet = Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodet;
//
//							sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodet,
//									"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
////						sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "TextBox-Unique12124",
////							"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//
//							click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//									"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//							/*
//							 * click4(searchByDropDown_Ef,
//							 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//							 * ,
//							 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//							 * , "Search By Dropdown"); click4(description_Option,
//							 * "Enter valid data into  Description", "Enter valid data into  Description",
//							 * "Description option"); sendKeys(findTextbox_Ef,
//							 * "Enter valid data into the find textbox.",testdata.get( "invaliddata"),
//							 * "Entered data should be displayed in the find textbox.", "Unique Code",
//							 * "Unique Code"); click4(applyButton_Ef,
//							 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//							 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//							 * "Apply button");
//							 * 
//							 * click4(searchByDropDown_Ef,
//							 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//							 * ,
//							 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//							 * , "Search By Dropdown"); click4(description_Option,
//							 * "Enter valid data into  Description", "Enter valid data into  Description",
//							 * "Description option");
//							 * 
//							 * sendKeys(findTextbox_Ef,
//							 * "Enter valid data into the find textbox.",eformtablecode,
//							 * "Entered data should be displayed in the find textbox.", "Unique Code",
//							 * "Unique Code"); click4(applyButton_Ef,
//							 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//							 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//							 * "Apply button");
//							 */
//							click2(radioButton_Ef, "Click on radio button.",
//									"<div><b>*</b> Radio button should be clicked."
//											+ "<div><b>*</b> Add button should be enabled.</div>",
//									"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//							click2(addButton_Ef, "Click on Add button.",
//									"<div><b>*</b> Add button should be clicked."
//											+ "<div><b>*</b> Eform Table should be selected.</div>"
//											+ "<div><b>*</b>  List should be closed.</div>",
//									"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
//											+ "<div><b>*</b> Eform table List should be closed.</div>",
//									"Add button");
//    
//							sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.",
//									testdata.get("codeCaptiontextbox") + s4,
//									"Entered data should be displayed in the Code Caption textbox.", "Code Caption",
//									"Code Caption");
//                             String eformtitletextbox = testdata.get("eformtitletextbox") + s4;
//							sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",
//									eformtitletextbox,
//									"Entered data should be displayed in the Eform Title textbox.", "Eform Title",
//									"Eform Title");
//							sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
//									testdata.get("DescrptionCaption") + s4,
//									"Entered data should be displayed in the Description Caption textbox.",
//									"Description Caption", "Description Caption");
//
////							highlightElement(driver, eformType_Value);
////
////							highlightElement(driver, eformTable_Value);
//							click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
//									"<div><b>*</b> Workflow List window is displayed.",
//									"Review/Approval Workflow Add Item button");
//							TimeUtil.shortWait();
//							// need to write
//							if (clientSearchTextbox.isDisplayed()) {
//
//								sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//										testdata.get("ReviewApproval"),
//										"Entered data should be displayed in the 'Search This Page' search textbox.",
//										"Review Approval", "Review Approval");
//
//							} else {
//								click2(clientSearch_RAW, "Click on 'Search This Page' icon.",
//										CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//										"Search This Page icon");
//								sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//										testdata.get("ReviewApprovaltitle"),
//										"Entered data should be displayed in the 'Search This Page' search textbox.", "title",
//										"titel");
//							}
//
//							click2(advancedSearch_RAW, "Click on Advance Search icon.",
//									CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//									"Advance Search icon");
//							click2(advancedSearch_RAW, "Again click on Advance Search icon.",
//									CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
//									"Advance Search icon");
//
//							click4(searchByDropDown_RAW,
//									"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//									"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//									"Search By Dropdown");
//
//							click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code",
//									"Unique Code Option");
//
//							sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
//									"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//							click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//									"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//							click4(searchByDropDown_RAW,
//									"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//									"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//									"Search By Dropdown");
//
//							click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");
//
//							sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.",
//									testdata.get("ReviewApprovaltitle"),
//									"Entered data should be displayed in the Find textbox.", "title", "title");
//							click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//									"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//
//							click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
//									"<div><b>*</b> Click on work flow List should displayed.", "Apply button");
//
//							TimeUtil.mediumWait();
//
//							highLightEle(driver, workflowDetails, "eformTable_heading", test);
//							TimeUtil.mediumWait();
//
//							highLightEle(driver, noOfReviews, "eformTable_heading", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, noOfApprovals, "eformTable_heading", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, apprList, "eformTable_heading", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, approvalGroupList, "eformTable_heading", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, workflowListUser7, "Username", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, workflowListUser1, "Username", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, workflowListUser2, "Username", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, workflowListUser3, "Username", test);
//							TimeUtil.mediumWait();
//							// highLightEle(driver, workflowListUser4, "Username", test);
////								TimeUtil.mediumWait();
////								highLightEle(driver, workflowListUser5, "Username", test);
////								TimeUtil.mediumWait();
////								highLightEle(driver, workflowListUser6, "Username", test);
////								TimeUtil.mediumWait();
//
//							click2(closeButtonCancel, "Click on close button.",
//									"<div><b>*</b> Work flow List Screen Displayed."
//											+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
//									"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>",
//									"close button");
//
//							click2(radioButton_RAW, "Click on radio button.",
//									"<div><b>*</b> Radio button should be clicked."
//											+ "<div><b>*</b> Add button should be enabled.</div>",
//									"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//							click2(addButton_RAW, "Click on Add button.",
//									"<div><b>*</b> Add button should be clicked."
//											+ "<div><b>*</b> WorkFlow should be selected.</div>"
//											+ "<div><b>*</b> Workflow List window should be closed.</div>"
//											+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
//									"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
//											+ "<div><b>*</b> Workflow List window should be closed.</div>"
//											+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
//									"Add button");
//							highlightElement(driver, columnCaption_Value);
//							highlightElement(driver, columnField_Value);
//							highlightElement(driver, controlType_Value);
//							SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
//							click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
//									"<div><b>*</b> Textbox along with available options are displayed.",
//									"'Workflow Type' select dropdown");
//
//							sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
//									"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
//							click4(initiatorOption_WorkFlowType,
//									"<div><b>*</b> The selected option should be displayed against Workflow Type.",
//									"<div><b>*</b> The selected option is displayed against Workflow Type.",
//									"Initiator option");
//
//							click2(viewExistingBtn, "Click on View Existing Button.",
//									"<div><b>*</b> View Existing Button should be clicked.</div>"
//											+ "<div><b>*</b> E-Form window should be displayed.</div>",
//									"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
//									"View Existing Button");
//							TimeUtil.mediumWait();
//							driver.switchTo().frame(0);
//							TimeUtil.mediumWait();
//							TimeUtil.mediumWait();
////											            highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
//							highLightEle(driver, clientSearch_button, "eformTable_heading", test);
//							if (clientSearch_TextBox.isDisplayed()) {
//								sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//										testdata.get("invaliddata"),
//										"Entered data should be displayed in the 'Search This Page' search textbox.",
//										"Unique Code", "Unique Code");
//								sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//										"check_CFT_001",
//										"Entered data should be displayed in the 'Search This Page' search textbox.",
//										"Unique Code", "Unique Code");
//							} else {
//
//								click2(clientSearch_button, "Click on Search This Page icon.",
//										CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//										"Search This Page icon");
//								sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//										testdata.get("invaliddata"),
//										"Entered data should be displayed in the 'Search This Page' search textbox.",
//										"Unique Code", "Unique Code");
//								sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//										"check_CFT_001",
//										"Entered data should be displayed in the 'Search This Page' search textbox.",
//										"Unique Code", "Unique Code");
//							}
//							highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//							highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//							highLightEle(driver, crossButton, "eformTable_heading", test);
//							highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//							highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//							highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//							highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//							highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//							highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//							click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//									"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//											+ "Top 250 Records,  Code Caption , Description Caption and "
//											+ "Initiated Between should be displayed.</div>",
//									"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//											+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//									"Search By Dropdown");
//							click2(dd_Top250Records, "Click on Top 250 Recors option.",
//									CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
//									"Top 250 Records option");
//							click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//									CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//							click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//									CommonStrings.TotalRecordCountButton_AC.getValue(),
//									CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//							highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//							click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//									CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//									CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//							click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//									"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//											+ "Top 250 Records,  Code Caption , Description Caption and "
//											+ "Initiated Between should be displayed.</div>",
//									"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//											+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//									"Search By Dropdown");
//							click2(dd_Uniquecode, "Click on Code Caption option.",
//									"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//									"Code Caption option and textbox is displayed.", "Code Caption option");
//							sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//									"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//							highLightEle(driver, apply_button, "btnApplyApp", test);
//							click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//									CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//							click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//									CommonStrings.TotalRecordCountButton_AC.getValue(),
//									CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//							highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//							click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//									CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//									CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//							click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//									"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//											+ "Top 250 Records,  Code Caption , Description Caption and "
//											+ "Initiated Between should be displayed.</div>",
//									"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//											+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//									"Search By Dropdown");
//							click2(dd_DocumentDescription, "Click on Description Caption option.",
//									"<div><b>*</b> Description Caption option should be clicked "
//											+ "<div><b>*</b> Like textbox should be displayed.",
//									"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
//									"Description Caption option");
//							sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
////													testData.get("uniqueCode1"),
//									"Entered data should be displayed in the Like textbox.", "Description Caption",
//									"Description Caption");
//							highLightEle(driver, apply_button, "btnApplyApp", test);
//							click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//									CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//							click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//									CommonStrings.TotalRecordCountButton_AC.getValue(),
//									CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//							highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//							click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//									CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//									CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//							click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//									"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//											+ "Top 250 Records,  Code Caption , Description Caption and "
//											+ "Initiated Between should be displayed.</div>",
//									"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//											+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//									"Search By Dropdown");
//
//							click2(dd_InitiatedBetween, "Click on Initiated Between option.",
//									CommonStrings.InitiatedBtw_AC.getValue(),
//									"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//									"Initiated Between option");
//							click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//									"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//							selectDateInitiatedBtwn(btnApplyCal);
//							click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//									CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//							click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//									CommonStrings.TotalRecordCountButton_AC.getValue(),
//									CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
//							highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//							click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//									CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//									CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//							click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//									"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//											+ "Top 250 Records,  Code Caption , Description Caption and "
//											+ "Initiated Between should be displayed.</div>",
//									"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//											+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//									"Search By Dropdown");
//							click2(dd_Uniquecode, "Click on Code Caption option.",
//									"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//									"Code Caption option and textbox is displayed.", "Code Caption option");
//							sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
////													testData.get("uniqueCode1"),
//									"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
//							click2(clientSearch_button, "Click on Search This Page icon.",
//									CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//									"Search This Page icon");
//							sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//									testdata.get("invaliddata"),
//									"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//									"Unique Code");
//							highLightEle(driver, apply_button, "btnApplyApp", test);
//							click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//									CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//							click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//									CommonStrings.TotalRecordCountButton_AC.getValue(),
//									CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//							highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//							click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//									CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//									CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//							click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//									"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//											+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
//									"Record which is displayed based on search criteria."
//											+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
//									"Record appeared based on search criteria");
//
//							TimeUtil.mediumWait();
//							highLightEle(driver, eformTitleValue, "eformTitleValue", test);
//							TimeUtil.mediumWait();
//							// highLightEle(driver, codeCaption, "codeCaption", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, descriptionCaption, "descriptionCaption", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, eformType, "eformType.", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, eformtableValue, "eformtableValue", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, reviewApproval, "reviewApproval", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, bodyCountValue, "bodyCountValue", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, columnCaption, "columnCaption", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, columnField, "columnField", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, workflowtype, " workflowtype", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, fieldInformation, "fieldInformation", test);
//							TimeUtil.mediumWait();
//
//							click4(cross_Button_View_Existing,
//									"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
//											+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
//									"<div><b>*</b> E-Form-Particulars window is closed.</div>"
//											+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
//									"Cross icon");
//
//							switchToDefaultContent(driver);
//							switchToBodyFrame(driver);
//							click2(submit_Btn, "Click on submit button.",
//									"<div><b>*</b> Submit button should be clicked.</div>"
//											+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//									"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//
//							esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//									"<div><b>*</b>  EformInitiated "
//											+ "Eform:{Unique Code} should be displayed as confirmation message",
//									"<div><b>*</b> Eform Registration initated "
//											+ "Eform:{Unique Code} is displayed as confirmation message");
//							TimeUtil.longwait();
//                           
//							highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//							highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//							saveUniqueCode(driver, Confirmationtext);
//							
//							codeCaptionTextBox = ActionEngine.uniqueCode;
//							System.out.println("main Document value data=" + codeCaptionTextBox);
//							setMainDocUniqueCode(InitiateCOdecaption = codeCaptionTextBox);
//							System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
//							highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);
//
//							highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
//
//							highLightEle(driver, btnDonePopUp, "Done button", test);
//
//							TimeUtil.mediumWait();
//
//							click2(btnDonePopUp, "Click on Done button.",
//									"<div><b>*</b> Done button should be clicked.</div>"
//											+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
//									"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>",
//									"Done button");
//
//							// Eform audit trails
//
//							TimeUtil.mediumWait();
//							switchToDefaultContent(driver);
//
//							click2(docsiQIcon, "Click on docs-iq Icon.",
//									"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//											+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//									"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>",
//									"docs-iq Icon");
//
//							highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//							click4(eformManagerMenu,
//									"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//									"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//									"Initiate menu");
//
//							highLightEle(driver, auditTrailsMenu, "Initiate", test);
//							click4(auditTrailsMenu,
//									"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
//									"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
//									"Initiate menu");
//
//							highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);
//
//							click4(eformMenuAudiTrails,
//
//									"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",
//
//									"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>",
//									" eform Menu AudiTrails menu");
//
//							switchToBodyFrame(driver);
//
//							highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);
//
//							click2(btnAdvancedSearch, "Click on Advanced search icon.",
//									CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//									"Advanced Search button");
//
//							click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//									CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//									"Advanced Search button");
//
//							highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//							click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//									CommonStrings.TotalRecordCountButton_AC.getValue(),
//									CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//							highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//							highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//							click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//									CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//									CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//							highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//							highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//							highLightEle(driver, labelpageNo, "PageNo.", test);
//							highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//							highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//							highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//							click4(ddSearchBy,
//									"<div><b>*</b> List of Available menus should be displayed.</div>"
//											+ " <div><b>*</b> Click on search by Dropdown.</div>",
//									"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//											+ "<b>*</b>  Click on search by Dropdown.</div>",
//									"Search by Dropdown");
//
//							highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//							click4(ddAppTopRec,
//									"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//									"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//									"Top 250 Records");
//
//							click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//									CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//							click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//									CommonStrings.TotalRecordCountButton_AC.getValue(),
//									CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//							click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//									CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//									CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//							click4(ddSearchBy,
//									"<div><b>*</b> List of Available menus should be displayed.</div>"
//											+ " <div><b>*</b> Click on search by Dropdown.</div>",
//									"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//											+ "<b>*</b>  Click on search by Dropdown.</div>",
//									"Search by Dropdown");
//
//							highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//							click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//									"</div><b>*</b> Code caption text box is displayed.</div>",
//
//									"CodeCaption");
//
//							sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//									testdata.get("invaliddata"),
//									"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//											+ "Records should be displayed based on the search criteria.</div>",
//									"Code caption.</div>", "Codecaption textbox");
//
//							click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//									CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//							click4(ddSearchBy,
//									"<div><b>*</b> List of Available menus should be displayed.</div>"
//											+ " <div><b>*</b> Click on search by Dropdown.</div>",
//									"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//											+ "<b>*</b>  Click on search by Dropdown.</div>",
//									"Search by Dropdown");
//
//							highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//							click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//									"</div><b>*</b> Code caption text box is displayed.</div>",
//
//									"CodeCaption");
//							
//
//						//	String codeCaptiontextbox = Register_Eform_320V.codeCaptionTextBox;
//
//							sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//									Register_Eform_320V.codeCaptionTextBox,
//									"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//											+ "Records should be displayed based on the search criteria.</div>",
//									"Code caption.</div>", "Codecaption textbox");
//
//							click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//									CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//							click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//									CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//									"Search this page icon");
//							sendKeys(txtBxSearchThisPage,
//									"<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
//									testdata.get("invaliddata"),
//									"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
//									"TaskName.</div>", "Search this page textbox");
//							sendKeys(txtBxSearchThisPage,
//									"<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.", Register_Eform_320V.codeCaptionTextBox,
//									"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//									"Uniquecode.</div>", "Search this page textbox");
//							click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//									CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//									"Search this page icon");
//
//							highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//							click2(slectingCodecaption, "Click on codecaption.",
//									"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//									"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//									"Eform Audit Trails");
//
//							TimeUtil.leastShortWait();
//							driver.switchTo().frame(0);
//
//							highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, lblRegValue, "lblRegValue", test);
//							TimeUtil.mediumWait();
//							highLightEle(driver, eformTitleAud, "eform title", test);
//							TimeUtil.mediumWait();
//						
//							verifyExactCaption(eformTitleAud,testdata.get("eformtitletextbox") + s4, "eform title");
//							TimeUtil.mediumWait();
//							highLightEle(driver, codeCaptionAudit, "code caption", test);
//							TimeUtil.mediumWait();
//							verifyExactCaption(codeCaptionAudit, testdata.get("codeCaptiontextbox") + s4, "code caption");
//							TimeUtil.mediumWait();
//							highLightEle(driver, descrptionaptionAudit, "Description caption", test);
//							TimeUtil.mediumWait();
////								verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s, "Description caption");
////								  TimeUtil.mediumWait();
//							highLightEle(driver, eformTypeAudit, "eform type", test);
//							TimeUtil.mediumWait();
////								verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
////								  TimeUtil.mediumWait();
//
//							highLightEle(driver, eformTableAudit, "eform Table", test);
//							TimeUtil.mediumWait();
////								verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
////								  TimeUtil.mediumWait();
//							highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
//							TimeUtil.mediumWait();
//							verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
//							TimeUtil.mediumWait();
//
//							highLightEle(driver, columnFieldAudit, "Column field", test);
//							TimeUtil.mediumWait();
//
////								verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
////								  TimeUtil.mediumWait();
//
//							highLightEle(driver, fileattAudit, "file attach", test);
//							TimeUtil.mediumWait();
//                            
//							verifyExactCaption(fileattAudit,CommonStrings.textboxEform.getValue(), "fileattach");
//							TimeUtil.mediumWait();
//
//							highLightEle(driver, workflowTypeAudit, "workflowtype", test);
//							TimeUtil.mediumWait();
//
//							verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");
//
//							TimeUtil.mediumWait();
//							scrollToViewElement(lblFinalStatusRe_initiate);
//
//							highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//							highLightEle(driver, lblEvents, "lblEvents", test);
//
//							highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//							highLightEle(driver, initiated, initiated.getText(), test);
//
//							verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//							highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//							verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
//							highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//							verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//							highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//							verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//							highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//							verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//							
//						
//
//							click4(closeButton,
//									"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//											+ " <div><b>*</b>Eform Audit Trails.</div>",
//									"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>"
//											+ "<b>*</b>Eform Audit Trails.</div>",
//									"Eform Audit Trails");
//							
//							
//							
//                                      
//							switchToDefaultContent(driver);
//							
//							//-Eform multilline textbox
//							click2(docsiQIcon, "Click on docs-iq Icon.",
//									"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//											+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//									"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
//
//							highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//							click4(eformManagerMenu,
//									"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
//									"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
//									"Eform Manager Menu");
//
//							highLightEle(driver, initiateMenu, "Initiate", test);
//							click4(initiateMenu,
//									"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
//									"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
//									"Initiate menu");
//
//							highLightEle(driver, eformMenu, "Eform menu", test);
//
//							click4(eformMenu,
//
//									"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",
//
//									"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");
//
//							switchToBodyFrame(driver);
//							highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
//							TimeUtil.mediumWait();
//
//							click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
//									"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");
//
//							if (clientSearch_txtBox_Ef.isDisplayed()) {
//								sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//										testdata.get("invaliddata"),
//										"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//										"Eform Table");
//								sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//										"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//										"Eform Table", "Eform Table");
//							} else {
//								click2(clientSearchBtn_Ef, "Click on Search This Page icon.",
//										CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//										"Search This Page icon");
//								sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//										testdata.get("invaliddata"),
//										"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//										"Eform Table");
//								sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//										"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//										"Eform Table", "Eform Table");
//								click2(advanceSearchBtn_Ef, "Click on Advance Search icon.",
//										CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//										"Advance Seach icon");
//								click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
//										CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//										"Advance Seach icon");
//								click4(searchByDropDown_Ef,
//										"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//										"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//										"Search By Dropdown");
//
//								click4(uniqueCode_Option, "Enter valid data into  unique code",
//										"Enter valid data into  unique code", "Unique Code option");
//
//								sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
//										"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//								click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//										"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//								click4(searchByDropDown_Ef,
//										"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//										"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//										"Search By Dropdown");
//
//								click4(uniqueCode_Option, "Enter valid data into  unique code",
//										"Enter valid data into  unique code", "Unique Code option");
//							//	 String eformtablecodem =  Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodem;
//
//							sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodem,
//										"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//								 
////								sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "multiline12124",
////										"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//
//								click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//										"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//								/*
//								 * click4(searchByDropDown_Ef,
//								 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//								 * ,
//								 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//								 * , "Search By Dropdown"); click4(description_Option,
//								 * "Enter valid data into  Description", "Enter valid data into  Description",
//								 * "Description option"); sendKeys(findTextbox_Ef,
//								 * "Enter valid data into the find textbox.",testdata.get( "invaliddata"),
//								 * "Entered data should be displayed in the find textbox.", "Unique Code",
//								 * "Unique Code"); click4(applyButton_Ef,
//								 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//								 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//								 * "Apply button");
//								 * 
//								 * click4(searchByDropDown_Ef,
//								 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//								 * ,
//								 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//								 * , "Search By Dropdown"); click4(description_Option,
//								 * "Enter valid data into  Description", "Enter valid data into  Description",
//								 * "Description option");
//								 * 
//								 * sendKeys(findTextbox_Ef,
//								 * "Enter valid data into the find textbox.",eformtablecode,
//								 * "Entered data should be displayed in the find textbox.", "Unique Code",
//								 * "Unique Code"); click4(applyButton_Ef,
//								 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//								 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//								 * "Apply button");
//								 */
//								click2(radioButton_Ef, "Click on radio button.",
//										"<div><b>*</b> Radio button should be clicked."
//												+ "<div><b>*</b> Add button should be enabled.</div>",
//										"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//								click2(addButton_Ef, "Click on Add button.",
//										"<div><b>*</b> Add button should be clicked."
//												+ "<div><b>*</b> Eform Table should be selected.</div>"
//												+ "<div><b>*</b>  List should be closed.</div>",
//										"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
//												+ "<div><b>*</b> Eform table List should be closed.</div>",
//										"Add button");
//
//								sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.",
//										testdata.get("codeCaptionmultextbox") + s5,
//										"Entered data should be displayed in the Code Caption textbox.", "Code Caption",
//										"Code Caption");
//								String eformtitlemultextbox = testdata.get("eformtitlemultextbox") + s5;
//
//								sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",
//										 eformtitlemultextbox,
//										"Entered data should be displayed in the Eform Title textbox.", "Eform Title",
//										"Eform Title");
//								sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
//										testdata.get("DescrptionCaption") + s5,
//										"Entered data should be displayed in the Description Caption textbox.",
//										"Description Caption", "Description Caption");
//
////								highlightElement(driver, eformType_Value);
////
////								highlightElement(driver, eformTable_Value);
//								
//								
//								click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
//										"<div><b>*</b> Workflow List window is displayed.",
//										"Review/Approval Workflow Add Item button");
//								
//								TimeUtil.shortWait();
//								// need to write
//								if (clientSearchTextbox.isDisplayed()) {
//
//									sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//											testdata.get("ReviewApproval"),
//											"Entered data should be displayed in the 'Search This Page' search textbox.",
//											"Review Approval", "Review Approval");
//
//								} else {
//									click2(clientSearch_RAW, "Click on 'Search This Page' icon.",
//											CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//											"Search This Page icon");
//									sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//											testdata.get("ReviewApprovaltitle"),
//											"Entered data should be displayed in the 'Search This Page' search textbox.", "title",
//											"titel");
//								}
//
//								click2(advancedSearch_RAW, "Click on Advance Search icon.",
//										CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//										"Advance Search icon");
//								click2(advancedSearch_RAW, "Again click on Advance Search icon.",
//										CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
//										"Advance Search icon");
//
//								click4(searchByDropDown_RAW,
//										"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//										"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//										"Search By Dropdown");
//
//								click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code",
//										"Unique Code Option");
//
//								sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
//										"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//								click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//										"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//								click4(searchByDropDown_RAW,
//										"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//										"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//										"Search By Dropdown");
//
//								click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");
//
//								sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.",
//										testdata.get("ReviewApprovaltitle"),
//										"Entered data should be displayed in the Find textbox.", "title", "title");
//								click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//										"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//
//								click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
//										"<div><b>*</b> Click on work flow List should displayed.", "Apply button");
//
//								TimeUtil.mediumWait();
//
//								highLightEle(driver, workflowDetails, "eformTable_heading", test);
//								TimeUtil.mediumWait();
//
//								highLightEle(driver, noOfReviews, "eformTable_heading", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, noOfApprovals, "eformTable_heading", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, apprList, "eformTable_heading", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, approvalGroupList, "eformTable_heading", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, workflowListUser7, "Username", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, workflowListUser1, "Username", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, workflowListUser2, "Username", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, workflowListUser3, "Username", test);
//								TimeUtil.mediumWait();
//								// highLightEle(driver, workflowListUser4, "Username", test);
////									TimeUtil.mediumWait();
////									highLightEle(driver, workflowListUser5, "Username", test);
////									TimeUtil.mediumWait();
////									highLightEle(driver, workflowListUser6, "Username", test);
////									TimeUtil.mediumWait();
//
//								click2(closeButtonCancel, "Click on close button.",
//										"<div><b>*</b> Work flow List Screen Displayed."
//												+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
//										"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>",
//										"close button");
//
//								click2(radioButton_RAW, "Click on radio button.",
//										"<div><b>*</b> Radio button should be clicked."
//												+ "<div><b>*</b> Add button should be enabled.</div>",
//										"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//								click2(addButton_RAW, "Click on Add button.",
//										"<div><b>*</b> Add button should be clicked."
//												+ "<div><b>*</b> WorkFlow should be selected.</div>"
//												+ "<div><b>*</b> Workflow List window should be closed.</div>"
//												+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
//										"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
//												+ "<div><b>*</b> Workflow List window should be closed.</div>"
//												+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
//										"Add button");
//								highlightElement(driver, columnCaption_Value);
//								highlightElement(driver, columnField_Value);
//								highlightElement(driver, controlType_Value);
//								SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
//								click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
//										"<div><b>*</b> Textbox along with available options are displayed.",
//										"'Workflow Type' select dropdown");
//
//								sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
//										"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
//								click4(initiatorOption_WorkFlowType,
//										"<div><b>*</b> The selected option should be displayed against Workflow Type.",
//										"<div><b>*</b> The selected option is displayed against Workflow Type.",
//										"Initiator option");
//
//								click2(viewExistingBtn, "Click on View Existing Button.",
//										"<div><b>*</b> View Existing Button should be clicked.</div>"
//												+ "<div><b>*</b> E-Form window should be displayed.</div>",
//										"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
//										"View Existing Button");
//								TimeUtil.mediumWait();
//								driver.switchTo().frame(0);
//								TimeUtil.mediumWait();
//								TimeUtil.mediumWait();
////												            highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
//								highLightEle(driver, clientSearch_button, "eformTable_heading", test);
//								if (clientSearch_TextBox.isDisplayed()) {
//									sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//											testdata.get("invaliddata"),
//											"Entered data should be displayed in the 'Search This Page' search textbox.",
//											"Unique Code", "Unique Code");
//									sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//											"check_CFT_001",
//											"Entered data should be displayed in the 'Search This Page' search textbox.",
//											"Unique Code", "Unique Code");
//								} else {
//
//									click2(clientSearch_button, "Click on Search This Page icon.",
//											CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//											"Search This Page icon");
//									sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//											testdata.get("invaliddata"),
//											"Entered data should be displayed in the 'Search This Page' search textbox.",
//											"Unique Code", "Unique Code");
//									sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//											"check_CFT_001",
//											"Entered data should be displayed in the 'Search This Page' search textbox.",
//											"Unique Code", "Unique Code");
//								}
//								highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//								highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//								highLightEle(driver, crossButton, "eformTable_heading", test);
//								highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//								highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//								highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//								highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//								highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//								highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//								click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//										"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//												+ "Top 250 Records,  Code Caption , Description Caption and "
//												+ "Initiated Between should be displayed.</div>",
//										"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//												+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//										"Search By Dropdown");
//								click2(dd_Top250Records, "Click on Top 250 Recors option.",
//										CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
//										"Top 250 Records option");
//								click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//										CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//								click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//										CommonStrings.TotalRecordCountButton_AC.getValue(),
//										CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//								highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//								click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//										CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//										CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//								click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//										"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//												+ "Top 250 Records,  Code Caption , Description Caption and "
//												+ "Initiated Between should be displayed.</div>",
//										"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//												+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//										"Search By Dropdown");
//								click2(dd_Uniquecode, "Click on Code Caption option.",
//										"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//										"Code Caption option and textbox is displayed.", "Code Caption option");
//								sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//										"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//								highLightEle(driver, apply_button, "btnApplyApp", test);
//								click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//										CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//								click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//										CommonStrings.TotalRecordCountButton_AC.getValue(),
//										CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//								highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//								click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//										CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//										CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//								click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//										"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//												+ "Top 250 Records,  Code Caption , Description Caption and "
//												+ "Initiated Between should be displayed.</div>",
//										"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//												+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//										"Search By Dropdown");
//								click2(dd_DocumentDescription, "Click on Description Caption option.",
//										"<div><b>*</b> Description Caption option should be clicked "
//												+ "<div><b>*</b> Like textbox should be displayed.",
//										"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
//										"Description Caption option");
//								sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
////														testData.get("uniqueCode1"),
//										"Entered data should be displayed in the Like textbox.", "Description Caption",
//										"Description Caption");
//								highLightEle(driver, apply_button, "btnApplyApp", test);
//								click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//										CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//								click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//										CommonStrings.TotalRecordCountButton_AC.getValue(),
//										CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//								highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//								click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//										CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//										CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//								click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//										"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//												+ "Top 250 Records,  Code Caption , Description Caption and "
//												+ "Initiated Between should be displayed.</div>",
//										"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//												+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//										"Search By Dropdown");
//
//								click2(dd_InitiatedBetween, "Click on Initiated Between option.",
//										CommonStrings.InitiatedBtw_AC.getValue(),
//										"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//										"Initiated Between option");
//								click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//										"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//								selectDateInitiatedBtwn(btnApplyCal);
//								click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//										CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//								click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//										CommonStrings.TotalRecordCountButton_AC.getValue(),
//										CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
//								highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//								click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//										CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//										CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//								click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//										"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//												+ "Top 250 Records,  Code Caption , Description Caption and "
//												+ "Initiated Between should be displayed.</div>",
//										"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//												+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//										"Search By Dropdown");
//								click2(dd_Uniquecode, "Click on Code Caption option.",
//										"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//										"Code Caption option and textbox is displayed.", "Code Caption option");
//								sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
////														testData.get("uniqueCode1"),
//										"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
//								click2(clientSearch_button, "Click on Search This Page icon.",
//										CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//										"Search This Page icon");
//								sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//										testdata.get("invaliddata"),
//										"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//										"Unique Code");
//								highLightEle(driver, apply_button, "btnApplyApp", test);
//								click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//										CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//								click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//										CommonStrings.TotalRecordCountButton_AC.getValue(),
//										CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//								highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//								click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//										CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//										CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//								click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//										"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//												+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
//										"Record which is displayed based on search criteria."
//												+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
//										"Record appeared based on search criteria");
//
//								TimeUtil.mediumWait();
//								highLightEle(driver, eformTitleValue, "eformTitleValue", test);
//								TimeUtil.mediumWait();
//								// highLightEle(driver, codeCaption, "codeCaption", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, descriptionCaption, "descriptionCaption", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, eformType, "eformType.", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, eformtableValue, "eformtableValue", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, reviewApproval, "reviewApproval", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, bodyCountValue, "bodyCountValue", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, columnCaption, "columnCaption", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, columnField, "columnField", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, workflowtype, " workflowtype", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, fieldInformation, "fieldInformation", test);
//								TimeUtil.mediumWait();
//
//								click4(cross_Button_View_Existing,
//										"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
//												+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
//										"<div><b>*</b> E-Form-Particulars window is closed.</div>"
//												+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
//										"Cross icon");
//
//								switchToDefaultContent(driver);
//								switchToBodyFrame(driver);
//								click2(submit_Btn, "Click on submit button.",
//										"<div><b>*</b> Submit button should be clicked.</div>"
//												+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//										"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//
//								esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//										"<div><b>*</b>  EformInitiated "
//												+ "Eform:{Unique Code} should be displayed as confirmation message",
//										"<div><b>*</b> Eform Registration initated "
//												+ "Eform:{Unique Code} is displayed as confirmation message");
//								TimeUtil.longwait();
//
//								highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//								highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//								saveUniqueCode(driver, Confirmationtext);
//								
//								codeCaptionMultiLinetextbox = ActionEngine.uniqueCode;
//								System.out.println("main Document value data=" + codeCaptionMultiLinetextbox);
//								setMainDocUniqueCode(InitiateCOdecaption = codeCaptionMultiLinetextbox);
//								System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
//								highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);
//
//								highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
//
//								highLightEle(driver, btnDonePopUp, "Done button", test);
//
//								TimeUtil.mediumWait();
//
//								click2(btnDonePopUp, "Click on Done button.",
//										"<div><b>*</b> Done button should be clicked.</div>"
//												+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
//										"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>",
//										"Done button");
//
//								// Eform audit trails
//
//								TimeUtil.mediumWait();
//								switchToDefaultContent(driver);
//
//								click2(docsiQIcon, "Click on docs-iq Icon.",
//										"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//												+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//										"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>",
//										"docs-iq Icon");
//
//								highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//								click4(eformManagerMenu,
//										"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//										"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//										"Initiate menu");
//
//								highLightEle(driver, auditTrailsMenu, "Initiate", test);
//								click4(auditTrailsMenu,
//										"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
//										"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
//										"Initiate menu");
//
//								highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);
//
//								click4(eformMenuAudiTrails,
//
//										"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",
//
//										"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>",
//										" eform Menu AudiTrails menu");
//
//								switchToBodyFrame(driver);
//
//								highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);
//
//								click2(btnAdvancedSearch, "Click on Advanced search icon.",
//										CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//										"Advanced Search button");
//
//								click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//										CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//										"Advanced Search button");
//
//								highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//								click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//										CommonStrings.TotalRecordCountButton_AC.getValue(),
//										CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//								highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//								highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//								click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//										CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//										CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//								highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//								highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//								highLightEle(driver, labelpageNo, "PageNo.", test);
//								highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//								highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//								highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//								click4(ddSearchBy,
//										"<div><b>*</b> List of Available menus should be displayed.</div>"
//												+ " <div><b>*</b> Click on search by Dropdown.</div>",
//										"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//												+ "<b>*</b>  Click on search by Dropdown.</div>",
//										"Search by Dropdown");
//
//								highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//								click4(ddAppTopRec,
//										"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//										"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//										"Top 250 Records");
//
//								click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//										CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//								click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//										CommonStrings.TotalRecordCountButton_AC.getValue(),
//										CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//								click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//										CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//										CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//								click4(ddSearchBy,
//										"<div><b>*</b> List of Available menus should be displayed.</div>"
//												+ " <div><b>*</b> Click on search by Dropdown.</div>",
//										"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//												+ "<b>*</b>  Click on search by Dropdown.</div>",
//										"Search by Dropdown");
//
//								highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//								click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//										"</div><b>*</b> Code caption text box is displayed.</div>",
//
//										"CodeCaption");
//
//								sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//										testdata.get("invaliddata"),
//										"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//												+ "Records should be displayed based on the search criteria.</div>",
//										"Code caption.</div>", "Codecaption textbox");
//
//								click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//										CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//								click4(ddSearchBy,
//										"<div><b>*</b> List of Available menus should be displayed.</div>"
//												+ " <div><b>*</b> Click on search by Dropdown.</div>",
//										"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//												+ "<b>*</b>  Click on search by Dropdown.</div>",
//										"Search by Dropdown");
//
//								highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//								click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//										"</div><b>*</b> Code caption text box is displayed.</div>",
//
//										"CodeCaption");
//
//								//String codeCaptionmultiLinetextbox= Register_Eform_320V.codeCaptionMultiLinetextbox;
//
//								sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//										Register_Eform_320V.codeCaptionMultiLinetextbox,
//										"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//												+ "Records should be displayed based on the search criteria.</div>",
//										"Code caption.</div>", "Codecaption textbox");
//
//								click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//										CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//								click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//										CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//										"Search this page icon");
//								sendKeys(txtBxSearchThisPage,
//										"<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
//										testdata.get("invaliddata"),
//										"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
//										"TaskName.</div>", "Search this page textbox");
//								sendKeys(txtBxSearchThisPage,
//										"<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",Register_Eform_320V.codeCaptionMultiLinetextbox,
//										"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//										"Uniquecode.</div>", "Search this page textbox");
//								click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//										CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//										"Search this page icon");
//
//								highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//								click2(slectingCodecaption, "Click on codecaption.",
//										"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//										"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//										"Eform Audit Trails");
//
//								TimeUtil.leastShortWait();
//								driver.switchTo().frame(0);
//
//								highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, lblRegValue, "lblRegValue", test);
//								TimeUtil.mediumWait();
//								highLightEle(driver, eformTitleAud, "eform title", test);
//								TimeUtil.mediumWait();
//								
//								verifyExactCaption(eformTitleAud,testdata.get("eformtitlemultextbox") + s5, "eform title");
//								TimeUtil.mediumWait();
//								highLightEle(driver, codeCaptionAudit, "code caption", test);
//								TimeUtil.mediumWait();
//								verifyExactCaption(codeCaptionAudit,testdata.get("codeCaptionmultextbox") + s5, "code caption");
//								TimeUtil.mediumWait();
//								highLightEle(driver, descrptionaptionAudit, "Description caption", test);
//								TimeUtil.mediumWait();
////									verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s, "Description caption");
////									  TimeUtil.mediumWait();
//								highLightEle(driver, eformTypeAudit, "eform type", test);
//								TimeUtil.mediumWait();
////									verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
////									  TimeUtil.mediumWait();
//
//								highLightEle(driver, eformTableAudit, "eform Table", test);
//								TimeUtil.mediumWait();
////									verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
////									  TimeUtil.mediumWait();
//								highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
//								TimeUtil.mediumWait();
//								verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
//								TimeUtil.mediumWait();
//
//								highLightEle(driver, columnFieldAudit, "Column field", test);
//								TimeUtil.mediumWait();
//
////									verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
////									  TimeUtil.mediumWait();
//
//								highLightEle(driver, fileattAudit, "file attach", test);
//								TimeUtil.mediumWait();
//
//								verifyExactCaption(fileattAudit,CommonStrings.mulitiTextboxEform.getValue(), "fileattach");
//								TimeUtil.mediumWait();
//
//								highLightEle(driver, workflowTypeAudit, "workflowtype", test);
//								TimeUtil.mediumWait();
//
//								verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");
//
//								TimeUtil.mediumWait();
//								scrollToViewElement(lblFinalStatusRe_initiate);
//
//								highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//								highLightEle(driver, lblEvents, "lblEvents", test);
//
//								highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//								highLightEle(driver, initiated, initiated.getText(), test);
//
//								verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//								highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//								verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
//								highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//								verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//								highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//								verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//								highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//								verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//								
//								
//
//								click4(closeButton,
//										"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//												+ " <div><b>*</b>Eform Audit Trails.</div>",
//										"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>"
//												+ "<b>*</b>Eform Audit Trails.</div>",
//										"Eform Audit Trails");
//
//								switchToDefaultContent(driver);
//								//eformdatetime
//								
//								click2(docsiQIcon, "Click on docs-iq Icon.",
//										"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//												+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//										"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
//
//								highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//								click4(eformManagerMenu,
//										"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
//										"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
//										"Eform Manager Menu");
//
//								highLightEle(driver, initiateMenu, "Initiate", test);
//								click4(initiateMenu,
//										"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
//										"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
//										"Initiate menu");
//
//								highLightEle(driver, eformMenu, "Eform menu", test);
//
//								click4(eformMenu,
//
//										"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",
//
//										"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");
//
//								switchToBodyFrame(driver);
//								highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
//								TimeUtil.mediumWait();
//
//								click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
//										"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");
//
//								if (clientSearch_txtBox_Ef.isDisplayed()) {
//									sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//											testdata.get("invaliddata"),
//											"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//											"Eform Table");
//									sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//											"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//											"Eform Table", "Eform Table");
//								} else {
//									click2(clientSearchBtn_Ef, "Click on Search This Page icon.",
//											CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//											"Search This Page icon");
//									sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//											testdata.get("invaliddata"),
//											"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//											"Eform Table");
//									sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//											"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//											"Eform Table", "Eform Table");
//									click2(advanceSearchBtn_Ef, "Click on Advance Search icon.",
//											CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//											"Advance Seach icon");
//									click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
//											CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//											"Advance Seach icon");
//									click4(searchByDropDown_Ef,
//											"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//											"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//											"Search By Dropdown");
//
//									click4(uniqueCode_Option, "Enter valid data into  unique code",
//											"Enter valid data into  unique code", "Unique Code option");
//
//									sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
//											"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//									click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//											"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//									click4(searchByDropDown_Ef,
//											"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//											"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//											"Search By Dropdown");
//
//									click4(uniqueCode_Option, "Enter valid data into  unique code",
//											"Enter valid data into  unique code", "Unique Code option");
//								//	String eformtablecodeda =  Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodeda;
//
//									sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodeda,
//												"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//									
////									sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "date12124",
////											"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//
//									click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//											"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//									/*
//									 * click4(searchByDropDown_Ef,
//									 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//									 * ,
//									 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//									 * , "Search By Dropdown"); click4(description_Option,
//									 * "Enter valid data into  Description", "Enter valid data into  Description",
//									 * "Description option"); sendKeys(findTextbox_Ef,
//									 * "Enter valid data into the find textbox.",testdata.get( "invaliddata"),
//									 * "Entered data should be displayed in the find textbox.", "Unique Code",
//									 * "Unique Code"); click4(applyButton_Ef,
//									 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//									 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//									 * "Apply button");
//									 * 
//									 * click4(searchByDropDown_Ef,
//									 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//									 * ,
//									 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//									 * , "Search By Dropdown"); click4(description_Option,
//									 * "Enter valid data into  Description", "Enter valid data into  Description",
//									 * "Description option");
//									 * 
//									 * sendKeys(findTextbox_Ef,
//									 * "Enter valid data into the find textbox.",eformtablecode,
//									 * "Entered data should be displayed in the find textbox.", "Unique Code",
//									 * "Unique Code"); click4(applyButton_Ef,
//									 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//									 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//									 * "Apply button");
//									 */
//									click2(radioButton_Ef, "Click on radio button.",
//											"<div><b>*</b> Radio button should be clicked."
//													+ "<div><b>*</b> Add button should be enabled.</div>",
//											"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//									click2(addButton_Ef, "Click on Add button.",
//											"<div><b>*</b> Add button should be clicked."
//													+ "<div><b>*</b> Eform Table should be selected.</div>"
//													+ "<div><b>*</b>  List should be closed.</div>",
//											"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
//													+ "<div><b>*</b> Eform table List should be closed.</div>",
//											"Add button");
//
//									sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.",
//											testdata.get("codeCaptiondate") + s6,
//											"Entered data should be displayed in the Code Caption textbox.", "Code Caption",
//											"Code Caption");
//									
//
//									String eformtitledatetime = testdata.get("eformtitledatetime") + s6;
//									sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",
//											eformtitledatetime,
//											"Entered data should be displayed in the Eform Title textbox.", "Eform Title",
//											"Eform Title");
//									sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
//											testdata.get("DescrptionCaption") + s6,
//											"Entered data should be displayed in the Description Caption textbox.",
//											"Description Caption", "Description Caption");
//									TimeUtil.shortWait();
//			
//
//									//highlightElement(driver, eformType_Value);
//
//									//highlightElement(driver, eformTable_Value);
//									click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
//											"<div><b>*</b> Workflow List window is displayed.",
//											"Review/Approval Workflow Add Item button");
//									TimeUtil.shortWait();
//									
//									click2(advancedSearch_RAW, "Click on Advance Search icon.",
//											CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//											"Advance Search icon");
//									click2(advancedSearch_RAW, "Again click on Advance Search icon.",
//											CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
//											"Advance Search icon");
//
//									click4(searchByDropDown_RAW,
//											"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//											"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//											"Search By Dropdown");
//
//									click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code",
//											"Unique Code Option");
//
//									sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
//											"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//									click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//											"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//									click4(searchByDropDown_RAW,
//											"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//											"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//											"Search By Dropdown");
//
//									click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");
//
//									sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.",
//											testdata.get("ReviewApprovaltitle"),
//											"Entered data should be displayed in the Find textbox.", "title", "title");
//									click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//											"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//
//									click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
//											"<div><b>*</b> Click on work flow List should displayed.", "Apply button");
//
//									TimeUtil.mediumWait();
//
//									highLightEle(driver, workflowDetails, "eformTable_heading", test);
//									TimeUtil.mediumWait();
//
//									highLightEle(driver, noOfReviews, "eformTable_heading", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, noOfApprovals, "eformTable_heading", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, apprList, "eformTable_heading", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, approvalGroupList, "eformTable_heading", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, workflowListUser7, "Username", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, workflowListUser1, "Username", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, workflowListUser2, "Username", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, workflowListUser3, "Username", test);
//									TimeUtil.mediumWait();
//									// highLightEle(driver, workflowListUser4, "Username", test);
////										TimeUtil.mediumWait();
////										highLightEle(driver, workflowListUser5, "Username", test);
////										TimeUtil.mediumWait();
////										highLightEle(driver, workflowListUser6, "Username", test);
////										TimeUtil.mediumWait();
//
//									click2(closeButtonCancel, "Click on close button.",
//											"<div><b>*</b> Work flow List Screen Displayed."
//													+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
//											"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>",
//											"close button");
//
//									click2(radioButton_RAW, "Click on radio button.",
//											"<div><b>*</b> Radio button should be clicked."
//													+ "<div><b>*</b> Add button should be enabled.</div>",
//											"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//									click2(addButton_RAW, "Click on Add button.",
//											"<div><b>*</b> Add button should be clicked."
//													+ "<div><b>*</b> WorkFlow should be selected.</div>"
//													+ "<div><b>*</b> Workflow List window should be closed.</div>"
//													+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
//											"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
//													+ "<div><b>*</b> Workflow List window should be closed.</div>"
//													+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
//											"Add button");
//									highlightElement(driver, columnCaption_Value);
//									highlightElement(driver, columnField_Value);
//									highlightElement(driver, controlType_Value);
//									SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
//									click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
//											"<div><b>*</b> Textbox along with available options are displayed.",
//											"'Workflow Type' select dropdown");
//
//									sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
//											"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
//									click4(initiatorOption_WorkFlowType,
//											"<div><b>*</b> The selected option should be displayed against Workflow Type.",
//											"<div><b>*</b> The selected option is displayed against Workflow Type.",
//											"Initiator option");
//
//									click2(viewExistingBtn, "Click on View Existing Button.",
//											"<div><b>*</b> View Existing Button should be clicked.</div>"
//													+ "<div><b>*</b> E-Form window should be displayed.</div>",
//											"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
//											"View Existing Button");
//									TimeUtil.mediumWait();
//									driver.switchTo().frame(0);
//									TimeUtil.mediumWait();
//									TimeUtil.mediumWait();
////									highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
//									highLightEle(driver, clientSearch_button, "eformTable_heading", test);
//									if (clientSearch_TextBox.isDisplayed()) {
//										sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//												testdata.get("invaliddata"),
//												"Entered data should be displayed in the 'Search This Page' search textbox.",
//												"Unique Code", "Unique Code");
//										sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//												"check_CFT_001",
//												"Entered data should be displayed in the 'Search This Page' search textbox.",
//												"Unique Code", "Unique Code");
//									} else {
//
//										click2(clientSearch_button, "Click on Search This Page icon.",
//												CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//												"Search This Page icon");
//										sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//												testdata.get("invaliddata"),
//												"Entered data should be displayed in the 'Search This Page' search textbox.",
//												"Unique Code", "Unique Code");
//										sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//												"check_CFT_001",
//												"Entered data should be displayed in the 'Search This Page' search textbox.",
//												"Unique Code", "Unique Code");
//									}
//									highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//									highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//									highLightEle(driver, crossButton, "eformTable_heading", test);
//									highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//									highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//									highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//									highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//									highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//									highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//									click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//											"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//													+ "Top 250 Records,  Code Caption , Description Caption and "
//													+ "Initiated Between should be displayed.</div>",
//											"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//													+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//											"Search By Dropdown");
//									click2(dd_Top250Records, "Click on Top 250 Recors option.",
//											CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
//											"Top 250 Records option");
//									click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//											CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//									click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//											CommonStrings.TotalRecordCountButton_AC.getValue(),
//											CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//									highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//									click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//											CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//											CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//									click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//											"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//													+ "Top 250 Records,  Code Caption , Description Caption and "
//													+ "Initiated Between should be displayed.</div>",
//											"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//													+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//											"Search By Dropdown");
//									click2(dd_Uniquecode, "Click on Code Caption option.",
//											"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//											"Code Caption option and textbox is displayed.", "Code Caption option");
//									sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//											"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//									highLightEle(driver, apply_button, "btnApplyApp", test);
//									click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//											CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//									click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//											CommonStrings.TotalRecordCountButton_AC.getValue(),
//											CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//									highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//									click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//											CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//											CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//									click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//											"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//													+ "Top 250 Records,  Code Caption , Description Caption and "
//													+ "Initiated Between should be displayed.</div>",
//											"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//													+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//											"Search By Dropdown");
//									click2(dd_DocumentDescription, "Click on Description Caption option.",
//											"<div><b>*</b> Description Caption option should be clicked "
//													+ "<div><b>*</b> Like textbox should be displayed.",
//											"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
//											"Description Caption option");
//									sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
////															testData.get("uniqueCode1"),
//											"Entered data should be displayed in the Like textbox.", "Description Caption",
//											"Description Caption");
//									highLightEle(driver, apply_button, "btnApplyApp", test);
//									click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//											CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//									click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//											CommonStrings.TotalRecordCountButton_AC.getValue(),
//											CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//									highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//									click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//											CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//											CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//									click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//											"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//													+ "Top 250 Records,  Code Caption , Description Caption and "
//													+ "Initiated Between should be displayed.</div>",
//											"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//													+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//											"Search By Dropdown");
//
//									click2(dd_InitiatedBetween, "Click on Initiated Between option.",
//											CommonStrings.InitiatedBtw_AC.getValue(),
//											"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//											"Initiated Between option");
//									click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//											"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//									selectDateInitiatedBtwn(btnApplyCal);
//									click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//											CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//									click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//											CommonStrings.TotalRecordCountButton_AC.getValue(),
//											CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
//									highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//									click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//											CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//											CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//									click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//											"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//													+ "Top 250 Records,  Code Caption , Description Caption and "
//													+ "Initiated Between should be displayed.</div>",
//											"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//													+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//											"Search By Dropdown");
//									click2(dd_Uniquecode, "Click on Code Caption option.",
//											"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//											"Code Caption option and textbox is displayed.", "Code Caption option");
//									sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
////															testData.get("uniqueCode1"),
//											"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
//									click2(clientSearch_button, "Click on Search This Page icon.",
//											CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//											"Search This Page icon");
//									sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//											testdata.get("invaliddata"),
//											"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//											"Unique Code");
//									highLightEle(driver, apply_button, "btnApplyApp", test);
//									click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//											CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//									click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//											CommonStrings.TotalRecordCountButton_AC.getValue(),
//											CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//									highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//									click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//											CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//											CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//									click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//											"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//													+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
//											"Record which is displayed based on search criteria."
//													+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
//											"Record appeared based on search criteria");
//
//									TimeUtil.mediumWait();
//									highLightEle(driver, eformTitleValue, "eformTitleValue", test);
//									TimeUtil.mediumWait();
//									// highLightEle(driver, codeCaption, "codeCaption", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, descriptionCaption, "descriptionCaption", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, eformType, "eformType.", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, eformtableValue, "eformtableValue", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, reviewApproval, "reviewApproval", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, bodyCountValue, "bodyCountValue", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, columnCaption, "columnCaption", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, columnField, "columnField", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, workflowtype, " workflowtype", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, fieldInformation, "fieldInformation", test);
//									TimeUtil.mediumWait();
//
//									click4(cross_Button_View_Existing,
//											"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
//													+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
//											"<div><b>*</b> E-Form-Particulars window is closed.</div>"
//													+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
//											"Cross icon");
//
//									switchToDefaultContent(driver);
//									switchToBodyFrame(driver);
//									click2(submit_Btn, "Click on submit button.",
//											"<div><b>*</b> Submit button should be clicked.</div>"
//													+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//											"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//
//									esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//											"<div><b>*</b>  EformInitiated "
//													+ "Eform:{Unique Code} should be displayed as confirmation message",
//											"<div><b>*</b> Eform Registration initated "
//													+ "Eform:{Unique Code} is displayed as confirmation message");
//									TimeUtil.longwait();
//
//									highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//									highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//									saveUniqueCode(driver, Confirmationtext);
//									
//									codeCaptiondatatime = ActionEngine.uniqueCode;
//									System.out.println("main Document value data=" + codeCaptiondatatime);
//									setMainDocUniqueCode(InitiateCOdecaption = codeCaptiondatatime);
//									System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
//									highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);
//
//									highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
//
//									highLightEle(driver, btnDonePopUp, "Done button", test);
//
//									TimeUtil.mediumWait();
//
//									click2(btnDonePopUp, "Click on Done button.",
//											"<div><b>*</b> Done button should be clicked.</div>"
//													+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
//											"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>",
//											"Done button");
//									
//									
//									TimeUtil.mediumWait();
//									switchToDefaultContent(driver);
//
//									click2(docsiQIcon, "Click on docs-iq Icon.",
//											"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//													+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//											"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>",
//											"docs-iq Icon");
//
//									highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//									click4(eformManagerMenu,
//											"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//											"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//											"Initiate menu");
//
//									highLightEle(driver, auditTrailsMenu, "Initiate", test);
//									click4(auditTrailsMenu,
//											"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
//											"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
//											"Initiate menu");
//
//									highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);
//
//									click4(eformMenuAudiTrails,
//
//											"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",
//
//											"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>",
//											" eform Menu AudiTrails menu");
//
//									switchToBodyFrame(driver);
//
//									highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);
//
//									click2(btnAdvancedSearch, "Click on Advanced search icon.",
//											CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//											"Advanced Search button");
//
//									click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//											CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//											"Advanced Search button");
//
//									highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//									click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//											CommonStrings.TotalRecordCountButton_AC.getValue(),
//											CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//									highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//									highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//									click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//											CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//											CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//									highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//									highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//									highLightEle(driver, labelpageNo, "PageNo.", test);
//									highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//									highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//									highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//									click4(ddSearchBy,
//											"<div><b>*</b> List of Available menus should be displayed.</div>"
//													+ " <div><b>*</b> Click on search by Dropdown.</div>",
//											"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//													+ "<b>*</b>  Click on search by Dropdown.</div>",
//											"Search by Dropdown");
//
//									highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//									click4(ddAppTopRec,
//											"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//											"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//											"Top 250 Records");
//
//									click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//											CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//									click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//											CommonStrings.TotalRecordCountButton_AC.getValue(),
//											CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//									click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//											CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//											CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//									click4(ddSearchBy,
//											"<div><b>*</b> List of Available menus should be displayed.</div>"
//													+ " <div><b>*</b> Click on search by Dropdown.</div>",
//											"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//													+ "<b>*</b>  Click on search by Dropdown.</div>",
//											"Search by Dropdown");
//
//									highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//									click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//											"</div><b>*</b> Code caption text box is displayed.</div>",
//
//											"CodeCaption");
//
//									sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//											testdata.get("invaliddata"),
//											"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//													+ "Records should be displayed based on the search criteria.</div>",
//											"Code caption.</div>", "Codecaption textbox");
//
//									click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//											CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//									click4(ddSearchBy,
//											"<div><b>*</b> List of Available menus should be displayed.</div>"
//													+ " <div><b>*</b> Click on search by Dropdown.</div>",
//											"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//													+ "<b>*</b>  Click on search by Dropdown.</div>",
//											"Search by Dropdown");
//
//									highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//									click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//											"</div><b>*</b> Code caption text box is displayed.</div>",
//
//											"CodeCaption");
//
//								//	String codeCaptiondatatime = Register_Eform_320V.codeCaptiondatatime;
//
//									sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//											Register_Eform_320V.codeCaptiondatatime,
//											"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//													+ "Records should be displayed based on the search criteria.</div>",
//											"Code caption.</div>", "Codecaption textbox");
//
//									click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//											CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//									click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//											CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//											"Search this page icon");
//									sendKeys(txtBxSearchThisPage,
//											"<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
//											testdata.get("invaliddata"),
//											"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
//											"TaskName.</div>", "Search this page textbox");
//									sendKeys(txtBxSearchThisPage,
//											"<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",Register_Eform_320V.codeCaptiondatatime,
//											"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//											"Uniquecode.</div>", "Search this page textbox");
//									click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//											CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//											"Search this page icon");
//
//									highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//									click2(slectingCodecaption, "Click on codecaption.",
//											"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//											"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//											"Eform Audit Trails");
//
//									TimeUtil.leastShortWait();
//									driver.switchTo().frame(0);
//
//									highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, lblRegValue, "lblRegValue", test);
//									TimeUtil.mediumWait();
//									highLightEle(driver, eformTitleAud, "eform title", test);
//									TimeUtil.mediumWait();
//									
//									verifyExactCaption(eformTitleAud,testdata.get("eformtitledatetime") + s6, "eform title");
//									TimeUtil.mediumWait();
//									highLightEle(driver, codeCaptionAudit, "code caption", test);
//									TimeUtil.mediumWait();
//									verifyExactCaption(codeCaptionAudit,testdata.get("codeCaptiondate") + s6, "code caption");
//									TimeUtil.mediumWait();
//									highLightEle(driver, descrptionaptionAudit, "Description caption", test);
//									TimeUtil.mediumWait();
////										verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s, "Description caption");
////										  TimeUtil.mediumWait();
//									highLightEle(driver, eformTypeAudit, "eform type", test);
//									TimeUtil.mediumWait();
////										verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
////										  TimeUtil.mediumWait();
//
//									highLightEle(driver, eformTableAudit, "eform Table", test);
//									TimeUtil.mediumWait();
////										verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
////										  TimeUtil.mediumWait();
//									highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
//									TimeUtil.mediumWait();
//									verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
//									TimeUtil.mediumWait();
//
//									highLightEle(driver, columnFieldAudit, "Column field", test);
//									TimeUtil.mediumWait();
//
////										verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
////										  TimeUtil.mediumWait();
//
//									highLightEle(driver, fileattAudit, "file attach", test);
//									TimeUtil.mediumWait();
//
//									verifyExactCaption(fileattAudit,CommonStrings.eformdate.getValue(), "fileattach");
//									TimeUtil.mediumWait();
//
//									highLightEle(driver, workflowTypeAudit, "workflowtype", test);
//									TimeUtil.mediumWait();
//
//									verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");
//
//									TimeUtil.mediumWait();
//									scrollToViewElement(lblFinalStatusRe_initiate);
//
//									highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//									highLightEle(driver, lblEvents, "lblEvents", test);
//
//									highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//									highLightEle(driver, initiated, initiated.getText(), test);
//
//									verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//									highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//									verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
//									highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//									verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//									highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//									verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//									highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//									verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//									
//									
//
//									click4(closeButton,
//											"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//													+ " <div><b>*</b>Eform Audit Trails.</div>",
//											"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>"
//													+ "<b>*</b>Eform Audit Trails.</div>",
//											"Eform Audit Trails");
//
//									
									
									
									

				
								//	switchToDefaultContent(driver);
									
									
									
							
									//file attach internal dms
		
//		
//									click2(docsiQIcon, "Click on docs-iq Icon.",
//											"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//													+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//											"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
//
//									highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//									click4(eformManagerMenu,
//											"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
//											"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
//											"Eform Manager Menu");
//
//									highLightEle(driver, initiateMenu, "Initiate", test);
//									click4(initiateMenu,
//											"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
//											"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
//											"Initiate menu");
//
//									highLightEle(driver, eformMenu, "Eform menu", test);
//
//									click4(eformMenu,
//
//											"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",
//
//											"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");
//
//									switchToBodyFrame(driver);
//									highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
//									TimeUtil.mediumWait();
//									TimeUtil.mediumWait();
//									click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
//											"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");
//									TimeUtil.mediumWait();
//
//									if (clientSearch_txtBox_Ef.isDisplayed()) {
//										sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//												testdata.get("invaliddata"),
//												"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//												"Eform Table");
//										sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//												"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//												"Eform Table", "Eform Table");
//									} else {
//										click2(clientSearchBtn_Ef, "Click on Search This Page icon.",
//												CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//												"Search This Page icon");
//										sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//												testdata.get("invaliddata"),
//												"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//												"Eform Table");
//										sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//												"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//												"Eform Table", "Eform Table");
//										click2(advanceSearchBtn_Ef, "Click on Advance Search icon.",
//												CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//												"Advance Seach icon");
//										click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
//												CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//												"Advance Seach icon");
//										click4(searchByDropDown_Ef,
//												"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//												"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//												"Search By Dropdown");
//
//										click4(uniqueCode_Option, "Enter valid data into  unique code",
//												"Enter valid data into  unique code", "Unique Code option");
//
//										sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
//												"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//										click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//												"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//										click4(searchByDropDown_Ef,
//												"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//												"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//												"Search By Dropdown");
//
//										click4(uniqueCode_Option, "Enter valid data into  unique code",
//												"Enter valid data into  unique code", "Unique Code option");
//										TimeUtil.mediumWait();
//										
//										// String eformtablecodefi =  Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodefi;
//
//										sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.",Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodefi,
//											"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
// 										
////										sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "internaldms82064",
////												"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//
//										click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//												"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//										/*
//										 * click4(searchByDropDown_Ef,
//										 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//										 * ,
//										 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//										 * , "Search By Dropdown"); click4(description_Option,
//										 * "Enter valid data into  Description", "Enter valid data into  Description",
//										 * "Description option"); sendKeys(findTextbox_Ef,
//										 * "Enter valid data into the find textbox.",testdata.get( "invaliddata"),
//										 * "Entered data should be displayed in the find textbox.", "Unique Code",
//										 * "Unique Code"); click4(applyButton_Ef,
//										 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//										 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//										 * "Apply button");
//										 * 
//										 * click4(searchByDropDown_Ef,
//										 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//										 * ,
//										 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//										 * , "Search By Dropdown"); click4(description_Option,
//										 * "Enter valid data into  Description", "Enter valid data into  Description",
//										 * "Description option");
//										 * 
//										 * sendKeys(findTextbox_Ef,
//										 * "Enter valid data into the find textbox.",eformtablecode,
//										 * "Entered data should be displayed in the find textbox.", "Unique Code",
//										 * "Unique Code"); click4(applyButton_Ef,
//										 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//										 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//										 * "Apply button");
//										 */
//										click2(radioButton_Ef, "Click on radio button.",
//												"<div><b>*</b> Radio button should be clicked."
//														+ "<div><b>*</b> Add button should be enabled.</div>",
//												"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//										click2(addButton_Ef, "Click on Add button.",
//												"<div><b>*</b> Add button should be clicked."
//														+ "<div><b>*</b> Eform Table should be selected.</div>"
//														+ "<div><b>*</b>  List should be closed.</div>",
//												"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
//														+ "<div><b>*</b> Eform table List should be closed.</div>",
//												"Add button");
//
//										sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.",
//												testdata.get("codeCaptioninternaldms") + s7,
//												"Entered data should be displayed in the Code Caption textbox.", "Code Caption",
//												"Code Caption");
//
//										String eformtitleinternalDms = testdata.get("eformtitleinternaldms") + s7;
//										sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",
//												eformtitleinternalDms,
//												"Entered data should be displayed in the Eform Title textbox.", "Eform Title",
//												"Eform Title");
//										sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
//												testdata.get("DescrptionCaption") + s7,
//												"Entered data should be displayed in the Description Caption textbox.",
//												"Description Caption", "Description Caption");
//
////										highlightElement(driver, eformType_Value);
////
////									highlightElement(driver, eformTable_Value);
//									
//									click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
//												"<div><b>*</b> Workflow List window is displayed.",
//												"Review/Approval Workflow Add Item button");
//										TimeUtil.shortWait();
//										
//										// need to write
//										if (clientSearchTextbox.isDisplayed()) {
//
//											sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//													testdata.get("ReviewApproval"),
//													"Entered data should be displayed in the 'Search This Page' search textbox.",
//													"Review Approval", "Review Approval");
//
//										} else {
//											click2(clientSearch_RAW, "Click on 'Search This Page' icon.",
//													CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//													"Search This Page icon");
//											sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//													testdata.get("ReviewApprovaltitle"),
//													"Entered data should be displayed in the 'Search This Page' search textbox.", "title",
//													"titel");
//										}
//
//										click2(advancedSearch_RAW, "Click on Advance Search icon.",
//												CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//												"Advance Search icon");
//										click2(advancedSearch_RAW, "Again click on Advance Search icon.",
//												CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
//												"Advance Search icon");
//
//										click4(searchByDropDown_RAW,
//												"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//												"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//												"Search By Dropdown");
//
//										click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code",
//												"Unique Code Option");
//
//										sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
//												"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//										click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//												"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//										click4(searchByDropDown_RAW,
//												"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//												"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//												"Search By Dropdown");
//
//										click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");
//
//										sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.",
//												testdata.get("ReviewApprovaltitle"),
//												"Entered data should be displayed in the Find textbox.", "title", "title");
//										click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//												"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//
//										click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
//												"<div><b>*</b> Click on work flow List should displayed.", "Apply button");
//
//										TimeUtil.mediumWait();
//
//										highLightEle(driver, workflowDetails, "eformTable_heading", test);
//										TimeUtil.mediumWait();
//
//										highLightEle(driver, noOfReviews, "eformTable_heading", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, noOfApprovals, "eformTable_heading", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, apprList, "eformTable_heading", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, approvalGroupList, "eformTable_heading", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, workflowListUser7, "Username", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, workflowListUser1, "Username", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, workflowListUser2, "Username", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, workflowListUser3, "Username", test);
//										TimeUtil.mediumWait();
//										// highLightEle(driver, workflowListUser4, "Username", test);
////											TimeUtil.mediumWait();
////											highLightEle(driver, workflowListUser5, "Username", test);
////											TimeUtil.mediumWait();
////											highLightEle(driver, workflowListUser6, "Username", test);
////											TimeUtil.mediumWait();
//
//										click2(closeButtonCancel, "Click on close button.",
//												"<div><b>*</b> Work flow List Screen Displayed."
//														+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
//												"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>",
//												"close button");
//
//										click2(radioButton_RAW, "Click on radio button.",
//												"<div><b>*</b> Radio button should be clicked."
//														+ "<div><b>*</b> Add button should be enabled.</div>",
//												"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//										click2(addButton_RAW, "Click on Add button.",
//												"<div><b>*</b> Add button should be clicked."
//														+ "<div><b>*</b> WorkFlow should be selected.</div>"
//														+ "<div><b>*</b> Workflow List window should be closed.</div>"
//														+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
//												"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
//														+ "<div><b>*</b> Workflow List window should be closed.</div>"
//														+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
//												"Add button");
//										highlightElement(driver, columnCaption_Value);
//										highlightElement(driver, columnField_Value);
//										highlightElement(driver, controlType_Value);
//										SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
//										click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
//												"<div><b>*</b> Textbox along with available options are displayed.",
//												"'Workflow Type' select dropdown");
//
//										sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
//												"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
//										click4(initiatorOption_WorkFlowType,
//												"<div><b>*</b> The selected option should be displayed against Workflow Type.",
//												"<div><b>*</b> The selected option is displayed against Workflow Type.",
//												"Initiator option");
//
//										click2(viewExistingBtn, "Click on View Existing Button.",
//												"<div><b>*</b> View Existing Button should be clicked.</div>"
//														+ "<div><b>*</b> E-Form window should be displayed.</div>",
//												"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
//												"View Existing Button");
//										TimeUtil.mediumWait();
//										driver.switchTo().frame(0);
//										TimeUtil.mediumWait();
//										TimeUtil.mediumWait();
////									 highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
//										highLightEle(driver, clientSearch_button, "eformTable_heading", test);
//										if (clientSearch_TextBox.isDisplayed()) {
//											sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//													testdata.get("invaliddata"),
//													"Entered data should be displayed in the 'Search This Page' search textbox.",
//													"Unique Code", "Unique Code");
//											sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//													"check_CFT_001",
//													"Entered data should be displayed in the 'Search This Page' search textbox.",
//													"Unique Code", "Unique Code");
//										} else {
//
//											click2(clientSearch_button, "Click on Search This Page icon.",
//													CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//													"Search This Page icon");
//											sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//													testdata.get("invaliddata"),
//													"Entered data should be displayed in the 'Search This Page' search textbox.",
//													"Unique Code", "Unique Code");
//											sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//													"check_CFT_001",
//													"Entered data should be displayed in the 'Search This Page' search textbox.",
//													"Unique Code", "Unique Code");
//										}
//										highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//										highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//										highLightEle(driver, crossButton, "eformTable_heading", test);
//										highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//										highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//										highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//										highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//										highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//										highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//										click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//												"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//														+ "Top 250 Records,  Code Caption , Description Caption and "
//														+ "Initiated Between should be displayed.</div>",
//												"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//														+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//												"Search By Dropdown");
//										click2(dd_Top250Records, "Click on Top 250 Recors option.",
//												CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
//												"Top 250 Records option");
//										click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//												CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//										click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//												CommonStrings.TotalRecordCountButton_AC.getValue(),
//												CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//										highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//										click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//												CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//												CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//										click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//												"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//														+ "Top 250 Records,  Code Caption , Description Caption and "
//														+ "Initiated Between should be displayed.</div>",
//												"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//														+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//												"Search By Dropdown");
//										click2(dd_Uniquecode, "Click on Code Caption option.",
//												"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//												"Code Caption option and textbox is displayed.", "Code Caption option");
//										sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//												"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//										highLightEle(driver, apply_button, "btnApplyApp", test);
//										click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//												CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//										click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//												CommonStrings.TotalRecordCountButton_AC.getValue(),
//												CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//										highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//										click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//												CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//												CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//										click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//												"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//														+ "Top 250 Records,  Code Caption , Description Caption and "
//														+ "Initiated Between should be displayed.</div>",
//												"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//														+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//												"Search By Dropdown");
//										click2(dd_DocumentDescription, "Click on Description Caption option.",
//												"<div><b>*</b> Description Caption option should be clicked "
//														+ "<div><b>*</b> Like textbox should be displayed.",
//												"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
//												"Description Caption option");
//										sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
////																testData.get("uniqueCode1"),
//												"Entered data should be displayed in the Like textbox.", "Description Caption",
//												"Description Caption");
//										highLightEle(driver, apply_button, "btnApplyApp", test);
//										click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//												CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//										click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//												CommonStrings.TotalRecordCountButton_AC.getValue(),
//												CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//										highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//										click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//												CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//												CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//										click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//												"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//														+ "Top 250 Records,  Code Caption , Description Caption and "
//														+ "Initiated Between should be displayed.</div>",
//												"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//														+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//												"Search By Dropdown");
//
//										click2(dd_InitiatedBetween, "Click on Initiated Between option.",
//												CommonStrings.InitiatedBtw_AC.getValue(),
//												"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//												"Initiated Between option");
//										click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//												"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//										selectDateInitiatedBtwn(btnApplyCal);
//										click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//												CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//										click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//												CommonStrings.TotalRecordCountButton_AC.getValue(),
//												CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
//										highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//										click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//												CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//												CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//										click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//												"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//														+ "Top 250 Records,  Code Caption , Description Caption and "
//														+ "Initiated Between should be displayed.</div>",
//												"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//														+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//												"Search By Dropdown");
//										click2(dd_Uniquecode, "Click on Code Caption option.",
//												"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//												"Code Caption option and textbox is displayed.", "Code Caption option");
//										sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
////																testData.get("uniqueCode1"),
//												"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
//										click2(clientSearch_button, "Click on Search This Page icon.",
//												CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//												"Search This Page icon");
//										sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//												testdata.get("invaliddata"),
//												"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//												"Unique Code");
//										highLightEle(driver, apply_button, "btnApplyApp", test);
//										click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//												CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//										click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//												CommonStrings.TotalRecordCountButton_AC.getValue(),
//												CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//										highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//										click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//												CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//												CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//										click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//												"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//														+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
//												"Record which is displayed based on search criteria."
//														+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
//												"Record appeared based on search criteria");
//
//										TimeUtil.mediumWait();
//										highLightEle(driver, eformTitleValue, "eformTitleValue", test);
//										TimeUtil.mediumWait();
//										// highLightEle(driver, codeCaption, "codeCaption", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, descriptionCaption, "descriptionCaption", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, eformType, "eformType.", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, eformtableValue, "eformtableValue", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, reviewApproval, "reviewApproval", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, bodyCountValue, "bodyCountValue", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, columnCaption, "columnCaption", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, columnField, "columnField", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, workflowtype, " workflowtype", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, fieldInformation, "fieldInformation", test);
//										TimeUtil.mediumWait();
//
//										click4(cross_Button_View_Existing,
//												"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
//														+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
//												"<div><b>*</b> E-Form-Particulars window is closed.</div>"
//														+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
//												"Cross icon");
//
//										switchToDefaultContent(driver);
//										switchToBodyFrame(driver);
//										click2(submit_Btn, "Click on submit button.",
//												"<div><b>*</b> Submit button should be clicked.</div>"
//														+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//												"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//
//										esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//												"<div><b>*</b>  EformInitiated "
//														+ "Eform:{Unique Code} should be displayed as confirmation message",
//												"<div><b>*</b> Eform Registration initated "
//														+ "Eform:{Unique Code} is displayed as confirmation message");
//										TimeUtil.longwait();
//
//										highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//										highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//										saveUniqueCode(driver, Confirmationtext);
//										
//										codeCaptionfileattInternalDms = ActionEngine.uniqueCode;
//										System.out.println("main Document value data=" + codeCaptionfileattInternalDms);
//										setMainDocUniqueCode(InitiateCOdecaption = codeCaptionfileattInternalDms);
//										System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
//										highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);
//
//										highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
//
//										highLightEle(driver, btnDonePopUp, "Done button", test);
//
//										TimeUtil.mediumWait();
//
//										click2(btnDonePopUp, "Click on Done button.",
//												"<div><b>*</b> Done button should be clicked.</div>"
//														+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
//												"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>",
//												"Done button");
//
//										// Eform audit trails
//
//										TimeUtil.mediumWait();
//										switchToDefaultContent(driver);
//
//										click2(docsiQIcon, "Click on docs-iq Icon.",
//												"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//														+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//												"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>",
//												"docs-iq Icon");
//
//										highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//										click4(eformManagerMenu,
//												"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//												"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//												"Initiate menu");
//
//										highLightEle(driver, auditTrailsMenu, "Initiate", test);
//										click4(auditTrailsMenu,
//												"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
//												"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
//												"Initiate menu");
//
//										highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);
//
//										click4(eformMenuAudiTrails,
//
//												"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",
//
//												"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>",
//												" eform Menu AudiTrails menu");
//
//										switchToBodyFrame(driver);
//
//										highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);
//
//										click2(btnAdvancedSearch, "Click on Advanced search icon.",
//												CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//												"Advanced Search button");
//
//										click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//												CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//												"Advanced Search button");
//
//										highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//										click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//												CommonStrings.TotalRecordCountButton_AC.getValue(),
//												CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//										highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//										highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//										click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//												CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//												CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//										highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//										highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//										highLightEle(driver, labelpageNo, "PageNo.", test);
//										highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//										highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//										highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//										click4(ddSearchBy,
//												"<div><b>*</b> List of Available menus should be displayed.</div>"
//														+ " <div><b>*</b> Click on search by Dropdown.</div>",
//												"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//														+ "<b>*</b>  Click on search by Dropdown.</div>",
//												"Search by Dropdown");
//
//										highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//										click4(ddAppTopRec,
//												"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//												"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//												"Top 250 Records");
//
//										click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//												CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//										click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//												CommonStrings.TotalRecordCountButton_AC.getValue(),
//												CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//										click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//												CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//												CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//										click4(ddSearchBy,
//												"<div><b>*</b> List of Available menus should be displayed.</div>"
//														+ " <div><b>*</b> Click on search by Dropdown.</div>",
//												"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//														+ "<b>*</b>  Click on search by Dropdown.</div>",
//												"Search by Dropdown");
//
//										highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//										click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//												"</div><b>*</b> Code caption text box is displayed.</div>",
//
//												"CodeCaption");
//
//										sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//												testdata.get("invaliddata"),
//												"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//														+ "Records should be displayed based on the search criteria.</div>",
//												"Code caption.</div>", "Codecaption textbox");
//
//										click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//												CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//										TimeUtil.mediumWait();
//										click4(ddSearchBy,
//												"<div><b>*</b> List of Available menus should be displayed.</div>"
//														+ " <div><b>*</b> Click on search by Dropdown.</div>",
//												"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//														+ "<b>*</b>  Click on search by Dropdown.</div>",
//												"Search by Dropdown");
//
//										highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//										click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//												"</div><b>*</b> Code caption text box is displayed.</div>",
//
//												"CodeCaption");
//
//									//	String codeCaptionfileattInternalDMS = Register_Eform_320V.codeCaptionfileattInternalDms;
//
//										sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//												Register_Eform_320V.codeCaptionfileattInternalDms,
//												"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//														+ "Records should be displayed based on the search criteria.</div>",
//												"Code caption.</div>", "Codecaption textbox");
//
//										click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//												CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//										click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//												CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//												"Search this page icon");
//										sendKeys(txtBxSearchThisPage,
//												"<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
//												testdata.get("invaliddata"),
//												"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
//												"TaskName.</div>", "Search this page textbox");
//										sendKeys(txtBxSearchThisPage,
//												"<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",Register_Eform_320V.codeCaptionfileattInternalDms,
//												"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//												"Uniquecode.</div>", "Search this page textbox");
//										click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//												CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//												"Search this page icon");
//
//										highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//										click2(slectingCodecaption, "Click on codecaption.",
//												"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//												"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//												"Eform Audit Trails");
//
//										TimeUtil.leastShortWait();
//										driver.switchTo().frame(0);
//
//										highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, lblRegValue, "lblRegValue", test);
//										TimeUtil.mediumWait();
//										highLightEle(driver, eformTitleAud, "eform title", test);
//										TimeUtil.mediumWait();
//
//										verifyExactCaption(eformTitleAud,testdata.get("eformtitleinternaldms") + s7, "eform title");
//										TimeUtil.mediumWait();
//										highLightEle(driver, codeCaptionAudit, "code caption", test);
//										TimeUtil.mediumWait();
//										verifyExactCaption(codeCaptionAudit,testdata.get("codeCaptioninternaldms") + s7, "code caption");
//										TimeUtil.mediumWait();
//										highLightEle(driver, descrptionaptionAudit, "Description caption", test);
//										TimeUtil.mediumWait();
////											verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s, "Description caption");
////											  TimeUtil.mediumWait();
//										highLightEle(driver, eformTypeAudit, "eform type", test);
//										TimeUtil.mediumWait();
////											verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
////											  TimeUtil.mediumWait();
//
//										highLightEle(driver, eformTableAudit, "eform Table", test);
//										TimeUtil.mediumWait();
////											verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
////											  TimeUtil.mediumWait();
//										highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
//										TimeUtil.mediumWait();
//										verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
//										TimeUtil.mediumWait();
//
//										highLightEle(driver, columnFieldAudit, "Column field", test);
//										TimeUtil.mediumWait();
//
////											verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
////											  TimeUtil.mediumWait();
//
//										highLightEle(driver, fileattAudit, "file attach", test);
//										TimeUtil.mediumWait();
//
//										verifyExactCaption(fileattAudit,CommonStrings.File_Attchment.getValue(), "fileattach");
//										TimeUtil.mediumWait();
//
//										highLightEle(driver, workflowTypeAudit, "workflowtype", test);
//										TimeUtil.mediumWait();
//
//										verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");
//
//										TimeUtil.mediumWait();
//										scrollToViewElement(lblFinalStatusRe_initiate);
//
//										highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//										highLightEle(driver, lblEvents, "lblEvents", test);
//
//										highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//										highLightEle(driver, initiated, initiated.getText(), test);
//
//										verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//										highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//										verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
//										highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//										verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//										highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//										verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//										highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//										verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//										
//										
//
//										click4(closeButton,
//												"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//														+ " <div><b>*</b>Eform Audit Trails.</div>",
//												"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>"
//														+ "<b>*</b>Eform Audit Trails.</div>",
//												"Eform Audit Trails");
//
//										switchToDefaultContent(driver);
//										//External dms
//										click2(docsiQIcon, "Click on docs-iq Icon.",
//												"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//														+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//												"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");
//
//										highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//										click4(eformManagerMenu,
//												"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
//												"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
//												"Eform Manager Menu");
//
//										highLightEle(driver, initiateMenu, "Initiate", test);
//										click4(initiateMenu,
//												"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Control Configuration menu should be available.</div>",
//												"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Control Configuration menu is available.</div>",
//												"Initiate menu");
//
//										highLightEle(driver, eformMenu, "Eform menu", test);
//
//										click4(eformMenu,
//
//												"<div><b>*</b> E-form Registration Initiation screen should be displayed.</div>",
//
//												"<div><b>*</b> E-form Registration Initiation screen is displayed.</div>", "EformMenu");
//
//										switchToBodyFrame(driver);
//										highLightEle(driver, lbeformReg, "EformRegistrationicon", test);
//										TimeUtil.mediumWait();
//
//										click4(addbutton, "<div><b>*</b> Eform  list window should be displayed.</div>",
//												"</div><b>*</b> Eform  list window is displayed.</div>", "Eform Table List");
//
//										if (clientSearch_txtBox_Ef.isDisplayed()) {
//											sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//													testdata.get("invaliddata"),
//													"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//													"Eform Table");
//											sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//													"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//													"Eform Table", "Eform Table");
//										} else {
//											click2(clientSearchBtn_Ef, "Click on Search This Page icon.",
//													CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//													"Search This Page icon");
//											sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//													testdata.get("invaliddata"),
//													"Entered data should be displayed in the 'Search This Page' textbox.", "Eform Table",
//													"Eform Table");
//											sendKeys(clientSearch_txtBox_Ef, "Enter valid data into the 'Search This Page' search textbox.",
//													"externaldms63109", "Entered data should be displayed in the 'Search This Page' textbox.",
//													"Eform Table", "Eform Table");
//											click2(advanceSearchBtn_Ef, "Click on Advance Search icon.",
//													CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//													"Advance Seach icon");
//											click2(advanceSearchBtn_Ef, "Again click on Advance Search icon.",
//													CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//													"Advance Seach icon");
//											click4(searchByDropDown_Ef,
//													"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//													"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//													"Search By Dropdown");
//
//											click4(uniqueCode_Option, "Enter valid data into  unique code",
//													"Enter valid data into  unique code", "Unique Code option");
//
//											sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", testdata.get("invaliddata"),
//													"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//											click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//													"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//											click4(searchByDropDown_Ef,
//													"<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//													"<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//													"Search By Dropdown");
//
//											click4(uniqueCode_Option, "Enter valid data into  unique code",
//													"Enter valid data into  unique code", "Unique Code option");
//											// String eformtablecodefex = Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodefex;
//
//												sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", Eform_Table_Efrom_WorkAllocation.EformTableuniqueCodefex,
//												"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
////											sendKeys(findTextbox_Ef, "Enter valid data into the find textbox.", "externaldms12124",
////													"Entered data should be displayed in the find textbox.", "Unique Code", "Unique Code");
//
//											click4(applyButton_Ef, "<div><b>*</b> Record should be displayed based on search criteria.",
//													"<div><b>*</b> Reacord is displayed based on search criteria.", "Apply button");
//
//											/*
//											 * click4(searchByDropDown_Ef,
//											 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//											 * ,
//											 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//											 * , "Search By Dropdown"); click4(description_Option,
//											 * "Enter valid data into  Description", "Enter valid data into  Description",
//											 * "Description option"); sendKeys(findTextbox_Ef,
//											 * "Enter valid data into the find textbox.",testdata.get( "invaliddata"),
//											 * "Entered data should be displayed in the find textbox.", "Unique Code",
//											 * "Unique Code"); click4(applyButton_Ef,
//											 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//											 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//											 * "Apply button");
//											 * 
//											 * click4(searchByDropDown_Ef,
//											 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed."
//											 * ,
//											 * "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed."
//											 * , "Search By Dropdown"); click4(description_Option,
//											 * "Enter valid data into  Description", "Enter valid data into  Description",
//											 * "Description option");
//											 * 
//											 * sendKeys(findTextbox_Ef,
//											 * "Enter valid data into the find textbox.",eformtablecode,
//											 * "Entered data should be displayed in the find textbox.", "Unique Code",
//											 * "Unique Code"); click4(applyButton_Ef,
//											 * "<div><b>*</b> Record should be displayed based on search criteria." ,
//											 * "<div><b>*</b> Reacord is displayed based on search criteria." ,
//											 * "Apply button");
//											 */
//											click2(radioButton_Ef, "Click on radio button.",
//													"<div><b>*</b> Radio button should be clicked."
//															+ "<div><b>*</b> Add button should be enabled.</div>",
//													"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//											click2(addButton_Ef, "Click on Add button.",
//													"<div><b>*</b> Add button should be clicked."
//															+ "<div><b>*</b> Eform Table should be selected.</div>"
//															+ "<div><b>*</b>  List should be closed.</div>",
//													"Add button.</div>" + "<div><b>*</b> Eform Table is selected.</div>"
//															+ "<div><b>*</b> Eform table List should be closed.</div>",
//													"Add button");
//
//											sendKeys(codeCaption_Ef, "Enter valid data into the Code Caption textbox.",
//													testdata.get("codeCaptionexternaldms") + s8,
//													
//													"Entered data should be displayed in the Code Caption textbox.", "Code Caption",
//													"Code Caption");
//                                            String eformtitleexternalDMS = testdata.get("eformtitleexternaldms") + s8;
//											sendKeys(eformTitle_Ef, "Enter valid data into the Eform Title textbox.",
//													eformtitleexternalDMS,
//													"Entered data should be displayed in the Eform Title textbox.", "Eform Title",
//													"Eform Title");
//											sendKeys(descriptionCaption_Ef, "Enter valid data into the Description Caption textbox.",
//													testdata.get("DescrptionCaption") + s8,
//													"Entered data should be displayed in the Description Caption textbox.",
//													"Description Caption", "Description Caption");
//											TimeUtil.shortWait();
//
////											highlightElement(driver, eformType_Value);
////
////											highlightElement(driver, eformTable_Value);
////											
//											
//											click4(addButtonRevAppWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
//													"<div><b>*</b> Workflow List window is displayed.",
//													"Review/Approval Workflow Add Item button");
//											TimeUtil.shortWait();
//											// need to write
//											if (clientSearchTextbox.isDisplayed()) {
//
//												sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//														testdata.get("ReviewApproval"),
//														"Entered data should be displayed in the 'Search This Page' search textbox.",
//														"Review Approval", "Review Approval");
//
//											} else {
//												click2(clientSearch_RAW, "Click on 'Search This Page' icon.",
//														CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//														"Search This Page icon");
//												sendKeys(clientSearchTextbox, "Enter valid data into the 'Search This Page' search textbox.",
//														testdata.get("ReviewApprovaltitle"),
//														"Entered data should be displayed in the 'Search This Page' search textbox.", "title",
//														"titel");
//											}
//
//											click2(advancedSearch_RAW, "Click on Advance Search icon.",
//													CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//													"Advance Search icon");
//											click2(advancedSearch_RAW, "Again click on Advance Search icon.",
//													CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
//													"Advance Search icon");
//
//											click4(searchByDropDown_RAW,
//													"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//													"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//													"Search By Dropdown");
//
//											click4(uniqueCode_Option_RAW, "enter valid unique code", "enter valid unique code",
//													"Unique Code Option");
//
//											sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.", testdata.get("ReviewApproval"),
//													"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//											click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//													"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//											click4(searchByDropDown_RAW,
//													"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//													"<div><b>*</b> The options to search with 'Unique Code' and 'Title' should be dispayed.",
//													"Search By Dropdown");
//
//											click4(title_Option_RAW, "enter valid title", "enter valid title", "title Option");
//
//											sendKeys(findTextBox_RAW, "Enter valid data into the Find textbox.",
//													testdata.get("ReviewApprovaltitle"),
//													"Entered data should be displayed in the Find textbox.", "title", "title");
//											click4(applyButton_RAW, "<div><b>*</b> Record should be displayed based on search criteria.",
//													"<div><b>*</b> Records is displayed based on search criteria.", "Apply button");
//
//											click4(workflowList, "<div><b>*</b> Click on work flow List should displayed.",
//													"<div><b>*</b> Click on work flow List should displayed.", "Apply button");
//
//											TimeUtil.mediumWait();
//
//											highLightEle(driver, workflowDetails, "eformTable_heading", test);
//											TimeUtil.mediumWait();
//
//											highLightEle(driver, noOfReviews, "eformTable_heading", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, noOfApprovals, "eformTable_heading", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, apprList, "eformTable_heading", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, approvalGroupList, "eformTable_heading", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, workflowListUser7, "Username", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, workflowListUser1, "Username", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, workflowListUser2, "Username", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, workflowListUser3, "Username", test);
//											TimeUtil.mediumWait();
//											// highLightEle(driver, workflowListUser4, "Username", test);
////												TimeUtil.mediumWait();
////												highLightEle(driver, workflowListUser5, "Username", test);
////												TimeUtil.mediumWait();
////												highLightEle(driver, workflowListUser6, "Username", test);
////												TimeUtil.mediumWait();
//
//											click2(closeButtonCancel, "Click on close button.",
//													"<div><b>*</b> Work flow List Screen Displayed."
//															+ "<div><b>*</b> Work flow List Screen Displayed.</div>",
//													"close button.</div>" + "<div><b>*</b>Work flow List Screen Displayed.</div>",
//													"close button");
//
//											click2(radioButton_RAW, "Click on radio button.",
//													"<div><b>*</b> Radio button should be clicked."
//															+ "<div><b>*</b> Add button should be enabled.</div>",
//													"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
//											click2(addButton_RAW, "Click on Add button.",
//													"<div><b>*</b> Add button should be clicked."
//															+ "<div><b>*</b> WorkFlow should be selected.</div>"
//															+ "<div><b>*</b> Workflow List window should be closed.</div>"
//															+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.",
//													"Add button.</div>" + "<div><b>*</b> WorkFlow is selected.</div>"
//															+ "<div><b>*</b> Workflow List window should be closed.</div>"
//															+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.",
//													"Add button");
//											highlightElement(driver, columnCaption_Value);
//											highlightElement(driver, columnField_Value);
//											highlightElement(driver, controlType_Value);
//											SelectRadioBtnAndCheckbox(driver, checkbox_Select, "Check box");
//											click4(workFlowType_dd, "<div><b>*</b> Textbox along with available options should be displayed.",
//													"<div><b>*</b> Textbox along with available options are displayed.",
//													"'Workflow Type' select dropdown");
//
//											sendKeys(workFlowType_textBox, "Enter valid data into the textbox.", testdata.get("workflowType"),
//													"Entered data should be displayed in the textbox.", "Workflow Type", "Workflow Type");
//											click4(initiatorOption_WorkFlowType,
//													"<div><b>*</b> The selected option should be displayed against Workflow Type.",
//													"<div><b>*</b> The selected option is displayed against Workflow Type.",
//													"Initiator option");
//
//											click2(viewExistingBtn, "Click on View Existing Button.",
//													"<div><b>*</b> View Existing Button should be clicked.</div>"
//															+ "<div><b>*</b> E-Form window should be displayed.</div>",
//													"View Existing Button.</div>" + "<div><b>*</b> E-Form window is displayed.</div>",
//													"View Existing Button");
//											TimeUtil.mediumWait();
//											driver.switchTo().frame(0);
//											TimeUtil.mediumWait();
//											TimeUtil.mediumWait();
////				                          highLightEle(driver, eform_View_Heading, "eformTable_heading", test);
//											highLightEle(driver, clientSearch_button, "eformTable_heading", test);
//											if (clientSearch_TextBox.isDisplayed()) {
//												sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//														testdata.get("invaliddata"),
//														"Entered data should be displayed in the 'Search This Page' search textbox.",
//														"Unique Code", "Unique Code");
//												sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//														"check_CFT_001",
//														"Entered data should be displayed in the 'Search This Page' search textbox.",
//														"Unique Code", "Unique Code");
//											} else {
//
//												click2(clientSearch_button, "Click on Search This Page icon.",
//														CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//														"Search This Page icon");
//												sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//														testdata.get("invaliddata"),
//														"Entered data should be displayed in the 'Search This Page' search textbox.",
//														"Unique Code", "Unique Code");
//												sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//														"check_CFT_001",
//														"Entered data should be displayed in the 'Search This Page' search textbox.",
//														"Unique Code", "Unique Code");
//											}
//											highLightEle(driver, advancedSearch_Button, "eformTable_heading", test);
//											highLightEle(driver, btnTotalRecord, "eformTable_heading", test);
//											highLightEle(driver, crossButton, "eformTable_heading", test);
//											highLightEle(driver, lbl_RecordsPerPage, "eformTable_heading", test);
//											highLightEle(driver, recordsPerPage_txtBox, "eformTable_heading", test);
//											highLightEle(driver, lbl_PageNo, "eformTable_heading", test);
//											highLightEle(driver, pageNo_txtBox, "eformTable_heading", test);
//											highLightEle(driver, lbl_SearchBy, "eformTable_heading", test);
//											highLightEle(driver, searchBy_Dropdown, "eformTable_heading", test);
//											click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//													"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//															+ "Top 250 Records,  Code Caption , Description Caption and "
//															+ "Initiated Between should be displayed.</div>",
//													"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//															+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//													"Search By Dropdown");
//											click2(dd_Top250Records, "Click on Top 250 Recors option.",
//													CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
//													"Top 250 Records option");
//											click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//													CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//											click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//													CommonStrings.TotalRecordCountButton_AC.getValue(),
//													CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//											highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//											click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//													CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//													CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//											click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//													"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//															+ "Top 250 Records,  Code Caption , Description Caption and "
//															+ "Initiated Between should be displayed.</div>",
//													"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//															+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//													"Search By Dropdown");
//											click2(dd_Uniquecode, "Click on Code Caption option.",
//													"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//													"Code Caption option and textbox is displayed.", "Code Caption option");
//											sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
//													"Entered data should be displayed in the textbox.", "Unique Code", "Unique Code");
//											highLightEle(driver, apply_button, "btnApplyApp", test);
//											click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//													CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//											click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//													CommonStrings.TotalRecordCountButton_AC.getValue(),
//													CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//											highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//											click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//													CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//													CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//
//											click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//													"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//															+ "Top 250 Records,  Code Caption , Description Caption and "
//															+ "Initiated Between should be displayed.</div>",
//													"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//															+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//													"Search By Dropdown");
//											click2(dd_DocumentDescription, "Click on Description Caption option.",
//													"<div><b>*</b> Description Caption option should be clicked "
//															+ "<div><b>*</b> Like textbox should be displayed.",
//													"Description Caption option." + "<div><b>*</b> Like textbox is displayed.",
//													"Description Caption option");
//											sendKeys(description_textbox, "Enter valid data into the Like textbox.", "check_CFT_001",
////																	testData.get("uniqueCode1"),
//													"Entered data should be displayed in the Like textbox.", "Description Caption",
//													"Description Caption");
//											highLightEle(driver, apply_button, "btnApplyApp", test);
//											click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//													CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//											click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//													CommonStrings.TotalRecordCountButton_AC.getValue(),
//													CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//											highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//											click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//													CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//													CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//											click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//													"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//															+ "Top 250 Records,  Code Caption , Description Caption and "
//															+ "Initiated Between should be displayed.</div>",
//													"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//															+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//													"Search By Dropdown");
//
//											click2(dd_InitiatedBetween, "Click on Initiated Between option.",
//													CommonStrings.InitiatedBtw_AC.getValue(),
//													"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
//													"Initiated Between option");
//											click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//													"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
//											selectDateInitiatedBtwn(btnApplyCal);
//											click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//													CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//											click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//													CommonStrings.TotalRecordCountButton_AC.getValue(),
//													CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Record Count icon");
//											highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//											click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//													CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//													CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//											click2(searchBy_Dropdown, "Click on Search By Dropdown.",
//													"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> The options to search with "
//															+ "Top 250 Records,  Code Caption , Description Caption and "
//															+ "Initiated Between should be displayed.</div>",
//													"Search by dropdown.</div><div><b>*</b> The options to search with Top 250 Records,"
//															+ " , Code Caption , Description Caption and Initiated Between are displayed.</div>.</div>",
//													"Search By Dropdown");
//											click2(dd_Uniquecode, "Click on Code Caption option.",
//													"<div><b>*</b> Code Caption option should be clicked and textbox should be displayed.",
//													"Code Caption option and textbox is displayed.", "Code Caption option");
//											sendKeys(uniqueCode_textbox, "Enter valid data into the textbox.", "check_CFT_001",
////																	testData.get("uniqueCode1"),
//													"Entered data should be displayed in the textbox.", "Code Caption", "Code Caption");
//											click2(clientSearch_button, "Click on Search This Page icon.",
//													CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//													"Search This Page icon");
//											sendKeys(clientSearch_TextBox, "Enter valid data into the 'Search This Page' search textbox.",
//													testdata.get("invaliddata"),
//													"Entered data should be displayed in the 'Search This Page' search textbox.", "Unique Code",
//													"Unique Code");
//											highLightEle(driver, apply_button, "btnApplyApp", test);
//											click2(apply_button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//													CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//											click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//													CommonStrings.TotalRecordCountButton_AC.getValue(),
//													CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//											highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//											click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//
//													CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//													CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//											click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
//													"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
//															+ "<div><b>*</b> E-Form-Particulars window should be displayed.</div>",
//													"Record which is displayed based on search criteria."
//															+ "<div><b>*</b> E-Form-Particulars window is displayed.</div>",
//													"Record appeared based on search criteria");
//
//											TimeUtil.mediumWait();
//											highLightEle(driver, eformTitleValue, "eformTitleValue", test);
//											TimeUtil.mediumWait();
//											// highLightEle(driver, codeCaption, "codeCaption", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, descriptionCaption, "descriptionCaption", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, eformType, "eformType.", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, eformtableValue, "eformtableValue", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, reviewApproval, "reviewApproval", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, bodyCountValue, "bodyCountValue", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, columnCaption, "columnCaption", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, columnField, "columnField", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, workflowtype, " workflowtype", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, fieldInformation, "fieldInformation", test);
//											TimeUtil.mediumWait();
//
//											click4(cross_Button_View_Existing,
//													"<div><b>*</b> E-Form-Particulars window should be closed.</div>"
//															+ "<div><b>*</b> E-Form Registration Initiation screen should be displayed.</div>",
//													"<div><b>*</b> E-Form-Particulars window is closed.</div>"
//															+ "<div><b>*</b> E-Form Registration Initiation screen is displayed.</div>",
//													"Cross icon");
//
//											switchToDefaultContent(driver);
//											switchToBodyFrame(driver);
//											click2(submit_Btn, "Click on submit button.",
//													"<div><b>*</b> Submit button should be clicked.</div>"
//															+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
//													"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
//
//											esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
//													"<div><b>*</b>  EformInitiated "
//															+ "Eform:{Unique Code} should be displayed as confirmation message",
//													"<div><b>*</b> Eform Registration initated "
//															+ "Eform:{Unique Code} is displayed as confirmation message");
//											TimeUtil.longwait();
//
//											highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
//											highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//											saveUniqueCode(driver, Confirmationtext);
//											
//											codeCaptionfileattExternalDms = ActionEngine.uniqueCode;
//											System.out.println("main Document value data=" + codeCaptionfileattExternalDms);
//											setMainDocUniqueCode(InitiateCOdecaption = codeCaptionfileattExternalDms);
//											System.out.println("initMainDocUniqueCode=" + InitiateCOdecaption);
//											highLightEle(driver, confirmationHeading, "Confirmation Heading.", test);
//
//											highLightEle(driver, Confirmationtext, "Confirmation Text.", test);
//
//											highLightEle(driver, btnDonePopUp, "Done button", test);
//
//											TimeUtil.mediumWait();
//
//											click2(btnDonePopUp, "Click on Done button.",
//													"<div><b>*</b> Done button should be clicked.</div>"
//															+ "<div><b>*</b> Eform Registration screen should be displayed.</div>",
//													"Done button.</div>" + "<div><b>*</b> Eform Registration screen is displayed</div>",
//													"Done button");
//
//											// Eform audit trails
//
//											TimeUtil.mediumWait();
//											switchToDefaultContent(driver);
//
//											click2(docsiQIcon, "Click on docs-iq Icon.",
//													"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//															+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
//													"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>",
//													"docs-iq Icon");
//
//											highLightEle(driver, eformManagerMenu, "eform manager", test);
//
//											click4(eformManagerMenu,
//													"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
//													"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
//													"Initiate menu");
//
//											highLightEle(driver, auditTrailsMenu, "Initiate", test);
//											click4(auditTrailsMenu,
//													"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b> E-form menu should be available.</div>",
//													"<div><b>*</b> List of Available menus are displayed.</div> <div><b>*</b> Control E-form  menu is available.</div>",
//													"Initiate menu");
//
//											highLightEle(driver, eformMenuAudiTrails, " eformMenuAudiTrails", test);
//
//											click4(eformMenuAudiTrails,
//
//													"<div><b>*</b> eform Menu AudiTrails screen should be displayed.</div>",
//
//													"<div><b>*</b>  eform Menu AudiTrails  screen is displayed.</div>",
//													" eform Menu AudiTrails menu");
//
//											switchToBodyFrame(driver);
//
//											highLightEle(driver, EformLabelAudit, "eform MenuAudiTrailslabel", test);
//
//											click2(btnAdvancedSearch, "Click on Advanced search icon.",
//													CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
//													"Advanced Search button");
//
//											click2(btnAdvancedSearch, "Again Click on Advanced search icon.",
//													CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
//													"Advanced Search button");
//
//											highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//											click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//													CommonStrings.TotalRecordCountButton_AC.getValue(),
//													CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//
//											highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//
//											highLightEle(driver, btnRcrdsCountCls, "btnRcrdsCountCls", test);
//											click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//													CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//													CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//											highLightEle(driver, labelRecordsPerPage, "RecordsPerPage.", test);
//											highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage.", test);
//											highLightEle(driver, labelpageNo, "PageNo.", test);
//											highLightEle(driver, txtBoxPageNo, "TextBox PageNo.", test);
//											highLightEle(driver, labelSearchBy, "SearchBy Label.", test);
//											highLightEle(driver, ddSearchBy, "SearchBy Dropdown.", test);
//
//											click4(ddSearchBy,
//													"<div><b>*</b> List of Available menus should be displayed.</div>"
//															+ " <div><b>*</b> Click on search by Dropdown.</div>",
//													"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//															+ "<b>*</b>  Click on search by Dropdown.</div>",
//													"Search by Dropdown");
//
//											highLightEle(driver, ddAppTopRec, "Search By Top 250 Records .", test);
//											click4(ddAppTopRec,
//													"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should be available.</div>",
//													"<div><b>*</b> Top 250 Records should be displayed.</div> <div><b>*</b> Top 250 Records should vailable.</div>",
//													"Top 250 Records");
//
//											click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//													CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//											click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//													CommonStrings.TotalRecordCountButton_AC.getValue(),
//													CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//											click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//													CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//													CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Records Count Close icon");
//
//											click4(ddSearchBy,
//													"<div><b>*</b> List of Available menus should be displayed.</div>"
//															+ " <div><b>*</b> Click on search by Dropdown.</div>",
//													"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//															+ "<b>*</b>  Click on search by Dropdown.</div>",
//													"Search by Dropdown");
//
//											highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//											click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//													"</div><b>*</b> Code caption text box is displayed.</div>",
//
//													"CodeCaption");
//
//											sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//													testdata.get("invaliddata"),
//													"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//															+ "Records should be displayed based on the search criteria.</div>",
//													"Code caption.</div>", "Codecaption textbox");
//
//											click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//													CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//											TimeUtil.mediumWait();
//
//											click4(ddSearchBy,
//													"<div><b>*</b> List of Available menus should be displayed.</div>"
//															+ " <div><b>*</b> Click on search by Dropdown.</div>",
//													"<div><b>*</b> List of Available menus are displayed.</div> <div>"
//															+ "<b>*</b>  Click on search by Dropdown.</div>",
//													"Search by Dropdown");
//
//											highLightEle(driver, docsearchByCodeCaption, "Search By Code Caption", test);
//
//											click4(docsearchByCodeCaption, "<div><b>*</b> Code caption text box should be displayed.</div>",
//													"</div><b>*</b> Code caption text box is displayed.</div>",
//
//													"CodeCaption");
//
//											//String codeCaptionfileattExternalDMS = Register_Eform_320V.codeCaptionfileattExternalDms;
//
//											sendKeys(controlnametextbox, "<div><b>*</b> Enter valid Control name into ‘codecaption’ textbox.",
//													Register_Eform_320V.codeCaptionfileattExternalDms,
//													"<div><b>*</b> Code caption Should be entered.</di><div><b>*</b>"
//															+ "Records should be displayed based on the search criteria.</div>",
//													"Code caption.</div>", "Codecaption textbox");
//
//											click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//													CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//											click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//													CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//													"Search this page icon");
//											sendKeys(txtBxSearchThisPage,
//													"<div><b>*</b> Enter in invalid Task name into ‘Search this Page’ textbox.",
//													testdata.get("invaliddata"),
//													"<div><b>*</b> Task name Should be entered.</di><div><b>*</b> Records displayed based on the search criteria should be displayed.</div>",
//													"TaskName.</div>", "Search this page textbox");
//											sendKeys(txtBxSearchThisPage,
//													"<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",Register_Eform_320V.codeCaptionfileattExternalDms,
//													"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//													"Uniquecode.</div>", "Search this page textbox");
//											click2(buttonClientSearch, "Click on 'Search this Page' icon.",
//													CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//													"Search this page icon");
//
//											highLightEle(driver, slectingCodecaption, "Click on Codecaption.", test);
//
//											click2(slectingCodecaption, "Click on codecaption.",
//													"<div><b>*</b> Code caption should be clicked.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen should be displayed.</div>",
//													"Eform Audit Trails.</div><div><b>*</b> Eform Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
//													"Eform Audit Trails");
//
//											TimeUtil.leastShortWait();
//											driver.switchTo().frame(0);
//
//											highLightEle(driver, Eformauditlbl, "Eform Audit Trails - Audit Trails Label", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, lblRegValue, "lblRegValue", test);
//											TimeUtil.mediumWait();
//											highLightEle(driver, eformTitleAud, "eform title", test);
//											TimeUtil.mediumWait();
//
//											verifyExactCaption(eformTitleAud,testdata.get("eformtitleexternaldms") + s8, "eform title");
//											TimeUtil.mediumWait();
//											highLightEle(driver, codeCaptionAudit, "code caption", test);
//											TimeUtil.mediumWait();
//											verifyExactCaption(codeCaptionAudit,testdata.get("codeCaptionexternaldms") + s8, "code caption");
//											TimeUtil.mediumWait();
//											highLightEle(driver, descrptionaptionAudit, "Description caption", test);
//											TimeUtil.mediumWait();
////												verifyExactCaption(descrptionaptionAudit, testdata.get("DescrptionCaption") + s, "Description caption");
////												  TimeUtil.mediumWait();
//											highLightEle(driver, eformTypeAudit, "eform type", test);
//											TimeUtil.mediumWait();
////												verifyExactCaption(eformTypeAudit, testdata.get("eformtype"), "eform type");
////												  TimeUtil.mediumWait();
//
//											highLightEle(driver, eformTableAudit, "eform Table", test);
//											TimeUtil.mediumWait();
////												verifyExactCaption(eformTableAudit, testdata.get("eformtype"), "eform Table");
////												  TimeUtil.mediumWait();
//											highLightEle(driver, reviewApprovalAudit, "Review Approval Workflow", test);
//											TimeUtil.mediumWait();
//											verifyExactCaption(reviewApprovalAudit, testdata.get("ReviewApproval"), "Review Approval Workflow");
//											TimeUtil.mediumWait();
//
//											highLightEle(driver, columnFieldAudit, "Column field", test);
//											TimeUtil.mediumWait();
//
////												verifyExactCaption(columnFieldAudit, testdata.get("eformtype"), "Column field");
////												  TimeUtil.mediumWait();
//											
//
//											highLightEle(driver, fileattAudit, "file attach", test);
//											TimeUtil.mediumWait();
//
//											verifyExactCaption(fileattAudit, testdata.get("fileattach"), "fileattach");
//											TimeUtil.mediumWait();
//
//											highLightEle(driver, workflowTypeAudit, "workflowtype", test);
//											TimeUtil.mediumWait();
//
//											verifyExactCaption(workflowTypeAudit, testdata.get("workflowType-e"), "workflow type");
//
//											TimeUtil.mediumWait();
//											scrollToViewElement(lblFinalStatusRe_initiate);
//
//											highLightEle(driver, lblFinalStatusRe_initiate, "lblFinalStatusRe_initiate", test);
//
//											highLightEle(driver, lblEvents, "lblEvents", test);
//
//											highLightEle(driver, lblInitiated, "lblIntiated", test);
//
//											highLightEle(driver, initiated, initiated.getText(), test);
//
//											verifyExactCaption(initiated, CommonStrings.INIT_ACTIONBY.getValue(), "Initiated by ");
//
//											highLightEle(driver, initiatedOn, initiatedOn.getText(), test);
//
//											verifyCaptionContains(initiatedOn, currentTaskAudiitTrails, "Date");
//											highLightEle(driver, RemarksReasons, "remarksReasons", test);
//
//											verifyCaptionContains(RemarksReasons, CommonStrings.BLANK_REMARK.getValue(), "RemarksReasons");
//
//											highLightEle(driver, noOFAppReq, "noOFApp", test);
//
//											verifyExactCaption(noOFAppReq, CommonStrings.NoOF_APPROVALS_REQUIREDAS0.getValue(), "No of Approval Required ");
//
//											highLightEle(driver, noOFAppCom, "noOFApp", test);
//
//											verifyExactCaption(noOFAppCom, CommonStrings.NoOF_APPROVALS_COMPLETEDAS0.getValue(), "No of Approval Completed ");
//											
//											
//
//											click4(closeButton,
//													"<div><b>*</b> Eform Audit Trails should be displayed.</div>"
//															+ " <div><b>*</b>Eform Audit Trails.</div>",
//													"<div><b>*</b> Eform Audit Trails are displayed.</div> <div>"
//															+ "<b>*</b>Eform Audit Trails.</div>",
//													"Eform Audit Trails");
										
															
															
														
														}
													}
													
												
											
											
										
										
									
								
														
						
						
					
					

}
