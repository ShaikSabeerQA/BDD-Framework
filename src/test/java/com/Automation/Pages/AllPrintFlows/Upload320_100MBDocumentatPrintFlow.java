package com.Automation.Pages.AllPrintFlows;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.PreparationRequestWithApprovalFlow.DocumentPreparationRequestRegistrationApprovalAuditTrails;
import com.Automation.Pages.PublishRegistartionFlow.Doc310_PublishRegistrationAndApprovalAudiTrails;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;
import com.Automation.configuration.pages.TestInitiation_Pages.Signout;

public class Upload320_100MBDocumentatPrintFlow extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);
	Signout logout = PageFactory.initElements(driver, Signout.class);

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = LocatorsRepository.btnMytasks)
	WebElement btnMytasks;

	@FindBy(xpath = LocatorsRepository.btnDocumentTasks)
	WebElement btnDocumentTasks;

	@FindBy(xpath = LocatorsRepository.btnAdvanceSearch)
	WebElement btnAdvanceSearch;

	@FindBy(xpath = LocatorsRepository.globalSearch_Area)
	WebElement globalSearch_Area;

	@FindBy(xpath = LocatorsRepository.btnSearchIcon)
	WebElement btnSearchIcon;

	@FindBy(xpath = LocatorsRepository.btnCloseTotal_RecordsCount)
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = LocatorsRepository.btnTotal_Records_Count)
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement btnTotalRecordCountMsg;

//	@FindBy(xpath = "//button[@class='toast-close-button']")
//	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = LocatorsRepository.ddSelect_Top250Records)
	WebElement ddSelect_Top250Records;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Unique_Code)
	WebElement ddSelect_Doc_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Title)
	WebElement ddSelect_Doc_Title;

	@FindBy(xpath = LocatorsRepository.btnApply_Calendar_Date)
	WebElement btnApply_Calendar_Date;

	@FindBy(xpath = LocatorsRepository.btnCalendar_Icon)
	WebElement btnCalendar_Icon;

	@FindBy(xpath = LocatorsRepository.ddSelect_Initiated_Between)
	WebElement ddSelect_Initiated_Between;

	@FindBy(xpath = LocatorsRepository.ddSelect_Prepration_requestInitiated_Btwn)
	WebElement ddSelect_Prepration_requestInitiated_Btwn;

	// verify dropdown date with all option----
	@FindBy(xpath = LocatorsRepository.searchFilter)
	WebElement searchFilter;

	@FindBy(xpath = LocatorsRepository.searchByNew)
	WebElement searchByNew;

	@FindBy(xpath = LocatorsRepository.commonGlobalSearch)
	WebElement commonGlobalSearch;

	@FindBy(xpath = LocatorsRepository.globalSearchTextEnter)
	WebElement globalSearchTextEnter;

//	@FindBy(xpath = LocatorsRepository.displayedRecord)
//	WebElement displayedRecord;

	@FindBy(xpath = LocatorsRepository.searchFilterApplyBtn)
	WebElement searchFilterApplyBtn;

	@FindBy(xpath = LocatorsRepository.searchByInitiatedBetweenDropdown)
	WebElement searchByInitiatedBetweenDropdown;

	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Unique_Code)
	WebElement ddSelect_Document_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Title)
	WebElement ddSelect_Document_Title;

	@FindBy(className = "select2-selection__arrow")
	WebElement searchArea;

	@FindBy(className = "select2-search__field")
	WebElement searchBox;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxDescription;// Document Title

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxMainDocType;// Document Unique Code

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement displayedRecord_2;

	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddUniqueCodeSearch;

	@FindBy(xpath = "//a[@class='caliber-product-dms product-icon1']")
	WebElement docsiQIcon;

	@FindBy(xpath = "//div[@class='arrow-left position-absolute']/following-sibling::a[text()='Document Manager']")
	WebElement docManagerMenu;

	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']")
	WebElement transMenu;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocument;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[1]")
	WebElement selectingSecondDocument;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement lblDocTasks;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnClientSearch;

	// advanced search button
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
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddAppDocUniqCode;

	// drop down by Doc. Title
	@FindBy(xpath = "//li[text()='Doc. Title']")
	WebElement ddAppDocTitle;

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;
	/*
	 * // like label
	 *
	 * @FindBy(className = "SrhDescription") WebElement lblLike;
	 */
	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//span[text()='Print']//parent::li")
	WebElement printMenu;

	@FindBy(xpath = "//span[text()='Print']/parent::span")
	WebElement lblprintlistdocuments;

	@FindBy(xpath = "//input[@class='select2-search__field']/../following-sibling::span/ul/li[3]")
	WebElement rePrintId;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxuniqCode;// Document Unique Code

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//th[contains(text(),'Print Request Unique Code')]")
	WebElement lblprintrqstucode;

	@FindBy(xpath = "//th[contains(text(),'Document Title')]")
	WebElement lblprintrqstdoctitle;

	@FindBy(xpath = "//th[text()='Department']")
	WebElement lblprintdepartment;

	@FindBy(xpath = "//th[text()='Print ID']")
	WebElement lblprintid;

	@FindBy(xpath = "//th[text()='Print Type']")
	WebElement lblprinttype;

	@FindBy(xpath = "//th[text()='Issuance Code']")
	WebElement lblprintissuancecode;

	@FindBy(xpath = "//th[text()='Change History']")
	WebElement lblprintchangehistory;

	@FindBy(xpath = "//th[text()='Initiated On']")
	WebElement lblprintinitatedon;

	@FindBy(xpath = "//th[text()='Print']")
	WebElement lblprint;

	@FindBy(xpath = "//a[text()='Print']")
	WebElement printhyperlink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]")
	WebElement hyperLinkdocumentslist;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkannexurePreviewApproval;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "/html[1]/body[1]/div[3]/div[1]/div[2]/div[1]/div[1]/div[1]/span[1]")
	WebElement btnCloseCmpltAuditTrailsExternal;

	@FindBy(id = "select2-PrinterSelList-container")
	WebElement printdropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement printdrivertetbox;

	@FindBy(xpath = "//input[@id='fileInput']/following-sibling::span/descendant::li")
	WebElement printdiverval;

	@FindBy(id = "btnPrint")
	WebElement printbutton;

	@FindBy(xpath = "//button[@id='OkBtn']")
	WebElement okButton;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[3]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAuditAssociate;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[2]/div[1]/div[1]/div[1]/span[1]\r\n")
	WebElement btnPreviewCloseAudit;

	public void print(HashMap<String, String> testData)
//	String printrequestUniqueCode, String docUniqCode2, String docUniqCode3, String printdriver
			throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

//		highLightElement(driver, docsiqIcon, "docsiQIcon", test);
		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightEle(driver, printMenu, "Print Leabel", test);
		click3(printMenu, "Print Task.",
				"</div><b>*</b> Print Task should be clicked.</div><div><b>*</b> Print List Documents screen should be displayed.</div>",
				"Print Task.</div><div><b>*</b> Print List Documents screen is displayed.</div>", "Print Task");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			if (globalSearch_Area.isDisplayed()) {
				waitForElementVisibile(globalSearch_Area);
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim()
								+ "/PR1",
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
				highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button",
						test);

			} else {
				click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
						CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
						"Client Search Icon");
//				testData.get("printrequestUniqueCode")
				TimeUtil.shortWait();
				waitForElementVisibile(globalSearch_Area);
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),

						DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim()
								+ "/PR1",
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
				click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
				highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

			}

		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			if (globalSearch_Area.isDisplayed()) {
				waitForElementVisibile(globalSearch_Area);
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
						DocumentPrintRequestRegistration_Initiation320.initMainDocUniqueCode,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
				highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button",
						test);

			} else {
				click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
						CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
						"Client Search Icon");
//				testData.get("printrequestUniqueCode")
				TimeUtil.shortWait();
				waitForElementVisibile(globalSearch_Area);
				sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),

						DocumentPrintRequestRegistration_Initiation320.initMainDocUniqueCode,
						CommonStrings.ClientSearchInputField_AC.getValue(),
						CommonStrings.ClientSearchInputField_AR.getValue());
				TimeUtil.shortWait();
				click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
						CommonStrings.TotalRecordCountButton_AC.getValue(),
						CommonStrings.TotalRecordCountButton_AR.getValue(),
						CommonStrings.TotalRecordCountButton_DSC.getValue());
				click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
						CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
				highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

			}
		}

		// ------------------------------------------------

		highLightEle(driver, txtBoxRecPerPage, "Text box records per page", test);
		highLightEle(driver, lblpageNo, "Label page no", test);
		highLightEle(driver, txtBoxPageNo, "Text box page no", test);
		highLightEle(driver, lblSearchBy, "Label search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
						+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
				"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
						+ "Print Request Unique Code and Initiated Between is displayed.",
				"Search By Dropdown");
		highLightEle(driver, rePrintId, "Dropdown print id", test);
		click2(rePrintId, "Click on Print ID option.",
				"<div><b>*</b> Print ID option should be clicked.</div>"
						+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
				"Print ID option." + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
		highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);

//		String UniqueCode1 = DocumentRevision_PrintRequestRegistration_Initiation.mainDocUniqueCode1;
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim() + "/PR1",
					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
					"Print ID");
		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
					DocumentPrintRequestRegistration_Initiation320.initMainDocUniqueCode,
					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
					"Print ID");
		}
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblprintrqstucode, "Print Request Uniquecode", test);
		highLightEle(driver, lblprintrqstdoctitle, "Document Title", test);
		highLightEle(driver, lblprintdepartment, "Print Department", test);
		highLightEle(driver, lblprintid, "Print Id", test);
		highLightEle(driver, lblprinttype, "Print Type", test);
		highLightEle(driver, lblprintissuancecode, "Issuance Code", test);
		highLightEle(driver, lblprintchangehistory, "Change History", test);
		highLightEle(driver, lblprintinitatedon, "Initiated On", test);
		highLightEle(driver, lblprint, "Print", test);
		highLightEle(driver, printhyperlink, "Print hyperlink", test);
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			click2(printhyperlink, "Click on Print hyperlink.",
					"<div><b>*</b> Print hyperlink should be clicked.</div><div><b>*</b> Document Preview should be displayed.</div>",
					"Print hyperlink.</div><div><b>*</b> Document Preview is displayed.</div>", "Print hyperlink");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(0);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.shortWait();
			highLightEle(driver, hyperLinkdocumentslist, "Hyperlink for Documents List Label ", test);
//				highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview ", test);
			click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
					"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
					"Main Document hyperlink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
					"Main Document Hyperlink");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
					"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
							+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
					"Main document change history hyperlink."
							+ "<div><b>*</b> Main document change history preview is displayed.</div>",
					"Main document change history hyperlink");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.mediumWait();
		} else if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {
			click2(printhyperlink, "Click on Print hyperlink.",
					"<div><b>*</b> Print hyperlink should be clicked.</div><div><b>*</b> Document Preview should be displayed.</div>",
					"Print hyperlink.</div><div><b>*</b> Document Preview is displayed.</div>", "Print hyperlink");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(0);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.shortWait();
			highLightEle(driver, hyperLinkdocumentslist, "Hyperlink for Documents List Label ", test);
//				highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview ", test);
			click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
					"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
					"Main Document hyperlink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
					"Main Document Hyperlink");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.mediumWait();
			click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
					"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
							+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
					"Main document change history hyperlink."
							+ "<div><b>*</b> Main document change history preview is displayed.</div>",
					"Main document change history hyperlink");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.mediumWait();
		}

		highLightEle(driver, printdropdown, "Print Dropdown", test);
		click2(printdropdown, "Click on Print Dropdown.",
				"<div><b>*</b> Print Dropdown should be clicked.</div><div><b>*</b> Configured print drivers should be displayed with textbox.</div>",
				"Print Dropdwon.</div><div><b>*</b> Configured print drivers are displayed with textbox.</div>",
				"Print Dropdown");
		highLightEle(driver, printdrivertetbox, "Print Driver Textbox", test);
		sendKeys(printdrivertetbox, "Enter valid print driver name into textbox.", testData.get("printdriver"),
				"Print driver name should be entered and dispalyed into textbox.</div>", "Print driver name",
				"Print driver textbox");
		TimeUtil.shortWait();
		waitForElementVisibile(printdiverval);
		highLightEle(driver, printdiverval, printdiverval.getText(), test);
		click2(printdiverval, "Click on Print driver.",
				"<div><b>*</b> Print driver should be clicked.</div><div><b>*</b> Print driver should be selected.</div>",
				"Print driver.</div><div><b>*</b> Print driver is selected.</div>", "Print Driver");
		highLightEle(driver, printbutton, "Print button", test);
		click2(printbutton, "Click Print button.",
				"<div><b>*</b> Print button should be clicked.</div><div><b>*</b> Print is in progress popup should be displayed.</div>",
				"Print button.</div><div><b>*</b> Print is in progress popup is displayed.</div>", "Print button");
		Thread.sleep(20000);
		closeWindowApp();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		WebElement alertOk = driver.findElement(By.xpath("//button[@id='OkBtn']"));
		Actions actions = new Actions(driver);
		actions.moveToElement(alertOk).click().perform();

	}

	public void printflow310FromPreprationRequestToPrint(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

//		highLightElement(driver, docsiqIcon, "docsiQIcon", test);
		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(btnMytasks, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightEle(driver, printMenu, "Print Leabel", test);
		click3(printMenu, "Print Task.",
				"</div><b>*</b> Print Task should be clicked.</div><div><b>*</b> Print List Documents screen should be displayed.</div>",
				"Print Task.</div><div><b>*</b> Print List Documents screen is displayed.</div>", "Print Task");
		TimeUtil.shortWait();
		TimeUtil.shortWait();

//		if (globalSearch_Area.isEnabled()) {
//			waitForElementVisibile(globalSearch_Area);
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim() + "/PR1",
//					CommonStrings.ClientSearchInputField_AC.getValue(),
//					CommonStrings.ClientSearchInputField_AR.getValue());
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);
//
//		} else {
//			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//					"Client Search Icon");
////				testData.get("printrequestUniqueCode")
//			TimeUtil.shortWait();
//			waitForElementVisibile(globalSearch_Area);
//			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
//
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim() + "/PR1",
//					CommonStrings.ClientSearchInputField_AC.getValue(),
//					CommonStrings.ClientSearchInputField_AR.getValue());
//			TimeUtil.shortWait();
//			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(),
//					CommonStrings.TotalRecordCountButton_DSC.getValue());
//			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
//					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
//			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);
//
//		}

		// ------------------------------------------------

		highLightEle(driver, txtBoxRecPerPage, "Text box records per page", test);
		highLightEle(driver, lblpageNo, "Label page no", test);
		highLightEle(driver, txtBoxPageNo, "Text box page no", test);
		highLightEle(driver, lblSearchBy, "Label search by", test);

//		String testClassName = ActionEngine.getTestClassName();
//		System.out.println("Test Class Name =" + testClassName);
//
//		System.out.println("Revision Testcase:-" + ActionEngine.getTestClassName());

//		if (this.getClass().getSimpleName().contains("ImportRegistration_Approvaland_AuditTrails_Testcase")) {
//		}
//		this.getClass().getSimpleName().getClass() != null

		String className = this.getClass().getSimpleName();
		System.out.println("Executing tests in: " + className);

//		if (this.getClass().getSimpleName() != null) {
//			System.out.println("test class-" + this.getClass().getSimpleName() != null);
//			click2(ddSearchBy, "Click on Search By Dropdown.",
//					"<div><b>*</b> Search By Dropdown should be clicked."
//							+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
//							+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
//					"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
//							+ "Print Request Unique Code and Initiated Between is displayed.",
//					"Search By Dropdown");
//			highLightEle(driver, rePrintId, "Dropdown print id", test);
//			click2(rePrintId, "Click on Print ID option.",
//					"<div><b>*</b> Print ID option should be clicked.</div>"
//							+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
//					"Print ID option." + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
//			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);
//
//			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
//					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim() + "/PR1",
//					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
//					"Print ID");
//			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//					CommonStrings.TotalRecordCountButton_AC.getValue(),
//					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
//			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
//					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
//					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
//		}

		// ==========================New Flow=============================
		
		if (testClassName.equals(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
//			
			click2(ddSearchBy, "Click on Search By Dropdown.",
					"<div><b>*</b> Search By Dropdown should be clicked."
							+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
							+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
					"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
							+ "Print Request Unique Code and Initiated Between is displayed.",
					"Search By Dropdown");
			highLightEle(driver, rePrintId, "Dropdown print id", test);
			click2(rePrintId, "Click on Print ID option.",
					"<div><b>*</b> Print ID option should be clicked.</div>"
							+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
					"Print ID option." + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);

			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim() + "/PR1",
					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
					"Print ID");
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
			// ==================Revision Flow====================================
		} else if (testClassName
				.equals("Flow310DocumentRevisionPreparationRequestPreparationPublishAauditTrailsPrint_TC")) {
			click2(ddSearchBy, "Click on Search By Dropdown.",
					"<div><b>*</b> Search By Dropdown should be clicked."
							+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
							+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
					"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
							+ "Print Request Unique Code and Initiated Between is displayed.",
					"Search By Dropdown");
			highLightEle(driver, rePrintId, "Dropdown print id", test);
			click2(rePrintId, "Click on Print ID option.",
					"<div><b>*</b> Print ID option should be clicked.</div>"
							+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
					"Print ID option." + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);

			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode + "/PR1",
					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
					"Print ID");
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
			// ===================Correction Flow============================
		} else if (testClassName
				.equals("Flow310DocumentCorrectionPreparationRequestPreparationPublishAuditTrailsPrint_TC")) {
			click2(ddSearchBy, "Click on Search By Dropdown.",
					"<div><b>*</b> Search By Dropdown should be clicked."
							+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
							+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
					"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
							+ "Print Request Unique Code and Initiated Between is displayed.",
					"Search By Dropdown");
			highLightEle(driver, rePrintId, "Dropdown print id", test);
			click2(rePrintId, "Click on Print ID option.",
					"<div><b>*</b> Print ID option should be clicked.</div>"
							+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
					"Print ID option." + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);

			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode + "/PR1",

					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
					"Print ID");
			TimeUtil.shortWait();
			System.out.println("At print level unique code-- "
					+ Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode);
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
			TimeUtil.shortWait();
		}
		// Plane New Flow
		else if (testClassName.equals("Verifying310DocumentNewFlowPlane_TC")) {

			click2(ddSearchBy, "Click on Search By Dropdown.",
					"<div><b>*</b> Search By Dropdown should be clicked."
							+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
							+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
					"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
							+ "Print Request Unique Code and Initiated Between is displayed.",
					"Search By Dropdown");
			highLightEle(driver, rePrintId, "Dropdown print id", test);
			click2(rePrintId, "Click on Print ID option.",
					"<div><b>*</b> Print ID option should be clicked.</div>"
							+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
					"Print ID option." + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);

			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
					DocumentPreparationRequestRegistrationApprovalAuditTrails.submitE_signUniqueCode.trim() + "/PR1",
					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
					"Print ID");
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
			// Plane Revision Flow
		} else if (testClassName.equals("Flow310DocumentRevisionFlowPlane_TC")) {
			click2(ddSearchBy, "Click on Search By Dropdown.",
					"<div><b>*</b> Search By Dropdown should be clicked."
							+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
							+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
					"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
							+ "Print Request Unique Code and Initiated Between is displayed.",
					"Search By Dropdown");
			highLightEle(driver, rePrintId, "Dropdown print id", test);
			click2(rePrintId, "Click on Print ID option.",
					"<div><b>*</b> Print ID option should be clicked.</div>"
							+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
					"Print ID option." + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);

			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode + "/PR1",
					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
					"Print ID");
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
			// Plane Correction Flow
		} else if (testClassName.equals("Flow310DocumentCorrectionFlowPlane_TC")) {
			click2(ddSearchBy, "Click on Search By Dropdown.",
					"<div><b>*</b> Search By Dropdown should be clicked."
							+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
							+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
					"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
							+ "Print Request Unique Code and Initiated Between is displayed.",
					"Search By Dropdown");
			highLightEle(driver, rePrintId, "Dropdown print id", test);
			click2(rePrintId, "Click on Print ID option.",
					"<div><b>*</b> Print ID option should be clicked.</div>"
							+ "<div><b>*</b> Print ID textbox should be displayed.</div>",
					"Print ID option." + "<div><b>*</b> Print ID textbox is displayed.</div>", "Print ID option");
			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);

			sendKeys(txtBoxuniqCode, "<div><b>*</b> Enter valid Print ID into the textbox.",
					Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode + "/PR1",

					"<div><b>*</b> Print ID should be entered and diaplayed in the textbox.</div>", "Print ID.",
					"Print ID");
			TimeUtil.shortWait();
			System.out.println("At print level unique code-- "
					+ Doc310_PublishRegistrationAndApprovalAudiTrails.submitE_signPublishUniqueCode);
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(),
					CommonStrings.TotalRecordCountClsBtn_AR.getValue(), "Total Records Count Close icon");
			TimeUtil.shortWait();
		}
		// ==================================================================

//		highLightEle(driver, lblprintrqstucode, "Print Request Uniquecode", test);
//		highLightEle(driver, lblprintrqstdoctitle, "Document Title", test);
//		highLightEle(driver, lblprintdepartment, "Print Department", test);
//		highLightEle(driver, lblprintid, "Print Id", test);
//		highLightEle(driver, lblprinttype, "Print Type", test);
//		highLightEle(driver, lblprintissuancecode, "Issuance Code", test);
//		highLightEle(driver, lblprintchangehistory, "Change History", test);
//		highLightEle(driver, lblprintinitatedon, "Initiated On", test);
//		highLightEle(driver, lblprint, "Print", test);
//		highLightEle(driver, printhyperlink, "Print hyperlink", test);
		click2(printhyperlink, "Click on Print hyperlink.",
				"<div><b>*</b> Print hyperlink should be clicked.</div><div><b>*</b> Document Preview should be displayed.</div>",
				"Print hyperlink.</div><div><b>*</b> Document Preview is displayed.</div>", "Print hyperlink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.shortWait();
		highLightEle(driver, hyperLinkdocumentslist, "Hyperlink for Documents List Label ", test);
//				highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview ", test);
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document Hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
				"Main document change history hyperlink."
						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
				"Main document change history hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.mediumWait();

		highLightEle(driver, printdropdown, "Print Dropdown", test);
		click2(printdropdown, "Click on Print Dropdown.",
				"<div><b>*</b> Print Dropdown should be clicked.</div><div><b>*</b> Configured print drivers should be displayed with textbox.</div>",
				"Print Dropdwon.</div><div><b>*</b> Configured print drivers are displayed with textbox.</div>",
				"Print Dropdown");
		highLightEle(driver, printdrivertetbox, "Print Driver Textbox", test);
		sendKeys(printdrivertetbox, "Enter valid print driver name into textbox.", testData.get("printdriver"),
				"Print driver name should be entered and dispalyed into textbox.</div>", "Print driver name",
				"Print driver textbox");
		TimeUtil.shortWait();
		waitForElementVisibile(printdiverval);
		highLightEle(driver, printdiverval, printdiverval.getText(), test);
		click2(printdiverval, "Click on Print driver.",
				"<div><b>*</b> Print driver should be clicked.</div><div><b>*</b> Print driver should be selected.</div>",
				"Print driver.</div><div><b>*</b> Print driver is selected.</div>", "Print Driver");
		highLightEle(driver, printbutton, "Print button", test);
		click2(printbutton, "Click Print button.",
				"<div><b>*</b> Print button should be clicked.</div><div><b>*</b> Print is in progress popup should be displayed.</div>",
				"Print button.</div><div><b>*</b> Print is in progress popup is displayed.</div>", "Print button");
		Thread.sleep(16000);
		closeWindowApp();
		TimeUtil.longwait();
		TimeUtil.mediumWait();
		WebElement alertOk = driver.findElement(By.xpath("//button[@id='OkBtn']"));
		Actions actions = new Actions(driver);
		actions.moveToElement(alertOk).click().perform();

	}

}
