package com.Automation.configuration.pages.Generic_template_Flows;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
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

public class Uploading_Word_Or_Pdf_Document_At_GenericTemplate extends ActionEngine {
	JavascriptExecutor js = (JavascriptExecutor) driver;
	String Header;
	String Footer;
	String Format;
	String header_UniqueCode;
	String Format_value;
	ESign esign = PageFactory.initElements(driver, ESign.class);

	// << Select >>
	public static String initUniquecode = "";

//	public static String initMainUniquecode = "";

	public static String getUniqueCode() {
		return initUniquecode;
	}

	public static void setUniquecode(String documentTitleUniqueCodeval) {
		initUniquecode = documentTitleUniqueCodeval;
	}

//- main Document Code
	public static String initMainDocUniqueCode1 = "";

	String mainDocUniqueCode1;

	public static String getMainDocUniqueCode1() {// Accessor
		return initMainDocUniqueCode1;
	}

	public static void setMainDocUniqueCode1(String mainDocUniqueCode1) {// Mutator
		initMainDocUniqueCode1 = mainDocUniqueCode1;
//			System.out.println("=="+docTitleText);
	}

	public static String initMainDocUniqueCode_Footer2 = "";

	String mainDocUniqueCode_Footer2;

	public static String getMainDocUniqueCode_Footer2() {// Accessor
		return initMainDocUniqueCode_Footer2;
	}

	public static void setMainDocUniqueCode2(String mainDocUniqueCode_Footer2) {// Mutator
		initMainDocUniqueCode_Footer2 = mainDocUniqueCode_Footer2;
//			System.out.println("=="+docTitleText);
	}

	public static String initMainDocUniqueCode3 = "";

	String mainDocUniqueCode3;

	public static String getMainDocUniqueCode3() {// Accessor
		return initMainDocUniqueCode3;
	}

	public static void setMainDocUniqueCode3(String mainDocUniqueCode3) {// Mutator
		initMainDocUniqueCode3 = mainDocUniqueCode3;
//			System.out.println("=="+docTitleText);
	}

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::td[1]/child::a")
	WebElement hyperlink_Preview;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	// Selecting Document Audit trails
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = "//ul[@id='DMS_Configuration']/preceding-sibling::a")
	WebElement configuration_Menu;

	@FindBy(xpath = "//ul[@id='DMS_Configuration_Initiate']/preceding-sibling::a")
	WebElement initiate_Menu;

	@FindBy(xpath = "//a[@id='DMS_Configuration_Initiate_MENU0120' and text()='Generic Template']")
	WebElement genericTemplate_Menu;

	@FindBy(xpath = "//span[@id='select2-ENBHeaderFooter_HeaderFooterType-container']")
	WebElement templateType_Dropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement templateType_Textbox;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_HeaderFooterType-results']/li")
	WebElement header_dd;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_HeaderFooterType-results']/li")
	WebElement footer_dd;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_HeaderFooterType-results']/li")
	WebElement format_dd;

	@FindBy(xpath = "//input[@id='ENBHeaderFooter_HeaderFooterDesc']")
	WebElement title_Textbox;

	@FindBy(xpath = "//input[@id='ENBHeaderFooter_HeaderFooterCode']")
	WebElement templateId_Textbox;

	@FindBy(xpath = "(//button[@class='caliber-button-tertiary existingList'])[2]/preceding-sibling::button")
	WebElement submit_Button;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button[@class='caliber-button-tertiary existingList']")
	WebElement viewExisting_Button;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnClientSearch;

	// advanced search buttontemplateId_Textbox
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement txtBoxRecPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement txtBoxPageNo;

	// search by label
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// search by Drop down
	@FindBy(xpath = "//span[@id='select2-SearchType-container']/parent::span")
	WebElement ddSearchBy;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[1]")
	WebElement dd_TopRecords250;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[2]")
	WebElement dd_TemplateId;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[3]")
	WebElement dd_Title;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[4]")
	WebElement dd_InitiatedBetween;

	@FindBy(xpath = LocatorsRepository.btnApply_Calendar_Date)
	WebElement btnApply_Calendar_Date;

	@FindBy(xpath = LocatorsRepository.btnCalendar_Icon)
	WebElement btnCalendar_Icon;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement templateId_Textbox_dd;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement Title_TextBox_dd;

	@FindBy(xpath = "//button[text()='Apply' and @class='caliber-button-primary']")
	WebElement apply_Button;

	@FindBy(xpath = "//input[@id='PreviewBtnV1']")
	WebElement preview_Button;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[2]/div[1]/div[1]/div[1]/span[1]")
	WebElement preview_CrossButton;

	@FindBy(xpath = "//span[@class='popup-close-button iframe-popup-close-button']")
	WebElement gT_Particulars_closeButton;

	@FindBy(xpath = "//button[@id='btnModal_ENBHeaderFooter_PdfTblGen']")
	WebElement pdfGenerator_AddItemButton;

	@FindBy(xpath = "//span[@id='ENBHeaderFooter_PdfTblGenbtnClientSearch']")
	WebElement clientSearch_PdfGen;

	@FindBy(xpath = "//input[@placeholder='Search This Page']")
	WebElement searchThisPage_TextBox;

	@FindBy(xpath = "//span[@id='ENBHeaderFooter_PdfTblGenbtnAdvSearch']")
	WebElement advancedSearch_PdfGen;

	@FindBy(xpath = "//span[@id='ENBHeaderFooter_PdfTblGen_CloseBtn']")
	WebElement crossButton_PdfGen;

	@FindBy(xpath = "//span[@id='select2-ENBHeaderFooter_PdfTblGen_selectDdl-container']")
	WebElement searchByDropDown_PdfGen;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_PdfTblGen_selectDdl-results']/li[1]")
	WebElement uniqueCode_dd;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_PdfTblGen_selectDdl-results']/li[2]")
	WebElement description_dd_PdfGen;

	@FindBy(xpath = "//input[@id='ENBHeaderFooter_PdfTblGen_FindTxt']")
	WebElement uniqueCode_TextBox_PdfGen;

	@FindBy(xpath = "//input[@id='ENBHeaderFooter_PdfTblGen_RecordLimit']")
	WebElement recordLimit_Textbox_PdfGen;

	@FindBy(xpath = "//input[@id='ENBHeaderFooter_PdfTblGen_DisplayBtn']")
	WebElement applyButton_PdfGen;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::td[1]/input")
	WebElement radioButton_PdfGen;

	@FindBy(xpath = "//button[@id='ENBHeaderFooter_PdfTblGen_cancelBtn']")
	WebElement cancelButton_PdfGen;

	@FindBy(xpath = "//button[@id='ENBHeaderFooter_PdfTblGen_selectBtn']")
	WebElement addButton_PdfGen;

	@FindBy(xpath = "//label[@for='Type_1' and text()='PDF']")
	WebElement type_PDF;

	@FindBy(xpath = "//label[@for='Type_2' and text()='WORD']")
	WebElement type_WORD;

	@FindBy(xpath = "//div[@class='file-select']/label[@for='FormatFile']")
	WebElement chooseUpldFile;

	@FindBy(xpath = "//button[@id='btnModal_ENBHeaderFooter_CopyFromExisting']")
	WebElement addItemButton_CopyFromExistingTemplate;

	@FindBy(id = "ENBHeaderFooter_CopyFromExistingbtnClientSearch")
	WebElement searchThisPageIcon_CET;

	@FindBy(id = "ENBHeaderFooter_CopyFromExistingbtnAdvSearch")
	WebElement advancedSearchIcon_CET;

	@FindBy(xpath = "//input[@placeholder='Search This Page']")
	WebElement searchThisPg_Textbx_CET;

	@FindBy(xpath = "//span[@id='select2-ENBHeaderFooter_CopyFromExisting_selectDdl-container']/following-sibling::span")
	WebElement searchByDrpDwn_CET;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_CopyFromExisting_selectDdl-results']/child::li[1]")
	WebElement templateID_CET;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_CopyFromExisting_selectDdl-results']/child::li[2]")
	WebElement title_CET;

	@FindBy(id = "ENBHeaderFooter_CopyFromExisting_FindTxt")
	WebElement findTxtbox_CET;

	@FindBy(id = "ENBHeaderFooter_CopyFromExisting_DisplayBtn")
	WebElement applyButton_CET;

	@FindBy(xpath = "//button[@id='ENBHeaderFooter_CopyFromExisting_selectBtn']")
	WebElement addButton_CET;

	@FindBy(xpath = "//span[@class='popup-value-item-close ENBHeaderFooter_HeaderFormat remove-singlepopup']")
	WebElement deselct_CET_HF;

	@FindBy(xpath = "//span[@class='popup-value-item-close ENBHeaderFooter_FooterFormat remove-singlepopup']")
	WebElement deselct_CET_FF;

	@FindBy(xpath = "//span[@class='popup-value-item-close ENBHeaderFooter_HeaderFormatremove-singlepopup']")
	WebElement deselct_Mod_HF;

	@FindBy(xpath = "//span[@class='popup-value-item-close ENBHeaderFooter_FooterFormatremove-singlepopup']")
	WebElement deselct_Mod_FF;

	@FindBy(xpath = "//button[@id='btnModal_ENBHeaderFooter_HeaderFormat']")
	WebElement addItemButton_HeaderFormat;

	@FindBy(xpath = "//span[@id='select2-ENBHeaderFooter_HeaderFormat_selectDdl-container']/following-sibling::span")
	WebElement searchByDrpDwn_HF;

	@FindBy(id = "ENBHeaderFooter_HeaderFormatbtnClientSearch")
	WebElement searchThisPg_Icon_HF;

	@FindBy(id = "ENBHeaderFooter_HeaderFormatbtnAdvSearch")
	WebElement advancedSearch_HF;

	@FindBy(id = "ENBHeaderFooter_HeaderFormat_CloseBtn")
	WebElement crossIcon_HF;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_HeaderFormat_selectDdl-results']/child::li[1]")
	WebElement templateID_HF;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_HeaderFormat_selectDdl-results']/child::li[2]")
	WebElement title_HF;

	@FindBy(id = "ENBHeaderFooter_HeaderFormat_FindTxt")
	WebElement find_TxtBox_HF;

	@FindBy(id = "ENBHeaderFooter_HeaderFormat_DisplayBtn")
	WebElement applyButton_HF;

	@FindBy(id = "ENBHeaderFooter_HeaderFormat_selectBtn")
	WebElement addButton_HF;

	@FindBy(xpath = "//div[@id='PreviewModal']//div[@role='document']//div[@class='modal-content']//div//span[@id='PreviewCloseBtn']")
	WebElement previewClose_HF;

	@FindBy(xpath = "//button[@id='btnModal_ENBHeaderFooter_FooterFormat']")
	WebElement addItemButton_FooterFormat;

	@FindBy(xpath = "//span[@id='select2-ENBHeaderFooter_FooterFormat_selectDdl-container']/following-sibling::span")
	WebElement searchByDrpDwn_FF;

	@FindBy(id = "ENBHeaderFooter_FooterFormatbtnClientSearch")
	WebElement searchThisPg_Icon_FF;

	@FindBy(id = "ENBHeaderFooter_FooterFormatbtnAdvSearch")
	WebElement advancedSearch_FF;

	@FindBy(id = "ENBHeaderFooter_FooterFormat_CloseBtn")
	WebElement crossIcon_FF;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_FooterFormat_selectDdl-results']/child::li[1]")
	WebElement templateID_FF;

	@FindBy(xpath = "//ul[@id='select2-ENBHeaderFooter_FooterFormat_selectDdl-results']/child::li[2]")
	WebElement title_FF;

	@FindBy(id = "ENBHeaderFooter_FooterFormat_FindTxt")
	WebElement find_TxtBox_FF;

	@FindBy(id = "ENBHeaderFooter_FooterFormat_DisplayBtn")
	WebElement applyButton_FF;

	@FindBy(id = "ENBHeaderFooter_FooterFormat_selectBtn")
	WebElement addButton_FF;

	@FindBy(xpath = "//label[@for='OverrideDocMargin_1' and text()='Yes']")
	WebElement overrideDocumentMargin_Yes;

	@FindBy(xpath = "//label[@for='OverrideDocMargin_0' and text()='No']")
	WebElement overrideDocumentMargin_No;

	@FindBy(xpath = "//label[@for='AllowEditing_1' and text()='Yes']")
	WebElement allowEditMarg_Yes;

	@FindBy(xpath = "//label[@for='AllowEditing_0' and text()='No']")
	WebElement allowEditMarg_No;

	@FindBy(xpath = "//ul[@id='DMS_Configuration_Modify']/preceding-sibling::a")
	WebElement menu_Modification;

	@FindBy(xpath = "//ul[@id='DMS_Configuration_Modify']/descendant::a[@id='DMS_Configuration_Modify_MENU0120']")
	WebElement menu_GenericTemplate_Mod;

	@FindBy(xpath = "//textarea[@id='ENBHeaderFooter_Remarks']")
	WebElement remarksReasonsTextBox;

	@FindBy(id = "btnModal_ENBHeaderFooter_Remarks")
	WebElement addHyperLink;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement btnSearchIcon;

	@FindBy(id = "ENBHeaderFooter_RemarksbtnClientSearch")
	WebElement btnSearchIcon_Mod;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnClose;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement lblResonsOrRemarksStandReasonsOrRemarks;

	// Approved label
	@FindBy(xpath = "//input[@data-ucode='Approved']/.")
	WebElement lblapproved;

	// Approved radio button
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement rdoApproved;

	// Remarks cancel button
	@FindBy(id = "Remarks_cancelBtn")
	WebElement btnRemarksCancel;

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	@FindBy(id = "ENBHeaderFooter_Remarks_selectBtn")
	WebElement btnAddRemarks_Mod;

	@FindBy(xpath = "/html[1]/descendant::body[@class='cke_editable cke_editable_themed cke_contents_ltr cke_show_borders']/parent::html")
	WebElement mailConfig_Textbox;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button")
	WebElement submitButton_Mod;

	@FindBy(xpath = "//ul[@id='DMS_Configuration_Status Change']")
	WebElement statusChange_Menu;

	@FindBy(xpath = "//a[@id='DMS_Configuration_Status Change_MENU0120']")
	WebElement genericTemplate_MenuStatCh;

	@FindBy(xpath = "//button[text()='Active']")
	WebElement active_Button;

	@FindBy(xpath = "//button[text()='Inactive']")
	WebElement inactive_Button;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement satuschnage_MainHeading;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_TemplateName']/following-sibling::span")
	WebElement templateType_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_HeaderFooterCode']/following-sibling::span")
	WebElement templateID_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_HeaderFooterDesc']/following-sibling::span")
	WebElement title_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_TypeName']/following-sibling::span")
	WebElement type_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_FormatIndexId']/following-sibling::span")
	WebElement format_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_OverrideDocMarginType']/following-sibling::span")
	WebElement overRide_Doc_Marg_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_AllowEditingRblType']/following-sibling::span")
	WebElement allow_edit_Marg_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_HeaderFormatCode']/following-sibling::span")
	WebElement header_format_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_FooterFormatCode']/following-sibling::span")
	WebElement footer_format_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_TopMargin']/following-sibling::div/child::span")
	WebElement top_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooter_TopMargin']/following-sibling::input")
	WebElement top_Value2;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_LeftMargin']/following-sibling::span")
	WebElement left_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooter_LeftMargin']/following-sibling::input")
	WebElement left_Value2;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_BottomMargin']/following-sibling::span")
	WebElement bottom_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooter_BottomMargin']/following-sibling::input")
	WebElement bottom_Value2;

	@FindBy(xpath = "//label[@id='RightLbl']/following-sibling::span")
	WebElement right_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooter_RightMargin']/following-sibling::input")
	WebElement right_Value2;

	@FindBy(xpath = "//label[@id='HeaderFromTopLbl']/following-sibling::span")
	WebElement headerFromTop_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooter_HeadeerfromTopMargin']/following-sibling::input")
	WebElement headerFromTop_Value2;

	@FindBy(xpath = "//label[@id='FooterFromTopLbl']/following-sibling::span")
	WebElement footerFromTop_Value;

	@FindBy(xpath = "//label[@for='ENBHeaderFooter_FooterFromBottomMargin']/following-sibling::input")
	WebElement footerFromTop_Value2;

	@FindBy(xpath = "//label[@id='ENBHeaderFooter_Pagetype']/following-sibling::span")
	WebElement pageSizeValue;

	@FindBy(xpath = "//label[@for='ENBHeaderFooterV1_PagetypeName']/following-sibling::span")
	WebElement pageSizeValue_AT;

	@FindBy(xpath = "//select[@id='ENBHeaderFooter_Pagetype']/following-sibling::span")
	WebElement pageSizeValue2;

	@FindBy(xpath = "//input[@id='PreviewBtnV1']")
	WebElement preview_Button_statCh;

	@FindBy(xpath = "//label[text()='Current Status']/following-sibling::div/child::span")
	WebElement currentStatus_Value;

	@FindBy(xpath = "//label[text()='Change Status To']/following-sibling::div/child::span")
	WebElement chngStatTo_Value;

	@FindBy(xpath = "//a[@id='btnModal_Remarks']")
	WebElement hyperLink_Add;

	// -------------------------------Audit Trails---------------------------

	@FindBy(xpath = "//ul[@id='DMS_Configuration_Transfer']/parent::li/following-sibling::li/child::a[text()='Audit Trails']")
	WebElement auditTrails_Menu;

	@FindBy(xpath = "(//input[@class='caliber-option-tile-option'])[2]/following-sibling::label/child::div")
	WebElement modificationButton_AT;

	@FindBy(xpath = "//button[@id='AuditEventModal_View']")
	WebElement button_proceed_AT;

	@FindBy(xpath = "//a[@id='DMS_Configuration_Audit Trails_MENU0120']")
	WebElement genericTemplateMenu_AT;

	@FindBy(xpath = "//h6[@class='status_heading']")
	WebElement finalstatus;

	@FindBy(xpath = "//span[text()='Events']")
	WebElement events;

	// initiated label
	@FindBy(xpath = "//span[@class='roundcolor']/following-sibling::p")
	WebElement lblInitiated;

	// initiated by (name) label
	@FindBy(xpath = "//p[@class='status-message']/following-sibling::p[1]")
	WebElement lblInitiatedBy;

	// initiated on (date and time) label
	@FindBy(xpath = "//p[@class='status-message']/following-sibling::p[2]")
	WebElement lblInitiatedOn;

	@FindBy(xpath = "//span[@class='event-span event-text']")
	WebElement remarksreasons;

	@FindBy(xpath = "//span[@class='event-span event-text']/following-sibling::p")
	WebElement remarksreasonstext;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]")
	WebElement lblApproved_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[1]")
	WebElement lblApproved_By1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[2]")
	WebElement lblTime_approved1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::span")
	WebElement lblRemarks_Approved1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[3]")
	WebElement lblsugg_approved;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[1]")
	WebElement lbl_ValNoOfApprovalRequird1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]")
	WebElement lbl_ValNoOfApprovalRequird1_2;

	@FindBy(xpath = "//div[@class='audit-revision-region-main']/span[1]")
	WebElement revisionNo;

	@FindBy(xpath = "//div[@class='audit-revision-region-main']/span[2]")
	WebElement registration;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement crossButtonAuditTrails;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[2]")
	WebElement frame;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement auditTrails_Close_Icon;

	// ---------------------------Document Type----------------

	@FindBy(xpath = "//a[@id='DMS_Configuration_Modify_MENU0112']")
	WebElement documentType_menu;

	@FindBy(xpath = "//h6[text()='Preparation Configurations']")
	WebElement preparation_Configurations;

	@FindBy(xpath = "//div[@id='DocumentType_FormatCodeDiv']/child::div/child::span[2]")
	WebElement formatCrossButton;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_Format']")
	WebElement format_Additem_Button;

	@FindBy(xpath = "//span[@id='select2-DocumentType_Format_selectDdl-container']")
	WebElement searchByDropdown;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_Format_selectDdl-results']/child::li[1]")
	WebElement dd_TemplateID_DT;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_Format_selectDdl-results']/child::li[2]")
	WebElement dd_Title_DT;

	@FindBy(xpath = "//input[@id='DocumentType_Format_FindTxt']")
	WebElement find_Textbox_DT;

	@FindBy(xpath = "//input[@id='DocumentType_Format_DisplayBtn']")
	WebElement applyButton_DT;

	@FindBy(xpath = "//button[@id='DocumentType_Format_selectBtn']")
	WebElement addButton_DT;

	@FindBy(xpath = "//textarea[@id='DocumentType_Remarks']")
	WebElement textBox_RemarksReasons_DT;

	@FindBy(xpath = "//a[@id='btnModal_DocumentType_Remarks']")
	WebElement addHyperLink_DT;

	@FindBy(xpath = "//div[@id='ListTabStd_wrapper']/descendant::tbody/tr[1]/td[1]/input")
	WebElement selectRemarks;

	@FindBy(id = "DocumentType_Remarks_selectBtn")
	WebElement addButton_Remarks_DT;

	@FindBy(xpath = "//button[@id='btnSubmit_1']")
	WebElement submit_DT;

	@FindBy(id = "DocumentType_RemarksbtnClientSearch")
	WebElement btnSearchIcon_DT;

	// upload word...............

	@FindBy(xpath = "//input[@id='FormatFile']")
	WebElement gen_Upload;

	public void genericTemplateRegistration(HashMap<String, String> testData) throws Throwable {
		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(6);
			setUniquecode(Header = CommonStrings.Header.getValue() + "_YD" + s);
			setUniquecode(Footer = CommonStrings.Footer.getValue() + "_YD" + s);
			setUniquecode(Format = CommonStrings.Format.getValue() + "_YD" + s);

		}
		for (int i = 1; i <= 3; i++) {
			TimeUtil.shortWait();
			waitForElementVisibile(docsiQIcon);
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Configuration menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Configuration menu is displayed.</div>", "docs-iq Icon");

			click2(configuration_Menu, "Click on Configuration Menu.",

					"<div><b>*</b> Configuration Menu should be clicked.</div>"
							+ "<div><b>*</b> List of menus should be displayed.</div>"
							+ "<div><b>*</b> Initiate menu should be displayed.</div>",
					"Configuration Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
							+ "<div><b>*</b> Initiate menu is displayed.</div>",
					"Configuration Menu");
			click2(initiate_Menu, "Click On Initiate Menu.",

					"<div><b>*</b> Initiate Menu should be clicked.</div>"
							+ "<div><b>*</b> List of menus should be displayed.</div>"
							+ "<div><b>*</b> Generic Template menu should be displayed.</div>" + "</br>",
					"Initiate Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
							+ "<div><b>*</b> Generic Template menu is displayed.</div>",
					"Initiate Menu");
			click4(genericTemplate_Menu,
					"<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>",
					"<div><b>*</b> Generic Template Registration Initiation screen is displayed.</div>",
					"Generic Template menu");
			switchToBodyFrame(driver);
//		String templateType = templateType_Dropdown.getText();
//		if (templateType.equals("<< Select >>")) {
			click4(templateType_Dropdown,
					"<div><b>*</b> The options to select the templete type should be displayed.</div>",
					"<div><b>*</b> The options to select the templete type should are displayed.</div>",
					"Template Type Dropdown");
			if (i == 1) {
				sendKeys(templateType_Textbox, "Enter valid Template Type into textbox.",
						CommonStrings.Header.getValue(), "Entered  Template Type should be displayed in the textbox.",
						"Template Type", "Template Type");
				TimeUtil.shortWait();
				click4(header_dd, "", "", "Header Option");

				click2(viewExisting_Button, "Click on View Existing button.",
						"<div><b>*</b> View Existing button should be clicked.</div>"
								+ "<div><b>*</b> Generic Template  screen should be displayed.",
						"View Existing button" + "<div><b>*</b> Generic Template screen is displayed.",
						"View Existing button");
				TimeUtil.shortWait();
				driver.switchTo().frame(1);
				TimeUtil.shortWait();
				TimeUtil.shortWait();
				highLightEle(driver, btnClientSearch, "Top250 Records Dropdown", test);
				click2(ddSearchBy, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked.</div>"
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between should be displayed.</div>",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between are displayed.</div>",
						"Search By Dropdown");
				click2(dd_TopRecords250, "Click on Top 250 Records option.",
						"Top 250 Records option should be clicked.", "Top 250 Records option.</div>",
						"Top 250 records option");
				click2(apply_Button, "Click on Apply button.",
						"<div><b>*</b> Apply button should be clicked.</div>"
								+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
						"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
						"Apply button");
				click2(btnTotalRecord, "Click on Total Records Count icon.",
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//						highlightDisplayedElementsInRow();
				click2(ddSearchBy, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked.</div>"
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between should be displayed.</div>",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between are displayed.</div>",
						"Search By Dropdown");
				click2(dd_TemplateId, "Click on Template ID option.", "Template ID(s) option should be clicked.",
						"Template ID option.</div>", "Template ID option");
				sendKeys(templateId_Textbox_dd, "Enter valid data into the textbox.", testData.get("templateID"),
						"Entered data should be displayed in the textbox.", "Template ID", "Template ID");
				click2(apply_Button, "Click on Apply button.",
						"<div><b>*</b> Apply button should be clicked.</div>"
								+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
						"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
						"Apply button");
				click2(btnTotalRecord, "Click on Total Records Count icon.",
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
				click2(ddSearchBy, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked.</div>"
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between should be displayed.</div>",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between are displayed.</div>",
						"Search By Dropdown");
				click2(dd_Title, "Click on Title option.", "Title option should be clicked.", "Title option.</div>",
						"Title option");
				sendKeys(Title_TextBox_dd, "Enter valid data into the textbox.", testData.get("title"),
						"Entered data should be displayed in the textbox.", "Title", "Title");
				click2(apply_Button, "Click on Apply button.",
						"<div><b>*</b> Apply button should be clicked.</div>"
								+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
						"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
						"Apply button");
				click2(btnTotalRecord, "Click on Total Records Count icon.",
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
				click2(ddSearchBy, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked.</div>"
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between should be displayed.</div>",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between are displayed.</div>",
						"Search By Dropdown");
				click2(dd_InitiatedBetween, "Click on Initiated Between option.",
						CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
						"Initiated Between option");
				click2(btnCalendar_Icon, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
						CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
				selectDateInitiatedBtwn(btnApply_Calendar_Date);
				click2(apply_Button, "Click on Apply button.",
						"<div><b>*</b> Apply button should be clicked.</div>"
								+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
						"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
						"Apply button");
				click2(btnTotalRecord, "Click on Total Records Count icon.",
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
				click2(ddSearchBy, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked.</div>"
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between should be displayed.</div>",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with Top 250 Records, Template ID, Title and Initiated Between are displayed.</div>",
						"Search By Dropdown");
				click2(dd_TemplateId, "Click on Template ID option.", "Template ID(s) option should be clicked.",
						"Template ID option.</div>", "Template ID option");
				sendKeys(templateId_Textbox_dd, "Enter valid data into the textbox.", testData.get("templateID"),
						"Entered data should be displayed in the textbox.", "Template ID", "Template ID");
				click2(apply_Button, "Click on Apply button.",
						"<div><b>*</b> Apply button should be clicked.</div>"
								+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
						"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
						"Apply button");
				click2(btnTotalRecord, "Click on Total Records Count icon.",
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
				click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
						CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
						CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
				highLightElement(driver, displayedRecord_1, "displayed Record", test);
				click2(displayedRecord_1, " Click on record which is displayed based on search criteria.",
						"<div><b>*</b> Record which is displayed based on search criteria should be clicked.</div>"
								+ "<div><b>*</b> Generic Template-Particulars screen should be displayed.</div>",
						"Record which is displayed based on search criteria."
								+ "<div><b>*</b> Generic Template-Particulars screen is displayed.</div>",
						"Record appeared based on search criteria");
				click4(preview_Button, "<div><b>*</b> Header preview should be displayed.</div>",
						"<div><b>*</b> Header preview is displayed.</div>", "Preview Button");
				TimeUtil.mediumWait();
				scrollDownMethodUsingForSmallDoc();
				scrollUpMethodUsingForSmallDoc();
				TimeUtil.mediumWait();
				driver.switchTo().parentFrame();
				highLightEle(driver, preview_CrossButton, "cross button", test);
				click2(preview_CrossButton, "Click on Preview close icon.",
						"<div><b>*</b> Preview close icon should be clicked.</div>"
								+ "<div><b>*</b> Header preview should be closed.</div>"
								+ "<div><b>*</b> Generic Template-Particulars window should be displayed.</div>",
						"Preview close icon." + "<div><b>*</b> Header preview is closed.</div>"
								+ "<div><b>*</b> Generic Template-Particulars window is displayed.</div>",
						"Preview close icon");
				driver.switchTo().frame(1);
				click4(gT_Particulars_closeButton,
						"<div><b>*</b> Generic Template-Particulars window should be closed.</div>"
								+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>",
						"<div><b>*</b> Generic Template-Particulars window is closed.</div>"
								+ "<div><b>*</b> Generic Template Registration Initiation screen is displayed.</div>",
						"Close icon");
				switchToDefaultContent(driver);
				switchToBodyFrame(driver);
				sendKeys(title_Textbox, "Enter valid Title into textbox.", Header,
						"Entered Title should be displayed in the textbox.", "Title", "Title");
				sendKeys(templateId_Textbox, "Enter valid Template ID into textbox.", Header,
						"Entered Template ID should be displayed in the textbox.", "Template ID", "Template ID");
				click4(pdfGenerator_AddItemButton,
						"<div><b>*</b> PDF Table Generator List screen should be displayed.</div>",
						"<div><b>*</b> PDF Table Generator List screen is displayed.</div>",
						"Add Item Button of PDF Table Generator");
				click2(clientSearch_PdfGen, "Click on Client Search icon.", CommonStrings.ClientSearch_AC.getValue(),
						CommonStrings.ClientSearch_AR.getValue(), "Client Search icon");
				sendKeys(searchThisPage_TextBox, "Enter valid Data into Search This Page textbox.",
						testData.get("uniqueCode"),
						"Entered  data Type should be displayed in the Search This Page textbox.", "Search This Page",
						"Search This Page");
				click2(advancedSearch_PdfGen, "Click on Advance Search icon.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advanced Search button");
				click2(advancedSearch_PdfGen, "Click on Advance Search icon again.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advanced Search button");
				click2(searchByDropDown_PdfGen, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
						"Search By Dropdown");
				click2(uniqueCode_dd, "Click on Unique Code option.",
						"<div><b>*</b> Unique Code option should be clicked.</div>", "Unique Code option.",
						"Unique Code option");
				sendKeys(uniqueCode_TextBox_PdfGen, "Enter valid Unique Code into Find textbox.",
						testData.get("uniqueCode"), "Entered  Unique Code should be displayed in the Find textbox.",
						"Unique Code", "Unique Code");
				click4(applyButton_PdfGen,
						"<div><b>*</b> Records should be displayed based on the search criteria.</div>",
						"<div><b>*</b> Records are getting displayed based on the search criteria.</div>",
						"Apply button");
//				click2(searchByDropDown_PdfGen, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search By Dropdown should be clicked."
//								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//						"Search By Dropdown."
//								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//						"Search By Dropdown");
//				click2(description_dd_PdfGen, "Click on Unique Code option.",
//						"<div><b>*</b> Unique Code option should be clicked.</div>", "Unique Code option.",
//						"Unique Code option");
//				sendKeys(uniqueCode_TextBox_PdfGen, "Enter valid Description into Find textbox.",
//						testData.get("description_H"), "Entered  Description should be displayed in the Find textbox.",
//						"Description", "Description");
//				click4(applyButton_PdfGen,
//						"<div><b>*</b> Records should be displayed based on the search criteria.</div>",
//						"<div><b>*</b> Records are getting displayed based on the search criteria.</div>",
//						"Apply button");
				click2(radioButton_PdfGen, "Click on radio button.",
						"<div><b>*</b> Radio button should be clicked."
								+ "<div><b>*</b> Add button should be enabled.</div>",
						"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
				click2(addButton_PdfGen, "Click on Add button.",
						"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> Header should be selected.</div>"
								+ "<div><b>*</b> PDF Table Generator List should be closed.</div>",
						"Add button.</div>" + "<div><b>*</b> Header is selected.</div>"
								+ "<div><b>*</b> PDF Table Generator List should be closed.</div>",
						"Add button");
				click2(submit_Button, "Click on submit button.",
						"<div><b>*</b> Submit button should be clicked.</div>"
								+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
						"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
				TimeUtil.shortWait();
				esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_320_YD"),
						"Generic Template Registration Initiated Template ID:"
								+ "{Unique Code} should be displayed as confirmation message",
						"Generic Template Registration Initiated Template ID:"
								+ "{Unique Code} is displayed as confirmation message");
				TimeUtil.longwait(); // String mainDocUniqueCode;
				// save unique code of confirmation text
				saveUniqueCode(driver, txtConfirmationEsignText);
				mainDocUniqueCode1 = ActionEngine.uniqueCode;
				System.out.println("main Document value data=" + mainDocUniqueCode1);
				setMainDocUniqueCode1(initMainDocUniqueCode1 = mainDocUniqueCode1);
				System.out.println("initMainDocUniqueCode1=" + initMainDocUniqueCode1);
				highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
				highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
				header_UniqueCode = initMainDocUniqueCode1;
//						highLightEle(driver, btnDonePopUpRevision, "Done button.", test);
				click2(btnDonePopUp, "Click on Done button.",
						"<div><b>*</b> Done button should be clicked.</div>"
								+ "<div><b>*</b> Blank screen should be displayed.</div>",
						"Done button.</div>" + "<div><b>*</b> Blank screen is displayed</div>", "Done button");
			}

			if (i == 2) {
				sendKeys(templateType_Textbox, "Enter valid Template Type into Find textbox.",
						CommonStrings.Footer.getValue(), "Entered  Template Type should be displayed in the textbox.",
						"Template Type", "Template Type");

				click4(footer_dd, "", "", "Footer Option");
				TimeUtil.shortWait();
//				click4(gT_Particulars_closeButton,
//						"<div><b>*</b> Generic Template-Particulars window should be closed.</div>"
//								+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>",
//						"<div><b>*</b> Generic Template-Particulars window is closed.</div>"
//								+ "<div><b>*</b> Generic Template Registration Initiation screen is displayed.</div>",
//						"Close icon");
//				switchToDefaultContent(driver);
//				switchToBodyFrame(driver);
				sendKeys(title_Textbox, "Enter valid Title into textbox.", Footer,
						"Entered Title should be displayed in the textbox.", "Title", "Title");
				sendKeys(templateId_Textbox, "Enter valid Template ID into textbox.", Footer,
						"Entered Template ID should be displayed in the textbox.", "Template ID", "Template ID");
				click4(pdfGenerator_AddItemButton,
						"<div><b>*</b> PDF Table Generator List screen should be displayed.</div>",
						"<div><b>*</b> PDF Table Generator List screen is displayed.</div>",
						"Add Item Button of PDF Table Generator");
				click2(clientSearch_PdfGen, "Click on Client Search icon.", CommonStrings.ClientSearch_AC.getValue(),
						CommonStrings.ClientSearch_AR.getValue(), "Client Search icon");
				sendKeys(searchThisPage_TextBox, "Enter valid Data into Search This Page textbox.",
						testData.get("uniqueCode"),
						"Entered  data Type should be displayed in the Search This Page textbox.", "Search This Page",
						"Search This Page");
				click2(advancedSearch_PdfGen, "Click on Advance Search icon.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advanced Search button");
				click2(advancedSearch_PdfGen, "Click on Advance Search icon again.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advanced Search button");
				click2(searchByDropDown_PdfGen, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
						"Search By Dropdown");
				click2(uniqueCode_dd, "Click on Unique Code option.",
						"<div><b>*</b> Unique Code option should be clicked.</div>", "Unique Code option.",
						"Unique Code option");
				sendKeys(uniqueCode_TextBox_PdfGen, "Enter valid Unique Code into Find textbox.",
						testData.get("uniqueCode_Footer"),
						"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
				click4(applyButton_PdfGen,
						"<div><b>*</b> Records should be displayed based on the search criteria.</div>",
						"<div><b>*</b> Records are getting displayed based on the search criteria.</div>",
						"Apply button");
//				click2(searchByDropDown_PdfGen, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search By Dropdown should be clicked."
//								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
//						"Search By Dropdown."
//								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
//						"Search By Dropdown");
//				click2(description_dd_PdfGen, "Click on Unique Code option.",
//						"<div><b>*</b> Unique Code option should be clicked.</div>", "Unique Code option.",
//						"Unique Code option");
//				sendKeys(uniqueCode_TextBox_PdfGen, "Enter valid Description into Find textbox.",
//						testData.get("description_Footer"),
//						"Entered  Description should be displayed in the Find textbox.", "Description", "Description");
//				click4(applyButton_PdfGen,
//						"<div><b>*</b> Records should be displayed based on the search criteria.</div>",
//						"<div><b>*</b> Records are getting displayed based on the search criteria.</div>",
//						"Apply button");
				click2(radioButton_PdfGen, "Click on radio button.",
						"<div><b>*</b> Radio button should be clicked."
								+ "<div><b>*</b> Add button should be enabled.</div>",
						"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
				click2(addButton_PdfGen, "Click on Add button.",
						"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> Header should be selected.</div>"
								+ "<div><b>*</b> PDF Table Generator List should be closed.</div>",
						"Add button.</div>" + "<div><b>*</b> Header is selected.</div>"
								+ "<div><b>*</b> PDF Table Generator List should be closed.</div>",
						"Add button");
				click2(submit_Button, "Click on submit button.",
						"<div><b>*</b> Submit button should be clicked.</div>"
								+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
						"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
				TimeUtil.shortWait();
				esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_320_YD"),
						"<div><b>*</b> Document Preparation Registration Approved "
								+ "Unique Code:{Unique Code} should be displayed as confirmation message",
						"<div><b>*</b> Document Preparation Registration Approved "
								+ "Unique Code:{Unique Code} is displayed as confirmation message");
				TimeUtil.shortWait();
				// String mainDocUniqueCode;
				// save unique code of confirmation text
				saveUniqueCode(driver, txtConfirmationEsignText);
				mainDocUniqueCode_Footer2 = ActionEngine.uniqueCode;
				System.out.println("main Document value data=" + mainDocUniqueCode_Footer2);
				setMainDocUniqueCode1(initMainDocUniqueCode_Footer2 = mainDocUniqueCode_Footer2);
				System.out.println("initMainDocUniqueCode_Footer2=" + initMainDocUniqueCode_Footer2);
				highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
				highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
//						highLightEle(driver, btnDonePopUpRevision, "Done button.", test);
				click2(btnDonePopUp, "Click on Done button.",
						"<div><b>*</b> Done button should be clicked.</div>"
								+ "<div><b>*</b> Blank screen should be displayed.</div>",
						"Done button.</div>" + "<div><b>*</b> Blank screen is displayed</div>", "Done button");

			}
			if (i == 3) {
				System.out.println(header_UniqueCode);
				System.out.println(initMainDocUniqueCode_Footer2);
				sendKeys(templateType_Textbox, "Enter valid Template Type into Find textbox.",
						CommonStrings.Format.getValue(), "Entered  Template Type should be displayed in the textbox.",
						"Template Type", "Template Type");

				click4(format_dd, "", "", "Format Option");
				sendKeys(title_Textbox, "Enter valid Title into textbox.", Format,
						"Entered Title should be displayed in the textbox.", "Title", "Title");

				sendKeys(templateId_Textbox, "Enter valid Template ID into textbox.", Format,
						"Entered Template ID should be displayed in the textbox.", "Template ID", "Template ID");
				click4(type_WORD,
						"<div><b>*</b> Format Document label along with 'Choose File'"
								+ " Field should be displayed.</div>",
						"<div><b>*</b> Format Document label along with 'Choose File' Field is displayed.</div>",
						"Word tab");
				FileUploadWithSendKeys(gen_Upload, ConfigsReader.getPropValue("WordUpload100MB"));
				click4(addItemButton_CopyFromExistingTemplate,
						"<div><b>*</b> Generic Template List window should be displayed.</div>",
						"<div><b>*</b> Generic Template List window is displayed.</div>",
						"Add Item button of 'Copy From Existing Template'");
				click2(searchThisPageIcon_CET, "Click on Search This Page icon",
						CommonStrings.SearchThisPageIcon_AC.getValue(), CommonStrings.SearchThisPageIcon_AR.getValue(),
						"Search This Page icon");
				sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.",
						testData.get("templateId_CET"),
						"Entered  Template ID should be displayed in the Search This Page textbox.", "Template ID",
						"Template ID");
				click2(advancedSearchIcon_CET, "Click on Advanced Search icon.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advaced Search icon");
				click2(advancedSearchIcon_CET, "Again click on Advanced Search icon.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advaced Search icon");
				click4(searchByDrpDwn_CET,
						"<div><b>*</b> The options to search with 'Template ID' "
								+ "and 'Title' should be displayed.</div>",
						"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
						"Searchg By DropDown");
				click4(templateID_CET, "", "", "Template ID option");
				sendKeys(findTxtbox_CET, "Enter valid Template ID into Find textbox.", testData.get("templateId_CET"),
						"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
				click2(applyButton_CET, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click4(searchByDrpDwn_CET,
//						"<div><b>*</b> The options to search with 'Template ID' "
//								+ "and 'Title' should be displayed.</div>",
//						"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
//						"Searchg By DropDown");
//				click4(title_CET, "", "", "Title option");
//				sendKeys(findTxtbox_CET, "Enter valid Title into Find textbox.", testData.get("Title_CET"),
//						"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
//				click2(applyButton_CET, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
				click4(radioButton_PdfGen,
						"<div><b>*</b> The required Existing Template should be selected.</div>"
								+ "<div><b>*</b> Add button should be enabled.<div>",
						"<div><b>*</b> The required Existing Template is selected.</div>"
								+ "<div><b>*</b> Add button is enabled.<div>",
						"Radio button");
				click4(hyperlink_Preview, "<div><b>*</b> Preview of Existing Template should be displayed.</div>",
						"<div><b>*</b> Preview of Existing Template is displayed.</div>", "Template ID hyperlink");
				driver.switchTo().parentFrame();
				click4(previewClose_HF,
						"<div><b>*</b> Preview of Existing Template should be closed.</div>"
								+ "<div><b>*</b> Generic Template List window should be displayed.</div>",
						"<div><b>*</b> Preview of Existing Template is closed.</div>"
								+ "<div><b>*</b> Generic Template List window is displayed.</div>",
						"Preview close icon");
				switchToBodyFrame(driver);
				click4(addButton_CET, "<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected template should be displayed under"
						+ " 'Copy From Existing Template' and the related header , footer should be displayed under"
						+ " 'Header Format and 'Footer Format Respectively'",
						"<div><b>*</b> Generic Template List window is closed.</div>"
								+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
								+ "<div><b>*</b> The selected template should be displayed under"
								+ " 'Copy From Existing Template' and the related header , footer should be displayed under"
								+ "	'Header Format and 'Footer Format Respectively'",
						"Add button");
				click(deselct_CET_HF, "Deselect");
				click4(addItemButton_HeaderFormat,
						"<div><b>*</b> Generic Template List window should be displayed.</div>",
						"<div><b>*</b> Generic Template List window is displayed.</div>",
						"Add Item button of 'Header Format'");
				click2(searchThisPg_Icon_HF, "Click on Search This Page icon",
						CommonStrings.SearchThisPageIcon_AC.getValue(), CommonStrings.SearchThisPageIcon_AR.getValue(),
						"Search This Page icon");
				sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.",
						header_UniqueCode, "Entered  Template ID should be displayed in the Search This Page textbox.",
						"Template ID", "Template ID");
				click2(advancedSearch_HF, "Click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
						CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
				click2(advancedSearch_HF, "Again click on Advanced Search icon.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advaced Search icon");
				click4(searchByDrpDwn_HF,
						"<div><b>*</b> The options to search with 'Template ID' "
								+ "and 'Title' should be displayed.</div>",
						"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
						"Searchg By DropDown");
				click4(templateID_HF, "", "", "Template ID option");
				sendKeys(find_TxtBox_HF, "Enter valid Template ID into Find textbox.", "%" + header_UniqueCode,
						"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
				click2(applyButton_HF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click4(searchByDrpDwn_HF,
//						"<div><b>*</b> The options to search with 'Template ID' "
//								+ "and 'Title' should be displayed.</div>",
//						"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
//						"Searchg By DropDown");
//				click4(title_HF, "", "", "Title option");
//				sendKeys(find_TxtBox_HF, "Enter valid Title into Find textbox.", "%" + header_UniqueCode,
//						"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
//				click2(applyButton_HF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
				click4(radioButton_PdfGen,
						"<div><b>*</b> The required Header Format should be selected.</div>"
								+ "<div><b>*</b> Add button should be enabled.<div>",
						"<div><b>*</b> The required Header Format is selected.</div>"
								+ "<div><b>*</b> Add button is enabled.<div>",
						"Radio button");
				click4(hyperlink_Preview, "<div><b>*</b> Preview of Existing Template should be displayed.</div>",
						"<div><b>*</b> Preview of Existing Template is displayed.</div>", "Template ID hyperlink");
				driver.switchTo().parentFrame();
				click4(previewClose_HF,
						"<div><b>*</b> Preview of Existing Template should be closed.</div>"
								+ "<div><b>*</b> Generic Template List window should be displayed.</div>",
						"<div><b>*</b> Preview of Existing Template is closed.</div>"
								+ "<div><b>*</b> Generic Template List window is displayed.</div>",
						"Preview close icon");
				switchToBodyFrame(driver);
				click4(addButton_HF, "<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Header should be displayed under" + " 'Header Format'",
						"<div><b>*</b> Generic Template List window is closed.</div>"
								+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
								+ "<div><b>*</b> The selected Footer should be displayed under Header Format",
						"Add button");
				click(deselct_CET_FF, "Deselect");
				click4(addItemButton_FooterFormat,
						"<div><b>*</b> Generic Template List window should be displayed.</div>",
						"<div><b>*</b> Generic Template List window is displayed.</div>",
						"Add Item button of 'Footer Format'");
				click2(searchThisPg_Icon_FF, "Click on Search This Page icon",
						CommonStrings.SearchThisPageIcon_AC.getValue(), CommonStrings.SearchThisPageIcon_AR.getValue(),
						"Search This Page icon");
				sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.",
						initMainDocUniqueCode_Footer2,
						"Entered  Template ID should be displayed in the Search This Page textbox.", "Template ID",
						"Template ID");
				click2(searchThisPg_Icon_FF, "Click on Advanced Search icon.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advaced Search icon");
				click2(searchThisPg_Icon_FF, "Again click on Advanced Search icon.",
						CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
						"Advaced Search icon");
				click4(searchByDrpDwn_FF,
						"<div><b>*</b> The options to search with 'Template ID' "
								+ "and 'Title' should be displayed.</div>",
						"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
						"Searchg By DropDown");
				click4(templateID_FF, "", "", "Template ID option");
				sendKeys(find_TxtBox_FF, "Enter valid Template ID into Find textbox.",
						"%" + initMainDocUniqueCode_Footer2,
						"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
				click2(applyButton_FF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//				click4(searchByDrpDwn_FF,
//						"<div><b>*</b> The options to search with 'Template ID' "
//								+ "and 'Title' should be displayed.</div>",
//						"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
//						"Searchg By DropDown");
//				click4(title_FF, "", "", "Title option");
//				sendKeys(find_TxtBox_FF, "Enter valid Title into Find textbox.", "%" + initMainDocUniqueCode_Footer2,
//						"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
//				click2(applyButton_FF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
				click4(radioButton_PdfGen,
						"<div><b>*</b> The required Footer Format should be selected.</div>"
								+ "<div><b>*</b> Add button should be enabled.<div>",
						"<div><b>*</b> The required Footer Format is selected.</div>"
								+ "<div><b>*</b> Add button is enabled.<div>",
						"Radio button");
				click4(hyperlink_Preview, "<div><b>*</b> Preview of Existing Template should be displayed.</div>",
						"<div><b>*</b> Preview of Existing Template is displayed.</div>", "Template ID hyperlink");
				driver.switchTo().parentFrame();
				TimeUtil.mediumWait();
				click4(previewClose_HF,
						"<div><b>*</b> Preview of Existing Template should be closed.</div>"
								+ "<div><b>*</b> Generic Template List window should be displayed.</div>",
						"<div><b>*</b> Preview of Existing Template is closed.</div>"
								+ "<div><b>*</b> Generic Template List window is displayed.</div>",
						"Preview close icon");
				switchToBodyFrame(driver);
				TimeUtil.shortWait();
				click4(addButton_FF, "<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under" + " 'Footer Format'",
						"<div><b>*</b> Generic Template List window is closed.</div>"
								+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
								+ "<div><b>*</b> The selected Footer should be displayed under Footer Format",
						"Add button");
				TimeUtil.longwait();
				scrollToViewElement(overrideDocumentMargin_Yes);
				highLightEle(driver, top_Value2, Footer, test);
				highLightEle(driver, left_Value2, Footer, test);
				highLightEle(driver, bottom_Value2, Footer, test);
				highLightEle(driver, right_Value2, Footer, test);
				highLightEle(driver, headerFromTop_Value2, Footer, test);
				highLightEle(driver, footerFromTop_Value2, Footer, test);
				scrollToViewElement(pageSizeValue2);
				highLightEle(driver, pageSizeValue2, Footer, test);
//				driver.switchTo().frame(0);
//				sendKeys(mailConfig_Textbox, "Enter valid Title into Text editor.", "Register",
//						"Entered  Title should be displayed in the Find textbox.", "Title", "Title");

//				highLightEle(driver, remarksReasonsTextBox, "txtResonsOrRemarks", test);
//				highLightEle(driver, addHyperLink, "linkAdd", test);
//				click2(addHyperLink, "Click on +Add hyperlink.",
//						"<div><b>*</b> +Add hyperlink should be clicked.</div>"
//								+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
//
//						"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
//						"+Add hyperlink");
//				highLightEle(driver, lblStandReasonsOrRemarks, "lblStandReasonsOrRemarks", test);
//				highLightEle(driver, btnSearchIcon, "btnSearchIcon", test);
//				highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "lblResonsOrRemarksStandReasonsOrRemarks",
//						test);
//				click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
//						CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
//				TimeUtil.shortWait();
//				sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
//					CommonStrings.initiated.getValue()	,
//						"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
//						"Remarks/Reasons", "Remarks/Reasons");
//				highLightEle(driver, lblapproved, "rdoApproved", test);
//				click2(rdoApproved, "Click on Approve radio button.",
//
//						CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
//						"Approve Radio button");
//				highLightEle(driver, btnRemarksCancel, "btnRemarksCancel", test);
//				highLightEle(driver, btnAddRemarks, "btnAddRemarks", test);
//				click2(btnAddRemarks, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
//						+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>"
//						+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
//						"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
//								+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>"
//								+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
//						"Add button");
				click2(submit_Button, "Click on submit button.",
						"<div><b>*</b> Submit button should be clicked.</div>"
								+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
						"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
				TimeUtil.shortWait();
				esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_320_YD"),
						"<div><b>*</b> Document Preparation Registration Approved "
								+ "Unique Code:{Unique Code} should be displayed as confirmation message",
						"<div><b>*</b> Document Preparation Registration Approved "
								+ "Unique Code:{Unique Code} is displayed as confirmation message");
				TimeUtil.longwait();
				TimeUtil.longwait();
				TimeUtil.longwait();
				TimeUtil.longwait();
				TimeUtil.longwait();
				TimeUtil.longwait();
				TimeUtil.longwait();

				// String mainDocUniqueCode;
				// save unique code of confirmation text
				saveUniqueCode(driver, txtConfirmationEsignText);
				mainDocUniqueCode3 = ActionEngine.uniqueCode;
				System.out.println("main Document value data=" + mainDocUniqueCode3);
				setMainDocUniqueCode1(initMainDocUniqueCode3 = mainDocUniqueCode3);
				System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode3);
				highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
				highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
				Format_value = initMainDocUniqueCode3;
//						highLightEle(driver, btnDonePopUpRevision, "Done button.", test);
				click2(btnDonePopUp, "Click on Done button.",
						"<div><b>*</b> Done button should be clicked.</div>"
								+ "<div><b>*</b> Blank screen should be displayed.</div>",
						"Done button.</div>" + "<div><b>*</b> Blank screen is displayed</div>", "Done button");

			}
			switchToDefaultContent(driver);

		}
		switchToDefaultContent(driver);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Configuration menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Configuration menu is displayed.</div>", "docs-iq Icon");

		click2(configuration_Menu, "Click on Configuration Menu.",

				"<div><b>*</b> Configuration Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Modify menu should be displayed.</div>",
				"Configuration Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Modify menu is displayed.</div>",
				"Configuration Menu");
		click4(menu_Modification, "<div><b>*</b> Generic Template menu under Modify menu should be displayed.</div>",
				"<div><b>*</b> Generic Template menu under Modify menu is displayed.</div>", "Modify menu");
		click4(menu_GenericTemplate_Mod,
				"<div><b>*</b> Generic Template Modification screen should be displayed.</div>",
				"<div><b>*</b> Generic Template Modification screen is displayed.</div>", "Generic Template menu");
		switchToBodyFrame(driver);
		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");

		click2(dd_TopRecords250, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(dd_TemplateId, "<div><b>*</b> Template ID textbox should be displayed.</div>",
				"<div><b>*</b> Template ID textbox is displayed.", "Template ID option");
		sendKeys(templateId_Textbox_dd, "Enter valid Document data into the Template ID textbox.", Format_value,
				"Entered Document data should be displayed in the Template ID textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(dd_Title, "<div><b>*</b> Like textbox should be displayed.</div>",
				"<div><b>*</b> Like textbox is displayed.", "Title option");
		sendKeys(Title_TextBox_dd, "Enter valid Document Title into the Like textbox.", Format_value,
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(dd_InitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(btnCalendar_Icon, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApply_Calendar_Date);
		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(dd_TemplateId, "<div><b>*</b> Template ID textbox should be displayed.</div>",
				"<div><b>*</b> Template ID textbox is displayed.", "Template ID option");
		sendKeys(templateId_Textbox_dd, "Enter valid Document data into the Template ID textbox.", Format_value,
				"Entered Document data should be displayed in the Template ID textbox.", "Document Title",
				"Document Title");
		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click4(selectingDocument,
				"<div><b>*</b> Generic Template Modification Initiation screen should be displayed.</div>",

				"<div><b>*</b> Generic Template Modification Initiation screen is displayed.</div>",
				"Record appeared based on search criteria");
		click4(type_PDF,
				"<div><b>*</b> Format Document label along with 'Choose File'" + " Field should get disappeared.</div>",
				"<div><b>*</b> Format Document label along with 'Choose File' Field getting disappeared.</div>",
				"Word tab");
		click(deselct_Mod_HF, "Deselect");
		click4(addItemButton_HeaderFormat, "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Generic Template List window is displayed.</div>", "Add Item button of 'Header Format'");
		click2(searchThisPg_Icon_HF, "Click on Search This Page icon", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
		sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.", header_UniqueCode,
				"Entered  Template ID should be displayed in the Search This Page textbox.", "Template ID",
				"Template ID");
		click2(advancedSearch_HF, "Click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
		click2(advancedSearch_HF, "Again click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
		click4(searchByDrpDwn_HF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(templateID_HF, "", "", "Template ID option");
		sendKeys(find_TxtBox_HF, "Enter valid Template ID into Find textbox.", "%" + header_UniqueCode,
				"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
		click2(applyButton_HF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(searchByDrpDwn_HF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(title_HF, "", "", "Title option");
		sendKeys(find_TxtBox_HF, "Enter valid Title into Find textbox.", "%" + header_UniqueCode,
				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
		click2(applyButton_HF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(radioButton_PdfGen,
				"<div><b>*</b> The required Header Format should be selected.</div>"
						+ "<div><b>*</b> Add button should be enabled.<div>",
				"<div><b>*</b> The required Header Format is selected.</div>"
						+ "<div><b>*</b> Add button is enabled.<div>",
				"Radio button");
		click4(hyperlink_Preview, "<div><b>*</b> Preview of Existing Template should be displayed.</div>",
				"<div><b>*</b> Preview of Existing Template is displayed.</div>", "Template ID hyperlink");
		driver.switchTo().parentFrame();
		click4(previewClose_HF,
				"<div><b>*</b> Preview of Existing Template should be closed.</div>"
						+ "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Preview of Existing Template is closed.</div>"
						+ "<div><b>*</b> Generic Template List window is displayed.</div>",
				"Preview close icon");
		switchToBodyFrame(driver);
		click4(addButton_HF,
				"<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Header should be displayed under" + " 'Header Format'",
				"<div><b>*</b> Generic Template List window is closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under Header Format",
				"Add button");
		click(deselct_Mod_FF, "Deselect");
		click4(addItemButton_FooterFormat, "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Generic Template List window is displayed.</div>", "Add Item button of 'Footer Format'");
		click2(searchThisPg_Icon_FF, "Click on Search This Page icon", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
		sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.",
				initMainDocUniqueCode_Footer2,
				"Entered  Template ID should be displayed in the Search This Page textbox.", "Template ID",
				"Template ID");
		click2(advancedSearch_FF, "Click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
		click2(advancedSearch_FF, "Again click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
		click4(searchByDrpDwn_FF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(templateID_FF, "", "", "Template ID option");
		sendKeys(find_TxtBox_FF, "Enter valid Template ID into Find textbox.", "%" + initMainDocUniqueCode_Footer2,
				"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
		click2(applyButton_FF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(searchByDrpDwn_FF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(title_FF, "", "", "Title option");
		sendKeys(find_TxtBox_FF, "Enter valid Title into Find textbox.", "%" + initMainDocUniqueCode_Footer2,
				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
		click2(applyButton_FF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(radioButton_PdfGen,
				"<div><b>*</b> The required Footer Format should be selected.</div>"
						+ "<div><b>*</b> Add button should be enabled.<div>",
				"<div><b>*</b> The required Footer Format is selected.</div>"
						+ "<div><b>*</b> Add button is enabled.<div>",
				"Radio button");
		click4(hyperlink_Preview, "<div><b>*</b> Preview of Existing Template should be displayed.</div>",
				"<div><b>*</b> Preview of Existing Template is displayed.</div>", "Template ID hyperlink");
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click4(previewClose_HF,
				"<div><b>*</b> Preview of Existing Template should be closed.</div>"
						+ "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Preview of Existing Template is closed.</div>"
						+ "<div><b>*</b> Generic Template List window is displayed.</div>",
				"Preview close icon");
		switchToBodyFrame(driver);
		click4(addButton_FF,
				"<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under" + " 'Footer Format'",
				"<div><b>*</b> Generic Template List window is closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under Footer Format",
				"Add button");
		scrollToViewElement(top_Value2);
		highLightEle(driver, top_Value2, Footer, test);
		highLightEle(driver, left_Value2, Footer, test);
		highLightEle(driver, bottom_Value2, Footer, test);
		highLightEle(driver, right_Value2, Footer, test);
		highLightEle(driver, headerFromTop_Value2, Footer, test);
		highLightEle(driver, footerFromTop_Value2, Footer, test);
		scrollToViewElement(pageSizeValue2);
		highLightEle(driver, pageSizeValue2, Footer, test);
//		sendKeys(mailConfig_Textbox, "Enter valid Title into Text editor.", "Register",
//				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");

		highLightEle(driver, remarksReasonsTextBox, "txtResonsOrRemarks", test);
		highLightEle(driver, addHyperLink, "linkAdd", test);
		click2(addHyperLink, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		highLightEle(driver, btnSearchIcon_Mod, "btnSearchIcon", test);
		click2(btnSearchIcon_Mod, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		TimeUtil.shortWait();
		sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
				CommonStrings.modified.getValue(),
				"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
				"Remarks/Reasons", "Remarks/Reasons");
		click4(selectRemarks, "<div><b>*</b> Add button should be enabled.</div>",
				"<div><b>*</b> Add button is enabled.</div>", "Modify radio button");
		click2(btnAddRemarks_Mod, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
				+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>"
				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");

		click2(submitButton_Mod, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_320_YD"),
				"<div><b>*</b> Generic Template Modification Request Initiated Template ID:{Unique Code} "
						+ "should be displayed as confirmation message.</div>",
				"<div><b>*</b> Generic Template Modification Request Initiated Template ID:{Unique Code} "
						+ " is displayed as confirmation message.</div>");// TimeUtil.mediumWait();
		TimeUtil.longwait();
		highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
		highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Print Request Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Print Request Document List screen is displayed</div>",
				"Done button");
		switchToDefaultContent(driver);

		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Configuration menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Configuration menu is displayed.</div>", "docs-iq Icon");

		click2(configuration_Menu, "Click on Configuration Menu.",
				"<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Audit Trails menu should be displayed.</div>",
				"<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Audit Trails menu is displayed.</div>",
				"Configuration Menu");
		click4(auditTrails_Menu,
				"<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Generic Template menu should be displayed.</div>",
				"<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Generic Template menu is displayed.</div>",
				"Audit Trails Menu");
		click4(genericTemplateMenu_AT,
				"<div><b>*</b> Generic Template Audit Trails menu screen should be displayed.</div>",
				"<div><b>*</b> Generic Template Audit Trails menu screen is displayed.</div>", "Generic Template menu");
		switchToBodyFrame(driver);
		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");

		click2(dd_TopRecords250, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(dd_TemplateId, "<div><b>*</b> Template ID textbox should be displayed.</div>",
				"<div><b>*</b> Template ID textbox is displayed.", "Template ID option");
		sendKeys(templateId_Textbox_dd, "Enter valid Document data into the Template ID textbox.",
				initMainDocUniqueCode3, "Entered Document data should be displayed in the Template ID textbox.",
				"Document Title", "Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(dd_Title, "<div><b>*</b> Like textbox should be displayed.</div>",
				"<div><b>*</b> Like textbox is displayed.", "Title option");
		sendKeys(Title_TextBox_dd, "Enter valid Document Title into the Like textbox.", initMainDocUniqueCode3,
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(dd_InitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(btnCalendar_Icon, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApply_Calendar_Date);
		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click4(ddSearchBy,
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
						+ " should be displayed.</div>",
				"<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(dd_TemplateId, "<div><b>*</b> Template ID textbox should be displayed.</div>",
				"<div><b>*</b> Template ID textbox is displayed.", "Template ID option");
		sendKeys(templateId_Textbox_dd, "Enter valid Document data into the Template ID textbox.",
				initMainDocUniqueCode3, "Entered Document data should be displayed in the Template ID textbox.",
				"Document Title", "Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'Total Records Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click4(selectingDocument, "<div><b>*</b> Transactions window should be displayed.</div>",

				"<div><b>*</b> Transactions window is displayed.</div>", "Record appeared based on search criteria");
		driver.switchTo().frame(0);
		click4(modificationButton_AT, "<div><b>*</b> Proceed button should be enabled.</div>",
				"<div><b>*</b> Proceed button is enabled.</div>", "Modification button");
		click4(button_proceed_AT, "<div><b>*</b>  Generic Template-Audit Trails screen should be displayed.</div>",
				"<div><b>*</b>  Generic Template-Audit Trails screen is displayed.</div>", "Proceed button");
//		driver.switchTo().frame(1);
		highLightEle(driver, revisionNo, "revision Number", test);
		highLightEle(driver, registration, "registration", test);
		highLightEle(driver, templateType_Value, "templateType_Value", test);
		verifyExactCaption(templateType_Value, CommonStrings.Format.getValue(), "template type");
		highLightEle(driver, templateID_Value, "templateType_Value", test);
		verifyExactCaption(templateID_Value, initMainDocUniqueCode3, "template ID");
		highLightEle(driver, title_Value, "templateType_Value", test);
		verifyExactCaption(title_Value, initMainDocUniqueCode3, "title");
		highLightEle(driver, type_Value, "type_Value", test);
		verifyExactCaption(type_Value, "PDF", "type");
//		highlightEle2(format_Value);
//		click4(format_Value, "<div><b>*</b> Document preview should be displayed.</div>",
//				"<div><b>*</b> Document preview is displayed.</div>", "Format Value hyperlink");
		highlightElement2(overRide_Doc_Marg_Value);
		verifyExactCaption(overRide_Doc_Marg_Value, CommonStrings.Boolean.getValue(), "Override Document Margins");
		highlightElement2(allow_edit_Marg_Value);
		verifyExactCaption(allow_edit_Marg_Value, CommonStrings.Boolean.getValue(),
				"Allow Editing Margins at Preparation");
		scrollToViewElement(header_format_Value);
		highlightElement2(header_format_Value);
		verifyExactCaption(header_format_Value, header_format_Value.getText(), "header format");
		highlightElement2(footer_format_Value);
		verifyExactCaption(footer_format_Value, footer_format_Value.getText(), "footer format");
		highlightElement2(top_Value);
		verifyExactCaption(top_Value, CommonStrings.top.getValue(), "top");
		highlightElement2(left_Value);
		verifyExactCaption(left_Value, CommonStrings.left.getValue(), "left");
		scrollToViewElement(bottom_Value);
		highlightElement2(bottom_Value);
		verifyExactCaption(bottom_Value, CommonStrings.botton.getValue(), "bottom");
		highlightElement2(right_Value);
		verifyExactCaption(right_Value, CommonStrings.right.getValue(), "right");
		highlightElement2(headerFromTop_Value);
		verifyExactCaption(headerFromTop_Value, CommonStrings.headFromTop.getValue(), "Head From Top");
		highlightElement2(footerFromTop_Value);
		verifyExactCaption(footerFromTop_Value, CommonStrings.footerFromBotton.getValue(), "Footer From Bottom");
		highlightElement2(pageSizeValue_AT);
		verifyExactCaption(pageSizeValue_AT, CommonStrings.pageSize.getValue(), "page size");
		click4(preview_Button_statCh, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Preview Button");
		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		switchToDefaultContent(driver);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
//		TimeUtil.mediumWait();
////		scrollDownMethodUsingForSmallDoc();
////		scrollUpMethodUsingForSmallDoc();
//		WebElement pdf_element = driver.findElement(By.xpath("//div[@id='viewerContainer']//div[@id='textLayerID1']"));
//		if(pdf_element.isDisplayed()) {
//			System.out.println("displayed");
//		}
//		else {
//			System.out.println("not displayed");
//		}
//	
//		documentScrollUpDown();
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		highLightEle(driver, preview_CrossButton, "cross button", test);
		click2(preview_CrossButton, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Header preview should be closed.</div>"
						+ "<div><b>*</b> Generic Template-Audit Trails window should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Header preview is closed.</div>"
						+ "<div><b>*</b> Generic Template-Audit Trails window is displayed.</div>",
				"Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
//		highLightEle(driver, finalstatus, "Final Status : Initiated Label", test);
//		highLightEle(driver, events, "Events", test);
//		js.executeScript("arguments[0].scrollIntoView();", lblInitiated);
		scrollToViewElement(lblInitiated);
//		highLightEle(driver, lblInitiated, "Initiated", test);
		auditTrailInitiation(lblInitiated, lblInitiatedBy, lblInitiatedOn, remarksreasons, remarksreasonstext);
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_1, lbl_ValNoOfApprovalRequird1_1.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				"lbl_ValNoOfApprovalRequird1_1");
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_2, lbl_ValNoOfApprovalRequird1_2.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_2, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				"lbl_ValNoOfApprovalRequird1_2");
		click4(auditTrails_Close_Icon, "<div><b>*</b> Generic Template Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Generic Template Audit Trails screen is displayed.</div>", "Audit Trails Close icon");
		switchToDefaultContent(driver);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Configuration menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Configuration menu is displayed.</div>", "docs-iq Icon");

		click2(configuration_Menu, "Click on Configuration Menu.",

				"<div><b>*</b> Configuration Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Modify menu should be displayed.</div>",
				"Configuration Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Modify menu is displayed.</div>",
				"Configuration Menu");
		click4(menu_Modification, "<div><b>*</b> Generic Template menu under Modify menu should be displayed.</div>",
				"<div><b>*</b> Generic Template menu under Modify menu is displayed.</div>", "Modify menu");
		click4(documentType_menu, "<div><b>*</b> Document Type Modification screen should be displayed.</div>",
				"<div><b>*</b> Document Type Modification screen is displayed.</div>", "Document Type menu");
		switchToBodyFrame(driver);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(dd_TopRecords250, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on Total Records Count icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
//		highlightDisplayedElementsInRow();
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(dd_TemplateId, "Click on Template ID option.", "Document Type option should be clicked.",
				"Document Type option.</div>", "Document Type option");
		sendKeys(templateId_Textbox_dd, "Enter valid data into the textbox.", testData.get("documentType"),
				"Entered data should be displayed in the textbox.", "Document Type", "Document Type");
		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on Total Records Count icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(dd_Title, "Click on Description option.", "Description option should be clicked.",
				"Description option.</div>", "Description option");
		sendKeys(Title_TextBox_dd, "Enter valid data into the Like textbox.", testData.get("description"),
				"Entered data should be displayed in the Like textbox.", "Description", "Description");
		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on Total Records Count icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(dd_InitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option");
		click2(btnCalendar_Icon, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApply_Calendar_Date);
		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on Total Records Count icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Document Type, Description and Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(dd_TemplateId, "Click on Template ID option.", "Document Type option should be clicked.",
				"Document Type option.</div>", "Document Type option");
		sendKeys(templateId_Textbox_dd, "Enter valid data into the textbox.", testData.get("documentType"),
				"Entered data should be displayed in the textbox.", "Document Type", "Document Type");
		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on Total Records Count icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click4(selectingDocument,
				"<div><b>*</b> Document Type Modification Initiation screen should be displayed.</div>",

				"<div><b>*</b> Document Type Modification Initiation screen is displayed.</div>",
				"Record appeared based on search criteria");
		scrollToViewElement(preparation_Configurations);
		click4(preparation_Configurations,
				"<div><b>*</b> Preparation Configuration related fields should be displayed.</div>",
				"<div><b>*</b> Preparation Configuration related fields are displayed.</div>",
				"Preparation Configuration");
		scrollToViewElement(formatCrossButton);
		click4(formatCrossButton, "<div><b>*</b> The existing format should be deselected.</div>",
				"<div><b>*</b> The existing format is deselected.</div>", "Format deselect icon");
		click4(format_Additem_Button, "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Generic Template List window is displayed.</div>", "Add Item button of Format");

		click4(searchByDropdown,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(dd_TemplateID_DT, "", "", "Template ID option");
		sendKeys(find_Textbox_DT, "Enter valid Template ID into Find textbox.", Format_value,
				"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
		click2(applyButton_DT, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(searchByDropdown,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(dd_Title_DT, "", "", "Title option");
		sendKeys(find_Textbox_DT, "Enter valid Title into Find textbox.", Format_value,
				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
		click2(applyButton_DT, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(radioButton_PdfGen,
				"<div><b>*</b> The required Format should be selected.</div>"
						+ "<div><b>*</b> Add button should be enabled.<div>",
				"<div><b>*</b> The required Format is selected.</div>" + "<div><b>*</b> Add button is enabled.<div>",
				"Radio button");
		scrollToViewElement(addButton_DT);
		click2(addButton_DT, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> Format should be selected.</div>"
						+ "<div><b>*</b> Generic Template List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> Format is selected.</div>"
						+ "<div><b>*</b> Generic Template List should be closed.</div>",
				"Add button");
		scrollToViewElement(textBox_RemarksReasons_DT);
		highLightEle(driver, textBox_RemarksReasons_DT, "txtResonsOrRemarks", test);
		highLightEle(driver, addHyperLink_DT, "linkAdd", test);
		click2(addHyperLink_DT, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		highLightEle(driver, lblStandReasonsOrRemarks, "lblStandReasonsOrRemarks", test);
		highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "lblResonsOrRemarksStandReasonsOrRemarks", test);
		click2(btnSearchIcon_DT, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		TimeUtil.shortWait();
		sendKeys(txtSearchBox, "Enter valid data into the 'Search This Page' search textbox.",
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
		click2(submit_DT, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_320_YD"),
				"<div><b>*</b> Document Type Modification Request Initiated "
						+ "Document Type:{Unique Code} should be displayed as confirmation message",
				"<div><b>*</b> Document Type Modification Request Initiated "
						+ "Document Type:{Unique Code} is displayed as confirmation message");
		TimeUtil.longwait();
		highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
		highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Document Type Modification screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Type Modification screen is displayed</div>",
				"Done button");

	}

}
