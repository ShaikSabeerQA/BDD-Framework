package com.Automation.Pages.RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V;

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

public class GenericTemplateRegistration_320V extends ActionEngine {
	JavascriptExecutor js = (JavascriptExecutor) driver;
	String Header;
	String Footer;
	String Format;
	String header_UniqueCode;
	String Format_value;
	ESign esign = PageFactory.initElements(driver, ESign.class);

	public static String formatUniqueCode;
	public static String formatDescription;

	public static String headerUniqueCode;
	public static String headerDescription;

	public static String footerUniqueCode;
	public static String footerDescription;

	public static String initUniquecode = "";

	public static String initMainUniquecode = "";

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

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement Screen_Name_AuditTrais;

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

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement particularRecord_auditTrails_screenName;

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

	public void genericTemplateRegistration(HashMap<String, String> testData) throws Throwable {
		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(6);
			setUniquecode(Header = CommonStrings.Header.getValue() + "_YD" + s);
			setUniquecode(Footer = CommonStrings.Footer.getValue() + "_YD" + s);
			setUniquecode(Format = CommonStrings.Format.getValue() + "_YD" + s);

		}

		// -----------------------Header Registration-------------------
		// Navigation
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

		// --------Registration Initiation
		switchToBodyFrame(driver);
		click4(templateType_Dropdown,
				"<div><b>*</b> The options to select the templete type should be displayed.</div>",
				"<div><b>*</b> The options to select the templete type should are displayed.</div>",
				"Template Type Dropdown");

		sendKeys(templateType_Textbox, "Enter valid Template Type into textbox.", CommonStrings.Header.getValue(),
				"Entered  Template Type should be displayed in the textbox.", "Template Type", "Template Type");
		TimeUtil.shortWait();

		click4(header_dd, "", "", "Header Option");
		sendKeys(title_Textbox, "Enter valid Title into textbox.", PDF_Table_Generator_320V.PDFTHeaderDescription,
				"Entered Title should be displayed in the textbox.", "Title", "Title");
		sendKeys(templateId_Textbox, "Enter valid Template ID into textbox.",
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode,
				"Entered Template ID should be displayed in the textbox.", "Template ID", "Template ID");

		// Header Add Item
		click4(pdfGenerator_AddItemButton, "<div><b>*</b> PDF Table Generator List screen should be displayed.</div>",
				"<div><b>*</b> PDF Table Generator List screen is displayed.</div>",
				"Add Item Button of PDF Table Generator");
		click2(clientSearch_PdfGen, "Click on Client Search icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Client Search icon");
		sendKeys(searchThisPage_TextBox, "Enter valid Data into Search This Page textbox.",
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode,
				"Entered  data Type should be displayed in the Search This Page textbox.", "Search This Page",
				"Search This Page");
		click2(advancedSearch_PdfGen, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		click2(advancedSearch_PdfGen, "Click on Advance Search icon again.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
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
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode,
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");
		click2(searchByDropDown_PdfGen, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
				"Search By Dropdown");
		click2(description_dd_PdfGen, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>", "Unique Code option.",
				"Unique Code option");
		sendKeys(uniqueCode_TextBox_PdfGen, "Enter valid Description into Find textbox.",
				PDF_Table_Generator_320V.PDFTHeaderDescription,
				"Entered  Description should be displayed in the Find textbox.", "Description", "Description");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");
		click2(radioButton_PdfGen, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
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
		esign.e_Sign(ConfigsReader.getPropValue("PasswordMDM1"),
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

		// -----------Header Audit Trails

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

		highLightEle(driver, Screen_Name_AuditTrais, "Geneic Template Audit Trails Screen.", test);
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode,
				"Entered Document data should be displayed in the Template ID textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		sendKeys(Title_TextBox_dd, "Enter valid Document Title into the Like textbox.",
				PDF_Table_Generator_320V.PDFTHeaderDescription,
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode,
				"Entered Document data should be displayed in the Template ID textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		// Record Selection
		click4(selectingDocument, "<div><b>*</b> Transactions window should be displayed.</div>",

				"<div><b>*</b> Transactions window is displayed.</div>", "Record appeared based on search criteria");
		driver.switchTo().frame(0);
		highLightEle(driver, particularRecord_auditTrails_screenName, "Generic Template Audit Trails Screen", test);
		highLightEle(driver, revisionNo, "revision Number", test);
		highLightEle(driver, registration, "registration", test);
		highLightEle(driver, templateType_Value, "templateType_Value", test);
		verifyExactCaption(templateType_Value, CommonStrings.Header.getValue(), "template type");
		highLightEle(driver, templateID_Value, "templateType_Value", test);
		verifyExactCaption(templateID_Value, initMainDocUniqueCode3, "template ID");
		highLightEle(driver, title_Value, "templateType_Value", test);
		verifyExactCaption(title_Value, PDF_Table_Generator_320V.PDFTHeaderDescription, "title");
		highLightEle(driver, type_Value, "type_Value", test);
		verifyExactCaption(type_Value, "PDF", "type");
		click4(preview_Button_statCh, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Preview Button");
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
		js.executeScript("arguments[0].scrollIntoView();", lblInitiated);
		auditTrailInitiation(lblInitiated, lblInitiatedBy, lblInitiatedOn, remarksreasons, remarksreasonstext);
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_1, lbl_ValNoOfApprovalRequird1_1.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				"lbl_ValNoOfApprovalRequird1_1");
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_2, lbl_ValNoOfApprovalRequird1_2.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_2, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				"lbl_ValNoOfApprovalRequird1_2");
		click4(auditTrails_Close_Icon, "<div><b>*</b> Generic Template Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Generic Template Audit Trails screen is displayed.</div>", "Audit Trails Close icon");

		// --------------------------Footer-------------------------

		TimeUtil.shortWait();
		// waitForElementVisibile(docsiQIcon);
		switchToDefaultContent(driver);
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

		// --------Registration Initiation
		switchToBodyFrame(driver);

		click4(templateType_Dropdown,
				"<div><b>*</b> The options to select the templete type should be displayed.</div>",
				"<div><b>*</b> The options to select the templete type should are displayed.</div>",
				"Template Type Dropdown");

		sendKeys(templateType_Textbox, "Enter valid Template Type into Find textbox.", CommonStrings.Footer.getValue(),
				"Entered  Template Type should be displayed in the textbox.", "Template Type", "Template Type");

		click4(footer_dd, "", "", "Footer Option");
		TimeUtil.shortWait();
		sendKeys(title_Textbox, "Enter valid Title into textbox.", PDF_Table_Generator_320V.PDFTFooterDescription,
				"Entered Title should be displayed in the textbox.", "Title", "Title");
		sendKeys(templateId_Textbox, "Enter valid Template ID into textbox.",
				PDF_Table_Generator_320V.PDFTFooterUniqueCode,
				"Entered Template ID should be displayed in the textbox.", "Template ID", "Template ID");
		click4(pdfGenerator_AddItemButton, "<div><b>*</b> PDF Table Generator List screen should be displayed.</div>",
				"<div><b>*</b> PDF Table Generator List screen is displayed.</div>",
				"Add Item Button of PDF Table Generator");
		click2(clientSearch_PdfGen, "Click on Client Search icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Client Search icon");
		sendKeys(searchThisPage_TextBox, "Enter valid Data into Search This Page textbox.",
				PDF_Table_Generator_320V.PDFTFooterUniqueCode,
				"Entered  data Type should be displayed in the Search This Page textbox.", "Search This Page",
				"Search This Page");
		click2(advancedSearch_PdfGen, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		click2(advancedSearch_PdfGen, "Click on Advance Search icon again.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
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
				PDF_Table_Generator_320V.PDFTFooterUniqueCode,
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");
		click2(searchByDropDown_PdfGen, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
				"Search By Dropdown");
		click2(description_dd_PdfGen, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>", "Unique Code option.",
				"Unique Code option");
		sendKeys(uniqueCode_TextBox_PdfGen, "Enter valid Description into Find textbox.",
				PDF_Table_Generator_320V.PDFTFooterDescription,
				"Entered  Description should be displayed in the Find textbox.", "Description", "Description");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");
		click2(radioButton_PdfGen, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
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
		esign.e_Sign(ConfigsReader.getPropValue("PasswordMDM1"),
				"<div><b>*</b> Document Preparation Registration Approved "
						+ "Unique Code:{Unique Code} should be displayed as confirmation message",
				"<div><b>*</b> Document Preparation Registration Approved "
						+ "Unique Code:{Unique Code} is displayed as confirmation message");
		TimeUtil.longwait();
		// String mainDocUniqueCode;
		// save unique code of confirmation text
		saveUniqueCode(driver, txtConfirmationEsignText);
		mainDocUniqueCode_Footer2 = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode_Footer2);
		setMainDocUniqueCode1(initMainDocUniqueCode_Footer2 = mainDocUniqueCode_Footer2);
		System.out.println("initMainDocUniqueCode_Footer2=" + initMainDocUniqueCode_Footer2);
		highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
		highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Blank screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Blank screen is displayed</div>", "Done button");

		// ----------Footer Audit Trails-----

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
		highLightEle(driver, Screen_Name_AuditTrais, "Geneic Template Audit Trails Screen.", test);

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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
				PDF_Table_Generator_320V.PDFTFooterUniqueCode,
				"Entered Document data should be displayed in the Template ID textbox.", "Template ID", "Template ID");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		sendKeys(Title_TextBox_dd, "Enter valid Document Title into the Like textbox.",
				PDF_Table_Generator_320V.PDFTFooterDescription,
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
				PDF_Table_Generator_320V.PDFTFooterUniqueCode,
				"Entered Document data should be displayed in the Template ID textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		// Record Selection
		click4(selectingDocument, "<div><b>*</b> Transactions window should be displayed.</div>",

				"<div><b>*</b> Transactions window is displayed.</div>", "Record appeared based on search criteria");
		driver.switchTo().frame(0);
		highLightEle(driver, particularRecord_auditTrails_screenName, "Generic Template Audit Trails Screen", test);
		highLightEle(driver, revisionNo, "revision Number", test);
		highLightEle(driver, registration, "registration", test);
		highLightEle(driver, templateType_Value, "templateType_Value", test);
		verifyExactCaption(templateType_Value, CommonStrings.Footer.getValue(), "template type");
		highLightEle(driver, templateID_Value, "templateType_Value", test);
		verifyExactCaption(templateID_Value, PDF_Table_Generator_320V.PDFTFooterUniqueCode, "template ID");
		highLightEle(driver, title_Value, "templateType_Value", test);
		verifyExactCaption(title_Value, PDF_Table_Generator_320V.PDFTFooterDescription, "title");
		highLightEle(driver, type_Value, "type_Value", test);
		verifyExactCaption(type_Value, "PDF", "type");
		click4(preview_Button_statCh, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Preview Button");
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
		js.executeScript("arguments[0].scrollIntoView();", lblInitiated);
		auditTrailInitiation(lblInitiated, lblInitiatedBy, lblInitiatedOn, remarksreasons, remarksreasonstext);
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_1, lbl_ValNoOfApprovalRequird1_1.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				"lbl_ValNoOfApprovalRequird1_1");
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_2, lbl_ValNoOfApprovalRequird1_2.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_2, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				"lbl_ValNoOfApprovalRequird1_2");
		click4(auditTrails_Close_Icon, "<div><b>*</b> Generic Template Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Generic Template Audit Trails screen is displayed.</div>", "Audit Trails Close icon");
		// -------------------------Format-------------------
		switchToDefaultContent(driver);
		TimeUtil.shortWait();

		formatUniqueCode = testData.get("FormatTemplateID") + TextUtils.randomNumber(4);
		formatDescription = testData.get("FormatTitle") + TextUtils.randomNumber(4);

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

		click4(templateType_Dropdown,
				"<div><b>*</b> The options to select the templete type should be displayed.</div>",
				"<div><b>*</b> The options to select the templete type should are displayed.</div>",
				"Template Type Dropdown");

		sendKeys(templateType_Textbox, "Enter valid Template Type into Find textbox.", CommonStrings.Format.getValue(),
				"Entered  Template Type should be displayed in the textbox.", "Template Type", "Template Type");

		click4(format_dd, "", "", "Format Option");

		sendKeys(title_Textbox, "Enter valid Title into textbox.", formatDescription,
				"Entered Title should be displayed in the textbox.", "Title", "Title");

		sendKeys(templateId_Textbox, "Enter valid Template ID into textbox.", formatUniqueCode,
				"Entered Template ID should be displayed in the textbox.", "Template ID", "Template ID");

		click4(addItemButton_HeaderFormat, "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Generic Template List window is displayed.</div>", "Add Item button of 'Header Format'");
		click2(searchThisPg_Icon_HF, "Click on Search This Page icon", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
		sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.",
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode,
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
		sendKeys(find_TxtBox_HF, "Enter valid Template ID into Find textbox.",
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode + "%",
				"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
		click2(applyButton_HF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(searchByDrpDwn_HF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(title_HF, "", "", "Title option");
		sendKeys(find_TxtBox_HF, "Enter valid Title into Find textbox.",
				PDF_Table_Generator_320V.PDFTHeaderDescription + "%",
				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
		click2(applyButton_HF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(radioButton_PdfGen,
				"<div><b>*</b> The required Header Format should be selected.</div>"
						+ "<div><b>*</b> Add button should be enabled.<div>",
				"<div><b>*</b> The required Header Format is selected.</div>"
						+ "<div><b>*</b> Add button is enabled.<div>",
				"Radio button");
		click4(addButton_HF,
				"<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Header should be displayed under" + " 'Header Format'",
				"<div><b>*</b> Generic Template List window is closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under Header Format",
				"Add button");

		click4(addItemButton_FooterFormat, "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Generic Template List window is displayed.</div>", "Add Item button of 'Footer Format'");
		click2(searchThisPg_Icon_FF, "Click on Search This Page icon", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
		sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.",
				PDF_Table_Generator_320V.PDFTFooterUniqueCode,
				"Entered  Template ID should be displayed in the Search This Page textbox.", "Template ID",
				"Template ID");
		click2(searchThisPg_Icon_FF, "Click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
		click2(searchThisPg_Icon_FF, "Again click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
		click4(searchByDrpDwn_FF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(templateID_FF, "", "", "Template ID option");
		sendKeys(find_TxtBox_FF, "Enter valid Template ID into Find textbox.",
				"%" + PDF_Table_Generator_320V.PDFTFooterUniqueCode + "%",
				"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
		click2(applyButton_FF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(searchByDrpDwn_FF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(title_FF, "", "", "Title option");
		sendKeys(find_TxtBox_FF, "Enter valid Title into Find textbox.",
				"%" + PDF_Table_Generator_320V.PDFTFooterDescription + "%",
				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
		click2(applyButton_FF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(radioButton_PdfGen,
				"<div><b>*</b> The required Footer Format should be selected.</div>"
						+ "<div><b>*</b> Add button should be enabled.<div>",
				"<div><b>*</b> The required Footer Format is selected.</div>"
						+ "<div><b>*</b> Add button is enabled.<div>",
				"Radio button");
		TimeUtil.shortWait();
		click4(addButton_FF,
				"<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under" + " 'Footer Format'",
				"<div><b>*</b> Generic Template List window is closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under Footer Format",
				"Add button");
		TimeUtil.longwait();
		scrollToViewElement(top_Value2);
		highLightEle(driver, top_Value2, Footer, test);
		highLightEle(driver, left_Value2, Footer, test);
		highLightEle(driver, bottom_Value2, Footer, test);
		highLightEle(driver, right_Value2, Footer, test);
		highLightEle(driver, headerFromTop_Value2, Footer, test);
		highLightEle(driver, footerFromTop_Value2, Footer, test);
		scrollToViewElement(pageSizeValue2);
		highLightEle(driver, pageSizeValue2, Footer, test);
		click2(submit_Button, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("PasswordMDM1"),
				"<div><b>*</b> Document Preparation Registration Approved "
						+ "Unique Code:{Unique Code} should be displayed as confirmation message",
				"<div><b>*</b> Document Preparation Registration Approved "
						+ "Unique Code:{Unique Code} is displayed as confirmation message");

		saveUniqueCode(driver, txtConfirmationEsignText);
		mainDocUniqueCode3 = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode3);
		setMainDocUniqueCode1(initMainDocUniqueCode3 = mainDocUniqueCode3);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode3);
		highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
		highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
		Format_value = initMainDocUniqueCode3;
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Blank screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Blank screen is displayed</div>", "Done button");

		// ------------------------Format Audit Trails-------------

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

		highLightEle(driver, Screen_Name_AuditTrais, "Geneic Template Audit Trails Screen.", test);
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		sendKeys(Title_TextBox_dd, "Enter valid Document Title into the Like textbox.", formatDescription,
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click4(selectingDocument, "<div><b>*</b> Transactions window should be displayed.</div>",

				"<div><b>*</b> Transactions window is displayed.</div>", "Record appeared based on search criteria");
		driver.switchTo().frame(0);
		highLightEle(driver, revisionNo, "revision Number", test);
		highLightEle(driver, registration, "registration", test);
		highLightEle(driver, templateType_Value, "templateType_Value", test);
		verifyExactCaption(templateType_Value, CommonStrings.Format.getValue(), "template type");
		highLightEle(driver, templateID_Value, "templateType_Value", test);
		verifyExactCaption(templateID_Value, formatUniqueCode, "template ID");
		highLightEle(driver, title_Value, "templateType_Value", test);
		verifyExactCaption(title_Value, formatDescription, "title");
		highLightEle(driver, type_Value, "type_Value", test);
		verifyExactCaption(type_Value, "PDF", "type");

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
		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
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
		js.executeScript("arguments[0].scrollIntoView();", lblInitiated);
		auditTrailInitiation(lblInitiated, lblInitiatedBy, lblInitiatedOn, remarksreasons, remarksreasonstext);
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_1, lbl_ValNoOfApprovalRequird1_1.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				"lbl_ValNoOfApprovalRequird1_1");
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_2, lbl_ValNoOfApprovalRequird1_2.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_2, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				"lbl_ValNoOfApprovalRequird1_2");
		click4(auditTrails_Close_Icon, "<div><b>*</b> Generic Template Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Generic Template Audit Trails screen is displayed.</div>", "Audit Trails Close icon");

		// -------------------Change History Registration
		switchToDefaultContent(driver);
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

		click4(templateType_Dropdown,
				"<div><b>*</b> The options to select the templete type should be displayed.</div>",
				"<div><b>*</b> The options to select the templete type should are displayed.</div>",
				"Template Type Dropdown");

		sendKeys(templateType_Textbox, "Enter valid Template Type into Find textbox.", "Change History",
				"Entered  Template Type should be displayed in the textbox.", "Template Type", "Template Type");

		click4(format_dd, "", "", "Change History Option");

		sendKeys(title_Textbox, "Enter valid Title into textbox.",
				PDF_Table_Generator_320V.PDFTChangeHistoryDescription,
				"Entered Title should be displayed in the textbox.", "Title", "Title");

		sendKeys(templateId_Textbox, "Enter valid Template ID into textbox.",
				PDF_Table_Generator_320V.PDFTChangeHistoryUniqueCode,
				"Entered Template ID should be displayed in the textbox.", "Template ID", "Template ID");

		// ----------------------------

		click4(pdfGenerator_AddItemButton, "<div><b>*</b> PDF Table Generator List screen should be displayed.</div>",
				"<div><b>*</b> PDF Table Generator List screen is displayed.</div>",
				"Add Item Button of PDF Table Generator");
		click2(clientSearch_PdfGen, "Click on Client Search icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Client Search icon");
		sendKeys(searchThisPage_TextBox, "Enter valid Data into Search This Page textbox.",
				PDF_Table_Generator_320V.PDFTChangeHistoryUniqueCode,
				"Entered  data Type should be displayed in the Search This Page textbox.", "Search This Page",
				"Search This Page");
		click2(advancedSearch_PdfGen, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		click2(advancedSearch_PdfGen, "Click on Advance Search icon again.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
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
				PDF_Table_Generator_320V.PDFTChangeHistoryUniqueCode,
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");
		click2(searchByDropDown_PdfGen, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
				"Search By Dropdown");
		click2(description_dd_PdfGen, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>", "Unique Code option.",
				"Unique Code option");
		sendKeys(uniqueCode_TextBox_PdfGen, "Enter valid Description into Find textbox.",
				PDF_Table_Generator_320V.PDFTChangeHistoryDescription,
				"Entered  Description should be displayed in the Find textbox.", "Description", "Description");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");
		click2(radioButton_PdfGen, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button.</div>" + "<div><b>*</b> Add button is enabled.</div>", "radio button");
		click2(addButton_PdfGen, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> Header should be selected.</div>"
						+ "<div><b>*</b> PDF Table Generator List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> Header is selected.</div>"
						+ "<div><b>*</b> PDF Table Generator List should be closed.</div>",
				"Add button");

		// -----------------------------------
		click4(addItemButton_HeaderFormat, "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Generic Template List window is displayed.</div>", "Add Item button of 'Header Format'");
		click2(searchThisPg_Icon_HF, "Click on Search This Page icon", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
		sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.",
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode,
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
		sendKeys(find_TxtBox_HF, "Enter valid Template ID into Find textbox.",
				PDF_Table_Generator_320V.PDFTHeaderUniqueCode + "%",
				"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
		click2(applyButton_HF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(searchByDrpDwn_HF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(title_HF, "", "", "Title option");
		sendKeys(find_TxtBox_HF, "Enter valid Title into Find textbox.",
				PDF_Table_Generator_320V.PDFTHeaderDescription + "%",
				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
		click2(applyButton_HF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(radioButton_PdfGen,
				"<div><b>*</b> The required Header Format should be selected.</div>"
						+ "<div><b>*</b> Add button should be enabled.<div>",
				"<div><b>*</b> The required Header Format is selected.</div>"
						+ "<div><b>*</b> Add button is enabled.<div>",
				"Radio button");
		click4(addButton_HF,
				"<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Header should be displayed under" + " 'Header Format'",
				"<div><b>*</b> Generic Template List window is closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under Header Format",
				"Add button");

		click4(addItemButton_FooterFormat, "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Generic Template List window is displayed.</div>", "Add Item button of 'Footer Format'");
		click2(searchThisPg_Icon_FF, "Click on Search This Page icon", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
		sendKeys(searchThisPg_Textbx_CET, "Enter valid Template ID into Search This Page textbox.",
				PDF_Table_Generator_320V.PDFTFooterUniqueCode,
				"Entered  Template ID should be displayed in the Search This Page textbox.", "Template ID",
				"Template ID");
		click2(searchThisPg_Icon_FF, "Click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
		click2(searchThisPg_Icon_FF, "Again click on Advanced Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advaced Search icon");
		click4(searchByDrpDwn_FF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(templateID_FF, "", "", "Template ID option");
		sendKeys(find_TxtBox_FF, "Enter valid Template ID into Find textbox.",
				"%" + PDF_Table_Generator_320V.PDFTFooterUniqueCode + "%",
				"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
		click2(applyButton_FF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(searchByDrpDwn_FF,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(title_FF, "", "", "Title option");
		sendKeys(find_TxtBox_FF, "Enter valid Title into Find textbox.",
				"%" + PDF_Table_Generator_320V.PDFTFooterDescription + "%",
				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
		click2(applyButton_FF, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(radioButton_PdfGen,
				"<div><b>*</b> The required Footer Format should be selected.</div>"
						+ "<div><b>*</b> Add button should be enabled.<div>",
				"<div><b>*</b> The required Footer Format is selected.</div>"
						+ "<div><b>*</b> Add button is enabled.<div>",
				"Radio button");
		TimeUtil.shortWait();
		click4(addButton_FF,
				"<div><b>*</b> Generic Template List window should be closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under" + " 'Footer Format'",
				"<div><b>*</b> Generic Template List window is closed.</div>"
						+ "<div><b>*</b> Generic Template Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Footer should be displayed under Footer Format",
				"Add button");
		TimeUtil.longwait();
		scrollToViewElement(top_Value2);
		highLightEle(driver, top_Value2, Footer, test);
		highLightEle(driver, left_Value2, Footer, test);
		highLightEle(driver, bottom_Value2, Footer, test);
		highLightEle(driver, right_Value2, Footer, test);
		highLightEle(driver, headerFromTop_Value2, Footer, test);
		highLightEle(driver, footerFromTop_Value2, Footer, test);
		scrollToViewElement(pageSizeValue2);
		highLightEle(driver, pageSizeValue2, Footer, test);
		click2(submit_Button, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("PasswordMDM1"),
				"<div><b>*</b> Document Preparation Registration Approved "
						+ "Unique Code:{Unique Code} should be displayed as confirmation message",
				"<div><b>*</b> Document Preparation Registration Approved "
						+ "Unique Code:{Unique Code} is displayed as confirmation message");

		saveUniqueCode(driver, txtConfirmationEsignText);
		mainDocUniqueCode3 = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode3);
		setMainDocUniqueCode1(initMainDocUniqueCode3 = mainDocUniqueCode3);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode3);
		highLightEle(driver, eSignConfirmation_H, "Confirmation Heading Approval.", test);
		highLightEle(driver, txtConfirmationEsignText, "Confirmation Text Approval.", test);
		Format_value = initMainDocUniqueCode3;
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Blank screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Blank screen is displayed</div>", "Done button");

		// ------------------------Change History Audit Trails-------------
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
		highLightEle(driver, Screen_Name_AuditTrais, "Geneic Template Audit Trails Screen.", test);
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
				PDF_Table_Generator_320V.PDFTChangeHistoryUniqueCode,
				"Entered Document data should be displayed in the Template ID textbox.", "Template ID", "Template ID");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		sendKeys(Title_TextBox_dd, "Enter valid Document Title into the Like textbox.",
				PDF_Table_Generator_320V.PDFTChangeHistoryDescription,
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
				PDF_Table_Generator_320V.PDFTChangeHistoryUniqueCode,
				"Entered Document data should be displayed in the Template ID textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		// Doc Selection
		click4(selectingDocument, "<div><b>*</b> Transactions window should be displayed.</div>",

				"<div><b>*</b> Transactions window is displayed.</div>", "Record appeared based on search criteria");
		driver.switchTo().frame(0);
		highLightEle(driver, revisionNo, "revision Number", test);
		highLightEle(driver, registration, "registration", test);
		highLightEle(driver, templateType_Value, "templateType_Value", test);
		verifyExactCaption(templateType_Value, "Change History", "template type");
		highLightEle(driver, templateID_Value, "templateType_Value", test);
		verifyExactCaption(templateID_Value, PDF_Table_Generator_320V.PDFTChangeHistoryUniqueCode, "template ID");
		highLightEle(driver, title_Value, "templateType_Value", test);
		verifyExactCaption(title_Value, PDF_Table_Generator_320V.PDFTChangeHistoryDescription, "title");
		highLightEle(driver, type_Value, "type_Value", test);
		verifyExactCaption(type_Value, "PDF", "type");

//		highlightElement2(overRide_Doc_Marg_Value);
//		verifyExactCaption(overRide_Doc_Marg_Value, CommonStrings.Boolean.getValue(), "Override Document Margins");
//		highlightElement2(allow_edit_Marg_Value);
//		verifyExactCaption(allow_edit_Marg_Value, CommonStrings.Boolean.getValue(),
//				"Allow Editing Margins at Preparation");
//		scrollToViewElement(header_format_Value);
//		highlightElement2(header_format_Value);
//		verifyExactCaption(header_format_Value, header_format_Value.getText(), "header format");
//		highlightElement2(footer_format_Value);
//		verifyExactCaption(footer_format_Value, footer_format_Value.getText(), "footer format");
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
		scrollToViewElement(preview_Button_statCh);
		click4(preview_Button_statCh, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Preview Button");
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
		js.executeScript("arguments[0].scrollIntoView();", lblInitiated);
		auditTrailInitiation(lblInitiated, lblInitiatedBy, lblInitiatedOn, remarksreasons, remarksreasonstext);
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_1, lbl_ValNoOfApprovalRequird1_1.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				"lbl_ValNoOfApprovalRequird1_1");
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_2, lbl_ValNoOfApprovalRequird1_2.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_2, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				"lbl_ValNoOfApprovalRequird1_2");
		click4(auditTrails_Close_Icon, "<div><b>*</b> Generic Template Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Generic Template Audit Trails screen is displayed.</div>", "Audit Trails Close icon");

		// ------------Front Approval Template------------
		switchToDefaultContent(driver);

		// Navigation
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

		// --------Registration Initiation
		switchToBodyFrame(driver);
		click4(templateType_Dropdown,
				"<div><b>*</b> The options to select the templete type should be displayed.</div>",
				"<div><b>*</b> The options to select the templete type should are displayed.</div>",
				"Template Type Dropdown");

		sendKeys(templateType_Textbox, "Enter valid Template Type into textbox.", "Front Approval Template",
				"Entered  Template Type should be displayed in the textbox.", "Template Type", "Template Type");
		TimeUtil.shortWait();

		click4(header_dd, "", "", "Front Approval Template Option");
		sendKeys(title_Textbox, "Enter valid Title into textbox.",
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateDescription,
				"Entered Title should be displayed in the textbox.", "Title", "Title");
		sendKeys(templateId_Textbox, "Enter valid Template ID into textbox.",
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateUniqueCode,
				"Entered Template ID should be displayed in the textbox.", "Template ID", "Template ID");

		// FAT Add Item
		click4(pdfGenerator_AddItemButton, "<div><b>*</b> PDF Table Generator List screen should be displayed.</div>",
				"<div><b>*</b> PDF Table Generator List screen is displayed.</div>",
				"Add Item Button of PDF Table Generator");
		click2(clientSearch_PdfGen, "Click on Client Search icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Client Search icon");
		sendKeys(searchThisPage_TextBox, "Enter valid Data into Search This Page textbox.",
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateUniqueCode,
				"Entered  data Type should be displayed in the Search This Page textbox.", "Search This Page",
				"Search This Page");
		click2(advancedSearch_PdfGen, "Click on Advance Search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		click2(advancedSearch_PdfGen, "Click on Advance Search icon again.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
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
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateUniqueCode,
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");
		click2(searchByDropDown_PdfGen, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Description' are displayed.",
				"Search By Dropdown");
		click2(description_dd_PdfGen, "Click on Unique Code option.",
				"<div><b>*</b> Unique Code option should be clicked.</div>", "Unique Code option.",
				"Unique Code option");
		sendKeys(uniqueCode_TextBox_PdfGen, "Enter valid Description into Find textbox.",
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateDescription,
				"Entered  Description should be displayed in the Find textbox.", "Description", "Description");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");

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
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateUniqueCode,
				"Entered  Unique Code should be displayed in the Find textbox.", "Unique Code", "Unique Code");
		click4(applyButton_PdfGen, "<div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"<div><b>*</b> Records are getting displayed based on the search criteria.</div>", "Apply button");

		click2(radioButton_PdfGen, "Click on radio button.",
				"<div><b>*</b> Radio button should be clicked." + "<div><b>*</b> Add button should be enabled.</div>",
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
		esign.e_Sign(ConfigsReader.getPropValue("PasswordMDM1"),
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
//								highLightEle(driver, btnDonePopUpRevision, "Done button.", test);
		click2(btnDonePopUp, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div>"
						+ "<div><b>*</b> Blank screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Blank screen is displayed</div>", "Done button");

		// -----------------------------FAT AUDIT TRAILS---------------------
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

		highLightEle(driver, Screen_Name_AuditTrais, "Geneic Template Audit Trails Screen.", test);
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateUniqueCode,
				"Entered Document data should be displayed in the Template ID textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		sendKeys(Title_TextBox_dd, "Enter valid Document Title into the Like textbox.",
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateDescription,
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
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
				PDF_Table_Generator_320V.PDFTFrontApprovalTemplateUniqueCode,
				"Entered Document data should be displayed in the Template ID textbox.", "Document Title",
				"Document Title");

		click2(apply_Button, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		// Record Selection
		click4(selectingDocument, "<div><b>*</b> Transactions window should be displayed.</div>",

				"<div><b>*</b> Transactions window is displayed.</div>", "Record appeared based on search criteria");
		TimeUtil.mediumWait();
		driver.switchTo().frame(0);

		highLightEle(driver, particularRecord_auditTrails_screenName, "Generic Template Audit Trails Screen", test);
		highLightEle(driver, revisionNo, "revision Number", test);
		highLightEle(driver, registration, "registration", test);
		highLightEle(driver, templateType_Value, "templateType_Value", test);
		verifyExactCaption(templateType_Value, "", "template type");
		highLightEle(driver, templateID_Value, "templateType_Value", test);
		verifyExactCaption(templateID_Value, PDF_Table_Generator_320V.PDFTFrontApprovalTemplateUniqueCode,
				"template ID");
		highLightEle(driver, title_Value, "templateType_Value", test);
		verifyExactCaption(title_Value, PDF_Table_Generator_320V.PDFTFrontApprovalTemplateDescription, "title");
		highLightEle(driver, type_Value, "type_Value", test);
		verifyExactCaption(type_Value, "PDF", "type");
		click4(preview_Button_statCh, "<div><b>*</b> Document preview should be displayed.</div>",
				"<div><b>*</b> Document preview is displayed.</div>", "Preview Button");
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
		js.executeScript("arguments[0].scrollIntoView();", lblInitiated);
		auditTrailInitiation(lblInitiated, lblInitiatedBy, lblInitiatedOn, remarksreasons, remarksreasonstext);
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_1, lbl_ValNoOfApprovalRequird1_1.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				"lbl_ValNoOfApprovalRequird1_1");
		highLightEle(driver, lbl_ValNoOfApprovalRequird1_2, lbl_ValNoOfApprovalRequird1_2.getText(), test);
		verifyExactCaption(lbl_ValNoOfApprovalRequird1_2, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				"lbl_ValNoOfApprovalRequird1_2");
		click4(auditTrails_Close_Icon, "<div><b>*</b> Generic Template Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Generic Template Audit Trails screen is displayed.</div>", "Audit Trails Close icon");

	}

}
