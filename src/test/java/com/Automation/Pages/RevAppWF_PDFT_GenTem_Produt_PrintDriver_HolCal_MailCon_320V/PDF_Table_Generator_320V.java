package com.Automation.Pages.RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

public class PDF_Table_Generator_320V extends ActionEngine {

	public static String PDFTHeaderUniqueCode;
	public static String PDFTHeaderDescription;

	public static String PDFTFooterUniqueCode;
	public static String PDFTFooterDescription;

	public static String PDFTChangeHistoryUniqueCode;
	public static String PDFTChangeHistoryDescription;

	public static String PDFTFrontApprovalTemplateUniqueCode;
	public static String PDFTFrontApprovalTemplateDescription;

	// ----------------Navigation Objects---------------

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.configuration)
	WebElement configuration;

	@FindBy(xpath = LocatorsRepository.configuration_Initiate)
	WebElement configuration_Initiate;

	@FindBy(xpath = LocatorsRepository.PDFTablGenerator_Registration)
	WebElement PDFTableGenerator_Menu;

	@FindBy(xpath = LocatorsRepository.configuration_AudiTrails)
	WebElement configuration_AudiTrails;

	@FindBy(xpath = LocatorsRepository.PDFTablGenerator_AuditTrails)
	WebElement PDFTableGeneratorAuditTrails_Menu;

	// ------------PDF Table Generator Registration Screen Objects-------------

	@FindBy(xpath = "//div[@id='lyhdttile']")
	WebElement PDFTableGenerator_Reg_Screen;// Screen Name

	@FindBy(xpath = "//input[@id='ViewerComponents_PdfTblGenCode']")
	WebElement textBox_UniqueCode;// Unique Code

	@FindBy(xpath = "//input[@id='ViewerComponents_PdfTblGenDesc']")
	WebElement textBox_Description;// Description

	// -----------------Template Type Objects--------------
	@FindBy(xpath = "//span[@id='select2-ViewerComponents_TemplateType-container']")
	WebElement dropDown_TemplateType;
	// ----------------DropDown Options Available--------------
	@FindBy(xpath = "//ul[@id='select2-ViewerComponents_TemplateType-results']/child::li[2]")
	WebElement dropDown_Option_Header;

	@FindBy(xpath = "//ul[@id='select2-ViewerComponents_TemplateType-results']/child::li[3]")
	WebElement dropDown_Option_Footer;

	@FindBy(xpath = "//ul[@id='select2-ViewerComponents_TemplateType-results']/child::li[4]")
	WebElement dropDown_Option_ChangeHistory;

	@FindBy(xpath = "//ul[@id='select2-ViewerComponents_TemplateType-results']/child::li[5]")
	WebElement dropDown_Option_FrontApprovalTemplate;

	@FindBy(xpath = "//input[@id='ViewerComponents_rowcount']")
	WebElement textBox_noOfRows;

	@FindBy(xpath = "//input[@id='ViewerComponents_columncount']")
	WebElement textBox_noOfColumns;

	@FindBy(xpath = "//input[@id='resetTable']")
	WebElement button_ResetTable;
	// Alert Confirm
	@FindBy(xpath = "//div[@class='ui-dialog-buttonset']//child::button[text()='Yes']")
	WebElement button_tableResetAlert_Yes;

	@FindBy(xpath = "//span[@id='modal-title-forColWidth']/span")
	WebElement screename_ColumnWidth;

	@FindBy(xpath = "//button[@id='SubmitWidth']")
	WebElement button_Submit_Width;

	// ------------Column Configurations (Row: 1 - Column: 1)
	@FindBy(xpath = "(//table[@id='basicTable']//tbody/child::tr)[1]/child::td[@id='0_0']")
	WebElement column1_Row1;

	// ----------Column Configurations (Row: 1 - Column: 2)

	@FindBy(xpath = "//table[@id='basicTable']//tbody/child::tr[1]/child::td[@id='0_1']")
	WebElement column2_Row1;

	// -----------Column Configurations (Row: 2 - Column: 1)

	@FindBy(xpath = "//table[@id='basicTable']//tbody/child::tr[2]/child::td[@id='1_0']")
	WebElement column1_Row2;

	// ----------Column Configurations (Row: 2 - Column: 2)

	@FindBy(xpath = "//table[@id='basicTable']//tbody/child::tr[2]/child::td[@id='1_1']")
	WebElement column2_Row2;

	// ---------------System Fields Selection--------------

	@FindBy(xpath = "//button[@id='txtSelPopup']/i")
	WebElement icon_TextSelectPopup;
	@FindBy(xpath = "//span[@id='myModalLabel']")
	WebElement screenName_ColumnConfigurations;
	@FindBy(xpath = "//textarea[@id='textValue']")
	WebElement textBox_Text;
	@FindBy(xpath = "//button[@id='FinalSubmitBtn']")
	WebElement buttonAdd;

	// --------------Biding Fields-------------

	@FindBy(xpath = "//div[@id='tab-table1']/table/tbody/child::tr[10]")
	WebElement systemField_UniqueCode;// PreparationRequestField

	@FindBy(xpath = "//div[@id='tab-table1']/table/tbody/child::tr[9]")
	WebElement systemField_DocTitle;// Preparation Request Field

	@FindBy(xpath = "//div[@id='PageDiv-md12']/ul/li[2]")
	WebElement tab_preparationFields;// Preparation Binding Fields Tab

	@FindBy(xpath = "//div[@id='tab-table2']/table/tbody/tr[2]/td[2]")
	WebElement systemField_PreparedBy;

	@FindBy(xpath = "//div[@id='tab-table2']/table/tbody/tr[3]/td[2]")
	WebElement systemField_PreparedOn;

	@FindBy(xpath = "//div[@id='PageDiv-md12']/ul/li[4]")
	WebElement tab_printFields;// Print Binding Fields Tab

	@FindBy(xpath = "//div[@id='tab-table4']/table/tbody/tr[1]/td[2]")
	WebElement systemField_PrintRequestUniqueCode;// Print Request Unique Code

	@FindBy(xpath = "//div[@id='tab-table4']/table/tbody/tr[9]/td[2]")
	WebElement systemField_PrintRequestValidUpTO;// Print Request Valid UpTO

	@FindBy(xpath = "//div[@id='tab-table4']/table/tbody/tr[8]/td[2]")
	WebElement systemField_PrintRequestNoOfCopies;// Print Request No OF copies

	@FindBy(xpath = "//div[@id='tab-table4']/table/tbody/tr[4]/td[2]")
	WebElement systemField_PrintRequestAuthorizedGroup;// Print Request No OF copies

	// Change History Fields

	@FindBy(xpath = "//table[@class='table table-bordered d-table']/tbody/tr[1]/td/following-sibling::td")
	WebElement systemFieldChangeHis_PreparedOn;

	@FindBy(xpath = "(//table[@class='table table-bordered d-table']/tbody/tr[2]/td/following-sibling::td)[1]")
	WebElement systemFieldChangeHis_VersionNumber;

	//Front Approval Template Fields
	
	@FindBy(xpath = "//div[@id='tab-table1']/table/tbody/tr[2]/td[2]")
	WebElement systemFieldFrontApprovalTemplate_Action;
	
	@FindBy(xpath = "//div[@id='tab-table1']/table/tbody/tr[3]/td[2]")
	WebElement systemFieldFrontApprovalTemplate_ActionBy;
	

	// Preview

	@FindBy(xpath = "//input[@id='PreviewBtn']")
	WebElement button_Preview;

	@FindBy(xpath = "//span[@id='PreviewCloseBtn']")
	WebElement button_Preview_Close;

	// Button Submit

	@FindBy(xpath = "//input[@id='PreviewBtn']/following-sibling::button[@id='btnSubmit']")
	WebElement button_Submit;

	// Confirmation

	@FindBy(xpath = "//span[@class='confirmation_text']")
	WebElement Confirm_Message;

	@FindBy(xpath = "//a[@id='cfnMsg_Next']")
	WebElement button_DoneCofirm;

	// Audi Trails Screen objects

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement screenName_AuditTrails;// Highlighting Header

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement screeName_SpecificRecord_auditTrails;

	@FindBy(xpath = "//span[@id='btnClientSearch']/i")
	WebElement searchThisPage;

	@FindBy(xpath = "//span[@id='btnAdvSearch']/i")
	WebElement advancedSearchIcon;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/i")
	WebElement totalRecordsCount;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement totalRecordsCountClose;

	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
	WebElement searchThisPageTextBox;

	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
	WebElement dropDown_searchBy_Audittrails;

	// Top 250 search filter
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropDown_Top_250records;

	// Unique code search filter
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement dropDown_searchBy_UniqueCode;
	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textBox_searchBy_UniqueCode;

	// Title
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement dropDown_searchBy_Title;
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement textBox_searchBy_Title;

	// Initiated Between
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropDown_searchBy_initiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;
	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;
	@FindBy(xpath = "//div[@class='daterangepicker ltr show-ranges show-calendar opensleft']/descendant::li[1]")
	WebElement currentDate_initiatedBetween;

	@FindBy(xpath = "//button[@class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement Apply_initiatedBetween;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement button_Apply;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr")
	WebElement Existin_Record;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblDocRecordPerPage;
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblDocPageNumBoxtxt;

	@FindBy(xpath = "//td[@class='recPerPage']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage;

	@FindBy(xpath = "//label[text()='Page No.']/following::input[@id='PageNo']")
	WebElement inputTxtPageNumBox;

	// Audit Trails Validations

	@FindBy(xpath = "(//span[@class='audit-value NOChangeOldValCls'])[1]")
	WebElement Value_UniqueCode;

	@FindBy(xpath = "(//span[@class='audit-value NOChangeOldValCls'])[2]")
	WebElement value_Description;

	@FindBy(xpath = "(//span[@class='audit-value NOChangeOldValCls'])[3]")
	WebElement value_TemplateType;

	@FindBy(xpath = "(//span[@class='audit-value NOChangeOldValCls'])[4]")
	WebElement value_NoOfRows;

	@FindBy(xpath = "(//span[@class='audit-value NOChangeOldValCls'])[5]")
	WebElement value_NoOfColumns;

	@FindBy(xpath = "//input[@id='PreviewBtnV1']")
	WebElement button_PreviewAuditTrails;

	
	@FindBy(xpath = "//h6[@id='status_heading-1']")
	WebElement label_FinalStatus;

	@FindBy(xpath = "//span[@class='inline-block caliber-sub-title-1']")
	WebElement lbl_Events;

	@FindBy(xpath = "//p[@class='status-message' and text()='Initiated']")
	WebElement lbl_Initiated;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated']/following-sibling::p)[1]")
	WebElement value_InitiatedBy;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated']/following-sibling::p)[2]")
	WebElement value_InitiatedOn;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated']/following-sibling::p)[3]")
	WebElement value_remarks;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[1]")
	WebElement lbl_ValNoOfApprovalRequird1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]")
	WebElement lbl_ValNoOfApprovalCompleted0_1;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']/child::span")
	WebElement btnClose_AuditTrails;

	public void PDFTableGeneratorWithAuditTrails(HashMap<String, String> testData) {
		prop = com.Automation.Utils.ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

		}

		PDFTHeaderUniqueCode = testData.get("HeaderUniqueCode") + TextUtils.randomNumber(3);
		PDFTHeaderDescription = testData.get("HeaderDescription") + TextUtils.randomNumber(3);
		PDFTFooterUniqueCode = testData.get("FooterUniqueCode") + TextUtils.randomNumber(3);
		PDFTFooterDescription = testData.get("FooterDescription") + TextUtils.randomNumber(3);
		PDFTChangeHistoryUniqueCode = testData.get("ChangeHistoryUniqueCode") + TextUtils.randomNumber(3);
		PDFTChangeHistoryDescription = testData.get("ChangeHistoryDescription") + TextUtils.randomNumber(3);
		PDFTFrontApprovalTemplateUniqueCode = testData.get("FrontApprovalTemplateUniqueCode")
				+ TextUtils.randomNumber(3);
		PDFTFrontApprovalTemplateDescription = testData.get("FrontApprovalTemplateDescription")
				+ TextUtils.randomNumber(3);
		// ------------------------Header Registration-----------------------
		// Navigation
		TimeUtil.shortWait();
		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"DocsIq Icon");
		TimeUtil.shortWait();
		click4(configuration, CommonStrings.ConfigurationMenu_AC.getValue(),
				CommonStrings.ConfigurationMenu_AR.getValue(), "Configuration Menu");
		TimeUtil.shortWait();
		click4(configuration_Initiate, CommonStrings.Configuration_InitiateMenu_AC.getValue(),
				CommonStrings.Configuration_InitiateMenu_AR.getValue(), "Initiate Menu");
		TimeUtil.shortWait();
		click4(PDFTableGenerator_Menu,
				"<div><b>*</b> ‘PDF Table Generator Registration Initiation’ screen should be displayed. </div>",
				"<div><b>*</b> ‘PDF Table Generator Registration Registration Initiation’ screen is displayed. </div>",
				"PDF Table Generator menu.");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		highLightElement(driver, PDFTableGenerator_Reg_Screen, "PDF Table Registration Inititaion", test);

		sendKeys(textBox_UniqueCode, "Enter valid 'Unique Code' into unique code text box.", PDFTHeaderUniqueCode,
				"Entered value should be dislayed in the 'Unique Code' textbox",
				"Entered value is dislayed in the 'Unique Code' textbox", "Unique Code input field");

		sendKeys(textBox_Description, "Enter valid 'Description' into description text box.", PDFTHeaderDescription,
				"Entered value should be dislayed in the 'Description' textbox",
				"Entered value is dislayed in the 'Description' textbox", "Description input field");

		click4(dropDown_TemplateType, "<div><b>*</b> Available template options should be displayed. ",
				"<div><b>*</b> Available template options are displayed.", "Template Type dropdown");

		TimeUtil.shortWait();
		click4(dropDown_Option_Header, "<div><b>*</b> Header should be selected in template type. ",
				"<div><b>*</b>Header is selected in template type.", "Header Template");
		TimeUtil.shortWait();
		sendKeys(textBox_noOfRows, "Enter valid 'No. Of Rows' into No. Of Rows text box.", testData.get("No Of Rows"),
				"Entered value should be dislayed in the 'No. Of Rows' textbox",
				"Entered value is dislayed in the 'No. Of Rows' textbox", "No. Of Rows input field");
		TimeUtil.shortWait();
		sendKeys(textBox_noOfColumns, "Enter valid 'No. Of Coloumns' into No. Of Coloumns text box.",
				testData.get("No Of Coloumns"), "Entered value should be dislayed in the 'No. Of Coloumns' textbox",
				"Entered value is dislayed in the 'No. Of Coloumns' textbox", "No. Of Coloumns input field");
		TimeUtil.shortWait();
		scrollToViewElement(button_ResetTable);

		click4(button_ResetTable, "<div><b>*</b> Table reset alert should be displayed with 'Yes/ No' options.",
				"<div><b>*</b> Table reset alert is displayed with 'Yes/ No' options.", "Table Reset Option");
		TimeUtil.shortWait();
		click4(button_tableResetAlert_Yes, "<div><b>*</b> Table reset alert should be closed.</div>",
				"<div><b>*</b> Table reset alert is closed.", "Table reset alert");

		highLightElement(driver, screename_ColumnWidth, "Column Width Screen", test);

		click4(button_Submit_Width,
				"<div><b>*</b> 'PDF Table Generator Registration Inititaion' screen should be displayed.</div>",
				"<div><b>*</b> 'PDF Table Generator Registration Inititaion' screen is displayed.", "Add button");

		// Column1 Row1
		TimeUtil.shortWait();
		doubleClick(driver, column1_Row1, "Column Configurations (Row: 1 - Column: 1)");
		TimeUtil.shortWait();
		highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
		TimeUtil.shortWait();
		sendKeys(textBox_Text, "Enter valid 'text' into No. Of Coloumns text box.", "Doc Unique Code: ",
				"Entered value should be dislayed in the 'Text' textbox",
				"Entered value is dislayed in the 'Text' textbox", "Text input field");
		TimeUtil.shortWait();
		click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
				"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 1 - Column: 1 cell");
		TimeUtil.shortWait();

		click4(systemField_UniqueCode,
				"<div><b>*</b> 'Unique code' field should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Unique code' field is displayed in 'Text' text box.", "Unique Code Biding Field");
		TimeUtil.shortWait();
		click4(buttonAdd,
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

		// Column2 Row1

		doubleClick(driver, column2_Row1, "Column Configurations (Row: 1 - Column: 2)");
		TimeUtil.shortWait();
		highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
		TimeUtil.shortWait();
		sendKeys(textBox_Text, "Enter valid 'text' into No. Of Coloumns text box.", "Doc Title: ",
				"Entered value should be dislayed in the 'Text' textbox",
				"Entered value is dislayed in the 'Text' textbox", "Text input field");
		TimeUtil.shortWait();
		click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
				"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 1 - Column: 2 cell");
		TimeUtil.shortWait();
		click4(systemField_DocTitle,
				"<div><b>*</b> 'Document Title' field should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Document Title' field is displayed in 'Text' text box.", "Document Title Biding Field");
		TimeUtil.shortWait();
		click4(buttonAdd,
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

		// Column1 Row2
		TimeUtil.shortWait();
		doubleClick(driver, column1_Row2, "Column Configurations (Row: 2 - Column: 1)");

		highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
		TimeUtil.shortWait();
		sendKeys(textBox_Text, "Enter valid 'text' into No. Of Coloumns text box.", "Prepared By: ",
				"Entered value should be dislayed in the 'Text' textbox",
				"Entered value is dislayed in the 'Text' textbox", "Text input field");

		click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
				"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 2 - Column: 1 cell");

		click4(tab_preparationFields,
				"<div><b>*</b> 'Preparation' fields should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Preparation' fields are displayed in 'Text' text box.", "Preparation Biding Field");
		TimeUtil.shortWait();
		click4(systemField_PreparedBy,
				"<div><b>*</b> 'Prepared By' field should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Prepared By' field is displayed in 'Text' text box.", "Prepared By Biding Field");
		TimeUtil.shortWait();
		click4(buttonAdd,
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

		// Column2 Row2

		doubleClick(driver, column2_Row2, "Column Configurations (Row: 2 - Column: 2)");
		TimeUtil.shortWait();
		highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
		TimeUtil.shortWait();
		sendKeys(textBox_Text, "Enter valid 'text' int text box.", "Prepared On: ",
				"Entered value should be dislayed in the 'Text' textbox",
				"Entered value is dislayed in the 'Text' textbox", "Text input field");

		click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
				"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 2 - Column: 2 cell");
		TimeUtil.shortWait();
		click4(tab_preparationFields,
				"<div><b>*</b> 'Preparation' fields should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Preparation' fields are displayed in 'Text' text box.", "Preparation Biding Field");
		TimeUtil.shortWait();
		click4(systemField_PreparedOn,
				"<div><b>*</b> 'Prepared By' field should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Prepared By' field is displayed in 'Text' text box.", "Prepared By Biding Field");
		TimeUtil.shortWait();
		click4(buttonAdd,
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");
		TimeUtil.shortWait();
		click4(button_Preview, "<div><b>*</b> Header preview window should be displayed.</div>",
				"<div><b>*</b>Header preview window is displayed.", "Preview button");

		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click4(button_Preview_Close, "<div><b>*</b> Header preview window should be closed.</div>",
				"<div><b>*</b>Header preview window is closed.", "Preview Close button");

		switchToBodyFrame(driver);
		click4(button_Submit, "<div><b>*</b> PDF table registration confirmation message should be displayed.</div>",
				"<div><b>*</b> PDF table registration confirmation message is displayed", "Submit button");

		highLightElement(driver, Confirm_Message, "PDF Table Generator Confirmation", test);

		click4(button_DoneCofirm, "<div><b>*</b> Screen navigates to 'Home' screen.</div>",
				"<div><b>*</b> Screen navigates to 'Home' screen", "Submit button");

		switchToDefaultContent(driver);

		// -----Audit Trails

		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"DocsIq Icon");
		TimeUtil.shortWait();
		click4(configuration, CommonStrings.ConfigurationMenu_AC.getValue(),
				CommonStrings.ConfigurationMenu_AR.getValue(), "Configuration");
		TimeUtil.shortWait();

		click4(configuration_AudiTrails, CommonStrings.Configuration_AuditTrails_AC.getValue(),
				CommonStrings.Configuration_AuditTrails_AR.getValue(),
				CommonStrings.Configuration_AuditTrails_DSC.getValue());
		TimeUtil.shortWait();
		click4(PDFTableGeneratorAuditTrails_Menu,
				"<div><b>*</b> 'PDF Table Generator- Audit Trails' screen should be displayed.</div>",
				"<div><b>*</b> 'PDF Table Generator- Audit Trails' screen is displayed.</div>",
				"PDF Table Generator Audit Trails");

		switchToBodyFrame(driver);

		TimeUtil.shortWait();

		highLightElement(driver, screenName_AuditTrails, "PDF Table Generator Registration Audit Trails Screen", test);

		highLightElement(driver, searchThisPage, searchThisPage.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, advancedSearchIcon, advancedSearchIcon.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, totalRecordsCount, totalRecordsCount.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, dropDown_searchBy_Audittrails, "SearchBy DropDown", test);
		TimeUtil.shortWait();

		// Search This page
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIcon_AR.getValue(), CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendKeys(searchThisPageTextBox, CommonStrings.ClientSearchIcon_DSC.getValue(), PDFTHeaderUniqueCode,
				CommonStrings.ClientSearchInputField_AC.getValue(), "Unique Code", "Search This Page textbox");
		TimeUtil.shortWait();
		highLightElement(driver, Existin_Record, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		searchThisPageTextBox.clear();
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIconClose_AR.getValue(), "Search This Page Icon");

		// Advanced Search Top 250
		TimeUtil.shortWait();
		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");
		TimeUtil.shortWait();
		click4(dropDown_Top_250records, CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 records seacrh filter");
		TimeUtil.shortWait();
		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// Advanced Search Unique Code

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");
		TimeUtil.shortWait();
		click4(dropDown_searchBy_UniqueCode, CommonStrings.UniqueCodeSearchFilter_AC.getValue(),
				CommonStrings.UniqueCodeSearchFilter_AR.getValue(), "Top 250 records seacrh filter");
		TimeUtil.shortWait();
		sendKeys(textBox_searchBy_UniqueCode, "Search with valid‘Doc. Unique Code'", PDFTHeaderUniqueCode,
				"Entered value should displayed in 'uniquecode text box'", "Unique Code text box",
				"Unique Code text box'");
		TimeUtil.shortWait();
		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// Advanced Search Title

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");
		TimeUtil.shortWait();
		click4(dropDown_searchBy_Title, CommonStrings.UniqueCodeSearchFilter_AC.getValue(),
				CommonStrings.UniqueCodeSearchFilter_AR.getValue(), "Top 250 records seacrh filter");
		TimeUtil.shortWait();
		sendKeys(textBox_searchBy_Title, "Search with valid‘Doc. Unique Code'", PDFTHeaderDescription,
				"Entered value should displayed in 'Description text box'", "PDF Table Description text box",
				"Description text box'");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// InitiatedBetween

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_initiatedBetween, CommonStrings.InitiatedBetweenSearchFilter_AC.getValue(),
				CommonStrings.InitiatedBetweenSearchFilter_AR.getValue(), "Initiated between search filter");

		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		highlightDisplayedElementsInRow();

		TimeUtil.shortWait();

		click4(Existin_Record, CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				"Existing Record Unique CodeS");

		TimeUtil.mediumWait();

		driver.switchTo().frame(0);

		highLightElement(driver, screeName_SpecificRecord_auditTrails, "'PdF Table Registration Audit Trails' Screen",
				test);

		TimeUtil.mediumWait();

		verifyExactCaption(Value_UniqueCode, PDFTHeaderUniqueCode, "Unique Code");
		TimeUtil.shortWait();
		verifyExactCaption(value_Description, PDFTHeaderDescription, "Description");
		TimeUtil.shortWait();
		verifyExactCaption(value_TemplateType, "Header", "Template Type");
		TimeUtil.shortWait();
		verifyExactCaption(value_NoOfRows, testData.get("No Of Rows"), "No Of Rows");
		TimeUtil.shortWait();
		verifyExactCaption(value_NoOfColumns, testData.get("No Of Coloumns"), "No Of Coloumns");

		TimeUtil.mediumWait();
		scrollToViewElement(label_FinalStatus);
		TimeUtil.mediumWait();
		highLightElement(driver, label_FinalStatus, label_FinalStatus.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events, lbl_Events.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Initiated, lbl_Initiated.getText(), test);
		verifyCaptionContains(value_InitiatedBy, Constants.userNameWithEMPID, "Initiated By");

		verifyCaptionContains(value_InitiatedOn, currentDateProductAudiitTrails, "Initiated On");

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.mediumWait();
		scrollToViewElement(btnClose_AuditTrails);
		TimeUtil.shortWait();
		highlightElement(driver, btnClose_AuditTrails);
		TimeUtil.shortWait();
		click4(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_AC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		switchToDefaultContent(driver);

		// ---------------------------Footer Registration---------------------------

		// Navigation
		TimeUtil.shortWait();
		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"DocsIq Icon");
		TimeUtil.shortWait();
		click4(configuration, CommonStrings.ConfigurationMenu_AC.getValue(),
				CommonStrings.ConfigurationMenu_AR.getValue(), "Configuration Menu");
		TimeUtil.shortWait();
		click4(configuration_Initiate, CommonStrings.Configuration_InitiateMenu_AC.getValue(),
				CommonStrings.Configuration_InitiateMenu_AR.getValue(), "Initiate Menu");
		TimeUtil.shortWait();
		click4(PDFTableGenerator_Menu,
				"<div><b>*</b> ‘PDF Table Generator Registration Initiation’ screen should be displayed. </div>",
				"<div><b>*</b> ‘PDF Table Generator Registration Registration Initiation’ screen is displayed. </div>",
				"PDF Table Generator menu.");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		highLightElement(driver, PDFTableGenerator_Reg_Screen, "PDF Table Registration Inititaion", test);

		sendKeys(textBox_UniqueCode, "Enter valid 'Unique Code' into unique code text box.", PDFTFooterUniqueCode,
				"Entered value should be dislayed in the 'Unique Code' textbox",
				"Entered value is dislayed in the 'Unique Code' textbox", "Unique Code input field");

		sendKeys(textBox_Description, "Enter valid 'Description' into description text box.", PDFTFooterDescription,
				"Entered value should be dislayed in the 'Description' textbox",
				"Entered value is dislayed in the 'Description' textbox", "Description input field");

		click4(dropDown_TemplateType, "<div><b>*</b> Available template options should be displayed. ",
				"<div><b>*</b> Available template options are displayed.", "Template Type dropdown");

		TimeUtil.shortWait();
		click4(dropDown_Option_Footer, "<div><b>*</b> 'Footer' should be selected in template type. ",
				"<div><b>*</b> 'Footer' is selected in template type.", "Footer Template");
		TimeUtil.shortWait();
		sendKeys(textBox_noOfRows, "Enter valid 'No. Of Rows' into No. Of Rows text box.", testData.get("No Of Rows"),
				"Entered value should be dislayed in the 'No. Of Rows' textbox",
				"Entered value is dislayed in the 'No. Of Rows' textbox", "No. Of Rows input field");
		TimeUtil.shortWait();
		sendKeys(textBox_noOfColumns, "Enter valid 'No. Of Coloumns' into No. Of Coloumns text box.",
				testData.get("No Of Coloumns"), "Entered value should be dislayed in the 'No. Of Coloumns' textbox",
				"Entered value is dislayed in the 'No. Of Coloumns' textbox", "No. Of Coloumns input field");
		TimeUtil.shortWait();
		scrollToViewElement(button_ResetTable);

		click4(button_ResetTable, "<div><b>*</b> Table reset alert should be displayed with 'Yes/ No' options.",
				"<div><b>*</b> Table reset alert is displayed with 'Yes/ No' options.", "Table Reset Option");
		TimeUtil.shortWait();
		click4(button_tableResetAlert_Yes, "<div><b>*</b> Table reset alert should be closed.</div>",
				"<div><b>*</b> Table reset alert is closed.", "Table reset alert");

		highLightElement(driver, screename_ColumnWidth, "Column Width Screen", test);

		click4(button_Submit_Width,
				"<div><b>*</b> 'PDF Table Generator Registration Inititaion' screen should be displayed.</div>",
				"<div><b>*</b> 'PDF Table Generator Registration Inititaion' screen is displayed.", "Add button");

		// Column1 Row1
		TimeUtil.shortWait();
		doubleClick(driver, column1_Row1, "Column Configurations (Row: 1 - Column: 1)");
		TimeUtil.shortWait();
		highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
		TimeUtil.shortWait();
		sendKeys(textBox_Text, "Enter valid 'text' into No. Of Coloumns text box.", "Print Request Unique Code: ",
				"Entered value should be dislayed in the 'Text' textbox",
				"Entered value is dislayed in the 'Text' textbox", "Text input field");
		TimeUtil.shortWait();
		click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
				"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 1 - Column: 1 cell");
		TimeUtil.shortWait();

		click4(tab_printFields, "<div><b>*</b> 'Print' fields should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Print' fields are displayed in 'Text' text box.", "Print Biding Fields");

		click4(systemField_PrintRequestUniqueCode,
				"<div><b>*</b> 'Print Request Unique code' field should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Print Request Unique code' field is displayed in 'Text' text box.",
				"Print Request Unique Code Biding Field");
		TimeUtil.shortWait();
		click4(buttonAdd,
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Registration Initiation' screen.</div>",
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Registration Initiation' screen", "Add button");

		// Column1 Row2

		doubleClick(driver, column2_Row1, "Column Configurations (Row: 1 - Column: 2)");
		TimeUtil.shortWait();
		highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
		TimeUtil.shortWait();
		sendKeys(textBox_Text, "Enter valid 'text' into No. Of Coloumns text box.", "Print RequestValid UpTO : ",
				"Entered value should be dislayed in the 'Text' textbox",
				"Entered value is dislayed in the 'Text' textbox", "Text input field");
		TimeUtil.shortWait();
		click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
				"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 1 - Column: 2 cell");
		TimeUtil.shortWait();

		click4(tab_printFields, "<div><b>*</b> 'Print' fields should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Print' fields are displayed in 'Text' text box.", "Print Biding Fields");
		TimeUtil.shortWait();
		click4(systemField_PrintRequestValidUpTO,
				"<div><b>*</b> 'Print Request Valid UpTO' field should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Print Request Valid UpTO' field is displayed in 'Text' text box.",
				"Print Request Valid UpTO Biding Field");

		TimeUtil.shortWait();
		click4(buttonAdd,
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

		// Column1 Row2
		TimeUtil.shortWait();
		doubleClick(driver, column1_Row2, "Column Configurations (Row: 2 - Column: 1)");

		highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
		TimeUtil.shortWait();
		sendKeys(textBox_Text, "Enter valid 'text' into No. Of Coloumns text box.", "Print Authorized User Group:  ",
				"Entered value should be dislayed in the 'Text' textbox",
				"Entered value is dislayed in the 'Text' textbox", "Text input field");
		TimeUtil.shortWait();
		click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
				"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 2 - Column: 1 cell");

		click4(tab_printFields, "<div><b>*</b> 'Print' fields should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Print' fields are displayed in 'Text' text box.", "Print Biding Fields");
		TimeUtil.shortWait();

		click4(systemField_PrintRequestAuthorizedGroup,
				"<div><b>*</b> 'Print Request Authorized Group' field should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Print Request Authorized Group' field is displayed in 'Text' text box.",
				"Print Request Authorized Group Biding Field");
		TimeUtil.shortWait();
		click4(buttonAdd,
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

		// Column2 Row2

		doubleClick(driver, column2_Row2, "Column Configurations (Row: 2 - Column: 2)");
		TimeUtil.shortWait();
		highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
		TimeUtil.shortWait();
		sendKeys(textBox_Text, "Enter valid 'text' into No. Of Coloumns text box.", "No Of Copies ",
				"Entered value should be dislayed in the 'Text' textbox",
				"Entered value is dislayed in the 'Text' textbox", "Text input field");
		TimeUtil.shortWait();
		click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
				"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 2 - Column: 2 cell");
		TimeUtil.shortWait();
		click4(tab_printFields, "<div><b>*</b> 'Print' fields should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'Print' fields are displayed in 'Text' text box.", "Print Biding Fields");
		TimeUtil.shortWait();
		click4(systemField_PrintRequestNoOfCopies,
				"<div><b>*</b> 'No of copies' field should be displayed in 'Text' text box.</div>",
				"<div><b>*</b>'No of copies' field is displayed in 'Text' text box.", "No of copies binding Field");

		click4(buttonAdd,
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
				"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

		click4(button_Preview, "<div><b>*</b> Header preview window should be displayed.</div>",
				"<div><b>*</b>Header preview window is displayed.", "Preview button");

		switchToDefaultContent(driver);
		TimeUtil.shortWait();
		
		scrollToBottomPage(driver);
		click4(button_Preview_Close, "<div><b>*</b> Header preview window should be closed.</div>",
				"<div><b>*</b>Header preview window is closed.", "Preview Close button");

		switchToBodyFrame(driver);
		click4(button_Submit, "<div><b>*</b> PDF table registration confirmation message should be displayed.</div>",
				"<div><b>*</b> PDF table registration confirmation message is displayed", "Submit button");

		highLightElement(driver, Confirm_Message, "PDF Table Generator Confirmation", test);

		click4(button_DoneCofirm, "<div><b>*</b> Screen navigates to 'Home' screen.</div>",
				"<div><b>*</b> Screen navigates to 'Home' screen", "Submit button");

		switchToDefaultContent(driver);

		// --------Footer Audit Trails--------------------------

		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"DocsIq Icon");
		TimeUtil.shortWait();
		click4(configuration, CommonStrings.ConfigurationMenu_AC.getValue(),
				CommonStrings.ConfigurationMenu_AR.getValue(), "Configuration");
		TimeUtil.shortWait();

		click4(configuration_AudiTrails, CommonStrings.Configuration_AuditTrails_AC.getValue(),
				CommonStrings.Configuration_AuditTrails_AR.getValue(),
				CommonStrings.Configuration_AuditTrails_DSC.getValue());

		click4(PDFTableGeneratorAuditTrails_Menu,
				"<div><b>*</b> 'PDF Table Generator- Audit Trails' screen should be displayed.</div>",
				"<div><b>*</b> 'PDF Table Generator- Audit Trails' screen is displayed.</div>",
				"PDF Table Generator Audit Trails");

		switchToBodyFrame(driver);

		TimeUtil.shortWait();

		highLightElement(driver, screenName_AuditTrails, "PDF Table Generator Registration Audit Trails Screen", test);

		highLightElement(driver, searchThisPage, searchThisPage.getText(), test);
		highLightElement(driver, advancedSearchIcon, advancedSearchIcon.getText(), test);
		highLightElement(driver, totalRecordsCount, totalRecordsCount.getText(), test);
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		highLightElement(driver, dropDown_searchBy_Audittrails, "SearchBy DropDown", test);

		// Search This page
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIcon_AR.getValue(), CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendKeys(searchThisPageTextBox, CommonStrings.ClientSearchIcon_DSC.getValue(), PDFTFooterUniqueCode,
				CommonStrings.ClientSearchInputField_AC.getValue(), "Unique Code", "Search This Page textbox");
		TimeUtil.shortWait();
		highLightElement(driver, Existin_Record, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		searchThisPageTextBox.clear();
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIconClose_AR.getValue(), "Search This Page Icon");

		// Advanced Search Top 250

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_Top_250records, CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 records seacrh filter");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// Advanced Search Unique Code

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_UniqueCode, CommonStrings.UniqueCodeSearchFilter_AC.getValue(),
				CommonStrings.UniqueCodeSearchFilter_AR.getValue(), "Top 250 records seacrh filter");

		sendKeys(textBox_searchBy_UniqueCode, "Search with valid‘Doc. Unique Code'", PDFTFooterUniqueCode,
				"Entered value should displayed in 'uniquecode text box'", "Unique Code text box",
				"Unique Code text box'");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// Advanced Search Description

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_Title, CommonStrings.UniqueCodeSearchFilter_AC.getValue(),
				CommonStrings.UniqueCodeSearchFilter_AR.getValue(), "Top 250 records seacrh filter");

		sendKeys(textBox_searchBy_Title, "Search with valid‘Doc. Unique Code'", PDFTFooterDescription,
				"Entered value should displayed in 'Description text box'", "PDF Table Description text box",
				"Description text box'");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// InitiatedBetween

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_initiatedBetween, CommonStrings.InitiatedBetweenSearchFilter_AC.getValue(),
				CommonStrings.InitiatedBetweenSearchFilter_AR.getValue(), "Initiated between search filter");

		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		highlightDisplayedElementsInRow();

		TimeUtil.shortWait();

		click4(Existin_Record, CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				"Existing Record Unique CodeS");

		TimeUtil.mediumWait();

		driver.switchTo().frame(0);

		highLightElement(driver, screeName_SpecificRecord_auditTrails, "'PdF Table Registration Audit Trails' Screen",
				test);

		TimeUtil.mediumWait();

		verifyExactCaption(Value_UniqueCode, PDFTFooterUniqueCode, "Unique Code");
		TimeUtil.shortWait();
		verifyExactCaption(value_Description, PDFTFooterDescription, "Description");
		TimeUtil.shortWait();
		verifyExactCaption(value_TemplateType, "Footer", "Template Type");
		TimeUtil.shortWait();
		verifyExactCaption(value_NoOfRows, testData.get("No Of Rows"), "No Of Rows");
		TimeUtil.shortWait();
		verifyExactCaption(value_NoOfColumns, testData.get("No Of Coloumns"), "No Of Coloumns");

		TimeUtil.mediumWait();
		scrollToViewElement(label_FinalStatus);
		TimeUtil.mediumWait();
		highLightElement(driver, label_FinalStatus, label_FinalStatus.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events, lbl_Events.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Initiated, lbl_Initiated.getText(), test);
		verifyCaptionContains(value_InitiatedBy, Constants.userNameWithEMPID, "Initiated By");

		verifyCaptionContains(value_InitiatedOn, currentDateProductAudiitTrails, "Initiated On");

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.mediumWait();
		scrollToViewElement(btnClose_AuditTrails);
		TimeUtil.shortWait();
		highlightElement(driver, btnClose_AuditTrails);
		TimeUtil.shortWait();
		click4(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_AC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());

		switchToDefaultContent(driver);

		// -------------------------Change History-----------------
		// Navigation
				TimeUtil.shortWait();
				click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
						"DocsIq Icon");
				TimeUtil.shortWait();
				click4(configuration, CommonStrings.ConfigurationMenu_AC.getValue(),
						CommonStrings.ConfigurationMenu_AR.getValue(), "Configuration Menu");
				TimeUtil.shortWait();
				click4(configuration_Initiate, CommonStrings.Configuration_InitiateMenu_AC.getValue(),
						CommonStrings.Configuration_InitiateMenu_AR.getValue(), "Initiate Menu");
				TimeUtil.shortWait();
				click4(PDFTableGenerator_Menu,
						"<div><b>*</b> ‘PDF Table Generator Registration Initiation’ screen should be displayed. </div>",
						"<div><b>*</b> ‘PDF Table Generator Registration Registration Initiation’ screen is displayed. </div>",
						"PDF Table Generator menu.");
				TimeUtil.shortWait();
				switchToBodyFrame(driver);
			highLightElement(driver, PDFTableGenerator_Reg_Screen, "PDF Table Registration Inititaion", test);

				sendKeys(textBox_UniqueCode, "Enter valid 'Unique Code' into unique code text box.",PDFTChangeHistoryUniqueCode,
						"Entered value should be dislayed in the 'Unique Code' textbox",
						"Entered value is dislayed in the 'Unique Code' textbox", "Unique Code input field");

				sendKeys(textBox_Description, "Enter valid 'Description' into description text box.", PDFTChangeHistoryDescription,
						"Entered value should be dislayed in the 'Description' textbox",
						"Entered value is dislayed in the 'Description' textbox", "Description input field");

				click4(dropDown_TemplateType, "<div><b>*</b> Available template options should be displayed. ",
						"<div><b>*</b> Available template options are displayed.", "Template Type dropdown");

				TimeUtil.shortWait();
				click4(dropDown_Option_ChangeHistory, "<div><b>*</b>Change History should be selected in template type. ",
						"<div><b>*</b>Change History is selected in template type.", "Change History Template");
				TimeUtil.shortWait();
				sendKeys(textBox_noOfRows, "Enter valid 'No. Of Rows' into No. Of Rows text box.", testData.get("No Of Rows"),
						"Entered value should be dislayed in the 'No. Of Rows' textbox",
						"Entered value is dislayed in the 'No. Of Rows' textbox", "No. Of Rows input field");
				TimeUtil.shortWait();
				sendKeys(textBox_noOfColumns, "Enter valid 'No. Of Coloumns' into No. Of Coloumns text box.",
						testData.get("No Of Coloumns"), "Entered value should be dislayed in the 'No. Of Coloumns' textbox",
						"Entered value is dislayed in the 'No. Of Coloumns' textbox", "No. Of Coloumns input field");
				TimeUtil.shortWait();
				scrollToViewElement(button_ResetTable);

				click4(button_ResetTable, "<div><b>*</b> Table reset alert should be displayed with 'Yes/ No' options.",
						"<div><b>*</b> Table reset alert is displayed with 'Yes/ No' options.", "Table Reset Option");
				TimeUtil.shortWait();
				click4(button_tableResetAlert_Yes, "<div><b>*</b> Table reset alert should be closed.</div>",
						"<div><b>*</b> Table reset alert is closed.", "Table reset alert");

				highLightElement(driver, screename_ColumnWidth, "Column Width Screen", test);

				click4(button_Submit_Width,
						"<div><b>*</b> 'PDF Table Generator Registration Inititaion' screen should be displayed.</div>",
						"<div><b>*</b> 'PDF Table Generator Registration Inititaion' screen is displayed.", "Add button");

				// Column1 Row1
				TimeUtil.shortWait();
				doubleClick(driver, column1_Row1, "Column Configurations (Row: 1 - Column: 1)");
				TimeUtil.shortWait();
				highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
				TimeUtil.shortWait();
				sendKeys(textBox_Text, "Enter valid 'text' into text box.", "Prepared On",
						"Entered value should be dislayed in the 'Text' textbox",
						"Entered value is dislayed in the 'Text' textbox", "Text input field");
				TimeUtil.shortWait();
				click4(buttonAdd,
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

				// Column2 Row1

				doubleClick(driver, column2_Row1, "Column Configurations (Row: 1 - Column: 2)");
				TimeUtil.shortWait();
				highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
				TimeUtil.shortWait();
				sendKeys(textBox_Text, "Enter valid 'text' into text box.", "Version Number ",
						"Entered value should be dislayed in the 'Text' textbox",
						"Entered value is dislayed in the 'Text' textbox", "Text input field");
				TimeUtil.shortWait();
				click4(buttonAdd,
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

				// Column1 Row2
				TimeUtil.shortWait();
				doubleClick(driver, column1_Row2, "Column Configurations (Row: 2 - Column: 1)");

				highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
				TimeUtil.shortWait();

				click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
						"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 2 - Column: 1 cell");

				TimeUtil.shortWait();
				click4(systemFieldChangeHis_PreparedOn,
						"<div><b>*</b> 'Prepared On' field should be displayed in 'Text' text box.</div>",
						"<div><b>*</b>'Prepared On' field is displayed in 'Text' text box.", "Prepared On Biding Field");
				TimeUtil.shortWait();
				click4(buttonAdd,
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

				// Column2 Row2

				doubleClick(driver, column2_Row2, "Column Configurations (Row: 2 - Column: 2)");
				TimeUtil.shortWait();
				highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
				TimeUtil.shortWait();
				click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
						"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 2 - Column: 2 cell");
				TimeUtil.shortWait();
				click4(systemFieldChangeHis_VersionNumber,
						"<div><b>*</b> 'Version Number' field should be displayed in 'Text' text box.</div>",
						"<div><b>*</b>'Version Number' field is displayed in 'Text' text box.", "Version Number Biding Field");
				TimeUtil.shortWait();
				click4(buttonAdd,
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");
				TimeUtil.shortWait();
				click4(button_Preview, "<div><b>*</b> Header preview window should be displayed.</div>",
						"<div><b>*</b>Header preview window is displayed.", "Preview button");

				switchToDefaultContent(driver);
				TimeUtil.mediumWait();
				click4(button_Preview_Close, "<div><b>*</b> Change History preview window should be closed.</div>",
						"<div><b>*</b>Change History preview window is closed.", "Preview Close button");

				switchToBodyFrame(driver);
				click4(button_Submit, "<div><b>*</b> PDF table registration confirmation message should be displayed.</div>",
						"<div><b>*</b> PDF table registration confirmation message is displayed", "Submit button");

				highLightElement(driver, Confirm_Message, "PDF Table Generator Confirmation", test);

				click4(button_DoneCofirm, "<div><b>*</b> Screen navigates to 'Home' screen.</div>",
						"<div><b>*</b> Screen navigates to 'Home' screen", "Submit button");

				switchToDefaultContent(driver);
				
				//-----------Change History Audit Trails-----------
				
				click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
						"DocsIq Icon");
				TimeUtil.shortWait();
				click4(configuration, CommonStrings.ConfigurationMenu_AC.getValue(),
						CommonStrings.ConfigurationMenu_AR.getValue(), "Configuration");
				TimeUtil.shortWait();

				click4(configuration_AudiTrails, CommonStrings.Configuration_AuditTrails_AC.getValue(),
						CommonStrings.Configuration_AuditTrails_AR.getValue(),
						CommonStrings.Configuration_AuditTrails_DSC.getValue());

				click4(PDFTableGeneratorAuditTrails_Menu,
						"<div><b>*</b> 'PDF Table Generator- Audit Trails' screen should be displayed.</div>",
						"<div><b>*</b> 'PDF Table Generator- Audit Trails' screen is displayed.</div>",
						"PDF Table Generator Audit Trails");

				switchToBodyFrame(driver);

				TimeUtil.shortWait();

				highLightElement(driver, screenName_AuditTrails, "PDF Table Generator Registration Audit Trails Screen", test);

				highLightElement(driver, searchThisPage, searchThisPage.getText(), test);
				highLightElement(driver, advancedSearchIcon, advancedSearchIcon.getText(), test);
				highLightElement(driver, totalRecordsCount, totalRecordsCount.getText(), test);
				highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
				highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
				highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
				highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
				highLightElement(driver, dropDown_searchBy_Audittrails, "SearchBy DropDown", test);

				// Search This page
				click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
						CommonStrings.ClientSearchIcon_AR.getValue(), CommonStrings.ClientSearchIcon_DSC.getValue());
				TimeUtil.shortWait();
				sendKeys(searchThisPageTextBox, CommonStrings.ClientSearchIcon_DSC.getValue(), PDFTChangeHistoryUniqueCode,
						CommonStrings.ClientSearchInputField_AC.getValue(), "Unique Code", "Search This Page textbox");
				TimeUtil.shortWait();
				highLightElement(driver, Existin_Record, "Displayed Record with global search", test);
				TimeUtil.shortWait();
				searchThisPageTextBox.clear();
				click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
						CommonStrings.ClientSearchIconClose_AR.getValue(), "Search This Page Icon");

				// Advanced Search Top 250

				click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
						CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

				click4(dropDown_Top_250records, CommonStrings.Top250Records_AC.getValue(),
						CommonStrings.Top250Records_AR.getValue(), "Top 250 records seacrh filter");

				click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
						"Apply button");

				TimeUtil.shortWait();

				// Total Records Count
				click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();
				click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();

				// Advanced Search Unique Code

				click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
						CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

				click4(dropDown_searchBy_UniqueCode, CommonStrings.UniqueCodeSearchFilter_AC.getValue(),
						CommonStrings.UniqueCodeSearchFilter_AR.getValue(), "Top 250 records seacrh filter");

				sendKeys(textBox_searchBy_UniqueCode, "Search with valid‘Doc. Unique Code'", PDFTChangeHistoryUniqueCode,
						"Entered value should displayed in 'uniquecode text box'", "Unique Code text box",
						"Unique Code text box'");

				click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
						"Apply button");

				TimeUtil.shortWait();

				// Total Records Count
				click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();
				click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();

				// Advanced Search Description

				click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
						CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

				click4(dropDown_searchBy_Title, CommonStrings.UniqueCodeSearchFilter_AC.getValue(),
						CommonStrings.UniqueCodeSearchFilter_AR.getValue(), "Top 250 records seacrh filter");

				sendKeys(textBox_searchBy_Title, "Search with valid‘Doc. Unique Code'", PDFTChangeHistoryDescription,
						"Entered value should displayed in 'Description text box'", "PDF Table Description text box",
						"Description text box'");

				click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
						"Apply button");

				TimeUtil.shortWait();

				// Total Records Count
				click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();
				click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();

				// InitiatedBetween

				click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
						CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

				click4(dropDown_searchBy_initiatedBetween, CommonStrings.InitiatedBetweenSearchFilter_AC.getValue(),
						CommonStrings.InitiatedBetweenSearchFilter_AR.getValue(), "Initiated between search filter");

				click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
						"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
				selectDateInitiatedBtwn(btnApplyCal);

				click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
						"Apply button");

				// Total Records Count
				click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();
				click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();

				highlightDisplayedElementsInRow();

				TimeUtil.shortWait();

				click4(Existin_Record, CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
						"Existing Record Unique CodeS");

				TimeUtil.mediumWait();

				driver.switchTo().frame(0);

				highLightElement(driver, screeName_SpecificRecord_auditTrails, "'PdF Table Registration Audit Trails' Screen",
						test);

				TimeUtil.mediumWait();

				verifyExactCaption(Value_UniqueCode, PDFTFooterUniqueCode, "Unique Code");
				TimeUtil.shortWait();
				verifyExactCaption(value_Description, PDFTFooterDescription, "Description");
				TimeUtil.shortWait();
				verifyExactCaption(value_TemplateType, "Footer", "Template Type");
				TimeUtil.shortWait();
				verifyExactCaption(value_NoOfRows, testData.get("No Of Rows"), "No Of Rows");
				TimeUtil.shortWait();
				verifyExactCaption(value_NoOfColumns, testData.get("No Of Coloumns"), "No Of Coloumns");

				TimeUtil.mediumWait();
				scrollToViewElement(label_FinalStatus);
				TimeUtil.mediumWait();
				highLightElement(driver, label_FinalStatus, label_FinalStatus.getText(), test);
				TimeUtil.shortWait();
				highLightElement(driver, lbl_Events, lbl_Events.getText(), test);
				TimeUtil.shortWait();
				highLightElement(driver, lbl_Initiated, lbl_Initiated.getText(), test);
				verifyCaptionContains(value_InitiatedBy, Constants.userNameWithEMPID, "Initiated By");

				verifyCaptionContains(value_InitiatedOn, currentDateProductAudiitTrails, "Initiated On");

				TimeUtil.shortWait();
				verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
						Constants.NoOF_APPROVALS_REQUIREDAS0);
				TimeUtil.shortWait();
				verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
						Constants.NoOF_APPROVALS_COMPLETEDAS0);

				TimeUtil.mediumWait();
				scrollToViewElement(btnClose_AuditTrails);
				TimeUtil.shortWait();
				highlightElement(driver, btnClose_AuditTrails);
				TimeUtil.shortWait();
				click4(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_AC.getValue(),
						CommonStrings.CloseButtonAuditTrails_AR.getValue(),
						CommonStrings.AuditTrailsCloseButtonString.getValue());
			switchToDefaultContent(driver);
	
				
				//-------------Front Approval Template------------

				// Navigation
				TimeUtil.shortWait();
				click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
						"DocsIq Icon");
				TimeUtil.shortWait();
				click4(configuration, CommonStrings.ConfigurationMenu_AC.getValue(),
						CommonStrings.ConfigurationMenu_AR.getValue(), "Configuration Menu");
				TimeUtil.shortWait();
				click4(configuration_Initiate, CommonStrings.Configuration_InitiateMenu_AC.getValue(),
						CommonStrings.Configuration_InitiateMenu_AR.getValue(), "Initiate Menu");
				TimeUtil.shortWait();
				click4(PDFTableGenerator_Menu,
						"<div><b>*</b> ‘PDF Table Generator Registration Initiation’ screen should be displayed. </div>",
						"<div><b>*</b> ‘PDF Table Generator Registration Registration Initiation’ screen is displayed. </div>",
						"PDF Table Generator menu.");
				TimeUtil.shortWait();
				switchToBodyFrame(driver);
				highLightElement(driver, PDFTableGenerator_Reg_Screen, "PDF Table Registration Inititaion", test);

				sendKeys(textBox_UniqueCode, "Enter valid 'Unique Code' into unique code text box.",PDFTFrontApprovalTemplateUniqueCode,
						"Entered value should be dislayed in the 'Unique Code' textbox",
						"Entered value is dislayed in the 'Unique Code' textbox", "Unique Code input field");

				sendKeys(textBox_Description, "Enter valid 'Description' into description text box.", PDFTFrontApprovalTemplateDescription,
						"Entered value should be dislayed in the 'Description' textbox",
						"Entered value is dislayed in the 'Description' textbox", "Description input field");

				click4(dropDown_TemplateType, "<div><b>*</b> Available template options should be displayed. ",
						"<div><b>*</b> Available template options are displayed.", "Template Type dropdown");

				TimeUtil.shortWait();
				click4(dropDown_Option_FrontApprovalTemplate, "<div><b>*</b>'Front Approval Template' should be selected in template type. ",
						"<div><b>*</b> 'Front Approval Template' is selected in template type.", "Front Approval Template");
				TimeUtil.shortWait();
				sendKeys(textBox_noOfRows, "Enter valid 'No. Of Rows' into No. Of Rows text box.", testData.get("No Of Rows"),
						"Entered value should be dislayed in the 'No. Of Rows' textbox",
						"Entered value is dislayed in the 'No. Of Rows' textbox", "No. Of Rows input field");
				TimeUtil.shortWait();
				sendKeys(textBox_noOfColumns, "Enter valid 'No. Of Coloumns' into No. Of Coloumns text box.",
						testData.get("No Of Coloumns"), "Entered value should be dislayed in the 'No. Of Coloumns' textbox",
						"Entered value is dislayed in the 'No. Of Coloumns' textbox", "No. Of Coloumns input field");
				TimeUtil.shortWait();
				scrollToViewElement(button_ResetTable);

				click4(button_ResetTable, "<div><b>*</b> Table reset alert should be displayed with 'Yes/ No' options.",
						"<div><b>*</b> Table reset alert is displayed with 'Yes/ No' options.", "Table Reset Option");
				TimeUtil.shortWait();
				click4(button_tableResetAlert_Yes, "<div><b>*</b> Table reset alert should be closed.</div>",
						"<div><b>*</b> Table reset alert is closed.", "Table reset alert");

				highLightElement(driver, screename_ColumnWidth, "Column Width Screen", test);

				click4(button_Submit_Width,
						"<div><b>*</b> 'PDF Table Generator Registration Inititaion' screen should be displayed.</div>",
						"<div><b>*</b> 'PDF Table Generator Registration Inititaion' screen is displayed.", "Add button");

				// Column1 Row1
				TimeUtil.shortWait();
				doubleClick(driver, column1_Row1, "Column Configurations (Row: 1 - Column: 1)");
				TimeUtil.shortWait();
				highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
				TimeUtil.shortWait();
				sendKeys(textBox_Text, "Enter valid 'text' into text box.", " Action ",
						"Entered value should be dislayed in the 'Text' textbox",
						"Entered value is dislayed in the 'Text' textbox", "Text input field");
				TimeUtil.shortWait();
				click4(buttonAdd,
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

				// Column2 Row1

				doubleClick(driver, column2_Row1, "Column Configurations (Row: 1 - Column: 2)");
				TimeUtil.shortWait();
				highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
				TimeUtil.shortWait();
				sendKeys(textBox_Text, "Enter valid 'text' into text box.", " Action By ",
						"Entered value should be dislayed in the 'Text' textbox",
						"Entered value is dislayed in the 'Text' textbox", "Text input field");
				TimeUtil.shortWait();
				click4(buttonAdd,
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

				// Column1 Row2
				TimeUtil.shortWait();
				doubleClick(driver, column1_Row2, "Column Configurations (Row: 2 - Column: 1)");

				highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
				TimeUtil.shortWait();

				click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
						"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 2 - Column: 1 cell");

				TimeUtil.shortWait();
				click4(systemFieldFrontApprovalTemplate_Action,
						"<div><b>*</b> 'Action' field should be displayed in 'Text' text box.</div>",
						"<div><b>*</b>'Action' field is displayed in 'Text' text box.", "Action Biding Field");
				TimeUtil.shortWait();
				click4(buttonAdd,
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");

				// Column2 Row2

				doubleClick(driver, column2_Row2, "Column Configurations (Row: 2 - Column: 2)");
				TimeUtil.shortWait();
				highLightElement(driver, screenName_ColumnConfigurations, "Column Configurations Screen", test);
				TimeUtil.shortWait();

				click4(icon_TextSelectPopup, "<div><b>*</b> 'System Fields' screen should be displayed.</div>",
						"<div><b>*</b> 'System Fields' screen is displayed.", "Row: 2 - Column: 2 cell");
				TimeUtil.shortWait();
				click4(systemFieldFrontApprovalTemplate_ActionBy,
						"<div><b>*</b> 'Action By' field should be displayed in 'Text' text box.</div>",
						"<div><b>*</b>'Action By' field is displayed in 'Text' text box.", "Action By Biding Field");
				TimeUtil.shortWait();
				click4(buttonAdd,
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen.</div>",
						"<div><b>*</b> Screen navigates to 'PDF Table Generator Reistration Initiation' screen", "Add button");
				TimeUtil.shortWait();
				click4(button_Preview, "<div><b>*</b> 'Front Approval Template' preview window should be displayed.</div>",
						"<div><b>*</b>'Front Approval Template' preview window is displayed.", "Preview button");

				switchToDefaultContent(driver);
				TimeUtil.mediumWait();
				click4(button_Preview_Close, "<div><b>*</b> 'Front Approval Template' preview window should be closed.</div>",
						"<div><b>*</b>'Front Approval Template' preview window is closed.", "Preview Close button");

				switchToBodyFrame(driver);
				click4(button_Submit, "<div><b>*</b> PDF table registration confirmation message should be displayed.</div>",
						"<div><b>*</b> PDF table registration confirmation message is displayed", "Submit button");

				highLightElement(driver, Confirm_Message, "PDF Table Generator Confirmation", test);

				click4(button_DoneCofirm, "<div><b>*</b> Screen navigates to 'Home' screen.</div>",
						"<div><b>*</b> Screen navigates to 'Home' screen", "Submit button");

				switchToDefaultContent(driver);
				
				//-------------Front Approval Template Audit Trails
				click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
						"DocsIq Icon");
				TimeUtil.shortWait();
				click4(configuration, CommonStrings.ConfigurationMenu_AC.getValue(),
						CommonStrings.ConfigurationMenu_AR.getValue(), "Configuration");
				TimeUtil.shortWait();

				click4(configuration_AudiTrails, CommonStrings.Configuration_AuditTrails_AC.getValue(),
						CommonStrings.Configuration_AuditTrails_AR.getValue(),
						CommonStrings.Configuration_AuditTrails_DSC.getValue());

				click4(PDFTableGeneratorAuditTrails_Menu,
						"<div><b>*</b> 'PDF Table Generator- Audit Trails' screen should be displayed.</div>",
						"<div><b>*</b> 'PDF Table Generator- Audit Trails' screen is displayed.</div>",
						"PDF Table Generator Audit Trails");

				switchToBodyFrame(driver);

				TimeUtil.shortWait();

				highLightElement(driver, screenName_AuditTrails, "PDF Table Generator Registration Audit Trails Screen", test);

				highLightElement(driver, searchThisPage, searchThisPage.getText(), test);
				highLightElement(driver, advancedSearchIcon, advancedSearchIcon.getText(), test);
				highLightElement(driver, totalRecordsCount, totalRecordsCount.getText(), test);
				highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
				highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
				highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
				highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
				highLightElement(driver, dropDown_searchBy_Audittrails, "SearchBy DropDown", test);

				// Search This page
				click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
						CommonStrings.ClientSearchIcon_AR.getValue(), CommonStrings.ClientSearchIcon_DSC.getValue());
				TimeUtil.shortWait();
				sendKeys(searchThisPageTextBox, CommonStrings.ClientSearchIcon_DSC.getValue(), PDFTFrontApprovalTemplateUniqueCode,
						CommonStrings.ClientSearchInputField_AC.getValue(), "Unique Code", "Search This Page textbox");
				TimeUtil.shortWait();
				highLightElement(driver, Existin_Record, "Displayed Record with global search", test);
				TimeUtil.shortWait();
				searchThisPageTextBox.clear();
				click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
						CommonStrings.ClientSearchIconClose_AR.getValue(), "Search This Page Icon");

				// Advanced Search Top 250

				click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
						CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

				click4(dropDown_Top_250records, CommonStrings.Top250Records_AC.getValue(),
						CommonStrings.Top250Records_AR.getValue(), "Top 250 records seacrh filter");

				click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
						"Apply button");

				TimeUtil.shortWait();

				// Total Records Count
				click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();
				click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();

				// Advanced Search Unique Code

				click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
						CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

				click4(dropDown_searchBy_UniqueCode, CommonStrings.UniqueCodeSearchFilter_AC.getValue(),
						CommonStrings.UniqueCodeSearchFilter_AR.getValue(), "Top 250 records seacrh filter");

				sendKeys(textBox_searchBy_UniqueCode, "Search with valid‘Doc. Unique Code'", PDFTFrontApprovalTemplateUniqueCode,
						"Entered value should displayed in 'uniquecode text box'", "Unique Code text box",
						"Unique Code text box'");

				click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
						"Apply button");

				TimeUtil.shortWait();

				// Total Records Count
				click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();
				click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();

				// Advanced Search Description

				click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
						CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

				click4(dropDown_searchBy_Title, CommonStrings.UniqueCodeSearchFilter_AC.getValue(),
						CommonStrings.UniqueCodeSearchFilter_AR.getValue(), "Top 250 records seacrh filter");

				sendKeys(textBox_searchBy_Title, "Search with valid‘Doc. Unique Code'", PDFTFrontApprovalTemplateDescription,
						"Entered value should displayed in 'Description text box'", "PDF Table Description text box",
						"Description text box'");

				click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
						"Apply button");

				TimeUtil.shortWait();

				// Total Records Count
				click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();
				click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();

				// InitiatedBetween

				click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
						CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

				click4(dropDown_searchBy_initiatedBetween, CommonStrings.InitiatedBetweenSearchFilter_AC.getValue(),
						CommonStrings.InitiatedBetweenSearchFilter_AR.getValue(), "Initiated between search filter");

				click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
						"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
				selectDateInitiatedBtwn(btnApplyCal);

				click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
						"Apply button");

				// Total Records Count
				click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();
				click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				TimeUtil.shortWait();

				highlightDisplayedElementsInRow();

				TimeUtil.shortWait();

				click4(Existin_Record, CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
						"Existing Record Unique CodeS");

				TimeUtil.mediumWait();

				driver.switchTo().frame(0);

				highLightElement(driver, screeName_SpecificRecord_auditTrails, "'PdF Table Registration Audit Trails' Screen",
						test);

				TimeUtil.mediumWait();

				verifyExactCaption(Value_UniqueCode, PDFTFooterUniqueCode, "Unique Code");
				TimeUtil.shortWait();
				verifyExactCaption(value_Description, PDFTFooterDescription, "Description");
				TimeUtil.shortWait();
				verifyExactCaption(value_TemplateType, "Footer", "Template Type");
				TimeUtil.shortWait();
				verifyExactCaption(value_NoOfRows, testData.get("No Of Rows"), "No Of Rows");
				TimeUtil.shortWait();
				verifyExactCaption(value_NoOfColumns, testData.get("No Of Coloumns"), "No Of Coloumns");

				TimeUtil.mediumWait();
				scrollToViewElement(label_FinalStatus);
				TimeUtil.mediumWait();
				highLightElement(driver, label_FinalStatus, label_FinalStatus.getText(), test);
				TimeUtil.shortWait();
				highLightElement(driver, lbl_Events, lbl_Events.getText(), test);
				TimeUtil.shortWait();
				highLightElement(driver, lbl_Initiated, lbl_Initiated.getText(), test);
				verifyCaptionContains(value_InitiatedBy, Constants.userNameWithEMPID, "Initiated By");

				verifyCaptionContains(value_InitiatedOn, currentDateProductAudiitTrails, "Initiated On");

				TimeUtil.shortWait();
				verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
						Constants.NoOF_APPROVALS_REQUIREDAS0);
				TimeUtil.shortWait();
				verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
						Constants.NoOF_APPROVALS_COMPLETEDAS0);

				TimeUtil.mediumWait();
				scrollToViewElement(btnClose_AuditTrails);
				TimeUtil.shortWait();
				highlightElement(driver, btnClose_AuditTrails);
				TimeUtil.shortWait();
				click4(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_AC.getValue(),
						CommonStrings.CloseButtonAuditTrails_AR.getValue(),
						CommonStrings.AuditTrailsCloseButtonString.getValue());

				switchToDefaultContent(driver);
			
	}
}


