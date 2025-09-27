package com.Automation.Pages.RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;

public class Print_Driver_320V extends ActionEngine {

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.configuration)
	WebElement configuration;

	@FindBy(xpath = LocatorsRepository.configuration_Initiate)
	WebElement configuration_Initiate;

	@FindBy(xpath = LocatorsRepository.PrintDriver_Inititate)
	WebElement PrintDriver_Menu;

	@FindBy(xpath = LocatorsRepository.configuration_AudiTrails)
	WebElement configuration_AudiTrails;

	@FindBy(xpath = LocatorsRepository.PrintDriver_AuditTrails)
	WebElement PrintDriver_AuditTrails;

	// Print Driver Registration

	@FindBy(xpath = "//section[@id='PrintDriverpassword']/header/div/div[2]")
	WebElement label_PrintDriverScreenName;

	@FindBy(xpath = "//label[text()='Driver Name']")
	WebElement label_DriverName;

	@FindBy(xpath = "//input[@id='PrintDriver_DriverName']")
	WebElement textBox_DriverName;

	@FindBy(xpath = "//button[@id='btnModal_PrintDriver']/span")
	WebElement button_AddItemDriverName;

	// ----Printer Names Screen
	@FindBy(xpath = "//span[text()='Printer Names']")
	WebElement label_PrinterNamesScreen;

	@FindBy(xpath = "//span[@id='PrintDriverbtnClientSearch']")
	WebElement icon_SearchThisPagePrinters;

	@FindBy(xpath = "//div[@id='PrintDriver_Tbl_filter']/label/input")
	WebElement textBox_SearchThisPage;

	@FindBy(xpath = "//span[@id='PrintDriver_CloseBtn']")
	WebElement button_PrinterNamesClose;

	@FindBy(xpath = "//td[@id='DriverNameTd_1']//input")
	WebElement radioBtn_selection_PrinterName;

	@FindBy(xpath = "//button[@id='PrintDriver_selectBtn']")
	WebElement button_AddPrinterName;

	@FindBy(xpath = "//button[@id='PrintDriver_cancelBtn']")
	WebElement button_CancelPrinterName;
	// --------

	@FindBy(xpath = "//label[text()='Printer Name']")
	WebElement label_PrinterName;

	@FindBy(xpath = "//input[@id='PrintDriver_DriverDesc']")
	WebElement textBox_PrinterName;

	@FindBy(xpath = "//button[@id='btnModal_PrintDriver_UserGrp']")
	WebElement button_AddItemUserGroup;

	// ----User Group List

	@FindBy(xpath = "//label[text()='User Group']")
	WebElement label_UserGroup;

	@FindBy(xpath = "//div[@id='PrintDriver_UserGrpCodeDiv']")
	WebElement value_UserGroup;

	@FindBy(xpath = "//span[text()='User Group List']")
	WebElement label_UserGroupListScreen;
	@FindBy(xpath = "//span[@id='PrintDriver_UserGrpbtnClientSearch']")
	WebElement icon_SearchThisPageUserGroups;
	@FindBy(xpath = "//div[@id='PrintDriver_UserGrpUserDetListTab_filter']/label/input")
	WebElement textBox_SearchThisPageUserGroups;
	@FindBy(xpath = "//span[@id='PrintDriver_UserGrpbtnAdvSearch']")
	WebElement icon_AdvancedSearchUserGroups;
	@FindBy(xpath = "//span[@id='PrintDriver_UserGrp_CloseBtn']")
	WebElement button_CloseUserGroupListScreen;
	@FindBy(xpath = "//select[@id='PrintDriver_UserGrp_selectDdl']/parent::div/label")
	WebElement label_SearchBy;
	@FindBy(xpath = "//span[@id='select2-PrintDriver_UserGrp_selectDdl-container']")
	WebElement dropdown_SearchBy_userGroup;
	@FindBy(xpath = "//ul[@id='select2-PrintDriver_UserGrp_selectDdl-results']/li[1]")
	WebElement searchFilter_UniqueCode;
	@FindBy(xpath = "//ul[@id='select2-PrintDriver_UserGrp_selectDdl-results']/li[2]")
	WebElement searchFilter_Name;

	@FindBy(xpath = "//input[@id='PrintDriver_UserGrp_FindTxt']/preceding-sibling::label")
	WebElement label_FindTextBoxUserGroup;

	@FindBy(xpath = "//input[@id='PrintDriver_UserGrp_FindTxt']")
	WebElement textBox_FindUserGroup;

	@FindBy(xpath = "//a[@id='UserGrpDetBtn_0 callmodal']")
	WebElement searchResult_userGroup;

	@FindBy(xpath = "//a[@id='UserGrpDetBtn_0 callmodal']/preceding-sibling::input")
	WebElement radioButton_SelectUserGroup;

	@FindBy(xpath = "//input[@id='PrintDriver_UserGrp_RecordLimit']/preceding-sibling::label")
	WebElement label_recordsLimit_userGroup;

	@FindBy(xpath = "//input[@id='PrintDriver_UserGrp_RecordLimit']")
	WebElement textbox_recordsLimit_userGroup;

	@FindBy(xpath = "//span[text()='User List']")
	WebElement label_userList;

	@FindBy(xpath = "//span[@id='UserGroupDetCloseBtn']")
	WebElement buttonCloseUserList;

	@FindBy(xpath = "//input[@id='PrintDriver_UserGrp_DisplayBtn']")
	WebElement button_ApplyUserGroup;

	@FindBy(xpath = "//table[@id='PrintDriver_UserGrpUserDetListTab']/child::tbody/tr/td/input")
	WebElement button_RadioBtnUserGroup;

	@FindBy(xpath = "//button[@id='PrintDriver_UserGrp_selectBtn']")
	WebElement button_AddUserGroup;
	@FindBy(xpath = "//button[@id='PrintDriver_UserGrp_cancelBtn']")
	WebElement button_CancelUserGroup;

	// ----
	@FindBy(xpath = "//button[@id='btnModal_PrintDriver_PrintType']")
	WebElement button_AddItemPrintType;

	// --Print Types Screen

	@FindBy(xpath = "//span[@id='pageTitle'][text()='Print Types']")
	WebElement label_PrintTypesScreenName;

	@FindBy(xpath = "//span[@id='PrintDriver_PrintTypebtnClientSearch']")
	WebElement icon_SearchThisPagePrintTypes;

	@FindBy(xpath = "//div[@id='PrintDriver_PrintTypequick-search-div']/div/label/input")
	WebElement textBox_SearchThisPagePrintTypes;

	@FindBy(xpath = "//span[@id='PrintDriver_PrintTypebtnAdvSearch']")
	WebElement icon_AdvancedSearchPrintTypes;

	@FindBy(xpath = "//span[@id='PrintDriver_PrintType_CloseBtn']")
	WebElement button_ClosePrintTypes;

	@FindBy(xpath = "//div[@id='PrintDriver_PrintType_filterpanel']/div/div")
	WebElement label_SearchByPrintTypes;

	// select[@id='PrintDriver_PrintType_selectDdl']/parent::div/label

	@FindBy(xpath = "//span[@id='select2-PrintDriver_PrintType_selectDdl-container']")
	WebElement dropdown_SearchByPrintTypes;

	@FindBy(xpath = "//li[contains(@id,'select2-PrintDriver_PrintType_selectDdl')]")
	WebElement searchFilter_SearchByPrintTypes;

	@FindBy(xpath = "//label[@id='PrintTypeLbl_PrintDriver_PrintType']")
	WebElement label_NewPrintType;

	@FindBy(xpath = "//input[@id='PrintDriver_PrintType_NewPrintType']")
	WebElement textBox_NewPrintType;

	@FindBy(xpath = "//input[@id='PrintDriver_PrintType_FindTxt']/preceding-sibling::label")
	WebElement label_FindPrintType;

	@FindBy(xpath = "//input[@id='PrintDriver_PrintType_FindTxt']")
	WebElement textBox_FindPrintType;

	@FindBy(xpath = "//input[@id='PrintDriver_PrintType_RecordLimit']/preceding-sibling::label")
	WebElement label_RecordsLimitPrintType;

	@FindBy(xpath = "//input[@id='PrintDriver_PrintType_RecordLimit']")
	WebElement textBox_RecordsLimitPrintType;

	@FindBy(xpath = "//input[@id='PrintDriver_PrintType_DisplayBtn']")
	WebElement button_ApplyPrintTypes;

	@FindBy(xpath = "//th[text()=' Selected Items']")
	WebElement label_SelectedItemsPrintTypes;

	@FindBy(xpath = "//tbody[@id='PrintDriver_PrintType_tblSelectedItems']")
	WebElement label_SelectedPrintTypesValues;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/tr[1]")
	WebElement SelectPrintType;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/tr[1]/td/button")
	WebElement SelectPrintTypesAddButton;

	@FindBy(xpath = "//button[@id='PrintDriver_PrintType_selectBtn']")
	WebElement button_AddSelectedPrintTypes;

	@FindBy(xpath = "//button[@id='PrintDriver_PrintType_cancelBtn']")
	WebElement button_CancelSelectedPrintTypes;

	@FindBy(xpath = "//label[text()='Print Type']")
	WebElement label_PrintType;

	@FindBy(xpath = "//label[text()='Print Type']")
	WebElement value_PrintTypes;

	// ---------

	@FindBy(xpath = "//div[@id='PrintDriver_PrintTypeCodeDiv']")
	WebElement value_selectedPrintTypes;

	@FindBy(xpath = "//label[text()='Scaling Height']")
	WebElement label_ScalingHeight;

	@FindBy(xpath = "//label[text()='Scaling Height']/following-sibling::input")
	WebElement value_ScalingHeight;

	@FindBy(xpath = "//label[text()='Scaling Width']")
	WebElement label_ScalingWidth;

	@FindBy(xpath = "//label[text()='Scaling Width']/following-sibling::input")
	WebElement value_ScalingWidth;

	@FindBy(xpath = "//label[text()='Scaling Width']/following-sibling::input")
	WebElement label_TrailPrintTaken;

	@FindBy(xpath = "//label[@id='TrailPrintTakenLbl']")
	WebElement value_TrailPrintTaken;

	@FindBy(xpath = "//input[@id='TrailPrintBtn']")
	WebElement button_TrailPrint;

	@FindBy(xpath = "//input[@id='TrailPrintBtn']/preceding-sibling::button[1]")
	WebElement button_ViewExisting;

	@FindBy(xpath = "//input[@id='TrailPrintBtn']/preceding-sibling::button[2]")
	WebElement button_Submit;

//------Print Driver	
	@FindBy(xpath = "//span[text()='Print Driver']")
	WebElement label_PrintDriverExistingScreenName;

	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
	WebElement dropDown_searchBy;

	// Top 250 search filter
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropDown_Top_250records;

	// Driver Name search filter
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement dropDown_searchBy_DriverName;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textBox_DriverNameSearch;

	// Printer Name
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement dropDown_searchBy_PrinterName;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement textBox_PrinterNameSearch;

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

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr")
	WebElement existing_Driver;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement button_Apply;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement button_close_viewExistingScreen;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr")
	WebElement Existing_PrintDriverValue;

	// Print Driver-Particulars Screen

	@FindBy(xpath = "//span[text()='Particulars ']/parent::div")
	WebElement label_PrintDriverParticularsScreen;

	@FindBy(xpath = "//div[@id='PDCompareAuditVrnRgnDiv']")
	WebElement label_PrintDriverRevsionNo_Registration;

	@FindBy(xpath = "//span[text()='Particulars ']/parent::div/following-sibling::div")
	WebElement button_PrintDriverPartivularScreenClose;

	@FindBy(xpath = "//h1[@id='cfnMsg_Message']/parent::div/span")
	WebElement label_confirmMessage;

	@FindBy(xpath = "//a[@id='cfnMsg_Back']")
	WebElement button_BackConfirmMessage;
//----------------View Existing

	@FindBy(xpath = "//*[@id=\"ExistingListModal\"]/div/div/div/iframe")
	WebElement iframe_ViewExisting;

	@FindBy(xpath = "//div[@id='quickSearch']/parent::div/following-sibling::span[text()='Print Driver']")
	WebElement label_printdriverScreenName_ViewExisting;

	@FindBy(xpath = "//span[@id='btnClientSearch']/i")
	WebElement searchThisPage;
	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
	WebElement searchThisPageTextBox;

	@FindBy(xpath = "//span[@id='btnAdvSearch']/i")
	WebElement advancedSearchIcon;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/i")
	WebElement totalRecordsCount;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement totalRecordsCountClose;

//	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
//	WebElement searchThisPageTextBox_viewExisting;

	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
	WebElement dropDown_searchBy_Audittrails;
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblDocRecordPerPage;
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblDocPageNumBoxtxt;

	@FindBy(xpath = "//td[@class='recPerPage']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage;

	@FindBy(xpath = "//label[text()='Page No.']/following::input[@id='PageNo']")
	WebElement inputTxtPageNumBox;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr")
	WebElement label_Existing_Driver;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr/td[1]")
	WebElement Existing_Driver;

	@FindBy(xpath = "//h1[@id='cfnMsg_Message']/parent::div/span")
	WebElement label_confirmation_Message;

	@FindBy(xpath = "//h1[@id='cfnMsg_Message']/parent::div/following-sibling::a")
	WebElement button_Done;// Done or Back

	// Print Driver Existing

	@FindBy(xpath = "//span[@id='MainTitle'][text()='Print Driver ']")
	WebElement label1_PrintDriverParticulars;

	@FindBy(xpath = "//span[@id='MainTitle'][text()='Print Driver ']/following-sibling::span")
	WebElement label2_PrintDriverParticulars;

	@FindBy(xpath = "//div[@id='PDCompareAuditVrnRgnDiv']/div/span[1]")
	WebElement label_RevisionNo;

	@FindBy(xpath = "//div[@id='PDCompareAuditVrnRgnDiv']/div/span[2]")
	WebElement label_Transaction;

	@FindBy(xpath = "//div[@id='PDCompareAuditStgFrmDiv']/span")
	WebElement value_DriverName;

	@FindBy(xpath = "//div[@id='PDCompareAuditStgDescFrmDiv']/span")
	WebElement value_PrinterName;

	@FindBy(xpath = "//div[@id='PDCompareAuditStgUsrGrpFrmDiv']/span")
	WebElement value_UserGroup1;

	@FindBy(xpath = "//div[@id='PDCompareAuditStgPrtTypCodFrmDiv']/span")
	WebElement value_PrintType1;

	@FindBy(xpath = "//div[@id='PDCompareAuditStgSclHghtConItmDiv']/div/span")
	WebElement value_ScalingHeight1;

	@FindBy(xpath = "//div[@id='PDCompareAuditStgSclWdthConStkDiv']/div/span")
	WebElement value_ScalingWidth1;

	@FindBy(xpath = "//div[@id='PDCompareAuditStgTrlPrtTknConItmStkDiv']/div/span")
	WebElement value_PrintTaken1;

	@FindBy(xpath = "//span[@id='MainTitle'][text()='Print Driver ']/parent::div/following-sibling::div")
	WebElement button_CloseParticularsScreen;

	// -------------------------------------
//	
//	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
//	WebElement dropDown_searchBy_DriverName;
//	
	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textBox_searchBy_DriverName;

	// Title
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement dropDown_searchBy_Title;
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement textBox_searchBy_Title;

	// ------Audit Trails-------------

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement label_PrintDriverAuditTrailsScreen;

	@FindBy(xpath = "//input[@id='revCount']/preceding-sibling::div[1]")
	WebElement auditTrailsLatest_ModificationTab;

	@FindBy(xpath = "//*[@id=\"AuditDetailsModal\"]/div/div/div/iframe")
	WebElement iframe2;

	@FindBy(xpath = "//button[@id='AuditEventModal_View']")
	WebElement button_Proceed;

	@FindBy(xpath = "//h6[@id='status_heading']")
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

	public void printdriver_registation320V(HashMap<String, String> testData) {

		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"docsIQ Icon");

		click4(configuration, CommonStrings.configurationMenu_AC.getValue(),
				CommonStrings.configurationMenu_AR.getValue(), "Configuration Menu");

		click4(configuration_Initiate, CommonStrings.Configuration_InitiateMenu_AC.getValue(),
				CommonStrings.Configuration_InitiateMenu_AR.getValue(), "Initiate menu");

		click4(PrintDriver_Menu, CommonStrings.PrintDriverInitiate_AC.getValue(),
				CommonStrings.PrintDriverInitiate_AR.getValue(), "Print Driver Initiate");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		highlightElement2(label_PrintDriverScreenName);
		TimeUtil.shortWait();
		highlightElement2(label_DriverName);
		highlightElement2(textBox_DriverName);
		click4(button_AddItemDriverName,
				"<div><b>*</b> 'Printer Names' screen should be displayed.</div><div><b>*</b>Available printer names should be displayed.",
				"<div><b>*</b> 'Printer Names' screen is displayed.</div><div><b>*</b>Available printer names are displayed.",
				"Driver Name 'AddItem' button");
		TimeUtil.shortWait();
		highlightElement2(label_PrintTypesScreenName);
		TimeUtil.shortWait();
		click4(icon_SearchThisPagePrinters, CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "'Search This Page' icon");
		highlightElement2(textBox_SearchThisPage);
		TimeUtil.shortWait();
		// div[@id='PrintDriver_Tbl_filter']
		sendKeys2(textBox_SearchThisPage,
				"<div><b>*</b> Enter valid 'Printer Name' in 'Search This Page' text box.</div>",
				testData.get("printerName"),
				"<div><b>*</b> Respective 'Printer' should be displayed based on search criteria.</div>",
				"<div><b>*</b> Respective 'Printer' is displayed based on search criteria.</div>");
		TimeUtil.shortWait();
		highlightElement2(radioBtn_selection_PrinterName);
		click4(radioBtn_selection_PrinterName,
				"<div><b>*</b> Respective 'Printer' should be selected.</div><div><b>*</b> 'Add' button should be enabled.",
				"<div><b>*</b> Respective 'Printer' is selected.</div><div><b>*</b> 'Add' button is enabled.",
				"Printer radio button");

		// highlightElement2(button_CancelPrinterName);
		highlightElement2(button_AddPrinterName);

		click4(button_AddPrinterName,
				"<div><b>*</b> Screen should be navigateds to 'Print Driver Registration Inititaion' screen. </div><div><b>*</b>'Driver Name' should be displayed in 'Driver Name'text box.</div><div><b>*</b>'Printer Driver' name should be displayed in 'Printer Name' text box.</div>",
				"<div><b>*</b> Screen is navigated to 'Print Driver Registration Inititaion' screen. </div><div><b>*</b>'Driver Name' is displayed in 'Driver Name'text box.</div><div><b>*</b>'Printer Driver' name should be displayed in 'Printer Name' text box.</div>",
				"Add button");
		TimeUtil.shortWait();
		highlightElement2(label_DriverName);
		highlightElement2(textBox_DriverName);
		TimeUtil.shortWait();
		highlightElement2(label_PrinterName);
		highlightElement2(textBox_PrinterName);
		TimeUtil.shortWait();
		highlightElement2(label_UserGroup);
		click4(button_AddItemUserGroup,
				"<div><b>*</b> 'User Group List' screen should be displayed.</div><div><b>*</b>Available 'User Groups' should be displayed.</div>",
				"<div><b>*</b> 'User Group List' screen should be displayed.</div><div><b>*</b>Available 'User Groups' should be displayed.</div>",
				"User Group Add Item");
		TimeUtil.shortWait();
		highlightElement2(label_UserGroupListScreen);
		TimeUtil.shortWait();
		highlightElement2(icon_SearchThisPageUserGroups);
		TimeUtil.shortWait();
		highlightElement2(icon_AdvancedSearchUserGroups);
		TimeUtil.shortWait();
		highlightElement2(button_CloseUserGroupListScreen);

		click4(icon_SearchThisPageUserGroups, CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page");

		highlightElement2(textBox_SearchThisPageUserGroups);

		sendKeys2(textBox_SearchThisPageUserGroups,
				"<div><b>*</b> Enter valid 'User Group Name' in 'Search This Page' text box.</div>",
				testData.get("userGroupName"),
				"<div><b>*</b> Respective 'User Group' should be displayed based on search criteria.</div>",
				"<div><b>*</b> Respective 'User Group' is displayed based on search criteria.</div>");

		TimeUtil.shortWait();
		textBox_SearchThisPageUserGroups.clear();
		TimeUtil.shortWait();
		click4(icon_SearchThisPageUserGroups, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIconClose_AR.getValue(), "Search This Page");
//
//		highlightElement2(icon_AdvancedSearchUserGroups);

//		click4(icon_AdvancedSearchUserGroups, CommonStrings.AdvanceSearch_AC.getValue(),
//				CommonStrings.AdvanceSearch_AC.getValue(), "Advanced Search icon");
//		TimeUtil.shortWait();
//		click4(icon_AdvancedSearchUserGroups, CommonStrings.AdvanceSearch_3AC.getValue(),
//				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search icon");
		TimeUtil.shortWait();
		highlightElement2(label_SearchBy);

		highlightElement2(dropdown_SearchBy_userGroup);

		highlightElement2(label_FindTextBoxUserGroup);

		highlightElement2(textBox_FindUserGroup);

		highlightElement2(label_recordsLimit_userGroup);

		highlightElement2(textbox_recordsLimit_userGroup);

		highlightElement2(button_ApplyUserGroup);

		// Name
		TimeUtil.shortWait();
		click4(dropdown_SearchBy_userGroup,
				"<div><b>*</b> 'Unique Code' and 'Name' search options should be available in the dropdown list.</div>",
				"<div><b>*</b> 'Unique Code' and 'Name' search options are available in the dropdown list.</div>",
				"Search By dropdown");
		TimeUtil.shortWait();

		highlightElement2(searchFilter_UniqueCode);
		highlightElement2(searchFilter_Name);

		click4(searchFilter_Name,
				"<div><b>*</b> 'Unique Code' search option should be selected in the 'Search By'.</div>",
				"<div><b>*</b> 'Unique Code' search option is selected in the 'Search By'.</div>",
				"Search By dropdown");
		TimeUtil.shortWait();
		sendKeys2(textBox_FindUserGroup, "<div><b>*</b> Enter valid 'User Group Unique Code' in 'Find' text box.</div>",
				testData.get("userGroupName"),
				"<div><b>*</b> Respective 'User Group Unique Code' should be displayed in 'Find' textbox.</div>",
				"<div><b>*</b> Respective 'User Group Unique Code' is displayed in 'Find' textbox..</div");
		TimeUtil.shortWait();
		click4(button_ApplyUserGroup,
				"<div><b>*</b> Respective 'User Group' should be displayed based on search criteria.</div>",
				"<div><b>*</b> Respective 'User Group' is displayed based on search criteria.</div>", "Apply button");
		TimeUtil.shortWait();
		highlightElement2(searchResult_userGroup);

		TimeUtil.shortWait();
		// Unique Code
		click4(dropdown_SearchBy_userGroup,
				"<div><b>*</b> 'Unique Code' and 'Name' search options should be available in the dropdown list.</div>",
				"<div><b>*</b> 'Unique Code' and 'Name' search options are available in the dropdown list.</div>",
				"Search By dropdown");

		click4(searchFilter_UniqueCode,
				"<div><b>*</b> 'Unique Code' search option should be selected in the 'Search By'.</div>",
				"<div><b>*</b> 'Unique Code' search option is selected in the 'Search By'.</div>",
				"Search By dropdown");

		sendKeys2(textBox_FindUserGroup, "<div><b>*</b> Enter valid 'User Group Unique Code' in 'Find' text box.</div>",
				testData.get("userGroupUniqueCode"),
				"<div><b>*</b> Respective 'User Group Unique Code' should be displayed in 'Find' textbox.</div>",
				"<div><b>*</b> Respective 'User Group Unique Code' is displayed in 'Find' textbox..</div");

		click4(button_ApplyUserGroup,
				"<div><b>*</b> Respective 'User Group' should be displayed based on search criteria.</div>",
				"<div><b>*</b> Respective 'User Group' is displayed based on search criteria.</div>", "Apply button");

		click4(searchResult_userGroup, "<div><b>*</b> Respective 'User Group' radio button should be selected.</div>",
				"<div><b>*</b> Respective 'User Group' radio button is selected.</div>", "User Group");

		click4(label_userList, "<div><b>*</b> Respective 'User Group' radio button should be selected.</div>",
				"<div><b>*</b> Respective 'User Group' radio button is selected.</div>", "User Group");

		highlightElement2(label_userList);

		click4(buttonCloseUserList, "<div><b>*</b>Screen should be Navigated to 'User Group List' screen.</div>",
				"<div><b>*</b>Screen Navigates to 'User Group List' screen.</div>", "Close button");
		TimeUtil.shortWait();

		click4(button_RadioBtnUserGroup, "<div><b>*</b>Respective 'User Group' Should be selected.</div>",
				"<div><b>*</b>Respective 'User Group' is selected..</div>", "Radion button");

		TimeUtil.shortWait();
		click4(button_AddUserGroup,
				"<div><b>*</b>Screen should be Navigated to 'Print Driver Registration Inititaion' screen.</div><div><b>*</b> Respective 'User Group' should be selected in 'User Group' field.</div>",
				"<div><b>*</b>Screen Navigates to 'Print Driver Registration Inititaion' screen.</div><div><b>*</b> Respective 'User Group' is selected in 'User Group' field.</div>",
				"User Group");
		highlightElement2(label_UserGroup);
		highlightElement2(value_UserGroup);
		// Print Types

		click4(button_AddItemPrintType,
				"<div><b>*</b> 'Print Types' screen should be displayed.</div><div><b>*</b> Available 'Print Types' should be displayed.</div>",
				"<div><b>*</b> 'Print Types' screen should be displayed.</div><div><b>*</b> Available 'Print Types' should be displayed.</div>",
				"Print Type Add Item");
		// -----
		highlightElement2(label_PrintTypesScreenName);
		highlightElement2(icon_SearchThisPagePrintTypes);
		highlightElement2(icon_AdvancedSearchPrintTypes);
		highlightElement2(button_ClosePrintTypes);

		click4(icon_SearchThisPagePrintTypes, CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page");

		highlightElement2(textBox_SearchThisPagePrintTypes);
		sendKeys2(textBox_SearchThisPagePrintTypes,
				"<div><b>*</b> Enter valid 'Print Type' in 'Search This Page' text box.</div>",
				testData.get("printType"),
				"<div><b>*</b> Respective 'Print Type' should be displayed based on search criteria.</div>",
				"<div><b>*</b> Respective 'Print Type' is displayed based on search criteria.</div>");

		TimeUtil.shortWait();
		textBox_SearchThisPagePrintTypes.clear();
//		click4(button_ApplyUserGroup,
//				"<div><b>*</b> Respective 'User Group' should be displayed based on search criteria.</div>",
//				"<div><b>*</b> Respective 'User Group' is displayed based on search criteria.</div>", "Apply button");

		// highlightElement2(radioButton_SelectUserGroup);

		click4(icon_SearchThisPagePrintTypes, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIconClose_AR.getValue(), "Search This Page");

		highlightElement2(icon_AdvancedSearchPrintTypes);
		TimeUtil.shortWait();
//		click4(icon_AdvancedSearchPrintTypes, CommonStrings.AdvanceSearch_AC.getValue(),
//				CommonStrings.AdvanceSearch_AC.getValue(), "Advanced Search icon");
//		TimeUtil.shortWait();
//		click4(icon_AdvancedSearchPrintTypes, CommonStrings.AdvanceSearch_3AC.getValue(),
//				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search icon");
//		TimeUtil.shortWait();
//		
		// highlightElement2(label_UserGroupListScreen);

		highlightElement2(label_SearchByPrintTypes);

		highlightElement2(dropdown_SearchByPrintTypes);

		highlightElement2(label_FindPrintType);

		highlightElement2(textBox_FindPrintType);

		highlightElement2(label_RecordsLimitPrintType);

		highlightElement2(textBox_RecordsLimitPrintType);

		highlightElement2(button_ApplyPrintTypes);
//Print Type
		click4(dropdown_SearchByPrintTypes,
				"<div><b>*</b> 'Print Type' search option should be available in the dropdown list.</div>",
				"<div><b>*</b> 'Print Type' search optionsearch option is available in the dropdown list.</div>",
				"Search By dropdown");

		highlightElement2(searchFilter_SearchByPrintTypes);

		click4(searchFilter_SearchByPrintTypes,
				"<div><b>*</b> 'Print Type' search option should be selected in the 'Search By'.</div>",
				"<div><b>*</b> 'Print Type' search option is selected in the 'Search By'.</div>",
				"Print Type dropdown search filter");

		TimeUtil.shortWait();

		sendKeys2(textBox_FindPrintType, "<div><b>*</b> Enter valid 'Print Type' in 'Find' text box.</div>",
				testData.get("printType"),
				"<div><b>*</b> Respective 'Print Type' should be displayed in 'Find' textbox.</div>",
				"<div><b>*</b> Respective 'Print Type' is displayed in 'Find' textbox..</div");

		click4(button_ApplyPrintTypes,
				"<div><b>*</b> Respective 'Print Type' should be displayed based on search criteria.</div>",
				"<div><b>*</b> Respective 'Print Type' is displayed based on search criteria.</div>", "Apply button");

		highlightElement2(SelectPrintType);
		highlightElement2(SelectPrintTypesAddButton);

		TimeUtil.shortWait();
		// Unique Code

		click4(SelectPrintTypesAddButton, "<div><b>*</b> Respective 'Print Type' button should be added.</div>",
				"<div><b>*</b> Respective 'Print Type' button is added.</div>", "User Group");
		// highlightElement2(button_CancelSelectedPrintTypes);
		highlightElement2(button_AddSelectedPrintTypes);
		click4(button_AddSelectedPrintTypes,
				"<div><b>*</b>Screen should be Navigated to 'Print Driver Registration Inititaion' screen.</div><div><b>*</b> Respective 'User Group' should be selected in 'User Group' field.</div>",
				"<div><b>*</b>Screen Navigates to 'Print Driver Registration Inititaion' screen.</div><div><b>*</b> Respective 'User Group' is selected in 'User Group' field.</div>",
				"User Group");

		highlightElement2(label_PrintType);
		highlightElement2(value_PrintTypes);

		highlightElement2(label_ScalingHeight);
		highlightElement2(value_ScalingHeight);

		highlightElement2(label_ScalingWidth);
		highlightElement2(value_ScalingWidth);

		highlightElement2(label_TrailPrintTaken);
		highlightElement2(value_TrailPrintTaken);

		highlightElement2(button_TrailPrint);

		highlightElement2(button_ViewExisting);

		click4(button_ViewExisting, "<div><b>*</b>Screen should be Navigated to 'Print Driver' screen.</div>",
				"<div><b>*</b>Screen Navigates to 'Print Driver' screen.</div>", "View Existing button");
		TimeUtil.shortWait();
		// --------------

		// driver.switchTo().frame(6);
		// switchToDefaultContent(driver);
		driver.switchTo().frame(iframe_ViewExisting);
		highlightElement2(label_printdriverScreenName_ViewExisting);
		highlightElement2(searchThisPage);
		highlightElement2(advancedSearchIcon);
		highlightElement2(totalRecordsCount);
		highlightElement2(lblDocRecordPerPage);
		highlightElement2(inputTxtRecordPerPage);
		highlightElement2(lblDocPageNumBoxtxt);
		highlightElement2(inputTxtPageNumBox);

		// Search This page
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIcon_AR.getValue(), CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendKeys(searchThisPageTextBox, CommonStrings.ClientSearchIcon_DSC.getValue(), testData.get("printerName"),
				CommonStrings.ClientSearchInputField_AC.getValue(), CommonStrings.ClientSearchInputField_AR.getValue(),
				"Search This Page textbox");
		TimeUtil.shortWait();
		highLightElement(driver, Existing_Driver, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		searchThisPageTextBox.clear();
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIconClose_AR.getValue(), "Search This Page Icon");

		// Advanced Search Top 250

		click4(dropDown_searchBy, CommonStrings.searchByDropdown_AC.getValue(),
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

		click4(dropDown_searchBy, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_DriverName,
				"<div><b>*</b> 'Driver Name' should be selected in 'Search filter dropdown'.</div>",
				"<div><b>*</b> 'Driver Name' is selected in 'Search filter dropdown'.</div>",
				"Driver Name search filter");

		sendKeys(textBox_searchBy_DriverName, "Search with valid 'Driver Name'", testData.get("driverName"),
				"Entered value should displayed in ' text box'", "Find text box", "Driver Name text box'");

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

		click4(dropDown_searchBy_PrinterName,
				"<div><b>*</b> 'Printer Name' should be selected in 'Search filter dropdown'.</div>",
				"<div><b>*</b> 'Printer Name' is selected in 'Search filter dropdown'.</div>",
				"Printer Name search filter");

		sendKeys(textBox_PrinterNameSearch, "Search with valid 'Printer Name' ", testData.get("printerName"),
				"Entered value should displayed in 'Printer Name text box'", "Printer Name text box",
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

		click4(dropDown_searchBy, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_DriverName,
				"<div><b>*</b> 'Driver Name' should be selected in 'Search filter dropdown'.</div>",
				"<div><b>*</b> 'Driver Name' is selected in 'Search filter dropdown'.</div>",
				"Driver Name search filter");

		sendKeys(textBox_searchBy_DriverName, "Search with valid 'Driver Name'", testData.get("driverName"),
				"Entered value should displayed in ' text box'", "Find text box", "Driver Name text box'");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		highlightElement2(label_Existing_Driver);
		TimeUtil.shortWait();

		click4(Existing_Driver, "<div><b>*</b> 'Print Driver- Particulars' screen should be displayed .</div>",
				"<div><b>*</b> 'Print Driver- Particulars' screen is displayed .</div>", "Existing Print Driver");

		highlightElement2(label1_PrintDriverParticulars);
		highlightElement2(label2_PrintDriverParticulars);
		highlightElement2(label_RevisionNo);
		highlightElement2(label_Transaction);
		highlightElement2(value_DriverName);
		highlightElement2(value_PrinterName);
		highlightElement2(value_UserGroup1);
		highlightElement2(value_PrintType1);
		highlightElement2(value_ScalingHeight1);
		highlightElement2(value_ScalingWidth1);
		highlightElement2(value_PrintTaken1);
//		click4(button_CloseParticularsScreen,
//				"<div><b>*</b> Screen should be navigated to 'Print Driver' screen.</div>",
//				"<div><b>*</b> Scree is navigated to 'Print Driver' screen.</div>", "Existing Print Driver");
		TimeUtil.shortWait();
		click4(button_CloseParticularsScreen,
				"<div><b>*</b> Screen should be navigated to 'Print Driver Registration Inititaion' screen.</div>",
				"<div><b>*</b> Scree is navigated to 'Print Driver Registration Inititaion' screen.</div>",
				"Existing Print Driver");

		switchToDefaultContent(driver);

		switchToBodyFrame(driver);

		click4(button_Submit, "<div><b>*</b> e-sign window screen should be displayed.</div>",
				"<div><b>*</b>  e-sign window screen is displayed.</div>", "Submit button");

		Esign(ConfigsReader.getPropValue("PasswordMDM1"));

		saveUniqueCode(driver, label_confirmation_Message);

		click4(button_Done, "<div><b>*</b> Home screen should be displayed.</div>",
				"<div><b>*</b> Home screen is displayed..</div>", "Done button");

		switchToDefaultContent(driver);

	}

	public void printDriver_AuditTrails(HashMap<String, String> testData) {

		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"docsIQ Icon");

		click4(configuration, CommonStrings.configurationMenu_AC.getValue(),
				CommonStrings.configurationMenu_AR.getValue(), "Configuration Menu");

		click4(configuration_AudiTrails, CommonStrings.Configuration_AuditTrails_AC.getValue(),
				CommonStrings.Configuration_AuditTrails_AR.getValue(),
				CommonStrings.Configuration_AuditTrails_DSC.getValue());

		scrollToViewElement(PrintDriver_AuditTrails);
		click4(PrintDriver_AuditTrails, "<div><b>*</b> 'Print Driver- Audit Trails' screen should be displayed.</div>",
				"<div><b>*</b> 'Print Driver- Audit Trails' screen is displayed.</div>", "Print Driver Audit Trails");

		// -----------------
		switchToBodyFrame(driver);
		highlightElement2(label_PrintDriverAuditTrailsScreen);
		highlightElement2(searchThisPage);
		highlightElement2(advancedSearchIcon);
		highlightElement2(totalRecordsCount);
		highlightElement2(lblDocRecordPerPage);
		highlightElement2(inputTxtRecordPerPage);
		highlightElement2(lblDocPageNumBoxtxt);
		highlightElement2(inputTxtPageNumBox);

		// Search This page
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIcon_AR.getValue(), CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendKeys(searchThisPageTextBox, CommonStrings.ClientSearchIcon_DSC.getValue(), testData.get("printerName"),
				CommonStrings.ClientSearchInputField_AC.getValue(), CommonStrings.ClientSearchInputField_AR.getValue(),
				"Search This Page textbox");
		TimeUtil.shortWait();
		highLightElement(driver, Existing_Driver, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		searchThisPageTextBox.clear();
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIconClose_AR.getValue(), "Search This Page Icon");

		// Advanced Search Top 250

		click4(dropDown_searchBy, CommonStrings.searchByDropdown_AC.getValue(),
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

		click4(dropDown_searchBy, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_DriverName,
				"<div><b>*</b> 'Driver Name' should be selected in 'Search filter dropdown'.</div>",
				"<div><b>*</b> 'Driver Name' is selected in 'Search filter dropdown'.</div>",
				"Driver Name search filter");

		sendKeys(textBox_searchBy_DriverName, "Search with valid 'Driver Name'", testData.get("driverName"),
				"Entered value should displayed in ' text box'", "Find text box", "Driver Name text box'");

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

		click4(dropDown_searchBy_PrinterName,
				"<div><b>*</b> 'Printer Name' should be selected in 'Search filter dropdown'.</div>",
				"<div><b>*</b> 'Printer Name' is selected in 'Search filter dropdown'.</div>",
				"Printer Name search filter");

		sendKeys(textBox_PrinterNameSearch, "Search with valid 'Printer Name' ", testData.get("printerName"),
				"Entered value should displayed in 'Printer Name text box'", "Printer Name text box",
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

		click4(dropDown_searchBy, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_DriverName,
				"<div><b>*</b> 'Driver Name' should be selected in 'Search filter dropdown'.</div>",
				"<div><b>*</b> 'Driver Name' is selected in 'Search filter dropdown'.</div>",
				"Driver Name search filter");

		sendKeys(textBox_searchBy_DriverName, "Search with valid 'Driver Name'", testData.get("driverName"),
				"Entered value should displayed in ' text box'", "Find text box", "Driver Name text box'");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		highlightElement2(label_Existing_Driver);
		TimeUtil.shortWait();

		click4(Existing_Driver,
				"<div><b>*</b> 'Print Driver-Audit trails screen should be displayed.' screen should be displayed .</div>",
				"<div><b>*</b> 'Print Driver- Audit Trails' screen is displayed .</div>", "Existing Print Driver");

		driver.switchTo().frame(iframe2);

		if (auditTrailsLatest_ModificationTab.isDisplayed()) {

			scrollToViewElement(auditTrailsLatest_ModificationTab);
			TimeUtil.shortWait();
			highlightElement2(auditTrailsLatest_ModificationTab);

			click4(auditTrailsLatest_ModificationTab, "<div><b>*</b> 'Proceed' button should be enabled.</div>",
					"<div><b>*</b> 'Proceed' button is enabled.</div>", "Existing Print Driver");

			click4(button_Proceed,
					"<div><b>*</b> 'Print Driver-Audit trails screen should be displayed.' screen should be displayed .</div>",
					"<div><b>*</b> 'Print Driver- Audit Trails' screen is displayed .</div>", "Existing Print Driver");
		}

		highlightElement2(label1_PrintDriverParticulars);
		highlightElement2(label2_PrintDriverParticulars);
		highlightElement2(label_RevisionNo);
		highlightElement2(label_Transaction);

		verifyExactCaption(value_DriverName, testData.get("driverName"), "Driver Name");

		verifyExactCaption(value_PrinterName, testData.get("printerName"), "Printer Name");

		verifyExactCaption(value_UserGroup1, testData.get("userGroupUniqueCode"), "User Group");

		verifyExactCaption(value_PrintType1, testData.get("printType"), "Print Type");

		verifyExactCaption(value_ScalingHeight1, testData.get("ScalingHeight"), "Scaling Height");
		verifyExactCaption(value_ScalingWidth1, testData.get("ScalingWidth"), "Scaling Width");

		verifyExactCaption(value_PrintTaken1, testData.get("TrailPrintTaken"), "Trail Print Taken");

//		click4(button_CloseParticularsScreen,
//				"<div><b>*</b> Screen should be navigated to 'Print Driver' screen.</div>",
//				"<div><b>*</b> Scree is navigated to 'Print Driver' screen.</div>", "Existing Print Driver");
	
		TimeUtil.mediumWait();
		scrollToViewElement(label_FinalStatus);
		TimeUtil.mediumWait();
		highLightElement(driver, label_FinalStatus, label_FinalStatus.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events, lbl_Events.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Initiated, lbl_Initiated.getText(), test);
		verifyCaptionContains(value_InitiatedBy, Constants.userNameWithEMPID2, "Initiated By");

		verifyCaptionContains(value_InitiatedOn, currentDateProductAudiitTrails, "Initiated On");

		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		click4(button_CloseParticularsScreen,
				"<div><b>*</b> Screen should be navigated to 'Print Driver Registration Inititaion' screen.</div>",
				"<div><b>*</b> Scree is navigated to 'Print Driver Registration Inititaion' screen.</div>",
				"Existing Print Driver");

		// ----------
	}

}
